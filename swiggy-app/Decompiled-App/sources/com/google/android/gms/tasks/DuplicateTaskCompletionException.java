package com.google.android.gms.tasks;

import com.payu.threeDS2.constants.LoggingConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    public static IllegalStateException a(q qVar) {
        String strConcat;
        if (!qVar.q()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excM = qVar.m();
        if (excM != null) {
            strConcat = LoggingConstants.FAILURE;
        } else if (qVar.r()) {
            strConcat = "result ".concat(String.valueOf(qVar.n()));
        } else {
            strConcat = qVar.f21820d ? "cancellation" : "unknown issue";
        }
        return new DuplicateTaskCompletionException("Complete with: ".concat(strConcat), excM);
    }
}
