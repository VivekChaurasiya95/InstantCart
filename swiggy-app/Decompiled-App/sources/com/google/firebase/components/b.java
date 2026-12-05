package com.google.firebase.components;

import com.google.firebase.crashlytics.CrashlyticsRegistrar;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements ComponentFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23154a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f23154a = i2;
        this.b = obj;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        int i2 = this.f23154a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return Component.lambda$intoSet$3(obj, componentContainer);
            case 1:
                return Component.lambda$of$1(obj, componentContainer);
            default:
                return ((CrashlyticsRegistrar) obj).buildCrashlytics(componentContainer);
        }
    }
}
