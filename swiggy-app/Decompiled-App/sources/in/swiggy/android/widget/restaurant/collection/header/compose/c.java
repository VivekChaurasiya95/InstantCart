package in.swiggy.android.widget.restaurant.collection.header.compose;

import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.p;
import androidx.compose.foundation.text.l1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.w;
import in.swiggy.android.dls.compose.theme.DlsTextV2RenderingMode;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.widget.compose.kit.e;
import in.swiggy.android.widget.restaurant.collection.header.compose.kit.RestaurantCollectionHeaderTitleTypography;
import in.swiggy.android.widget.restaurant.collection.header.compose.kit.d;
import in.swiggy.android.widget.restaurant.collection.header.compose.kit.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {
    public static final void a(in.swiggy.android.widget.restaurant.collection.header.compose.kit.b bVar, q qVar, m mVar, int i2) {
        q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(493198076);
        int i3 = (i0Var.g(bVar) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            String str = bVar.f77172a;
            in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = bVar.b;
            boolean zG = i0Var.g(str) | i0Var.g(aVar);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                objU = t.p(null);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            String str2 = bVar.f77172a;
            boolean zG2 = i0Var.g(h1Var) | ((i3 & 14) == 4);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = new RestaurantCollectionHeaderRendererKt$HeaderImage$1$1(bVar, h1Var, null);
                i0Var.t0(objU2);
            }
            j.i(str2, aVar, (Function2) objU2, i0Var);
            androidx.compose.ui.graphics.painter.c cVarA0 = (androidx.compose.ui.graphics.painter.a) h1Var.getValue();
            if (cVarA0 == null) {
                i0Var.j0(1516972712);
                cVarA0 = com.google.android.play.core.appupdate.b.A0(bVar.f77173c, i0Var, 0);
            } else {
                i0Var.j0(1516972216);
            }
            i0Var.s(false);
            qVar2 = qVar;
            p.a(cVarA0, null, qVar2, null, o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632 | ((i3 << 3) & 896), PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
        } else {
            qVar2 = qVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new a(bVar, qVar2, i2, 0);
        }
    }

    public static final void b(in.swiggy.android.widget.restaurant.collection.header.compose.kit.b bVar, String str, String str2, g gVar, q qVar, m mVar, int i2) {
        i0 i0Var;
        Function0 function0;
        boolean z;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-861481684);
        int i3 = 4;
        int i4 = i2 | (i0Var2.g(bVar) ? 4 : 2) | (i0Var2.g(str) ? 32 : 16) | (i0Var2.g(str2) ? 256 : 128) | (i0Var2.g(gVar) ? 2048 : 1024) | (i0Var2.g(qVar) ? 16384 : 8192);
        if (i0Var2.Z(i4 & 1, (i4 & 9363) != 9362)) {
            boolean z2 = (i4 & 7168) == 2048;
            Object objU = i0Var2.U();
            if (z2 || objU == l.f6605a) {
                objU = new l1(gVar, i3);
                i0Var2.t0(objU);
            }
            z0 z0Var = (z0) objU;
            int iHashCode = Long.hashCode(i0Var2.T);
            k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            Function2 function2 = f.f7797g;
            j.r(i0Var2, z0Var, function2);
            Function2 function3 = f.f7796f;
            j.r(i0Var2, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = f.f7800j;
            j.r(i0Var2, numValueOf, function4);
            Function1 function5 = f.f7801k;
            j.q(i0Var2, function5);
            Function2 function6 = f.f7794d;
            j.r(i0Var2, qVarD, function6);
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
            z0 z0VarD = r.d(gVar2, false);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            k kVarM2 = i0Var2.m();
            n nVar = n.b;
            q qVarD2 = androidx.compose.ui.j.d(i0Var2, nVar);
            i0Var2.n0();
            if (i0Var2.S) {
                function0 = function1;
                i0Var2.l(function0);
            } else {
                function0 = function1;
                i0Var2.w0();
            }
            j.r(i0Var2, z0VarD, function2);
            j.r(i0Var2, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function5);
            j.r(i0Var2, qVarD2, function6);
            if (bVar == null) {
                i0Var2.j0(-1057657474);
                z = false;
            } else {
                z = false;
                i0Var2.j0(-1057657473);
                a(bVar, e.j(n2.o(nVar, 24.0f), CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE), i0Var2, 0);
            }
            i0Var2.s(z);
            i0Var2.s(true);
            c(str, gVar.f77187f, e.j(nVar, EntityTileTextContainer.TITLE), i0Var2, (i4 >> 3) & 14);
            z0 z0VarD2 = r.d(gVar2, z);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            k kVarM3 = i0Var2.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var2, nVar);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            j.r(i0Var2, z0VarD2, function2);
            j.r(i0Var2, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var2, function4, i0Var2, function5);
            j.r(i0Var2, qVarD3, function6);
            if (str2 == null) {
                i0Var2.j0(-1909076001);
                i0Var2.s(false);
                i0Var = i0Var2;
            } else {
                i0Var2.j0(-1909076000);
                x.g(str2, TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, e.j(n2.e(nVar, 1.0f), "subtitle"), 0, null, 0, false, null, false, null, null, null, i0Var2, 805306800, 0, 7664);
                i0Var = i0Var2;
                i0Var.s(false);
            }
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.k(bVar, str, str2, gVar, qVar, i2, 24);
        }
    }

    public static final void c(String str, RestaurantCollectionHeaderTitleTypography restaurantCollectionHeaderTitleTypography, q qVar, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-606602893);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.e(restaurantCollectionHeaderTitleTypography.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            int i4 = b.b[restaurantCollectionHeaderTitleTypography.ordinal()];
            if (i4 == 1) {
                i0Var.j0(1915847400);
                in.swiggy.android.dls.compose.theme.j.a(DlsTextV2RenderingMode.Legacy, androidx.compose.runtime.internal.g.d(689283874, new in.swiggy.android.composer.feature.onboarding.compose.giftreveal.b(str, qVar), i0Var), i0Var, 54, 0);
                i0Var.s(false);
            } else {
                if (i4 != 2) {
                    throw w.y(1170177661, i0Var, false);
                }
                i0Var.j0(1916739239);
                int i5 = i3;
                x.g(str, TextStyleV2.SUBHEADING2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, qVar, 0, null, 0, false, null, false, null, null, null, i0Var, (i5 & 14) | 805306800 | ((i5 << 3) & 7168), 0, 7664);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(str, restaurantCollectionHeaderTitleTypography, qVar, i2, 23);
        }
    }

    public static final void d(in.swiggy.android.widget.restaurant.collection.header.compose.kit.f fVar, Function0 function0, q qVar, m mVar, int i2) {
        int i3;
        fVar.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1210422361);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(fVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            in.swiggy.android.widget.restaurant.collection.header.compose.kit.e eVar = fVar.f77179e;
            if (eVar instanceof in.swiggy.android.widget.restaurant.collection.header.compose.kit.c) {
                i0Var.j0(-852610028);
                int i5 = i4 & 14;
                int i6 = i4 << 3;
                e(fVar, (in.swiggy.android.widget.restaurant.collection.header.compose.kit.c) eVar, function0, i0Var, (i6 & 7168) | i5 | (i6 & 896));
                i0Var.s(false);
            } else {
                if (!(eVar instanceof d)) {
                    throw w.y(-720243096, i0Var, false);
                }
                i0Var.j0(-852342188);
                int i7 = i4 & 14;
                int i8 = i4 << 3;
                f(fVar, (d) eVar, function0, i0Var, (i8 & 7168) | i7 | (i8 & 896));
                i0Var.s(false);
            }
            qVar = n.b;
        } else {
            i0Var.c0();
        }
        q qVar2 = qVar;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(fVar, function0, qVar2, i2, 20);
        }
    }

    public static final void e(in.swiggy.android.widget.restaurant.collection.header.compose.kit.f fVar, in.swiggy.android.widget.restaurant.collection.header.compose.kit.c cVar, Function0 function0, m mVar, int i2) {
        int i3;
        long jA;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1140855833);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(fVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(cVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        int i4 = i2 & 3072;
        n nVar = n.b;
        if (i4 == 0) {
            i3 |= i0Var.g(nVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            g gVar = cVar.f77175c;
            int i5 = b.f77160a[gVar.f77183a.ordinal()];
            if (i5 == 1) {
                i0Var.j0(1145806378);
                i0Var.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                if (i5 != 2) {
                    throw w.y(1145803494, i0Var, false);
                }
                i0Var.j0(1145814028);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jA = wVar.r0();
                i0Var.s(false);
            }
            float fN0 = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).n0(gVar.b);
            long j2 = jA;
            in.swiggy.android.widget.restaurant.collection.header.compose.kit.b bVar = cVar.b;
            String str = fVar.f77178d;
            String str2 = cVar.f77174a;
            if (!gVar.f77186e) {
                str2 = null;
            }
            b(bVar, str, str2, gVar, androidx.compose.foundation.layout.k.n(e.j(e.c(p.d(n2.e(nVar, 1.0f), j2, androidx.compose.ui.graphics.i0.b), function0), "collection_header_container"), 16.0f, fN0, 16.0f, gVar.f77184c), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(fVar, cVar, function0, i2);
        }
    }

    public static final void f(in.swiggy.android.widget.restaurant.collection.header.compose.kit.f fVar, d dVar, Function0 function0, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1728070103);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(fVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(dVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        int i4 = i2 & 3072;
        n nVar = n.b;
        if (i4 == 0) {
            i3 |= i0Var.g(nVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            q qVarJ = e.j(e.c(androidx.compose.foundation.layout.k.n(nVar, 16.0f, ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).n0(dVar.f77176a), 16.0f, 24.0f), function0), "layout_header_v4");
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, z0VarD, f.f7797g);
            j.r(i0Var, kVarM, f.f7796f);
            j.r(i0Var, Integer.valueOf(iHashCode), f.f7800j);
            j.q(i0Var, f.f7801k);
            j.r(i0Var, qVarD, f.f7794d);
            x.g(fVar.f77178d, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, e.j(nVar, "textview_title"), 0, null, 0, false, null, false, null, null, null, i0Var, 805306800, 0, 7664);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(fVar, dVar, function0, i2);
        }
    }
}
