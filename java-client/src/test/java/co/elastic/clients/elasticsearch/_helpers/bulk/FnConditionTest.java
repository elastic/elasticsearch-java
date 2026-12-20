/*
 * Licensed to Elasticsearch B.V. under one or more contributor
 * license agreements. See the NOTICE file distributed with
 * this work for additional information regarding copyright
 * ownership. Elasticsearch B.V. licenses this file to you under
 * the Apache License, Version 2.0 (the "License"); you may
 * not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */

package co.elastic.clients.elasticsearch._helpers.bulk;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class FnConditionTest {

    private boolean ready;
    private boolean hasWork = true;

    @Test
    public void waiterThatCannotRunPassesTheSignalOn() throws Exception {
        ReentrantLock lock = new ReentrantLock();
        FnCondition condition = new FnCondition(lock, () -> ready);

        // Two waiters, as two flush() calls waiting for an in-flight request to complete
        CountDownLatch returned = new CountDownLatch(2);
        for (int i = 0; i < 2; i++) {
            Thread waiter = new Thread(() -> {
                condition.whenReadyIf(() -> hasWork, () -> "ran");
                returned.countDown();
            });
            waiter.setDaemon(true);
            waiter.start();
        }
        awaitWaiters(lock, condition, 2);

        // The request completes, and there's nothing left to send: one signal() wakes one waiter, which
        // can't run. It must wake the other one instead of returning with the signal.
        lock.lock();
        try {
            ready = true;
            hasWork = false;
        } finally {
            lock.unlock();
        }
        condition.signalIfReady();

        Assertions.assertTrue(returned.await(5, TimeUnit.SECONDS), "a waiter is still blocked");
    }

    private static void awaitWaiters(ReentrantLock lock, FnCondition condition, int count) throws InterruptedException {
        long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(5);
        while (true) {
            lock.lock();
            try {
                if (lock.getWaitQueueLength(condition.condition) == count) {
                    return;
                }
            } finally {
                lock.unlock();
            }
            Assertions.assertTrue(System.nanoTime() < deadline, "waiters did not start waiting");
            Thread.sleep(10);
        }
    }
}
