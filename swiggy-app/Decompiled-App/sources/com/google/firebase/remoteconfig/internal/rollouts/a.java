package com.google.firebase.remoteconfig.internal.rollouts;

import com.google.firebase.remoteconfig.interop.rollouts.RolloutsState;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsStateSubscriber;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23267a;
    public final /* synthetic */ RolloutsStateSubscriber b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RolloutsState f23268c;

    public /* synthetic */ a(RolloutsStateSubscriber rolloutsStateSubscriber, RolloutsState rolloutsState, int i2) {
        this.f23267a = i2;
        this.b = rolloutsStateSubscriber;
        this.f23268c = rolloutsState;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23267a) {
            case 0:
                this.b.onRolloutsStateChanged(this.f23268c);
                break;
            default:
                this.b.onRolloutsStateChanged(this.f23268c);
                break;
        }
    }
}
