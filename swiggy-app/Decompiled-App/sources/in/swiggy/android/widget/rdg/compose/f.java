package in.swiggy.android.widget.rdg.compose;

import androidx.compose.animation.core.r1;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.v2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.g0;
import androidx.compose.foundation.p;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.layout.b2;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.dish.compose.v;
import in.swiggy.android.widget.grid.dish.first.compose.j0;
import in.swiggy.android.widget.menu.header.compose.e0;
import in.swiggy.android.widget.rdg.compose.kit.i;
import in.swiggy.android.widget.rdg.compose.kit.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f76598a = i0.b(469762048);
    public static final long b = i0.b(905969664);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f76599c = 4.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f76600d = 12.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f76601e = 16.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f76602f = 20.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f76603g = 20.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f76604h = 16.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float f76605i = 12.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float f76606j = 3.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float f76607k = 285.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float f76608l = 15.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final float f76609m = 18.0f;
    public static final float n = 4.0f;
    public static final float o = 18.0f + 4.0f;
    public static final float p = 14.0f;
    public static final float q = 16.0f;
    public static final float r = 14.0f;
    public static final float s = 8.0f;
    public static final float t = 4.0f;
    public static final float u = 8.0f;
    public static final float v = 16.0f;

    public static final void a(j jVar, q qVar, k0 k0Var, y yVar, Function0 function0, m mVar, int i2) {
        int i3;
        k0 k0Var2;
        Function0 function1;
        q qVar2;
        q qVar3;
        jVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2120587631);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(jVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if ((i2 & 384) == 0) {
            k0Var2 = k0Var;
            i4 |= i0Var.g(k0Var2) ? 256 : 128;
        } else {
            k0Var2 = k0Var;
        }
        if ((i2 & 3072) == 0) {
            i4 |= i0Var.g(yVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            function1 = function0;
            i4 |= i0Var.i(function1) ? 16384 : 8192;
        } else {
            function1 = function0;
        }
        if (i0Var.Z(i4 & 1, (i4 & 9363) != 9362)) {
            i0Var.e0();
            if ((i2 & 1) == 0 || i0Var.F()) {
                qVar3 = n.b;
            } else {
                i0Var.c0();
                qVar3 = qVar;
            }
            i0Var.t();
            boolean zG = i0Var.g(jVar.f76656c) | i0Var.g(jVar.f76660g) | i0Var.e(jVar.f76661h);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            Object obj = objU;
            if (zG || objU == w0Var) {
                int[] iArr = {-1};
                i0Var.t0(iArr);
                obj = iArr;
            }
            int[] iArr2 = (int[]) obj;
            q qVarI = h.i(24.0f, androidx.compose.ui.draw.n.d(k.o(in.swiggy.android.widget.compose.kit.e.j(n2.e(qVar3, 1.0f), "info_container"), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f76599c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f76600d, 5), 6.0f, androidx.compose.foundation.shape.g.b(24.0f), false, f76598a, b), i0Var, 468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarO = k.o(p.d(qVarI, wVar.Q1(), i0.b), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, v, 7);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i iVar = jVar.f76659f;
            boolean z = (((i4 & 7168) ^ 3072) > 2048 && i0Var.g(yVar)) || (i4 & 3072) == 2048;
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                objU2 = new e0(yVar, 17);
                i0Var.t0(objU2);
            }
            f(iVar, (Function0) objU2, i0Var, 0);
            int i5 = i4 & 14;
            int i6 = i4 >> 3;
            d(jVar, k0Var2, yVar, function1, iArr2, i0Var, i5 | (i6 & 112) | (i6 & 896) | (i6 & 7168));
            i0Var.s(true);
            qVar2 = qVar3;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r1(jVar, qVar2, k0Var, yVar, function0, i2, 15);
        }
    }

    public static final void b(in.swiggy.android.widget.rdg.compose.kit.h hVar, m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-93853338);
        int i3 = (i0Var.g(hVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            n nVar = n.b;
            q qVarE = n2.e(nVar, 1.0f);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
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
            n1.a(i0Var, n2.g(nVar, 2.0f));
            x.g(hVar.n().f72106a, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 2, null, 2, false, null, false, null, null, null, i0Var, 1600944, 0, 8096);
            String strO = hVar.o();
            if (strO == null || StringsKt.T(strO)) {
                strO = null;
            }
            if (strO == null) {
                i0Var.j0(-240187888);
            } else {
                x0.D(i0Var, -240187887, nVar, 2.0f, i0Var);
                x.g(strO, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.COLOR_HIGHLIGHT, k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 1, null, 2, false, null, false, null, null, null, i0Var, 806907312, 0, 7584);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(hVar, i2, 15);
        }
    }

    public static final void c(in.swiggy.android.widget.rdg.compose.kit.h hVar, int i2, boolean z, Function0 function0, k0 k0Var, y yVar, m mVar, int i3) {
        androidx.compose.ui.unit.g gVar;
        in.swiggy.android.widget.compose.factory.a aVar;
        q qVarG;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(522851233);
        int i4 = i3 | (i0Var.g(hVar) ? 4 : 2) | (i0Var.e(i2) ? 32 : 16) | (i0Var.h(z) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(k0Var) ? 16384 : 8192) | (i0Var.g(yVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i4 & 1, (74899 & i4) != 74898)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            float fN0 = dVar.n0(dVar.S(i2) + 2);
            if (hVar instanceof in.swiggy.android.widget.rdg.compose.kit.a) {
                gVar = new androidx.compose.ui.unit.g(dVar.n0(dVar.S(f76607k) - (z ? 0 : dVar.S(f76608l))));
            } else {
                gVar = null;
            }
            float f2 = u;
            q qVar = n.b;
            q qVarS = n2.s(k.m(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVar), fN0);
            if (gVar != null && (qVarG = n2.g(qVar, gVar.f8729a)) != null) {
                qVar = qVarG;
            }
            q qVarThen = qVarS.then(qVar);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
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
            if (function0 == null || (aVar = (in.swiggy.android.widget.compose.factory.a) function0.invoke()) == null) {
                defpackage.e.f("RdgDishCell: missing IRendererRegistry provider (preview must supply one)");
                return;
            } else {
                androidx.compose.runtime.j.a(in.swiggy.android.widget.compose.kit.l.f69923a.a(Boolean.valueOf(gVar != null)), androidx.compose.runtime.internal.g.d(684541355, new v(aVar, hVar, k0Var, yVar, 7), i0Var), i0Var, 56);
                i0Var.s(true);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material.y(hVar, i2, z, function0, k0Var, yVar, i3, 8);
        }
    }

    public static final void d(final j jVar, final k0 k0Var, y yVar, Function0 function0, final int[] iArr, m mVar, int i2) {
        int i3;
        final y yVar2;
        Function0 function1;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1548570566);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(jVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(k0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            yVar2 = yVar;
            i3 |= i0Var.g(yVar2) ? 256 : 128;
        } else {
            yVar2 = yVar;
        }
        if ((i2 & 3072) == 0) {
            function1 = function0;
            i3 |= i0Var.i(function1) ? 2048 : 1024;
        } else {
            function1 = function0;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(iArr) ? 16384 : 8192;
        }
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            final d0 d0VarA = g0.a(0, 0, i0Var, 3);
            q qVarE = n2.e(n.b, 1.0f);
            boolean zI = ((i3 & 14) == 4) | i0Var.i(iArr) | i0Var.g(d0VarA) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048) | ((i3 & 112) == 32);
            Object objU = i0Var.U();
            if (zI || objU == l.f6605a) {
                final Function0 function2 = function1;
                Function2 function3 = new Function2() { // from class: in.swiggy.android.widget.rdg.compose.e
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Integer numValueOf;
                        int iIntValue;
                        Integer numValueOf2;
                        b2 b2Var = (b2) obj;
                        androidx.compose.ui.unit.b bVar = (androidx.compose.ui.unit.b) obj2;
                        b2Var.getClass();
                        int[] iArr2 = iArr;
                        int i4 = iArr2[0];
                        Integer numValueOf3 = Integer.valueOf(i4);
                        Integer num = null;
                        if (i4 < 0) {
                            numValueOf3 = null;
                        }
                        j jVar2 = jVar;
                        if (numValueOf3 != null) {
                            iIntValue = numValueOf3.intValue();
                        } else {
                            int iS = b2Var.S(jVar2.f76661h) + 2;
                            if (iS < 0) {
                                androidx.compose.ui.unit.j.a("width must be >= 0");
                            }
                            long jH = androidx.compose.ui.unit.c.h(iS, iS, 0, Integer.MAX_VALUE);
                            Iterator it = b2Var.n(RdgDishRailSlot.Probe, new androidx.compose.runtime.internal.f(new j0(jVar2, 16), true, 1087233664)).iterator();
                            if (it.hasNext()) {
                                numValueOf = Integer.valueOf(((y0) it.next()).R(jH).b);
                                while (it.hasNext()) {
                                    Integer numValueOf4 = Integer.valueOf(((y0) it.next()).R(jH).b);
                                    if (numValueOf.compareTo(numValueOf4) < 0) {
                                        numValueOf = numValueOf4;
                                    }
                                }
                            } else {
                                numValueOf = null;
                            }
                            int iIntValue2 = numValueOf != null ? numValueOf.intValue() : 0;
                            iArr2[0] = iIntValue2;
                            iIntValue = iIntValue2;
                        }
                        List listN = b2Var.n(RdgDishRailSlot.Content, new androidx.compose.runtime.internal.f(new in.swiggy.android.compose.search.result.filters.w(b2Var.n0(iIntValue), d0VarA, jVar2, yVar2, function2, k0Var), true, 867726005));
                        ArrayList arrayList = new ArrayList(b0.q(listN, 10));
                        Iterator it2 = listN.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(((y0) it2.next()).R(bVar.f8722a));
                        }
                        Iterator it3 = arrayList.iterator();
                        if (it3.hasNext()) {
                            numValueOf2 = Integer.valueOf(((t1) it3.next()).f7711a);
                            while (it3.hasNext()) {
                                Integer numValueOf5 = Integer.valueOf(((t1) it3.next()).f7711a);
                                if (numValueOf2.compareTo(numValueOf5) < 0) {
                                    numValueOf2 = numValueOf5;
                                }
                            }
                        } else {
                            numValueOf2 = null;
                        }
                        int iIntValue3 = numValueOf2 != null ? numValueOf2.intValue() : androidx.compose.ui.unit.b.k(bVar.f8722a);
                        Iterator it4 = arrayList.iterator();
                        if (it4.hasNext()) {
                            Integer numValueOf6 = Integer.valueOf(((t1) it4.next()).b);
                            loop1: while (true) {
                                num = numValueOf6;
                                do {
                                    if (!it4.hasNext()) {
                                        break loop1;
                                    }
                                    numValueOf6 = Integer.valueOf(((t1) it4.next()).b);
                                } while (num.compareTo(numValueOf6) >= 0);
                            }
                        }
                        return b2Var.c0(iIntValue3, num != null ? num.intValue() : androidx.compose.ui.unit.b.j(bVar.f8722a), p0.c(), new androidx.compose.foundation.pager.x(6, arrayList));
                    }
                };
                i0Var.t0(function3);
                objU = function3;
            }
            f0.b(qVarE, (Function2) objU, i0Var, 6, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r1(jVar, k0Var, yVar, function0, iArr, i2, 16);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    public static final void e(String str, String str2, boolean z, boolean z2, q qVar, m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.foundation.layout.w wVar;
        ?? r4;
        n nVar;
        Function2 function2;
        Function1 function1;
        Unit unit;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.runtime.i0 i0Var3;
        androidx.compose.runtime.i0 i0Var4;
        androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar;
        i0Var5.l0(-1617925973);
        int i3 = i2 | (i0Var5.g(str) ? 4 : 2) | (i0Var5.g(str2) ? 32 : 16) | (i0Var5.h(z) ? 256 : 128) | (i0Var5.h(z2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var5.g(qVar) ? 16384 : 8192);
        if (i0Var5.Z(i3 & 1, (i3 & 9363) != 9362)) {
            float f2 = z2 ? 3.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            float f3 = z2 ? (o - f2) - r : 4.0f;
            q qVarG = n2.g(n2.e(qVar, 1.0f), 28.0f);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM = i0Var5.m();
            q qVarD = androidx.compose.ui.j.d(i0Var5, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function0);
            } else {
                i0Var5.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var5, z0VarD, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var5, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var5, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var5, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var5, qVarD, function7);
            n nVar2 = n.b;
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
            if (z) {
                wVar = wVar2;
                r4 = 0;
                nVar = nVar2;
                function2 = function4;
                function1 = function6;
                i0Var5.j0(-1046631395);
            } else {
                i0Var5.j0(-1021089658);
                function1 = function6;
                wVar = wVar2;
                function2 = function4;
                r4 = 0;
                nVar = nVar2;
                p.a(com.google.android.play.core.appupdate.b.A0(a.ic_gradient_one_bg, i0Var5, 0), null, n2.s(n2.g(wVar2.a(nVar2, androidx.compose.ui.b.f6883f), 28.0f), 212.0f), null, o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var5, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            }
            i0Var5.s(r4);
            q qVarA = wVar.a(n2.e(nVar, 1.0f), androidx.compose.ui.b.f6881d);
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var5, 48);
            int iHashCode2 = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var5.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var5, qVarA);
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function0);
            } else {
                i0Var5.w0();
            }
            androidx.compose.runtime.j.r(i0Var5, i2VarA, function3);
            androidx.compose.runtime.j.r(i0Var5, kVarM2, function2);
            androidx.activity.a.u(iHashCode2, i0Var5, function5, i0Var5, function1);
            androidx.compose.runtime.j.r(i0Var5, qVarD2, function7);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(z ? in.swiggy.android.dls.i.dls_ck_one_blck_star : a.ic_one_round_logo, i0Var5, r4);
            n nVar3 = nVar;
            q qVarO = n2.o(k.o(nVar3, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 14.0f);
            androidx.compose.ui.layout.n nVar4 = o.b;
            p.a(cVarA0, null, qVarO, null, nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var5, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            String str3 = (str == null || StringsKt.T(str)) ? null : str;
            if (str3 == null) {
                i0Var5.j0(2018661033);
                i0Var5.s(r4);
                unit = null;
                i0Var2 = i0Var5;
            } else {
                x0.t(i0Var5, 2018661034, nVar3, f3, i0Var5);
                x.g(str3, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, j2.a(nVar3, 1.0f), 1, null, 2, false, null, false, null, null, null, i0Var5, 1597872, 0, 8096);
                androidx.compose.runtime.i0 i0Var6 = i0Var5;
                i0Var6.s(r4);
                unit = Unit.f87273a;
                i0Var2 = i0Var6;
            }
            if (unit == null) {
                i0Var2.j0(-1874530777);
                n1.a(i0Var2, j2.a(nVar3, 1.0f));
                i0Var2.s(r4);
            } else {
                i0Var2.j0(-1874545719);
                i0Var2.s(r4);
            }
            if (z) {
                i0Var2.j0(1991993377);
                i0Var2.s(r4);
                i0Var3 = i0Var2;
            } else {
                i0Var2.j0(2019179726);
                p.a(com.google.android.play.core.appupdate.b.A0(a.ic_one_on_both_b_and_w, i0Var2, r4), null, n2.g(nVar3, 10.0f), null, nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                String str4 = (str2 == null || StringsKt.T(str2)) ? null : str2;
                if (str4 == null) {
                    i0Var2.j0(2019501381);
                    i0Var4 = i0Var2;
                } else {
                    x0.t(i0Var2, 2019501382, nVar3, 2.0f, i0Var2);
                    androidx.compose.runtime.i0 i0Var7 = i0Var2;
                    x.g(str4, TextStyleV2.OVERLINE_NEUTRAL_REGULAR, TextColor.COLOR_SWIGGY_ONE, null, 1, null, 0, false, null, false, null, null, null, i0Var7, 805331376, 0, 7656);
                    i0Var4 = i0Var7;
                }
                i0Var4.s(r4);
                h.v(nVar3, 10.0f, i0Var4, r4);
                i0Var3 = i0Var4;
            }
            i0Var3.s(true);
            i0Var3.s(true);
            i0Var = i0Var3;
        } else {
            i0Var5.c0();
            i0Var = i0Var5;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material.x(str, str2, z, z2, qVar, i2);
        }
    }

    public static final void f(final i iVar, final Function0 function0, m mVar, final int i2) {
        final Function0 function1;
        Function2 function2;
        y1 y1VarW;
        Function0 function3;
        Function2 function4;
        Function2 function5;
        Function1 function6;
        Function2 function7;
        androidx.compose.foundation.layout.f fVar;
        boolean z;
        float f2;
        Function2 function8;
        n nVar;
        Function2 function9;
        androidx.compose.foundation.layout.f fVar2;
        boolean z2;
        boolean z3;
        androidx.compose.foundation.layout.f fVar3;
        Function2 function10;
        Function2 function11;
        Function2 function12;
        Function1 function13;
        Function2 function14;
        String str;
        boolean z4;
        boolean z5;
        boolean z6;
        n nVar2;
        androidx.compose.ui.g gVar;
        Function2 function15;
        Function1 function16;
        androidx.compose.foundation.layout.f fVar4;
        Function2 function17;
        float f3;
        Function2 function18;
        androidx.compose.ui.f fVar5;
        boolean z7;
        boolean z8;
        boolean z9;
        final i iVar2 = iVar;
        androidx.compose.ui.f fVar6 = androidx.compose.ui.b.f6888k;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(753877784);
        int i3 = i0Var.S ? -i0Var.I.v : i0Var.G.f6392i;
        int i4 = i2 | (i0Var.g(iVar2) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            n nVar3 = n.b;
            q qVarC = in.swiggy.android.widget.compose.kit.e.c(in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar3, 1.0f), "restaurant_details"), function0);
            String str2 = iVar2.f76655l;
            boolean z10 = iVar2.f76651h;
            String str3 = iVar2.f76647d;
            String str4 = iVar2.f76649f;
            String str5 = iVar2.f76648e;
            String str6 = iVar2.f76646c;
            boolean z11 = iVar2.f76650g;
            boolean z12 = iVar2.b;
            q qVarN = k.n(qVarC, f76601e, f76602f, f76603g, (str2 == null || StringsKt.T(str2)) ? f76604h : f76605i);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = k.f3587c;
            a0 a0VarA = z.a(dVar, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function19 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function19);
            } else {
                i0Var.w0();
            }
            Function2 function20 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function20);
            Function2 function21 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function21);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function22 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function22);
            Function1 function23 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function23);
            Function2 function24 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function24);
            i0Var.j0(718806980);
            q qVarE = n2.e(nVar3, 1.0f);
            androidx.compose.ui.f fVar7 = androidx.compose.ui.b.f6887j;
            String str7 = str3;
            androidx.compose.foundation.layout.f fVar8 = k.f3586a;
            i2 i2VarA = g2.a(fVar8, fVar7, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarE);
            i0Var.n0();
            if (i0Var.S) {
                function3 = function19;
                i0Var.l(function3);
            } else {
                function3 = function19;
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function20);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function21);
            androidx.activity.a.u(iHashCode2, i0Var, function22, i0Var, function23);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function24);
            if (z12) {
                i0Var.j0(-1554500983);
                fVar = fVar8;
                function5 = function21;
                function6 = function23;
                function7 = function22;
                function4 = function20;
                z = false;
                f2 = 1.0f;
                p.a(com.google.android.play.core.appupdate.b.A0(a.dls_ic_ad_label_20dp_light, i0Var, 0), null, n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, 1, n2.o(k.o(nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, n, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), f76609m)), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            } else {
                function4 = function20;
                function5 = function21;
                function6 = function23;
                function7 = function22;
                fVar = fVar8;
                z = false;
                f2 = 1.0f;
                i0Var.j0(-1568959600);
            }
            i0Var.s(z);
            boolean z13 = z;
            Function0 function25 = function3;
            x.g(iVar2.f76645a, TextStyleV2.HEADER2_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, new androidx.compose.foundation.layout.r1(f2, true), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
            i0Var = i0Var;
            String str8 = iVar2.f76654k;
            String str9 = null;
            if (str8 == null || StringsKt.T(str8)) {
                str8 = null;
            }
            if (str8 == null) {
                i0Var.j0(-1553255373);
                i0Var.s(z13);
                z3 = z13;
                nVar = nVar3;
                function8 = function4;
                function9 = function5;
                fVar2 = fVar;
                z2 = true;
            } else {
                x0.t(i0Var, -1553255372, r16, 12.0f, i0Var);
                q qVarO = k.o(new v2(androidx.compose.ui.b.f6889l), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, 7);
                androidx.compose.foundation.layout.f fVar9 = fVar;
                i2 i2VarA2 = g2.a(fVar9, fVar6, i0Var, 48);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function25);
                } else {
                    i0Var.w0();
                }
                Function2 function26 = function4;
                androidx.compose.runtime.j.r(i0Var, i2VarA2, function26);
                Function2 function27 = function5;
                androidx.compose.runtime.j.r(i0Var, kVarM3, function27);
                androidx.activity.a.u(iHashCode3, i0Var, function7, i0Var, function6);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function24);
                function8 = function26;
                nVar = r16;
                function9 = function27;
                fVar2 = fVar9;
                x.g(str8, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_BUTTON_SECONDARY, null, 1, null, 1, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
                in.swiggy.android.dls.icon.compose.b bVar = androidx.transition.h.f12101d;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp);
                    androidx.transition.h.f12101d = bVar;
                }
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, n2.o(nVar, 12.0f), IconColor.TEXT_COLOR_BUTTON_SECONDARY, false, i0Var, 3504, 16);
                i0Var = i0Var;
                z2 = true;
                i0Var.s(true);
                z3 = false;
                i0Var.s(false);
            }
            i0Var.s(z2);
            float f4 = o;
            if (str6 == null && str7 == null) {
                i0Var.j0(704182388);
                i0Var.s(z3);
                fVar6 = fVar6;
                z4 = z2;
                function11 = function8;
                function10 = function9;
                function12 = function7;
                function13 = function6;
                function14 = function24;
                fVar3 = fVar2;
            } else {
                i0Var.j0(721179192);
                n1.a(i0Var, n2.g(nVar, f76606j));
                fVar3 = fVar2;
                i2 i2VarA3 = g2.a(fVar3, fVar6, i0Var, 48);
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                q qVarD4 = androidx.compose.ui.j.d(i0Var, nVar);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function25);
                } else {
                    i0Var.w0();
                }
                Function2 function28 = function8;
                androidx.compose.runtime.j.r(i0Var, i2VarA3, function28);
                Function2 function29 = function9;
                androidx.compose.runtime.j.r(i0Var, kVarM4, function29);
                Function2 function30 = function7;
                Function1 function31 = function6;
                androidx.activity.a.u(iHashCode4, i0Var, function30, i0Var, function31);
                androidx.compose.runtime.j.r(i0Var, qVarD4, r30);
                if (str6 == null) {
                    i0Var.j0(1412599344);
                    i0Var.s(false);
                    function10 = function29;
                    function14 = r30;
                    function12 = function30;
                    function11 = function28;
                    function13 = function31;
                    z4 = z2;
                    str = str6;
                    z5 = false;
                } else {
                    i0Var.j0(1412599345);
                    float f5 = z12 ? 3.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_rating_20dp, i0Var, 0);
                    n nVar4 = nVar;
                    q qVarO2 = k.o(nVar4, f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    float f6 = p;
                    function10 = function29;
                    function11 = function28;
                    function12 = function30;
                    function13 = function31;
                    function14 = r30;
                    nVar = nVar4;
                    p.a(cVarA0, null, n2.o(qVarO2, f6), null, o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    n1.a(i0Var, n2.s(nVar, z12 ? (f4 - f5) - f6 : 4.0f));
                    androidx.compose.runtime.i0 i0Var2 = i0Var;
                    str = str6;
                    z4 = z2;
                    x.g(str, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 1, null, 0, false, null, false, null, null, null, i0Var2, 805331376, 0, 7656);
                    i0Var = i0Var2;
                    z5 = false;
                    i0Var.s(false);
                }
                if (str7 == null || StringsKt.T(str7)) {
                    str7 = null;
                }
                if (str7 == null) {
                    i0Var.j0(1414104115);
                } else {
                    i0Var.j0(1414104116);
                    if (str != null) {
                        x0.t(i0Var, -386360886, nVar, 4.0f, i0Var);
                        androidx.compose.runtime.i0 i0Var3 = i0Var;
                        x.g("•", TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 1, null, 0, false, null, false, null, null, null, i0Var3, 805331382, 0, 7656);
                        i0Var = i0Var3;
                        h.v(nVar, 4.0f, i0Var, false);
                    } else {
                        i0Var.j0(-405192580);
                        i0Var.s(false);
                    }
                    androidx.compose.runtime.i0 i0Var4 = i0Var;
                    x.g(str7, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 1, null, 0, false, null, false, null, null, null, i0Var4, 805331376, 0, 7656);
                    i0Var = i0Var4;
                    z5 = false;
                }
                i0Var.s(z5);
                i0Var.s(z4);
                i0Var.s(z5);
            }
            String str10 = iVar.f76655l;
            if (str10 == null || StringsKt.T(str10)) {
                str10 = null;
            }
            if (str10 == null) {
                i0Var.j0(723925791);
                boolean z14 = false;
                i0Var.s(false);
                if (str5 == null && str4 == null && !z11) {
                    i0Var.j0(704182388);
                    i0Var.s(false);
                    iVar2 = iVar;
                    z9 = z4;
                } else {
                    i0Var.j0(724521085);
                    boolean z15 = (str5 == null || StringsKt.T(str5)) ? z4 : false;
                    boolean z16 = (str4 == null || StringsKt.T(str4)) ? z4 : false;
                    if (z15 && z16) {
                        i0Var.j0(704182388);
                        z6 = false;
                    } else {
                        z6 = false;
                        x0.D(i0Var, 724746796, nVar, 4.0f, i0Var);
                    }
                    i0Var.s(z6);
                    float f7 = (!z11 || z15) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 12.0f;
                    q qVarThen = n2.e(nVar, 1.0f).then(z11 ? n2.i(f7 + 28.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar) : nVar);
                    androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
                    z0 z0VarD = r.d(gVar2, false);
                    int iHashCode5 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
                    q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarThen);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function25);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD, function11);
                    Function2 function32 = function10;
                    androidx.compose.runtime.j.r(i0Var, kVarM5, function32);
                    Function2 function33 = function12;
                    Function1 function34 = function13;
                    androidx.activity.a.u(iHashCode5, i0Var, function33, i0Var, function34);
                    Function2 function35 = function14;
                    androidx.compose.runtime.j.r(i0Var, qVarD5, function35);
                    q qVarE2 = n2.e(nVar, 1.0f);
                    a0 a0VarA2 = z.a(dVar, eVar, i0Var, 0);
                    int iHashCode6 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM6 = i0Var.m();
                    q qVarD6 = androidx.compose.ui.j.d(i0Var, qVarE2);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function25);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA2, function11);
                    androidx.compose.runtime.j.r(i0Var, kVarM6, function32);
                    androidx.activity.a.u(iHashCode6, i0Var, function33, i0Var, function34);
                    androidx.compose.runtime.j.r(i0Var, qVarD6, function35);
                    if (str5 == null || StringsKt.T(str5)) {
                        str5 = null;
                    }
                    if (str5 == null) {
                        i0Var.j0(1334459768);
                        z7 = false;
                        i0Var.s(false);
                        nVar2 = nVar;
                        gVar = gVar2;
                        function18 = function32;
                        function17 = function35;
                        function15 = function33;
                        function16 = function34;
                        fVar5 = fVar6;
                        fVar4 = fVar3;
                    } else {
                        i0Var.j0(1334459769);
                        q qVarO3 = k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (!z11 || z10) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 120.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                        androidx.compose.ui.f fVar10 = fVar6;
                        androidx.compose.foundation.layout.f fVar11 = fVar3;
                        i2 i2VarA4 = g2.a(fVar11, fVar10, i0Var, 48);
                        int iHashCode7 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM7 = i0Var.m();
                        q qVarD7 = androidx.compose.ui.j.d(i0Var, qVarO3);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function25);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, i2VarA4, function11);
                        androidx.compose.runtime.j.r(i0Var, kVarM7, function32);
                        androidx.activity.a.u(iHashCode7, i0Var, function33, i0Var, function34);
                        androidx.compose.runtime.j.r(i0Var, qVarD7, function35);
                        float f8 = z12 ? 2.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_offers_icon, i0Var, 0);
                        n nVar5 = nVar;
                        q qVarO4 = k.o(nVar5, f8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                        nVar2 = nVar5;
                        float f9 = q;
                        gVar = gVar2;
                        function15 = function33;
                        function16 = function34;
                        fVar4 = fVar11;
                        function17 = function35;
                        p.a(cVarA1, null, n2.o(qVarO4, f9), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
                        if (z12) {
                            f3 = (f4 - f8) - f9;
                        } else {
                            f3 = z10 ? 3.0f : 4.0f;
                        }
                        n1.a(i0Var, n2.s(nVar2, f3));
                        androidx.compose.runtime.i0 i0Var5 = i0Var;
                        function18 = function32;
                        fVar5 = fVar10;
                        x.g(str5, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var5, 1597872, 0, 8104);
                        i0Var = i0Var5;
                        i0Var.s(true);
                        z7 = false;
                        i0Var.s(false);
                    }
                    if (str4 != null && !StringsKt.T(str4)) {
                        str9 = str4;
                    }
                    if (str9 == null) {
                        i0Var.j0(1336295557);
                        i0Var.s(z7);
                        z8 = true;
                    } else {
                        x0.D(i0Var, 1336295558, nVar2, 4.0f, i0Var);
                        i2 i2VarA5 = g2.a(fVar4, fVar5, i0Var, 48);
                        int iHashCode8 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM8 = i0Var.m();
                        q qVarD8 = androidx.compose.ui.j.d(i0Var, nVar2);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function25);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, i2VarA5, function11);
                        androidx.compose.runtime.j.r(i0Var, kVarM8, function18);
                        androidx.activity.a.u(iHashCode8, i0Var, function15, i0Var, function16);
                        androidx.compose.runtime.j.r(i0Var, qVarD8, function17);
                        p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ic_free_del_scooter, i0Var, 0), null, n2.o(nVar2, 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                        n1.a(i0Var, n2.s(nVar2, 4.0f));
                        androidx.compose.runtime.i0 i0Var6 = i0Var;
                        x.g(str9, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var6, 1597872, 0, 8104);
                        i0Var = i0Var6;
                        z8 = true;
                        i0Var.s(true);
                        i0Var.s(false);
                    }
                    i0Var.s(z8);
                    if (z11) {
                        i0Var.j0(1270346364);
                        iVar2 = iVar;
                        e(iVar2.f76652i, iVar2.f76653j, iVar2.f76651h, iVar2.b, k.o(androidx.compose.foundation.layout.w.f3660a.a(nVar2, gVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f7, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, 0);
                        z14 = false;
                    } else {
                        z14 = false;
                        iVar2 = iVar;
                        i0Var.j0(1246011612);
                    }
                    i0Var.s(z14);
                    z9 = true;
                    i0Var.s(true);
                    i0Var.s(z14);
                }
                i0Var.s(z14);
                i0Var.s(z9);
                function1 = function0;
            } else {
                x0.D(i0Var, 723925792, nVar, 4.0f, i0Var);
                androidx.compose.runtime.i0 i0Var7 = i0Var;
                x.g(str10, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 2, null, 2, false, null, false, null, null, null, i0Var7, 1597872, 0, 8104);
                i0Var7.z(i3);
                y1VarW = i0Var7.w();
                if (y1VarW == null) {
                    return;
                }
                final int i5 = 0;
                function2 = new Function2(iVar, function0, i2, i5) { // from class: in.swiggy.android.widget.rdg.compose.d

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f76591a;
                    public final /* synthetic */ i b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ Function0 f76592c;

                    {
                        this.f76591a = i5;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i6 = this.f76591a;
                        m mVar2 = (m) obj;
                        ((Integer) obj2).getClass();
                        switch (i6) {
                            case 0:
                                f.f(this.b, this.f76592c, mVar2, androidx.compose.runtime.j.t(1));
                                break;
                            default:
                                f.f(this.b, this.f76592c, mVar2, androidx.compose.runtime.j.t(1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
            y1VarW.f6839d = function2;
        }
        function1 = function0;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i6 = 1;
            function2 = new Function2(iVar2, function1, i2, i6) { // from class: in.swiggy.android.widget.rdg.compose.d

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f76591a;
                public final /* synthetic */ i b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function0 f76592c;

                {
                    this.f76591a = i6;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i7 = this.f76591a;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).getClass();
                    switch (i7) {
                        case 0:
                            f.f(this.b, this.f76592c, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            f.f(this.b, this.f76592c, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }
}
