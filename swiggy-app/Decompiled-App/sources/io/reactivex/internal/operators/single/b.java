package io.reactivex.internal.operators.single;

import in.swiggy.android.widget.compact.item.v2.compose.factory.j;
import io.reactivex.t;
import io.reactivex.u;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f86761a;
    public final t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.reactivex.functions.c f86762c;

    public /* synthetic */ b(t tVar, io.reactivex.functions.c cVar, int i2) {
        this.f86761a = i2;
        this.f86762c = cVar;
        this.b = tVar;
    }

    @Override // io.reactivex.t
    public final void d(u uVar) {
        int i2 = this.f86761a;
        io.reactivex.functions.c cVar = this.f86762c;
        t tVar = this.b;
        switch (i2) {
            case 0:
                tVar.c(new SingleFlatMap$SingleFlatMapCallback(uVar, cVar));
                break;
            case 1:
                tVar.c(new SingleResumeNext$ResumeMainSingleObserver(uVar, cVar));
                break;
            default:
                tVar.c(new j(26, uVar, cVar));
                break;
        }
    }
}
