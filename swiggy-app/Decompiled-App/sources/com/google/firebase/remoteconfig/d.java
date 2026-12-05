package com.google.firebase.remoteconfig;

import kotlinx.coroutines.channels.n;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23257a;
    public final /* synthetic */ n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ConfigUpdate f23258c;

    public /* synthetic */ d(n nVar, ConfigUpdate configUpdate, int i2) {
        this.f23257a = i2;
        this.b = nVar;
        this.f23258c = configUpdate;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23257a) {
            case 0:
                RemoteConfigKt$configUpdates$1$registration$1.m240onUpdate$lambda0(this.b, this.f23258c);
                break;
            default:
                com.google.firebase.remoteconfig.ktx.RemoteConfigKt$configUpdates$1$registration$1.m242onUpdate$lambda0(this.b, this.f23258c);
                break;
        }
    }
}
