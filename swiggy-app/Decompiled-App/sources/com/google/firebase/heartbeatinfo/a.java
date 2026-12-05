package com.google.firebase.heartbeatinfo;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23216a;
    public final /* synthetic */ DefaultHeartBeatController b;

    public /* synthetic */ a(DefaultHeartBeatController defaultHeartBeatController, int i2) {
        this.f23216a = i2;
        this.b = defaultHeartBeatController;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f23216a;
        DefaultHeartBeatController defaultHeartBeatController = this.b;
        switch (i2) {
            case 0:
                return defaultHeartBeatController.lambda$getHeartBeatsHeader$1();
            default:
                return defaultHeartBeatController.lambda$registerHeartBeat$0();
        }
    }
}
