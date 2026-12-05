package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f35318a = androidx.compose.ui.graphics.i0.c(4279967268L);
    public static final float b = 16.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f35319c = 60.0f;

    public static final void a(final p0 p0Var, final androidx.compose.ui.q qVar, final Function0 function0, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.ui.q qVar2;
        function0.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-461974685);
        int i3 = (i0Var.g(p0Var) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            int i5 = i3 & 14;
            boolean z = i5 == 4;
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            Object obj = objU;
            if (z || objU == w0Var) {
                androidx.compose.animation.core.n0 n0Var = new androidx.compose.animation.core.n0(Boolean.FALSE);
                n0Var.x(Boolean.TRUE);
                i0Var.t0(n0Var);
                obj = n0Var;
            }
            androidx.compose.animation.core.n0 n0Var2 = (androidx.compose.animation.core.n0) obj;
            boolean zI = (i5 == 4) | i0Var.i(n0Var2);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new CollectionSnackbarKt$CollectionSnackbar$1$1(p0Var, n0Var2, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, p0Var, (Function2) objU2);
            if (n0Var2.w() && !((Boolean) ((androidx.compose.runtime.w2) n0Var2.f2600d).getValue()).booleanValue()) {
                i0Var.j0(-1612097542);
                boolean z2 = (i3 & 896) == 256;
                Object objU3 = i0Var.U();
                if (z2 || objU3 == w0Var) {
                    objU3 = new CollectionSnackbarKt$CollectionSnackbar$2$1(function0, null);
                    i0Var.t0(objU3);
                }
                androidx.compose.runtime.j.g(i0Var, p0Var, (Function2) objU3);
                i0Var.s(false);
                androidx.compose.runtime.y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i6 = 0;
                    y1VarW.f6839d = new Function2(p0Var, qVar, function0, i2, i6) { // from class: in.swiggy.android.compose.screen.host.l0

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f35169a;
                        public final /* synthetic */ p0 b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ androidx.compose.ui.q f35170c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ Function0 f35171d;

                        {
                            this.f35169a = i6;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            int i7 = this.f35169a;
                            Function0 function1 = this.f35171d;
                            androidx.compose.ui.q qVar3 = this.f35170c;
                            p0 p0Var2 = this.b;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                            ((Integer) obj3).getClass();
                            switch (i7) {
                                case 0:
                                    o0.a(p0Var2, qVar3, function1, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                                default:
                                    o0.a(p0Var2, qVar3, function1, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            i0Var.j0(-1615131233);
            i0Var.s(false);
            androidx.compose.animation.f0 f0VarE = androidx.compose.animation.c0.e(androidx.compose.animation.core.c.i(120, 0, null, 6), 2);
            androidx.compose.animation.core.w1 w1VarI = androidx.compose.animation.core.c.i(120, 0, null, 6);
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = new com.mixpanel.android.sessionreplay.models.a(22);
                i0Var.t0(objU4);
            }
            androidx.compose.animation.f0 f0VarA = f0VarE.a(androidx.compose.animation.c0.p(w1VarI, (Function1) objU4));
            androidx.compose.animation.g0 g0VarF = androidx.compose.animation.c0.f(androidx.compose.animation.core.c.i(100, 0, null, 6), 2);
            androidx.compose.animation.core.w1 w1VarI2 = androidx.compose.animation.core.c.i(100, 0, null, 6);
            Object objU5 = i0Var.U();
            if (objU5 == w0Var) {
                objU5 = new com.mixpanel.android.sessionreplay.models.a(22);
                i0Var.t0(objU5);
            }
            androidx.compose.animation.o.b(n0Var2, qVar, f0VarA, g0VarF.a(androidx.compose.animation.c0.s(w1VarI2, (Function1) objU5)), null, androidx.compose.runtime.internal.g.d(-1997835205, new m0(p0Var, i4), i0Var), i0Var, 200064 | (i3 & 112), 16);
            qVar2 = qVar;
        } else {
            qVar2 = qVar;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            final int i7 = 1;
            final androidx.compose.ui.q qVar3 = qVar2;
            y1VarW2.f6839d = new Function2(p0Var, qVar3, function0, i2, i7) { // from class: in.swiggy.android.compose.screen.host.l0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f35169a;
                public final /* synthetic */ p0 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f35170c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function0 f35171d;

                {
                    this.f35169a = i7;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    int i8 = this.f35169a;
                    Function0 function1 = this.f35171d;
                    androidx.compose.ui.q qVar4 = this.f35170c;
                    p0 p0Var2 = this.b;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    ((Integer) obj3).getClass();
                    switch (i8) {
                        case 0:
                            o0.a(p0Var2, qVar4, function1, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            o0.a(p0Var2, qVar4, function1, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }
}
