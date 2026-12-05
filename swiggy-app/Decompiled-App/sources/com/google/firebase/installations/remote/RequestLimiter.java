package com.google.firebase.installations.remote;

import com.google.firebase.installations.Utils;

/* JADX INFO: loaded from: classes.dex */
class RequestLimiter {
    private static final long MAXIMUM_BACKOFF_DURATION_FOR_CONFIGURATION_ERRORS = 86400000;
    private static final long MAXIMUM_BACKOFF_DURATION_FOR_SERVER_ERRORS = 1800000;
    private int attemptCount;
    private long nextRequestTime;

    /* JADX INFO: renamed from: utils, reason: collision with root package name */
    private final Utils f23222utils;

    public RequestLimiter() {
        this.f23222utils = Utils.getInstance();
    }

    private synchronized long getBackoffDuration(int i2) {
        if (isRetryableError(i2)) {
            return (long) Math.min(Math.pow(2.0d, this.attemptCount) + this.f23222utils.getRandomDelayForSyncPrevention(), MAXIMUM_BACKOFF_DURATION_FOR_SERVER_ERRORS);
        }
        return MAXIMUM_BACKOFF_DURATION_FOR_CONFIGURATION_ERRORS;
    }

    private static boolean isRetryableError(int i2) {
        if (i2 != 429) {
            return i2 >= 500 && i2 < 600;
        }
        return true;
    }

    private static boolean isSuccessfulOrRequiresNewFidCreation(int i2) {
        return (i2 >= 200 && i2 < 300) || i2 == 401 || i2 == 404;
    }

    private synchronized void resetBackoffStrategy() {
        this.attemptCount = 0;
    }

    public synchronized boolean isRequestAllowed() {
        return this.attemptCount == 0 || this.f23222utils.currentTimeInMillis() > this.nextRequestTime;
    }

    public synchronized void setNextRequestTime(int i2) {
        if (isSuccessfulOrRequiresNewFidCreation(i2)) {
            resetBackoffStrategy();
            return;
        }
        this.attemptCount++;
        this.nextRequestTime = this.f23222utils.currentTimeInMillis() + getBackoffDuration(i2);
    }

    public RequestLimiter(Utils utils2) {
        this.f23222utils = utils2;
    }
}
