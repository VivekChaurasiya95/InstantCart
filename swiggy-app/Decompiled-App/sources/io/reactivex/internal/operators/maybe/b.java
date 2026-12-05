package io.reactivex.internal.operators.maybe;

import io.reactivex.g;
import io.reactivex.h;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f86661a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f86662c;

    public b(g gVar, Object obj, int i2) {
        this.b = i2;
        this.f86661a = gVar;
        this.f86662c = obj;
    }

    @Override // io.reactivex.g
    public final void b(h hVar) {
        int i2 = this.b;
        Object obj = this.f86662c;
        g gVar = this.f86661a;
        switch (i2) {
            case 0:
                gVar.a(new a(hVar, (in.swiggy.android.tejas.feature.order.a) obj, 0));
                break;
            default:
                gVar.a(new a(hVar, (io.reactivex.functions.c) obj, 2));
                break;
        }
    }
}
