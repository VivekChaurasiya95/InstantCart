package com.google.firebase.heartbeatinfo;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.Qualified;
import com.google.firebase.remoteconfig.RemoteConfigRegistrar;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements ComponentFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23217a;
    public final /* synthetic */ Qualified b;

    public /* synthetic */ b(Qualified qualified, int i2) {
        this.f23217a = i2;
        this.b = qualified;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        int i2 = this.f23217a;
        Qualified qualified = this.b;
        switch (i2) {
            case 0:
                return DefaultHeartBeatController.lambda$component$3(qualified, componentContainer);
            default:
                return RemoteConfigRegistrar.lambda$getComponents$0(qualified, componentContainer);
        }
    }
}
