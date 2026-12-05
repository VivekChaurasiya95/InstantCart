package com.swiggy.android.dw.renderer.view.ui.behaviour;

import com.swiggy.android.dw.renderer.view.h;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.model.v2.y;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f25716a;
    public final c b;

    public b(h hVar) {
        this.f25716a = hVar;
        this.b = new c(hVar);
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public final m1 getDataModel() {
        return (y) this.b.b;
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public final void setDebugMode(boolean z) {
        this.b.p = z;
    }
}
