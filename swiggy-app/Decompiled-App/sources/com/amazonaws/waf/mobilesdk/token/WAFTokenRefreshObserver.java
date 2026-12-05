package com.amazonaws.waf.mobilesdk.token;

import com.amazonaws.waf.mobilesdk.publicmodel.SDKError;

/* JADX INFO: loaded from: classes.dex */
public interface WAFTokenRefreshObserver {
    default void onChallengeAcquired(long j2) {
    }

    default void onChallengeSolved(long j2) {
    }

    default void onChallengeVerified(long j2) {
    }

    default void onRefreshEnd(long j2) {
    }

    default void onRefreshFailed(long j2, SDKError sDKError) {
    }

    default void onRefreshStart(long j2) {
    }
}
