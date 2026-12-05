package com.google.android.play.core.review.internal;

import com.google.android.play.core.appupdate.internal.p;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends f {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22735c;

    public /* synthetic */ i(Object obj, int i2) {
        this.b = i2;
        this.f22735c = obj;
    }

    @Override // com.google.android.play.core.review.internal.f
    public final void a() {
        int i2 = this.b;
        Object obj = this.f22735c;
        switch (i2) {
            case 0:
                j jVar = (j) obj;
                if (jVar.f22747m != null) {
                    jVar.b.d("Unbind from service.", new Object[0]);
                    jVar.f22736a.unbindService(jVar.f22746l);
                    jVar.f22741g = false;
                    jVar.f22747m = null;
                    jVar.f22746l = null;
                }
                jVar.b();
                break;
            default:
                j jVar2 = (j) ((p) obj).b;
                jVar2.b.d("unlinkToDeath", new Object[0]);
                jVar2.f22747m.asBinder().unlinkToDeath(jVar2.f22744j, 0);
                jVar2.f22747m = null;
                jVar2.f22741g = false;
                break;
        }
    }
}
