package com.google.android.play.core.integrity;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends com.google.android.play.integrity.internal.u {
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f22698c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(t tVar, com.google.android.gms.tasks.i iVar, Context context) {
        super(iVar);
        this.b = context;
        this.f22698c = tVar;
    }

    @Override // com.google.android.play.integrity.internal.u
    public final void b() {
        this.f22698c.f22712c.d(Integer.valueOf(com.google.android.play.integrity.internal.f.a(this.b)));
    }
}
