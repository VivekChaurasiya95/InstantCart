package androidx.compose.ui.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d2 f7611a;
    public t0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function2 f7612c = new Function2<androidx.compose.ui.node.f0, a2, Unit>() { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setRoot$1
        {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            androidx.compose.ui.node.f0 f0Var = (androidx.compose.ui.node.f0) obj;
            a2 a2Var = this.b;
            d2 d2Var = a2Var.f7611a;
            t0 t0Var = f0Var.I;
            if (t0Var == null) {
                t0Var = new t0(f0Var, d2Var);
                f0Var.I = t0Var;
            }
            a2Var.b = t0Var;
            a2Var.a().h();
            t0 t0VarA = a2Var.a();
            if (t0VarA.f7700c != d2Var) {
                t0VarA.f7700c = d2Var;
                t0VarA.i(false);
                androidx.compose.ui.node.f0.W(t0VarA.f7699a, false, 7);
            }
            return Unit.f87273a;
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function2 f7613d = new Function2<androidx.compose.ui.node.f0, androidx.compose.runtime.q, Unit>() { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setCompositionContext$1
        {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            this.b.a().b = (androidx.compose.runtime.q) obj2;
            return Unit.f87273a;
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function2 f7614e = new Function2<androidx.compose.ui.node.f0, Function2<? super b2, ? super androidx.compose.ui.unit.b, ? extends a1>, Unit>() { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setMeasurePolicy$1
        {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            t0 t0VarA = this.b.a();
            ((androidx.compose.ui.node.f0) obj).f0(new q0(t0VarA, (Function2) obj2, t0VarA.p));
            return Unit.f87273a;
        }
    };

    public a2(d2 d2Var) {
        this.f7611a = d2Var;
    }

    public final t0 a() {
        t0 t0Var = this.b;
        if (t0Var != null) {
            return t0Var;
        }
        com.google.gson.internal.c.t("SubcomposeLayoutState is not attached to SubcomposeLayout");
        return null;
    }
}
