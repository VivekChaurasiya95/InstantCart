package com.bumptech.glide.load.model.stream;

import com.bumptech.glide.load.g;
import com.bumptech.glide.load.model.m;
import com.bumptech.glide.load.model.s;
import com.bumptech.glide.load.model.t;
import com.bumptech.glide.load.model.u;
import com.bumptech.glide.load.model.v;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements v {
    public static final com.bumptech.glide.load.f b = com.bumptech.glide.load.f.a(2500, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.appcompat.app.v f15362a;

    public a(androidx.appcompat.app.v vVar) {
        this.f15362a = vVar;
    }

    @Override // com.bumptech.glide.load.model.v
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        return true;
    }

    @Override // com.bumptech.glide.load.model.v
    public final u b(Object obj, int i2, int i3, g gVar) {
        m mVar = (m) obj;
        androidx.appcompat.app.v vVar = this.f15362a;
        if (vVar != null) {
            s sVar = (s) vVar.b;
            t tVarA = t.a(mVar);
            Object objA = sVar.a(tVarA);
            tVarA.b();
            m mVar2 = (m) objA;
            if (mVar2 == null) {
                sVar.d(t.a(mVar), mVar);
            } else {
                mVar = mVar2;
            }
        }
        return new u(mVar, new com.bumptech.glide.load.data.m(mVar, ((Integer) gVar.c(b)).intValue()));
    }
}
