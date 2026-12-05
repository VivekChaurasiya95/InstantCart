package com.google.firebase.platforminfo;

import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.tracing.ComponentMonitor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ComponentFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23252a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23253c;

    public /* synthetic */ a(String str, Object obj, int i2) {
        this.f23252a = i2;
        this.b = str;
        this.f23253c = obj;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        int i2 = this.f23252a;
        Object obj = this.f23253c;
        String str = this.b;
        switch (i2) {
            case 0:
                return LibraryVersionComponent.lambda$fromContext$0(str, (LibraryVersionComponent.VersionExtractor) obj, componentContainer);
            default:
                return ComponentMonitor.lambda$processRegistrar$0(str, (Component) obj, componentContainer);
        }
    }
}
