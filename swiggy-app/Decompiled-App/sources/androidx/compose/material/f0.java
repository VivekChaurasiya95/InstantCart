package androidx.compose.material;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f5572a = new androidx.compose.runtime.internal.f(new i5(3), false, 1890101041);

    public static final void a(final Function0 function0, androidx.compose.runtime.internal.f fVar, androidx.compose.ui.q qVar, Function2 function2, final Function2 function3, final Function2 function4, final androidx.compose.ui.graphics.z0 z0Var, final long j2, long j3, final androidx.compose.ui.window.m mVar, androidx.compose.runtime.m mVar2, final int i2) {
        androidx.compose.runtime.internal.f fVar2;
        Function2 function5;
        final androidx.compose.ui.q qVar2;
        final long j4;
        long jB;
        int i3;
        androidx.compose.ui.q qVar3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar2;
        i0Var.l0(1967984963);
        int i4 = i2 | (i0Var.i(function0) ? 4 : 2) | 384 | (i0Var.g(z0Var) ? 1048576 : 524288) | (i0Var.f(j2) ? 8388608 : 4194304) | 33554432;
        int i5 = 1;
        if (i0Var.Z(i4 & 1, (306783379 & i4) != 306783378)) {
            i0Var.e0();
            if ((i2 & 1) == 0 || i0Var.F()) {
                jB = d0.b(j2, i0Var);
                i3 = i4 & (-234881025);
                qVar3 = androidx.compose.ui.n.b;
            } else {
                i0Var.c0();
                i3 = i4 & (-234881025);
                qVar3 = qVar;
                jB = j3;
            }
            i0Var.t();
            fVar2 = fVar;
            function5 = function2;
            int i6 = (2147483646 & i3) >> 3;
            b(function0, androidx.compose.runtime.internal.g.d(-309297447, new h(function5, fVar2, i5), i0Var), qVar3, function3, function4, z0Var, j2, jB, mVar, i0Var, (i3 & 14) | 28080 | (458752 & i6) | (i6 & 3670016) | 100663296);
            qVar2 = qVar3;
            j4 = jB;
        } else {
            fVar2 = fVar;
            function5 = function2;
            i0Var.c0();
            qVar2 = qVar;
            j4 = j3;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final androidx.compose.runtime.internal.f fVar3 = fVar2;
            final Function2 function6 = function5;
            y1VarW.f6839d = new Function2(fVar3, qVar2, function6, function3, function4, z0Var, j2, j4, mVar, i2) { // from class: androidx.compose.material.r
                public final /* synthetic */ androidx.compose.runtime.internal.f b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f5889c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function2 f5890d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function2 f5891e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ Function2 f5892f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.graphics.z0 f5893g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ long f5894h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ long f5895i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.window.m f5896j;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(805530673);
                    f0.a(this.f5888a, this.b, this.f5889c, this.f5890d, this.f5891e, this.f5892f, this.f5893g, this.f5894h, this.f5895i, this.f5896j, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(final Function0 function0, final androidx.compose.runtime.internal.f fVar, final androidx.compose.ui.q qVar, final Function2 function2, final Function2 function3, final androidx.compose.ui.graphics.z0 z0Var, final long j2, final long j3, final androidx.compose.ui.window.m mVar, androidx.compose.runtime.m mVar2, final int i2) {
        Function0 function1;
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar2;
        i0Var.l0(1409209698);
        if ((i2 & 6) == 0) {
            function1 = function0;
            i3 = (i0Var.i(function1) ? 4 : 2) | i2;
        } else {
            function1 = function0;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(fVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.g(z0Var) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var.f(j2) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= i0Var.f(j3) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= i0Var.g(mVar) ? 67108864 : 33554432;
        }
        if (i0Var.Z(i3 & 1, (38347923 & i3) != 38347922)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
            }
            i0Var.t();
            androidx.compose.ui.window.c.a(function1, mVar, androidx.compose.runtime.internal.g.d(-488319269, new i(fVar, qVar, function2, function3, z0Var, j2, j3), i0Var), i0Var, (i3 & 14) | 384 | (((268435454 & i3) >> 21) & 112), 0);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    f0.b(function0, fVar, qVar, function2, function3, z0Var, j2, j3, mVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(androidx.compose.ui.q qVar, androidx.compose.foundation.shape.f fVar, long j2, androidx.compose.foundation.c0 c0Var, float f2, androidx.compose.runtime.internal.f fVar2, androidx.compose.runtime.m mVar, int i2, int i3) {
        if ((i3 & 4) != 0) {
            j2 = ((c0) ((androidx.compose.runtime.i0) mVar).k(d0.f5512a)).g();
        }
        long j3 = j2;
        kotlin.jvm.internal.u.b(qVar, fVar, j3, d0.b(j3, mVar), (i3 & 16) != 0 ? null : c0Var, (i3 & 32) != 0 ? 1.0f : f2, fVar2, mVar, i2 & 4194302, 0);
    }

    public static final void d(Function0 function0, androidx.compose.ui.q qVar, androidx.compose.foundation.shape.f fVar, long j2, androidx.compose.foundation.c0 c0Var, androidx.compose.runtime.internal.f fVar2, androidx.compose.runtime.m mVar, int i2) {
        long jG;
        if ((i2 & 16) != 0) {
            jG = ((c0) ((androidx.compose.runtime.i0) mVar).k(d0.f5512a)).g();
        } else {
            jG = j2;
        }
        kotlin.jvm.internal.u.c(function0, qVar, true, fVar, jG, d0.b(jG, mVar), (i2 & 64) != 0 ? null : c0Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, fVar2, mVar, 817889280);
    }

    public static final void e(boolean z, Function1 function1, androidx.compose.ui.q qVar, boolean z2, n0 n0Var, androidx.compose.runtime.m mVar, int i2) {
        n0 n0Var2;
        boolean z3;
        androidx.compose.ui.q qVar2;
        Function0 function0;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2118660998);
        int i3 = (i0Var.h(z) ? 4 : 2) | i2 | (i0Var.i(function1) ? 32 : 16) | (i0Var.h(z2) ? Barcode.FORMAT_PDF417 : 1024) | 24576 | (i0Var.g(n0Var) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
            }
            i0Var.t();
            ToggleableState toggleableState = z ? ToggleableState.On : ToggleableState.Off;
            if (function1 != null) {
                i0Var.j0(1809972427);
                boolean z4 = ((i3 & 14) == 4) | ((i3 & 112) == 32);
                Object objU = i0Var.U();
                if (z4 || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new androidx.compose.foundation.selection.h(1, function1, z);
                    i0Var.t0(objU);
                }
                function0 = (Function0) objU;
                i0Var.s(false);
            } else {
                i0Var.j0(1810037123);
                i0Var.s(false);
                function0 = null;
            }
            o(toggleableState, function0, qVar, z2, n0Var, i0Var, i3 & 524160);
            qVar2 = qVar;
            z3 = z2;
            n0Var2 = n0Var;
        } else {
            n0Var2 = n0Var;
            z3 = z2;
            qVar2 = qVar;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new x(z, function1, qVar2, z3, n0Var2, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:102:0x0204  */
    /* JADX WARN: Code duplicated, block: B:109:0x0211  */
    /* JADX WARN: Code duplicated, block: B:110:0x0214  */
    /* JADX WARN: Code duplicated, block: B:112:0x021f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0222  */
    /* JADX WARN: Code duplicated, block: B:116:0x0225  */
    /* JADX WARN: Code duplicated, block: B:117:0x0228  */
    /* JADX WARN: Code duplicated, block: B:119:0x022c  */
    /* JADX WARN: Code duplicated, block: B:120:0x022f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0233  */
    /* JADX WARN: Code duplicated, block: B:124:0x023b  */
    /* JADX WARN: Code duplicated, block: B:125:0x023e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0254  */
    /* JADX WARN: Code duplicated, block: B:131:0x0274  */
    /* JADX WARN: Code duplicated, block: B:133:0x027f  */
    /* JADX WARN: Code duplicated, block: B:140:0x028c  */
    /* JADX WARN: Code duplicated, block: B:141:0x028f  */
    /* JADX WARN: Code duplicated, block: B:143:0x029a  */
    /* JADX WARN: Code duplicated, block: B:145:0x029d  */
    /* JADX WARN: Code duplicated, block: B:148:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:150:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:151:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:153:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:155:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:156:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:158:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:161:0x0311  */
    /* JADX WARN: Code duplicated, block: B:163:0x0315  */
    /* JADX WARN: Code duplicated, block: B:69:0x0138  */
    /* JADX WARN: Code duplicated, block: B:78:0x015d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0176  */
    /* JADX WARN: Code duplicated, block: B:83:0x0181  */
    /* JADX WARN: Code duplicated, block: B:85:0x0187  */
    /* JADX WARN: Code duplicated, block: B:86:0x0192  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:93:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:96:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:97:0x01d5  */
    public static final void f(boolean z, ToggleableState toggleableState, androidx.compose.ui.q qVar, n0 n0Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        float f2;
        float f3;
        float f4;
        androidx.compose.animation.core.b0 b0VarH;
        float f5;
        androidx.compose.animation.core.n1 n1VarG;
        int i4;
        float f6;
        int i5;
        androidx.compose.animation.core.l1 l1VarF;
        androidx.compose.animation.core.w wVar;
        int i6;
        androidx.compose.animation.core.b0 b0VarI;
        androidx.compose.animation.core.w wVar2;
        androidx.compose.animation.core.n1 n1VarG2;
        Object objU;
        androidx.compose.runtime.w0 w0Var;
        w wVar3;
        long j2;
        int i7;
        androidx.compose.runtime.y2 y2VarA;
        int i8;
        long j3;
        Object objW;
        Object obj;
        int i9;
        long j4;
        Object objW2;
        boolean zG;
        Object objU2;
        int i10;
        int i11;
        int i12;
        int i13;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2118895727);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.h(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.e(toggleableState.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(n0Var) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            androidx.compose.animation.core.q1 q1VarJ = androidx.compose.animation.core.u1.j(toggleableState, null, i0Var, (i3 >> 3) & 14, 2);
            androidx.compose.runtime.h1 h1Var = q1VarJ.f2632d;
            androidx.compose.animation.core.v1 v1Var = q1VarJ.f2630a;
            androidx.compose.animation.core.x1 x1Var = androidx.compose.animation.core.c.f2488i;
            ToggleableState toggleableState2 = (ToggleableState) v1Var.h();
            i0Var.j0(-1798345588);
            int[] iArr = b0.f5453a;
            int i14 = iArr[toggleableState2.ordinal()];
            float f7 = 1.0f;
            if (i14 == 1) {
                f2 = 1.0f;
            } else if (i14 != 2) {
                if (i14 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                f2 = 1.0f;
            } else {
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            i0Var.s(false);
            Float fValueOf = Float.valueOf(f2);
            androidx.compose.runtime.w2 w2Var = (androidx.compose.runtime.w2) h1Var;
            ToggleableState toggleableState3 = (ToggleableState) w2Var.getValue();
            i0Var.j0(-1798345588);
            int i15 = iArr[toggleableState3.ordinal()];
            if (i15 == 1) {
                f3 = 1.0f;
            } else if (i15 != 2) {
                if (i15 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                f3 = 1.0f;
            } else {
                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            i0Var.s(false);
            Float fValueOf2 = Float.valueOf(f3);
            androidx.compose.animation.core.l1 l1VarF2 = q1VarJ.f();
            i0Var.j0(-1707702900);
            Object objB = l1VarF2.b();
            ToggleableState toggleableState4 = ToggleableState.Off;
            if (objB == toggleableState4) {
                b0VarH = androidx.compose.animation.core.c.i(100, 0, null, 6);
            } else {
                if (l1VarF2.a() == toggleableState4) {
                    b0VarH = new androidx.compose.animation.core.v0(100);
                } else {
                    f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    b0VarH = androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7);
                }
                i0Var.s(false);
                f5 = f4;
                n1VarG = androidx.compose.animation.core.u1.g(q1VarJ, fValueOf, fValueOf2, b0VarH, x1Var, i0Var, 0);
                ToggleableState toggleableState5 = (ToggleableState) v1Var.h();
                i0Var.j0(-2098942571);
                i4 = iArr[toggleableState5.ordinal()];
                if (i4 != 1 || i4 == 2) {
                    f6 = f5;
                } else {
                    if (i4 != 3) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    f6 = 1.0f;
                }
                i0Var.s(false);
                Float fValueOf3 = Float.valueOf(f6);
                ToggleableState toggleableState6 = (ToggleableState) w2Var.getValue();
                i0Var.j0(-2098942571);
                i5 = iArr[toggleableState6.ordinal()];
                if (i5 != 1 || i5 == 2) {
                    f7 = f5;
                } else if (i5 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                i0Var.s(false);
                Float fValueOf4 = Float.valueOf(f7);
                l1VarF = q1VarJ.f();
                i0Var.j0(1075283605);
                if (l1VarF.b() == toggleableState4) {
                    b0VarI = androidx.compose.animation.core.c.g();
                    wVar = null;
                } else {
                    if (l1VarF.a() == toggleableState4) {
                        b0VarI = new androidx.compose.animation.core.v0(100);
                        wVar = null;
                    } else {
                        wVar = null;
                        i6 = 6;
                        b0VarI = androidx.compose.animation.core.c.i(100, 0, null, 6);
                    }
                    i0Var.s(false);
                    wVar2 = wVar;
                    n1VarG2 = androidx.compose.animation.core.u1.g(q1VarJ, fValueOf3, fValueOf4, b0VarI, x1Var, i0Var, 0);
                    i0Var = i0Var;
                    objU = i0Var.U();
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = new w();
                        i0Var.t0(objU);
                    }
                    wVar3 = (w) objU;
                    n0Var.getClass();
                    i0Var.j0(544656267);
                    if (toggleableState == toggleableState4) {
                        j2 = n0Var.b;
                    } else {
                        j2 = n0Var.f5768a;
                    }
                    if (toggleableState == toggleableState4) {
                        i7 = 100;
                    } else {
                        i7 = 50;
                    }
                    y2VarA = androidx.compose.animation.o1.a(j2, androidx.compose.animation.core.c.i(i7, 0, wVar2, i6), null, i0Var, 0, 12);
                    i0Var.s(false);
                    i0Var.j0(840901029);
                    if (z) {
                        i13 = m0.f5743a[toggleableState.ordinal()];
                        if (i13 != 1 || i13 == 2) {
                            j3 = n0Var.f5769c;
                        } else {
                            if (i13 != 3) {
                                androidx.work.impl.model.p.j();
                                return;
                            }
                            j3 = n0Var.f5770d;
                        }
                    } else {
                        i8 = m0.f5743a[toggleableState.ordinal()];
                        if (i8 != 1) {
                            j3 = n0Var.f5771e;
                        } else if (i8 != 2) {
                            j3 = n0Var.f5773g;
                        } else {
                            if (i8 == 3) {
                                androidx.work.impl.model.p.j();
                                return;
                            }
                            j3 = n0Var.f5772f;
                        }
                    }
                    if (z) {
                        i0Var.j0(-1260886423);
                        if (toggleableState == toggleableState4) {
                            i12 = 100;
                        } else {
                            i12 = 50;
                        }
                        objW = androidx.compose.animation.o1.a(j3, androidx.compose.animation.core.c.i(i12, 0, wVar2, i6), null, i0Var, 0, 12);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-1260705879);
                        objW = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j3), i0Var);
                        i0Var.s(false);
                    }
                    obj = objW;
                    i0Var.s(false);
                    i0Var.j0(-1568341342);
                    if (z) {
                        i11 = m0.f5743a[toggleableState.ordinal()];
                        if (i11 != 1 || i11 == 2) {
                            j4 = n0Var.f5774h;
                        } else {
                            if (i11 != 3) {
                                androidx.work.impl.model.p.j();
                                return;
                            }
                            j4 = n0Var.f5775i;
                        }
                    } else {
                        i9 = m0.f5743a[toggleableState.ordinal()];
                        if (i9 == 1) {
                            j4 = n0Var.f5776j;
                        } else if (i9 != 2) {
                            if (i9 != 3) {
                                androidx.work.impl.model.p.j();
                                return;
                            }
                            j4 = n0Var.f5776j;
                        } else {
                            j4 = n0Var.f5777k;
                        }
                    }
                    if (z) {
                        i0Var.j0(-1801897268);
                        if (toggleableState == toggleableState4) {
                            i10 = 100;
                        } else {
                            i10 = 50;
                        }
                        objW2 = androidx.compose.animation.o1.a(j4, androidx.compose.animation.core.c.i(i10, 0, wVar2, i6), null, i0Var, 0, 12);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-1801716724);
                        objW2 = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j4), i0Var);
                        i0Var.s(false);
                    }
                    i0Var.s(false);
                    androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.n2.k(androidx.compose.foundation.layout.n2.y(qVar, androidx.compose.ui.b.f6882e, 2), 20.0f);
                    zG = i0Var.g(obj) | i0Var.g(objW2) | i0Var.g(y2VarA) | i0Var.g(n1VarG) | i0Var.g(n1VarG2);
                    objU2 = i0Var.U();
                    if (zG || objU2 == w0Var) {
                        objU2 = new z(wVar3, obj, objW2, y2VarA, n1VarG, n1VarG2, 0);
                        i0Var.t0(objU2);
                    }
                    androidx.compose.foundation.f2.c(qVarK, (Function1) objU2, i0Var, 0);
                }
                i6 = 6;
                i0Var.s(false);
                wVar2 = wVar;
                n1VarG2 = androidx.compose.animation.core.u1.g(q1VarJ, fValueOf3, fValueOf4, b0VarI, x1Var, i0Var, 0);
                i0Var = i0Var;
                objU = i0Var.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = new w();
                    i0Var.t0(objU);
                }
                wVar3 = (w) objU;
                n0Var.getClass();
                i0Var.j0(544656267);
                if (toggleableState == toggleableState4) {
                    j2 = n0Var.b;
                } else {
                    j2 = n0Var.f5768a;
                }
                if (toggleableState == toggleableState4) {
                    i7 = 100;
                } else {
                    i7 = 50;
                }
                y2VarA = androidx.compose.animation.o1.a(j2, androidx.compose.animation.core.c.i(i7, 0, wVar2, i6), null, i0Var, 0, 12);
                i0Var.s(false);
                i0Var.j0(840901029);
                if (z) {
                    i13 = m0.f5743a[toggleableState.ordinal()];
                    if (i13 != 1) {
                        j3 = n0Var.f5769c;
                    } else {
                        j3 = n0Var.f5769c;
                    }
                } else {
                    i8 = m0.f5743a[toggleableState.ordinal()];
                    if (i8 != 1) {
                        j3 = n0Var.f5771e;
                    } else if (i8 != 2) {
                        j3 = n0Var.f5773g;
                    } else {
                        if (i8 == 3) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        j3 = n0Var.f5772f;
                    }
                }
                if (z) {
                    i0Var.j0(-1260886423);
                    if (toggleableState == toggleableState4) {
                        i12 = 100;
                    } else {
                        i12 = 50;
                    }
                    objW = androidx.compose.animation.o1.a(j3, androidx.compose.animation.core.c.i(i12, 0, wVar2, i6), null, i0Var, 0, 12);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-1260705879);
                    objW = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j3), i0Var);
                    i0Var.s(false);
                }
                obj = objW;
                i0Var.s(false);
                i0Var.j0(-1568341342);
                if (z) {
                    i11 = m0.f5743a[toggleableState.ordinal()];
                    if (i11 != 1) {
                        j4 = n0Var.f5774h;
                    } else {
                        j4 = n0Var.f5774h;
                    }
                } else {
                    i9 = m0.f5743a[toggleableState.ordinal()];
                    if (i9 == 1) {
                        j4 = n0Var.f5776j;
                    } else if (i9 != 2) {
                        if (i9 != 3) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        j4 = n0Var.f5776j;
                    } else {
                        j4 = n0Var.f5777k;
                    }
                }
                if (z) {
                    i0Var.j0(-1801897268);
                    if (toggleableState == toggleableState4) {
                        i10 = 100;
                    } else {
                        i10 = 50;
                    }
                    objW2 = androidx.compose.animation.o1.a(j4, androidx.compose.animation.core.c.i(i10, 0, wVar2, i6), null, i0Var, 0, 12);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-1801716724);
                    objW2 = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j4), i0Var);
                    i0Var.s(false);
                }
                i0Var.s(false);
                androidx.compose.ui.q qVarK2 = androidx.compose.foundation.layout.n2.k(androidx.compose.foundation.layout.n2.y(qVar, androidx.compose.ui.b.f6882e, 2), 20.0f);
                zG = i0Var.g(obj) | i0Var.g(objW2) | i0Var.g(y2VarA) | i0Var.g(n1VarG) | i0Var.g(n1VarG2);
                objU2 = i0Var.U();
                if (zG) {
                    objU2 = new z(wVar3, obj, objW2, y2VarA, n1VarG, n1VarG2, 0);
                    i0Var.t0(objU2);
                } else {
                    objU2 = new z(wVar3, obj, objW2, y2VarA, n1VarG, n1VarG2, 0);
                    i0Var.t0(objU2);
                }
                androidx.compose.foundation.f2.c(qVarK2, (Function1) objU2, i0Var, 0);
            }
            f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i0Var.s(false);
            f5 = f4;
            n1VarG = androidx.compose.animation.core.u1.g(q1VarJ, fValueOf, fValueOf2, b0VarH, x1Var, i0Var, 0);
            ToggleableState toggleableState7 = (ToggleableState) v1Var.h();
            i0Var.j0(-2098942571);
            i4 = iArr[toggleableState7.ordinal()];
            if (i4 != 1) {
                f6 = f5;
            } else {
                f6 = f5;
            }
            i0Var.s(false);
            Float fValueOf5 = Float.valueOf(f6);
            ToggleableState toggleableState8 = (ToggleableState) w2Var.getValue();
            i0Var.j0(-2098942571);
            i5 = iArr[toggleableState8.ordinal()];
            if (i5 != 1) {
                f7 = f5;
            } else {
                f7 = f5;
            }
            i0Var.s(false);
            Float fValueOf6 = Float.valueOf(f7);
            l1VarF = q1VarJ.f();
            i0Var.j0(1075283605);
            if (l1VarF.b() == toggleableState4) {
                b0VarI = androidx.compose.animation.core.c.g();
                wVar = null;
            } else {
                if (l1VarF.a() == toggleableState4) {
                    b0VarI = new androidx.compose.animation.core.v0(100);
                    wVar = null;
                } else {
                    wVar = null;
                    i6 = 6;
                    b0VarI = androidx.compose.animation.core.c.i(100, 0, null, 6);
                }
                i0Var.s(false);
                wVar2 = wVar;
                n1VarG2 = androidx.compose.animation.core.u1.g(q1VarJ, fValueOf5, fValueOf6, b0VarI, x1Var, i0Var, 0);
                i0Var = i0Var;
                objU = i0Var.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = new w();
                    i0Var.t0(objU);
                }
                wVar3 = (w) objU;
                n0Var.getClass();
                i0Var.j0(544656267);
                if (toggleableState == toggleableState4) {
                    j2 = n0Var.b;
                } else {
                    j2 = n0Var.f5768a;
                }
                if (toggleableState == toggleableState4) {
                    i7 = 100;
                } else {
                    i7 = 50;
                }
                y2VarA = androidx.compose.animation.o1.a(j2, androidx.compose.animation.core.c.i(i7, 0, wVar2, i6), null, i0Var, 0, 12);
                i0Var.s(false);
                i0Var.j0(840901029);
                if (z) {
                    i13 = m0.f5743a[toggleableState.ordinal()];
                    if (i13 != 1) {
                        j3 = n0Var.f5769c;
                    } else {
                        j3 = n0Var.f5769c;
                    }
                } else {
                    i8 = m0.f5743a[toggleableState.ordinal()];
                    if (i8 != 1) {
                        j3 = n0Var.f5771e;
                    } else if (i8 != 2) {
                        j3 = n0Var.f5773g;
                    } else {
                        if (i8 == 3) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        j3 = n0Var.f5772f;
                    }
                }
                if (z) {
                    i0Var.j0(-1260886423);
                    if (toggleableState == toggleableState4) {
                        i12 = 100;
                    } else {
                        i12 = 50;
                    }
                    objW = androidx.compose.animation.o1.a(j3, androidx.compose.animation.core.c.i(i12, 0, wVar2, i6), null, i0Var, 0, 12);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-1260705879);
                    objW = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j3), i0Var);
                    i0Var.s(false);
                }
                obj = objW;
                i0Var.s(false);
                i0Var.j0(-1568341342);
                if (z) {
                    i11 = m0.f5743a[toggleableState.ordinal()];
                    if (i11 != 1) {
                        j4 = n0Var.f5774h;
                    } else {
                        j4 = n0Var.f5774h;
                    }
                } else {
                    i9 = m0.f5743a[toggleableState.ordinal()];
                    if (i9 == 1) {
                        j4 = n0Var.f5776j;
                    } else if (i9 != 2) {
                        if (i9 != 3) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        j4 = n0Var.f5776j;
                    } else {
                        j4 = n0Var.f5777k;
                    }
                }
                if (z) {
                    i0Var.j0(-1801897268);
                    if (toggleableState == toggleableState4) {
                        i10 = 100;
                    } else {
                        i10 = 50;
                    }
                    objW2 = androidx.compose.animation.o1.a(j4, androidx.compose.animation.core.c.i(i10, 0, wVar2, i6), null, i0Var, 0, 12);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-1801716724);
                    objW2 = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j4), i0Var);
                    i0Var.s(false);
                }
                i0Var.s(false);
                androidx.compose.ui.q qVarK3 = androidx.compose.foundation.layout.n2.k(androidx.compose.foundation.layout.n2.y(qVar, androidx.compose.ui.b.f6882e, 2), 20.0f);
                zG = i0Var.g(obj) | i0Var.g(objW2) | i0Var.g(y2VarA) | i0Var.g(n1VarG) | i0Var.g(n1VarG2);
                objU2 = i0Var.U();
                if (zG) {
                    objU2 = new z(wVar3, obj, objW2, y2VarA, n1VarG, n1VarG2, 0);
                    i0Var.t0(objU2);
                } else {
                    objU2 = new z(wVar3, obj, objW2, y2VarA, n1VarG, n1VarG2, 0);
                    i0Var.t0(objU2);
                }
                androidx.compose.foundation.f2.c(qVarK3, (Function1) objU2, i0Var, 0);
            }
            i6 = 6;
            i0Var.s(false);
            wVar2 = wVar;
            n1VarG2 = androidx.compose.animation.core.u1.g(q1VarJ, fValueOf5, fValueOf6, b0VarI, x1Var, i0Var, 0);
            i0Var = i0Var;
            objU = i0Var.U();
            w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = new w();
                i0Var.t0(objU);
            }
            wVar3 = (w) objU;
            n0Var.getClass();
            i0Var.j0(544656267);
            if (toggleableState == toggleableState4) {
                j2 = n0Var.b;
            } else {
                j2 = n0Var.f5768a;
            }
            if (toggleableState == toggleableState4) {
                i7 = 100;
            } else {
                i7 = 50;
            }
            y2VarA = androidx.compose.animation.o1.a(j2, androidx.compose.animation.core.c.i(i7, 0, wVar2, i6), null, i0Var, 0, 12);
            i0Var.s(false);
            i0Var.j0(840901029);
            if (z) {
                i13 = m0.f5743a[toggleableState.ordinal()];
                if (i13 != 1) {
                    j3 = n0Var.f5769c;
                } else {
                    j3 = n0Var.f5769c;
                }
            } else {
                i8 = m0.f5743a[toggleableState.ordinal()];
                if (i8 != 1) {
                    j3 = n0Var.f5771e;
                } else if (i8 != 2) {
                    j3 = n0Var.f5773g;
                } else {
                    if (i8 == 3) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    j3 = n0Var.f5772f;
                }
            }
            if (z) {
                i0Var.j0(-1260886423);
                if (toggleableState == toggleableState4) {
                    i12 = 100;
                } else {
                    i12 = 50;
                }
                objW = androidx.compose.animation.o1.a(j3, androidx.compose.animation.core.c.i(i12, 0, wVar2, i6), null, i0Var, 0, 12);
                i0Var.s(false);
            } else {
                i0Var.j0(-1260705879);
                objW = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j3), i0Var);
                i0Var.s(false);
            }
            obj = objW;
            i0Var.s(false);
            i0Var.j0(-1568341342);
            if (z) {
                i11 = m0.f5743a[toggleableState.ordinal()];
                if (i11 != 1) {
                    j4 = n0Var.f5774h;
                } else {
                    j4 = n0Var.f5774h;
                }
            } else {
                i9 = m0.f5743a[toggleableState.ordinal()];
                if (i9 == 1) {
                    j4 = n0Var.f5776j;
                } else if (i9 != 2) {
                    if (i9 != 3) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    j4 = n0Var.f5776j;
                } else {
                    j4 = n0Var.f5777k;
                }
            }
            if (z) {
                i0Var.j0(-1801897268);
                if (toggleableState == toggleableState4) {
                    i10 = 100;
                } else {
                    i10 = 50;
                }
                objW2 = androidx.compose.animation.o1.a(j4, androidx.compose.animation.core.c.i(i10, 0, wVar2, i6), null, i0Var, 0, 12);
                i0Var.s(false);
            } else {
                i0Var.j0(-1801716724);
                objW2 = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j4), i0Var);
                i0Var.s(false);
            }
            i0Var.s(false);
            androidx.compose.ui.q qVarK4 = androidx.compose.foundation.layout.n2.k(androidx.compose.foundation.layout.n2.y(qVar, androidx.compose.ui.b.f6882e, 2), 20.0f);
            zG = i0Var.g(obj) | i0Var.g(objW2) | i0Var.g(y2VarA) | i0Var.g(n1VarG) | i0Var.g(n1VarG2);
            objU2 = i0Var.U();
            if (zG) {
                objU2 = new z(wVar3, obj, objW2, y2VarA, n1VarG, n1VarG2, 0);
                i0Var.t0(objU2);
            } else {
                objU2 = new z(wVar3, obj, objW2, y2VarA, n1VarG, n1VarG2, 0);
                i0Var.t0(objU2);
            }
            androidx.compose.foundation.f2.c(qVarK4, (Function1) objU2, i0Var, 0);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new a0(toggleableState, qVar, z, n0Var, i2, 0);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void g(final p3 p3Var, androidx.compose.ui.q qVar, kotlin.jvm.functions.c cVar, androidx.compose.runtime.m mVar, int i2) {
        boolean z;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1354335728);
        int i3 = (i2 & 6) == 0 ? ((i2 & 8) == 0 ? i0Var.g(p3Var) : i0Var.i(p3Var) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(cVar) ? 256 : 128;
        }
        boolean z2 = true;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            Object objU = i0Var.U();
            Object obj = objU;
            if (objU == androidx.compose.runtime.l.f6605a) {
                h1 h1Var = new h1();
                h1Var.f5629a = new Object();
                h1Var.b = new ArrayList();
                i0Var.t0(h1Var);
                obj = h1Var;
            }
            final h1 h1Var2 = (h1) obj;
            final String strR = r(i0Var, 7);
            Object obj2 = h1Var2.f5629a;
            ArrayList arrayList = h1Var2.b;
            if (Intrinsics.e(p3Var, obj2)) {
                z = true;
                i0Var.j0(95881138);
                i0Var.s(false);
            } else {
                i0Var.j0(93279711);
                h1Var2.f5629a = p3Var;
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    arrayList2.add((p3) ((g1) arrayList.get(i4)).f5607a);
                }
                final ArrayList arrayList3 = new ArrayList(arrayList2);
                if (!arrayList3.contains(p3Var)) {
                    arrayList3.add(p3Var);
                }
                arrayList.clear();
                ArrayList arrayListA = androidx.compose.ui.util.a.a(arrayList3);
                int size2 = arrayListA.size();
                int i5 = 0;
                while (i5 < size2) {
                    final p3 p3Var2 = (p3) arrayListA.get(i5);
                    arrayList.add(new g1(p3Var2, androidx.compose.runtime.internal.g.d(-1032415134, new kotlin.jvm.functions.c() { // from class: androidx.compose.material.n3
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            Boolean bool;
                            Object snackbarHostKt$animatedOpacity$2$1;
                            Function2 function2 = (Function2) obj3;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj4;
                            int iIntValue = ((Integer) obj5).intValue();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((androidx.compose.runtime.i0) mVar2).i(function2) ? 4 : 2;
                            }
                            int i6 = 1;
                            androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                            if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                p3 p3Var3 = p3Var2;
                                boolean zE = Intrinsics.e(p3Var3, p3Var);
                                int i7 = zE ? 150 : 75;
                                int i8 = (!zE || androidx.compose.ui.util.a.a(arrayList3).size() == 1) ? 0 : 75;
                                androidx.compose.animation.core.w1 w1Var = new androidx.compose.animation.core.w1(i7, i8, androidx.compose.animation.core.a0.f2464d);
                                boolean zI = i0Var2.i(p3Var3);
                                h1 h1Var3 = h1Var2;
                                boolean zI2 = zI | i0Var2.i(h1Var3);
                                Object objU2 = i0Var2.U();
                                androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                                if (zI2 || objU2 == w0Var) {
                                    objU2 = new a1(1, p3Var3, h1Var3);
                                    i0Var2.t0(objU2);
                                }
                                Function0 function0 = (Function0) objU2;
                                Object objU3 = i0Var2.U();
                                if (objU3 == w0Var) {
                                    objU3 = androidx.compose.animation.core.c.a(!zE ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    i0Var2.t0(objU3);
                                }
                                androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU3;
                                Boolean boolValueOf = Boolean.valueOf(zE);
                                boolean zI3 = i0Var2.i(bVar) | i0Var2.h(zE) | i0Var2.i(w1Var) | i0Var2.g(function0);
                                Object objU4 = i0Var2.U();
                                if (zI3 || objU4 == w0Var) {
                                    bool = boolValueOf;
                                    snackbarHostKt$animatedOpacity$2$1 = new SnackbarHostKt$animatedOpacity$2$1(bVar, zE, w1Var, function0, null);
                                    i0Var2.t0(snackbarHostKt$animatedOpacity$2$1);
                                } else {
                                    snackbarHostKt$animatedOpacity$2$1 = objU4;
                                    bool = boolValueOf;
                                }
                                androidx.compose.runtime.j.g(i0Var2, bool, (Function2) snackbarHostKt$animatedOpacity$2$1);
                                androidx.compose.animation.core.j jVar = bVar.f2472c;
                                androidx.compose.animation.core.w1 w1Var2 = new androidx.compose.animation.core.w1(i7, i8, androidx.compose.animation.core.a0.f2462a);
                                Object objU5 = i0Var2.U();
                                if (objU5 == w0Var) {
                                    objU5 = androidx.compose.animation.core.c.a(zE ? 0.8f : 1.0f);
                                    i0Var2.t0(objU5);
                                }
                                androidx.compose.animation.core.b bVar2 = (androidx.compose.animation.core.b) objU5;
                                Boolean boolValueOf2 = Boolean.valueOf(zE);
                                boolean zI4 = i0Var2.i(bVar2) | i0Var2.h(zE) | i0Var2.i(w1Var2);
                                Object objU6 = i0Var2.U();
                                if (zI4 || objU6 == w0Var) {
                                    objU6 = new SnackbarHostKt$animatedScale$1$1(bVar2, zE, w1Var2, null);
                                    i0Var2.t0(objU6);
                                }
                                androidx.compose.runtime.j.g(i0Var2, boolValueOf2, (Function2) objU6);
                                androidx.compose.animation.core.j jVar2 = bVar2.f2472c;
                                androidx.compose.ui.q qVarI = androidx.compose.ui.graphics.i0.i(((Number) ((androidx.compose.runtime.w2) jVar2.b).getValue()).floatValue(), ((Number) ((androidx.compose.runtime.w2) jVar2.b).getValue()).floatValue(), ((Number) ((androidx.compose.runtime.w2) jVar.b).getValue()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 131064);
                                boolean zH = i0Var2.h(zE);
                                String str = strR;
                                boolean zG = zH | i0Var2.g(str) | i0Var2.i(p3Var3);
                                Object objU7 = i0Var2.U();
                                if (zG || objU7 == w0Var) {
                                    objU7 = new androidx.compose.foundation.pager.s(zE, str, p3Var3, i6);
                                    i0Var2.t0(objU7);
                                }
                                androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarI, false, (Function1) objU7);
                                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                                int iJ = androidx.compose.runtime.t.j(i0Var2);
                                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarB);
                                androidx.compose.ui.node.g.N0.getClass();
                                Function0 function1 = androidx.compose.ui.node.f.b;
                                i0Var2.n0();
                                if (i0Var2.S) {
                                    i0Var2.l(function1);
                                } else {
                                    i0Var2.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                                Function2 function3 = androidx.compose.ui.node.f.f7800j;
                                if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ))) {
                                    defpackage.w.A(iJ, i0Var2, iJ, function3);
                                }
                                androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                                function2.invoke(i0Var2, Integer.valueOf(iIntValue & 14));
                                i0Var2.s(true);
                            } else {
                                i0Var2.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var)));
                    i5++;
                    z2 = z2;
                }
                z = z2;
                i0Var.s(false);
            }
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iJ = androidx.compose.runtime.t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            Function2 function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                defpackage.w.A(iJ, i0Var, iJ, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.runtime.y1 y1VarE = i0Var.E();
            if (y1VarE == null) {
                defpackage.e.f("no recompose scope found");
                return;
            }
            y1VarE.b |= 1;
            h1Var2.f5630c = y1VarE;
            i0Var.j0(-1757732554);
            int size3 = arrayList.size();
            for (int i6 = 0; i6 < size3; i6++) {
                g1 g1Var = (g1) arrayList.get(i6);
                p3 p3Var3 = (p3) g1Var.f5607a;
                androidx.compose.runtime.internal.f fVar = g1Var.b;
                i0Var.g0(-1515535286, p3Var3);
                fVar.invoke(androidx.compose.runtime.internal.g.d(2017516783, new d(6, cVar, p3Var3), i0Var), i0Var, 6);
                i0Var.s(false);
            }
            i0Var.s(false);
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(p3Var, qVar, cVar, i2, 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0048  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:50:0x010b  */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    public static final void h(Function0 function0, androidx.compose.ui.q qVar, boolean z, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        androidx.compose.ui.q qVar2;
        int i5;
        boolean z2;
        boolean z3;
        androidx.compose.ui.q qVar3;
        androidx.compose.runtime.y1 y1VarW;
        androidx.compose.ui.q qVar4;
        int iJ;
        Function0 function1;
        Function2 function2;
        int i6;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1316660641);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.i(function0) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i7 = i3 & 2;
        if (i7 == 0) {
            if ((i2 & 48) == 0) {
                qVar2 = qVar;
                i4 |= i0Var.g(qVar2) ? 32 : 16;
            }
            i5 = i4 | 3456;
            if ((i2 & 24576) == 0) {
                if (i0Var.i(fVar)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i5 |= i6;
            }
            if ((i5 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var.Z(i5 & 1, z2)) {
                if (i7 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                androidx.compose.runtime.z2 z2Var = m1.f5744a;
                androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVar4.then(r1.b), null, y2.a(24.0f, 4, 0L, false), true, null, new androidx.compose.ui.semantics.k(0), function0, 8);
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                iJ = androidx.compose.runtime.t.j(i0Var);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarI);
                androidx.compose.ui.node.g.N0.getClass();
                function1 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                function2 = androidx.compose.ui.node.f.f7800j;
                if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                    defpackage.w.A(iJ, i0Var, iJ, function2);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                i0Var.j0(-1874697310);
                androidx.compose.runtime.x xVar = g0.f5606a;
                float fFloatValue = ((Number) i0Var.k(xVar)).floatValue();
                i0Var.s(false);
                androidx.compose.runtime.j.a(xVar.a(Float.valueOf(fFloatValue)), fVar, i0Var, ((i5 >> 9) & 112) | 8);
                i0Var.s(true);
                qVar3 = qVar4;
                z3 = true;
            } else {
                i0Var.c0();
                z3 = z;
                qVar3 = qVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new androidx.compose.foundation.layout.x(function0, qVar3, z3, fVar, i2, i3);
            }
        }
        i4 |= 48;
        qVar2 = qVar;
        i5 = i4 | 3456;
        if ((i2 & 24576) == 0) {
            if (i0Var.i(fVar)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i5 |= i6;
        }
        if ((i5 & 9363) != 9362) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i0Var.Z(i5 & 1, z2)) {
            if (i7 != 0) {
                qVar4 = androidx.compose.ui.n.b;
            } else {
                qVar4 = qVar2;
            }
            androidx.compose.runtime.z2 z2Var2 = m1.f5744a;
            androidx.compose.ui.q qVarI2 = androidx.compose.foundation.p.i(qVar4.then(r1.b), null, y2.a(24.0f, 4, 0L, false), true, null, new androidx.compose.ui.semantics.k(0), function0, 8);
            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            iJ = androidx.compose.runtime.t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarI2);
            androidx.compose.ui.node.g.N0.getClass();
            function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
            function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S) {
                defpackage.w.A(iJ, i0Var, iJ, function2);
            } else {
                defpackage.w.A(iJ, i0Var, iJ, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(-1874697310);
            androidx.compose.runtime.x xVar2 = g0.f5606a;
            float fFloatValue2 = ((Number) i0Var.k(xVar2)).floatValue();
            i0Var.s(false);
            androidx.compose.runtime.j.a(xVar2.a(Float.valueOf(fFloatValue2)), fVar, i0Var, ((i5 >> 9) & 112) | 8);
            i0Var.s(true);
            qVar3 = qVar4;
            z3 = true;
        } else {
            i0Var.c0();
            z3 = z;
            qVar3 = qVar2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.layout.x(function0, qVar3, z3, fVar, i2, i3);
        }
    }

    public static final void i(c0 c0Var, r5 r5Var, k3 k3Var, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        c0 c0Var2;
        int i4;
        androidx.compose.runtime.internal.f fVar2;
        k3 k3Var2;
        k3 k3Var3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(53836214);
        if ((i2 & 6) == 0) {
            if ((i3 & 1) == 0) {
                c0Var2 = c0Var;
                int i5 = i0Var.g(c0Var2) ? 4 : 2;
                i4 = i5 | i2;
            } else {
                c0Var2 = c0Var;
            }
            i4 = i5 | i2;
        } else {
            c0Var2 = c0Var;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.g(r5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= i0Var.i(fVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            i0Var.e0();
            if ((i2 & 1) == 0 || i0Var.F()) {
                if ((i3 & 1) != 0) {
                    c0Var2 = (c0) i0Var.k(d0.f5512a);
                }
                k3Var3 = (k3) i0Var.k(l3.f5724a);
            } else {
                i0Var.c0();
                k3Var3 = k3Var;
            }
            i0Var.t();
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                c0 c0Var3 = new c0(c0Var2.d(), c0Var2.e(), c0Var2.f(), ((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) c0Var2.f5477d).getValue()).f7017a, c0Var2.a(), c0Var2.g(), c0Var2.b(), ((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) c0Var2.f5481h).getValue()).f7017a, ((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) c0Var2.f5482i).getValue()).f7017a, ((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) c0Var2.f5483j).getValue()).f7017a, c0Var2.c(), ((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) c0Var2.f5485l).getValue()).f7017a, c0Var2.h());
                i0Var.t0(c0Var3);
                objU = c0Var3;
            }
            c0 c0Var4 = (c0) objU;
            androidx.compose.runtime.z2 z2Var = d0.f5512a;
            ((androidx.compose.runtime.w2) c0Var4.f5475a).setValue(new androidx.compose.ui.graphics.a0(c0Var2.d()));
            ((androidx.compose.runtime.w2) c0Var4.b).setValue(new androidx.compose.ui.graphics.a0(c0Var2.e()));
            ((androidx.compose.runtime.w2) c0Var4.f5476c).setValue(new androidx.compose.ui.graphics.a0(c0Var2.f()));
            ((androidx.compose.runtime.w2) c0Var4.f5477d).setValue(new androidx.compose.ui.graphics.a0(((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) c0Var2.f5477d).getValue()).f7017a));
            ((androidx.compose.runtime.w2) c0Var4.f5478e).setValue(new androidx.compose.ui.graphics.a0(c0Var2.a()));
            ((androidx.compose.runtime.w2) c0Var4.f5479f).setValue(new androidx.compose.ui.graphics.a0(c0Var2.g()));
            ((androidx.compose.runtime.w2) c0Var4.f5480g).setValue(new androidx.compose.ui.graphics.a0(c0Var2.b()));
            ((androidx.compose.runtime.w2) c0Var4.f5481h).setValue(new androidx.compose.ui.graphics.a0(((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) c0Var2.f5481h).getValue()).f7017a));
            ((androidx.compose.runtime.w2) c0Var4.f5482i).setValue(new androidx.compose.ui.graphics.a0(((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) c0Var2.f5482i).getValue()).f7017a));
            ((androidx.compose.runtime.w2) c0Var4.f5483j).setValue(new androidx.compose.ui.graphics.a0(((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) c0Var2.f5483j).getValue()).f7017a));
            ((androidx.compose.runtime.w2) c0Var4.f5484k).setValue(new androidx.compose.ui.graphics.a0(c0Var2.c()));
            ((androidx.compose.runtime.w2) c0Var4.f5485l).setValue(new androidx.compose.ui.graphics.a0(((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) c0Var2.f5485l).getValue()).f7017a));
            ((androidx.compose.runtime.w2) c0Var4.f5486m).setValue(Boolean.valueOf(c0Var2.h()));
            z2 z2VarA = y2.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 7, 0L, false);
            long jD = c0Var4.d();
            long jA = c0Var4.a();
            i0Var.j0(-2060762245);
            long jA2 = d0.a(c0Var4, jA);
            long j2 = jA2 != 16 ? jA2 : ((androidx.compose.ui.graphics.a0) i0Var.k(i0.f5646a)).f7017a;
            i0Var.s(false);
            long j3 = ((androidx.compose.ui.graphics.a0) i0Var.k(i0.f5646a)).f7017a;
            long jC = androidx.compose.ui.graphics.a0.c((!((c0) i0Var.k(d0.f5512a)).h() ? ((double) androidx.compose.ui.graphics.i0.l(j3)) < 0.5d : ((double) androidx.compose.ui.graphics.i0.l(j3)) > 0.5d) ? 0.6f : 0.74f, j2, 14);
            boolean zF = i0Var.f(jD) | i0Var.f(jA) | i0Var.f(jC);
            Object objU2 = i0Var.U();
            float f2 = 1.0f;
            if (zF || objU2 == w0Var) {
                long jD2 = c0Var4.d();
                float fM = l.m(jD, 0.4f, jC, jA);
                float fM2 = l.m(jD, 0.2f, jC, jA);
                float f3 = 0.4f;
                if (fM < 4.5f) {
                    if (fM2 >= 4.5f) {
                        float f4 = 0.2f;
                        float f5 = 0.4f;
                        for (int i6 = 0; i6 < 7; i6++) {
                            float fM3 = (l.m(jD, f3, jC, jA) / 4.5f) - 1.0f;
                            if (r9 <= fM3 && fM3 <= 0.01f) {
                                break;
                            }
                            if (fM3 < 0) {
                                f5 = f3;
                            } else {
                                f4 = f3;
                            }
                            f3 = (f5 + f4) / 2.0f;
                        }
                    } else {
                        f3 = 0.2f;
                    }
                }
                objU2 = new androidx.compose.foundation.text.selection.c1(jD2, androidx.compose.ui.graphics.a0.c(f3, jD, 14));
                i0Var.t0(objU2);
            }
            androidx.compose.foundation.text.selection.c1 c1Var = (androidx.compose.foundation.text.selection.c1) objU2;
            androidx.compose.runtime.z2 z2Var2 = d0.f5512a;
            androidx.compose.runtime.w1 w1VarA = z2Var2.a(c0Var4);
            androidx.compose.runtime.x xVar = g0.f5606a;
            long j4 = ((androidx.compose.ui.graphics.a0) i0Var.k(i0.f5646a)).f7017a;
            if (!((c0) i0Var.k(z2Var2)).h() ? androidx.compose.ui.graphics.i0.l(j4) >= 0.5d : androidx.compose.ui.graphics.i0.l(j4) <= 0.5d) {
                f2 = 0.87f;
            }
            androidx.compose.runtime.w1[] w1VarArr = {w1VarA, xVar.a(Float.valueOf(f2)), androidx.compose.foundation.e1.f3031a.a(z2VarA), l3.f5724a.a(k3Var3), androidx.compose.foundation.text.selection.d1.f5144a.a(c1Var), s5.b.a(r5Var)};
            fVar2 = fVar;
            androidx.compose.runtime.j.b(w1VarArr, androidx.compose.runtime.internal.g.d(496803446, new d(2, r5Var, fVar2), i0Var), i0Var, 56);
            k3Var2 = k3Var3;
        } else {
            fVar2 = fVar;
            i0Var.c0();
            k3Var2 = k3Var;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q1(c0Var2, r5Var, k3Var2, fVar2, i2, i3, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x010a  */
    /* JADX WARN: Code duplicated, block: B:40:0x010e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0129  */
    /* JADX WARN: Code duplicated, block: B:49:0x014a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0162  */
    /* JADX WARN: Code duplicated, block: B:53:0x0164  */
    /* JADX WARN: Code duplicated, block: B:56:0x018c  */
    /* JADX WARN: Code duplicated, block: B:59:0x019e  */
    /* JADX WARN: Code duplicated, block: B:61:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:74:0x020c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0223  */
    /* JADX WARN: Code duplicated, block: B:79:0x0235  */
    public static final void j(final androidx.compose.runtime.internal.f fVar, androidx.compose.ui.q qVar, final g2 g2Var, final boolean z, androidx.compose.ui.graphics.z0 z0Var, float f2, final long j2, long j3, final long j4, androidx.compose.runtime.internal.f fVar2, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.internal.f fVar3;
        final androidx.compose.ui.q qVar2;
        final androidx.compose.ui.graphics.z0 z0Var2;
        final float f3;
        final long j5;
        androidx.compose.ui.graphics.z0 z0Var3;
        float f4;
        long jB;
        int i3;
        androidx.compose.ui.q qVar3;
        Orientation orientation;
        int iJ;
        boolean zI;
        Object objU;
        q qVar4;
        Object value;
        ModalBottomSheetValue modalBottomSheetValue;
        boolean z2;
        Orientation orientation2;
        boolean z3;
        androidx.compose.ui.q qVarA;
        q qVar5;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean zI2;
        Object objU2;
        boolean zG;
        Object objU3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-336264970);
        int i4 = i2 | 48 | (i0Var.i(g2Var) ? 256 : 128) | 4268032 | (i0Var.f(j4) ? 67108864 : 33554432);
        if (i0Var.Z(i4 & 1, (306783379 & i4) != 306783378)) {
            i0Var.e0();
            int i5 = i2 & 1;
            androidx.compose.ui.q qVarB = androidx.compose.ui.n.b;
            if (i5 == 0 || i0Var.F()) {
                z0Var3 = ((k3) i0Var.k(l3.f5724a)).f5713c;
                androidx.compose.animation.core.w1 w1Var = t1.f5983a;
                f4 = 16.0f;
                jB = d0.b(j2, i0Var);
                i3 = i4 & (-29876225);
                qVar3 = qVarB;
            } else {
                i0Var.c0();
                z0Var3 = z0Var;
                f4 = f2;
                jB = j3;
                i3 = i4 & (-29876225);
                qVar3 = qVar;
            }
            i0Var.t();
            Object objU4 = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU4 == w0Var) {
                objU4 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var);
                i0Var.t0(objU4);
            }
            kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) objU4;
            Orientation orientation3 = Orientation.Vertical;
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iJ2 = androidx.compose.runtime.t.j(i0Var);
            androidx.compose.ui.graphics.z0 z0Var4 = z0Var3;
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            int i6 = i3;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar3);
            androidx.compose.ui.node.g.N0.getClass();
            androidx.compose.ui.q qVar6 = qVar3;
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S) {
                orientation = orientation3;
            } else {
                orientation = orientation3;
                if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iJ2))) {
                }
                Function2 function5 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD, function5);
                androidx.compose.foundation.layout.k0 k0Var = androidx.compose.foundation.layout.n2.f3607c;
                androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                iJ = androidx.compose.runtime.t.j(i0Var);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, k0Var);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                    defpackage.w.A(iJ, i0Var, iJ, function4);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
                androidx.compose.runtime.internal.f fVar4 = fVar2;
                fVar4.invoke(i0Var, 6);
                zI = i0Var.i(g2Var) | i0Var.i(d0Var);
                objU = i0Var.U();
                if (zI || objU == w0Var) {
                    objU = new u1(g2Var, d0Var, 3);
                    i0Var.t0(objU);
                }
                Function0 function1 = (Function0) objU;
                qVar4 = g2Var.f5608a;
                value = qVar4.f5862h.getValue();
                modalBottomSheetValue = ModalBottomSheetValue.Hidden;
                if (value != modalBottomSheetValue) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                orientation2 = orientation;
                k((i6 >> 24) & 14, j4, i0Var, function1, z2);
                i0Var.s(true);
                androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(androidx.compose.foundation.layout.n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 640.0f, 1, androidx.compose.foundation.layout.w.f3660a.a(qVarB, androidx.compose.ui.b.b)), 1.0f);
                if (z) {
                    i0Var.j0(351375666);
                    zG = i0Var.g(qVar4);
                    objU3 = i0Var.U();
                    if (zG || objU3 == w0Var) {
                        objU3 = new a2(qVar4, orientation2);
                        i0Var.t0(objU3);
                    }
                    qVarA = androidx.compose.ui.input.nestedscroll.d.a(qVarB, (androidx.compose.ui.input.nestedscroll.a) objU3, null);
                    z3 = false;
                    i0Var.s(false);
                } else {
                    z3 = false;
                    i0Var.j0(1258275768);
                    i0Var.s(false);
                    qVarA = qVarB;
                }
                androidx.compose.ui.q qVarThen = qVarE.then(qVarA).then(new w0(qVar4, new androidx.compose.animation.core.g0(g2Var, 9), orientation2));
                qVar5 = g2Var.f5608a;
                if (z || ((androidx.compose.runtime.w2) qVar5.f5861g).getValue() == modalBottomSheetValue) {
                    z4 = z3;
                } else {
                    z4 = true;
                }
                if (((androidx.compose.runtime.w2) qVar5.f5866l).getValue() != null) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                z6 = z3;
                androidx.compose.ui.q qVarThen2 = qVarThen.then(new androidx.compose.foundation.gestures.z(qVar5.f5860f, orientation2, z4, z5, androidx.compose.foundation.gestures.a0.f3338a, new AnchoredDraggableKt$anchoredDraggable$1(qVar5, null), z6));
                if (z) {
                    i0Var.j0(352377090);
                    zI2 = i0Var.i(g2Var) | i0Var.i(d0Var);
                    objU2 = i0Var.U();
                    if (zI2 || objU2 == w0Var) {
                        objU2 = new w1(z6 ? 1 : 0, g2Var, d0Var);
                        i0Var.t0(objU2);
                    }
                    qVarB = androidx.compose.ui.semantics.r.b(qVarB, z6, (Function1) objU2);
                    i0Var.s(z6);
                } else {
                    i0Var.j0(1258354200);
                    i0Var.s(z6);
                }
                z0Var2 = z0Var4;
                float f5 = f4;
                long j6 = jB;
                kotlin.jvm.internal.u.b(qVarThen2.then(qVarB), z0Var2, j2, j6, null, f5, androidx.compose.runtime.internal.g.d(-1557535116, new androidx.compose.foundation.layout.s0(fVar, 4), i0Var), i0Var, 1573248, 16);
                i0Var = i0Var;
                i0Var.s(true);
                j5 = j6;
                f3 = f5;
                qVar2 = qVar6;
                fVar3 = fVar4;
            }
            defpackage.w.A(iJ2, i0Var, iJ2, function4);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            androidx.compose.foundation.layout.k0 k0Var2 = androidx.compose.foundation.layout.n2.f3607c;
            androidx.compose.ui.layout.z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, false);
            iJ = androidx.compose.runtime.t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, k0Var2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD3, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            if (i0Var.S) {
                defpackage.w.A(iJ, i0Var, iJ, function4);
            } else {
                defpackage.w.A(iJ, i0Var, iJ, function4);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            androidx.compose.runtime.internal.f fVar5 = fVar2;
            fVar5.invoke(i0Var, 6);
            zI = i0Var.i(g2Var) | i0Var.i(d0Var);
            objU = i0Var.U();
            if (zI) {
                objU = new u1(g2Var, d0Var, 3);
                i0Var.t0(objU);
            } else {
                objU = new u1(g2Var, d0Var, 3);
                i0Var.t0(objU);
            }
            Function0 function7 = (Function0) objU;
            qVar4 = g2Var.f5608a;
            value = qVar4.f5862h.getValue();
            modalBottomSheetValue = ModalBottomSheetValue.Hidden;
            if (value != modalBottomSheetValue) {
                z2 = true;
            } else {
                z2 = false;
            }
            orientation2 = orientation;
            k((i6 >> 24) & 14, j4, i0Var, function7, z2);
            i0Var.s(true);
            androidx.compose.ui.q qVarE2 = androidx.compose.foundation.layout.n2.e(androidx.compose.foundation.layout.n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 640.0f, 1, androidx.compose.foundation.layout.w.f3660a.a(qVarB, androidx.compose.ui.b.b)), 1.0f);
            if (z) {
                i0Var.j0(351375666);
                zG = i0Var.g(qVar4);
                objU3 = i0Var.U();
                if (zG) {
                    objU3 = new a2(qVar4, orientation2);
                    i0Var.t0(objU3);
                } else {
                    objU3 = new a2(qVar4, orientation2);
                    i0Var.t0(objU3);
                }
                qVarA = androidx.compose.ui.input.nestedscroll.d.a(qVarB, (androidx.compose.ui.input.nestedscroll.a) objU3, null);
                z3 = false;
                i0Var.s(false);
            } else {
                z3 = false;
                i0Var.j0(1258275768);
                i0Var.s(false);
                qVarA = qVarB;
            }
            androidx.compose.ui.q qVarThen3 = qVarE2.then(qVarA).then(new w0(qVar4, new androidx.compose.animation.core.g0(g2Var, 9), orientation2));
            qVar5 = g2Var.f5608a;
            if (z) {
                z4 = z3;
            } else {
                z4 = z3;
            }
            if (((androidx.compose.runtime.w2) qVar5.f5866l).getValue() != null) {
                z5 = true;
            } else {
                z5 = z3;
            }
            z6 = z3;
            androidx.compose.ui.q qVarThen4 = qVarThen3.then(new androidx.compose.foundation.gestures.z(qVar5.f5860f, orientation2, z4, z5, androidx.compose.foundation.gestures.a0.f3338a, new AnchoredDraggableKt$anchoredDraggable$1(qVar5, null), z6));
            if (z) {
                i0Var.j0(352377090);
                zI2 = i0Var.i(g2Var) | i0Var.i(d0Var);
                objU2 = i0Var.U();
                if (zI2) {
                    objU2 = new w1(z6 ? 1 : 0, g2Var, d0Var);
                    i0Var.t0(objU2);
                } else {
                    objU2 = new w1(z6 ? 1 : 0, g2Var, d0Var);
                    i0Var.t0(objU2);
                }
                qVarB = androidx.compose.ui.semantics.r.b(qVarB, z6, (Function1) objU2);
                i0Var.s(z6);
            } else {
                i0Var.j0(1258354200);
                i0Var.s(z6);
            }
            z0Var2 = z0Var4;
            float f6 = f4;
            long j7 = jB;
            kotlin.jvm.internal.u.b(qVarThen4.then(qVarB), z0Var2, j2, j7, null, f6, androidx.compose.runtime.internal.g.d(-1557535116, new androidx.compose.foundation.layout.s0(fVar, 4), i0Var), i0Var, 1573248, 16);
            i0Var = i0Var;
            i0Var.s(true);
            j5 = j7;
            f3 = f6;
            qVar2 = qVar6;
            fVar3 = fVar5;
        } else {
            fVar3 = fVar2;
            i0Var.c0();
            qVar2 = qVar;
            z0Var2 = z0Var;
            f3 = f2;
            j5 = j3;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final androidx.compose.runtime.internal.f fVar6 = fVar3;
            y1VarW.f6839d = new Function2(qVar2, g2Var, z, z0Var2, f3, j2, j5, j4, fVar6, i2) { // from class: androidx.compose.material.x1
                public final /* synthetic */ androidx.compose.ui.q b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ g2 f6064c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f6065d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.graphics.z0 f6066e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ float f6067f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ long f6068g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ long f6069h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ long f6070i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.runtime.internal.f f6071j;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(806882823);
                    f0.j(this.f6063a, this.b, this.f6064c, this.f6065d, this.f6066e, this.f6067f, this.f6068g, this.f6069h, this.f6070i, this.f6071j, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void k(int i2, long j2, androidx.compose.runtime.m mVar, Function0 function0, boolean z) {
        int i3;
        boolean z2;
        Object obj;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-526532668);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.f(j2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.h(z) ? 256 : 128;
        }
        int i4 = 0;
        if (!i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            i0Var.c0();
        } else if (j2 != 16) {
            i0Var.j0(-714029408);
            androidx.compose.runtime.y2 y2VarB = androidx.compose.animation.core.e.b(z ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.animation.core.w1(0, (androidx.compose.animation.core.w) null, 7), null, null, i0Var, 48, 28);
            String strR = r(i0Var, 2);
            androidx.compose.ui.q qVarB = androidx.compose.ui.n.b;
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z) {
                i0Var.j0(-713811509);
                int i5 = i3 & 112;
                boolean z3 = i5 == 32;
                Object objU = i0Var.U();
                Object obj2 = objU;
                if (z3 || objU == w0Var) {
                    c2 c2Var = new c2(0, function0);
                    i0Var.t0(c2Var);
                    obj2 = c2Var;
                }
                androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(qVarB, function0, (PointerInputEventHandler) obj2);
                boolean zG = (i5 == 32) | i0Var.g(strR);
                Object objU2 = i0Var.U();
                if (zG || objU2 == w0Var) {
                    z2 = true;
                    w1 w1Var = new w1(true ? 1 : 0, strR, function0);
                    i0Var.t0(w1Var);
                    obj = w1Var;
                } else {
                    z2 = true;
                    obj = objU2;
                }
                qVarB = androidx.compose.ui.semantics.r.b(qVarA, z2, (Function1) obj);
                i0Var.s(false);
            } else {
                z2 = true;
                i0Var.j0(-713447786);
                i0Var.s(false);
            }
            androidx.compose.ui.q qVarThen = androidx.compose.foundation.layout.n2.f3607c.then(qVarB);
            boolean zG2 = i0Var.g(y2VarB) | ((i3 & 14) == 4 ? z2 : false);
            Object objU3 = i0Var.U();
            Object obj3 = objU3;
            if (zG2 != 0 || objU3 == w0Var) {
                y1 y1Var = new y1(j2, y2VarB, i4);
                i0Var.t0(y1Var);
                obj3 = y1Var;
            }
            androidx.compose.foundation.f2.c(qVarThen, (Function1) obj3, i0Var, 0);
            i0Var.s(false);
        } else {
            i0Var.j0(-713262530);
            i0Var.s(false);
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new z1(j2, function0, z, i2);
        }
    }

    public static final void l(q3 q3Var, androidx.compose.ui.q qVar, kotlin.jvm.functions.c cVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1351125615);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(q3Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= i0Var.g(qVar) ? 32 : 16;
        }
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= i0Var.i(cVar) ? 256 : 128;
        }
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            if (i5 != 0) {
                qVar = androidx.compose.ui.n.b;
            }
            if (i6 != 0) {
                cVar = f5572a;
            }
            p3 p3Var = (p3) ((androidx.compose.runtime.w2) q3Var.b).getValue();
            androidx.compose.ui.platform.g gVar = (androidx.compose.ui.platform.g) i0Var.k(androidx.compose.ui.platform.i1.f8060a);
            boolean zI = i0Var.i(p3Var) | i0Var.i(gVar);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new SnackbarHostKt$SnackbarHost$1$1(p3Var, gVar, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, p3Var, (Function2) objU);
            g((p3) ((androidx.compose.runtime.w2) q3Var.b).getValue(), qVar, cVar, i0Var, i4 & 1008);
        } else {
            i0Var.c0();
        }
        androidx.compose.ui.q qVar2 = qVar;
        kotlin.jvm.functions.c cVar2 = cVar;
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.layout.y0(q3Var, qVar2, cVar2, i2, i3, 1);
        }
    }

    public static final void m(androidx.compose.ui.text.input.y yVar, Function1 function1, androidx.compose.ui.q qVar, boolean z, androidx.compose.ui.text.b1 b1Var, androidx.compose.ui.graphics.a aVar, androidx.compose.foundation.text.h1 h1Var, androidx.compose.foundation.text.g1 g1Var, int i2, int i3, androidx.compose.ui.graphics.z0 z0Var, r0 r0Var, androidx.compose.runtime.m mVar, int i4) {
        androidx.compose.runtime.i0 i0Var;
        boolean z2;
        androidx.compose.ui.text.b1 b1Var2;
        androidx.compose.ui.graphics.a aVar2;
        androidx.compose.foundation.text.g1 g1Var2;
        int i5;
        int i6;
        androidx.compose.ui.graphics.z0 z0Var2;
        r0 r0Var2;
        androidx.compose.foundation.text.g1 g1Var3;
        r0 r0VarF;
        int i7;
        androidx.compose.ui.graphics.z0 z0Var3;
        int i8;
        int i9;
        int i10;
        androidx.compose.ui.text.b1 b1Var3;
        androidx.compose.ui.graphics.a aVar3;
        boolean z3;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1470183117);
        int i11 = i4 | (i0Var2.g(yVar) ? 4 : 2) | (i0Var2.i(function1) ? 32 : 16) | (i0Var2.g(qVar) ? 256 : 128) | 920218624;
        int i12 = 316236854 | (i0Var2.g(h1Var) ? 256 : 128);
        int i13 = 0;
        if (i0Var2.Z(i11 & 1, ((i11 & 306783379) == 306783378 && (306783379 & i12) == 306783378) ? false : true)) {
            i0Var2.e0();
            if ((i4 & 1) == 0 || i0Var2.F()) {
                androidx.compose.ui.text.b1 b1Var4 = (androidx.compose.ui.text.b1) i0Var2.k(q5.f5887a);
                int i14 = i11 & (-458753);
                g1Var3 = new androidx.compose.foundation.text.g1((Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, 63);
                androidx.compose.foundation.shape.f fVar = ((k3) i0Var2.k(l3.f5724a)).f5712a;
                androidx.compose.foundation.shape.a aVar4 = (3 & 1) != 0 ? fVar.f4511a : null;
                androidx.compose.foundation.shape.a aVar5 = (3 & 2) != 0 ? fVar.b : null;
                int i15 = 3 & 4;
                com.google.android.material.shape.e eVar = androidx.compose.foundation.shape.b.f4507a;
                androidx.compose.foundation.shape.a aVar6 = i15 != 0 ? fVar.f4512c : eVar;
                androidx.compose.foundation.shape.a aVar7 = (3 & 8) != 0 ? fVar.f4513d : eVar;
                fVar.getClass();
                androidx.compose.foundation.shape.f fVar2 = new androidx.compose.foundation.shape.f(aVar4, aVar5, aVar6, aVar7);
                r0VarF = x4.f(i0Var2);
                i7 = Integer.MAX_VALUE;
                z0Var3 = fVar2;
                i8 = 1;
                i9 = i14;
                i10 = i12 & (-2114395137);
                b1Var3 = b1Var4;
                aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                z3 = true;
            } else {
                i0Var2.c0();
                int i16 = i12 & (-2114395137);
                z3 = z;
                aVar3 = aVar;
                g1Var3 = g1Var;
                i7 = i2;
                i8 = i3;
                z0Var3 = z0Var;
                r0VarF = r0Var;
                i10 = i16;
                i9 = i11 & (-458753);
                b1Var3 = b1Var;
            }
            i0Var2.t();
            i0Var2.j0(1852274984);
            Object objU = i0Var2.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            i0Var2.s(false);
            i0Var2.j0(198303233);
            long jC = b1Var3.c();
            long j2 = jC != 16 ? jC : ((androidx.compose.ui.graphics.a0) r0VarF.c(z3, i0Var2).getValue()).f7017a;
            i0Var2.s(false);
            androidx.compose.ui.text.b1 b1VarE = b1Var3.e(new androidx.compose.ui.text.b1(j2, 0L, null, null, null, 0L, 0L, null, null, 0, 0L, null, null, 0, 16777214));
            androidx.compose.ui.q qVarA = androidx.compose.ui.j.a(qVar, androidx.compose.ui.platform.t1.a(), new w4(z3, lVar, r0VarF, i13));
            r(i0Var2, 3);
            int i17 = i9;
            androidx.compose.ui.graphics.z0 z0Var4 = z0Var3;
            r0 r0Var3 = r0VarF;
            i0Var = i0Var2;
            androidx.compose.foundation.text.g1 g1Var4 = g1Var3;
            androidx.compose.ui.graphics.a aVar8 = aVar3;
            boolean z4 = z3;
            androidx.compose.foundation.text.k.a(yVar, function1, androidx.compose.foundation.layout.n2.a(qVarA, 280.0f, 56.0f), z4, b1VarE, h1Var, g1Var4, false, i7, i8, aVar8, null, lVar, new androidx.compose.ui.graphics.b1(((androidx.compose.ui.graphics.a0) r0VarF.a(i0Var2).getValue()).f7017a), androidx.compose.runtime.internal.g.d(1565379926, new f5(yVar, z3, aVar3, lVar, z0Var3, r0VarF, 0), i0Var2), i0Var, (i17 & 64638) | ((i10 << 12) & 3670016) | 100663296, 196662, 4096);
            b1Var2 = b1Var3;
            z2 = z4;
            aVar2 = aVar8;
            g1Var2 = g1Var4;
            i5 = i7;
            i6 = i8;
            z0Var2 = z0Var4;
            r0Var2 = r0Var3;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            z2 = z;
            b1Var2 = b1Var;
            aVar2 = aVar;
            g1Var2 = g1Var;
            i5 = i2;
            i6 = i3;
            z0Var2 = z0Var;
            r0Var2 = r0Var;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.grid.f(yVar, function1, qVar, z2, b1Var2, aVar2, h1Var, g1Var2, i5, i6, z0Var2, r0Var2, i4);
        }
    }

    public static final void n(final androidx.compose.ui.q qVar, Function2 function2, Function2 function3, kotlin.jvm.functions.c cVar, final Function2 function4, final Function2 function5, final float f2, androidx.compose.foundation.layout.a2 a2Var, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        Function2 function6;
        kotlin.jvm.functions.c cVar2;
        final Function2 function7;
        boolean z;
        kotlin.jvm.functions.c cVar3;
        boolean z2;
        Function2 function8;
        androidx.compose.ui.g gVar;
        boolean z3;
        Function2 function9 = function2;
        final androidx.compose.foundation.layout.a2 a2Var2 = a2Var;
        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
        androidx.compose.ui.g gVar3 = androidx.compose.ui.b.f6882e;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1595074580);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function9) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(cVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function4) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.i(function5) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var.h(false) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= i0Var.d(f2) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= i0Var.g(a2Var2) ? 67108864 : 33554432;
        }
        if (i0Var.Z(i3 & 1, (38347923 & i3) != 38347922)) {
            boolean z4 = ((3670016 & i3) == 1048576) | ((29360128 & i3) == 8388608) | ((234881024 & i3) == 67108864);
            Object objU = i0Var.U();
            if (z4 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new h5(f2, a2Var2);
                i0Var.t0(objU);
            }
            h5 h5Var = (h5) objU;
            LayoutDirection layoutDirection = (LayoutDirection) i0Var.k(androidx.compose.ui.platform.i1.n);
            int iJ = androidx.compose.runtime.t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            int i4 = i3;
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function10 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, h5Var, function10);
            Function2 function11 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function11);
            Function2 function12 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                defpackage.w.A(iJ, i0Var, iJ, function12);
            }
            Function2 function13 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function13);
            r1 r1Var = r1.b;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (function4 != null) {
                i0Var.j0(-1444611617);
                androidx.compose.ui.q qVarG = androidx.compose.ui.layout.f0.g(nVar, "Leading");
                androidx.compose.runtime.z2 z2Var = m1.f5744a;
                androidx.compose.ui.q qVarThen = qVarG.then(r1Var);
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar3, false);
                int iJ2 = androidx.compose.runtime.t.j(i0Var);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarThen);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, function10);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function11);
                if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ2))) {
                    defpackage.w.A(iJ2, i0Var, iJ2, function12);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD2, function13);
                function4.invoke(i0Var, Integer.valueOf((i4 >> 12) & 14));
                i0Var.s(true);
                z = false;
                i0Var.s(false);
            } else {
                z = false;
                i0Var.j0(-1444365601);
                i0Var.s(false);
            }
            if (function5 != null) {
                i0Var.j0(-1444322883);
                androidx.compose.ui.q qVarG2 = androidx.compose.ui.layout.f0.g(nVar, "Trailing");
                androidx.compose.runtime.z2 z2Var2 = m1.f5744a;
                androidx.compose.ui.q qVarThen2 = qVarG2.then(r1Var);
                androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar3, z);
                int iJ3 = androidx.compose.runtime.t.j(i0Var);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarThen2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD2, function10);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function11);
                if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ3))) {
                    defpackage.w.A(iJ3, i0Var, iJ3, function12);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD3, function13);
                function5.invoke(i0Var, Integer.valueOf((i4 >> 15) & 14));
                i0Var.s(true);
                i0Var.s(false);
            } else {
                i0Var.j0(-1444074945);
                i0Var.s(z);
            }
            a2Var2 = a2Var;
            float fH = androidx.compose.foundation.layout.k.h(a2Var2, layoutDirection);
            float fG = androidx.compose.foundation.layout.k.g(a2Var2, layoutDirection);
            if (function4 != null) {
                fH -= 12.0f;
                if (fH < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fH = 0.0f;
                }
            }
            float f3 = fH;
            if (function5 != null) {
                fG -= 12.0f;
                if (fG < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fG = 0.0f;
                }
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fG, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            if (cVar != null) {
                i0Var.j0(-1443222972);
                kotlin.jvm.functions.c cVar4 = cVar;
                cVar4.invoke(androidx.compose.ui.layout.f0.g(nVar, "Hint").then(qVarO), i0Var, Integer.valueOf((i4 >> 6) & 112));
                z2 = false;
                i0Var.s(false);
                cVar3 = cVar4;
            } else {
                cVar3 = cVar;
                z2 = false;
                i0Var.j0(-1443135521);
                i0Var.s(false);
            }
            if (function3 != null) {
                i0Var.j0(-1443101018);
                androidx.compose.ui.q qVarThen3 = androidx.compose.ui.layout.f0.g(nVar, "Label").then(qVarO);
                gVar = gVar2;
                androidx.compose.ui.layout.z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, z2);
                int iJ4 = androidx.compose.runtime.t.j(i0Var);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarThen3);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD3, function10);
                androidx.compose.runtime.j.r(i0Var, kVarM4, function11);
                if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ4))) {
                    defpackage.w.A(iJ4, i0Var, iJ4, function12);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD4, function13);
                Function2 function14 = function3;
                function14.invoke(i0Var, Integer.valueOf((i4 >> 6) & 14));
                z3 = true;
                i0Var.s(true);
                i0Var.s(false);
                function8 = function14;
            } else {
                function8 = function3;
                boolean z5 = z2;
                gVar = gVar2;
                z3 = true;
                i0Var.j0(-1443015489);
                i0Var.s(z5);
            }
            androidx.compose.ui.q qVarThen4 = androidx.compose.ui.layout.f0.g(nVar, "TextField").then(qVarO);
            androidx.compose.ui.layout.z0 z0VarD4 = androidx.compose.foundation.layout.r.d(gVar, z3);
            int iJ5 = androidx.compose.runtime.t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarThen4);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD4, function10);
            androidx.compose.runtime.j.r(i0Var, kVarM5, function11);
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ5))) {
                defpackage.w.A(iJ5, i0Var, iJ5, function12);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD5, function13);
            Function2 function15 = function2;
            function15.invoke(i0Var, Integer.valueOf((i4 >> 3) & 14));
            i0Var.s(true);
            i0Var.s(true);
            function7 = function15;
            function6 = function8;
            cVar2 = cVar3;
        } else {
            function6 = function3;
            cVar2 = cVar;
            i0Var.c0();
            function7 = function9;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final Function2 function16 = function6;
            final kotlin.jvm.functions.c cVar5 = cVar2;
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.e5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    f0.n(qVar, function7, function16, cVar5, function4, function5, f2, a2Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void o(ToggleableState toggleableState, Function0 function0, androidx.compose.ui.q qVar, boolean z, n0 n0Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(2031255194);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.e(toggleableState.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(qVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.h(z) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var2.g(null) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var2.g(n0Var) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i4 = i3;
        if (i0Var2.Z(i4 & 1, (74899 & i4) != 74898)) {
            i0Var2.e0();
            if ((i2 & 1) != 0 && !i0Var2.F()) {
                i0Var2.c0();
            }
            i0Var2.t();
            androidx.compose.ui.q qVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarC = function0 != null ? androidx.compose.foundation.selection.g.c(qVar2, toggleableState, null, y2.a(24.0f, 4, 0L, false), z, new androidx.compose.ui.semantics.k(1), function0) : qVar2;
            if (function0 != null) {
                androidx.compose.runtime.z2 z2Var = m1.f5744a;
                qVar2 = r1.b;
            }
            i0Var = i0Var2;
            f(z, toggleableState, androidx.compose.foundation.layout.k.k(qVar.then(qVar2).then(qVarC), 2.0f), n0Var, i0Var, ((i4 >> 9) & 14) | ((i4 << 3) & 112) | ((i4 >> 6) & 7168));
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new y(toggleableState, function0, qVar, z, n0Var, i2);
        }
    }

    public static final androidx.compose.runtime.h1 p(boolean z, boolean z2, androidx.compose.foundation.interaction.l lVar, r0 r0Var, float f2, float f3, androidx.compose.runtime.m mVar, int i2) {
        long j2;
        androidx.compose.runtime.y2 y2VarW;
        androidx.compose.runtime.y2 y2VarW2;
        androidx.compose.runtime.h1 h1VarA = androidx.compose.foundation.interaction.h.a(lVar, mVar, (i2 >> 6) & 14);
        r0Var.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.j0(998675979);
        androidx.compose.runtime.h1 h1VarA2 = androidx.compose.foundation.interaction.h.a(lVar, i0Var, ((i2 & 8190) >> 6) & 14);
        if (!z) {
            j2 = r0Var.f5903h;
        } else if (z2) {
            j2 = r0Var.f5902g;
        } else {
            j2 = ((Boolean) h1VarA2.getValue()).booleanValue() ? r0Var.f5900e : r0Var.f5901f;
        }
        long j3 = j2;
        if (z) {
            i0Var.j0(318120148);
            y2VarW = androidx.compose.animation.o1.a(j3, androidx.compose.animation.core.c.i(150, 0, null, 6), null, i0Var, 48, 12);
            i0Var.s(false);
        } else {
            i0Var.j0(318223006);
            y2VarW = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j3), i0Var);
            i0Var.s(false);
        }
        i0Var.s(false);
        float f4 = ((Boolean) h1VarA.getValue()).booleanValue() ? f2 : f3;
        if (z) {
            i0Var.j0(1361082574);
            y2VarW2 = androidx.compose.animation.core.e.a(f4, androidx.compose.animation.core.c.i(150, 0, null, 6), null, i0Var, 48, 12);
            i0Var.s(false);
        } else {
            i0Var.j0(1361186796);
            y2VarW2 = androidx.compose.runtime.t.w(new androidx.compose.ui.unit.g(f3), i0Var);
            i0Var.s(false);
        }
        return androidx.compose.runtime.t.w(new androidx.compose.foundation.c0(((androidx.compose.ui.unit.g) y2VarW2.getValue()).f8729a, new androidx.compose.ui.graphics.b1(((androidx.compose.ui.graphics.a0) y2VarW.getValue()).f7017a)), mVar);
    }

    public static final int q(int i2, boolean z, int i3, int i4, int i5, int i6, long j2, float f2, androidx.compose.foundation.layout.a2 a2Var) {
        float f3 = 2.0f * f2;
        float fD = a2Var.d() * f2;
        float fA = a2Var.a() * f2;
        int iMax = Math.max(i2, i6);
        return androidx.compose.ui.unit.c.f(Math.max(kotlin.math.c.b(z ? i3 + f3 + iMax + fA : fD + iMax + fA), Math.max(i4, i5)), j2);
    }

    public static final String r(androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.k(AndroidCompositionLocals_androidKt.f7932a);
        Resources resources = ((Context) i0Var.k(AndroidCompositionLocals_androidKt.b)).getResources();
        if (i2 == 0) {
            return resources.getString(androidx.compose.ui.t.navigation_menu);
        }
        if (i2 == 1) {
            return resources.getString(androidx.compose.ui.t.close_drawer);
        }
        if (i2 == 2) {
            return resources.getString(androidx.compose.ui.t.close_sheet);
        }
        if (i2 == 3) {
            return resources.getString(androidx.compose.ui.t.default_error_message);
        }
        if (i2 == 4) {
            return resources.getString(androidx.compose.ui.t.dropdown_menu);
        }
        if (i2 == 5) {
            return resources.getString(androidx.compose.ui.t.range_start);
        }
        if (i2 == 6) {
            return resources.getString(androidx.compose.ui.t.range_end);
        }
        return i2 == 7 ? resources.getString(u2.mc2_snackbar_pane_title) : "";
    }
}
