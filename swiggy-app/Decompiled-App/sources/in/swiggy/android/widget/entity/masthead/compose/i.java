package in.swiggy.android.widget.entity.masthead.compose;

import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.y;
import androidx.compose.foundation.layout.z;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import com.facebook.appevents.iap.t;
import com.facebook.internal.x;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.video.VideoPlayerUtil;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.instamart_base.product.MediaItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.widget.cart.crouton.compose.p;
import in.swiggy.android.widget.instamart.item.component.l0;
import in.swiggy.android.widget.instamart.item.grid.viewModel.w1;
import in.swiggy.android.widget.rig.compose.p0;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71295a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f71296c;

    public /* synthetic */ i(Function1 function1, Object obj) {
        this.f71295a = 7;
        this.f71296c = function1;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        in.swiggy.android.widget.entity.masthead.compose.kit.n nVar;
        w0 w0Var;
        float f2;
        w0 w0Var2;
        i0 i0Var;
        boolean z;
        float f3;
        float f4;
        int i2 = this.f71295a;
        u0 u0Var = androidx.compose.ui.graphics.i0.b;
        androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
        androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
        w wVar = w.f3660a;
        String str = null;
        w0 w0Var3 = androidx.compose.runtime.l.f6605a;
        Object obj4 = this.b;
        Object obj5 = this.f71296c;
        switch (i2) {
            case 0:
                in.swiggy.android.widget.entity.masthead.compose.kit.i iVar = (in.swiggy.android.widget.entity.masthead.compose.kit.i) obj4;
                float f5 = iVar.f71319i;
                Function1 function1 = (Function1) obj5;
                y yVar = (y) obj;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                androidx.compose.ui.g gVar = androidx.compose.ui.b.b;
                yVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((i0) mVar).g(yVar) ? 4 : 2;
                }
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                    in.swiggy.android.widget.entity.masthead.compose.kit.n nVar3 = iVar.o;
                    float fD = f5 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? yVar.d() * f5 : iVar.f71318h;
                    float f6 = fD * iVar.f71321k;
                    float f7 = nVar3 != null ? fD : fD + f6;
                    in.swiggy.android.widget.entity.masthead.compose.kit.k kVar = iVar.f71320j;
                    androidx.compose.foundation.shape.f fVarC = androidx.compose.foundation.shape.g.c(kVar.f71332a, kVar.b, kVar.f71333c, kVar.f71334d);
                    androidx.compose.foundation.pager.c cVarT = m.t(iVar.f71315e.size(), i0Var2);
                    q qVarG = n2.g(n2.e(nVar2, 1.0f), f7);
                    z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var2, qVarG);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    Function2 function2 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
                    Function2 function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function4 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
                    Function1 function5 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var2, function5);
                    Function2 function6 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var2, qVarD, function6);
                    if (nVar3 != null) {
                        i0Var2.j0(-215873164);
                        boolean z2 = nVar3.f71353d;
                        q qVarA = wVar.a(androidx.compose.ui.draw.n.a(n2.g(n2.e(nVar2, 1.0f), fD), fVarC), gVar);
                        boolean zG = i0Var2.g(function1);
                        Object objU = i0Var2.U();
                        if (zG) {
                            w0Var2 = w0Var3;
                        } else {
                            w0Var2 = w0Var3;
                            if (objU == w0Var2) {
                            }
                            o.a(nVar3, z2, (Function0) objU, qVarA, i0Var2, 0);
                            i0Var2.s(false);
                            w0Var = w0Var2;
                            nVar = nVar3;
                            f2 = 1.0f;
                        }
                        objU = new e(6, function1);
                        i0Var2.t0(objU);
                        o.a(nVar3, z2, (Function0) objU, qVarA, i0Var2, 0);
                        i0Var2.s(false);
                        w0Var = w0Var2;
                        nVar = nVar3;
                        f2 = 1.0f;
                    } else {
                        nVar = nVar3;
                        float f8 = fD;
                        w0Var = w0Var3;
                        i0Var2.j0(-215536101);
                        boolean zG2 = i0Var2.g(function1);
                        Object objU2 = i0Var2.U();
                        if (zG2 || objU2 == w0Var) {
                            objU2 = new e(7, function1);
                            i0Var2.t0(objU2);
                        }
                        f2 = 1.0f;
                        m.l(iVar, cVarT, f8, f6, (Function0) objU2, wVar.a(androidx.compose.ui.draw.n.a(n2.e(nVar2, 1.0f), fVarC), gVar), i0Var2, 0);
                        i0Var2.s(false);
                    }
                    q qVarA2 = wVar.a(n2.e(nVar2, f2), androidx.compose.ui.b.f6885h);
                    a0 a0VarA = z.a(dVar, androidx.compose.ui.b.o, i0Var2, 48);
                    int iHashCode2 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                    q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarA2);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
                    androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
                    androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function5);
                    androidx.compose.runtime.j.r(i0Var2, qVarD2, function6);
                    int iD = cVarT.f4370d.d();
                    boolean z3 = nVar != null ? nVar.f71353d : true;
                    boolean zG3 = i0Var2.g(function1);
                    Object objU3 = i0Var2.U();
                    w0 w0Var4 = w0Var;
                    if (zG3 || objU3 == w0Var4) {
                        objU3 = new e(8, function1);
                        i0Var2.t0(objU3);
                    }
                    Function0 function7 = (Function0) objU3;
                    boolean zG4 = i0Var2.g(function1);
                    Object objU4 = i0Var2.U();
                    if (zG4 || objU4 == w0Var4) {
                        objU4 = new e(9, function1);
                        i0Var2.t0(objU4);
                    }
                    Function0 function8 = (Function0) objU4;
                    boolean zG5 = i0Var2.g(function1) | i0Var2.i(nVar);
                    Object objU5 = i0Var2.U();
                    if (zG5 || objU5 == w0Var4) {
                        objU5 = new p(5, (Object) nVar, function1);
                        i0Var2.t0(objU5);
                    }
                    m.a(iVar, iD, z3, function7, function8, (Function0) objU5, i0Var2, 0);
                    m.k(iVar, function1, i0Var2, 0);
                    i0Var2.s(true);
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 1:
                Integer num = (Integer) obj4;
                Context context = (Context) obj5;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((String) obj).getClass();
                i0 i0Var3 = (i0) mVar2;
                if (i0Var3.Z(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(num.intValue(), i0Var3, 0), in.swiggy.android.orderdetails.utils.b.t(context, num.intValue()), n2.f3607c, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 392, 120);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case 2:
                MediaItem mediaItem = (MediaItem) obj4;
                Context context2 = (Context) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int iIntValue4 = ((Integer) obj3).intValue();
                context2.getClass();
                return VideoPlayerUtil.INSTANCE.providesMediaSource(context2, ((w1) obj5).T0().f74131i, String.valueOf(in.swiggy.android.widget.instamart.item.kit.transformer.a.f74445a.b(Uri.parse(in.swiggy.android.commons.utils.imageutil.g.s(mediaItem.getId(), context2, iIntValue4, iIntValue3, false, BusinessLine.Instamart, false, 80)))), mediaItem.getId());
            case 3:
                AnalyticsData analyticsData = (AnalyticsData) obj5;
                MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) obj;
                double dDoubleValue = ((Double) obj2).doubleValue();
                Double d2 = (Double) obj3;
                d2.getClass();
                menuItemV2Entity.getClass();
                in.swiggy.android.dishkit.interfaces.a aVar = ((in.swiggy.android.widget.item.meals.d) obj4).f74520d;
                if (aVar != null) {
                    MenuItem menuItem = menuItemV2Entity.getData().getMenuItem();
                    if (menuItem.mIsMealItem) {
                        menuItem.mPrice = dDoubleValue;
                        menuItem.mDefaultPrice = dDoubleValue;
                        menuItem.mFinalPrice = d2;
                    }
                    aVar.F(new ListingMenuItem(menuItem, menuItemV2Entity.getData().getRestaurant(), null, null, menuItemV2Entity.getData().getAddButtonConfiguration(), 4, null), null, analyticsData, (224 & 64) != 0 ? null : null, menuItemV2Entity.getData().getRestaurant(), null, (224 & 32) != 0 ? new in.swiggy.android.discovery.utils.cache.c(19) : new l0(6), (224 & 128) != 0 ? false : false);
                }
                return Unit.f87273a;
            case 4:
                in.swiggy.android.widget.menu.error.state.compose.b bVar = (in.swiggy.android.widget.menu.error.state.compose.b) obj4;
                Function0 function9 = (Function0) obj5;
                y yVar2 = (y) obj;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                yVar2.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ((i0) mVar3).g(yVar2) ? 4 : 2;
                }
                i0 i0Var4 = (i0) mVar3;
                if (i0Var4.Z(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6885h;
                    androidx.compose.ui.n nVar4 = androidx.compose.ui.n.b;
                    r.a(androidx.compose.foundation.p.d(n2.c(n2.e(wVar.a(nVar4, gVar2), 1.0f), 0.47f), in.swiggy.android.widget.menu.error.state.compose.a.f75163a, u0Var), i0Var4, 0);
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(bVar.f75166d, i0Var4, 0);
                    androidx.compose.ui.g gVar3 = androidx.compose.ui.b.f6882e;
                    androidx.compose.foundation.p.a(cVarA0, null, androidx.compose.foundation.layout.c.a(1.0f, n2.e(wVar.a(nVar4, gVar3), 1.0f), false), null, androidx.compose.ui.layout.o.f7679a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var4, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    q qVarE = n2.e(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (yVar2.c() * 0.64f) + 16.0f, 1, wVar.a(nVar4, androidx.compose.ui.b.b)), 0.8f);
                    a0 a0VarA2 = z.a(dVar, androidx.compose.ui.b.n, i0Var4, 48);
                    int iHashCode3 = Long.hashCode(i0Var4.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var4.m();
                    q qVarD3 = androidx.compose.ui.j.d(i0Var4, qVarE);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function10 = androidx.compose.ui.node.f.b;
                    i0Var4.n0();
                    if (i0Var4.S) {
                        i0Var4.l(function10);
                    } else {
                        i0Var4.w0();
                    }
                    Function2 function11 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var4, a0VarA2, function11);
                    Function2 function12 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var4, kVarM3, function12);
                    Integer numValueOf2 = Integer.valueOf(iHashCode3);
                    Function2 function13 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var4, numValueOf2, function13);
                    Function1 function14 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var4, function14);
                    Function2 function15 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var4, qVarD3, function15);
                    String str2 = bVar.f75164a;
                    String str3 = (str2 == null || StringsKt.T(str2)) ? null : str2;
                    if (str3 == null) {
                        i0Var4.j0(2108537149);
                    } else {
                        i0Var4.j0(2108537150);
                        x.g(str3, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var4, 432, 0, 8152);
                    }
                    i0Var4.s(false);
                    n1.a(i0Var4, n2.g(nVar4, 8.0f));
                    x.g(bVar.b, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var4, 432, 0, 8152);
                    String str4 = bVar.f75165c;
                    if (str4 != null && !StringsKt.T(str4)) {
                        str = str4;
                    }
                    if (str == null) {
                        i0Var4.j0(2109210810);
                        i0Var4.s(false);
                        z = true;
                    } else {
                        x0.D(i0Var4, 2109210811, nVar4, 20.0f, i0Var4);
                        q qVarD4 = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.ui.draw.n.e(nVar4, 2.0f, androidx.compose.foundation.shape.g.b(4.0f), false, 0L, 0L, 28), androidx.compose.foundation.shape.g.b(4.0f)), in.swiggy.android.widget.menu.error.state.compose.a.b, u0Var);
                        Object objU6 = i0Var4.U();
                        if (objU6 == w0Var3) {
                            objU6 = new in.swiggy.android.widget.meals.compose.factory.f(4);
                            i0Var = i0Var4;
                            i0Var.t0(objU6);
                        } else {
                            i0Var = i0Var4;
                        }
                        q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.k(androidx.compose.ui.semantics.r.b(qVarD4, false, (Function1) objU6), false, null, null, null, function9, 15), 23.0f, 14.0f);
                        z0 z0VarD2 = r.d(gVar3, false);
                        int iHashCode4 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                        q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarL);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function10);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD2, function11);
                        androidx.compose.runtime.j.r(i0Var, kVarM4, function12);
                        androidx.activity.a.u(iHashCode4, i0Var, function13, i0Var, function14);
                        androidx.compose.runtime.j.r(i0Var, qVarD5, function15);
                        String upperCase = str.toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                        i0 i0Var5 = i0Var;
                        x.g(upperCase, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var5, 432, 0, 8152);
                        i0Var4 = i0Var5;
                        z = true;
                        i0Var4.s(true);
                        i0Var4.s(false);
                    }
                    i0Var4.s(z);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            case 5:
                in.swiggy.android.widget.search.error.compose.a aVar2 = (in.swiggy.android.widget.search.error.compose.a) obj4;
                Function0 function16 = (Function0) obj5;
                y yVar3 = (y) obj;
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                yVar3.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= ((i0) mVar4).g(yVar3) ? 4 : 2;
                }
                i0 i0Var6 = (i0) mVar4;
                if (i0Var6.Z(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    androidx.compose.ui.n nVar5 = androidx.compose.ui.n.b;
                    r.a(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.p.d(wVar.a(n2.c(n2.e(nVar5, 1.0f), 0.47f), androidx.compose.ui.b.f6885h), androidx.compose.ui.graphics.i0.b(aVar2.f78117d), u0Var), "disc_error_frame_background"), i0Var6, 0);
                    androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(aVar2.f78115a, i0Var6, 0);
                    q qVarA3 = wVar.a(n2.k(nVar5, yVar3.d()), androidx.compose.ui.b.f6882e);
                    Object objU7 = i0Var6.U();
                    if (objU7 == w0Var3) {
                        objU7 = new p0(22);
                        i0Var6.t0(objU7);
                    }
                    androidx.compose.foundation.p.a(cVarA1, null, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarA3, (Function1) objU7), "disc_error_image"), null, androidx.compose.ui.layout.o.f7679a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var6, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    k0 k0Var = n2.f3607c;
                    androidx.compose.ui.e eVar = androidx.compose.ui.b.n;
                    a0 a0VarA3 = z.a(dVar, eVar, i0Var6, 48);
                    int iHashCode5 = Long.hashCode(i0Var6.T);
                    androidx.compose.runtime.internal.k kVarM5 = i0Var6.m();
                    q qVarD6 = androidx.compose.ui.j.d(i0Var6, k0Var);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function17 = androidx.compose.ui.node.f.b;
                    i0Var6.n0();
                    if (i0Var6.S) {
                        i0Var6.l(function17);
                    } else {
                        i0Var6.w0();
                    }
                    Function2 function18 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var6, a0VarA3, function18);
                    Function2 function19 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var6, kVarM5, function19);
                    Integer numValueOf3 = Integer.valueOf(iHashCode5);
                    Function2 function20 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var6, numValueOf3, function20);
                    Function1 function21 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var6, function21);
                    Function2 function22 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var6, qVarD6, function22);
                    n1.a(i0Var6, n2.c(nVar5, 0.64f));
                    q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar5, 0.8f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    a0 a0VarA4 = z.a(dVar, eVar, i0Var6, 48);
                    int iHashCode6 = Long.hashCode(i0Var6.T);
                    androidx.compose.runtime.internal.k kVarM6 = i0Var6.m();
                    q qVarD7 = androidx.compose.ui.j.d(i0Var6, qVarO);
                    i0Var6.n0();
                    if (i0Var6.S) {
                        i0Var6.l(function17);
                    } else {
                        i0Var6.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var6, a0VarA4, function18);
                    androidx.compose.runtime.j.r(i0Var6, kVarM6, function19);
                    androidx.activity.a.u(iHashCode6, i0Var6, function20, i0Var6, function21);
                    androidx.compose.runtime.j.r(i0Var6, qVarD7, function22);
                    com.facebook.appevents.codeless.i.h(0, i0Var6, null, aVar2.b);
                    com.facebook.appevents.codeless.i.f(48, i0Var6, androidx.compose.foundation.layout.k.o(nVar5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), aVar2.f78116c);
                    com.facebook.appevents.codeless.i.g(aVar2.f78118e, function16, i0Var6, 0);
                    i0Var6.s(true);
                    i0Var6.s(true);
                } else {
                    i0Var6.c0();
                }
                return Unit.f87273a;
            case 6:
                List<in.swiggy.dls.componentkit.orderitemcard.models.g> list = (List) obj4;
                ThemeType themeType = (ThemeType) obj5;
                y yVar4 = (y) obj;
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                yVar4.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= ((i0) mVar5).g(yVar4) ? 4 : 2;
                }
                i0 i0Var7 = (i0) mVar5;
                if (i0Var7.Z(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    Configuration configuration = (Configuration) i0Var7.k(AndroidCompositionLocals_androidKt.f7932a);
                    boolean zD = i0Var7.d(yVar4.d()) | i0Var7.g(configuration);
                    Object objU8 = i0Var7.U();
                    if (zD || objU8 == w0Var3) {
                        float fD2 = yVar4.d() / 7.5f;
                        int i3 = configuration.screenWidthDp;
                        if (i3 <= 320) {
                            f3 = ((androidx.compose.ui.unit.g) kotlin.ranges.r.a(new androidx.compose.ui.unit.g(fD2), new androidx.compose.ui.unit.g(16.2f))).f8729a;
                        } else if (i3 <= 360) {
                            f3 = ((androidx.compose.ui.unit.g) kotlin.ranges.r.a(new androidx.compose.ui.unit.g(fD2), new androidx.compose.ui.unit.g(17.0f))).f8729a;
                        } else {
                            f3 = i3 <= 410 ? ((androidx.compose.ui.unit.g) kotlin.ranges.r.a(new androidx.compose.ui.unit.g(fD2), new androidx.compose.ui.unit.g(19.0f))).f8729a : ((androidx.compose.ui.unit.g) kotlin.ranges.r.a(new androidx.compose.ui.unit.g(fD2), new androidx.compose.ui.unit.g(20.0f))).f8729a;
                        }
                        objU8 = new androidx.compose.ui.unit.g(f3);
                        i0Var7.t0(objU8);
                    }
                    float f9 = ((androidx.compose.ui.unit.g) objU8).f8729a;
                    androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                    q qVarE2 = n2.e(nVar2, 1.0f);
                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3591g, fVar, i0Var7, 54);
                    int iHashCode7 = Long.hashCode(i0Var7.T);
                    androidx.compose.runtime.internal.k kVarM7 = i0Var7.m();
                    q qVarD8 = androidx.compose.ui.j.d(i0Var7, qVarE2);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function23 = androidx.compose.ui.node.f.b;
                    i0Var7.n0();
                    if (i0Var7.S) {
                        i0Var7.l(function23);
                    } else {
                        i0Var7.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var7, i2VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var7, kVarM7, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var7, Integer.valueOf(iHashCode7), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var7, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var7, qVarD8, androidx.compose.ui.node.f.f7794d);
                    i0Var7.j0(-1490241127);
                    for (in.swiggy.dls.componentkit.orderitemcard.models.g gVar4 : list) {
                        if (gVar4 instanceof in.swiggy.dls.componentkit.orderitemcard.models.b) {
                            i0Var7.j0(883060611);
                            in.swiggy.dls.componentkit.orderitemcard.models.b bVar2 = (in.swiggy.dls.componentkit.orderitemcard.models.b) gVar4;
                            if (bVar2.f81369f) {
                                i0Var7.j0(879082257);
                            } else {
                                i0Var7.j0(998320018);
                                com.google.android.gms.ads.y.b(null, bVar2, null, i0Var7, 6);
                            }
                            i0Var7.s(false);
                            i0Var7.s(false);
                        } else if (gVar4 instanceof in.swiggy.dls.componentkit.orderitemcard.models.f) {
                            i0Var7.j0(883437726);
                            t.n(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, i0Var7, null);
                            i0Var7.s(false);
                        } else {
                            if (gVar4 instanceof in.swiggy.dls.componentkit.orderitemcard.models.d) {
                                i0Var7.j0(883529021);
                                com.swiggy.gandalf.widgets.v2.h.v(nVar2, ((in.swiggy.dls.componentkit.orderitemcard.models.d) gVar4).f81373a, i0Var7, false);
                            } else if (gVar4 instanceof in.swiggy.dls.componentkit.orderitemcard.models.c) {
                                i0Var7.j0(883652866);
                                float f10 = f9;
                                org.slf4j.helpers.g.a((in.swiggy.dls.componentkit.orderitemcard.models.c) gVar4, f10, null, themeType, i0Var7, 0);
                                f4 = f10;
                                i0Var7.s(false);
                            } else {
                                f4 = f9;
                                if (gVar4 instanceof in.swiggy.dls.componentkit.orderitemcard.models.e) {
                                    i0Var7.j0(883808083);
                                    androidx.transition.o.c((in.swiggy.dls.componentkit.orderitemcard.models.e) gVar4, f4, null, null, i0Var7, 0);
                                    i0Var7.s(false);
                                } else {
                                    if (!(gVar4 instanceof in.swiggy.dls.componentkit.orderitemcard.models.a)) {
                                        throw defpackage.w.y(998316370, i0Var7, false);
                                    }
                                    i0Var7.j0(883947955);
                                    i0Var7.j0(879082257);
                                    i0Var7.s(false);
                                    i0Var7.s(false);
                                }
                            }
                            f9 = f4;
                        }
                        f4 = f9;
                        f9 = f4;
                    }
                    i0Var7.s(false);
                    i0Var7.s(true);
                } else {
                    i0Var7.c0();
                }
                return Unit.f87273a;
            default:
                coil3.svg.internal.a.n((Function1) obj5, obj4, (CoroutineContext) obj3);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ i(int i2, Object obj, Object obj2) {
        this.f71295a = i2;
        this.b = obj;
        this.f71296c = obj2;
    }
}
