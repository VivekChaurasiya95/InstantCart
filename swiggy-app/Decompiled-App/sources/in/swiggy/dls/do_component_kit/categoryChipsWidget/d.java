package in.swiggy.dls.do_component_kit.categoryChipsWidget;

import android.content.Context;
import android.content.res.Configuration;
import android.media.AudioManager;
import android.view.View;
import androidx.compose.foundation.e0;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.draw.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.platform.t1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.x0;
import androidx.compose.ui.text.z0;
import androidx.compose.ui.unit.g;
import com.facebook.internal.x;
import com.google.android.gms.dynamite.f;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.k0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.j;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d {
    /* JADX WARN: Code duplicated, block: B:126:0x0281  */
    /* JADX WARN: Code duplicated, block: B:127:0x0283  */
    /* JADX WARN: Code duplicated, block: B:133:0x0291  */
    /* JADX WARN: Code duplicated, block: B:136:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:137:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:142:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:145:0x02f8  */
    public static final void a(final String str, final boolean z, Function0 function0, final long j2, final long j3, final TextColor textColor, final TextColor textColor2, final long j4, final long j5, final float f2, final float f3, float f4, m mVar, final int i2, final int i3) {
        int i4;
        float f5;
        i0 i0Var;
        boolean z2;
        int i5;
        w0 w0Var;
        Float fValueOf;
        w0 w0Var2;
        boolean z3;
        boolean z4;
        Object objU;
        int iJ;
        Function0 function1;
        Function2 function2;
        final Function0 function3 = function0;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-88857429);
        int i6 = i2 | (i0Var2.g(str) ? 4 : 2) | (i0Var2.h(z) ? 32 : 16) | (i0Var2.i(function3) ? 256 : 128) | (i0Var2.f(j2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.f(j3) ? 16384 : 8192) | (i0Var2.e(textColor == null ? -1 : textColor.ordinal()) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.e(textColor2 != null ? textColor2.ordinal() : -1) ? 1048576 : 524288) | (i0Var2.f(j4) ? 8388608 : 4194304) | (i0Var2.f(j5) ? 67108864 : 33554432) | (i0Var2.d(f2) ? 536870912 : 268435456);
        if ((i3 & 6) == 0) {
            i4 = i3 | (i0Var2.d(f3) ? 4 : 2);
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var2.d(f4) ? 32 : 16;
        }
        int i7 = i4;
        if (i0Var2.Z(i6 & 1, ((306783379 & i6) == 306783378 && (i7 & 19) == 18) ? false : true)) {
            long j6 = z ? j2 : j3;
            TextColor textColor3 = z ? textColor : textColor2;
            long j7 = z ? j4 : j5;
            androidx.compose.ui.hapticfeedback.a aVar = (androidx.compose.ui.hapticfeedback.a) i0Var2.k(i1.f8070l);
            float f6 = ((Configuration) i0Var2.k(AndroidCompositionLocals_androidKt.f7932a)).screenWidthDp * 0.35f;
            b1 b1Var = f.r0(i0Var2).z;
            z0 z0VarE = l.E(i0Var2);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
            int i8 = i6 & 14;
            boolean zD = i0Var2.d(dVar.s0()) | (i8 == 4) | i0Var2.d(f6) | i0Var2.g(b1Var);
            Object objU2 = i0Var2.U();
            w0 w0Var3 = androidx.compose.runtime.l.f6605a;
            if (zD || objU2 == w0Var3) {
                int iS = dVar.S(f6 - 32.0f);
                z2 = false;
                i5 = i8;
                w0Var = w0Var3;
                x0 x0VarA = z0.a(z0VarE, str, b1Var, 2, 2, androidx.compose.ui.unit.c.b(0, iS, 0, 0, 13), null, 968);
                Iterator it = r.k(0, x0VarA.b.f8697f).iterator();
                j jVar = (j) it;
                if (jVar.f87490c) {
                    k0 k0Var = (k0) it;
                    int iNextInt = k0Var.nextInt();
                    float fCeil = (float) Math.ceil(x0VarA.f(iNextInt) - x0VarA.e(iNextInt));
                    while (jVar.f87490c) {
                        int iNextInt2 = k0Var.nextInt();
                        fCeil = Math.max(fCeil, (float) Math.ceil(x0VarA.f(iNextInt2) - x0VarA.e(iNextInt2)));
                    }
                    fValueOf = Float.valueOf(fCeil);
                } else {
                    fValueOf = null;
                }
                objU2 = new g(((g) r.a(new g(dVar.o0(fValueOf != null ? fValueOf.floatValue() : iS) + 32.0f), new g(f6))).f8729a);
                i0Var2.t0(objU2);
            } else {
                w0Var = w0Var3;
                i5 = i8;
                z2 = false;
            }
            float f7 = ((g) objU2).f8729a;
            boolean z5 = ((i7 & 14) == 4 ? true : z2) | ((i6 & 1879048192) == 536870912 ? true : z2) | ((i7 & 112) == 32 ? true : z2);
            Object objU3 = i0Var2.U();
            if (z5) {
                w0Var2 = w0Var;
            } else {
                w0Var2 = w0Var;
                if (objU3 != w0Var2) {
                    f5 = f4;
                }
                q qVarF = p.f(p.d(n.a(n2.s(androidx.compose.ui.graphics.i0.h(androidx.compose.ui.n.b, (Function1) objU3), f7), androidx.compose.foundation.shape.g.b(30.0f)), j6, androidx.compose.ui.graphics.i0.b), 1.0f, j7, androidx.compose.foundation.shape.g.b(30.0f));
                boolean zI = i0Var2.i(aVar);
                if ((i6 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                z4 = zI | z3;
                objU = i0Var2.U();
                if (!z4 || objU == w0Var2) {
                    function3 = function0;
                    objU = new in.swiggy.dls.componentkit.searchbar.hint.c(4, aVar, function3);
                    i0Var2.t0(objU);
                } else {
                    function3 = function0;
                }
                q qVarL = k.l(androidx.compose.ui.j.a(qVarF, t1.a(), new e0(0, (Function0) objU)), 16.0f, 8.0f);
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6881d, z2);
                iJ = t.j(i0Var2);
                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                q qVarD = androidx.compose.ui.j.d(i0Var2, qVarL);
                androidx.compose.ui.node.g.N0.getClass();
                function1 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                function2 = androidx.compose.ui.node.f.f7800j;
                if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ))) {
                    w.A(iJ, i0Var2, iJ, function2);
                }
                androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                if (textColor3 == null) {
                    textColor3 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                }
                x.g(str, TextStyleV2.OVERLINE_NEUTRAL_BOLD_SPACED, textColor3, null, 2, new androidx.compose.ui.text.style.j(1), 2, false, null, false, null, null, null, i0Var2, i5 | 1597488, 0, 8072);
                i0Var = i0Var2;
                i0Var.s(true);
            }
            f5 = f4;
            objU3 = new in.swiggy.dls.componentkit.orderitemcard.ui.common.a(f2, f3, f5, 1);
            i0Var2.t0(objU3);
            q qVarF2 = p.f(p.d(n.a(n2.s(androidx.compose.ui.graphics.i0.h(androidx.compose.ui.n.b, (Function1) objU3), f7), androidx.compose.foundation.shape.g.b(30.0f)), j6, androidx.compose.ui.graphics.i0.b), 1.0f, j7, androidx.compose.foundation.shape.g.b(30.0f));
            boolean zI2 = i0Var2.i(aVar);
            if ((i6 & 896) == 256) {
                z3 = true;
            } else {
                z3 = z2;
            }
            z4 = zI2 | z3;
            objU = i0Var2.U();
            if (z4) {
                function3 = function0;
                objU = new in.swiggy.dls.componentkit.searchbar.hint.c(4, aVar, function3);
                i0Var2.t0(objU);
            } else {
                function3 = function0;
                objU = new in.swiggy.dls.componentkit.searchbar.hint.c(4, aVar, function3);
                i0Var2.t0(objU);
            }
            q qVarL2 = k.l(androidx.compose.ui.j.a(qVarF2, t1.a(), new e0(0, (Function0) objU)), 16.0f, 8.0f);
            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6881d, z2);
            iJ = t.j(i0Var2);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarL2);
            androidx.compose.ui.node.g.N0.getClass();
            function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, androidx.compose.ui.node.f.f7796f);
            function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var2.S) {
                w.A(iJ, i0Var2, iJ, function2);
            } else {
                w.A(iJ, i0Var2, iJ, function2);
            }
            androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
            if (textColor3 == null) {
                textColor3 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
            }
            x.g(str, TextStyleV2.OVERLINE_NEUTRAL_BOLD_SPACED, textColor3, null, 2, new androidx.compose.ui.text.style.j(1), 2, false, null, false, null, null, null, i0Var2, i5 | 1597488, 0, 8072);
            i0Var = i0Var2;
            i0Var.s(true);
        } else {
            f5 = f4;
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final float f8 = f5;
            y1VarW.f6839d = new Function2(str, z, function3, j2, j3, textColor, textColor2, j4, j5, f2, f3, f8, i2, i3) { // from class: in.swiggy.dls.do_component_kit.categoryChipsWidget.c

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f82476a;
                public final /* synthetic */ boolean b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function0 f82477c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f82478d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ long f82479e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ TextColor f82480f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ TextColor f82481g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ long f82482h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ long f82483i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ float f82484j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ float f82485k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ float f82486l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                public final /* synthetic */ int f82487m;

                {
                    this.f82487m = i3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    int iT2 = androidx.compose.runtime.j.t(this.f82487m);
                    d.a(this.f82476a, this.b, this.f82477c, this.f82478d, this.f82479e, this.f82480f, this.f82481g, this.f82482h, this.f82483i, this.f82484j, this.f82485k, this.f82486l, (m) obj, iT, iT2);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(final q qVar, final List list, final String str, final Function1 function1, final long j2, final long j3, final TextColor textColor, final TextColor textColor2, final long j4, final long j5, int i2, int i3, m mVar, final int i4) {
        final int i5;
        final int i6;
        int i7;
        int i8;
        list.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1502886598);
        int i9 = i4 | (i0Var.g(qVar) ? 4 : 2) | (i0Var.i(list) ? 32 : 16) | (i0Var.g(str) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.f(j2) ? 16384 : 8192) | (i0Var.f(j3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.f(j4) ? 67108864 : 33554432) | (i0Var.f(j5) ? 536870912 : 268435456);
        if (i0Var.Z(i9 & 1, (306783379 & i9) != 306783378)) {
            i0Var.e0();
            if ((i4 & 1) == 0 || i0Var.F()) {
                i7 = 150;
                i8 = 400;
            } else {
                i0Var.c0();
                i7 = i2;
                i8 = i3;
            }
            i0Var.t();
            q qVarO = k.o(n2.y(androidx.compose.ui.n.b, null, 3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5.0f, 7);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6886i, false);
            int iJ = t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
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
                w.A(iJ, i0Var, iJ, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            int i10 = i7;
            c(n2.z(qVar, null, 3), list, i10, i8, androidx.compose.runtime.internal.g.d(-1293148872, new e() { // from class: in.swiggy.dls.do_component_kit.categoryChipsWidget.a
                @Override // kotlin.jvm.functions.e
                public final Object c0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    int i11;
                    in.swiggy.dls.do_component_kit.categoryChipsWidget.model.a aVar = (in.swiggy.dls.do_component_kit.categoryChipsWidget.model.a) obj;
                    float fFloatValue = ((Float) obj2).floatValue();
                    float fFloatValue2 = ((Float) obj3).floatValue();
                    m mVar2 = (m) obj4;
                    int iIntValue = ((Integer) obj5).intValue();
                    aVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        i11 = (((i0) mVar2).g(aVar) ? 4 : 2) | iIntValue;
                    } else {
                        i11 = iIntValue;
                    }
                    if ((iIntValue & 48) == 0) {
                        i11 |= ((i0) mVar2).d(fFloatValue) ? 32 : 16;
                    }
                    if ((iIntValue & 384) == 0) {
                        i11 |= ((i0) mVar2).d(fFloatValue2) ? 256 : 128;
                    }
                    i0 i0Var2 = (i0) mVar2;
                    if (i0Var2.Z(i11 & 1, (i11 & 1171) != 1170)) {
                        String str2 = aVar.f82488a;
                        boolean zEquals = str2.equals(str);
                        Function1 function3 = function1;
                        boolean zG = i0Var2.g(function3) | ((i11 & 14) == 4);
                        Object objU = i0Var2.U();
                        if (zG || objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.dls.componentkit.searchbar.hint.c(3, function3, aVar);
                            i0Var2.t0(objU);
                        }
                        d.a(str2, zEquals, (Function0) objU, j2, j3, textColor, textColor2, j4, j5, aVar.f82489c, fFloatValue, fFloatValue2, i0Var2, 0, (i11 >> 3) & 126);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, (i9 & 112) | 28032);
            i0Var.s(true);
            i5 = i10;
            i6 = i8;
        } else {
            i0Var.c0();
            i5 = i2;
            i6 = i3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(list, str, function1, j2, j3, textColor, textColor2, j4, j5, i5, i6, i4) { // from class: in.swiggy.dls.do_component_kit.categoryChipsWidget.b
                public final /* synthetic */ List b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f82466c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function1 f82467d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ long f82468e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ long f82469f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ TextColor f82470g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ TextColor f82471h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ long f82472i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ long f82473j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ int f82474k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ int f82475l;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(14155777);
                    d.b(this.f82465a, this.b, this.f82466c, this.f82467d, this.f82468e, this.f82469f, this.f82470g, this.f82471h, this.f82472i, this.f82473j, this.f82474k, this.f82475l, (m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(q qVar, List list, int i2, int i3, androidx.compose.runtime.internal.f fVar, m mVar, int i4) {
        int i5;
        i0 i0Var;
        List list2;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-2022317496);
        int i6 = (i4 & 6) == 0 ? (i0Var2.g(qVar) ? 4 : 2) | i4 : i4;
        if ((i4 & 48) == 0) {
            i6 |= i0Var2.i(list) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 = i2;
            i6 |= i0Var2.e(i5) ? 256 : 128;
        } else {
            i5 = i2;
        }
        if ((i4 & 3072) == 0) {
            i6 |= i0Var2.e(i3) ? Barcode.FORMAT_PDF417 : 1024;
        }
        androidx.compose.runtime.internal.f fVar2 = fVar;
        if ((i4 & 24576) == 0) {
            i6 |= i0Var2.i(fVar2) ? 16384 : 8192;
        }
        int i7 = i6;
        if (i0Var2.Z(i7 & 1, (i7 & 9363) != 9362)) {
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                Object systemService = context.getSystemService("audio");
                systemService.getClass();
                objU = (AudioManager) systemService;
                i0Var2.t0(objU);
            }
            AudioManager audioManager = (AudioManager) objU;
            boolean zE = i0Var2.e(list.size());
            Object objU2 = i0Var2.U();
            Object obj = objU2;
            if (zE || objU2 == w0Var) {
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i8 = 0; i8 < size; i8++) {
                    arrayList.add(androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                }
                i0Var2.t0(arrayList);
                obj = arrayList;
            }
            List list3 = (List) obj;
            Object objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = t.p(EmptyList.f87280a);
                i0Var2.t0(objU3);
            }
            h1 h1Var = (h1) objU3;
            Integer numValueOf = Integer.valueOf(list.size());
            boolean zI = ((i7 & 896) == 256) | i0Var2.i(list) | i0Var2.i(view) | i0Var2.i(audioManager) | i0Var2.i(list3) | ((i7 & 7168) == 2048);
            Object objU4 = i0Var2.U();
            if (zI || objU4 == w0Var) {
                CategoryChipsWidgetKt$ManualCurvedLayout$1$1 categoryChipsWidgetKt$ManualCurvedLayout$1$1 = new CategoryChipsWidgetKt$ManualCurvedLayout$1$1(list, i5, view, audioManager, list3, i3, null);
                list2 = list;
                i0Var2.t0(categoryChipsWidgetKt$ManualCurvedLayout$1$1);
                objU4 = categoryChipsWidgetKt$ManualCurvedLayout$1$1;
            } else {
                list2 = list;
            }
            androidx.compose.runtime.j.g(i0Var2, numValueOf, (Function2) objU4);
            q qVarZ = n2.z(qVar, null, 3);
            boolean zI2 = i0Var2.i(list2);
            Object objU5 = i0Var2.U();
            if (zI2 || objU5 == w0Var) {
                objU5 = new in.swiggy.android.compose.search.result.veg.b(1, list2, h1Var);
                i0Var2.t0(objU5);
            }
            androidx.compose.ui.layout.z0 z0Var = (androidx.compose.ui.layout.z0) objU5;
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarZ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0Var, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var2.j0(-1050715324);
            int i9 = 0;
            for (Object obj2 : list2) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    a0.p();
                    throw null;
                }
                in.swiggy.dls.do_component_kit.categoryChipsWidget.model.a aVar = (in.swiggy.dls.do_component_kit.categoryChipsWidget.model.a) obj2;
                float fFloatValue = (((List) h1Var.getValue()).isEmpty() || i9 >= ((List) h1Var.getValue()).size()) ? 0.0f : ((Number) ((List) h1Var.getValue()).get(i9)).floatValue();
                i0Var2.g0(163793833, aVar.f82488a);
                fVar2.c0(aVar, ((androidx.compose.animation.core.b) list3.get(i9)).d(), Float.valueOf(fFloatValue), i0Var2, Integer.valueOf((i7 >> 3) & 7168));
                i0Var2.s(false);
                fVar2 = fVar;
                i9 = i10;
            }
            i0 i0Var3 = i0Var2;
            i0Var3.s(false);
            i0Var3.s(true);
            i0Var = i0Var3;
        } else {
            i0 i0Var4 = i0Var2;
            i0Var4.c0();
            i0Var = i0Var4;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.c(qVar, list, i2, i3, fVar, i4);
        }
    }
}
