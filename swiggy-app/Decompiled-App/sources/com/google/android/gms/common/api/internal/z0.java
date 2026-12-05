package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class z0 implements com.google.android.gms.common.api.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20683a = 0;
    public final /* synthetic */ com.google.android.gms.common.api.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f20684c;

    public z0(androidx.work.impl.model.c cVar, BasePendingResult basePendingResult) {
        this.b = basePendingResult;
        this.f20684c = cVar;
    }

    @Override // com.google.android.gms.common.api.p
    public final void a(Status status) {
        int i2 = this.f20683a;
        com.google.android.gms.common.api.q qVar = this.b;
        Object obj = this.f20684c;
        switch (i2) {
            case 0:
                ((Map) ((androidx.work.impl.model.c) obj).f12620a).remove((BasePendingResult) qVar);
                break;
            default:
                com.google.android.gms.tasks.i iVar = (com.google.android.gms.tasks.i) obj;
                if (!status.a()) {
                    iVar.a(com.facebook.appevents.f.t(status));
                } else {
                    qVar.await(0L, TimeUnit.MILLISECONDS);
                    iVar.b(null);
                }
                break;
        }
    }

    public z0(com.google.android.gms.common.api.q qVar, com.google.android.gms.tasks.i iVar, com.google.android.gms.ads.internal.client.m mVar) {
        this.b = qVar;
        this.f20684c = iVar;
    }
}
