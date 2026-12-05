package in.swiggy.android.imshoppinglist.shoppingListV2.popup;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.menu.header.a0;
import in.swiggy.android.menu.header.l0;
import in.swiggy.android.menu.header.m;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.menucommons.datamodel.k0;
import in.swiggy.android.menucommons.datamodel.n;
import in.swiggy.android.menucommons.datamodel.y;
import in.swiggy.android.menupage.viewmodel.s;
import in.swiggy.android.menupage.viewmodel.v;
import in.swiggy.android.mxn.grid.viewmodels.w;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.OverlayIcon;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.menu.header.model.HeaderDescriptionSuffix;
import in.swiggy.android.tejas.feature.offers.PostableOfferRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53165a;
    public Object b;

    public /* synthetic */ g(Object obj, int i2) {
        this.f53165a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        List offerIds;
        String str;
        a0 a0VarW3;
        m mVarA;
        in.swiggy.android.analytics.gtm.c cVarT;
        String str2;
        String str3;
        Function0 function0;
        CTA cta;
        CTA cta2;
        CTA cta3;
        String type;
        int i2 = this.f53165a;
        String str4 = "";
        in.swiggy.android.menupage.subpages.outletselector.fragment.navigation.b bVar = in.swiggy.android.menupage.subpages.outletselector.fragment.navigation.b.f56610a;
        switch (i2) {
            case 0:
                in.swiggy.dls.componentkit.snackbar.helpers.e eVar = (in.swiggy.dls.componentkit.snackbar.helpers.e) ((Ref$ObjectRef) this.b).f87429a;
                if (eVar != null) {
                    eVar.b();
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.dls.componentkit.snackbar.helpers.e eVar2 = ((in.swiggy.android.imshoppinglist.shoppingListV2.toast.a) this.b).b;
                if (eVar2 != null) {
                    eVar2.b();
                }
                return Unit.f87273a;
            case 2:
                ((in.swiggy.android.instamart_widgets.pdp.offerpanel.a) this.b).a();
                return null;
            case 3:
                ((in.swiggy.android.instamart_widgets.userpasswidget.f) this.b).U3();
                return null;
            case 4:
                ((in.swiggy.android.instamart_widgets.pdp.offerpanel.j) this.b).a();
                return null;
            case 5:
                in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVar = (in.swiggy.android.instamart_widgets.pdp.productdetailscta.a) this.b;
                ObservableBoolean observableBoolean = aVar.f54831f;
                ObservableBoolean observableBoolean2 = aVar.f54830e;
                if (!aVar.f54832g.b) {
                    if (observableBoolean2.b && !observableBoolean.b) {
                        aVar.f54829d.invoke("click-collapse", "Hide product details");
                    }
                    observableBoolean2.f(!observableBoolean2.b);
                    aVar.f54827a.invoke(Boolean.valueOf(observableBoolean2.b), Boolean.valueOf(observableBoolean.b));
                }
                return null;
            case 6:
                ((in.swiggy.android.instamart_widgets.generated.callback.a) this.b).a();
                return null;
            case 7:
                in.swiggy.android.instamartcommons.imReels.fragment.k kVar = ((in.swiggy.android.instamartcommons.databinding.g) this.b).z;
                if (kVar != null) {
                    kVar.D.f(false);
                    kVar.Z3();
                }
                return null;
            case 8:
                in.swiggy.android.menu.category.h hVar = (in.swiggy.android.menu.category.h) this.b;
                if (hVar.W3()) {
                    HeaderDescriptionSuffix headerDescriptionSuffix = hVar.C;
                    if (headerDescriptionSuffix == null || (offerIds = headerDescriptionSuffix.getOfferIds()) == null) {
                        offerIds = EmptyList.f87280a;
                    }
                    h1 h1Var = hVar.s;
                    if (h1Var == null) {
                        Intrinsics.l("metaRestaurantData");
                        throw null;
                    }
                    Restaurant restaurantA = h1Var.a();
                    if (restaurantA != null && (str = restaurantA.mId) != null) {
                        str4 = str;
                    }
                    PostableOfferRequest postableOfferRequest = new PostableOfferRequest(str4, 4, offerIds);
                    dagger.a aVar2 = hVar.q;
                    if (aVar2 == null) {
                        Intrinsics.l("menuClickNavigationService");
                        throw null;
                    }
                    ((in.swiggy.android.menu.impl.a) aVar2.get()).f56022a.setValue(new in.swiggy.android.commons.utils.l(new y(postableOfferRequest)));
                    String strB0 = CollectionsKt.b0(offerIds, ",", null, null, null, 62);
                    in.swiggy.android.analytics.interfaces.a aVar3 = hVar.r;
                    if (aVar3 == null) {
                        Intrinsics.l("eventHandler");
                        throw null;
                    }
                    in.swiggy.android.analytics.gtm.c cVarQ = aVar3.q("menu", "click-menu-category-learn-more", "", "", strB0);
                    in.swiggy.android.analytics.interfaces.a aVar4 = hVar.r;
                    if (aVar4 == null) {
                        Intrinsics.l("eventHandler");
                        throw null;
                    }
                    aVar4.d(cVarQ);
                }
                return null;
            case 9:
                in.swiggy.android.menu.tabsection.a aVar5 = (in.swiggy.android.menu.tabsection.a) this.b;
                ObservableInt observableInt = aVar5.f56030i;
                int i3 = observableInt.b;
                observableInt.f(aVar5.f56028g);
                aVar5.f56033l.invoke(aVar5);
                ObservableInt observableInt2 = aVar5.f56029h;
                int i4 = observableInt2.b;
                observableInt2.f(aVar5.f56028g);
                int i5 = aVar5.f56028g;
                if (i4 == i5 && i3 != i5) {
                    observableInt2.b();
                }
                String str5 = aVar5.f56026e;
                str5.getClass();
                String strM = androidx.camera.core.impl.utils.executor.i.m(androidx.camera.core.impl.utils.executor.i.k("{}", "category_name", str5), "sub_category_name", "");
                in.swiggy.android.analytics.interfaces.a aVar6 = aVar5.f56031j;
                Object obj = aVar5.f56025d;
                if (obj == null) {
                    obj = 0;
                }
                aVar5.f56031j.d(aVar6.f(aVar5.f56032k, "menu", "click-side-bar", obj.toString(), strM));
                return null;
            case 10:
                in.swiggy.android.menu.category.j jVar = (in.swiggy.android.menu.category.j) this.b;
                boolean z = !jVar.f55703g;
                jVar.f55703g = z;
                jVar.r.f(z);
                in.swiggy.android.listingkit.handlers.a aVar7 = jVar.f55706j;
                if (aVar7 != null) {
                    aVar7.Q0(jVar.f55700d);
                }
                return null;
            case 11:
                l0 l0Var = ((in.swiggy.android.menu.databinding.a0) this.b).R;
                if (l0Var != null && (a0VarW3 = l0Var.W3()) != null && (mVarA = a0VarW3.a()) != null) {
                    String str6 = mVarA.f55926e;
                    ArrayList arrayList = mVarA.f55931j;
                    Restaurant restaurant = mVarA.f55928g;
                    if (!mVarA.f55930i.isEmpty()) {
                        in.swiggy.android.analytics.interfaces.a aVar8 = mVarA.f55924c;
                        String str7 = restaurant.mId;
                        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(arrayList);
                        strC.getClass();
                        aVar8.d(aVar8.i("menu", "click-menu-badge", str7, "9999", strC, p0.e(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str6 == null ? "null" : str6))));
                        if (!arrayList.isEmpty()) {
                            mVarA.f55925d.f56022a.setValue(new in.swiggy.android.commons.utils.l(new n(restaurant.mId, str6, arrayList)));
                        }
                    }
                }
                return null;
            case 12:
                ((in.swiggy.android.menupage.subpages.outletselector.fragment.viewmodels.a) this.b).t.setValue(new in.swiggy.android.commons.utils.l(bVar));
                return null;
            case 13:
                ((in.swiggy.android.mvvm.viewmodels.l) this.b).D4();
                return null;
            case 14:
                s sVar = (s) this.b;
                sVar.B2.f(true);
                sVar.Y4().f56023c.f(true);
                in.swiggy.android.menupage.viewmodel.d dVar = sVar.M4;
                dVar.u.f(0);
                dVar.u.b();
                sVar.y4().n.f(false);
                return null;
            case 15:
                in.swiggy.android.menu.impl.a aVar9 = ((in.swiggy.android.menupage.widgetviewmodel.f) this.b).f57017i;
                if (aVar9 != null) {
                    aVar9.f56022a.setValue(new in.swiggy.android.commons.utils.l(k0.f56074a));
                    return null;
                }
                Intrinsics.l("menuClickNavigationService");
                throw null;
            case 16:
                ((v) this.b).b4();
                return null;
            case 17:
                in.swiggy.android.feature.menuv2.viewmodel.d dVar2 = (in.swiggy.android.feature.menuv2.viewmodel.d) this.b;
                in.swiggy.android.analytics.interfaces.a aVarB4 = dVar2.b4();
                Map map = dVar2.Q;
                String str8 = "-";
                if (map == null || map.isEmpty()) {
                    in.swiggy.android.analytics.interfaces.a aVarB5 = dVar2.b4();
                    Restaurant restaurant2 = dVar2.L;
                    if (restaurant2 != null && (str2 = restaurant2.mId) != null) {
                        str8 = str2;
                    }
                    cVarT = aVarB5.t("menu", "click-toast-cart-reject", str8, 9999);
                } else {
                    in.swiggy.android.analytics.interfaces.a aVarB6 = dVar2.b4();
                    Restaurant restaurant3 = dVar2.L;
                    cVarT = aVarB6.v(9999, "menu", "click-toast-cart-reject", (restaurant3 == null || (str3 = restaurant3.mId) == null) ? "-" : str3, dVar2.Q);
                }
                aVarB4.d(cVarT);
                dVar2.x.f56022a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.menucommons.datamodel.d.f56049a));
                return null;
            case 18:
                in.swiggy.android.menupage.subpages.outletselector.viewmodels.c cVar = (in.swiggy.android.menupage.subpages.outletselector.viewmodels.c) this.b;
                int i6 = cVar.f56642e;
                MutableLiveData mutableLiveData = cVar.f56644g;
                if (i6 == 0) {
                    mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(bVar));
                } else {
                    String str9 = cVar.f56641d.mId;
                    str9.getClass();
                    mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menupage.subpages.outletselector.fragment.navigation.c(str9, i6)));
                }
                Map map2 = cVar.f56649l;
                cVar.f56645h.d((map2 == null || map2.isEmpty()) ? cVar.f56645h.f(cVar.f56642e, cVar.f56647j, "click-multi-outlet-selector", cVar.f56646i, cVar.R3()) : cVar.f56645h.s(cVar.f56647j, "click-multi-outlet-selector", cVar.f56646i, cVar.f56642e, cVar.R3(), cVar.f56649l));
                return null;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.menupage.subpages.outletselector.viewmodels.a aVar10 = (in.swiggy.android.menupage.subpages.outletselector.viewmodels.a) this.b;
                aVar10.f56638f.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menupage.subpages.outletselector.fragment.navigation.d(aVar10.f56639g)));
                return null;
            case 20:
                in.swiggy.android.doutils.viewmodels.b bVar2 = ((in.swiggy.android.mndutils.databinding.b) this.b).B;
                if (bVar2 != null && (function0 = bVar2.f47384i) != null) {
                    function0.invoke();
                }
                return null;
            case 21:
                in.swiggy.android.mxn.grid.viewmodels.footer.a aVar11 = (in.swiggy.android.mxn.grid.viewmodels.footer.a) this.b;
                SearchLabel searchLabel = aVar11.o;
                AnalyticsData analyticsData = aVar11.p;
                aVar11.Z0(analyticsData != null ? analyticsData.getExtraData() : null);
                String type2 = (searchLabel == null || (cta2 = searchLabel.getCta()) == null) ? null : cta2.getType();
                String link = (searchLabel == null || (cta = searchLabel.getCta()) == null) ? null : cta.getLink();
                if (type2 != null && link != null) {
                    aVar11.f59589m.invoke(type2, link, null);
                }
                return null;
            case 22:
                in.swiggy.android.mxn.grid.viewmodels.m mVar = (in.swiggy.android.mxn.grid.viewmodels.m) this.b;
                mVar.getClass();
                mVar.Z0(null);
                OverlayIcon overlayIcon = mVar.f59648k.getOverlayIcon();
                if (overlayIcon != null && (cta3 = overlayIcon.getCta()) != null) {
                    in.swiggy.android.listingkit.interfaces.k.v(mVar.g2, cta3.getType(), cta3.getLink(), null, 4);
                }
                return null;
            case 23:
                in.swiggy.android.mxn.instamart.grid.viewModel.marker.d dVar3 = (in.swiggy.android.mxn.instamart.grid.viewModel.marker.d) this.b;
                int i7 = dVar3.f59844d;
                ObservableArrayList observableArrayList = dVar3.f59847g;
                if (observableArrayList != null) {
                    dVar3.I0(o0.b(new Pair("halfcard", "true")), false);
                    dVar3.f59849i.invoke(Integer.valueOf(i7));
                    observableArrayList.clear();
                    observableArrayList.addAll(dVar3.F0());
                    dVar3.f59846f.f(dVar3.v);
                } else {
                    dVar3.I0(o0.b(new Pair("halfcard", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)), false);
                    dVar3.f59848h.invoke("OPEN_GRID_MARKER_BOTTOM_SHEET", null, p0.e(new Pair("grid_marker_position", Integer.valueOf(i7))), null);
                }
                return null;
            case 24:
                ((in.swiggy.android.mxn.instamart.pathways.d) this.b).R3();
                return null;
            case 25:
                ((in.swiggy.android.mxn.grid.viewmodels.remotelottie.e) this.b).onClick();
                return null;
            case 26:
                ((in.swiggy.android.mxn.grid.viewmodels.remotelottie.f) this.b).onClick();
                return null;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((in.swiggy.android.rive.e) this.b).onClick();
                return null;
            case 28:
                in.swiggy.android.mxn.feature.home.stores.a aVar12 = (in.swiggy.android.mxn.feature.home.stores.a) this.b;
                aVar12.Z0((Map) aVar12.P.getF87262a());
                in.swiggy.android.tejas.feature.home.grid.model.stores.h hVar2 = aVar12.f59010k;
                CTA cta4 = hVar2.getCta();
                if (cta4 != null && (type = cta4.getType()) != null) {
                    in.swiggy.android.mxn.grid.basevm.c cVar2 = aVar12.o;
                    CTA cta5 = hVar2.getCta();
                    cVar2.invoke(type, cta5 != null ? cta5.getLink() : null, null);
                }
                return null;
            default:
                ((w) this.b).onClick();
                return null;
        }
    }

    public /* synthetic */ g(int i2) {
        this.f53165a = i2;
    }
}
