package com.google.android.exoplayer2.upstream;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f19667a;
    public final a0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q f19668c;

    public r(Context context, a0 a0Var) {
        this.f19667a = context.getApplicationContext();
        this.b = a0Var;
    }

    @Override // com.google.android.exoplayer2.upstream.i
    public final j createDataSource() {
        s sVar = new s(this.f19667a, this.b.createDataSource());
        q qVar = this.f19668c;
        if (qVar != null) {
            sVar.C(qVar);
        }
        return sVar;
    }
}
