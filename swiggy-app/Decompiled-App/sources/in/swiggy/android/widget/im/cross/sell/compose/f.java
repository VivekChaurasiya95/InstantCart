package in.swiggy.android.widget.im.cross.sell.compose;

import androidx.appcompat.widget.a1;
import androidx.compose.animation.c0;
import androidx.compose.animation.o;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.y;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.widget.compose.kit.x0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f {
    public static final void a(in.swiggy.android.widget.im.cross.sell.compose.kit.d dVar, m mVar, int i2) {
        y1 y1VarW;
        b bVar;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1698937131);
        int i3 = 2;
        int i4 = (i2 & 6) == 0 ? (i0Var.g(dVar) ? 4 : 2) | i2 : i2;
        int i5 = 0;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            ArrayList arrayList = dVar.f73525d.f73522g;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((in.swiggy.android.widget.im.cross.sell.compose.kit.b) obj).b) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((in.swiggy.android.widget.im.cross.sell.compose.kit.b) it.next()).f73516a);
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList3) {
                if (!StringsKt.T((String) obj2)) {
                    arrayList4.add(obj2);
                }
            }
            boolean zIsEmpty = arrayList4.isEmpty();
            n nVar = n.b;
            if (zIsEmpty) {
                i0Var.j0(-1141238074);
                n1.a(i0Var, n2.s(nVar, 16.0f));
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    bVar = new b(dVar, i2, i3);
                }
            } else {
                i0Var.j0(-1151884435);
                i0Var.s(false);
                BusinessLine businessLine = BusinessLine.Instamart;
                i0Var.j0(468356887);
                w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                in.swiggy.android.widget.compose.kit.e.a(new x0(arrayList4, businessLine, wVar.Q1(), com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.im.componentkit.c.instamart_placeholder, i0Var, 0), a0.j("first_image", "second_image", "third_image")), in.swiggy.android.widget.compose.kit.e.j(k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), "image_cards"), i0Var, 8);
            }
            y1VarW.f6839d = bVar;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            bVar = new b(dVar, i2, i5);
            y1VarW.f6839d = bVar;
        }
    }

    public static final void b(in.swiggy.android.widget.im.cross.sell.compose.kit.d dVar, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1662236540);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(dVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            n nVar = n.b;
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 2.0f, 3), "sub_header_container");
            i2 i2VarA = g2.a(k.f3586a, fVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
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
            com.facebook.appevents.codeless.i.d(dVar.f73525d.f73520e, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_HIGH_EMPHASIS, k.o(a1.h(1.0f, in.swiggy.android.widget.compose.kit.e.j(nVar, "category_text"), false), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 1, 2, null, i0Var, 221616, 192);
            String str = dVar.f73525d.f73521f;
            if (str == null) {
                i0Var.j0(821839580);
            } else {
                i0Var.j0(821839581);
                com.facebook.appevents.codeless.i.d(str, TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.COLOR_PRIMARY, k.o(in.swiggy.android.widget.compose.kit.e.j(nVar, "more_text"), 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 0, 0, null, i0Var, 432, 240);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(dVar, i2, i4);
        }
    }

    public static final void c(final float f2, final boolean z, final long j2, m mVar, final int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(2145049439);
        int i3 = (i0Var.d(f2) ? 4 : 2) | i2 | (i0Var.h(z) ? 32 : 16) | (i0Var.f(j2) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            z2.a(in.swiggy.android.widget.compose.kit.e.j(n2.g(n2.e(n.b, 1.0f), 13.0f), "header_container"), null, false, androidx.compose.runtime.internal.g.d(1926662601, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.im.cross.sell.compose.d
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    y yVar = (y) obj;
                    m mVar2 = (m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    yVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((i0) mVar2).g(yVar) ? 4 : 2;
                    }
                    i0 i0Var2 = (i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(j.cross_sell_pointer, i0Var2, 0);
                        n nVar = n.b;
                        q qVarJ = in.swiggy.android.widget.compose.kit.e.j(nVar, "pointer_image");
                        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
                        androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
                        p.a(cVarA0, null, n1.g(com.facebook.appevents.codeless.i.L(com.google.android.gms.ads.y.j(wVar.a(qVarJ, gVar), z ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), 1.0f), (yVar.d() - 68.0f) * f2, 1.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 56, 120);
                        r.a(p.d(in.swiggy.android.widget.compose.kit.e.j(wVar.a(n2.g(n2.e(nVar, 1.0f), 1.0f), androidx.compose.ui.b.f6885h), "top_gradient_stroke"), j2, androidx.compose.ui.graphics.i0.b), i0Var2, 0);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 3072, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(f2, i2, j2, z) { // from class: in.swiggy.android.widget.im.cross.sell.compose.e

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ float f73446a;
                public final /* synthetic */ boolean b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f73447c;

                {
                    this.b = z;
                    this.f73447c = j2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    f.c(this.f73446a, this.b, this.f73447c, (m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void d(final in.swiggy.android.widget.im.cross.sell.compose.kit.d dVar, final boolean z, m mVar, final int i2) {
        int i3;
        final int i4;
        androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1772215777);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(dVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        int i5 = i3;
        final int i6 = 0;
        if (i0Var.Z(i5 & 1, (i5 & 19) != 18)) {
            n nVar = n.b;
            androidx.compose.foundation.layout.f fVar2 = k.f3586a;
            if (z) {
                i0Var.j0(-1952627539);
                q qVarO = k.o(n2.e(nVar, 1.0f), 16.0f, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                i2 i2VarA = g2.a(fVar2, fVar, i0Var, 48);
                int iHashCode = Long.hashCode(i0Var.T);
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
                androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                com.facebook.appevents.codeless.i.d(dVar.f73525d.f73517a, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, k.o(a1.h(1.0f, in.swiggy.android.widget.compose.kit.e.j(nVar, EntityTileTextContainer.TITLE), true), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, 1, null, i0Var, 221616, 192);
                in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.b;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_up_16dp);
                    in.swiggy.android.widget.list.unserviceable.restaurant.di.b.b = bVar;
                }
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, in.swiggy.android.widget.compose.kit.e.j(nVar, "expand_icon"), IconColor.TEXT_COLOR_HIGH_EMPHASIS, false, i0Var, 3120, 16);
                i0Var.s(true);
                i0Var.s(false);
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.im.cross.sell.compose.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i7 = i6;
                            m mVar2 = (m) obj;
                            ((Integer) obj2).intValue();
                            switch (i7) {
                                case 0:
                                    f.d(dVar, z, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                default:
                                    f.d(dVar, z, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            i0Var.j0(-1959983839);
            i0Var.s(false);
            q qVarO2 = k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            i2 i2VarA2 = g2.a(fVar2, fVar, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO2);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            Integer numValueOf = Integer.valueOf(iHashCode2);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            q qVarO3 = k.o(com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD2, function6, 1.0f, true), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO3);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            i4 = 1;
            com.facebook.appevents.codeless.i.d(dVar.f73525d.f73517a, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, k.o(n2.e(in.swiggy.android.widget.compose.kit.e.j(nVar, EntityTileTextContainer.TITLE), 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), 1, 2, null, i0Var, 221616, 192);
            int i7 = i5 & 14;
            b(dVar, i0Var, i7);
            i0Var.s(true);
            a(dVar, i0Var, i7);
            i0Var.s(true);
        } else {
            i4 = 1;
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new Function2() { // from class: in.swiggy.android.widget.im.cross.sell.compose.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i8 = i4;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).intValue();
                    switch (i8) {
                        case 0:
                            f.d(dVar, z, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            f.d(dVar, z, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void e(in.swiggy.android.widget.im.cross.sell.compose.kit.d dVar, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.internal.f fVar, m mVar, int i2) {
        int i3;
        androidx.compose.runtime.internal.f fVar2;
        in.swiggy.android.widget.compose.kit.y yVar2;
        in.swiggy.android.widget.im.cross.sell.compose.kit.d dVar2;
        int i4;
        boolean z;
        dVar.getClass();
        yVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1903131726);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(dVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(yVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(fVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            in.swiggy.android.widget.im.cross.sell.compose.kit.c cVar = dVar.f73525d;
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(cVar.f73523h, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, i.cross_sell_color);
            long jN2 = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, i.cross_sell_bg_color);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jQ1 = wVar.Q1();
            n nVar = n.b;
            q qVarE = n2.e(nVar, 1.0f);
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            int i5 = i3;
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(k.o(p.d(qVarE, jQ1, u0Var), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 7), "parent_container");
            boolean z2 = (i5 & 112) == 32;
            Object objU = i0Var.U();
            if (z2 || objU == l.f6605a) {
                i4 = 0;
                objU = new a(yVar, i4);
                i0Var.t0(objU);
            } else {
                i4 = 0;
            }
            q qVarC = in.swiggy.android.widget.compose.kit.e.c(qVarJ, (Function0) objU);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar3 = k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(dVar3, eVar, i0Var, i4);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarC);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            c(cVar.b, cVar.f73518c, jN, i0Var, 0);
            q qVarE2 = n2.e(nVar, 1.0f);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarE2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            r.a(p.c(in.swiggy.android.widget.compose.kit.e.j(n2.g(n2.e(nVar, 1.0f), 60.0f), "top_gradient"), com.moengage.pushbase.a.W(a0.j(new androidx.compose.ui.graphics.a0(jN2), new androidx.compose.ui.graphics.a0(jQ1)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var, 0);
            q qVarE3 = n2.e(nVar, 1.0f);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(dVar3, eVar, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarE3);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            dVar2 = dVar;
            d(dVar2, ((Boolean) y2VarCollectAsStateWithLifecycle.getValue()).booleanValue(), i0Var, i5 & 14);
            yVar2 = yVar;
            fVar2 = fVar;
            o.f(((Boolean) y2VarCollectAsStateWithLifecycle.getValue()).booleanValue(), null, c0.d(null, 15).a(c0.e(null, 3)), c0.n(null, 15).a(c0.f(null, 3)), null, androidx.compose.runtime.internal.g.d(675164100, new in.swiggy.android.accounts.components.ui.screen.i(9, fVar2, dVar2, yVar2), i0Var), i0Var, 1600518, 18);
            i0Var = i0Var;
            i0Var.s(true);
            i0Var.s(true);
            if (cVar.f73519d) {
                i0Var.j0(-454565105);
                n1.a(i0Var, in.swiggy.android.widget.compose.kit.e.j(n2.g(n2.e(nVar, 1.0f), 24.0f), "white_bg"));
                z = false;
                r.a(p.d(in.swiggy.android.widget.compose.kit.e.j(n2.g(k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f), "bottom_line"), jN2, u0Var), i0Var, 0);
            } else {
                z = false;
                i0Var.j0(-460191574);
            }
            i0Var.s(z);
            i0Var.s(true);
        } else {
            fVar2 = fVar;
            yVar2 = yVar;
            dVar2 = dVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je((Object) dVar2, (Object) yVar2, (Object) fVar2, i2, 29);
        }
    }
}
