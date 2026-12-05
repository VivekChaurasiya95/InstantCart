package in.swiggy.android.widget.discovery.facets.compose;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import androidx.appcompat.app.c0;
import androidx.compose.animation.core.o1;
import androidx.compose.animation.core.w1;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.g0;
import androidx.compose.foundation.lazy.v;
import androidx.compose.material.b2;
import androidx.compose.material.k1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.s0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.facebook.internal.x;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.dls.filterchip.FilterUiSize;
import in.swiggy.android.dls.filterchip.inline.UIType;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.track.v4.service.a0;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetChipType;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetSelectionType;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetsRowType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class q {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v5 */
    public static final void a(String str, boolean z, Integer num, in.swiggy.android.widget.discovery.facets.compose.kit.e eVar, boolean z2, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        boolean z3;
        boolean z4;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1290655485);
        int i3 = i2 | (i0Var2.g(str) ? 4 : 2) | (i0Var2.h(z) ? 32 : 16) | (i0Var2.g(num) ? 256 : 128) | (i0Var2.g(eVar) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.h(z2) ? 16384 : 8192);
        if (i0Var2.Z(i3 & 1, (i3 & 9363) != 9362)) {
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function5);
            if ((num != null ? num.intValue() : 0) == 0) {
                i0Var2.j0(1149336303);
                z3 = false;
                d(eVar, z, false, i0Var2, ((i3 >> 9) & 14) | 384 | (i3 & 112));
                if (r(eVar)) {
                    x0.t(i0Var2, -1625486245, nVar, 6.0f, i0Var2);
                } else {
                    i0Var2.j0(1120419875);
                }
                i0Var2.s(false);
            } else {
                z3 = false;
                i0Var2.j0(1120419875);
            }
            i0Var2.s(z3);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6881d, z3);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, nVar);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function5);
            Integer num2 = null;
            if (num != null) {
                if (num.intValue() > 0) {
                    num2 = num;
                }
            }
            if (num2 == null) {
                i0Var2.j0(-1004171212);
                z4 = false;
            } else {
                z4 = false;
                i0Var2.j0(-1004171211);
                c(num2.intValue(), i0Var2, 0);
            }
            i0Var2.s(z4);
            ?? IntValue = z4;
            if (num != null) {
                IntValue = num.intValue();
            }
            x.g(str, TextStyleV2.BODY2_NEUTRAL_REGULAR, (z && z2) ? TextColor.COLOR_PRIMARY : TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, IntValue > 0 ? 24.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 2, false, null, false, null, null, null, i0Var2, (i3 & 14) | 1597488, 0, 8096);
            i0 i0Var3 = i0Var2;
            i0Var3.s(true);
            i0Var3.s(true);
            i0Var = i0Var3;
        } else {
            i0 i0Var4 = i0Var2;
            i0Var4.c0();
            i0Var = i0Var4;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material.x(str, z, num, eVar, z2, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c3  */
    public static final void b(final in.swiggy.android.widget.discovery.facets.compose.kit.b bVar, final androidx.compose.ui.q qVar, final Function0 function0, final Function1 function1, final float f2, final FilterUiSize filterUiSize, final in.swiggy.android.dls.imageloading.a aVar, androidx.compose.runtime.m mVar, final int i2) {
        boolean z;
        i0 i0Var;
        String str;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1679183453);
        int i3 = i2 | (i0Var2.g(bVar) ? 4 : 2) | (i0Var2.g(qVar) ? 32 : 16) | (i0Var2.i(function0) ? 256 : 128) | (i0Var2.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.d(f2) ? 16384 : 8192) | (i0Var2.e(filterUiSize.ordinal()) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.g(aVar) ? 1048576 : 524288);
        if (i0Var2.Z(i3 & 1, (599187 & i3) != 599186)) {
            DiscoveryFacetChipType discoveryFacetChipType = bVar.f70649j;
            boolean z2 = bVar.f70645f;
            switch (p.f70722a[discoveryFacetChipType.ordinal()]) {
                case 1:
                    i0Var2.j0(-1212393804);
                    in.swiggy.android.widget.instamart.grid.di.a.b(u(bVar, i0Var2), n(m(qVar, f2), filterUiSize, i0Var2), null, false, filterUiSize, null, function0, i0Var2, ((i3 >> 3) & 57344) | ((i3 << 12) & 3670016));
                    i0Var2.s(false);
                    break;
                case 2:
                case 3:
                    i0Var2.j0(-1212371787);
                    in.swiggy.android.dls.compose.filterchip.active.a aVarU = u(bVar, i0Var2);
                    androidx.compose.ui.q qVarM = m(qVar, f2);
                    i0Var2.j0(-832944148);
                    if (filterUiSize != FilterUiSize.Compact) {
                        i0Var2.s(false);
                    } else {
                        qVarM = androidx.compose.ui.draw.n.a(n(qVarM, filterUiSize, i0Var2), androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.dls.h.dimen_8dp)));
                        i0Var2.s(false);
                    }
                    i0Var2 = i0Var2;
                    in.swiggy.android.widget.instamart.grid.di.a.b(aVarU, qVarM, null, false, filterUiSize, null, function0, i0Var2, ((i3 >> 3) & 57344) | ((i3 << 12) & 3670016));
                    i0Var2.s(false);
                    break;
                case 4:
                    i0Var2.j0(-1212361992);
                    if (!bVar.q || z2) {
                        z = false;
                        i0Var2.j0(1071787280);
                        in.swiggy.android.dls.compose.filterchip.dropdown.n.a(w(bVar, function0, function1), filterUiSize, n(m(qVar, f2), filterUiSize, i0Var2), null, i0Var2, 8 | ((i3 >> 12) & 112), 8);
                        i0Var = i0Var2;
                        i0Var.s(false);
                    } else {
                        List list = bVar.n;
                        if ((list instanceof Collection) && list.isEmpty()) {
                            z = false;
                            i0Var2.j0(1071787280);
                            in.swiggy.android.dls.compose.filterchip.dropdown.n.a(w(bVar, function0, function1), filterUiSize, n(m(qVar, f2), filterUiSize, i0Var2), null, i0Var2, 8 | ((i3 >> 12) & 112), 8);
                            i0Var = i0Var2;
                            i0Var.s(false);
                        } else {
                            Iterator it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z = false;
                                    i0Var2.j0(1071787280);
                                    in.swiggy.android.dls.compose.filterchip.dropdown.n.a(w(bVar, function0, function1), filterUiSize, n(m(qVar, f2), filterUiSize, i0Var2), null, i0Var2, 8 | ((i3 >> 12) & 112), 8);
                                    i0Var = i0Var2;
                                    i0Var.s(false);
                                } else if (((in.swiggy.android.widget.discovery.facets.compose.kit.c) it.next()).f70656e) {
                                    i0Var2.j0(1071511814);
                                    z = false;
                                    in.swiggy.android.widget.instamart.grid.di.a.b(u(bVar, i0Var2), m(qVar, f2), null, false, filterUiSize, null, function0, i0Var2, ((i3 >> 3) & 57344) | ((i3 << 12) & 3670016));
                                    i0Var = i0Var2;
                                    i0Var.s(false);
                                }
                            }
                        }
                    }
                    i0Var.s(z);
                    i0Var2 = i0Var;
                    break;
                case 5:
                    i0Var2.j0(1072179244);
                    in.swiggy.android.dls.compose.filterchip.dropdown.n.a(w(bVar, function0, function1), filterUiSize, n(m(qVar, f2), filterUiSize, i0Var2), null, i0Var2, 8 | ((i3 >> 12) & 112), 8);
                    i0Var2.s(false);
                    break;
                case 6:
                    i0Var2.j0(-1212328347);
                    com.google.android.play.core.splitinstall.o.f(x(bVar, function0, aVar), bVar.f70645f, m(qVar, f2), i0Var2, 0, 0);
                    i0Var2.s(false);
                    break;
                case 7:
                case 8:
                    i0Var2.j0(-1212318415);
                    if (z2) {
                        i0Var2.j0(1073052948);
                        if (filterUiSize == FilterUiSize.Compact) {
                            i0Var2.j0(1073098301);
                            com.google.android.play.core.splitinstall.o.f(x(bVar, function0, aVar), bVar.f70645f, m(qVar, f2), i0Var2, 0, 0);
                            i0Var2.s(false);
                        } else {
                            i0Var2.j0(1073365924);
                            in.swiggy.android.widget.griddishfirst.view.di.a.c(x(bVar, function0, aVar), bVar.f70645f, m(qVar, f2), null, i0Var2, 0, 120);
                            i0Var2.s(false);
                        }
                        i0Var2.s(false);
                    } else {
                        in.swiggy.android.widget.discovery.facets.compose.kit.e eVar = bVar.r;
                        if (!eVar.f70669k || (str = eVar.f70663e) == null || StringsKt.T(str)) {
                            i0Var2.j0(1073052948);
                            if (filterUiSize == FilterUiSize.Compact) {
                                i0Var2.j0(1073098301);
                                com.google.android.play.core.splitinstall.o.f(x(bVar, function0, aVar), bVar.f70645f, m(qVar, f2), i0Var2, 0, 0);
                                i0Var2.s(false);
                            } else {
                                i0Var2.j0(1073365924);
                                in.swiggy.android.widget.griddishfirst.view.di.a.c(x(bVar, function0, aVar), bVar.f70645f, m(qVar, f2), null, i0Var2, 0, 120);
                                i0Var2.s(false);
                            }
                            i0Var2.s(false);
                        } else {
                            i0Var2.j0(1072853711);
                            g(bVar, function0, m(qVar, f2), i0Var2, ((i3 >> 3) & 112) | (i3 & 14));
                            i0Var2.s(false);
                        }
                    }
                    i0Var2.s(false);
                    break;
                default:
                    throw w.y(-1212392871, i0Var2, false);
            }
        } else {
            i0Var2.c0();
        }
        y1 y1VarW = i0Var2.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(qVar, function0, function1, f2, filterUiSize, aVar, i2) { // from class: in.swiggy.android.widget.discovery.facets.compose.d
                public final /* synthetic */ androidx.compose.ui.q b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function0 f70553c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function1 f70554d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ float f70555e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ FilterUiSize f70556f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.dls.imageloading.a f70557g;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    q.b(this.f70552a, this.b, this.f70553c, this.f70554d, this.f70555e, this.f70556f, this.f70557g, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(int i2, androidx.compose.runtime.m mVar, int i3) {
        int i4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1060097905);
        int i5 = (i0Var.e(i2) ? 4 : 2) | i3;
        if (i0Var.Z(i5 & 1, (i5 & 3) != 2)) {
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(n2.o(androidx.compose.ui.n.b, 16.0f), androidx.compose.foundation.shape.g.f4514a);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarA, wVar.I(), androidx.compose.ui.graphics.i0.b);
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
            i4 = 1;
            x.g(String.valueOf(i2), TextStyleV2.CAPTION_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, null, 1, null, 1, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
            i0Var.s(true);
        } else {
            i4 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e(i2, i3, i4);
        }
    }

    public static final void d(final in.swiggy.android.widget.discovery.facets.compose.kit.e eVar, final boolean z, final boolean z2, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        in.swiggy.android.widget.discovery.facets.compose.kit.e eVar2;
        i0 i0Var;
        y1 y1VarW;
        Function2 function2;
        boolean z3;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-523599760);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var2.g(eVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        int i4 = i3 | (i0Var2.h(z) ? 32 : 16);
        if (i0Var2.Z(i4 & 1, (i4 & 147) != 146)) {
            String str = eVar.f70663e;
            if (str == null || StringsKt.T(str)) {
                str = null;
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (str != null) {
                i0Var2.j0(761001755);
                com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str), null, i0Var2, 0, 62);
                if (z2) {
                    i0Var2.j0(761120888);
                    com.airbnb.lottie.compose.c.b(lVarG.getValue(), n2.o(nVar, 24.0f), false, null, 1, false, null, false, i0Var2, 1572912, 0, 4194236);
                    i0Var2.s(false);
                    z3 = false;
                } else {
                    i0Var2.j0(761290365);
                    com.airbnb.lottie.j value = lVarG.getValue();
                    Object objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new a0(25);
                        i0Var2.t0(objU);
                    }
                    z3 = false;
                    com.airbnb.lottie.compose.c.c(value, (Function0) objU, n2.o(nVar, 24.0f), false, false, false, false, null, false, null, null, null, false, false, null, null, false, i0Var2, 432, 0, 131064);
                    i0Var2 = i0Var2;
                    i0Var2.s(false);
                }
                i0Var2.s(z3);
                y1VarW = i0Var2.w();
                if (y1VarW == null) {
                    return;
                }
                final int i5 = 0;
                function2 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.g
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i6 = i5;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        ((Integer) obj2).getClass();
                        switch (i6) {
                            case 0:
                                q.d(eVar, z, z2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                break;
                            default:
                                q.d(eVar, z, z2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                eVar2 = eVar;
                i0Var2.j0(727416882);
                i0Var2.s(false);
                String str2 = z ? eVar2.f70662d : eVar2.f70661c;
                if (str2 == null) {
                    i0Var2.j0(761580276);
                    i0Var2.s(false);
                    i0Var = i0Var2;
                } else {
                    i0Var2.j0(761580277);
                    i0Var = i0Var2;
                    coil.compose.l.a(str2, null, n2.o(nVar, 18.0f), null, null, null, null, i0Var, 432, 1016);
                    i0Var.s(false);
                }
            }
            y1VarW.f6839d = function2;
        }
        eVar2 = eVar;
        i0Var = i0Var2;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i6 = 1;
            final in.swiggy.android.widget.discovery.facets.compose.kit.e eVar3 = eVar2;
            function2 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i7 = i6;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i7) {
                        case 0:
                            q.d(eVar3, z, z2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            q.d(eVar3, z, z2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0146  */
    /* JADX WARN: Code duplicated, block: B:104:0x0150  */
    /* JADX WARN: Code duplicated, block: B:106:0x0157  */
    /* JADX WARN: Code duplicated, block: B:108:0x015b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0165  */
    /* JADX WARN: Code duplicated, block: B:111:0x0168  */
    /* JADX WARN: Code duplicated, block: B:113:0x016d  */
    /* JADX WARN: Code duplicated, block: B:116:0x0176  */
    /* JADX WARN: Code duplicated, block: B:117:0x0179  */
    /* JADX WARN: Code duplicated, block: B:119:0x017f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0183  */
    /* JADX WARN: Code duplicated, block: B:122:0x0188  */
    /* JADX WARN: Code duplicated, block: B:124:0x018e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0193  */
    /* JADX WARN: Code duplicated, block: B:129:0x0199  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:139:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:143:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:146:0x01ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:149:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:153:0x01de  */
    /* JADX WARN: Code duplicated, block: B:154:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:157:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:158:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:160:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:161:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:163:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:164:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:167:0x0201  */
    /* JADX WARN: Code duplicated, block: B:169:0x0207  */
    /* JADX WARN: Code duplicated, block: B:170:0x0214  */
    /* JADX WARN: Code duplicated, block: B:172:0x021b  */
    /* JADX WARN: Code duplicated, block: B:174:0x0221  */
    /* JADX WARN: Code duplicated, block: B:175:0x0224  */
    /* JADX WARN: Code duplicated, block: B:177:0x0228  */
    /* JADX WARN: Code duplicated, block: B:178:0x022b  */
    /* JADX WARN: Code duplicated, block: B:181:0x0233  */
    /* JADX WARN: Code duplicated, block: B:184:0x0243  */
    /* JADX WARN: Code duplicated, block: B:185:0x0245  */
    /* JADX WARN: Code duplicated, block: B:188:0x0250  */
    /* JADX WARN: Code duplicated, block: B:189:0x0252  */
    /* JADX WARN: Code duplicated, block: B:192:0x025d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:193:0x025f  */
    /* JADX WARN: Code duplicated, block: B:196:0x026d  */
    /* JADX WARN: Code duplicated, block: B:198:0x0272  */
    /* JADX WARN: Code duplicated, block: B:200:0x0277  */
    /* JADX WARN: Code duplicated, block: B:201:0x0279  */
    /* JADX WARN: Code duplicated, block: B:204:0x0281  */
    /* JADX WARN: Code duplicated, block: B:205:0x0283  */
    /* JADX WARN: Code duplicated, block: B:208:0x0288  */
    /* JADX WARN: Code duplicated, block: B:209:0x028a  */
    /* JADX WARN: Code duplicated, block: B:212:0x0292 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:215:0x029a  */
    /* JADX WARN: Code duplicated, block: B:218:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:219:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:222:0x0310  */
    /* JADX WARN: Code duplicated, block: B:225:0x031c  */
    /* JADX WARN: Code duplicated, block: B:228:0x0322  */
    /* JADX WARN: Code duplicated, block: B:229:0x0333  */
    /* JADX WARN: Code duplicated, block: B:231:0x034b  */
    /* JADX WARN: Code duplicated, block: B:233:0x0356 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:234:0x0358  */
    /* JADX WARN: Code duplicated, block: B:235:0x035a  */
    /* JADX WARN: Code duplicated, block: B:237:0x0361  */
    /* JADX WARN: Code duplicated, block: B:238:0x0368  */
    /* JADX WARN: Code duplicated, block: B:241:0x0374  */
    /* JADX WARN: Code duplicated, block: B:242:0x0376  */
    /* JADX WARN: Code duplicated, block: B:245:0x037e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:246:0x0380  */
    /* JADX WARN: Code duplicated, block: B:249:0x0397  */
    /* JADX WARN: Code duplicated, block: B:250:0x0399  */
    /* JADX WARN: Code duplicated, block: B:253:0x03a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:254:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:257:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:260:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:263:0x0403  */
    /* JADX WARN: Code duplicated, block: B:265:0x0407  */
    /* JADX WARN: Code duplicated, block: B:267:0x0414  */
    /* JADX WARN: Code duplicated, block: B:269:0x042c  */
    /* JADX WARN: Code duplicated, block: B:270:0x0437  */
    /* JADX WARN: Code duplicated, block: B:271:0x0439 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:273:0x043c  */
    /* JADX WARN: Code duplicated, block: B:276:0x0444  */
    /* JADX WARN: Code duplicated, block: B:279:0x0456  */
    /* JADX WARN: Code duplicated, block: B:280:0x0458  */
    /* JADX WARN: Code duplicated, block: B:283:0x0460 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:284:0x0462  */
    /* JADX WARN: Code duplicated, block: B:287:0x0479  */
    /* JADX WARN: Code duplicated, block: B:288:0x047b  */
    /* JADX WARN: Code duplicated, block: B:291:0x0483 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:292:0x0485  */
    /* JADX WARN: Code duplicated, block: B:295:0x0498  */
    /* JADX WARN: Code duplicated, block: B:298:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:301:0x0501  */
    /* JADX WARN: Code duplicated, block: B:303:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0098  */
    /* JADX WARN: Code duplicated, block: B:46:0x009d  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00da  */
    /* JADX WARN: Code duplicated, block: B:68:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:83:0x010b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0110  */
    /* JADX WARN: Code duplicated, block: B:86:0x0116  */
    /* JADX WARN: Code duplicated, block: B:88:0x011c  */
    /* JADX WARN: Code duplicated, block: B:89:0x011f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0127  */
    /* JADX WARN: Code duplicated, block: B:94:0x0130  */
    /* JADX WARN: Code duplicated, block: B:96:0x0134  */
    /* JADX WARN: Code duplicated, block: B:98:0x013e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0141  */
    public static final void e(final in.swiggy.android.widget.discovery.facets.compose.kit.l lVar, final Function2 function2, final kotlin.jvm.functions.c cVar, final Function2 function3, androidx.compose.ui.q qVar, float f2, final boolean z, Function2 function4, kotlin.jvm.functions.f fVar, boolean z2, String str, Function0 function0, in.swiggy.android.dls.imageloading.a aVar, Pair pair, androidx.compose.runtime.m mVar, final int i2, final int i3, final int i4) {
        int i5;
        androidx.compose.ui.q qVar2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean zI;
        int i22;
        int i23;
        boolean z3;
        i0 i0Var;
        final float f3;
        final Function2 function5;
        final kotlin.jvm.functions.f fVar2;
        final boolean z4;
        final String str2;
        final Function0 function1;
        final in.swiggy.android.dls.imageloading.a aVar2;
        final androidx.compose.ui.q qVar3;
        final Pair pair2;
        y1 y1VarW;
        float f4;
        Function2 function6;
        kotlin.jvm.functions.f fVar3;
        boolean z5;
        String str3;
        w0 w0Var;
        Function0 function7;
        in.swiggy.android.dls.imageloading.a aVar3;
        Pair pair3;
        Object objU;
        h1 h1Var;
        int i24;
        int i25;
        boolean z6;
        int i26;
        boolean z7;
        boolean z8;
        Object objU2;
        final Function2 function8;
        p0 p0Var;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        Object objU3;
        boolean z13;
        String str4;
        Function0 function9;
        in.swiggy.android.widget.discovery.facets.compose.kit.k kVar;
        float fFloatValue;
        Float f5;
        boolean z14;
        boolean z15;
        Object objU4;
        int i27;
        boolean z16;
        boolean z17;
        Object objU5;
        Object objU6;
        float f6;
        float fFloatValue2;
        boolean z18;
        boolean z19;
        Object objU7;
        boolean z20;
        boolean z21;
        Object objU8;
        Object objU9;
        boolean z22;
        Object objU10;
        int i28;
        lVar.getClass();
        in.swiggy.android.widget.discovery.facets.compose.kit.k kVar2 = lVar.f70691d;
        in.swiggy.android.widget.discovery.facets.compose.kit.k kVar3 = lVar.f70692e;
        function2.getClass();
        cVar.getClass();
        function3.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1512284789);
        if ((i2 & 6) == 0) {
            i5 = (i0Var2.g(lVar) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= i0Var2.i(function2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= i0Var2.i(cVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= i0Var2.i(function3) ? 2048 : 1024;
        }
        int i29 = i4 & 16;
        if (i29 == 0) {
            if ((i2 & 24576) == 0) {
                qVar2 = qVar;
                i5 |= i0Var2.g(qVar2) ? 16384 : 8192;
            }
            i6 = i4 & 32;
            if (i6 != 0) {
                i5 |= 196608;
            } else if ((i2 & 196608) == 0) {
                if (i0Var2.d(f2)) {
                    i7 = 131072;
                } else {
                    i7 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i5 |= i7;
            }
            if ((i2 & 1572864) == 0) {
                if (i0Var2.h(z)) {
                    i28 = 1048576;
                } else {
                    i28 = 524288;
                }
                i5 |= i28;
            }
            i8 = i4 & 128;
            if (i8 != 0) {
                i5 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (i0Var2.i(function4)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i5 |= i9;
            }
            i10 = i4 & 256;
            if (i10 != 0) {
                if ((i2 & 100663296) == 0) {
                    if (i0Var2.i(fVar)) {
                        i11 = 67108864;
                    } else {
                        i11 = 33554432;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 512;
                if (i12 != 0) {
                    i5 |= 805306368;
                } else if ((i2 & 805306368) == 0) {
                    if (i0Var2.h(z2)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i5 |= i13;
                }
                i14 = i4 & 1024;
                if (i14 != 0) {
                    i15 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (i0Var2.g(str)) {
                        i16 = 4;
                    } else {
                        i16 = 2;
                    }
                    i15 = i3 | i16;
                } else {
                    i15 = i3;
                }
                i17 = i4 & Barcode.FORMAT_PDF417;
                if (i17 != 0) {
                    i15 |= 48;
                } else if ((i3 & 48) != 0) {
                    if (i0Var2.i(function0)) {
                        i18 = 32;
                    } else {
                        i18 = 16;
                    }
                    i15 |= i18;
                }
                i19 = i15;
                i20 = i4 & 4096;
                if (i20 != 0) {
                    i21 = i19 | 384;
                } else if ((i3 & 384) == 0) {
                    if ((i3 & 512) == 0) {
                        zI = i0Var2.g(aVar);
                    } else {
                        zI = i0Var2.i(aVar);
                    }
                    i21 = i19 | (zI ? 256 : 128);
                } else {
                    i21 = i19;
                }
                i22 = i4 & 8192;
                if (i22 != 0) {
                    i23 = i22;
                    if ((i3 & 3072) == 0) {
                        i21 |= i0Var2.g(pair) ? 2048 : 1024;
                    }
                    if ((i5 & 306783379) == 306783378 || (i21 & 1171) != 1170) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (i0Var2.Z(i5 & 1, z3)) {
                        if (i29 != 0) {
                            qVar2 = androidx.compose.ui.n.b;
                        }
                        if (i6 != 0) {
                            f4 = 1.0f;
                        } else {
                            f4 = f2;
                        }
                        if (i8 != 0) {
                            function6 = null;
                        } else {
                            function6 = function4;
                        }
                        if (i10 != 0) {
                            fVar3 = null;
                        } else {
                            fVar3 = fVar;
                        }
                        if (i12 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if (i14 != 0) {
                            str3 = null;
                        } else {
                            str3 = str;
                        }
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (i17 != 0) {
                            objU10 = i0Var2.U();
                            if (objU10 == w0Var) {
                                objU10 = new defpackage.h(23);
                                i0Var2.t0(objU10);
                            }
                            function7 = (Function0) objU10;
                        } else {
                            f4 = f4;
                            function7 = function0;
                        }
                        if (i20 != 0) {
                            aVar3 = null;
                        } else {
                            aVar3 = aVar;
                        }
                        if (i23 != 0) {
                            pair3 = null;
                        } else {
                            pair3 = pair;
                        }
                        objU = i0Var2.U();
                        if (objU == w0Var) {
                            objU = androidx.compose.runtime.t.p(null);
                            i0Var2.t0(objU);
                        }
                        h1Var = (h1) objU;
                        i24 = i5 & 14;
                        i25 = i21;
                        if (i24 == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        boolean z23 = z6;
                        i26 = i5 & 1879048192;
                        if (i26 == 536870912) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z23 | z7;
                        objU2 = i0Var2.U();
                        if (z8 || objU2 == w0Var) {
                            objU2 = new androidx.compose.foundation.l(lVar, z5, h1Var, 8);
                            i0Var2.t0(objU2);
                        }
                        function8 = (Function2) objU2;
                        if (kVar3 != null) {
                            p0Var = kVar3.f70687e;
                        } else {
                            p0Var = null;
                        }
                        if (i26 == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean z24 = z9;
                        if ((i25 & 14) == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        boolean z25 = z24 | z10;
                        if (i24 == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z11 | z25;
                        objU3 = i0Var2.U();
                        if (!z12 || objU3 == w0Var) {
                            boolean z26 = z5;
                            String str5 = str3;
                            objU3 = new DiscoveryFacetsRendererKt$DiscoveryFacetsBar$2$1(z26, str5, lVar, h1Var, null);
                            z13 = z26;
                            str4 = str5;
                            i0Var2.t0(objU3);
                        } else {
                            z13 = z5;
                            str4 = str3;
                        }
                        androidx.compose.runtime.j.i(str4, p0Var, (Function2) objU3, i0Var2);
                        androidx.compose.ui.q qVarE = n2.e(qVar2, 1.0f);
                        androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                        androidx.compose.ui.q qVar4 = qVar2;
                        int iHashCode = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarE);
                        androidx.compose.ui.node.g.N0.getClass();
                        String str6 = str4;
                        function9 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function9);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                        if (kVar2 != null || kVar2.b.isEmpty()) {
                            kVar = null;
                        } else {
                            kVar = kVar2;
                        }
                        if (kVar == null) {
                            i0Var2.j0(1041985422);
                            i0Var2.s(false);
                            f6 = f4;
                            i0Var = i0Var2;
                            i27 = 3670016;
                        } else {
                            i0Var2.j0(1041985423);
                            i0Var2.g0(126821258, kVar.f70684a);
                            t tVar = (t) h1Var.getValue();
                            if (pair3 != null) {
                                fFloatValue = ((Number) pair3.f87263a).floatValue();
                            } else if (z) {
                                fFloatValue = 4.0f;
                            } else {
                                fFloatValue = kVar.f70685c.f70682a;
                            }
                            float f7 = fFloatValue;
                            if (pair3 != null) {
                                f5 = (Float) pair3.b;
                            } else {
                                f5 = null;
                            }
                            boolean zG = i0Var2.g(function8);
                            if ((i5 & 112) == 32) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            z15 = zG | z14;
                            objU4 = i0Var2.U();
                            if (z15 || objU4 == w0Var) {
                                final int i30 = 0;
                                objU4 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        int i31 = i30;
                                        Function2 function10 = function2;
                                        Function2 function11 = function8;
                                        DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                        String str7 = (String) obj2;
                                        switch (i31) {
                                            case 0:
                                                discoveryFacetsRowType.getClass();
                                                str7.getClass();
                                                function11.invoke(discoveryFacetsRowType, str7);
                                                function10.invoke(discoveryFacetsRowType, str7);
                                                break;
                                            default:
                                                discoveryFacetsRowType.getClass();
                                                str7.getClass();
                                                function11.invoke(discoveryFacetsRowType, str7);
                                                function10.invoke(discoveryFacetsRowType, str7);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var2.t0(objU4);
                            }
                            Function2 function10 = (Function2) objU4;
                            boolean zG2 = i0Var2.g(function8);
                            i27 = 3670016;
                            if ((i5 & 896) == 256) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            z17 = z16 | zG2;
                            objU5 = i0Var2.U();
                            if (z17 || objU5 == w0Var) {
                                final int i31 = 0;
                                objU5 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                                    @Override // kotlin.jvm.functions.c
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        int i32 = i31;
                                        kotlin.jvm.functions.c cVar2 = cVar;
                                        Function2 function11 = function8;
                                        DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                        String str7 = (String) obj2;
                                        List list = (List) obj3;
                                        switch (i32) {
                                            case 0:
                                                discoveryFacetsRowType.getClass();
                                                str7.getClass();
                                                list.getClass();
                                                function11.invoke(discoveryFacetsRowType, str7);
                                                cVar2.invoke(discoveryFacetsRowType, str7, list);
                                                break;
                                            default:
                                                discoveryFacetsRowType.getClass();
                                                str7.getClass();
                                                list.getClass();
                                                function11.invoke(discoveryFacetsRowType, str7);
                                                cVar2.invoke(discoveryFacetsRowType, str7, list);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var2.t0(objU5);
                            }
                            kotlin.jvm.functions.c cVar2 = (kotlin.jvm.functions.c) objU5;
                            objU6 = i0Var2.U();
                            if (objU6 == w0Var) {
                                objU6 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(16, h1Var);
                                i0Var2.t0(objU6);
                            }
                            int i32 = i25 << 3;
                            f6 = f4;
                            f(kVar, function10, cVar2, function3, tVar, (Function1) objU6, f6, f7, f5, function6, fVar3, z13, function7, aVar3, i0Var2, (i5 & 7168) | 196608 | ((i5 << 3) & 3670016) | ((i5 << 6) & 1879048192), ((i5 >> 24) & 126) | (i32 & 896) | (i32 & 7168));
                            i0Var = i0Var2;
                            i0Var.s(false);
                            i0Var.s(false);
                        }
                        if (kVar3 != null || kVar3.b.isEmpty()) {
                            kVar3 = null;
                        }
                        if (kVar3 == null) {
                            i0Var.j0(1043808563);
                            z22 = false;
                        } else {
                            i0Var.j0(1043808564);
                            i0Var.g0(1757169436, kVar3.f70684a);
                            t tVar2 = (t) h1Var.getValue();
                            if (pair3 != null) {
                                fFloatValue2 = ((Number) pair3.f87263a).floatValue();
                            } else {
                                fFloatValue2 = (z || kVar2 != null) ? kVar3.f70685c.f70682a : 4.0f;
                            }
                            Float f8 = pair3 != null ? (Float) pair3.b : null;
                            boolean zG3 = i0Var.g(function8);
                            if ((i5 & 112) == 32) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            z19 = zG3 | z18;
                            objU7 = i0Var.U();
                            if (z19 || objU7 == w0Var) {
                                final int i33 = 1;
                                objU7 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        int i34 = i33;
                                        Function2 function11 = function2;
                                        Function2 function12 = function8;
                                        DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                        String str7 = (String) obj2;
                                        switch (i34) {
                                            case 0:
                                                discoveryFacetsRowType.getClass();
                                                str7.getClass();
                                                function12.invoke(discoveryFacetsRowType, str7);
                                                function11.invoke(discoveryFacetsRowType, str7);
                                                break;
                                            default:
                                                discoveryFacetsRowType.getClass();
                                                str7.getClass();
                                                function12.invoke(discoveryFacetsRowType, str7);
                                                function11.invoke(discoveryFacetsRowType, str7);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var.t0(objU7);
                            }
                            Function2 function11 = (Function2) objU7;
                            boolean zG4 = i0Var.g(function8);
                            if ((i5 & 896) == 256) {
                                z20 = true;
                            } else {
                                z20 = false;
                            }
                            z21 = zG4 | z20;
                            objU8 = i0Var.U();
                            if (z21 || objU8 == w0Var) {
                                final int i34 = 1;
                                objU8 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                                    @Override // kotlin.jvm.functions.c
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        int i35 = i34;
                                        kotlin.jvm.functions.c cVar3 = cVar;
                                        Function2 function12 = function8;
                                        DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                        String str7 = (String) obj2;
                                        List list = (List) obj3;
                                        switch (i35) {
                                            case 0:
                                                discoveryFacetsRowType.getClass();
                                                str7.getClass();
                                                list.getClass();
                                                function12.invoke(discoveryFacetsRowType, str7);
                                                cVar3.invoke(discoveryFacetsRowType, str7, list);
                                                break;
                                            default:
                                                discoveryFacetsRowType.getClass();
                                                str7.getClass();
                                                list.getClass();
                                                function12.invoke(discoveryFacetsRowType, str7);
                                                cVar3.invoke(discoveryFacetsRowType, str7, list);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var.t0(objU8);
                            }
                            kotlin.jvm.functions.c cVar3 = (kotlin.jvm.functions.c) objU8;
                            objU9 = i0Var.U();
                            if (objU9 == w0Var) {
                                objU9 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(17, h1Var);
                                i0Var.t0(objU9);
                            }
                            int i35 = i25 << 3;
                            f(kVar3, function11, cVar3, function3, tVar2, (Function1) objU9, f6, fFloatValue2, f8, function6, fVar3, z13, function7, aVar3, i0Var, (i5 & 7168) | 196608 | ((i5 << 3) & i27) | ((i5 << 6) & 1879048192), ((i5 >> 24) & 126) | (i35 & 896) | (i35 & 7168));
                            z22 = false;
                            i0Var.s(false);
                        }
                        i0Var.s(z22);
                        i0Var.s(true);
                        qVar3 = qVar4;
                        str2 = str6;
                        pair2 = pair3;
                        f3 = f6;
                        function5 = function6;
                        fVar2 = fVar3;
                        z4 = z13;
                        function1 = function7;
                        aVar2 = aVar3;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        f3 = f2;
                        function5 = function4;
                        fVar2 = fVar;
                        z4 = z2;
                        str2 = str;
                        function1 = function0;
                        aVar2 = aVar;
                        qVar3 = qVar2;
                        pair2 = pair;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.i
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i2 | 1);
                                int iT2 = androidx.compose.runtime.j.t(i3);
                                q.e(lVar, function2, cVar, function3, qVar3, f3, z, function5, fVar2, z4, str2, function1, aVar2, pair2, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i21 |= 3072;
                i23 = i22;
                if ((i5 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var2.Z(i5 & 1, z3)) {
                    if (i29 != 0) {
                        qVar2 = androidx.compose.ui.n.b;
                    }
                    if (i6 != 0) {
                        f4 = 1.0f;
                    } else {
                        f4 = f2;
                    }
                    if (i8 != 0) {
                        function6 = null;
                    } else {
                        function6 = function4;
                    }
                    if (i10 != 0) {
                        fVar3 = null;
                    } else {
                        fVar3 = fVar;
                    }
                    if (i12 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if (i14 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (i17 != 0) {
                        objU10 = i0Var2.U();
                        if (objU10 == w0Var) {
                            objU10 = new defpackage.h(23);
                            i0Var2.t0(objU10);
                        }
                        function7 = (Function0) objU10;
                    } else {
                        f4 = f4;
                        function7 = function0;
                    }
                    if (i20 != 0) {
                        aVar3 = null;
                    } else {
                        aVar3 = aVar;
                    }
                    if (i23 != 0) {
                        pair3 = null;
                    } else {
                        pair3 = pair;
                    }
                    objU = i0Var2.U();
                    if (objU == w0Var) {
                        objU = androidx.compose.runtime.t.p(null);
                        i0Var2.t0(objU);
                    }
                    h1Var = (h1) objU;
                    i24 = i5 & 14;
                    i25 = i21;
                    if (i24 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean z27 = z6;
                    i26 = i5 & 1879048192;
                    if (i26 == 536870912) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z27 | z7;
                    objU2 = i0Var2.U();
                    if (z8) {
                        objU2 = new androidx.compose.foundation.l(lVar, z5, h1Var, 8);
                        i0Var2.t0(objU2);
                    } else {
                        objU2 = new androidx.compose.foundation.l(lVar, z5, h1Var, 8);
                        i0Var2.t0(objU2);
                    }
                    function8 = (Function2) objU2;
                    if (kVar3 != null) {
                        p0Var = kVar3.f70687e;
                    } else {
                        p0Var = null;
                    }
                    if (i26 == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z28 = z9;
                    if ((i25 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z29 = z28 | z10;
                    if (i24 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z11 | z29;
                    objU3 = i0Var2.U();
                    if (z12) {
                        boolean z210 = z5;
                        String str7 = str3;
                        objU3 = new DiscoveryFacetsRendererKt$DiscoveryFacetsBar$2$1(z210, str7, lVar, h1Var, null);
                        z13 = z210;
                        str4 = str7;
                        i0Var2.t0(objU3);
                    } else {
                        boolean z211 = z5;
                        String str8 = str3;
                        objU3 = new DiscoveryFacetsRendererKt$DiscoveryFacetsBar$2$1(z211, str8, lVar, h1Var, null);
                        z13 = z211;
                        str4 = str8;
                        i0Var2.t0(objU3);
                    }
                    androidx.compose.runtime.j.i(str4, p0Var, (Function2) objU3, i0Var2);
                    androidx.compose.ui.q qVarE2 = n2.e(qVar2, 1.0f);
                    androidx.compose.foundation.layout.a0 a0VarA2 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                    androidx.compose.ui.q qVar5 = qVar2;
                    int iHashCode2 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarE2);
                    androidx.compose.ui.node.g.N0.getClass();
                    String str9 = str4;
                    function9 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function9);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, a0VarA2, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                    if (kVar2 != null) {
                        kVar = null;
                    } else {
                        kVar = null;
                    }
                    if (kVar == null) {
                        i0Var2.j0(1041985422);
                        i0Var2.s(false);
                        f6 = f4;
                        i0Var = i0Var2;
                        i27 = 3670016;
                    } else {
                        i0Var2.j0(1041985423);
                        i0Var2.g0(126821258, kVar.f70684a);
                        t tVar3 = (t) h1Var.getValue();
                        if (pair3 != null) {
                            fFloatValue = ((Number) pair3.f87263a).floatValue();
                        } else if (z) {
                            fFloatValue = 4.0f;
                        } else {
                            fFloatValue = kVar.f70685c.f70682a;
                        }
                        float f9 = fFloatValue;
                        if (pair3 != null) {
                            f5 = (Float) pair3.b;
                        } else {
                            f5 = null;
                        }
                        boolean zG5 = i0Var2.g(function8);
                        if ((i5 & 112) == 32) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = zG5 | z14;
                        objU4 = i0Var2.U();
                        if (z15) {
                            final int i36 = 0;
                            objU4 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i37 = i36;
                                    Function2 function12 = function2;
                                    Function2 function13 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str10 = (String) obj2;
                                    switch (i37) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str10.getClass();
                                            function13.invoke(discoveryFacetsRowType, str10);
                                            function12.invoke(discoveryFacetsRowType, str10);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str10.getClass();
                                            function13.invoke(discoveryFacetsRowType, str10);
                                            function12.invoke(discoveryFacetsRowType, str10);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var2.t0(objU4);
                        } else {
                            final int i37 = 0;
                            objU4 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i38 = i37;
                                    Function2 function12 = function2;
                                    Function2 function13 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str10 = (String) obj2;
                                    switch (i38) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str10.getClass();
                                            function13.invoke(discoveryFacetsRowType, str10);
                                            function12.invoke(discoveryFacetsRowType, str10);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str10.getClass();
                                            function13.invoke(discoveryFacetsRowType, str10);
                                            function12.invoke(discoveryFacetsRowType, str10);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var2.t0(objU4);
                        }
                        Function2 function12 = (Function2) objU4;
                        boolean zG6 = i0Var2.g(function8);
                        i27 = 3670016;
                        if ((i5 & 896) == 256) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        z17 = z16 | zG6;
                        objU5 = i0Var2.U();
                        if (z17) {
                            final int i38 = 0;
                            objU5 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                                @Override // kotlin.jvm.functions.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    int i39 = i38;
                                    kotlin.jvm.functions.c cVar4 = cVar;
                                    Function2 function13 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str10 = (String) obj2;
                                    List list = (List) obj3;
                                    switch (i39) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str10.getClass();
                                            list.getClass();
                                            function13.invoke(discoveryFacetsRowType, str10);
                                            cVar4.invoke(discoveryFacetsRowType, str10, list);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str10.getClass();
                                            list.getClass();
                                            function13.invoke(discoveryFacetsRowType, str10);
                                            cVar4.invoke(discoveryFacetsRowType, str10, list);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var2.t0(objU5);
                        } else {
                            final int i39 = 0;
                            objU5 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                                @Override // kotlin.jvm.functions.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    int i310 = i39;
                                    kotlin.jvm.functions.c cVar4 = cVar;
                                    Function2 function13 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str10 = (String) obj2;
                                    List list = (List) obj3;
                                    switch (i310) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str10.getClass();
                                            list.getClass();
                                            function13.invoke(discoveryFacetsRowType, str10);
                                            cVar4.invoke(discoveryFacetsRowType, str10, list);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str10.getClass();
                                            list.getClass();
                                            function13.invoke(discoveryFacetsRowType, str10);
                                            cVar4.invoke(discoveryFacetsRowType, str10, list);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var2.t0(objU5);
                        }
                        kotlin.jvm.functions.c cVar4 = (kotlin.jvm.functions.c) objU5;
                        objU6 = i0Var2.U();
                        if (objU6 == w0Var) {
                            objU6 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(16, h1Var);
                            i0Var2.t0(objU6);
                        }
                        int i310 = i25 << 3;
                        f6 = f4;
                        f(kVar, function12, cVar4, function3, tVar3, (Function1) objU6, f6, f9, f5, function6, fVar3, z13, function7, aVar3, i0Var2, (i5 & 7168) | 196608 | ((i5 << 3) & 3670016) | ((i5 << 6) & 1879048192), ((i5 >> 24) & 126) | (i310 & 896) | (i310 & 7168));
                        i0Var = i0Var2;
                        i0Var.s(false);
                        i0Var.s(false);
                    }
                    if (kVar3 != null) {
                        kVar3 = null;
                    } else {
                        kVar3 = null;
                    }
                    if (kVar3 == null) {
                        i0Var.j0(1043808563);
                        z22 = false;
                    } else {
                        i0Var.j0(1043808564);
                        i0Var.g0(1757169436, kVar3.f70684a);
                        t tVar4 = (t) h1Var.getValue();
                        if (pair3 != null) {
                            fFloatValue2 = ((Number) pair3.f87263a).floatValue();
                        } else {
                            fFloatValue2 = (z || kVar2 != null) ? kVar3.f70685c.f70682a : 4.0f;
                        }
                        Float f10 = pair3 != null ? (Float) pair3.b : null;
                        boolean zG7 = i0Var.g(function8);
                        if ((i5 & 112) == 32) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        z19 = zG7 | z18;
                        objU7 = i0Var.U();
                        if (z19) {
                            final int i311 = 1;
                            objU7 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i312 = i311;
                                    Function2 function13 = function2;
                                    Function2 function14 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str10 = (String) obj2;
                                    switch (i312) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str10.getClass();
                                            function14.invoke(discoveryFacetsRowType, str10);
                                            function13.invoke(discoveryFacetsRowType, str10);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str10.getClass();
                                            function14.invoke(discoveryFacetsRowType, str10);
                                            function13.invoke(discoveryFacetsRowType, str10);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var.t0(objU7);
                        } else {
                            final int i312 = 1;
                            objU7 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i313 = i312;
                                    Function2 function13 = function2;
                                    Function2 function14 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str10 = (String) obj2;
                                    switch (i313) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str10.getClass();
                                            function14.invoke(discoveryFacetsRowType, str10);
                                            function13.invoke(discoveryFacetsRowType, str10);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str10.getClass();
                                            function14.invoke(discoveryFacetsRowType, str10);
                                            function13.invoke(discoveryFacetsRowType, str10);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var.t0(objU7);
                        }
                        Function2 function13 = (Function2) objU7;
                        boolean zG8 = i0Var.g(function8);
                        if ((i5 & 896) == 256) {
                            z20 = true;
                        } else {
                            z20 = false;
                        }
                        z21 = zG8 | z20;
                        objU8 = i0Var.U();
                        if (z21) {
                            final int i313 = 1;
                            objU8 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                                @Override // kotlin.jvm.functions.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    int i314 = i313;
                                    kotlin.jvm.functions.c cVar5 = cVar;
                                    Function2 function14 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str10 = (String) obj2;
                                    List list = (List) obj3;
                                    switch (i314) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str10.getClass();
                                            list.getClass();
                                            function14.invoke(discoveryFacetsRowType, str10);
                                            cVar5.invoke(discoveryFacetsRowType, str10, list);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str10.getClass();
                                            list.getClass();
                                            function14.invoke(discoveryFacetsRowType, str10);
                                            cVar5.invoke(discoveryFacetsRowType, str10, list);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var.t0(objU8);
                        } else {
                            final int i314 = 1;
                            objU8 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                                @Override // kotlin.jvm.functions.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    int i315 = i314;
                                    kotlin.jvm.functions.c cVar5 = cVar;
                                    Function2 function14 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str10 = (String) obj2;
                                    List list = (List) obj3;
                                    switch (i315) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str10.getClass();
                                            list.getClass();
                                            function14.invoke(discoveryFacetsRowType, str10);
                                            cVar5.invoke(discoveryFacetsRowType, str10, list);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str10.getClass();
                                            list.getClass();
                                            function14.invoke(discoveryFacetsRowType, str10);
                                            cVar5.invoke(discoveryFacetsRowType, str10, list);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var.t0(objU8);
                        }
                        kotlin.jvm.functions.c cVar5 = (kotlin.jvm.functions.c) objU8;
                        objU9 = i0Var.U();
                        if (objU9 == w0Var) {
                            objU9 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(17, h1Var);
                            i0Var.t0(objU9);
                        }
                        int i315 = i25 << 3;
                        f(kVar3, function13, cVar5, function3, tVar4, (Function1) objU9, f6, fFloatValue2, f10, function6, fVar3, z13, function7, aVar3, i0Var, (i5 & 7168) | 196608 | ((i5 << 3) & i27) | ((i5 << 6) & 1879048192), ((i5 >> 24) & 126) | (i315 & 896) | (i315 & 7168));
                        z22 = false;
                        i0Var.s(false);
                    }
                    i0Var.s(z22);
                    i0Var.s(true);
                    qVar3 = qVar5;
                    str2 = str9;
                    pair2 = pair3;
                    f3 = f6;
                    function5 = function6;
                    fVar2 = fVar3;
                    z4 = z13;
                    function1 = function7;
                    aVar2 = aVar3;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    f3 = f2;
                    function5 = function4;
                    fVar2 = fVar;
                    z4 = z2;
                    str2 = str;
                    function1 = function0;
                    aVar2 = aVar;
                    qVar3 = qVar2;
                    pair2 = pair;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.i
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i2 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i3);
                            q.e(lVar, function2, cVar, function3, qVar3, f3, z, function5, fVar2, z4, str2, function1, aVar2, pair2, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i5 |= 100663296;
            i12 = i4 & 512;
            if (i12 != 0) {
                i5 |= 805306368;
            } else if ((i2 & 805306368) == 0) {
                if (i0Var2.h(z2)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i5 |= i13;
            }
            i14 = i4 & 1024;
            if (i14 != 0) {
                i15 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (i0Var2.g(str)) {
                    i16 = 4;
                } else {
                    i16 = 2;
                }
                i15 = i3 | i16;
            } else {
                i15 = i3;
            }
            i17 = i4 & Barcode.FORMAT_PDF417;
            if (i17 != 0) {
                i15 |= 48;
            } else if ((i3 & 48) != 0) {
                if (i0Var2.i(function0)) {
                    i18 = 32;
                } else {
                    i18 = 16;
                }
                i15 |= i18;
            }
            i19 = i15;
            i20 = i4 & 4096;
            if (i20 != 0) {
                i21 = i19 | 384;
            } else if ((i3 & 384) == 0) {
                if ((i3 & 512) == 0) {
                    zI = i0Var2.g(aVar);
                } else {
                    zI = i0Var2.i(aVar);
                }
                i21 = i19 | (zI ? 256 : 128);
            } else {
                i21 = i19;
            }
            i22 = i4 & 8192;
            if (i22 != 0) {
                i23 = i22;
                if ((i3 & 3072) == 0) {
                    i21 |= i0Var2.g(pair) ? 2048 : 1024;
                }
                if ((i5 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var2.Z(i5 & 1, z3)) {
                    if (i29 != 0) {
                        qVar2 = androidx.compose.ui.n.b;
                    }
                    if (i6 != 0) {
                        f4 = 1.0f;
                    } else {
                        f4 = f2;
                    }
                    if (i8 != 0) {
                        function6 = null;
                    } else {
                        function6 = function4;
                    }
                    if (i10 != 0) {
                        fVar3 = null;
                    } else {
                        fVar3 = fVar;
                    }
                    if (i12 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if (i14 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (i17 != 0) {
                        objU10 = i0Var2.U();
                        if (objU10 == w0Var) {
                            objU10 = new defpackage.h(23);
                            i0Var2.t0(objU10);
                        }
                        function7 = (Function0) objU10;
                    } else {
                        f4 = f4;
                        function7 = function0;
                    }
                    if (i20 != 0) {
                        aVar3 = null;
                    } else {
                        aVar3 = aVar;
                    }
                    if (i23 != 0) {
                        pair3 = null;
                    } else {
                        pair3 = pair;
                    }
                    objU = i0Var2.U();
                    if (objU == w0Var) {
                        objU = androidx.compose.runtime.t.p(null);
                        i0Var2.t0(objU);
                    }
                    h1Var = (h1) objU;
                    i24 = i5 & 14;
                    i25 = i21;
                    if (i24 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean z212 = z6;
                    i26 = i5 & 1879048192;
                    if (i26 == 536870912) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z212 | z7;
                    objU2 = i0Var2.U();
                    if (z8) {
                        objU2 = new androidx.compose.foundation.l(lVar, z5, h1Var, 8);
                        i0Var2.t0(objU2);
                    } else {
                        objU2 = new androidx.compose.foundation.l(lVar, z5, h1Var, 8);
                        i0Var2.t0(objU2);
                    }
                    function8 = (Function2) objU2;
                    if (kVar3 != null) {
                        p0Var = kVar3.f70687e;
                    } else {
                        p0Var = null;
                    }
                    if (i26 == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z213 = z9;
                    if ((i25 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z214 = z213 | z10;
                    if (i24 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z11 | z214;
                    objU3 = i0Var2.U();
                    if (z12) {
                        boolean z215 = z5;
                        String str10 = str3;
                        objU3 = new DiscoveryFacetsRendererKt$DiscoveryFacetsBar$2$1(z215, str10, lVar, h1Var, null);
                        z13 = z215;
                        str4 = str10;
                        i0Var2.t0(objU3);
                    } else {
                        boolean z216 = z5;
                        String str11 = str3;
                        objU3 = new DiscoveryFacetsRendererKt$DiscoveryFacetsBar$2$1(z216, str11, lVar, h1Var, null);
                        z13 = z216;
                        str4 = str11;
                        i0Var2.t0(objU3);
                    }
                    androidx.compose.runtime.j.i(str4, p0Var, (Function2) objU3, i0Var2);
                    androidx.compose.ui.q qVarE3 = n2.e(qVar2, 1.0f);
                    androidx.compose.foundation.layout.a0 a0VarA3 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                    androidx.compose.ui.q qVar6 = qVar2;
                    int iHashCode3 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarE3);
                    androidx.compose.ui.node.g.N0.getClass();
                    String str12 = str4;
                    function9 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function9);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, a0VarA3, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM3, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD3, androidx.compose.ui.node.f.f7794d);
                    if (kVar2 != null) {
                        kVar = null;
                    } else {
                        kVar = null;
                    }
                    if (kVar == null) {
                        i0Var2.j0(1041985422);
                        i0Var2.s(false);
                        f6 = f4;
                        i0Var = i0Var2;
                        i27 = 3670016;
                    } else {
                        i0Var2.j0(1041985423);
                        i0Var2.g0(126821258, kVar.f70684a);
                        t tVar5 = (t) h1Var.getValue();
                        if (pair3 != null) {
                            fFloatValue = ((Number) pair3.f87263a).floatValue();
                        } else if (z) {
                            fFloatValue = 4.0f;
                        } else {
                            fFloatValue = kVar.f70685c.f70682a;
                        }
                        float f11 = fFloatValue;
                        if (pair3 != null) {
                            f5 = (Float) pair3.b;
                        } else {
                            f5 = null;
                        }
                        boolean zG9 = i0Var2.g(function8);
                        if ((i5 & 112) == 32) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = zG9 | z14;
                        objU4 = i0Var2.U();
                        if (z15) {
                            final int i316 = 0;
                            objU4 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i317 = i316;
                                    Function2 function14 = function2;
                                    Function2 function15 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str13 = (String) obj2;
                                    switch (i317) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str13.getClass();
                                            function15.invoke(discoveryFacetsRowType, str13);
                                            function14.invoke(discoveryFacetsRowType, str13);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str13.getClass();
                                            function15.invoke(discoveryFacetsRowType, str13);
                                            function14.invoke(discoveryFacetsRowType, str13);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var2.t0(objU4);
                        } else {
                            final int i317 = 0;
                            objU4 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i318 = i317;
                                    Function2 function14 = function2;
                                    Function2 function15 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str13 = (String) obj2;
                                    switch (i318) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str13.getClass();
                                            function15.invoke(discoveryFacetsRowType, str13);
                                            function14.invoke(discoveryFacetsRowType, str13);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str13.getClass();
                                            function15.invoke(discoveryFacetsRowType, str13);
                                            function14.invoke(discoveryFacetsRowType, str13);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var2.t0(objU4);
                        }
                        Function2 function14 = (Function2) objU4;
                        boolean zG10 = i0Var2.g(function8);
                        i27 = 3670016;
                        if ((i5 & 896) == 256) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        z17 = z16 | zG10;
                        objU5 = i0Var2.U();
                        if (z17) {
                            final int i318 = 0;
                            objU5 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                                @Override // kotlin.jvm.functions.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    int i319 = i318;
                                    kotlin.jvm.functions.c cVar6 = cVar;
                                    Function2 function15 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str13 = (String) obj2;
                                    List list = (List) obj3;
                                    switch (i319) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str13.getClass();
                                            list.getClass();
                                            function15.invoke(discoveryFacetsRowType, str13);
                                            cVar6.invoke(discoveryFacetsRowType, str13, list);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str13.getClass();
                                            list.getClass();
                                            function15.invoke(discoveryFacetsRowType, str13);
                                            cVar6.invoke(discoveryFacetsRowType, str13, list);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var2.t0(objU5);
                        } else {
                            final int i319 = 0;
                            objU5 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                                @Override // kotlin.jvm.functions.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    int i3110 = i319;
                                    kotlin.jvm.functions.c cVar6 = cVar;
                                    Function2 function15 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str13 = (String) obj2;
                                    List list = (List) obj3;
                                    switch (i3110) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str13.getClass();
                                            list.getClass();
                                            function15.invoke(discoveryFacetsRowType, str13);
                                            cVar6.invoke(discoveryFacetsRowType, str13, list);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str13.getClass();
                                            list.getClass();
                                            function15.invoke(discoveryFacetsRowType, str13);
                                            cVar6.invoke(discoveryFacetsRowType, str13, list);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var2.t0(objU5);
                        }
                        kotlin.jvm.functions.c cVar6 = (kotlin.jvm.functions.c) objU5;
                        objU6 = i0Var2.U();
                        if (objU6 == w0Var) {
                            objU6 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(16, h1Var);
                            i0Var2.t0(objU6);
                        }
                        int i3110 = i25 << 3;
                        f6 = f4;
                        f(kVar, function14, cVar6, function3, tVar5, (Function1) objU6, f6, f11, f5, function6, fVar3, z13, function7, aVar3, i0Var2, (i5 & 7168) | 196608 | ((i5 << 3) & 3670016) | ((i5 << 6) & 1879048192), ((i5 >> 24) & 126) | (i3110 & 896) | (i3110 & 7168));
                        i0Var = i0Var2;
                        i0Var.s(false);
                        i0Var.s(false);
                    }
                    if (kVar3 != null) {
                        kVar3 = null;
                    } else {
                        kVar3 = null;
                    }
                    if (kVar3 == null) {
                        i0Var.j0(1043808563);
                        z22 = false;
                    } else {
                        i0Var.j0(1043808564);
                        i0Var.g0(1757169436, kVar3.f70684a);
                        t tVar6 = (t) h1Var.getValue();
                        if (pair3 != null) {
                            fFloatValue2 = ((Number) pair3.f87263a).floatValue();
                        } else {
                            fFloatValue2 = (z || kVar2 != null) ? kVar3.f70685c.f70682a : 4.0f;
                        }
                        Float f12 = pair3 != null ? (Float) pair3.b : null;
                        boolean zG11 = i0Var.g(function8);
                        if ((i5 & 112) == 32) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        z19 = zG11 | z18;
                        objU7 = i0Var.U();
                        if (z19) {
                            final int i3111 = 1;
                            objU7 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i3112 = i3111;
                                    Function2 function15 = function2;
                                    Function2 function16 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str13 = (String) obj2;
                                    switch (i3112) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str13.getClass();
                                            function16.invoke(discoveryFacetsRowType, str13);
                                            function15.invoke(discoveryFacetsRowType, str13);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str13.getClass();
                                            function16.invoke(discoveryFacetsRowType, str13);
                                            function15.invoke(discoveryFacetsRowType, str13);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var.t0(objU7);
                        } else {
                            final int i3112 = 1;
                            objU7 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i3113 = i3112;
                                    Function2 function15 = function2;
                                    Function2 function16 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str13 = (String) obj2;
                                    switch (i3113) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str13.getClass();
                                            function16.invoke(discoveryFacetsRowType, str13);
                                            function15.invoke(discoveryFacetsRowType, str13);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str13.getClass();
                                            function16.invoke(discoveryFacetsRowType, str13);
                                            function15.invoke(discoveryFacetsRowType, str13);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var.t0(objU7);
                        }
                        Function2 function15 = (Function2) objU7;
                        boolean zG12 = i0Var.g(function8);
                        if ((i5 & 896) == 256) {
                            z20 = true;
                        } else {
                            z20 = false;
                        }
                        z21 = zG12 | z20;
                        objU8 = i0Var.U();
                        if (z21) {
                            final int i3113 = 1;
                            objU8 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                                @Override // kotlin.jvm.functions.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    int i3114 = i3113;
                                    kotlin.jvm.functions.c cVar7 = cVar;
                                    Function2 function16 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str13 = (String) obj2;
                                    List list = (List) obj3;
                                    switch (i3114) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str13.getClass();
                                            list.getClass();
                                            function16.invoke(discoveryFacetsRowType, str13);
                                            cVar7.invoke(discoveryFacetsRowType, str13, list);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str13.getClass();
                                            list.getClass();
                                            function16.invoke(discoveryFacetsRowType, str13);
                                            cVar7.invoke(discoveryFacetsRowType, str13, list);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var.t0(objU8);
                        } else {
                            final int i3114 = 1;
                            objU8 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                                @Override // kotlin.jvm.functions.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    int i3115 = i3114;
                                    kotlin.jvm.functions.c cVar7 = cVar;
                                    Function2 function16 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str13 = (String) obj2;
                                    List list = (List) obj3;
                                    switch (i3115) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str13.getClass();
                                            list.getClass();
                                            function16.invoke(discoveryFacetsRowType, str13);
                                            cVar7.invoke(discoveryFacetsRowType, str13, list);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str13.getClass();
                                            list.getClass();
                                            function16.invoke(discoveryFacetsRowType, str13);
                                            cVar7.invoke(discoveryFacetsRowType, str13, list);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var.t0(objU8);
                        }
                        kotlin.jvm.functions.c cVar7 = (kotlin.jvm.functions.c) objU8;
                        objU9 = i0Var.U();
                        if (objU9 == w0Var) {
                            objU9 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(17, h1Var);
                            i0Var.t0(objU9);
                        }
                        int i3115 = i25 << 3;
                        f(kVar3, function15, cVar7, function3, tVar6, (Function1) objU9, f6, fFloatValue2, f12, function6, fVar3, z13, function7, aVar3, i0Var, (i5 & 7168) | 196608 | ((i5 << 3) & i27) | ((i5 << 6) & 1879048192), ((i5 >> 24) & 126) | (i3115 & 896) | (i3115 & 7168));
                        z22 = false;
                        i0Var.s(false);
                    }
                    i0Var.s(z22);
                    i0Var.s(true);
                    qVar3 = qVar6;
                    str2 = str12;
                    pair2 = pair3;
                    f3 = f6;
                    function5 = function6;
                    fVar2 = fVar3;
                    z4 = z13;
                    function1 = function7;
                    aVar2 = aVar3;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    f3 = f2;
                    function5 = function4;
                    fVar2 = fVar;
                    z4 = z2;
                    str2 = str;
                    function1 = function0;
                    aVar2 = aVar;
                    qVar3 = qVar2;
                    pair2 = pair;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.i
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i2 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i3);
                            q.e(lVar, function2, cVar, function3, qVar3, f3, z, function5, fVar2, z4, str2, function1, aVar2, pair2, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i21 |= 3072;
            i23 = i22;
            if ((i5 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var2.Z(i5 & 1, z3)) {
                if (i29 != 0) {
                    qVar2 = androidx.compose.ui.n.b;
                }
                if (i6 != 0) {
                    f4 = 1.0f;
                } else {
                    f4 = f2;
                }
                if (i8 != 0) {
                    function6 = null;
                } else {
                    function6 = function4;
                }
                if (i10 != 0) {
                    fVar3 = null;
                } else {
                    fVar3 = fVar;
                }
                if (i12 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i14 != 0) {
                    str3 = null;
                } else {
                    str3 = str;
                }
                w0Var = androidx.compose.runtime.l.f6605a;
                if (i17 != 0) {
                    objU10 = i0Var2.U();
                    if (objU10 == w0Var) {
                        objU10 = new defpackage.h(23);
                        i0Var2.t0(objU10);
                    }
                    function7 = (Function0) objU10;
                } else {
                    f4 = f4;
                    function7 = function0;
                }
                if (i20 != 0) {
                    aVar3 = null;
                } else {
                    aVar3 = aVar;
                }
                if (i23 != 0) {
                    pair3 = null;
                } else {
                    pair3 = pair;
                }
                objU = i0Var2.U();
                if (objU == w0Var) {
                    objU = androidx.compose.runtime.t.p(null);
                    i0Var2.t0(objU);
                }
                h1Var = (h1) objU;
                i24 = i5 & 14;
                i25 = i21;
                if (i24 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z217 = z6;
                i26 = i5 & 1879048192;
                if (i26 == 536870912) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z217 | z7;
                objU2 = i0Var2.U();
                if (z8) {
                    objU2 = new androidx.compose.foundation.l(lVar, z5, h1Var, 8);
                    i0Var2.t0(objU2);
                } else {
                    objU2 = new androidx.compose.foundation.l(lVar, z5, h1Var, 8);
                    i0Var2.t0(objU2);
                }
                function8 = (Function2) objU2;
                if (kVar3 != null) {
                    p0Var = kVar3.f70687e;
                } else {
                    p0Var = null;
                }
                if (i26 == 536870912) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z218 = z9;
                if ((i25 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z219 = z218 | z10;
                if (i24 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z11 | z219;
                objU3 = i0Var2.U();
                if (z12) {
                    boolean z2110 = z5;
                    String str13 = str3;
                    objU3 = new DiscoveryFacetsRendererKt$DiscoveryFacetsBar$2$1(z2110, str13, lVar, h1Var, null);
                    z13 = z2110;
                    str4 = str13;
                    i0Var2.t0(objU3);
                } else {
                    boolean z2111 = z5;
                    String str14 = str3;
                    objU3 = new DiscoveryFacetsRendererKt$DiscoveryFacetsBar$2$1(z2111, str14, lVar, h1Var, null);
                    z13 = z2111;
                    str4 = str14;
                    i0Var2.t0(objU3);
                }
                androidx.compose.runtime.j.i(str4, p0Var, (Function2) objU3, i0Var2);
                androidx.compose.ui.q qVarE4 = n2.e(qVar2, 1.0f);
                androidx.compose.foundation.layout.a0 a0VarA4 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                androidx.compose.ui.q qVar7 = qVar2;
                int iHashCode4 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarE4);
                androidx.compose.ui.node.g.N0.getClass();
                String str15 = str4;
                function9 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function9);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, a0VarA4, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var2, kVarM4, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var2, qVarD4, androidx.compose.ui.node.f.f7794d);
                if (kVar2 != null) {
                    kVar = null;
                } else {
                    kVar = null;
                }
                if (kVar == null) {
                    i0Var2.j0(1041985422);
                    i0Var2.s(false);
                    f6 = f4;
                    i0Var = i0Var2;
                    i27 = 3670016;
                } else {
                    i0Var2.j0(1041985423);
                    i0Var2.g0(126821258, kVar.f70684a);
                    t tVar7 = (t) h1Var.getValue();
                    if (pair3 != null) {
                        fFloatValue = ((Number) pair3.f87263a).floatValue();
                    } else if (z) {
                        fFloatValue = 4.0f;
                    } else {
                        fFloatValue = kVar.f70685c.f70682a;
                    }
                    float f13 = fFloatValue;
                    if (pair3 != null) {
                        f5 = (Float) pair3.b;
                    } else {
                        f5 = null;
                    }
                    boolean zG13 = i0Var2.g(function8);
                    if ((i5 & 112) == 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = zG13 | z14;
                    objU4 = i0Var2.U();
                    if (z15) {
                        final int i3116 = 0;
                        objU4 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i3117 = i3116;
                                Function2 function16 = function2;
                                Function2 function17 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str16 = (String) obj2;
                                switch (i3117) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str16.getClass();
                                        function17.invoke(discoveryFacetsRowType, str16);
                                        function16.invoke(discoveryFacetsRowType, str16);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str16.getClass();
                                        function17.invoke(discoveryFacetsRowType, str16);
                                        function16.invoke(discoveryFacetsRowType, str16);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU4);
                    } else {
                        final int i3117 = 0;
                        objU4 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i3118 = i3117;
                                Function2 function16 = function2;
                                Function2 function17 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str16 = (String) obj2;
                                switch (i3118) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str16.getClass();
                                        function17.invoke(discoveryFacetsRowType, str16);
                                        function16.invoke(discoveryFacetsRowType, str16);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str16.getClass();
                                        function17.invoke(discoveryFacetsRowType, str16);
                                        function16.invoke(discoveryFacetsRowType, str16);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU4);
                    }
                    Function2 function16 = (Function2) objU4;
                    boolean zG14 = i0Var2.g(function8);
                    i27 = 3670016;
                    if ((i5 & 896) == 256) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    z17 = z16 | zG14;
                    objU5 = i0Var2.U();
                    if (z17) {
                        final int i3118 = 0;
                        objU5 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                int i3119 = i3118;
                                kotlin.jvm.functions.c cVar8 = cVar;
                                Function2 function17 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str16 = (String) obj2;
                                List list = (List) obj3;
                                switch (i3119) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str16.getClass();
                                        list.getClass();
                                        function17.invoke(discoveryFacetsRowType, str16);
                                        cVar8.invoke(discoveryFacetsRowType, str16, list);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str16.getClass();
                                        list.getClass();
                                        function17.invoke(discoveryFacetsRowType, str16);
                                        cVar8.invoke(discoveryFacetsRowType, str16, list);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU5);
                    } else {
                        final int i3119 = 0;
                        objU5 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                int i31110 = i3119;
                                kotlin.jvm.functions.c cVar8 = cVar;
                                Function2 function17 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str16 = (String) obj2;
                                List list = (List) obj3;
                                switch (i31110) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str16.getClass();
                                        list.getClass();
                                        function17.invoke(discoveryFacetsRowType, str16);
                                        cVar8.invoke(discoveryFacetsRowType, str16, list);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str16.getClass();
                                        list.getClass();
                                        function17.invoke(discoveryFacetsRowType, str16);
                                        cVar8.invoke(discoveryFacetsRowType, str16, list);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU5);
                    }
                    kotlin.jvm.functions.c cVar8 = (kotlin.jvm.functions.c) objU5;
                    objU6 = i0Var2.U();
                    if (objU6 == w0Var) {
                        objU6 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(16, h1Var);
                        i0Var2.t0(objU6);
                    }
                    int i31110 = i25 << 3;
                    f6 = f4;
                    f(kVar, function16, cVar8, function3, tVar7, (Function1) objU6, f6, f13, f5, function6, fVar3, z13, function7, aVar3, i0Var2, (i5 & 7168) | 196608 | ((i5 << 3) & 3670016) | ((i5 << 6) & 1879048192), ((i5 >> 24) & 126) | (i31110 & 896) | (i31110 & 7168));
                    i0Var = i0Var2;
                    i0Var.s(false);
                    i0Var.s(false);
                }
                if (kVar3 != null) {
                    kVar3 = null;
                } else {
                    kVar3 = null;
                }
                if (kVar3 == null) {
                    i0Var.j0(1043808563);
                    z22 = false;
                } else {
                    i0Var.j0(1043808564);
                    i0Var.g0(1757169436, kVar3.f70684a);
                    t tVar8 = (t) h1Var.getValue();
                    if (pair3 != null) {
                        fFloatValue2 = ((Number) pair3.f87263a).floatValue();
                    } else {
                        fFloatValue2 = (z || kVar2 != null) ? kVar3.f70685c.f70682a : 4.0f;
                    }
                    Float f14 = pair3 != null ? (Float) pair3.b : null;
                    boolean zG15 = i0Var.g(function8);
                    if ((i5 & 112) == 32) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    z19 = zG15 | z18;
                    objU7 = i0Var.U();
                    if (z19) {
                        final int i31111 = 1;
                        objU7 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i31112 = i31111;
                                Function2 function17 = function2;
                                Function2 function18 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str16 = (String) obj2;
                                switch (i31112) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str16.getClass();
                                        function18.invoke(discoveryFacetsRowType, str16);
                                        function17.invoke(discoveryFacetsRowType, str16);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str16.getClass();
                                        function18.invoke(discoveryFacetsRowType, str16);
                                        function17.invoke(discoveryFacetsRowType, str16);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU7);
                    } else {
                        final int i31112 = 1;
                        objU7 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i31113 = i31112;
                                Function2 function17 = function2;
                                Function2 function18 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str16 = (String) obj2;
                                switch (i31113) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str16.getClass();
                                        function18.invoke(discoveryFacetsRowType, str16);
                                        function17.invoke(discoveryFacetsRowType, str16);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str16.getClass();
                                        function18.invoke(discoveryFacetsRowType, str16);
                                        function17.invoke(discoveryFacetsRowType, str16);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU7);
                    }
                    Function2 function17 = (Function2) objU7;
                    boolean zG16 = i0Var.g(function8);
                    if ((i5 & 896) == 256) {
                        z20 = true;
                    } else {
                        z20 = false;
                    }
                    z21 = zG16 | z20;
                    objU8 = i0Var.U();
                    if (z21) {
                        final int i31113 = 1;
                        objU8 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                int i31114 = i31113;
                                kotlin.jvm.functions.c cVar9 = cVar;
                                Function2 function18 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str16 = (String) obj2;
                                List list = (List) obj3;
                                switch (i31114) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str16.getClass();
                                        list.getClass();
                                        function18.invoke(discoveryFacetsRowType, str16);
                                        cVar9.invoke(discoveryFacetsRowType, str16, list);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str16.getClass();
                                        list.getClass();
                                        function18.invoke(discoveryFacetsRowType, str16);
                                        cVar9.invoke(discoveryFacetsRowType, str16, list);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU8);
                    } else {
                        final int i31114 = 1;
                        objU8 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                int i31115 = i31114;
                                kotlin.jvm.functions.c cVar9 = cVar;
                                Function2 function18 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str16 = (String) obj2;
                                List list = (List) obj3;
                                switch (i31115) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str16.getClass();
                                        list.getClass();
                                        function18.invoke(discoveryFacetsRowType, str16);
                                        cVar9.invoke(discoveryFacetsRowType, str16, list);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str16.getClass();
                                        list.getClass();
                                        function18.invoke(discoveryFacetsRowType, str16);
                                        cVar9.invoke(discoveryFacetsRowType, str16, list);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU8);
                    }
                    kotlin.jvm.functions.c cVar9 = (kotlin.jvm.functions.c) objU8;
                    objU9 = i0Var.U();
                    if (objU9 == w0Var) {
                        objU9 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(17, h1Var);
                        i0Var.t0(objU9);
                    }
                    int i31115 = i25 << 3;
                    f(kVar3, function17, cVar9, function3, tVar8, (Function1) objU9, f6, fFloatValue2, f14, function6, fVar3, z13, function7, aVar3, i0Var, (i5 & 7168) | 196608 | ((i5 << 3) & i27) | ((i5 << 6) & 1879048192), ((i5 >> 24) & 126) | (i31115 & 896) | (i31115 & 7168));
                    z22 = false;
                    i0Var.s(false);
                }
                i0Var.s(z22);
                i0Var.s(true);
                qVar3 = qVar7;
                str2 = str15;
                pair2 = pair3;
                f3 = f6;
                function5 = function6;
                fVar2 = fVar3;
                z4 = z13;
                function1 = function7;
                aVar2 = aVar3;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                f3 = f2;
                function5 = function4;
                fVar2 = fVar;
                z4 = z2;
                str2 = str;
                function1 = function0;
                aVar2 = aVar;
                qVar3 = qVar2;
                pair2 = pair;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.i
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i2 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i3);
                        q.e(lVar, function2, cVar, function3, qVar3, f3, z, function5, fVar2, z4, str2, function1, aVar2, pair2, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i5 |= 24576;
        qVar2 = qVar;
        i6 = i4 & 32;
        if (i6 != 0) {
            i5 |= 196608;
        } else if ((i2 & 196608) == 0) {
            if (i0Var2.d(f2)) {
                i7 = 131072;
            } else {
                i7 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i5 |= i7;
        }
        if ((i2 & 1572864) == 0) {
            if (i0Var2.h(z)) {
                i28 = 1048576;
            } else {
                i28 = 524288;
            }
            i5 |= i28;
        }
        i8 = i4 & 128;
        if (i8 != 0) {
            i5 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            if (i0Var2.i(function4)) {
                i9 = 8388608;
            } else {
                i9 = 4194304;
            }
            i5 |= i9;
        }
        i10 = i4 & 256;
        if (i10 != 0) {
            if ((i2 & 100663296) == 0) {
                if (i0Var2.i(fVar)) {
                    i11 = 67108864;
                } else {
                    i11 = 33554432;
                }
                i5 |= i11;
            }
            i12 = i4 & 512;
            if (i12 != 0) {
                i5 |= 805306368;
            } else if ((i2 & 805306368) == 0) {
                if (i0Var2.h(z2)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i5 |= i13;
            }
            i14 = i4 & 1024;
            if (i14 != 0) {
                i15 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (i0Var2.g(str)) {
                    i16 = 4;
                } else {
                    i16 = 2;
                }
                i15 = i3 | i16;
            } else {
                i15 = i3;
            }
            i17 = i4 & Barcode.FORMAT_PDF417;
            if (i17 != 0) {
                i15 |= 48;
            } else if ((i3 & 48) != 0) {
                if (i0Var2.i(function0)) {
                    i18 = 32;
                } else {
                    i18 = 16;
                }
                i15 |= i18;
            }
            i19 = i15;
            i20 = i4 & 4096;
            if (i20 != 0) {
                i21 = i19 | 384;
            } else if ((i3 & 384) == 0) {
                if ((i3 & 512) == 0) {
                    zI = i0Var2.g(aVar);
                } else {
                    zI = i0Var2.i(aVar);
                }
                i21 = i19 | (zI ? 256 : 128);
            } else {
                i21 = i19;
            }
            i22 = i4 & 8192;
            if (i22 != 0) {
                i23 = i22;
                if ((i3 & 3072) == 0) {
                    i21 |= i0Var2.g(pair) ? 2048 : 1024;
                }
                if ((i5 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var2.Z(i5 & 1, z3)) {
                    if (i29 != 0) {
                        qVar2 = androidx.compose.ui.n.b;
                    }
                    if (i6 != 0) {
                        f4 = 1.0f;
                    } else {
                        f4 = f2;
                    }
                    if (i8 != 0) {
                        function6 = null;
                    } else {
                        function6 = function4;
                    }
                    if (i10 != 0) {
                        fVar3 = null;
                    } else {
                        fVar3 = fVar;
                    }
                    if (i12 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if (i14 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (i17 != 0) {
                        objU10 = i0Var2.U();
                        if (objU10 == w0Var) {
                            objU10 = new defpackage.h(23);
                            i0Var2.t0(objU10);
                        }
                        function7 = (Function0) objU10;
                    } else {
                        f4 = f4;
                        function7 = function0;
                    }
                    if (i20 != 0) {
                        aVar3 = null;
                    } else {
                        aVar3 = aVar;
                    }
                    if (i23 != 0) {
                        pair3 = null;
                    } else {
                        pair3 = pair;
                    }
                    objU = i0Var2.U();
                    if (objU == w0Var) {
                        objU = androidx.compose.runtime.t.p(null);
                        i0Var2.t0(objU);
                    }
                    h1Var = (h1) objU;
                    i24 = i5 & 14;
                    i25 = i21;
                    if (i24 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean z2112 = z6;
                    i26 = i5 & 1879048192;
                    if (i26 == 536870912) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z2112 | z7;
                    objU2 = i0Var2.U();
                    if (z8) {
                        objU2 = new androidx.compose.foundation.l(lVar, z5, h1Var, 8);
                        i0Var2.t0(objU2);
                    } else {
                        objU2 = new androidx.compose.foundation.l(lVar, z5, h1Var, 8);
                        i0Var2.t0(objU2);
                    }
                    function8 = (Function2) objU2;
                    if (kVar3 != null) {
                        p0Var = kVar3.f70687e;
                    } else {
                        p0Var = null;
                    }
                    if (i26 == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z2113 = z9;
                    if ((i25 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z2114 = z2113 | z10;
                    if (i24 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z11 | z2114;
                    objU3 = i0Var2.U();
                    if (z12) {
                        boolean z2115 = z5;
                        String str16 = str3;
                        objU3 = new DiscoveryFacetsRendererKt$DiscoveryFacetsBar$2$1(z2115, str16, lVar, h1Var, null);
                        z13 = z2115;
                        str4 = str16;
                        i0Var2.t0(objU3);
                    } else {
                        boolean z2116 = z5;
                        String str17 = str3;
                        objU3 = new DiscoveryFacetsRendererKt$DiscoveryFacetsBar$2$1(z2116, str17, lVar, h1Var, null);
                        z13 = z2116;
                        str4 = str17;
                        i0Var2.t0(objU3);
                    }
                    androidx.compose.runtime.j.i(str4, p0Var, (Function2) objU3, i0Var2);
                    androidx.compose.ui.q qVarE5 = n2.e(qVar2, 1.0f);
                    androidx.compose.foundation.layout.a0 a0VarA5 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                    androidx.compose.ui.q qVar8 = qVar2;
                    int iHashCode5 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM5 = i0Var2.m();
                    androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var2, qVarE5);
                    androidx.compose.ui.node.g.N0.getClass();
                    String str18 = str4;
                    function9 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function9);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, a0VarA5, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM5, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode5), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD5, androidx.compose.ui.node.f.f7794d);
                    if (kVar2 != null) {
                        kVar = null;
                    } else {
                        kVar = null;
                    }
                    if (kVar == null) {
                        i0Var2.j0(1041985422);
                        i0Var2.s(false);
                        f6 = f4;
                        i0Var = i0Var2;
                        i27 = 3670016;
                    } else {
                        i0Var2.j0(1041985423);
                        i0Var2.g0(126821258, kVar.f70684a);
                        t tVar9 = (t) h1Var.getValue();
                        if (pair3 != null) {
                            fFloatValue = ((Number) pair3.f87263a).floatValue();
                        } else if (z) {
                            fFloatValue = 4.0f;
                        } else {
                            fFloatValue = kVar.f70685c.f70682a;
                        }
                        float f15 = fFloatValue;
                        if (pair3 != null) {
                            f5 = (Float) pair3.b;
                        } else {
                            f5 = null;
                        }
                        boolean zG17 = i0Var2.g(function8);
                        if ((i5 & 112) == 32) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = zG17 | z14;
                        objU4 = i0Var2.U();
                        if (z15) {
                            final int i31116 = 0;
                            objU4 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i31117 = i31116;
                                    Function2 function18 = function2;
                                    Function2 function19 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str19 = (String) obj2;
                                    switch (i31117) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str19.getClass();
                                            function19.invoke(discoveryFacetsRowType, str19);
                                            function18.invoke(discoveryFacetsRowType, str19);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str19.getClass();
                                            function19.invoke(discoveryFacetsRowType, str19);
                                            function18.invoke(discoveryFacetsRowType, str19);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var2.t0(objU4);
                        } else {
                            final int i31117 = 0;
                            objU4 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i31118 = i31117;
                                    Function2 function18 = function2;
                                    Function2 function19 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str19 = (String) obj2;
                                    switch (i31118) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str19.getClass();
                                            function19.invoke(discoveryFacetsRowType, str19);
                                            function18.invoke(discoveryFacetsRowType, str19);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str19.getClass();
                                            function19.invoke(discoveryFacetsRowType, str19);
                                            function18.invoke(discoveryFacetsRowType, str19);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var2.t0(objU4);
                        }
                        Function2 function18 = (Function2) objU4;
                        boolean zG18 = i0Var2.g(function8);
                        i27 = 3670016;
                        if ((i5 & 896) == 256) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        z17 = z16 | zG18;
                        objU5 = i0Var2.U();
                        if (z17) {
                            final int i31118 = 0;
                            objU5 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                                @Override // kotlin.jvm.functions.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    int i31119 = i31118;
                                    kotlin.jvm.functions.c cVar10 = cVar;
                                    Function2 function19 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str19 = (String) obj2;
                                    List list = (List) obj3;
                                    switch (i31119) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str19.getClass();
                                            list.getClass();
                                            function19.invoke(discoveryFacetsRowType, str19);
                                            cVar10.invoke(discoveryFacetsRowType, str19, list);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str19.getClass();
                                            list.getClass();
                                            function19.invoke(discoveryFacetsRowType, str19);
                                            cVar10.invoke(discoveryFacetsRowType, str19, list);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var2.t0(objU5);
                        } else {
                            final int i31119 = 0;
                            objU5 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                                @Override // kotlin.jvm.functions.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    int i311110 = i31119;
                                    kotlin.jvm.functions.c cVar10 = cVar;
                                    Function2 function19 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str19 = (String) obj2;
                                    List list = (List) obj3;
                                    switch (i311110) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str19.getClass();
                                            list.getClass();
                                            function19.invoke(discoveryFacetsRowType, str19);
                                            cVar10.invoke(discoveryFacetsRowType, str19, list);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str19.getClass();
                                            list.getClass();
                                            function19.invoke(discoveryFacetsRowType, str19);
                                            cVar10.invoke(discoveryFacetsRowType, str19, list);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var2.t0(objU5);
                        }
                        kotlin.jvm.functions.c cVar10 = (kotlin.jvm.functions.c) objU5;
                        objU6 = i0Var2.U();
                        if (objU6 == w0Var) {
                            objU6 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(16, h1Var);
                            i0Var2.t0(objU6);
                        }
                        int i311110 = i25 << 3;
                        f6 = f4;
                        f(kVar, function18, cVar10, function3, tVar9, (Function1) objU6, f6, f15, f5, function6, fVar3, z13, function7, aVar3, i0Var2, (i5 & 7168) | 196608 | ((i5 << 3) & 3670016) | ((i5 << 6) & 1879048192), ((i5 >> 24) & 126) | (i311110 & 896) | (i311110 & 7168));
                        i0Var = i0Var2;
                        i0Var.s(false);
                        i0Var.s(false);
                    }
                    if (kVar3 != null) {
                        kVar3 = null;
                    } else {
                        kVar3 = null;
                    }
                    if (kVar3 == null) {
                        i0Var.j0(1043808563);
                        z22 = false;
                    } else {
                        i0Var.j0(1043808564);
                        i0Var.g0(1757169436, kVar3.f70684a);
                        t tVar10 = (t) h1Var.getValue();
                        if (pair3 != null) {
                            fFloatValue2 = ((Number) pair3.f87263a).floatValue();
                        } else {
                            fFloatValue2 = (z || kVar2 != null) ? kVar3.f70685c.f70682a : 4.0f;
                        }
                        Float f16 = pair3 != null ? (Float) pair3.b : null;
                        boolean zG19 = i0Var.g(function8);
                        if ((i5 & 112) == 32) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        z19 = zG19 | z18;
                        objU7 = i0Var.U();
                        if (z19) {
                            final int i311111 = 1;
                            objU7 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i311112 = i311111;
                                    Function2 function19 = function2;
                                    Function2 function110 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str19 = (String) obj2;
                                    switch (i311112) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str19.getClass();
                                            function110.invoke(discoveryFacetsRowType, str19);
                                            function19.invoke(discoveryFacetsRowType, str19);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str19.getClass();
                                            function110.invoke(discoveryFacetsRowType, str19);
                                            function19.invoke(discoveryFacetsRowType, str19);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var.t0(objU7);
                        } else {
                            final int i311112 = 1;
                            objU7 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i311113 = i311112;
                                    Function2 function19 = function2;
                                    Function2 function110 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str19 = (String) obj2;
                                    switch (i311113) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str19.getClass();
                                            function110.invoke(discoveryFacetsRowType, str19);
                                            function19.invoke(discoveryFacetsRowType, str19);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str19.getClass();
                                            function110.invoke(discoveryFacetsRowType, str19);
                                            function19.invoke(discoveryFacetsRowType, str19);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var.t0(objU7);
                        }
                        Function2 function19 = (Function2) objU7;
                        boolean zG110 = i0Var.g(function8);
                        if ((i5 & 896) == 256) {
                            z20 = true;
                        } else {
                            z20 = false;
                        }
                        z21 = zG110 | z20;
                        objU8 = i0Var.U();
                        if (z21) {
                            final int i311113 = 1;
                            objU8 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                                @Override // kotlin.jvm.functions.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    int i311114 = i311113;
                                    kotlin.jvm.functions.c cVar11 = cVar;
                                    Function2 function110 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str19 = (String) obj2;
                                    List list = (List) obj3;
                                    switch (i311114) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str19.getClass();
                                            list.getClass();
                                            function110.invoke(discoveryFacetsRowType, str19);
                                            cVar11.invoke(discoveryFacetsRowType, str19, list);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str19.getClass();
                                            list.getClass();
                                            function110.invoke(discoveryFacetsRowType, str19);
                                            cVar11.invoke(discoveryFacetsRowType, str19, list);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var.t0(objU8);
                        } else {
                            final int i311114 = 1;
                            objU8 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                                @Override // kotlin.jvm.functions.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    int i311115 = i311114;
                                    kotlin.jvm.functions.c cVar11 = cVar;
                                    Function2 function110 = function8;
                                    DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                    String str19 = (String) obj2;
                                    List list = (List) obj3;
                                    switch (i311115) {
                                        case 0:
                                            discoveryFacetsRowType.getClass();
                                            str19.getClass();
                                            list.getClass();
                                            function110.invoke(discoveryFacetsRowType, str19);
                                            cVar11.invoke(discoveryFacetsRowType, str19, list);
                                            break;
                                        default:
                                            discoveryFacetsRowType.getClass();
                                            str19.getClass();
                                            list.getClass();
                                            function110.invoke(discoveryFacetsRowType, str19);
                                            cVar11.invoke(discoveryFacetsRowType, str19, list);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var.t0(objU8);
                        }
                        kotlin.jvm.functions.c cVar11 = (kotlin.jvm.functions.c) objU8;
                        objU9 = i0Var.U();
                        if (objU9 == w0Var) {
                            objU9 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(17, h1Var);
                            i0Var.t0(objU9);
                        }
                        int i311115 = i25 << 3;
                        f(kVar3, function19, cVar11, function3, tVar10, (Function1) objU9, f6, fFloatValue2, f16, function6, fVar3, z13, function7, aVar3, i0Var, (i5 & 7168) | 196608 | ((i5 << 3) & i27) | ((i5 << 6) & 1879048192), ((i5 >> 24) & 126) | (i311115 & 896) | (i311115 & 7168));
                        z22 = false;
                        i0Var.s(false);
                    }
                    i0Var.s(z22);
                    i0Var.s(true);
                    qVar3 = qVar8;
                    str2 = str18;
                    pair2 = pair3;
                    f3 = f6;
                    function5 = function6;
                    fVar2 = fVar3;
                    z4 = z13;
                    function1 = function7;
                    aVar2 = aVar3;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    f3 = f2;
                    function5 = function4;
                    fVar2 = fVar;
                    z4 = z2;
                    str2 = str;
                    function1 = function0;
                    aVar2 = aVar;
                    qVar3 = qVar2;
                    pair2 = pair;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.i
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i2 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i3);
                            q.e(lVar, function2, cVar, function3, qVar3, f3, z, function5, fVar2, z4, str2, function1, aVar2, pair2, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i21 |= 3072;
            i23 = i22;
            if ((i5 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var2.Z(i5 & 1, z3)) {
                if (i29 != 0) {
                    qVar2 = androidx.compose.ui.n.b;
                }
                if (i6 != 0) {
                    f4 = 1.0f;
                } else {
                    f4 = f2;
                }
                if (i8 != 0) {
                    function6 = null;
                } else {
                    function6 = function4;
                }
                if (i10 != 0) {
                    fVar3 = null;
                } else {
                    fVar3 = fVar;
                }
                if (i12 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i14 != 0) {
                    str3 = null;
                } else {
                    str3 = str;
                }
                w0Var = androidx.compose.runtime.l.f6605a;
                if (i17 != 0) {
                    objU10 = i0Var2.U();
                    if (objU10 == w0Var) {
                        objU10 = new defpackage.h(23);
                        i0Var2.t0(objU10);
                    }
                    function7 = (Function0) objU10;
                } else {
                    f4 = f4;
                    function7 = function0;
                }
                if (i20 != 0) {
                    aVar3 = null;
                } else {
                    aVar3 = aVar;
                }
                if (i23 != 0) {
                    pair3 = null;
                } else {
                    pair3 = pair;
                }
                objU = i0Var2.U();
                if (objU == w0Var) {
                    objU = androidx.compose.runtime.t.p(null);
                    i0Var2.t0(objU);
                }
                h1Var = (h1) objU;
                i24 = i5 & 14;
                i25 = i21;
                if (i24 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z2117 = z6;
                i26 = i5 & 1879048192;
                if (i26 == 536870912) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z2117 | z7;
                objU2 = i0Var2.U();
                if (z8) {
                    objU2 = new androidx.compose.foundation.l(lVar, z5, h1Var, 8);
                    i0Var2.t0(objU2);
                } else {
                    objU2 = new androidx.compose.foundation.l(lVar, z5, h1Var, 8);
                    i0Var2.t0(objU2);
                }
                function8 = (Function2) objU2;
                if (kVar3 != null) {
                    p0Var = kVar3.f70687e;
                } else {
                    p0Var = null;
                }
                if (i26 == 536870912) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z2118 = z9;
                if ((i25 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z2119 = z2118 | z10;
                if (i24 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z11 | z2119;
                objU3 = i0Var2.U();
                if (z12) {
                    boolean z21110 = z5;
                    String str19 = str3;
                    objU3 = new DiscoveryFacetsRendererKt$DiscoveryFacetsBar$2$1(z21110, str19, lVar, h1Var, null);
                    z13 = z21110;
                    str4 = str19;
                    i0Var2.t0(objU3);
                } else {
                    boolean z21111 = z5;
                    String str110 = str3;
                    objU3 = new DiscoveryFacetsRendererKt$DiscoveryFacetsBar$2$1(z21111, str110, lVar, h1Var, null);
                    z13 = z21111;
                    str4 = str110;
                    i0Var2.t0(objU3);
                }
                androidx.compose.runtime.j.i(str4, p0Var, (Function2) objU3, i0Var2);
                androidx.compose.ui.q qVarE6 = n2.e(qVar2, 1.0f);
                androidx.compose.foundation.layout.a0 a0VarA6 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                androidx.compose.ui.q qVar9 = qVar2;
                int iHashCode6 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM6 = i0Var2.m();
                androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var2, qVarE6);
                androidx.compose.ui.node.g.N0.getClass();
                String str111 = str4;
                function9 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function9);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, a0VarA6, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var2, kVarM6, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode6), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var2, qVarD6, androidx.compose.ui.node.f.f7794d);
                if (kVar2 != null) {
                    kVar = null;
                } else {
                    kVar = null;
                }
                if (kVar == null) {
                    i0Var2.j0(1041985422);
                    i0Var2.s(false);
                    f6 = f4;
                    i0Var = i0Var2;
                    i27 = 3670016;
                } else {
                    i0Var2.j0(1041985423);
                    i0Var2.g0(126821258, kVar.f70684a);
                    t tVar11 = (t) h1Var.getValue();
                    if (pair3 != null) {
                        fFloatValue = ((Number) pair3.f87263a).floatValue();
                    } else if (z) {
                        fFloatValue = 4.0f;
                    } else {
                        fFloatValue = kVar.f70685c.f70682a;
                    }
                    float f17 = fFloatValue;
                    if (pair3 != null) {
                        f5 = (Float) pair3.b;
                    } else {
                        f5 = null;
                    }
                    boolean zG111 = i0Var2.g(function8);
                    if ((i5 & 112) == 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = zG111 | z14;
                    objU4 = i0Var2.U();
                    if (z15) {
                        final int i311116 = 0;
                        objU4 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i311117 = i311116;
                                Function2 function110 = function2;
                                Function2 function111 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str112 = (String) obj2;
                                switch (i311117) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str112.getClass();
                                        function111.invoke(discoveryFacetsRowType, str112);
                                        function110.invoke(discoveryFacetsRowType, str112);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str112.getClass();
                                        function111.invoke(discoveryFacetsRowType, str112);
                                        function110.invoke(discoveryFacetsRowType, str112);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU4);
                    } else {
                        final int i311117 = 0;
                        objU4 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i311118 = i311117;
                                Function2 function110 = function2;
                                Function2 function111 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str112 = (String) obj2;
                                switch (i311118) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str112.getClass();
                                        function111.invoke(discoveryFacetsRowType, str112);
                                        function110.invoke(discoveryFacetsRowType, str112);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str112.getClass();
                                        function111.invoke(discoveryFacetsRowType, str112);
                                        function110.invoke(discoveryFacetsRowType, str112);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU4);
                    }
                    Function2 function110 = (Function2) objU4;
                    boolean zG112 = i0Var2.g(function8);
                    i27 = 3670016;
                    if ((i5 & 896) == 256) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    z17 = z16 | zG112;
                    objU5 = i0Var2.U();
                    if (z17) {
                        final int i311118 = 0;
                        objU5 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                int i311119 = i311118;
                                kotlin.jvm.functions.c cVar12 = cVar;
                                Function2 function111 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str112 = (String) obj2;
                                List list = (List) obj3;
                                switch (i311119) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str112.getClass();
                                        list.getClass();
                                        function111.invoke(discoveryFacetsRowType, str112);
                                        cVar12.invoke(discoveryFacetsRowType, str112, list);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str112.getClass();
                                        list.getClass();
                                        function111.invoke(discoveryFacetsRowType, str112);
                                        cVar12.invoke(discoveryFacetsRowType, str112, list);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU5);
                    } else {
                        final int i311119 = 0;
                        objU5 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                int i3111110 = i311119;
                                kotlin.jvm.functions.c cVar12 = cVar;
                                Function2 function111 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str112 = (String) obj2;
                                List list = (List) obj3;
                                switch (i3111110) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str112.getClass();
                                        list.getClass();
                                        function111.invoke(discoveryFacetsRowType, str112);
                                        cVar12.invoke(discoveryFacetsRowType, str112, list);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str112.getClass();
                                        list.getClass();
                                        function111.invoke(discoveryFacetsRowType, str112);
                                        cVar12.invoke(discoveryFacetsRowType, str112, list);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU5);
                    }
                    kotlin.jvm.functions.c cVar12 = (kotlin.jvm.functions.c) objU5;
                    objU6 = i0Var2.U();
                    if (objU6 == w0Var) {
                        objU6 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(16, h1Var);
                        i0Var2.t0(objU6);
                    }
                    int i3111110 = i25 << 3;
                    f6 = f4;
                    f(kVar, function110, cVar12, function3, tVar11, (Function1) objU6, f6, f17, f5, function6, fVar3, z13, function7, aVar3, i0Var2, (i5 & 7168) | 196608 | ((i5 << 3) & 3670016) | ((i5 << 6) & 1879048192), ((i5 >> 24) & 126) | (i3111110 & 896) | (i3111110 & 7168));
                    i0Var = i0Var2;
                    i0Var.s(false);
                    i0Var.s(false);
                }
                if (kVar3 != null) {
                    kVar3 = null;
                } else {
                    kVar3 = null;
                }
                if (kVar3 == null) {
                    i0Var.j0(1043808563);
                    z22 = false;
                } else {
                    i0Var.j0(1043808564);
                    i0Var.g0(1757169436, kVar3.f70684a);
                    t tVar12 = (t) h1Var.getValue();
                    if (pair3 != null) {
                        fFloatValue2 = ((Number) pair3.f87263a).floatValue();
                    } else {
                        fFloatValue2 = (z || kVar2 != null) ? kVar3.f70685c.f70682a : 4.0f;
                    }
                    Float f18 = pair3 != null ? (Float) pair3.b : null;
                    boolean zG113 = i0Var.g(function8);
                    if ((i5 & 112) == 32) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    z19 = zG113 | z18;
                    objU7 = i0Var.U();
                    if (z19) {
                        final int i3111111 = 1;
                        objU7 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i3111112 = i3111111;
                                Function2 function111 = function2;
                                Function2 function112 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str112 = (String) obj2;
                                switch (i3111112) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str112.getClass();
                                        function112.invoke(discoveryFacetsRowType, str112);
                                        function111.invoke(discoveryFacetsRowType, str112);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str112.getClass();
                                        function112.invoke(discoveryFacetsRowType, str112);
                                        function111.invoke(discoveryFacetsRowType, str112);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU7);
                    } else {
                        final int i3111112 = 1;
                        objU7 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i3111113 = i3111112;
                                Function2 function111 = function2;
                                Function2 function112 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str112 = (String) obj2;
                                switch (i3111113) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str112.getClass();
                                        function112.invoke(discoveryFacetsRowType, str112);
                                        function111.invoke(discoveryFacetsRowType, str112);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str112.getClass();
                                        function112.invoke(discoveryFacetsRowType, str112);
                                        function111.invoke(discoveryFacetsRowType, str112);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU7);
                    }
                    Function2 function111 = (Function2) objU7;
                    boolean zG114 = i0Var.g(function8);
                    if ((i5 & 896) == 256) {
                        z20 = true;
                    } else {
                        z20 = false;
                    }
                    z21 = zG114 | z20;
                    objU8 = i0Var.U();
                    if (z21) {
                        final int i3111113 = 1;
                        objU8 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                int i3111114 = i3111113;
                                kotlin.jvm.functions.c cVar13 = cVar;
                                Function2 function112 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str112 = (String) obj2;
                                List list = (List) obj3;
                                switch (i3111114) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str112.getClass();
                                        list.getClass();
                                        function112.invoke(discoveryFacetsRowType, str112);
                                        cVar13.invoke(discoveryFacetsRowType, str112, list);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str112.getClass();
                                        list.getClass();
                                        function112.invoke(discoveryFacetsRowType, str112);
                                        cVar13.invoke(discoveryFacetsRowType, str112, list);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU8);
                    } else {
                        final int i3111114 = 1;
                        objU8 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                int i3111115 = i3111114;
                                kotlin.jvm.functions.c cVar13 = cVar;
                                Function2 function112 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str112 = (String) obj2;
                                List list = (List) obj3;
                                switch (i3111115) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str112.getClass();
                                        list.getClass();
                                        function112.invoke(discoveryFacetsRowType, str112);
                                        cVar13.invoke(discoveryFacetsRowType, str112, list);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str112.getClass();
                                        list.getClass();
                                        function112.invoke(discoveryFacetsRowType, str112);
                                        cVar13.invoke(discoveryFacetsRowType, str112, list);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU8);
                    }
                    kotlin.jvm.functions.c cVar13 = (kotlin.jvm.functions.c) objU8;
                    objU9 = i0Var.U();
                    if (objU9 == w0Var) {
                        objU9 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(17, h1Var);
                        i0Var.t0(objU9);
                    }
                    int i3111115 = i25 << 3;
                    f(kVar3, function111, cVar13, function3, tVar12, (Function1) objU9, f6, fFloatValue2, f18, function6, fVar3, z13, function7, aVar3, i0Var, (i5 & 7168) | 196608 | ((i5 << 3) & i27) | ((i5 << 6) & 1879048192), ((i5 >> 24) & 126) | (i3111115 & 896) | (i3111115 & 7168));
                    z22 = false;
                    i0Var.s(false);
                }
                i0Var.s(z22);
                i0Var.s(true);
                qVar3 = qVar9;
                str2 = str111;
                pair2 = pair3;
                f3 = f6;
                function5 = function6;
                fVar2 = fVar3;
                z4 = z13;
                function1 = function7;
                aVar2 = aVar3;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                f3 = f2;
                function5 = function4;
                fVar2 = fVar;
                z4 = z2;
                str2 = str;
                function1 = function0;
                aVar2 = aVar;
                qVar3 = qVar2;
                pair2 = pair;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.i
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i2 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i3);
                        q.e(lVar, function2, cVar, function3, qVar3, f3, z, function5, fVar2, z4, str2, function1, aVar2, pair2, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i5 |= 100663296;
        i12 = i4 & 512;
        if (i12 != 0) {
            i5 |= 805306368;
        } else if ((i2 & 805306368) == 0) {
            if (i0Var2.h(z2)) {
                i13 = 536870912;
            } else {
                i13 = 268435456;
            }
            i5 |= i13;
        }
        i14 = i4 & 1024;
        if (i14 != 0) {
            i15 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            if (i0Var2.g(str)) {
                i16 = 4;
            } else {
                i16 = 2;
            }
            i15 = i3 | i16;
        } else {
            i15 = i3;
        }
        i17 = i4 & Barcode.FORMAT_PDF417;
        if (i17 != 0) {
            i15 |= 48;
        } else if ((i3 & 48) != 0) {
            if (i0Var2.i(function0)) {
                i18 = 32;
            } else {
                i18 = 16;
            }
            i15 |= i18;
        }
        i19 = i15;
        i20 = i4 & 4096;
        if (i20 != 0) {
            i21 = i19 | 384;
        } else if ((i3 & 384) == 0) {
            if ((i3 & 512) == 0) {
                zI = i0Var2.g(aVar);
            } else {
                zI = i0Var2.i(aVar);
            }
            i21 = i19 | (zI ? 256 : 128);
        } else {
            i21 = i19;
        }
        i22 = i4 & 8192;
        if (i22 != 0) {
            i23 = i22;
            if ((i3 & 3072) == 0) {
                i21 |= i0Var2.g(pair) ? 2048 : 1024;
            }
            if ((i5 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var2.Z(i5 & 1, z3)) {
                if (i29 != 0) {
                    qVar2 = androidx.compose.ui.n.b;
                }
                if (i6 != 0) {
                    f4 = 1.0f;
                } else {
                    f4 = f2;
                }
                if (i8 != 0) {
                    function6 = null;
                } else {
                    function6 = function4;
                }
                if (i10 != 0) {
                    fVar3 = null;
                } else {
                    fVar3 = fVar;
                }
                if (i12 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i14 != 0) {
                    str3 = null;
                } else {
                    str3 = str;
                }
                w0Var = androidx.compose.runtime.l.f6605a;
                if (i17 != 0) {
                    objU10 = i0Var2.U();
                    if (objU10 == w0Var) {
                        objU10 = new defpackage.h(23);
                        i0Var2.t0(objU10);
                    }
                    function7 = (Function0) objU10;
                } else {
                    f4 = f4;
                    function7 = function0;
                }
                if (i20 != 0) {
                    aVar3 = null;
                } else {
                    aVar3 = aVar;
                }
                if (i23 != 0) {
                    pair3 = null;
                } else {
                    pair3 = pair;
                }
                objU = i0Var2.U();
                if (objU == w0Var) {
                    objU = androidx.compose.runtime.t.p(null);
                    i0Var2.t0(objU);
                }
                h1Var = (h1) objU;
                i24 = i5 & 14;
                i25 = i21;
                if (i24 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z21112 = z6;
                i26 = i5 & 1879048192;
                if (i26 == 536870912) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z21112 | z7;
                objU2 = i0Var2.U();
                if (z8) {
                    objU2 = new androidx.compose.foundation.l(lVar, z5, h1Var, 8);
                    i0Var2.t0(objU2);
                } else {
                    objU2 = new androidx.compose.foundation.l(lVar, z5, h1Var, 8);
                    i0Var2.t0(objU2);
                }
                function8 = (Function2) objU2;
                if (kVar3 != null) {
                    p0Var = kVar3.f70687e;
                } else {
                    p0Var = null;
                }
                if (i26 == 536870912) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z21113 = z9;
                if ((i25 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z21114 = z21113 | z10;
                if (i24 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z11 | z21114;
                objU3 = i0Var2.U();
                if (z12) {
                    boolean z21115 = z5;
                    String str112 = str3;
                    objU3 = new DiscoveryFacetsRendererKt$DiscoveryFacetsBar$2$1(z21115, str112, lVar, h1Var, null);
                    z13 = z21115;
                    str4 = str112;
                    i0Var2.t0(objU3);
                } else {
                    boolean z21116 = z5;
                    String str113 = str3;
                    objU3 = new DiscoveryFacetsRendererKt$DiscoveryFacetsBar$2$1(z21116, str113, lVar, h1Var, null);
                    z13 = z21116;
                    str4 = str113;
                    i0Var2.t0(objU3);
                }
                androidx.compose.runtime.j.i(str4, p0Var, (Function2) objU3, i0Var2);
                androidx.compose.ui.q qVarE7 = n2.e(qVar2, 1.0f);
                androidx.compose.foundation.layout.a0 a0VarA7 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                androidx.compose.ui.q qVar10 = qVar2;
                int iHashCode7 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM7 = i0Var2.m();
                androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var2, qVarE7);
                androidx.compose.ui.node.g.N0.getClass();
                String str114 = str4;
                function9 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function9);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, a0VarA7, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var2, kVarM7, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode7), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var2, qVarD7, androidx.compose.ui.node.f.f7794d);
                if (kVar2 != null) {
                    kVar = null;
                } else {
                    kVar = null;
                }
                if (kVar == null) {
                    i0Var2.j0(1041985422);
                    i0Var2.s(false);
                    f6 = f4;
                    i0Var = i0Var2;
                    i27 = 3670016;
                } else {
                    i0Var2.j0(1041985423);
                    i0Var2.g0(126821258, kVar.f70684a);
                    t tVar13 = (t) h1Var.getValue();
                    if (pair3 != null) {
                        fFloatValue = ((Number) pair3.f87263a).floatValue();
                    } else if (z) {
                        fFloatValue = 4.0f;
                    } else {
                        fFloatValue = kVar.f70685c.f70682a;
                    }
                    float f19 = fFloatValue;
                    if (pair3 != null) {
                        f5 = (Float) pair3.b;
                    } else {
                        f5 = null;
                    }
                    boolean zG115 = i0Var2.g(function8);
                    if ((i5 & 112) == 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = zG115 | z14;
                    objU4 = i0Var2.U();
                    if (z15) {
                        final int i3111116 = 0;
                        objU4 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i3111117 = i3111116;
                                Function2 function112 = function2;
                                Function2 function113 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str115 = (String) obj2;
                                switch (i3111117) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str115.getClass();
                                        function113.invoke(discoveryFacetsRowType, str115);
                                        function112.invoke(discoveryFacetsRowType, str115);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str115.getClass();
                                        function113.invoke(discoveryFacetsRowType, str115);
                                        function112.invoke(discoveryFacetsRowType, str115);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU4);
                    } else {
                        final int i3111117 = 0;
                        objU4 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i3111118 = i3111117;
                                Function2 function112 = function2;
                                Function2 function113 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str115 = (String) obj2;
                                switch (i3111118) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str115.getClass();
                                        function113.invoke(discoveryFacetsRowType, str115);
                                        function112.invoke(discoveryFacetsRowType, str115);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str115.getClass();
                                        function113.invoke(discoveryFacetsRowType, str115);
                                        function112.invoke(discoveryFacetsRowType, str115);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU4);
                    }
                    Function2 function112 = (Function2) objU4;
                    boolean zG116 = i0Var2.g(function8);
                    i27 = 3670016;
                    if ((i5 & 896) == 256) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    z17 = z16 | zG116;
                    objU5 = i0Var2.U();
                    if (z17) {
                        final int i3111118 = 0;
                        objU5 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                int i3111119 = i3111118;
                                kotlin.jvm.functions.c cVar14 = cVar;
                                Function2 function113 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str115 = (String) obj2;
                                List list = (List) obj3;
                                switch (i3111119) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str115.getClass();
                                        list.getClass();
                                        function113.invoke(discoveryFacetsRowType, str115);
                                        cVar14.invoke(discoveryFacetsRowType, str115, list);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str115.getClass();
                                        list.getClass();
                                        function113.invoke(discoveryFacetsRowType, str115);
                                        cVar14.invoke(discoveryFacetsRowType, str115, list);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU5);
                    } else {
                        final int i3111119 = 0;
                        objU5 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                int i31111110 = i3111119;
                                kotlin.jvm.functions.c cVar14 = cVar;
                                Function2 function113 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str115 = (String) obj2;
                                List list = (List) obj3;
                                switch (i31111110) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str115.getClass();
                                        list.getClass();
                                        function113.invoke(discoveryFacetsRowType, str115);
                                        cVar14.invoke(discoveryFacetsRowType, str115, list);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str115.getClass();
                                        list.getClass();
                                        function113.invoke(discoveryFacetsRowType, str115);
                                        cVar14.invoke(discoveryFacetsRowType, str115, list);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU5);
                    }
                    kotlin.jvm.functions.c cVar14 = (kotlin.jvm.functions.c) objU5;
                    objU6 = i0Var2.U();
                    if (objU6 == w0Var) {
                        objU6 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(16, h1Var);
                        i0Var2.t0(objU6);
                    }
                    int i31111110 = i25 << 3;
                    f6 = f4;
                    f(kVar, function112, cVar14, function3, tVar13, (Function1) objU6, f6, f19, f5, function6, fVar3, z13, function7, aVar3, i0Var2, (i5 & 7168) | 196608 | ((i5 << 3) & 3670016) | ((i5 << 6) & 1879048192), ((i5 >> 24) & 126) | (i31111110 & 896) | (i31111110 & 7168));
                    i0Var = i0Var2;
                    i0Var.s(false);
                    i0Var.s(false);
                }
                if (kVar3 != null) {
                    kVar3 = null;
                } else {
                    kVar3 = null;
                }
                if (kVar3 == null) {
                    i0Var.j0(1043808563);
                    z22 = false;
                } else {
                    i0Var.j0(1043808564);
                    i0Var.g0(1757169436, kVar3.f70684a);
                    t tVar14 = (t) h1Var.getValue();
                    if (pair3 != null) {
                        fFloatValue2 = ((Number) pair3.f87263a).floatValue();
                    } else {
                        fFloatValue2 = (z || kVar2 != null) ? kVar3.f70685c.f70682a : 4.0f;
                    }
                    Float f110 = pair3 != null ? (Float) pair3.b : null;
                    boolean zG117 = i0Var.g(function8);
                    if ((i5 & 112) == 32) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    z19 = zG117 | z18;
                    objU7 = i0Var.U();
                    if (z19) {
                        final int i31111111 = 1;
                        objU7 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i31111112 = i31111111;
                                Function2 function113 = function2;
                                Function2 function114 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str115 = (String) obj2;
                                switch (i31111112) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str115.getClass();
                                        function114.invoke(discoveryFacetsRowType, str115);
                                        function113.invoke(discoveryFacetsRowType, str115);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str115.getClass();
                                        function114.invoke(discoveryFacetsRowType, str115);
                                        function113.invoke(discoveryFacetsRowType, str115);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU7);
                    } else {
                        final int i31111112 = 1;
                        objU7 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i31111113 = i31111112;
                                Function2 function113 = function2;
                                Function2 function114 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str115 = (String) obj2;
                                switch (i31111113) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str115.getClass();
                                        function114.invoke(discoveryFacetsRowType, str115);
                                        function113.invoke(discoveryFacetsRowType, str115);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str115.getClass();
                                        function114.invoke(discoveryFacetsRowType, str115);
                                        function113.invoke(discoveryFacetsRowType, str115);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU7);
                    }
                    Function2 function113 = (Function2) objU7;
                    boolean zG118 = i0Var.g(function8);
                    if ((i5 & 896) == 256) {
                        z20 = true;
                    } else {
                        z20 = false;
                    }
                    z21 = zG118 | z20;
                    objU8 = i0Var.U();
                    if (z21) {
                        final int i31111113 = 1;
                        objU8 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                int i31111114 = i31111113;
                                kotlin.jvm.functions.c cVar15 = cVar;
                                Function2 function114 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str115 = (String) obj2;
                                List list = (List) obj3;
                                switch (i31111114) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str115.getClass();
                                        list.getClass();
                                        function114.invoke(discoveryFacetsRowType, str115);
                                        cVar15.invoke(discoveryFacetsRowType, str115, list);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str115.getClass();
                                        list.getClass();
                                        function114.invoke(discoveryFacetsRowType, str115);
                                        cVar15.invoke(discoveryFacetsRowType, str115, list);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU8);
                    } else {
                        final int i31111114 = 1;
                        objU8 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                int i31111115 = i31111114;
                                kotlin.jvm.functions.c cVar15 = cVar;
                                Function2 function114 = function8;
                                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                                String str115 = (String) obj2;
                                List list = (List) obj3;
                                switch (i31111115) {
                                    case 0:
                                        discoveryFacetsRowType.getClass();
                                        str115.getClass();
                                        list.getClass();
                                        function114.invoke(discoveryFacetsRowType, str115);
                                        cVar15.invoke(discoveryFacetsRowType, str115, list);
                                        break;
                                    default:
                                        discoveryFacetsRowType.getClass();
                                        str115.getClass();
                                        list.getClass();
                                        function114.invoke(discoveryFacetsRowType, str115);
                                        cVar15.invoke(discoveryFacetsRowType, str115, list);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU8);
                    }
                    kotlin.jvm.functions.c cVar15 = (kotlin.jvm.functions.c) objU8;
                    objU9 = i0Var.U();
                    if (objU9 == w0Var) {
                        objU9 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(17, h1Var);
                        i0Var.t0(objU9);
                    }
                    int i31111115 = i25 << 3;
                    f(kVar3, function113, cVar15, function3, tVar14, (Function1) objU9, f6, fFloatValue2, f110, function6, fVar3, z13, function7, aVar3, i0Var, (i5 & 7168) | 196608 | ((i5 << 3) & i27) | ((i5 << 6) & 1879048192), ((i5 >> 24) & 126) | (i31111115 & 896) | (i31111115 & 7168));
                    z22 = false;
                    i0Var.s(false);
                }
                i0Var.s(z22);
                i0Var.s(true);
                qVar3 = qVar10;
                str2 = str114;
                pair2 = pair3;
                f3 = f6;
                function5 = function6;
                fVar2 = fVar3;
                z4 = z13;
                function1 = function7;
                aVar2 = aVar3;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                f3 = f2;
                function5 = function4;
                fVar2 = fVar;
                z4 = z2;
                str2 = str;
                function1 = function0;
                aVar2 = aVar;
                qVar3 = qVar2;
                pair2 = pair;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.i
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i2 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i3);
                        q.e(lVar, function2, cVar, function3, qVar3, f3, z, function5, fVar2, z4, str2, function1, aVar2, pair2, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i21 |= 3072;
        i23 = i22;
        if ((i5 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (i0Var2.Z(i5 & 1, z3)) {
            if (i29 != 0) {
                qVar2 = androidx.compose.ui.n.b;
            }
            if (i6 != 0) {
                f4 = 1.0f;
            } else {
                f4 = f2;
            }
            if (i8 != 0) {
                function6 = null;
            } else {
                function6 = function4;
            }
            if (i10 != 0) {
                fVar3 = null;
            } else {
                fVar3 = fVar;
            }
            if (i12 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            if (i14 != 0) {
                str3 = null;
            } else {
                str3 = str;
            }
            w0Var = androidx.compose.runtime.l.f6605a;
            if (i17 != 0) {
                objU10 = i0Var2.U();
                if (objU10 == w0Var) {
                    objU10 = new defpackage.h(23);
                    i0Var2.t0(objU10);
                }
                function7 = (Function0) objU10;
            } else {
                f4 = f4;
                function7 = function0;
            }
            if (i20 != 0) {
                aVar3 = null;
            } else {
                aVar3 = aVar;
            }
            if (i23 != 0) {
                pair3 = null;
            } else {
                pair3 = pair;
            }
            objU = i0Var2.U();
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(null);
                i0Var2.t0(objU);
            }
            h1Var = (h1) objU;
            i24 = i5 & 14;
            i25 = i21;
            if (i24 == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean z21117 = z6;
            i26 = i5 & 1879048192;
            if (i26 == 536870912) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = z21117 | z7;
            objU2 = i0Var2.U();
            if (z8) {
                objU2 = new androidx.compose.foundation.l(lVar, z5, h1Var, 8);
                i0Var2.t0(objU2);
            } else {
                objU2 = new androidx.compose.foundation.l(lVar, z5, h1Var, 8);
                i0Var2.t0(objU2);
            }
            function8 = (Function2) objU2;
            if (kVar3 != null) {
                p0Var = kVar3.f70687e;
            } else {
                p0Var = null;
            }
            if (i26 == 536870912) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z21118 = z9;
            if ((i25 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z21119 = z21118 | z10;
            if (i24 == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = z11 | z21119;
            objU3 = i0Var2.U();
            if (z12) {
                boolean z211110 = z5;
                String str115 = str3;
                objU3 = new DiscoveryFacetsRendererKt$DiscoveryFacetsBar$2$1(z211110, str115, lVar, h1Var, null);
                z13 = z211110;
                str4 = str115;
                i0Var2.t0(objU3);
            } else {
                boolean z211111 = z5;
                String str116 = str3;
                objU3 = new DiscoveryFacetsRendererKt$DiscoveryFacetsBar$2$1(z211111, str116, lVar, h1Var, null);
                z13 = z211111;
                str4 = str116;
                i0Var2.t0(objU3);
            }
            androidx.compose.runtime.j.i(str4, p0Var, (Function2) objU3, i0Var2);
            androidx.compose.ui.q qVarE8 = n2.e(qVar2, 1.0f);
            androidx.compose.foundation.layout.a0 a0VarA8 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            androidx.compose.ui.q qVar11 = qVar2;
            int iHashCode8 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM8 = i0Var2.m();
            androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var2, qVarE8);
            androidx.compose.ui.node.g.N0.getClass();
            String str117 = str4;
            function9 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function9);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA8, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM8, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode8), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD8, androidx.compose.ui.node.f.f7794d);
            if (kVar2 != null) {
                kVar = null;
            } else {
                kVar = null;
            }
            if (kVar == null) {
                i0Var2.j0(1041985422);
                i0Var2.s(false);
                f6 = f4;
                i0Var = i0Var2;
                i27 = 3670016;
            } else {
                i0Var2.j0(1041985423);
                i0Var2.g0(126821258, kVar.f70684a);
                t tVar15 = (t) h1Var.getValue();
                if (pair3 != null) {
                    fFloatValue = ((Number) pair3.f87263a).floatValue();
                } else if (z) {
                    fFloatValue = 4.0f;
                } else {
                    fFloatValue = kVar.f70685c.f70682a;
                }
                float f111 = fFloatValue;
                if (pair3 != null) {
                    f5 = (Float) pair3.b;
                } else {
                    f5 = null;
                }
                boolean zG119 = i0Var2.g(function8);
                if ((i5 & 112) == 32) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = zG119 | z14;
                objU4 = i0Var2.U();
                if (z15) {
                    final int i31111116 = 0;
                    objU4 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i31111117 = i31111116;
                            Function2 function114 = function2;
                            Function2 function115 = function8;
                            DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                            String str118 = (String) obj2;
                            switch (i31111117) {
                                case 0:
                                    discoveryFacetsRowType.getClass();
                                    str118.getClass();
                                    function115.invoke(discoveryFacetsRowType, str118);
                                    function114.invoke(discoveryFacetsRowType, str118);
                                    break;
                                default:
                                    discoveryFacetsRowType.getClass();
                                    str118.getClass();
                                    function115.invoke(discoveryFacetsRowType, str118);
                                    function114.invoke(discoveryFacetsRowType, str118);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var2.t0(objU4);
                } else {
                    final int i31111117 = 0;
                    objU4 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i31111118 = i31111117;
                            Function2 function114 = function2;
                            Function2 function115 = function8;
                            DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                            String str118 = (String) obj2;
                            switch (i31111118) {
                                case 0:
                                    discoveryFacetsRowType.getClass();
                                    str118.getClass();
                                    function115.invoke(discoveryFacetsRowType, str118);
                                    function114.invoke(discoveryFacetsRowType, str118);
                                    break;
                                default:
                                    discoveryFacetsRowType.getClass();
                                    str118.getClass();
                                    function115.invoke(discoveryFacetsRowType, str118);
                                    function114.invoke(discoveryFacetsRowType, str118);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var2.t0(objU4);
                }
                Function2 function114 = (Function2) objU4;
                boolean zG1110 = i0Var2.g(function8);
                i27 = 3670016;
                if ((i5 & 896) == 256) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                z17 = z16 | zG1110;
                objU5 = i0Var2.U();
                if (z17) {
                    final int i31111118 = 0;
                    objU5 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            int i31111119 = i31111118;
                            kotlin.jvm.functions.c cVar16 = cVar;
                            Function2 function115 = function8;
                            DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                            String str118 = (String) obj2;
                            List list = (List) obj3;
                            switch (i31111119) {
                                case 0:
                                    discoveryFacetsRowType.getClass();
                                    str118.getClass();
                                    list.getClass();
                                    function115.invoke(discoveryFacetsRowType, str118);
                                    cVar16.invoke(discoveryFacetsRowType, str118, list);
                                    break;
                                default:
                                    discoveryFacetsRowType.getClass();
                                    str118.getClass();
                                    list.getClass();
                                    function115.invoke(discoveryFacetsRowType, str118);
                                    cVar16.invoke(discoveryFacetsRowType, str118, list);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var2.t0(objU5);
                } else {
                    final int i31111119 = 0;
                    objU5 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            int i311111110 = i31111119;
                            kotlin.jvm.functions.c cVar16 = cVar;
                            Function2 function115 = function8;
                            DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                            String str118 = (String) obj2;
                            List list = (List) obj3;
                            switch (i311111110) {
                                case 0:
                                    discoveryFacetsRowType.getClass();
                                    str118.getClass();
                                    list.getClass();
                                    function115.invoke(discoveryFacetsRowType, str118);
                                    cVar16.invoke(discoveryFacetsRowType, str118, list);
                                    break;
                                default:
                                    discoveryFacetsRowType.getClass();
                                    str118.getClass();
                                    list.getClass();
                                    function115.invoke(discoveryFacetsRowType, str118);
                                    cVar16.invoke(discoveryFacetsRowType, str118, list);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var2.t0(objU5);
                }
                kotlin.jvm.functions.c cVar16 = (kotlin.jvm.functions.c) objU5;
                objU6 = i0Var2.U();
                if (objU6 == w0Var) {
                    objU6 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(16, h1Var);
                    i0Var2.t0(objU6);
                }
                int i311111110 = i25 << 3;
                f6 = f4;
                f(kVar, function114, cVar16, function3, tVar15, (Function1) objU6, f6, f111, f5, function6, fVar3, z13, function7, aVar3, i0Var2, (i5 & 7168) | 196608 | ((i5 << 3) & 3670016) | ((i5 << 6) & 1879048192), ((i5 >> 24) & 126) | (i311111110 & 896) | (i311111110 & 7168));
                i0Var = i0Var2;
                i0Var.s(false);
                i0Var.s(false);
            }
            if (kVar3 != null) {
                kVar3 = null;
            } else {
                kVar3 = null;
            }
            if (kVar3 == null) {
                i0Var.j0(1043808563);
                z22 = false;
            } else {
                i0Var.j0(1043808564);
                i0Var.g0(1757169436, kVar3.f70684a);
                t tVar16 = (t) h1Var.getValue();
                if (pair3 != null) {
                    fFloatValue2 = ((Number) pair3.f87263a).floatValue();
                } else {
                    fFloatValue2 = (z || kVar2 != null) ? kVar3.f70685c.f70682a : 4.0f;
                }
                Float f112 = pair3 != null ? (Float) pair3.b : null;
                boolean zG1111 = i0Var.g(function8);
                if ((i5 & 112) == 32) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                z19 = zG1111 | z18;
                objU7 = i0Var.U();
                if (z19) {
                    final int i311111111 = 1;
                    objU7 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i311111112 = i311111111;
                            Function2 function115 = function2;
                            Function2 function116 = function8;
                            DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                            String str118 = (String) obj2;
                            switch (i311111112) {
                                case 0:
                                    discoveryFacetsRowType.getClass();
                                    str118.getClass();
                                    function116.invoke(discoveryFacetsRowType, str118);
                                    function115.invoke(discoveryFacetsRowType, str118);
                                    break;
                                default:
                                    discoveryFacetsRowType.getClass();
                                    str118.getClass();
                                    function116.invoke(discoveryFacetsRowType, str118);
                                    function115.invoke(discoveryFacetsRowType, str118);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU7);
                } else {
                    final int i311111112 = 1;
                    objU7 = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i311111113 = i311111112;
                            Function2 function115 = function2;
                            Function2 function116 = function8;
                            DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                            String str118 = (String) obj2;
                            switch (i311111113) {
                                case 0:
                                    discoveryFacetsRowType.getClass();
                                    str118.getClass();
                                    function116.invoke(discoveryFacetsRowType, str118);
                                    function115.invoke(discoveryFacetsRowType, str118);
                                    break;
                                default:
                                    discoveryFacetsRowType.getClass();
                                    str118.getClass();
                                    function116.invoke(discoveryFacetsRowType, str118);
                                    function115.invoke(discoveryFacetsRowType, str118);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU7);
                }
                Function2 function115 = (Function2) objU7;
                boolean zG1112 = i0Var.g(function8);
                if ((i5 & 896) == 256) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                z21 = zG1112 | z20;
                objU8 = i0Var.U();
                if (z21) {
                    final int i311111113 = 1;
                    objU8 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            int i311111114 = i311111113;
                            kotlin.jvm.functions.c cVar17 = cVar;
                            Function2 function116 = function8;
                            DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                            String str118 = (String) obj2;
                            List list = (List) obj3;
                            switch (i311111114) {
                                case 0:
                                    discoveryFacetsRowType.getClass();
                                    str118.getClass();
                                    list.getClass();
                                    function116.invoke(discoveryFacetsRowType, str118);
                                    cVar17.invoke(discoveryFacetsRowType, str118, list);
                                    break;
                                default:
                                    discoveryFacetsRowType.getClass();
                                    str118.getClass();
                                    list.getClass();
                                    function116.invoke(discoveryFacetsRowType, str118);
                                    cVar17.invoke(discoveryFacetsRowType, str118, list);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU8);
                } else {
                    final int i311111114 = 1;
                    objU8 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.facets.compose.h
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            int i311111115 = i311111114;
                            kotlin.jvm.functions.c cVar17 = cVar;
                            Function2 function116 = function8;
                            DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                            String str118 = (String) obj2;
                            List list = (List) obj3;
                            switch (i311111115) {
                                case 0:
                                    discoveryFacetsRowType.getClass();
                                    str118.getClass();
                                    list.getClass();
                                    function116.invoke(discoveryFacetsRowType, str118);
                                    cVar17.invoke(discoveryFacetsRowType, str118, list);
                                    break;
                                default:
                                    discoveryFacetsRowType.getClass();
                                    str118.getClass();
                                    list.getClass();
                                    function116.invoke(discoveryFacetsRowType, str118);
                                    cVar17.invoke(discoveryFacetsRowType, str118, list);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU8);
                }
                kotlin.jvm.functions.c cVar17 = (kotlin.jvm.functions.c) objU8;
                objU9 = i0Var.U();
                if (objU9 == w0Var) {
                    objU9 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(17, h1Var);
                    i0Var.t0(objU9);
                }
                int i311111115 = i25 << 3;
                f(kVar3, function115, cVar17, function3, tVar16, (Function1) objU9, f6, fFloatValue2, f112, function6, fVar3, z13, function7, aVar3, i0Var, (i5 & 7168) | 196608 | ((i5 << 3) & i27) | ((i5 << 6) & 1879048192), ((i5 >> 24) & 126) | (i311111115 & 896) | (i311111115 & 7168));
                z22 = false;
                i0Var.s(false);
            }
            i0Var.s(z22);
            i0Var.s(true);
            qVar3 = qVar11;
            str2 = str117;
            pair2 = pair3;
            f3 = f6;
            function5 = function6;
            fVar2 = fVar3;
            z4 = z13;
            function1 = function7;
            aVar2 = aVar3;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            f3 = f2;
            function5 = function4;
            fVar2 = fVar;
            z4 = z2;
            str2 = str;
            function1 = function0;
            aVar2 = aVar;
            qVar3 = qVar2;
            pair2 = pair;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i3);
                    q.e(lVar, function2, cVar, function3, qVar3, f3, z, function5, fVar2, z4, str2, function1, aVar2, pair2, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r24v1 */
    /* JADX WARN: Type inference failed for: r24v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r24v7 */
    /* JADX WARN: Type inference failed for: r25v3, types: [androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v7, types: [int] */
    /* JADX WARN: Type inference failed for: r6v1, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static final void f(final in.swiggy.android.widget.discovery.facets.compose.kit.k kVar, final Function2 function2, final kotlin.jvm.functions.c cVar, final Function2 function3, final t tVar, final Function1 function1, final float f2, final float f3, final Float f4, final Function2 function4, final kotlin.jvm.functions.f fVar, final boolean z, final Function0 function0, final in.swiggy.android.dls.imageloading.a aVar, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        int i5;
        ?? r6;
        ?? r9;
        w0 w0Var;
        h1 h1Var;
        in.swiggy.android.widget.discovery.facets.compose.kit.j jVar;
        float f5;
        in.swiggy.android.widget.discovery.facets.compose.kit.i iVar;
        androidx.compose.ui.q qVarO;
        ?? r11;
        List list = kVar.b;
        ?? r7 = (i0) mVar;
        r7.l0(-881319103);
        if ((i2 & 6) == 0) {
            i4 = (r7.g(kVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= r7.i(function2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= r7.i(cVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= r7.i(function3) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= r7.i(tVar) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= r7.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= r7.d(f2) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= r7.d(f3) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= r7.g(f4) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= r7.i(function4) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (r7.i(fVar) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= r7.h(z) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= r7.i(function0) ? 256 : 128;
        }
        int i6 = i4;
        if ((i3 & 3072) == 0) {
            i5 |= (i3 & 4096) == 0 ? r7.g(aVar) : r7.i(aVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i7 = i5;
        if (r7.Z(i6 & 1, ((i6 & 306783379) == 306783378 && (i7 & 1171) == 1170) ? false : true)) {
            final float fC = kotlin.ranges.r.c(f2, 0.9f, 1.0f);
            Object objU = r7.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            Object obj = objU;
            if (objU == w0Var2) {
                h1 h1VarP = androidx.compose.runtime.t.p(Boolean.FALSE);
                r7.t0(h1VarP);
                obj = h1VarP;
            }
            h1 h1Var2 = (h1) obj;
            Unit unit = Unit.f87273a;
            Object objU2 = r7.U();
            y2 y2VarCollectAsStateWithLifecycle = null;
            Object obj2 = objU2;
            if (objU2 == w0Var2) {
                DiscoveryFacetsRendererKt$DiscoveryFacetsRow$1$1 discoveryFacetsRendererKt$DiscoveryFacetsRow$1$1 = new DiscoveryFacetsRendererKt$DiscoveryFacetsRow$1$1(h1Var2, null);
                r7.t0(discoveryFacetsRendererKt$DiscoveryFacetsRow$1$1);
                obj2 = discoveryFacetsRendererKt$DiscoveryFacetsRow$1$1;
            }
            androidx.compose.runtime.j.g(r7, unit, (Function2) obj2);
            p0 p0Var = kVar.f70687e;
            in.swiggy.android.widget.discovery.facets.compose.kit.j jVar2 = kVar.f70685c;
            if (p0Var == null) {
                r7.j0(-240686269);
                r7.s(false);
                r9 = 0;
                w0Var = w0Var2;
                h1Var = h1Var2;
                jVar = jVar2;
                f5 = 1.0f;
            } else {
                r7.j0(-839048066);
                r9 = 0;
                w0Var = w0Var2;
                h1Var = h1Var2;
                jVar = jVar2;
                f5 = 1.0f;
                y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(p0Var, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, (androidx.compose.runtime.m) r7, 0, 7);
                r7.s(false);
            }
            if (y2VarCollectAsStateWithLifecycle == null || (iVar = (in.swiggy.android.widget.discovery.facets.compose.kit.i) y2VarCollectAsStateWithLifecycle.getValue()) == null) {
                iVar = new in.swiggy.android.widget.discovery.facets.compose.kit.i();
            }
            int iS = s(iVar, list);
            int i8 = iVar.f70680a;
            ?? r5 = i8;
            if (i8 < 0) {
                r5 = r9;
            }
            final d0 d0VarA = g0.a(iS, r5, r7, r9);
            DiscoveryFacetsRowType discoveryFacetsRowType = kVar.f70684a;
            int size = list.size();
            p0 p0Var2 = kVar.f70687e;
            h(discoveryFacetsRowType, size, d0VarA, iVar, p0Var2, kVar.b, tVar, function1, p0Var2 != null ? 1 : r9, z, function0, function3, r7, ((i6 << 6) & 33030144) | ((r23 << 24) & 1879048192), ((r23 >> 6) & 14) | ((i6 >> 6) & 112));
            Float f6 = kVar.f70689g;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, f5);
            if (f6 != null) {
                r7.j0(-239540570);
                r7.s(r9);
                qVarO = n2.i(f6.floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4 != null ? f4.floatValue() : jVar.f70683c, 5));
            } else {
                r7.j0(-239160231);
                qVarO = androidx.compose.foundation.layout.k.o(n2.i(kotlin.jvm.internal.m.j(r7, in.swiggy.android.dls.h.filter_chip_height), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4 != null ? f4.floatValue() : jVar.f70683c, 5);
                r7.s(r9);
            }
            androidx.compose.ui.q qVarThen = qVarE.then(qVarO);
            jVar.getClass();
            c2 c2VarC = androidx.compose.foundation.layout.k.c(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jVar.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(kVar.f70686d, true, new c0((boolean) r9));
            androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6888k;
            int i9 = (((((((((((i6 & 14) == 4 ? 1 : r9) | ((i6 & 1879048192) == 536870912 ? 1 : r9)) | ((i6 & 112) == 32 ? 1 : r9)) == true ? 1 : 0) | ((i6 & 896) == 256 ? 1 : r9)) | (r7.d(r21) ? 1 : 0)) == true ? 1 : 0) | (((r23 & 7168) == 2048 || ((i7 & 4096) != 0 && r7.i(aVar))) ? 1 : r9)) | ((r23 & 112) == 32 ? 1 : r9)) == true ? 1 : 0) | ((r23 & 14) != 4 ? r9 : 1) | (r7.g(d0VarA) ? 1 : 0);
            Object objU3 = r7.U();
            if (i9 != 0 || objU3 == w0Var) {
                ?? r12 = r7;
                final h1 h1Var3 = h1Var;
                Function1 function5 = new Function1() { // from class: in.swiggy.android.widget.discovery.facets.compose.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj3;
                        lVar.getClass();
                        in.swiggy.android.widget.discovery.facets.compose.kit.k kVar2 = kVar;
                        List list2 = kVar2.b;
                        lVar.n(list2.size(), new s0(24, new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(2), list2), new in.swiggy.address.ui.editaddressV2.j(list2, 15), new androidx.compose.runtime.internal.f(new n(list2, function4, kVar2, z, fVar, d0VarA, h1Var3, function2, cVar, fC, aVar), true, 802480018));
                        return Unit.f87273a;
                    }
                };
                r12.t0(function5);
                objU3 = function5;
                r11 = r12;
            } else {
                r11 = r7;
            }
            ?? r25 = r11;
            androidx.compose.foundation.lazy.s.c(qVarThen, d0VarA, c2VarC, hVar, fVar2, null, false, null, (Function1) objU3, r25, 196608, 456);
            r6 = r25;
        } else {
            r7.c0();
            r6 = r7;
        }
        y1 y1VarW = r6.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.discovery.facets.compose.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i3);
                    q.f(kVar, function2, cVar, function3, tVar, function1, f2, f3, f4, function4, fVar, z, function0, aVar, (androidx.compose.runtime.m) obj3, iT, iT2);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x031e  */
    public static final void g(in.swiggy.android.widget.discovery.facets.compose.kit.b bVar, Function0 function0, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function0 function1;
        long jD;
        boolean z;
        long jA;
        long jM1;
        boolean z2;
        TextColor textColor;
        String str;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-431468631);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(bVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function1 = function0;
            i3 |= i0Var.i(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(8.0f);
            String str2 = bVar.f70641a;
            boolean z3 = bVar.f70645f;
            in.swiggy.android.widget.discovery.facets.compose.kit.e eVar = bVar.r;
            boolean zG = i0Var.g(str2);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var.t0(objU);
            }
            androidx.compose.animation.core.b bVar2 = (androidx.compose.animation.core.b) objU;
            boolean z4 = eVar.f70668j;
            String str3 = eVar.f70665g;
            String str4 = eVar.f70664f;
            boolean z5 = (!z4 || (str = eVar.f70663e) == null || StringsKt.T(str) || str4 == null || StringsKt.T(str4) || str3 == null || StringsKt.T(str3) || z3) ? false : true;
            String str5 = bVar.f70641a;
            Boolean boolValueOf = Boolean.valueOf(z5);
            boolean zH = i0Var.h(z5) | i0Var.i(bVar2);
            Object objU2 = i0Var.U();
            if (zH || objU2 == w0Var) {
                objU2 = new DiscoveryFacetsRendererKt$DiscoveryVisualInlineChip$1$1(bVar2, null, z5);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.i(str5, boolValueOf, (Function2) objU2, i0Var);
            androidx.compose.ui.graphics.a0 a0VarV = v(str4);
            if (a0VarV == null) {
                i0Var.j0(1970508496);
                i0Var.j0(468356887);
                jD = com.airbnb.lottie.compose.a.D(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                i0Var.j0(1970506202);
                i0Var.s(false);
                jD = a0VarV.f7017a;
            }
            androidx.compose.ui.graphics.a0 a0VarV2 = v(str3);
            long j2 = a0VarV2 != null ? a0VarV2.f7017a : jD;
            if (z3) {
                i0Var.j0(956363276);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                z = false;
                i0Var.s(false);
                jA = wVar.X();
                i0Var.s(false);
            } else {
                z = false;
                i0Var.j0(956414085);
                i0Var.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            }
            long j3 = jA;
            if (z3) {
                i0Var.j0(956507023);
                i0Var.j0(468356887);
                jM1 = com.airbnb.lottie.compose.a.D(i0Var, z, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), z);
            } else {
                i0Var.j0(956554856);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(z);
                jM1 = wVar2.m1();
                i0Var.s(z);
            }
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.p.k(androidx.compose.ui.draw.n.a(androidx.compose.foundation.p.f(androidx.compose.foundation.p.d(n2.g(androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.f(androidx.compose.ui.draw.n.e(androidx.compose.foundation.layout.k.k(qVar, 4.0f), ((Number) bVar2.d()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 4.0f : 0.0f, fVarB, false, androidx.compose.ui.graphics.a0.c(((Number) bVar2.d()).floatValue(), j2, 14), androidx.compose.ui.graphics.a0.c(((Number) bVar2.d()).floatValue(), j2, 14), 4), 2.0f, androidx.compose.ui.graphics.a0.c(((Number) bVar2.d()).floatValue(), jD, 14), fVarB), 2.0f), 32.0f), j3, fVarB), 1.0f, jM1, fVarB), fVarB), false, null, null, null, function1, 15));
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function7);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function7);
            d(eVar, z3, true, i0Var, 384);
            if (r(eVar)) {
                x0.t(i0Var, -401880593, nVar, 6.0f, i0Var);
                z2 = false;
            } else {
                z2 = false;
                i0Var.j0(394234671);
            }
            i0Var.s(z2);
            String str6 = bVar.b;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
            if (z3) {
                textColor = eVar.f70670l;
                if (textColor == null) {
                    textColor = TextColor.COLOR_PRIMARY;
                }
            } else {
                textColor = eVar.f70671m;
                if (textColor == null) {
                    textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                }
            }
            boolean z6 = z2;
            x.g(str6, textStyleV2, textColor, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597488, 0, 8104);
            i0Var = i0Var;
            if (z3) {
                switch (p.f70722a[bVar.f70649j.ordinal()]) {
                    case 1:
                    case 2:
                    case 4:
                    case 5:
                    case 6:
                        i0Var.j0(394234671);
                        break;
                    case 3:
                    case 7:
                    case 8:
                        x0.t(i0Var, 427195297, nVar, 6.0f, i0Var);
                        androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_close_12dp, i0Var, z6 ? 1 : 0);
                        i0Var.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var.s(z6);
                        k1.b(cVarA0, null, n2.o(nVar, 12.0f), wVar3.I(), i0Var, 440, 0);
                        break;
                    default:
                        androidx.work.impl.model.p.j();
                        return;
                }
            } else {
                i0Var.j0(394234671);
            }
            i0Var.s(z6);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je(bVar, function0, qVar, i2, 19);
        }
    }

    /* JADX WARN: Code duplicated, block: B:195:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:197:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:199:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:200:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:204:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:211:0x0411  */
    public static final void h(DiscoveryFacetsRowType discoveryFacetsRowType, int i2, d0 d0Var, in.swiggy.android.widget.discovery.facets.compose.kit.i iVar, p0 p0Var, List list, t tVar, Function1 function1, boolean z, boolean z2, Function0 function0, Function2 function2, androidx.compose.runtime.m mVar, int i3, int i4) {
        int i5;
        int i6;
        Function1 function3;
        int i7;
        DiscoveryFacetsRowType discoveryFacetsRowType2;
        t tVar2;
        p0 p0Var2;
        i0 i0Var;
        h1 h1Var;
        w0 w0Var;
        d0 d0Var2;
        s sVar;
        Object[] objArr;
        s sVar2;
        p0 p0Var3;
        List list2;
        h1 h1Var2;
        w0 w0Var2;
        w0 w0Var3;
        Boolean bool;
        int i8;
        i0 i0Var2;
        h1 h1Var3;
        Object discoveryFacetsRendererKt$SyncHorizontalScrollState$4$1;
        boolean z3;
        boolean z4;
        h1 h1Var4;
        h1 h1Var5;
        boolean zG;
        Object discoveryFacetsRendererKt$SyncHorizontalScrollState$5$1;
        d0 d0Var3 = d0Var;
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(1650480618);
        if ((i3 & 6) == 0) {
            i5 = (i0Var3.e(discoveryFacetsRowType.ordinal()) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 = i2;
            i5 |= i0Var3.e(i6) ? 32 : 16;
        } else {
            i6 = i2;
        }
        if ((i3 & 384) == 0) {
            i5 |= i0Var3.g(d0Var3) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= i0Var3.g(iVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= i0Var3.i(p0Var) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i5 |= i0Var3.i(list) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i3) == 0) {
            i5 |= i0Var3.i(tVar) ? 1048576 : 524288;
        }
        if ((12582912 & i3) == 0) {
            function3 = function1;
            i5 |= i0Var3.i(function3) ? 8388608 : 4194304;
        } else {
            function3 = function1;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= i0Var3.h(z) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i5 |= i0Var3.h(z2) ? 536870912 : 268435456;
        }
        if ((i4 & 6) == 0) {
            i7 = i4 | (i0Var3.i(function0) ? 4 : 2);
        } else {
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= i0Var3.i(function2) ? 32 : 16;
        }
        if (!i0Var3.Z(i5 & 1, ((306783379 & i5) == 306783378 && (i7 & 19) == 18) ? false : true)) {
            discoveryFacetsRowType2 = discoveryFacetsRowType;
            tVar2 = tVar;
            p0Var2 = p0Var;
            i0 i0Var4 = i0Var3;
            i0Var4.c0();
            i0Var = i0Var4;
        } else {
            if (!z) {
                y1 y1VarW = i0Var3.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new c(discoveryFacetsRowType, i6, d0Var3, iVar, p0Var, list, tVar, function3, z, z2, function0, function2, i3, i4, 0);
                    return;
                }
                return;
            }
            DiscoveryFacetsRowType discoveryFacetsRowType3 = discoveryFacetsRowType;
            tVar2 = tVar;
            h1 h1VarW = androidx.compose.runtime.t.w(function2, i0Var3);
            int iS = s(iVar, list);
            int i9 = iVar.f70680a;
            if (i9 < 0) {
                i9 = 0;
            }
            in.swiggy.android.widget.discovery.facets.compose.kit.b bVar = (in.swiggy.android.widget.discovery.facets.compose.kit.b) CollectionsKt.W(iS, list);
            in.swiggy.android.widget.discovery.facets.compose.kit.i iVar2 = new in.swiggy.android.widget.discovery.facets.compose.kit.i(i9, iS, bVar != null ? bVar.f70641a : null);
            h1 h1VarW2 = androidx.compose.runtime.t.w(iVar2, i0Var3);
            h1 h1VarW3 = androidx.compose.runtime.t.w(list, i0Var3);
            h1 h1VarW4 = androidx.compose.runtime.t.w(function0, i0Var3);
            boolean z5 = !z2 || ((Boolean) function0.invoke()).booleanValue();
            boolean z6 = z2 && tVar2 != null && tVar2.f70726a == discoveryFacetsRowType3 && tVar2.f70728d != p0Var;
            h1 h1VarW5 = androidx.compose.runtime.t.w(Boolean.valueOf(z6), i0Var3);
            h1 h1VarW6 = androidx.compose.runtime.t.w(p0Var, i0Var3);
            h1 h1VarW7 = androidx.compose.runtime.t.w(tVar2, i0Var3);
            int i10 = i5 & 896;
            int i11 = i5;
            boolean z7 = i10 == 256;
            Object objU = i0Var3.U();
            w0 w0Var4 = androidx.compose.runtime.l.f6605a;
            Object obj = objU;
            if (z7 || objU == w0Var4) {
                s sVar3 = new s();
                sVar3.f70725c = p0Var;
                i0Var3.t0(sVar3);
                obj = sVar3;
            }
            s sVar4 = (s) obj;
            boolean zG2 = i0Var3.g(h1VarW5) | i0Var3.i(sVar4) | (i10 == 256) | i0Var3.g(h1VarW);
            int i12 = i11 & 14;
            boolean zG3 = zG2 | (i12 == 4) | i0Var3.g(h1VarW3);
            Object objU2 = i0Var3.U();
            if (zG3 || objU2 == w0Var4) {
                h1Var = h1VarW5;
                w0Var = w0Var4;
                d0Var2 = d0Var;
                objU2 = new androidx.compose.material.z(sVar4, d0Var2, discoveryFacetsRowType3, h1Var, h1VarW, h1VarW3, 5);
                sVar = sVar4;
                discoveryFacetsRowType3 = discoveryFacetsRowType3;
                h1VarW3 = h1VarW3;
                i0Var3.t0(objU2);
            } else {
                h1Var = h1VarW5;
                sVar = sVar4;
                d0Var2 = d0Var;
                w0Var = w0Var4;
            }
            androidx.compose.runtime.j.d(d0Var2, discoveryFacetsRowType3, (Function1) objU2, i0Var3);
            Object[] objArr2 = {d0Var2, Integer.valueOf(i2), iVar2, p0Var, Boolean.valueOf(z6)};
            int i13 = i11 & 112;
            boolean z8 = z6;
            boolean zH = (i13 == 32) | i0Var3.h(z6) | i0Var3.i(sVar) | i0Var3.i(p0Var) | i0Var3.g(h1VarW) | (i12 == 4) | (i10 == 256) | i0Var3.i(list) | i0Var3.g(iVar2);
            Object objU3 = i0Var3.U();
            if (zH || objU3 == w0Var) {
                objArr = objArr2;
                s sVar5 = sVar;
                objU3 = new DiscoveryFacetsRendererKt$SyncHorizontalScrollState$3$1(i2, z8, sVar5, p0Var, discoveryFacetsRowType3, d0Var2, list, iVar2, h1VarW, null);
                sVar2 = sVar5;
                p0Var3 = p0Var;
                list2 = list;
                h1Var2 = h1VarW;
                i0Var3.t0(objU3);
            } else {
                h1Var2 = h1VarW;
                p0Var3 = p0Var;
                objArr = objArr2;
                sVar2 = sVar;
                list2 = list;
            }
            androidx.compose.runtime.j.j(objArr, (Function2) objU3, i0Var3);
            Boolean boolValueOf = Boolean.valueOf(z5);
            boolean z9 = z5;
            boolean zI = i0Var3.i(tVar2) | (i12 == 4) | i0Var3.i(p0Var3) | i0Var3.h(z9) | ((i11 & 1879048192) == 536870912) | i0Var3.g(h1VarW4) | i0Var3.g(r22) | i0Var3.g(h1VarW7) | i0Var3.i(sVar2) | i0Var3.g(h1Var2) | (i10 == 256) | i0Var3.i(list2) | ((i11 & 29360128) == 8388608) | (i13 == 32);
            Object objU4 = i0Var3.U();
            if (zI) {
                w0Var2 = w0Var;
            } else {
                w0Var2 = w0Var;
                if (objU4 != w0Var2) {
                    bool = boolValueOf;
                    w0Var3 = w0Var2;
                    discoveryFacetsRendererKt$SyncHorizontalScrollState$4$1 = objU4;
                    i0Var2 = i0Var3;
                    i8 = i12;
                    p0Var2 = p0Var3;
                    h1Var3 = h1Var2;
                }
                androidx.compose.runtime.j.h(p0Var2, tVar2, bool, (Function2) discoveryFacetsRendererKt$SyncHorizontalScrollState$4$1, i0Var2);
                Integer numValueOf = Integer.valueOf(i2);
                if (i13 == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i10 == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                h1Var4 = h1VarW3;
                h1Var5 = h1Var;
                zG = z3 | z4 | i0Var2.g(h1Var4) | i0Var2.g(h1Var5) | i0Var2.i(sVar2) | i0Var2.g(h1VarW2) | i0Var2.g(h1Var3) | (i8 == 4);
                Object objU5 = i0Var2.U();
                if (!zG || objU5 == w0Var3) {
                    d0Var3 = d0Var;
                    discoveryFacetsRendererKt$SyncHorizontalScrollState$5$1 = new DiscoveryFacetsRendererKt$SyncHorizontalScrollState$5$1(i2, d0Var3, h1Var4, sVar2, discoveryFacetsRowType, h1Var5, h1VarW2, h1Var3, null);
                    discoveryFacetsRowType2 = discoveryFacetsRowType;
                    i0Var2.t0(discoveryFacetsRendererKt$SyncHorizontalScrollState$5$1);
                } else {
                    discoveryFacetsRowType2 = discoveryFacetsRowType;
                    discoveryFacetsRendererKt$SyncHorizontalScrollState$5$1 = objU5;
                    d0Var3 = d0Var;
                }
                androidx.compose.runtime.j.h(d0Var3, numValueOf, discoveryFacetsRowType2, (Function2) discoveryFacetsRendererKt$SyncHorizontalScrollState$5$1, i0Var2);
                i0Var = i0Var2;
            }
            w0Var3 = w0Var2;
            p0 p0Var4 = p0Var3;
            bool = boolValueOf;
            i8 = i12;
            s sVar6 = sVar2;
            h1 h1Var6 = h1Var2;
            discoveryFacetsRendererKt$SyncHorizontalScrollState$4$1 = new DiscoveryFacetsRendererKt$SyncHorizontalScrollState$4$1(tVar2, discoveryFacetsRowType, p0Var4, z9, z2, list2, i2, d0Var, function1, sVar6, h1VarW4, h1VarW6, h1VarW7, h1Var6, null);
            tVar2 = tVar2;
            sVar2 = sVar6;
            h1Var3 = h1Var6;
            i0 i0Var5 = i0Var3;
            p0Var2 = p0Var4;
            i0Var5.t0(discoveryFacetsRendererKt$SyncHorizontalScrollState$4$1);
            i0Var2 = i0Var5;
            androidx.compose.runtime.j.h(p0Var2, tVar2, bool, (Function2) discoveryFacetsRendererKt$SyncHorizontalScrollState$4$1, i0Var2);
            Integer numValueOf2 = Integer.valueOf(i2);
            if (i13 == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i10 == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            h1Var4 = h1VarW3;
            h1Var5 = h1Var;
            zG = z3 | z4 | i0Var2.g(h1Var4) | i0Var2.g(h1Var5) | i0Var2.i(sVar2) | i0Var2.g(h1VarW2) | i0Var2.g(h1Var3) | (i8 == 4);
            Object objU6 = i0Var2.U();
            if (zG) {
                d0Var3 = d0Var;
                discoveryFacetsRendererKt$SyncHorizontalScrollState$5$1 = new DiscoveryFacetsRendererKt$SyncHorizontalScrollState$5$1(i2, d0Var3, h1Var4, sVar2, discoveryFacetsRowType, h1Var5, h1VarW2, h1Var3, null);
                discoveryFacetsRowType2 = discoveryFacetsRowType;
                i0Var2.t0(discoveryFacetsRendererKt$SyncHorizontalScrollState$5$1);
            } else {
                d0Var3 = d0Var;
                discoveryFacetsRendererKt$SyncHorizontalScrollState$5$1 = new DiscoveryFacetsRendererKt$SyncHorizontalScrollState$5$1(i2, d0Var3, h1Var4, sVar2, discoveryFacetsRowType, h1Var5, h1VarW2, h1Var3, null);
                discoveryFacetsRowType2 = discoveryFacetsRowType;
                i0Var2.t0(discoveryFacetsRendererKt$SyncHorizontalScrollState$5$1);
            }
            androidx.compose.runtime.j.h(d0Var3, numValueOf2, discoveryFacetsRowType2, (Function2) discoveryFacetsRendererKt$SyncHorizontalScrollState$5$1, i0Var2);
            i0Var = i0Var2;
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new c(discoveryFacetsRowType2, i2, d0Var3, iVar, p0Var2, list, tVar2, function1, z, z2, function0, function2, i3, i4, 1);
        }
    }

    public static final Object i(d0 d0Var, ArrayList arrayList, kotlin.coroutines.d dVar) {
        Object objL = kotlinx.coroutines.flow.i.l(androidx.compose.runtime.t.y(new in.swiggy.android.accounts.components.ui.screen.q(d0Var, arrayList)), new DiscoveryFacetsRendererKt$awaitDiscoveryFacetLayout$3(2, null), dVar);
        return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0091, code lost:
    
        if (androidx.compose.foundation.gestures.d0.d(r7, r8, r9, r0) == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a3, code lost:
    
        if (androidx.compose.foundation.gestures.d0.d(r7, r8, r9, r0) == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a5, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object j(d0 d0Var, int i2, ContinuationImpl continuationImpl) {
        DiscoveryFacetsRendererKt$ensureItemVisible$1 discoveryFacetsRendererKt$ensureItemVisible$1;
        if (continuationImpl instanceof DiscoveryFacetsRendererKt$ensureItemVisible$1) {
            discoveryFacetsRendererKt$ensureItemVisible$1 = (DiscoveryFacetsRendererKt$ensureItemVisible$1) continuationImpl;
            int i3 = discoveryFacetsRendererKt$ensureItemVisible$1.b;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                discoveryFacetsRendererKt$ensureItemVisible$1.b = i3 - Integer.MIN_VALUE;
            } else {
                discoveryFacetsRendererKt$ensureItemVisible$1 = new DiscoveryFacetsRendererKt$ensureItemVisible$1(continuationImpl);
            }
        } else {
            discoveryFacetsRendererKt$ensureItemVisible$1 = new DiscoveryFacetsRendererKt$ensureItemVisible$1(continuationImpl);
        }
        Object obj = discoveryFacetsRendererKt$ensureItemVisible$1.f70537a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = discoveryFacetsRendererKt$ensureItemVisible$1.b;
        Object obj2 = null;
        if (i4 == 0) {
            kotlin.l.b(obj);
            for (Object obj3 : d0Var.i().f4270k) {
                if (((v) obj3).f4273a == i2) {
                    obj2 = obj3;
                    break;
                }
            }
            v vVar = (v) obj2;
            if (vVar == null) {
                return Boolean.FALSE;
            }
            int i5 = vVar.o - (d0Var.i().f4271l + (-d0Var.i().f4271l));
            int i6 = (vVar.o + vVar.p) - (d0Var.i().f4272m - d0Var.i().p);
            if (i5 < 0) {
                w1 w1VarI = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, androidx.compose.animation.core.a0.f2462a, 2);
                discoveryFacetsRendererKt$ensureItemVisible$1.b = 1;
            } else if (i6 > 0) {
                float f2 = i6;
                w1 w1VarI2 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, androidx.compose.animation.core.a0.f2462a, 2);
                discoveryFacetsRendererKt$ensureItemVisible$1.b = 2;
            }
        } else {
            if (i4 != 1 && i4 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Boolean.TRUE;
    }

    public static final in.swiggy.android.widget.discovery.facets.compose.kit.i k(d0 d0Var, List list) {
        int iA = d0Var.f3759e.a();
        int i2 = kotlin.collections.a0.i(list);
        if (i2 < 0) {
            i2 = 0;
        }
        int iD = kotlin.ranges.r.d(iA, 0, i2);
        int iB = d0Var.f3759e.b();
        int i3 = iB >= 0 ? iB : 0;
        in.swiggy.android.widget.discovery.facets.compose.kit.b bVar = (in.swiggy.android.widget.discovery.facets.compose.kit.b) CollectionsKt.W(iD, list);
        return new in.swiggy.android.widget.discovery.facets.compose.kit.i(i3, iD, bVar != null ? bVar.f70641a : null);
    }

    public static final String l(in.swiggy.android.widget.discovery.facets.compose.kit.b bVar) {
        DiscoveryFacetChipType discoveryFacetChipType = bVar.f70649j;
        String str = bVar.b;
        int i2 = p.f70722a[discoveryFacetChipType.ordinal()];
        return (i2 != 1 && i2 == 5 && StringsKt.T(str)) ? "Sort" : str;
    }

    public static final androidx.compose.ui.q m(androidx.compose.ui.q qVar, float f2) {
        return f2 == 1.0f ? qVar : androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (1.0f - f2) * 4.0f, 1, qVar);
    }

    public static final androidx.compose.ui.q n(androidx.compose.ui.q qVar, FilterUiSize filterUiSize, androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(1031110216);
        if (filterUiSize != FilterUiSize.Compact) {
            i0Var.s(false);
            return qVar;
        }
        i0Var.j0(-1240522655);
        float fV0 = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).v0(kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.dimen_8dp));
        i0Var.s(false);
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        Object obj = objU;
        if (objU == w0Var) {
            Paint paint = new Paint(1);
            paint.setColor(-1);
            paint.setShadowLayer(10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 520093696);
            i0Var.t0(paint);
            obj = paint;
        }
        Paint paint2 = (Paint) obj;
        Object objU2 = i0Var.U();
        if (objU2 == w0Var) {
            objU2 = new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(3);
            i0Var.t0(objU2);
        }
        androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVar, (Function1) objU2);
        boolean zD = i0Var.d(fV0) | i0Var.i(paint2);
        Object objU3 = i0Var.U();
        if (zD || objU3 == w0Var) {
            objU3 = new o1(fV0, paint2, 8);
            i0Var.t0(objU3);
        }
        androidx.compose.ui.q qVarA = androidx.compose.ui.draw.h.a(qVarH, (Function1) objU3);
        i0Var.s(false);
        return qVarA;
    }

    public static final String o(in.swiggy.android.widget.discovery.facets.compose.kit.b bVar) {
        Object next;
        Object next2;
        String str;
        Iterator it = bVar.n.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((in.swiggy.android.widget.discovery.facets.compose.kit.c) next).f70656e);
        in.swiggy.android.widget.discovery.facets.compose.kit.c cVar = (in.swiggy.android.widget.discovery.facets.compose.kit.c) next;
        if (cVar != null && (str = cVar.b) != null) {
            return str;
        }
        Iterator it2 = bVar.n.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!((in.swiggy.android.widget.discovery.facets.compose.kit.c) next2).f70654c);
        in.swiggy.android.widget.discovery.facets.compose.kit.c cVar2 = (in.swiggy.android.widget.discovery.facets.compose.kit.c) next2;
        String str2 = cVar2 != null ? cVar2.b : null;
        if (bVar.f70645f) {
            return null;
        }
        return str2;
    }

    public static final String p(in.swiggy.android.widget.discovery.facets.compose.kit.b bVar) {
        String str;
        Integer num = bVar.f70647h;
        String str2 = bVar.b;
        String strJ = null;
        if (num != null) {
            if (num.intValue() <= 0) {
                num = null;
            }
            if (num != null) {
                strJ = androidx.camera.camera2.internal.l.j(num.intValue(), " (", ")");
            }
        }
        if (strJ == null) {
            strJ = "";
        }
        int i2 = p.f70722a[bVar.f70649j.ordinal()];
        if (i2 != 1) {
            if (i2 == 5 && StringsKt.T(str2)) {
                str = "Sort";
                str2 = str;
            }
        } else if (StringsKt.T(str2)) {
            str = "Filter";
            str2 = str;
        }
        return androidx.camera.camera2.internal.l.o(str2, strJ);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:82:0x011a  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0140  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final in.swiggy.android.dls.compose.filterchip.dropdown.c q(in.swiggy.android.widget.discovery.facets.compose.kit.b bVar, in.swiggy.android.widget.instamart.item.kit.marker.c cVar) {
        int i2;
        in.swiggy.android.dls.compose.filterchip.dropdown.c cVar2;
        Object objValueOf;
        Object obj;
        Boolean boolValueOf;
        Object obj2;
        boolean z;
        boolean z2;
        List list;
        boolean z3;
        boolean z4 = cVar instanceof in.swiggy.android.dls.compose.filterchip.dropdown.d;
        in.swiggy.android.dls.compose.filterchip.dropdown.c cVar3 = null;
        boolean zBooleanValue = false;
        if (z4) {
            List list2 = ((in.swiggy.android.dls.compose.filterchip.dropdown.d) cVar).f44224c;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it = list2.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if (((in.swiggy.android.dls.compose.filterchip.dropdown.b) it.next()).f44221c && (i2 = i2 + 1) < 0) {
                        kotlin.collections.a0.o();
                        throw null;
                    }
                }
            }
        } else {
            if (!(cVar instanceof in.swiggy.android.dls.compose.filterchip.dropdown.e)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            if (((in.swiggy.android.dls.compose.filterchip.dropdown.e) cVar).b.b != null) {
                i2 = 1;
            } else {
                i2 = 0;
            }
        }
        DiscoveryFacetChipType discoveryFacetChipType = bVar.f70649j;
        String strL = bVar.b;
        Integer num = bVar.f70647h;
        boolean z5 = bVar.f70645f;
        List list3 = bVar.n;
        if (discoveryFacetChipType != DiscoveryFacetChipType.Dropdown || z5 || (((z3 = (list = list3) instanceof Collection)) && list.isEmpty())) {
            cVar2 = cVar3;
            if (discoveryFacetChipType == DiscoveryFacetChipType.Dropdown) {
                objValueOf = Integer.valueOf(i2);
                if (i2 <= 0) {
                    objValueOf = cVar2;
                }
                if (objValueOf != null) {
                    num = objValueOf;
                }
            }
        } else {
            Iterator it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    in.swiggy.android.widget.discovery.facets.compose.kit.c cVar4 = (in.swiggy.android.widget.discovery.facets.compose.kit.c) it2.next();
                    cVar2 = cVar3;
                    if (cVar4.f70656e && cVar4.f70654c) {
                        if (!z3 || !list.isEmpty()) {
                            Iterator it3 = list.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    in.swiggy.android.widget.discovery.facets.compose.kit.c cVar5 = (in.swiggy.android.widget.discovery.facets.compose.kit.c) it3.next();
                                    if (cVar5.f70654c && !cVar5.f70656e) {
                                        if (discoveryFacetChipType == DiscoveryFacetChipType.Dropdown) {
                                            objValueOf = Integer.valueOf(i2);
                                            if (i2 <= 0) {
                                                objValueOf = cVar2;
                                            }
                                            if (objValueOf != null) {
                                                num = objValueOf;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        num = cVar2;
                    } else {
                        cVar3 = cVar2;
                    }
                } else {
                    cVar2 = cVar3;
                    if (discoveryFacetChipType == DiscoveryFacetChipType.Dropdown) {
                        objValueOf = Integer.valueOf(i2);
                        if (i2 <= 0) {
                            objValueOf = cVar2;
                        }
                        if (objValueOf != null) {
                            num = objValueOf;
                        }
                    }
                }
            }
        }
        if (z4) {
            obj = cVar2;
        } else {
            if (!(cVar instanceof in.swiggy.android.dls.compose.filterchip.dropdown.e)) {
                androidx.work.impl.model.p.j();
                return cVar2;
            }
            in.swiggy.android.dls.compose.filterchip.dropdown.f fVar = ((in.swiggy.android.dls.compose.filterchip.dropdown.e) cVar).b;
            Integer num2 = fVar.b;
            if (num2 != null) {
                int iIntValue = num2.intValue();
                in.swiggy.android.widget.discovery.facets.compose.kit.c cVar6 = (in.swiggy.android.widget.discovery.facets.compose.kit.c) CollectionsKt.W(iIntValue, list3);
                if (cVar6 == null || (obj = cVar6.b) == null) {
                    in.swiggy.android.dls.compose.filterchip.dropdown.g gVar = (in.swiggy.android.dls.compose.filterchip.dropdown.g) CollectionsKt.W(iIntValue, fVar.f44226a);
                    if (gVar != null) {
                        obj = gVar.f44227a;
                    } else {
                        obj = cVar2;
                    }
                }
            } else {
                obj = cVar2;
            }
        }
        String str = (String) CollectionsKt.firstOrNull(t(cVar, list3));
        Set set = bVar.t;
        if (set != null) {
            if (str != null) {
                Locale locale = Locale.getDefault();
                locale.getClass();
                String lowerCase = str.toLowerCase(locale);
                lowerCase.getClass();
                if (set.contains(lowerCase)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } else {
                z2 = false;
            }
            boolValueOf = Boolean.valueOf(z2);
        } else {
            boolValueOf = cVar2;
        }
        DiscoveryFacetChipType discoveryFacetChipType2 = DiscoveryFacetChipType.SortMenu;
        if (discoveryFacetChipType != discoveryFacetChipType2 || boolValueOf == 0) {
            if (discoveryFacetChipType != discoveryFacetChipType2 || obj == null || obj.equals(o(bVar))) {
                strL = l(bVar);
                obj2 = strL;
            } else {
                obj2 = obj;
            }
        } else if (!boolValueOf.booleanValue() || obj == null) {
            obj2 = strL;
        } else {
            obj2 = obj;
        }
        int i3 = p.f70722a[discoveryFacetChipType.ordinal()];
        if (i3 == 4) {
            if (!z5) {
                if ((num != 0 ? num.intValue() : 0) <= 0) {
                    z = zBooleanValue;
                }
            }
            z = true;
        } else if (i3 != 5) {
            z = z5;
        } else {
            if (boolValueOf != 0) {
                zBooleanValue = boolValueOf.booleanValue();
            } else if (obj != null && !obj.equals(o(bVar))) {
                z = true;
            }
            z = zBooleanValue;
        }
        androidx.compose.runtime.internal.f fVar2 = new androidx.compose.runtime.internal.f(new defpackage.o(obj2, z, num, bVar, 18), true, 1399193559);
        String strP = p(bVar);
        String str2 = bVar.u;
        if (str2 == null) {
            str2 = strP;
        }
        String str3 = bVar.v;
        if (str3 != null) {
            strP = str3;
        }
        return new in.swiggy.android.dls.compose.filterchip.dropdown.c(z, fVar2, new in.swiggy.android.dls.a(str2, strP));
    }

    public static final boolean r(in.swiggy.android.widget.discovery.facets.compose.kit.e eVar) {
        String str = eVar.f70663e;
        if (str != null && !StringsKt.T(str)) {
            return true;
        }
        String str2 = eVar.f70661c;
        if (str2 != null && !StringsKt.T(str2)) {
            return true;
        }
        String str3 = eVar.f70662d;
        return (str3 == null || StringsKt.T(str3)) ? false : true;
    }

    public static final int s(in.swiggy.android.widget.discovery.facets.compose.kit.i iVar, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        String str = iVar.f70681c;
        Integer num = null;
        if (str != null) {
            Iterator it = list.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                if (Intrinsics.e(((in.swiggy.android.widget.discovery.facets.compose.kit.b) it.next()).f70641a, str)) {
                    break;
                }
                i2++;
            }
            Integer numValueOf = Integer.valueOf(i2);
            if (i2 >= 0) {
                num = numValueOf;
            }
        }
        return kotlin.ranges.r.d(num != null ? num.intValue() : iVar.b, 0, list.size() - 1);
    }

    public static final List t(in.swiggy.android.widget.instamart.item.kit.marker.c cVar, List list) {
        List listC = null;
        if (!(cVar instanceof in.swiggy.android.dls.compose.filterchip.dropdown.d)) {
            if (!(cVar instanceof in.swiggy.android.dls.compose.filterchip.dropdown.e)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            Integer num = ((in.swiggy.android.dls.compose.filterchip.dropdown.e) cVar).b.b;
            if (num != null) {
                in.swiggy.android.widget.discovery.facets.compose.kit.c cVar2 = (in.swiggy.android.widget.discovery.facets.compose.kit.c) CollectionsKt.W(num.intValue(), list);
                String str = cVar2 != null ? cVar2.f70653a : null;
                if (str != null) {
                    listC = kotlin.collections.z.c(str);
                }
            }
            return listC == null ? EmptyList.f87280a : listC;
        }
        List list2 = ((in.swiggy.android.dls.compose.filterchip.dropdown.d) cVar).f44224c;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : list2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            in.swiggy.android.dls.compose.filterchip.dropdown.b bVar = (in.swiggy.android.dls.compose.filterchip.dropdown.b) obj;
            in.swiggy.android.widget.discovery.facets.compose.kit.c cVar3 = (in.swiggy.android.widget.discovery.facets.compose.kit.c) CollectionsKt.W(i2, list);
            String str2 = cVar3 != null ? cVar3.f70653a : null;
            if (!bVar.f44221c) {
                str2 = null;
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i2 = i3;
        }
        return arrayList;
    }

    public static final in.swiggy.android.dls.compose.filterchip.active.a u(in.swiggy.android.widget.discovery.facets.compose.kit.b bVar, androidx.compose.runtime.m mVar) {
        androidx.compose.runtime.internal.f fVar;
        int i2;
        Integer num = bVar.f70647h;
        boolean z = bVar.f70645f;
        in.swiggy.android.widget.discovery.facets.compose.kit.e eVar = bVar.r;
        if (num == null || num.intValue() <= 0) {
            num = null;
        }
        if (num != null) {
            fVar = new androidx.compose.runtime.internal.f(new e(num.intValue()), true, 502926493);
        } else {
            fVar = r(eVar) ? new androidx.compose.runtime.internal.f(new in.swiggy.android.accounts.components.ui.activeOrder.a(eVar, z, 6), true, -1352523827) : null;
        }
        String strL = l(bVar);
        boolean z2 = bVar.f70645f;
        Context context = (Context) ((i0) mVar).k(AndroidCompositionLocals_androidKt.b);
        int i3 = p.f70722a[bVar.f70649j.ordinal()];
        if (i3 != 1) {
            i2 = (i3 == 3 && z) ? in.swiggy.android.dls.i.dls_generic_close_12dp : in.swiggy.android.dls.i.dls_ic_chevron_down_12dp;
        } else {
            i2 = in.swiggy.android.dls.i.dls_ic_filter_16dp;
        }
        Drawable drawableQ = com.bumptech.glide.e.q(context, i2);
        if (drawableQ == null) {
            com.google.gson.internal.c.t("Required value was null.");
            return null;
        }
        in.swiggy.android.dls.filterchip.a aVar = new in.swiggy.android.dls.filterchip.a(drawableQ);
        String strP = p(bVar);
        String str = bVar.u;
        if (str == null) {
            str = strP;
        }
        String str2 = bVar.v;
        if (str2 != null) {
            strP = str2;
        }
        return new in.swiggy.android.dls.compose.filterchip.active.a(strL, z2, aVar, fVar, new in.swiggy.android.dls.a(str, strP));
    }

    public static final androidx.compose.ui.graphics.a0 v(String str) {
        Object failure;
        if (str == null) {
            return null;
        }
        if (StringsKt.T(str)) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        try {
            kotlin.k kVar = Result.b;
            failure = new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(str)));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        return (androidx.compose.ui.graphics.a0) (failure instanceof Result.Failure ? null : failure);
    }

    public static final in.swiggy.android.dls.compose.filterchip.dropdown.h w(in.swiggy.android.widget.discovery.facets.compose.kit.b bVar, Function0 function0, Function1 function1) {
        in.swiggy.android.widget.instamart.item.kit.marker.c eVar;
        List listC = bVar.n;
        if (listC.isEmpty()) {
            listC = kotlin.collections.z.c(new in.swiggy.android.widget.discovery.facets.compose.kit.c(bVar.f70641a, l(bVar), bVar.f70645f, false, (String) null, (in.swiggy.android.widget.discovery.facets.compose.kit.a) null, 120));
        }
        List list = listC;
        List listC2 = list;
        if (listC2.isEmpty()) {
            listC2 = kotlin.collections.z.c(new in.swiggy.android.widget.discovery.facets.compose.kit.c(bVar.f70641a, l(bVar), bVar.f70645f, false, (String) null, (in.swiggy.android.widget.discovery.facets.compose.kit.a) null, 120));
        }
        List list2 = listC2;
        if (bVar.f70648i == DiscoveryFacetSelectionType.MultiSelect) {
            in.swiggy.android.dls.compose.filterchip.dropdown.f fVar = new in.swiggy.android.dls.compose.filterchip.dropdown.f(EmptyList.f87280a, null);
            List<in.swiggy.android.widget.discovery.facets.compose.kit.c> list3 = list2;
            ArrayList arrayList = new ArrayList(b0.q(list3, 10));
            for (in.swiggy.android.widget.discovery.facets.compose.kit.c cVar : list3) {
                arrayList.add(new in.swiggy.android.dls.compose.filterchip.dropdown.b(cVar.b, cVar.f70655d, cVar.f70654c));
            }
            String str = bVar.o;
            if (str == null) {
                str = "Apply";
            }
            eVar = new in.swiggy.android.dls.compose.filterchip.dropdown.d(fVar, arrayList, str);
        } else {
            List<in.swiggy.android.widget.discovery.facets.compose.kit.c> list4 = list2;
            ArrayList arrayList2 = new ArrayList(b0.q(list4, 10));
            for (in.swiggy.android.widget.discovery.facets.compose.kit.c cVar2 : list4) {
                arrayList2.add(new in.swiggy.android.dls.compose.filterchip.dropdown.g(cVar2.b, cVar2.f70655d));
            }
            Iterator it = list2.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                if (((in.swiggy.android.widget.discovery.facets.compose.kit.c) it.next()).f70654c) {
                    break;
                }
                i2++;
            }
            eVar = new in.swiggy.android.dls.compose.filterchip.dropdown.e(new in.swiggy.android.dls.compose.filterchip.dropdown.f(arrayList2, i2 >= 0 ? Integer.valueOf(i2) : null));
        }
        in.swiggy.android.widget.instamart.item.kit.marker.c cVar3 = eVar;
        return new in.swiggy.android.dls.compose.filterchip.dropdown.h(cVar3, q(bVar, cVar3), new in.swiggy.android.mvvm.services.f(bVar, cVar3, function1, list, function0));
    }

    /* JADX WARN: Code duplicated, block: B:5:0x000b  */
    public static final in.swiggy.android.dls.compose.filterchip.model.d x(in.swiggy.android.widget.discovery.facets.compose.kit.b bVar, Function0 function0, in.swiggy.android.dls.imageloading.a aVar) {
        in.swiggy.android.commons.utils.c aVar2;
        boolean z;
        TextColor textColor;
        String str;
        String str2;
        in.swiggy.android.widget.multisizemxn.item.n fVar = bVar.x;
        boolean z2 = bVar.f70645f;
        in.swiggy.android.widget.discovery.facets.compose.kit.e eVar = bVar.r;
        if (fVar == null) {
            if (aVar == null || (str = eVar.f70660a) == null) {
                fVar = null;
            } else {
                if (StringsKt.T(str)) {
                    str = null;
                }
                if (str == null || (str2 = eVar.b) == null) {
                    fVar = null;
                } else {
                    if (StringsKt.T(str2)) {
                        str2 = null;
                    }
                    if (str2 == null) {
                        fVar = null;
                    } else {
                        if (z2) {
                            str = str2;
                        }
                        fVar = new in.swiggy.android.dls.compose.filterchip.model.f(str, aVar.f45171a, null, 48);
                    }
                }
            }
        }
        if (fVar != null) {
            String strP = p(bVar);
            if (z2) {
                textColor = eVar.f70670l;
                if (textColor == null) {
                    textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                }
            } else {
                textColor = eVar.f70671m;
                if (textColor == null) {
                    textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                }
            }
            aVar2 = new in.swiggy.android.dls.compose.filterchip.model.b(strP, fVar, "null", textColor);
        } else {
            aVar2 = new in.swiggy.android.dls.compose.filterchip.model.a(p(bVar));
        }
        in.swiggy.android.commons.utils.c cVar = aVar2;
        String str3 = bVar.f70641a;
        switch (p.f70722a[bVar.f70649j.ordinal()]) {
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
                z = false;
                break;
            case 3:
            case 7:
            case 8:
                z = true;
                break;
            default:
                androidx.work.impl.model.p.j();
                return null;
        }
        return new in.swiggy.android.dls.compose.filterchip.model.d(cVar, str3, z, bVar.f70651l ? UIType.SWIGGY_AI : UIType.DEFAULT, new b2(20, function0));
    }
}
