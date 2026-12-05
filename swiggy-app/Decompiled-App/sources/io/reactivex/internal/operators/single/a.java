package io.reactivex.internal.operators.single;

import io.reactivex.t;
import io.reactivex.u;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f86759a;
    public final t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f86760c;

    public /* synthetic */ a(t tVar, Object obj, int i2) {
        this.f86759a = i2;
        this.b = tVar;
        this.f86760c = obj;
    }

    @Override // io.reactivex.t
    public final void d(u uVar) {
        int i2 = this.f86759a;
        t tVar = this.b;
        switch (i2) {
            case 0:
                tVar.c(new SingleDoFinally$DoFinallyObserver(uVar, (io.reactivex.functions.a) this.f86760c));
                break;
            case 1:
                tVar.c(new in.swiggy.android.web.intentChooser.a(this, uVar, false, 26));
                break;
            case 2:
                ((d) tVar).c(new in.swiggy.android.web.intentChooser.b(this, uVar, false, 26));
                break;
            default:
                ((b) tVar).c(new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(26, this, uVar));
                break;
        }
    }
}
