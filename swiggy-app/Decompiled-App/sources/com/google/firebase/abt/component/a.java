package com.google.firebase.abt.component;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.platforminfo.DefaultUserAgentPublisher;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ComponentFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23151a;

    public /* synthetic */ a(int i2) {
        this.f23151a = i2;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        switch (this.f23151a) {
            case 0:
                return AbtRegistrar.lambda$getComponents$0(componentContainer);
            case 1:
                return ExecutorsRegistrar.lambda$getComponents$4(componentContainer);
            case 2:
                return ExecutorsRegistrar.lambda$getComponents$5(componentContainer);
            case 3:
                return ExecutorsRegistrar.lambda$getComponents$6(componentContainer);
            case 4:
                return ExecutorsRegistrar.lambda$getComponents$7(componentContainer);
            case 5:
                return TransportRegistrar.lambda$getComponents$0(componentContainer);
            case 6:
                return TransportRegistrar.lambda$getComponents$1(componentContainer);
            case 7:
                return TransportRegistrar.lambda$getComponents$2(componentContainer);
            case 8:
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(componentContainer);
            default:
                return DefaultUserAgentPublisher.lambda$component$0(componentContainer);
        }
    }
}
