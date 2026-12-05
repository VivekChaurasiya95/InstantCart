package com.moengage.campaigns.core.internal.observers;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23890a;
    public final /* synthetic */ j b;

    public /* synthetic */ e(j jVar, int i2) {
        this.f23890a = i2;
        this.b = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f23890a;
        j jVar = this.b;
        switch (i2) {
            case 0:
                com.google.android.play.core.integrity.d dVar = com.moengage.campaigns.core.internal.repository.b.f23898d;
                com.moengage.firebase.a.r(jVar.b, jVar.f23896c).a();
                break;
            case 1:
                com.google.android.play.core.integrity.d dVar2 = com.moengage.campaigns.core.internal.repository.b.f23898d;
                com.moengage.firebase.a.r(jVar.b, jVar.f23896c).a();
                break;
            case 2:
                j.d(jVar);
                break;
            case 3:
                j.d(jVar);
                break;
            case 4:
                com.google.android.play.core.integrity.d dVar3 = com.moengage.campaigns.core.internal.repository.b.f23898d;
                com.moengage.firebase.a.r(jVar.b, jVar.f23896c).a();
                break;
            case 5:
                com.google.android.play.core.integrity.d dVar4 = com.moengage.campaigns.core.internal.repository.b.f23898d;
                com.moengage.firebase.a.r(jVar.b, jVar.f23896c).a();
                break;
            case 6:
                com.google.android.play.core.integrity.d dVar5 = com.moengage.campaigns.core.internal.ulink.g.f23915c;
                com.moengage.campaigns.core.internal.ulink.g gVarY = com.moengage.pushbase.a.y(jVar.f23896c);
                Context applicationContext = jVar.b.getApplicationContext();
                applicationContext.getClass();
                gVarY.b(applicationContext);
                break;
            case 7:
                com.google.android.play.core.integrity.d dVar6 = com.moengage.campaigns.core.internal.ulink.g.f23915c;
                com.moengage.campaigns.core.internal.ulink.g gVarY2 = com.moengage.pushbase.a.y(jVar.f23896c);
                Context applicationContext2 = jVar.b.getApplicationContext();
                applicationContext2.getClass();
                gVarY2.b(applicationContext2);
                break;
            default:
                com.google.android.play.core.integrity.d dVar7 = com.moengage.campaigns.core.internal.ulink.g.f23915c;
                com.moengage.campaigns.core.internal.ulink.g gVarY3 = com.moengage.pushbase.a.y(jVar.f23896c);
                Context applicationContext3 = jVar.b.getApplicationContext();
                applicationContext3.getClass();
                gVarY3.d(applicationContext3);
                break;
        }
    }
}
