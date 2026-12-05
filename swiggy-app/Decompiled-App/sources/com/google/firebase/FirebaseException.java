package com.google.firebase;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.c0;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirebaseException(@NonNull String str) {
        super(str);
        c0.g(str, "Detail message must not be empty");
    }

    @Deprecated
    public FirebaseException() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirebaseException(@NonNull String str, @NonNull Throwable th) {
        super(str, th);
        c0.g(str, "Detail message must not be empty");
    }
}
