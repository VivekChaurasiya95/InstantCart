package com.bumptech.glide.integration.okhttp3;

import com.bumptech.glide.load.g;
import com.bumptech.glide.load.model.m;
import com.bumptech.glide.load.model.u;
import com.bumptech.glide.load.model.v;
import okhttp3.Call;

/* JADX INFO: loaded from: classes.dex */
public class c implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Call.Factory f15094a;

    public c(Call.Factory factory) {
        this.f15094a = factory;
    }

    @Override // com.bumptech.glide.load.model.v
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        return true;
    }

    @Override // com.bumptech.glide.load.model.v
    public /* bridge */ /* synthetic */ u b(Object obj, int i2, int i3, g gVar) {
        return c((m) obj, gVar);
    }

    public u c(m mVar, g gVar) {
        return new u(mVar, new a(this.f15094a, mVar));
    }
}
