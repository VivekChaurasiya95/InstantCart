package com.google.firebase.remoteconfig;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseRemoteConfigServerException extends FirebaseRemoteConfigException {
    private final int httpStatusCode;

    public FirebaseRemoteConfigServerException(@NonNull String str, FirebaseRemoteConfigException.Code code) {
        super(str, code);
        this.httpStatusCode = -1;
    }

    public int getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public FirebaseRemoteConfigServerException(int i2, @NonNull String str, Throwable th) {
        super(str, th);
        this.httpStatusCode = i2;
    }

    public FirebaseRemoteConfigServerException(int i2, @NonNull String str) {
        super(str);
        this.httpStatusCode = i2;
    }

    public FirebaseRemoteConfigServerException(int i2, @NonNull String str, FirebaseRemoteConfigException.Code code) {
        super(str, code);
        this.httpStatusCode = i2;
    }

    public FirebaseRemoteConfigServerException(@NonNull String str, Throwable th, @NonNull FirebaseRemoteConfigException.Code code) {
        super(str, th, code);
        this.httpStatusCode = -1;
    }

    public FirebaseRemoteConfigServerException(int i2, @NonNull String str, Throwable th, @NonNull FirebaseRemoteConfigException.Code code) {
        super(str, th, code);
        this.httpStatusCode = i2;
    }
}
