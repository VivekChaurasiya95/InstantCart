package com.moengage.pushamp.internal.observers;

import com.moengage.campaigns.core.internal.observers.j;
import com.moengage.pushamp.internal.g;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24649a;
    public final /* synthetic */ j b;

    public /* synthetic */ d(j jVar, int i2) {
        this.f24649a = i2;
        this.b = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f24649a;
        j jVar = this.b;
        switch (i2) {
            case 0:
                com.google.android.play.core.integrity.d dVar = g.f24635a;
                g.a(jVar.f23896c).d(jVar.b);
                break;
            default:
                com.google.android.play.core.integrity.d dVar2 = g.f24635a;
                g.a(jVar.f23896c).d(jVar.b);
                break;
        }
    }
}
