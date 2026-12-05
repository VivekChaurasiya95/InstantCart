package in.swiggy.address.requestAddress.ui;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import coil.request.k;
import com.facebook.internal.x;
import defpackage.w;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class j implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f28441a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f28442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f28443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ThemeType f28444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f28445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.address.requestAddress.actionHandler.a f28446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f28447h;

    public j(List list, Context context, int i2, int i3, ThemeType themeType, View view, in.swiggy.address.requestAddress.actionHandler.a aVar, String str) {
        this.f28441a = list;
        this.b = context;
        this.f28442c = i2;
        this.f28443d = i3;
        this.f28444e = themeType;
        this.f28445f = view;
        this.f28446g = aVar;
        this.f28447h = str;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2;
        androidx.compose.foundation.lazy.d dVar = (androidx.compose.foundation.lazy.d) obj;
        int iIntValue = ((Number) obj2).intValue();
        m mVar = (m) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i2 = (((i0) mVar).g(dVar) ? 4 : 2) | iIntValue2;
        } else {
            i2 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i2 |= ((i0) mVar).e(iIntValue) ? 32 : 16;
        }
        i0 i0Var = (i0) mVar;
        if (i0Var.Z(i2 & 1, (i2 & 147) != 146)) {
            in.swiggy.address.requestAddress.data.d dVar2 = (in.swiggy.address.requestAddress.data.d) this.f28441a.get(iIntValue);
            i0Var.j0(1927029960);
            boolean z = dVar2 instanceof in.swiggy.address.requestAddress.data.c;
            n nVar = n.b;
            w0 w0Var = l.f6605a;
            if (z) {
                i0Var.j0(1926993503);
                in.swiggy.address.requestAddress.data.c cVar = (in.swiggy.address.requestAddress.data.c) dVar2;
                String str = cVar.f28390c;
                Context context = this.b;
                boolean zG = i0Var.g(context) | i0Var.g(str);
                int i3 = this.f28442c;
                boolean zE = zG | i0Var.e(i3);
                int i4 = this.f28443d;
                boolean zE2 = zE | i0Var.e(i4);
                Object objU = i0Var.U();
                if (zE2 || objU == w0Var) {
                    objU = in.swiggy.android.menupage.fragment.g.g(i3, i4, context, str);
                    i0Var.t0(objU);
                }
                k kVar = (k) objU;
                q qVarE = n2.e(nVar, 1.0f);
                z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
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
                androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                p.a(coil.compose.b.h(kVar, i0Var, 0), cVar.f28391d, n2.p(nVar, 302.0f, 186.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 384, 120);
                i0Var.s(true);
                i0Var.s(false);
            } else if (dVar2 instanceof in.swiggy.address.requestAddress.data.e) {
                i0Var.j0(1928069327);
                x.g(((in.swiggy.address.requestAddress.data.e) dVar2).f28393c, TextStyleV2.HEADER2_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 5), 2, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8064);
                i0Var.s(false);
            } else {
                boolean zE3 = Intrinsics.e(dVar2, in.swiggy.address.requestAddress.data.a.f28385c);
                in.swiggy.address.requestAddress.actionHandler.a aVar = this.f28446g;
                View view = this.f28445f;
                if (zE3) {
                    i0Var.j0(1928695589);
                    q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 7));
                    ThemeType themeType = this.f28444e;
                    themeType.getClass();
                    in.swiggy.android.dls.icon.compose.b bVar = new in.swiggy.android.dls.icon.compose.b(themeType == ThemeType.INSTAMART_LIGHT ? in.swiggy.android.address.b.add_new_address_icon_im : in.swiggy.android.address.b.add_new_address_icon);
                    TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                    boolean zI = i0Var.i(view) | i0Var.i(aVar);
                    Object objU2 = i0Var.U();
                    if (zI || objU2 == w0Var) {
                        objU2 = new g(0, view, aVar);
                        i0Var.t0(objU2);
                    }
                    in.swiggy.address.searchLocation.ui.headerButton.g.a(qVarM, bVar, null, "Add New Address", "Add New Address", 3, textColor, androidx.compose.foundation.layout.k.f3589e, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, (Function0) objU2, i0Var, 14183814, 0, 3840);
                    i0Var.s(false);
                } else if (dVar2 instanceof in.swiggy.address.requestAddress.data.f) {
                    i0Var.j0(1929617374);
                    in.swiggy.address.requestAddress.data.f fVar = (in.swiggy.address.requestAddress.data.f) dVar2;
                    in.swiggy.android.feature.fingerprint.e.i(n2.e(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), 1.0f), fVar.f28398g, androidx.compose.runtime.internal.g.d(-1272731409, new i(fVar, this.f28447h, view, aVar), i0Var), i0Var, 390);
                    i0Var.s(false);
                } else {
                    if (!(dVar2 instanceof in.swiggy.address.requestAddress.data.b)) {
                        throw w.y(-1738953061, i0Var, false);
                    }
                    i0Var.j0(1930747634);
                    s.e(androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 40.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), (in.swiggy.address.requestAddress.data.b) dVar2, i0Var, 6);
                    i0Var.s(false);
                }
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
