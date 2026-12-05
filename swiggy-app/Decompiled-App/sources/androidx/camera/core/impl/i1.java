package androidx.camera.core.impl;

import androidx.lifecycle.LiveData;

/* JADX INFO: loaded from: classes3.dex */
public final class i1 extends l0 {
    public final u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f1482c;

    public i1(u uVar, p pVar) {
        super(uVar);
        this.b = uVar;
        this.f1482c = pVar;
        pVar.q();
        c cVar = n.g0;
        Boolean bool = Boolean.FALSE;
        ((Boolean) pVar.i(cVar, bool)).getClass();
        ((Boolean) pVar.i(n.h0, bool)).getClass();
    }

    @Override // androidx.camera.core.impl.l0, androidx.camera.core.impl.u
    public final LiveData g() {
        return this.b.g();
    }

    @Override // androidx.camera.core.impl.l0, androidx.camera.core.impl.u
    public final u getImplementation() {
        return this.b;
    }
}
