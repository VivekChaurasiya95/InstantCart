package com.google.firebase.remoteconfig;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23255a;
    public final /* synthetic */ FirebaseRemoteConfig b;

    public /* synthetic */ b(FirebaseRemoteConfig firebaseRemoteConfig, int i2) {
        this.f23255a = i2;
        this.b = firebaseRemoteConfig;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f23255a;
        FirebaseRemoteConfig firebaseRemoteConfig = this.b;
        switch (i2) {
            case 0:
                return firebaseRemoteConfig.lambda$reset$6();
            default:
                return firebaseRemoteConfig.getInfo();
        }
    }
}
