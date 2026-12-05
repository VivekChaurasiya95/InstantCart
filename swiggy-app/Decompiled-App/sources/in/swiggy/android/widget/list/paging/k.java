package in.swiggy.android.widget.list.paging;

import kotlin.Unit;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f74688a;

    public k(c0 c0Var) {
        this.f74688a = c0Var;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2;
        l0 l0Var = (l0) obj;
        c0 c0Var = this.f74688a;
        c0Var.getClass();
        l0Var.getClass();
        f0 f0Var = c0Var.f74653j;
        f0Var.getClass();
        if (!l0Var.f74697d && !f0Var.f() && f0Var.d() && !(f0Var.o.b instanceof w) && (i2 = l0Var.b) > 0 && l0Var.f74695a >= i2 - f0Var.f74666a.f74657a) {
            c0Var.h(WidgetListLoadSource.LoadMore);
        }
        return Unit.f87273a;
    }
}
