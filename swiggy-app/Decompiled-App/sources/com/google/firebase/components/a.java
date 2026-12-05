package com.google.firebase.components;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements ComponentFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23153a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f23153a = i2;
        this.b = obj;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        int i2 = this.f23153a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return Component.lambda$of$2(obj, componentContainer);
            case 1:
                return Component.lambda$intoSet$4(obj, componentContainer);
            default:
                return Component.lambda$of$0(obj, componentContainer);
        }
    }
}
