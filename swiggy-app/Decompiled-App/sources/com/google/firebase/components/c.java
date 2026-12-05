package com.google.firebase.components;

import com.google.firebase.FirebaseApp;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallations;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Provider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23155a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f23155a = i2;
        this.b = obj;
    }

    @Override // com.google.firebase.inject.Provider
    public final Object get() {
        int i2 = this.f23155a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ComponentDiscovery.instantiate((String) obj);
            case 1:
                return ComponentRuntime.Builder.lambda$addComponentRegistrar$0((ComponentRegistrar) obj);
            default:
                return FirebaseInstallations.lambda$new$0((FirebaseApp) obj);
        }
    }
}
