package in.swiggy.android.header_widget.ui;

import android.graphics.drawable.Drawable;
import androidx.appcompat.app.c0;
import androidx.appcompat.widget.a1;
import androidx.compose.animation.core.o1;
import androidx.compose.animation.core.w1;
import androidx.compose.animation.core.x0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z2;
import androidx.compose.material.k1;
import androidx.compose.material.q5;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.commonapp_kit.feature.header.CollapseReason;
import in.swiggy.android.composer.feature.referral.ui.e0;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.header_widget.data.GlobalPMMHeaderTitleType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.animation.core.s f51906a = new androidx.compose.animation.core.s(1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.2f);
    public static final androidx.compose.animation.core.s b = new androidx.compose.animation.core.s(0.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.5f, 1.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x0 f51907c = androidx.compose.animation.core.c.h(1.0606602f, 200.0f, null, 4);

    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0097  */
    /* JADX WARN: Code duplicated, block: B:50:0x0099  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:60:0x0113  */
    /* JADX WARN: Code duplicated, block: B:63:0x011d  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    public static final void a(in.swiggy.android.header_widget.data.a aVar, Function0 function0, androidx.compose.ui.q qVar, float f2, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        float f3;
        int i5;
        boolean z;
        float f4;
        y1 y1VarW;
        Object objU;
        w0 w0Var;
        int i6;
        boolean z2;
        Object objU2;
        Function0 function1;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1163254090);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(aVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var.g(qVar) ? 256 : 128;
        }
        int i7 = i3 & 8;
        if (i7 == 0) {
            if ((i2 & 3072) == 0) {
                f3 = f2;
                i4 |= i0Var.d(f3) ? Barcode.FORMAT_PDF417 : 1024;
            }
            i5 = 0;
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                if (i7 != 0) {
                    f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } else {
                    f4 = f3;
                }
                objU = i0Var.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.camera.camera2.internal.l.e(i0Var);
                }
                androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVar, (androidx.compose.foundation.interaction.l) objU, null, false, null, null, function0, 28);
                i6 = i4 & 14;
                if (i6 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objU2 = i0Var.U();
                if (z2 || objU2 == w0Var) {
                    objU2 = new d(aVar, i5);
                    i0Var.t0(objU2);
                }
                androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarI, false, (Function1) objU2);
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(new androidx.compose.foundation.layout.h(2.0f, true, new c0(false)), androidx.compose.ui.b.f6890m, i0Var, 6);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
                androidx.compose.ui.node.g.N0.getClass();
                function1 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                c(aVar, f4, i0Var, ((i4 >> 6) & 112) | i6);
                d(aVar, i0Var, i6);
                i0Var.s(true);
            } else {
                i0Var.c0();
                f4 = f3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.orders.ui.e(aVar, function0, qVar, f4, i2, i3);
            }
        }
        i4 |= 3072;
        f3 = f2;
        i5 = 0;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i4 & 1, z)) {
            if (i7 != 0) {
                f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                f4 = f3;
            }
            objU = i0Var.U();
            w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.ui.q qVarI2 = androidx.compose.foundation.p.i(qVar, (androidx.compose.foundation.interaction.l) objU, null, false, null, null, function0, 28);
            i6 = i4 & 14;
            if (i6 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objU2 = i0Var.U();
            if (z2) {
                objU2 = new d(aVar, i5);
                i0Var.t0(objU2);
            } else {
                objU2 = new d(aVar, i5);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarB2 = androidx.compose.ui.semantics.r.b(qVarI2, false, (Function1) objU2);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(new androidx.compose.foundation.layout.h(2.0f, true, new c0(false)), androidx.compose.ui.b.f6890m, i0Var, 6);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarB2);
            androidx.compose.ui.node.g.N0.getClass();
            function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            c(aVar, f4, i0Var, ((i4 >> 6) & 112) | i6);
            d(aVar, i0Var, i6);
            i0Var.s(true);
        } else {
            i0Var.c0();
            f4 = f3;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.orders.ui.e(aVar, function0, qVar, f4, i2, i3);
        }
    }

    public static final void b(androidx.compose.ui.q qVar, in.swiggy.android.header_widget.data.a aVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Integer num = aVar.f51805l;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1908646819);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(aVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Integer num2 = aVar.f51806m;
            if (num == null || num2 == null) {
                i0Var.j0(-594747809);
            } else {
                i0Var.j0(-574459456);
                androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.d(qVar, androidx.compose.ui.graphics.i0.b(num.intValue()), androidx.compose.foundation.shape.g.f4514a), 6.0f);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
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
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                k1.b(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.error_filled_20dp, i0Var, 0), null, null, androidx.compose.ui.graphics.i0.b(num2.intValue()), i0Var, 56, 4);
                i0Var.s(true);
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(qVar, aVar, i2, 9);
        }
    }

    public static final void c(in.swiggy.android.header_widget.data.a aVar, float f2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        int i4;
        b1 b1VarK;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1171430672);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.d(f2) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            if (aVar.f51804k) {
                i0Var.j0(-463438688);
                b1VarK = androidx.compose.ui.text.android.k.f(TextStyleV2.BODY1_NEUTRAL_MEDIUM, i0Var);
                i0Var.s(false);
            } else {
                i0Var.j0(-463437725);
                b1VarK = k(aVar.f51796c, i0Var);
                i0Var.s(false);
            }
            b1 b1Var = b1VarK;
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(2.0f, true, new c0(false));
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            i2 i2VarA = g2.a(hVar, fVar, i0Var, 54);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i4 = 0;
            q5.b(aVar.f51795a, a1.h(1.0f, com.facebook.appevents.codeless.i.H(com.mixpanel.android.sessionreplay.extensions.a.a(nVar)), false), aVar.f51800g, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, b1Var, i0Var, 0, 3120, 55288);
            i0Var = i0Var;
            boolean z = i0Var.k(i1.n) == LayoutDirection.Rtl;
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_chevron_right_12dp, i0Var, 0);
            long j2 = aVar.f51800g;
            androidx.compose.ui.q qVarO2 = n2.o(nVar, 12.0f);
            boolean zH = i0Var.h(z);
            Object objU = i0Var.U();
            if (zH || objU == androidx.compose.runtime.l.f6605a) {
                objU = new androidx.compose.foundation.k(z, 6);
                i0Var.t0(objU);
            }
            k1.b(cVarA0, null, androidx.compose.ui.graphics.i0.h(qVarO2, (Function1) objU), j2, i0Var, 56, 0);
            i0Var.s(true);
        } else {
            i4 = 0;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new g(aVar, f2, i2, i4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public static final void d(in.swiggy.android.header_widget.data.a aVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        ?? r0;
        i0 i0Var;
        boolean z;
        i0 i0Var2;
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(-1757674680);
        if ((i2 & 6) == 0) {
            i3 = (i0Var3.g(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var3.Z(i3 & 1, (i3 & 3) != 2)) {
            if (aVar.b.length() > 0) {
                i0Var3.j0(1354995561);
                z = false;
                q5.b(aVar.b, com.google.android.gms.ads.y.j(com.facebook.appevents.codeless.i.H(com.mixpanel.android.sessionreplay.extensions.a.a(androidx.compose.ui.n.b)), 0.7f), aVar.f51800g, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, androidx.compose.ui.text.android.k.f(aVar.f51804k ? TextStyleV2.BODY3_NEUTRAL_REGULAR : TextStyleV2.BODY2_NEUTRAL_REGULAR, i0Var3), i0Var3, 0, 3120, 55288);
                i0Var2 = i0Var3;
            } else {
                z = false;
                i0Var3.j0(1335365338);
                i0Var2 = i0Var3;
            }
            i0Var2.s(z);
            r0 = z;
            i0Var = i0Var2;
        } else {
            r0 = 0;
            i0Var3.c0();
            i0Var = i0Var3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f(aVar, i2, r0);
        }
    }

    public static final void e(final boolean z, final boolean z2, final StoryPhase storyPhase, final CollapseReason collapseReason, final Function1 function1, final Function1 function2, final Function0 function0, final Function1 function3, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        boolean z3;
        Function0 function4;
        int i4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-825985597);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.h(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            z3 = z2;
            i3 |= i0Var.h(z3) ? 32 : 16;
        } else {
            z3 = z2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.e(storyPhase.ordinal()) ? 256 : 128;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function1) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            function4 = function0;
            i3 |= i0Var.i(function4) ? 1048576 : 524288;
        } else {
            function4 = function0;
        }
        int i5 = 100663296 & i2;
        in.swiggy.android.header_widget.tooltip_manager.a aVar = in.swiggy.android.header_widget.tooltip_manager.a.f51821a;
        if (i5 == 0) {
            i3 |= (i2 & 134217728) == 0 ? i0Var.g(aVar) : i0Var.i(aVar) ? 67108864 : 33554432;
        }
        if (i0Var.Z(i3 & 1, (34152595 & i3) != 34152594)) {
            Boolean boolValueOf = Boolean.valueOf(z);
            int i6 = i3 & 14;
            int i7 = i3 & 896;
            int i8 = 57344 & i3;
            int i9 = 458752 & i3;
            boolean z4 = (i6 == 4) | (i7 == 256) | ((i3 & 234881024) == 67108864 || ((i3 & 134217728) != 0 && i0Var.i(aVar))) | (i8 == 16384) | ((3670016 & i3) == 1048576) | (i9 == 131072);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z4 || objU == w0Var) {
                Function0 function5 = function4;
                i4 = i9;
                GlobalPMMHeaderViewKt$StoryAnimationEffect$1$1 globalPMMHeaderViewKt$StoryAnimationEffect$1$1 = new GlobalPMMHeaderViewKt$StoryAnimationEffect$1$1(z, storyPhase, function1, function5, function2, null);
                i0Var.t0(globalPMMHeaderViewKt$StoryAnimationEffect$1$1);
                objU = globalPMMHeaderViewKt$StoryAnimationEffect$1$1;
            } else {
                i4 = i9;
            }
            androidx.compose.runtime.j.g(i0Var, boolValueOf, (Function2) objU);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            Boolean boolValueOf3 = Boolean.valueOf(z3);
            boolean z5 = ((i3 & 112) == 32) | (i6 == 4) | (i7 == 256) | (i4 == 131072) | (i8 == 16384);
            Object objU2 = i0Var.U();
            if (z5 || objU2 == w0Var) {
                GlobalPMMHeaderViewKt$StoryAnimationEffect$2$1 globalPMMHeaderViewKt$StoryAnimationEffect$2$1 = new GlobalPMMHeaderViewKt$StoryAnimationEffect$2$1(z, z3, storyPhase, function2, function1, null);
                i0Var.t0(globalPMMHeaderViewKt$StoryAnimationEffect$2$1);
                objU2 = globalPMMHeaderViewKt$StoryAnimationEffect$2$1;
            }
            androidx.compose.runtime.j.i(boolValueOf2, boolValueOf3, (Function2) objU2, i0Var);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.header_widget.ui.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    q.e(z, z2, storyPhase, collapseReason, function1, function2, function0, function3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void f(final in.swiggy.android.header_widget.data.a aVar, final in.swiggy.android.header_widget.data.c cVar, final Function0 function0, final Function1 function1, final Function0 function2, final Function0 function3, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1206000808);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(cVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var.g(qVar) ? 1048576 : 524288;
        }
        if (i0Var.Z(i3 & 1, (599187 & i3) != 599186)) {
            z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(-1028238802, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.header_widget.ui.c
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    boolean z;
                    androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    yVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((i0) mVar2).g(yVar) ? 4 : 2;
                    }
                    i0 i0Var2 = (i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        final float fV0 = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).v0(yVar.d());
                        in.swiggy.android.header_widget.data.c cVar2 = cVar;
                        boolean z2 = cVar2.f51811d;
                        int i4 = cVar2.f51812e;
                        boolean zH = i0Var2.h(z2) | i0Var2.e(i4);
                        Object objU = i0Var2.U();
                        w0 w0Var = androidx.compose.runtime.l.f6605a;
                        if (zH || objU == w0Var) {
                            objU = androidx.compose.runtime.t.p(z2 ? SurgePhase.DOCKED : SurgePhase.IDLE);
                            i0Var2.t0(objU);
                        }
                        h1 h1Var = (h1) objU;
                        Boolean boolValueOf = Boolean.valueOf(z2);
                        Integer numValueOf = Integer.valueOf(i4);
                        boolean zI = i0Var2.i(cVar2) | i0Var2.g(h1Var);
                        Function0 function4 = function2;
                        boolean zG = zI | i0Var2.g(function4);
                        Object objU2 = i0Var2.U();
                        if (zG || objU2 == w0Var) {
                            objU2 = new GlobalPMMHeaderViewKt$SurgeAnimatedAddressContent$4$1$1(cVar2, function4, h1Var, null);
                            i0Var2.t0(objU2);
                        }
                        androidx.compose.runtime.j.i(boolValueOf, numValueOf, (Function2) objU2, i0Var2);
                        int i5 = p.f51905c[((SurgePhase) h1Var.getValue()).ordinal()];
                        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        if (i5 == 1 || i5 == 2 || i5 == 3) {
                            f2 = 1.0f;
                        } else if (i5 != 4 && i5 != 5) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        x0 x0Var = q.f51907c;
                        y2 y2VarB = androidx.compose.animation.core.e.b(f2, x0Var, "surgeAddressVisibility", null, i0Var2, 3120, 20);
                        SurgePhase surgePhase = (SurgePhase) h1Var.getValue();
                        SurgePhase surgePhase2 = SurgePhase.IDLE;
                        final y2 y2VarB2 = androidx.compose.animation.core.e.b(surgePhase == surgePhase2 ? 0.0f : 1.0f, x0Var, "surgeEntryProgress", null, i0Var2, 3120, 20);
                        y2 y2VarB3 = androidx.compose.animation.core.e.b((((SurgePhase) h1Var.getValue()) == SurgePhase.SLIDING_OUT || ((SurgePhase) h1Var.getValue()) == SurgePhase.DOCKED) ? 1.0f : f2, x0Var, "surgeDockProgress", null, i0Var2, 3120, 20);
                        Unit unit = Unit.f87273a;
                        boolean zG2 = i0Var2.g(y2VarB2) | i0Var2.g(y2VarB3);
                        Function1 function5 = function1;
                        boolean zG3 = zG2 | i0Var2.g(function5);
                        Object objU3 = i0Var2.U();
                        if (zG3 || objU3 == w0Var) {
                            objU3 = new GlobalPMMHeaderViewKt$SurgeAnimatedAddressContent$4$2$1(y2VarB2, y2VarB3, function5, null);
                            i0Var2.t0(objU3);
                        }
                        androidx.compose.runtime.j.g(i0Var2, unit, (Function2) objU3);
                        final boolean z3 = ((SurgePhase) h1Var.getValue()) != surgePhase2;
                        float fH = in.swiggy.android.widget.list.expandable.cta.di.a.H(32.0f, 18.0f, ((Number) y2VarB3.getValue()).floatValue());
                        float fH2 = in.swiggy.android.widget.list.expandable.cta.di.a.H(f2, 24.0f, ((Number) y2VarB3.getValue()).floatValue());
                        float f3 = -((Number) y2VarB3.getValue()).floatValue();
                        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
                        androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
                        androidx.compose.ui.q qVarI = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarA = wVar.a(qVarI, gVar);
                        boolean zG4 = i0Var2.g(y2VarB) | i0Var2.d(fV0);
                        Object objU4 = i0Var2.U();
                        if (zG4 || objU4 == w0Var) {
                            objU4 = new o1(fV0, y2VarB, 6);
                            i0Var2.t0(objU4);
                        }
                        androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarA, (Function1) objU4);
                        z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                        int iHashCode = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarH);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function6 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function6);
                        } else {
                            i0Var2.w0();
                        }
                        Function2 function7 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var2, z0VarD, function7);
                        Function2 function8 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var2, kVarM, function8);
                        Integer numValueOf2 = Integer.valueOf(iHashCode);
                        Function2 function9 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var2, numValueOf2, function9);
                        Function1 function10 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var2, function10);
                        Function2 function11 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var2, qVarD, function11);
                        in.swiggy.android.header_widget.data.a aVar2 = aVar;
                        q.a(aVar2, function0, n2.u(aVar2.f51799f != null ? 86.0f : 110.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarI), fH2, i0Var2, 0, 0);
                        i0Var2.s(true);
                        androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(wVar.a(qVarI, gVar), 40.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                        boolean zD = i0Var2.d(fV0) | i0Var2.g(y2VarB2) | i0Var2.g(y2VarB3) | i0Var2.h(z3);
                        Object objU5 = i0Var2.U();
                        if (zD || objU5 == w0Var) {
                            objU5 = new com.swiggy.android.dw.renderer.compose.behaviour.g(fV0, z3, y2VarB2, y2VarB3);
                            i0Var2.t0(objU5);
                        }
                        androidx.compose.ui.q qVarH2 = androidx.compose.ui.graphics.i0.h(qVarO, (Function1) objU5);
                        z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                        int iHashCode2 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarH2);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function6);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, z0VarD2, function7);
                        androidx.compose.runtime.j.r(i0Var2, kVarM2, function8);
                        androidx.activity.a.u(iHashCode2, i0Var2, function9, i0Var2, function10);
                        androidx.compose.runtime.j.r(i0Var2, qVarD2, function11);
                        q.h(aVar2, cVar2, i0Var2, 0);
                        i0Var2.s(true);
                        androidx.compose.ui.q qVarA2 = wVar.a(qVarI, new androidx.compose.ui.g(-1.0f, f3));
                        boolean zD2 = i0Var2.d(fV0) | i0Var2.g(y2VarB2) | i0Var2.h(z3);
                        Object objU6 = i0Var2.U();
                        if (zD2 || objU6 == w0Var) {
                            objU6 = new Function1() { // from class: in.swiggy.android.header_widget.ui.h
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    androidx.compose.ui.graphics.w0 w0Var2 = (androidx.compose.ui.graphics.w0) obj4;
                                    w0Var2.getClass();
                                    w0Var2.F((1.0f - ((Number) y2VarB2.getValue()).floatValue()) * (-fV0));
                                    w0Var2.b(z3 ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    return Unit.f87273a;
                                }
                            };
                            i0Var2.t0(objU6);
                        }
                        androidx.compose.ui.q qVarH3 = androidx.compose.ui.graphics.i0.h(qVarA2, (Function1) objU6);
                        if (((SurgePhase) h1Var.getValue()) == SurgePhase.DOCKED) {
                            i0Var2.j0(-549234275);
                            Object objU7 = i0Var2.U();
                            if (objU7 == w0Var) {
                                objU7 = androidx.camera.camera2.internal.l.e(i0Var2);
                            }
                            qVarI = androidx.compose.foundation.p.i(qVarI, (androidx.compose.foundation.interaction.l) objU7, null, false, null, null, function3, 28);
                            z = false;
                            i0Var2.s(false);
                        } else {
                            z = false;
                            i0Var2.j0(-548958468);
                            i0Var2.s(false);
                        }
                        androidx.compose.ui.q qVarThen = qVarH3.then(qVarI);
                        z0 z0VarD3 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, z);
                        int iHashCode3 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarThen);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function6);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, z0VarD3, function7);
                        androidx.compose.runtime.j.r(i0Var2, kVarM3, function8);
                        androidx.activity.a.u(iHashCode3, i0Var2, function9, i0Var2, function10);
                        androidx.compose.runtime.j.r(i0Var2, qVarD3, function11);
                        Drawable drawable = cVar2.f51810c;
                        long j2 = aVar2.f51800g;
                        Integer num = cVar2.f51813f;
                        q.g(drawable, fH, j2, num != null ? new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(num.intValue())) : null, i0Var2, 0);
                        i0Var2.s(true);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, ((i3 >> 18) & 14) | 3072, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.navigation3.ui.h(aVar, cVar, function0, function1, function2, function3, qVar, i2, 4);
        }
    }

    public static final void g(Drawable drawable, float f2, long j2, androidx.compose.ui.graphics.a0 a0Var, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(639738770);
        int i3 = i2 | (i0Var.i(drawable) ? 4 : 2) | (i0Var.d(f2) ? 32 : 16) | (i0Var.f(j2) ? 256 : 128) | (i0Var.g(a0Var) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.o(androidx.compose.ui.n.b, f2), androidx.compose.foundation.shape.g.f4514a), j2, androidx.compose.ui.graphics.i0.b);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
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
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            androidx.compose.foundation.p.a(coil.compose.b.h(drawable, i0Var, i3 & 14), null, androidx.compose.foundation.layout.k.k(n2.f3607c, 0.22f * f2), null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(((a0Var == null || Intrinsics.c(Float.valueOf(androidx.compose.ui.graphics.a0.e(a0Var.f7017a)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) ? new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.f7009e) : a0Var).f7017a, 5), i0Var, 24624, 40);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j(drawable, f2, j2, a0Var, i2);
        }
    }

    public static final void h(final in.swiggy.android.header_widget.data.a aVar, final in.swiggy.android.header_widget.data.c cVar, androidx.compose.runtime.m mVar, final int i2) {
        boolean z;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-460473964);
        int i3 = i2 | (i0Var.g(aVar) ? 4 : 2) | (i0Var.i(cVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(new androidx.compose.foundation.layout.h(2.0f, true, new c0(false)), androidx.compose.ui.b.f6890m, i0Var, 6);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            q5.b(cVar.f51809a, null, aVar.f51800g, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, k(aVar.f51796c, i0Var), i0Var, 0, 3120, 55290);
            i0Var = i0Var;
            if (cVar.b.length() > 0) {
                i0Var.j0(-318567929);
                q5.b(cVar.b, com.google.android.gms.ads.y.j(nVar, 0.7f), aVar.f51800g, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, androidx.compose.ui.text.android.k.f(TextStyleV2.BODY2_NEUTRAL_REGULAR, i0Var), i0Var, 48, 3120, 55288);
                i0Var = i0Var;
                z = false;
            } else {
                z = false;
                i0Var.j0(-348161800);
            }
            i0Var.s(z);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(cVar, i2) { // from class: in.swiggy.android.header_widget.ui.i
                public final /* synthetic */ in.swiggy.android.header_widget.data.c b;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    q.h(this.f51892a, this.b, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void i(final in.swiggy.android.header_widget.data.a aVar, final Function0 function0, final Function0 function1, Function0 function2, final Function0 function3, final Function1 function4, final Function0 function5, final Function1 function6, final Function1 function7, final Function0 function8, final Function0 function9, final Function1 function10, final Function0 function11, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        int i5;
        Function0 function12;
        i0 i0Var;
        w1 w1VarI;
        Function0 function13;
        Function2 function14;
        w0 w0Var;
        Function1 function15;
        Function0 function16;
        final y2 y2Var;
        boolean z;
        Function2 function17;
        Function2 function18;
        Function1 function19;
        boolean z2;
        in.swiggy.android.header_widget.data.a aVar2;
        boolean z3;
        final h1 h1Var;
        in.swiggy.android.header_widget.data.b bVar = aVar.o;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-851458233);
        if ((i2 & 6) == 0) {
            i4 = (i0Var2.g(aVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var2.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var2.i(function1) ? 256 : 128;
        }
        int i6 = i4;
        if ((i2 & 3072) == 0) {
            i6 |= i0Var2.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i6 |= i0Var2.i(function3) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i6 |= i0Var2.i(function4) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((i2 & 1572864) == 0) {
            i6 |= i0Var2.i(function5) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i6 |= i0Var2.i(function6) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i6 |= i0Var2.i(function7) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i6 |= i0Var2.i(function8) ? 536870912 : 268435456;
        }
        int i7 = i6;
        if ((i3 & 6) == 0) {
            i5 = i3 | (i0Var2.i(function9) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var2.i(function10) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= i0Var2.i(function11) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            int i8 = i3 & 4096;
            in.swiggy.android.header_widget.tooltip_manager.a aVar3 = in.swiggy.android.header_widget.tooltip_manager.a.f51821a;
            i5 |= i8 == 0 ? i0Var2.g(aVar3) : i0Var2.i(aVar3) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= i0Var2.g(qVar) ? 16384 : 8192;
        }
        int i9 = i5;
        if (i0Var2.Z(i7 & 1, ((306783379 & i7) == 306783378 && (i9 & 9363) == 9362) ? false : true)) {
            Object objU = i0Var2.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var2) {
                objU = androidx.compose.runtime.t.p(StoryPhase.IDLE);
                i0Var2.t0(objU);
            }
            final h1 h1Var2 = (h1) objU;
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var2) {
                objU2 = androidx.compose.runtime.t.p(CollapseReason.AUTO_COLLAPSE);
                i0Var2.t0(objU2);
            }
            final h1 h1Var3 = (h1) objU2;
            boolean z4 = aVar.n;
            boolean z5 = bVar != null;
            StoryPhase storyPhase = (StoryPhase) h1Var2.getValue();
            CollapseReason collapseReason = (CollapseReason) h1Var3.getValue();
            Object objU3 = i0Var2.U();
            if (objU3 == w0Var2) {
                objU3 = new a(0, h1Var2);
                i0Var2.t0(objU3);
            }
            Function1 function20 = (Function1) objU3;
            Object objU4 = i0Var2.U();
            if (objU4 == w0Var2) {
                objU4 = new a(1, h1Var3);
                i0Var2.t0(objU4);
            }
            int i10 = i7 & 29360128;
            e(z4, z5, storyPhase, collapseReason, function20, (Function1) objU4, function5, function6, i0Var2, (i7 & 3670016) | 221184 | i10 | ((i9 << 15) & 234881024));
            StoryPhase storyPhase2 = (StoryPhase) h1Var2.getValue();
            StoryPhase storyPhase3 = StoryPhase.EXPANDING;
            boolean z6 = storyPhase2 == storyPhase3 || ((StoryPhase) h1Var2.getValue()) == StoryPhase.PLAYING;
            int i11 = p.f51904a[((StoryPhase) h1Var2.getValue()).ordinal()];
            if (i11 != 1) {
                w1VarI = i11 != 2 ? androidx.compose.animation.core.c.i(0, 0, null, 6) : androidx.compose.animation.core.c.i(600, 0, b, 2);
            } else {
                w1VarI = androidx.compose.animation.core.c.i(800, 0, f51906a, 2);
            }
            float f2 = z6 ? 1.0f : 0.0f;
            boolean z7 = i10 == 8388608;
            Object objU5 = i0Var2.U();
            if (z7 || objU5 == w0Var2) {
                objU5 = new Function1() { // from class: in.swiggy.android.header_widget.ui.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        float fFloatValue = ((Float) obj).floatValue();
                        h1 h1Var4 = h1Var2;
                        if (fFloatValue >= 1.0f && ((StoryPhase) h1Var4.getValue()) == StoryPhase.EXPANDING) {
                            h1Var4.setValue(StoryPhase.PLAYING);
                        } else if (fFloatValue <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && ((StoryPhase) h1Var4.getValue()) == StoryPhase.COLLAPSING) {
                            h1Var4.setValue(StoryPhase.IDLE);
                            function6.invoke((CollapseReason) h1Var3.getValue());
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(objU5);
            }
            y2 y2VarB = androidx.compose.animation.core.e.b(f2, w1VarI, "storyProgress", (Function1) objU5, i0Var2, 3072, 4);
            Unit unit = Unit.f87273a;
            boolean zG = i0Var2.g(y2VarB) | ((i7 & 234881024) == 67108864);
            Object objU6 = i0Var2.U();
            if (zG || objU6 == w0Var2) {
                objU6 = new GlobalPMMHeaderViewKt$SwGlobalPMMHeaderView$15$1(y2VarB, function7, null);
                i0Var2.t0(objU6);
            }
            androidx.compose.runtime.j.g(i0Var2, unit, (Function2) objU6);
            boolean z8 = ((StoryPhase) h1Var2.getValue()) != StoryPhase.IDLE;
            Object objU7 = i0Var2.U();
            if (objU7 == w0Var2) {
                final int i12 = 0;
                objU7 = new Function1() { // from class: in.swiggy.android.header_widget.ui.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i13 = i12;
                        y2 y2Var2 = h1Var3;
                        h1 h1Var4 = h1Var2;
                        switch (i13) {
                            case 0:
                                h1 h1Var5 = (h1) y2Var2;
                                CollapseReason collapseReason2 = (CollapseReason) obj;
                                collapseReason2.getClass();
                                if (((StoryPhase) h1Var4.getValue()) == StoryPhase.PLAYING || ((StoryPhase) h1Var4.getValue()) == StoryPhase.EXPANDING) {
                                    h1Var5.setValue(collapseReason2);
                                    h1Var4.setValue(StoryPhase.COLLAPSING);
                                }
                                break;
                            default:
                                androidx.compose.ui.graphics.w0 w0Var3 = (androidx.compose.ui.graphics.w0) obj;
                                w0Var3.getClass();
                                boolean z9 = ((StoryPhase) h1Var4.getValue()) != StoryPhase.IDLE;
                                float fJ = z9 ? 1.0f - (q.j(y2Var2) * 0.5f) : 1.0f;
                                w0Var3.o(fJ);
                                w0Var3.t(fJ);
                                w0Var3.b(z9 ? kotlin.ranges.r.c(1.0f - q.j(y2Var2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f) : 1.0f);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(objU7);
            }
            Function1 function21 = (Function1) objU7;
            androidx.compose.ui.q qVarG = n2.g(n2.e(qVar, 1.0f), aVar.q + 43.0f);
            Object objU8 = i0Var2.U();
            if (objU8 == w0Var2) {
                objU8 = new in.swiggy.android.fragments.j(13);
                i0Var2.t0(objU8);
            }
            androidx.compose.ui.q qVarC = androidx.compose.ui.draw.h.c(qVarG, (Function1) objU8);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarC);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function22 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function22);
            } else {
                i0Var2.w0();
            }
            Function2 function23 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function23);
            Function2 function24 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function24);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function25 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function25);
            Function1 function26 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function26);
            Function2 function27 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function27);
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6884g;
            boolean z9 = z8;
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG2 = n2.g(n2.e(wVar.a(nVar, gVar2), 1.0f), 43.0f);
            com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var2, i0Var2);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarG2, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6889l;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar2, fVar, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarO);
            i0Var2.n0();
            if (i0Var2.S) {
                function13 = function22;
                i0Var2.l(function13);
            } else {
                function13 = function22;
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function23);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function24);
            androidx.activity.a.u(iHashCode2, i0Var2, function25, i0Var2, function26);
            r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var2, qVarD2, function27, 1.0f, true);
            com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(r1VarH, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarO2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function13);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD2, function23);
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function24);
            androidx.activity.a.u(iHashCode3, i0Var2, function25, i0Var2, function26);
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function27);
            in.swiggy.android.header_widget.data.c cVar = aVar.p;
            if (cVar != null) {
                i0Var2.j0(1620503491);
                int i13 = (458752 & (i9 << 9)) | (i7 & 14) | ((i7 << 3) & 896) | ((i9 << 6) & 7168) | ((i9 << 12) & 57344);
                function14 = function23;
                function17 = function25;
                w0Var = w0Var2;
                function16 = function13;
                function15 = function26;
                f(aVar, cVar, function0, function10, function9, function11, n2.e(wVar.a(nVar, gVar2), 1.0f), i0Var2, i13);
                i0Var = i0Var2;
                i0Var.s(false);
                z2 = false;
                function18 = function27;
                function19 = function21;
                y2Var = y2VarB;
            } else {
                function14 = function23;
                w0Var = w0Var2;
                function15 = function26;
                i0Var = i0Var2;
                function16 = function13;
                i0Var.j0(1621115555);
                androidx.compose.ui.q qVarA = wVar.a(nVar, gVar2);
                y2Var = y2VarB;
                boolean zG2 = i0Var.g(y2Var);
                Object objU9 = i0Var.U();
                if (zG2 || objU9 == w0Var) {
                    objU9 = new m(y2Var, 0);
                    i0Var.t0(objU9);
                }
                androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarA, (Function1) objU9);
                i2 i2VarA2 = g2.a(fVar2, fVar, i0Var, 48);
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarH);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function16);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA2, function14);
                androidx.compose.runtime.j.r(i0Var, kVarM4, function24);
                androidx.activity.a.u(iHashCode4, i0Var, function25, i0Var, function15);
                androidx.compose.runtime.j.r(i0Var, qVarD4, function27);
                if (aVar.f51804k) {
                    i0Var.j0(-318528226);
                    com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                    b(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), aVar, i0Var, (i7 << 3) & 112);
                    z = false;
                } else {
                    z = false;
                    i0Var.j0(-329769725);
                }
                i0Var.s(z);
                function17 = function25;
                function18 = function27;
                a(aVar, function0, n2.u(aVar.f51799f != null ? 86.0f : 110.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var, i7 & 126, 8);
                i0Var.s(true);
                if (z9) {
                    i0Var.j0(1022174594);
                    if (bVar == null) {
                        i0Var.j0(1622641343);
                        z2 = false;
                        i0Var.s(false);
                        function19 = function21;
                    } else {
                        i0Var.j0(1622641344);
                        androidx.compose.ui.q qVarA2 = wVar.a(nVar, gVar2);
                        boolean zG3 = i0Var.g(y2Var);
                        Object objU10 = i0Var.U();
                        if (zG3 || objU10 == w0Var) {
                            objU10 = new m(y2Var, 1);
                            i0Var.t0(objU10);
                        }
                        a0.a(bVar, function21, function8, androidx.compose.ui.graphics.i0.h(qVarA2, (Function1) objU10), i0Var, ((i7 >> 21) & 896) | 48);
                        function19 = function21;
                        z2 = false;
                        i0Var.s(false);
                    }
                } else {
                    function19 = function21;
                    z2 = false;
                    i0Var.j0(1610448331);
                }
                i0Var.s(z2);
                i0Var.s(z2);
            }
            i0Var.s(true);
            androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6888k;
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(8.0f, true, new c0(z2));
            androidx.compose.ui.q qVarG3 = n2.g(nVar, 40.0f);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(qVarG3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            i2 i2VarA3 = g2.a(hVar, fVar3, i0Var, 48);
            int iHashCode5 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarO3);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function16);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA3, function14);
            androidx.compose.runtime.j.r(i0Var, kVarM5, function24);
            Function2 function28 = function17;
            androidx.activity.a.u(iHashCode5, i0Var, function28, i0Var, function15);
            Function2 function29 = function18;
            androidx.compose.runtime.j.r(i0Var, qVarD5, function29);
            if (r0.f51798e != null || aVar.n) {
                i0Var.j0(-1099022401);
                z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode6 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM6 = i0Var.m();
                androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var, nVar);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function16);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD3, function14);
                androidx.compose.runtime.j.r(i0Var, kVarM6, function24);
                androidx.activity.a.u(iHashCode6, i0Var, function28, i0Var, function15);
                androidx.compose.runtime.j.r(i0Var, qVarD6, function29);
                boolean zG4 = i0Var.g(y2Var);
                Object objU11 = i0Var.U();
                if (zG4 || objU11 == w0Var) {
                    h1Var = r27;
                    final int i14 = 1;
                    objU11 = new Function1() { // from class: in.swiggy.android.header_widget.ui.l
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i15 = i14;
                            y2 y2Var2 = y2Var;
                            h1 h1Var4 = h1Var;
                            switch (i15) {
                                case 0:
                                    h1 h1Var5 = (h1) y2Var2;
                                    CollapseReason collapseReason2 = (CollapseReason) obj;
                                    collapseReason2.getClass();
                                    if (((StoryPhase) h1Var4.getValue()) == StoryPhase.PLAYING || ((StoryPhase) h1Var4.getValue()) == StoryPhase.EXPANDING) {
                                        h1Var5.setValue(collapseReason2);
                                        h1Var4.setValue(StoryPhase.COLLAPSING);
                                    }
                                    break;
                                default:
                                    androidx.compose.ui.graphics.w0 w0Var3 = (androidx.compose.ui.graphics.w0) obj;
                                    w0Var3.getClass();
                                    boolean z10 = ((StoryPhase) h1Var4.getValue()) != StoryPhase.IDLE;
                                    float fJ = z10 ? 1.0f - (q.j(y2Var2) * 0.5f) : 1.0f;
                                    w0Var3.o(fJ);
                                    w0Var3.t(fJ);
                                    w0Var3.b(z10 ? kotlin.ranges.r.c(1.0f - q.j(y2Var2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f) : 1.0f);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU11);
                } else {
                    h1Var = h1Var2;
                }
                androidx.compose.ui.q qVarH2 = androidx.compose.ui.graphics.i0.h(nVar, (Function1) objU11);
                z0 z0VarD4 = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode7 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM7 = i0Var.m();
                androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var, qVarH2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function16);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD4, function14);
                androidx.compose.runtime.j.r(i0Var, kVarM7, function24);
                androidx.activity.a.u(iHashCode7, i0Var, function28, i0Var, function15);
                androidx.compose.runtime.j.r(i0Var, qVarD7, function29);
                int i15 = i7 >> 3;
                i0 i0Var3 = i0Var;
                aVar2 = aVar;
                w.a(aVar2, function1, function4, function3, null, i0Var3, (i7 & 14) | (i15 & 112) | ((i7 >> 9) & 896) | (i15 & 7168));
                i0Var = i0Var3;
                i0Var.s(true);
                if (((StoryPhase) h1Var.getValue()) == storyPhase3 || ((StoryPhase) h1Var.getValue()) == StoryPhase.COLLAPSING) {
                    i0Var.j0(351134623);
                    androidx.compose.ui.q qVarB = wVar.b(nVar);
                    boolean zG5 = i0Var.g(y2Var);
                    Object objU12 = i0Var.U();
                    if (zG5 || objU12 == w0Var) {
                        objU12 = new m(y2Var, 2);
                        i0Var.t0(objU12);
                    }
                    z3 = false;
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.f(androidx.compose.ui.graphics.i0.h(qVarB, (Function1) objU12), 0.5f, androidx.compose.ui.graphics.a0.c(0.4f, aVar2.f51800g, 14), androidx.compose.foundation.shape.g.b(52.0f)), i0Var, 0);
                } else {
                    i0Var.j0(336641100);
                    z3 = false;
                }
                i0Var.s(z3);
                i0Var.s(true);
                i0Var.s(z3);
            } else {
                aVar2 = r0;
                z3 = false;
                i0Var.j0(-1097123527);
                n1.a(i0Var, n2.g(n2.s(nVar, 40.0f), 32.0f));
                i0Var.s(false);
            }
            boolean zH = i0Var.h(z9);
            if ((i7 & 7168) == 2048) {
                z3 = true;
            }
            boolean z10 = zH | z3;
            Object objU13 = i0Var.U();
            if (z10 || objU13 == w0Var) {
                function12 = function2;
                objU13 = new in.swiggy.address.v5.ui.map.j(z9, function19, function12, 8);
                i0Var.t0(objU13);
            } else {
                function12 = function2;
            }
            z.a(aVar2, z6, (Function0) objU13, null, i0Var, i7 & 14);
            a1.x(i0Var, true, true, true);
        } else {
            function12 = function2;
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final Function0 function30 = function12;
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.header_widget.ui.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i3);
                    q.i(aVar, function0, function1, function30, function3, function4, function5, function6, function7, function8, function9, function10, function11, qVar, (androidx.compose.runtime.m) obj, iT, iT2);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final float j(y2 y2Var) {
        return ((Number) y2Var.getValue()).floatValue();
    }

    public static final b1 k(GlobalPMMHeaderTitleType globalPMMHeaderTitleType, androidx.compose.runtime.m mVar) {
        int i2 = p.b[globalPMMHeaderTitleType.ordinal()];
        if (i2 == 1) {
            i0 i0Var = (i0) mVar;
            i0Var.j0(1136237019);
            b1 b1VarF = androidx.compose.ui.text.android.k.f(TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, i0Var);
            i0Var.s(false);
            return b1VarF;
        }
        if (i2 != 2) {
            throw defpackage.w.y(1136234295, (i0) mVar, false);
        }
        i0 i0Var2 = (i0) mVar;
        i0Var2.j0(1136239995);
        b1 b1VarF2 = androidx.compose.ui.text.android.k.f(TextStyleV2.HEADER2_NEUTRAL_BLACK, i0Var2);
        i0Var2.s(false);
        return b1VarF2;
    }
}
