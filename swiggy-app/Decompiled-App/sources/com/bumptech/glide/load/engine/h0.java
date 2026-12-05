package com.bumptech.glide.load.engine;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements com.bumptech.glide.load.data.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f15234a;
    public final Object b;

    public h0() {
        this.f15234a = new HashMap();
        this.b = new HashMap();
    }

    @Override // com.bumptech.glide.load.data.c
    public void b(Exception exc) {
        i0 i0Var = (i0) this.b;
        com.bumptech.glide.load.model.u uVar = (com.bumptech.glide.load.model.u) this.f15234a;
        com.bumptech.glide.load.model.u uVar2 = i0Var.f15251f;
        if (uVar2 == null || uVar2 != uVar) {
            return;
        }
        i0 i0Var2 = (i0) this.b;
        com.bumptech.glide.load.model.u uVar3 = (com.bumptech.glide.load.model.u) this.f15234a;
        l lVar = i0Var2.b;
        f fVar = i0Var2.f15252g;
        com.bumptech.glide.load.data.d dVar = uVar3.f15380c;
        lVar.a(fVar, exc, dVar, dVar.d());
    }

    @Override // com.bumptech.glide.load.data.c
    public void f(Object obj) {
        i0 i0Var = (i0) this.b;
        com.bumptech.glide.load.model.u uVar = (com.bumptech.glide.load.model.u) this.f15234a;
        com.bumptech.glide.load.model.u uVar2 = i0Var.f15251f;
        if (uVar2 == null || uVar2 != uVar) {
            return;
        }
        i0 i0Var2 = (i0) this.b;
        com.bumptech.glide.load.model.u uVar3 = (com.bumptech.glide.load.model.u) this.f15234a;
        o oVar = i0Var2.f15247a.p;
        if (obj == null || !oVar.a(uVar3.f15380c.d())) {
            l lVar = i0Var2.b;
            com.bumptech.glide.load.d dVar = uVar3.f15379a;
            com.bumptech.glide.load.data.d dVar2 = uVar3.f15380c;
            lVar.d(dVar, obj, dVar2, dVar2.d(), i0Var2.f15252g);
            return;
        }
        i0Var2.f15250e = obj;
        l lVar2 = i0Var2.b;
        lVar2.s = DecodeJob$RunReason.SWITCH_TO_SOURCE_SERVICE;
        v vVar = lVar2.p;
        (vVar.f15301m ? vVar.f15297i : vVar.f15296h).execute(lVar2);
    }

    public /* synthetic */ h0(g gVar, Object obj) {
        this.b = gVar;
        this.f15234a = obj;
    }
}
