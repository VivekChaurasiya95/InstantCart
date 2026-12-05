package in.swiggy.android.dochatbot.databinding;

import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableField;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.common.collect.ImmutableSet;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.SwiggyEditTextView;
import in.swiggy.android.dochatbot.viewmodels.x;
import in.swiggy.android.feature.scratchCards.ui.p;
import in.swiggy.android.imPdp.viewmodels.u;
import in.swiggy.android.instamart.discovery.landing.compose.screen.f1;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.menu.header.t;
import in.swiggy.android.nux.databinding.c0;
import in.swiggy.android.nux.databinding.n;
import in.swiggy.android.nux.loginsignup.e0;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarType;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.feature.menu.IMenuListingAPI;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.grid.compose.i1;
import in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem;
import in.swiggy.dls.componentkit.coupons.ui.CouponCardViewV2;
import in.swiggy.dls.componentkit.nuggets.logocard.LogoChicletCard;
import in.swiggy.dls.do_component_kit.digitalMenuMasthead.ui.DoMenuMastheadView;
import in.swiggy.dls.do_component_kit.offerwidget.v1.OfferItemV1;
import in.swiggy.dls.im.componentkit.items.d1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.b0;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements androidx.databinding.i, in.swiggy.android.bottombar.f, in.swiggy.android.dls.imageloading.b, d1, in.swiggy.android.menucommons.intefaces.d, in.swiggy.dls.im.componentkit.stackedWidget.b, in.swiggy.android.commonsui.ui.fragment.f, in.swiggy.android.commonsui.ui.fragment.g, in.swiggy.android.dls.imageloading.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45515a;
    public Object b;

    public b(int i2) {
        this.f45515a = i2;
        switch (i2) {
            case 20:
                this.b = new Random(System.currentTimeMillis());
                break;
        }
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        switch (this.f45515a) {
            case 25:
                ((BaseAddressSelectorItem) this.b).getSwiggyOneInfoIvBinding().setVisibility(8);
                break;
            case 26:
                CouponCardViewV2 couponCardViewV2 = (CouponCardViewV2) this.b;
                Drawable drawable = couponCardViewV2.getContext().getDrawable(in.swiggy.dls.componentkit.f.dls_ck_item_view_background);
                ShapeableImageView shapeableImageView = (ShapeableImageView) couponCardViewV2.f80311a.f80487l;
                androidx.work.impl.utils.a.q(shapeableImageView, false);
                shapeableImageView.setImageDrawable(drawable);
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                LogoChicletCard logoChicletCard = (LogoChicletCard) this.b;
                logoChicletCard.getLogoImage().setImageDrawable(com.bumptech.glide.e.q(logoChicletCard.getContext(), in.swiggy.dls.componentkit.f.dls_ck_logo_card_image_placeholder));
                break;
            case 28:
                DoMenuMastheadView doMenuMastheadView = (DoMenuMastheadView) this.b;
                int i2 = DoMenuMastheadView.f82683d;
                doMenuMastheadView.a();
                break;
            default:
                ((OfferItemV1) this.b).f83043c.setBackground(null);
                break;
        }
    }

    @Override // in.swiggy.dls.im.componentkit.stackedWidget.b
    public void a(boolean z) {
        if (z) {
            in.swiggy.android.mxn.feature.stackedwidget.tabs.i iVar = (in.swiggy.android.mxn.feature.stackedwidget.tabs.i) this.b;
            iVar.f59261f.invoke(iVar.f59257a.getId());
        }
    }

    @Override // androidx.databinding.i
    public void b() {
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableField observableField4;
        switch (this.f45515a) {
            case 0:
                d dVar = (d) this.b;
                String strS = com.bumptech.glide.d.S(dVar.x);
                x xVar = dVar.C;
                if (xVar != null && (observableField = xVar.W) != null) {
                    observableField.f(strS);
                    break;
                }
                break;
            case 10:
                in.swiggy.android.mxn.databinding.g gVar = (in.swiggy.android.mxn.databinding.g) this.b;
                boolean zIsChecked = gVar.L.isChecked();
                in.swiggy.android.mxn.feature.home.video.f fVar = gVar.O;
                if (fVar != null) {
                    fVar.H.f(zIsChecked);
                }
                break;
            case 12:
                n nVar = (n) this.b;
                String strS2 = com.bumptech.glide.d.S(nVar.z);
                in.swiggy.android.nux.login.f fVar2 = nVar.M;
                if (fVar2 != null && (observableField2 = fVar2.g1) != null) {
                    observableField2.f(strS2);
                    break;
                }
                break;
            case 13:
                c0 c0Var = (c0) this.b;
                String strS3 = com.bumptech.glide.d.S(c0Var.F);
                e0 e0Var = c0Var.J;
                if (e0Var != null && (observableField3 = e0Var.Y) != null) {
                    observableField3.f(strS3);
                    break;
                }
                break;
            default:
                in.swiggy.android.food.databinding.i iVar = (in.swiggy.android.food.databinding.i) this.b;
                String strS4 = com.bumptech.glide.d.S((SwiggyEditTextView) iVar.B);
                in.swiggy.android.searchresults.instamartfeedback.d dVar2 = (in.swiggy.android.searchresults.instamartfeedback.d) iVar.F;
                if (dVar2 != null && (observableField4 = dVar2.n) != null) {
                    observableField4.f(strS4);
                    break;
                }
                break;
        }
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void c() {
        ((in.swiggy.android.feature.collection.compose.b) this.b).invoke();
    }

    public String d(in.swiggy.android.widget.compact.item.compose.factory.h hVar, String str) {
        String context;
        String str2;
        AnalyticsData analyticsData = hVar.f69675d;
        Restaurant restaurant = hVar.f69674c;
        if (analyticsData == null || (context = analyticsData.getContext()) == null) {
            context = "{}";
        }
        String strB = in.swiggy.android.searchutils.c.b(context, "adFlag", String.valueOf(restaurant.isPromoted));
        String str3 = hVar.b.getMenuItem().mImagePath;
        String strD = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.e(in.swiggy.android.searchutils.c.f(in.swiggy.android.searchutils.c.a(strB, !(str3 == null || str3.length() == 0)), str), String.valueOf(hVar.f69677f)), "source_item_id", hVar.f69679h), "source_item_section", hVar.f69678g), "section", "cross sell");
        ArrayList arrayListB = ((in.swiggy.android.mndutils.n) this.b).d(restaurant).getCart().B();
        ArrayList arrayList = new ArrayList(b0.q(arrayListB, 10));
        Iterator it = arrayListB.iterator();
        while (it.hasNext()) {
            arrayList.add(((MenuItemInCart) it.next()).m().mId);
        }
        String strD2 = in.swiggy.android.searchutils.c.d(strD, "soft_cart_items", arrayList.toString());
        String str4 = restaurant.mId;
        str4.getClass();
        String strD3 = in.swiggy.android.searchutils.c.d(strD2, "restaurantid", str4);
        Map map = hVar.f69681j;
        if (map != null && (str2 = (String) map.get("tab_name")) != null) {
            strD3 = in.swiggy.android.searchutils.c.d(strD3, "tab_name", str2);
        }
        String str5 = hVar.f69684m;
        if (str5 == null) {
            str5 = "";
        }
        String strD4 = in.swiggy.android.searchutils.c.d(strD3, "rig_title", str5);
        String str6 = hVar.f69680i;
        if (str6 != null) {
            strD4 = in.swiggy.android.searchutils.c.d(strD4, "requestId", str6);
        }
        String str7 = hVar.f69683l;
        return str7 != null ? in.swiggy.android.searchutils.c.d(strD4, "widget_name", str7) : strD4;
    }

    public boolean f() {
        return ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) ((dagger.a) this.b).get())).a("enable_android_titlebar", com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
    }

    public h0 g(ListingCardEntity listingCardEntity, int i2, String str, MapBuilder mapBuilder, Map map, Function0 function0, HashMap map2, ArrayList arrayList, f1 f1Var, boolean z) {
        Object next;
        kotlinx.collections.immutable.b bVar;
        listingCardEntity.getClass();
        str.getClass();
        function0.getClass();
        arrayList.getClass();
        Iterator it = ((Set) this.b).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((in.swiggy.android.widget.compose.kit.f) next).a().contains(q.a(listingCardEntity.getClass())));
        in.swiggy.android.widget.compose.kit.f fVar = (in.swiggy.android.widget.compose.kit.f) next;
        if (fVar != null) {
            h0 h0VarC = fVar.c(listingCardEntity, new in.swiggy.android.widget.compose.kit.h(i2, 0, str, false, map, map2, function0, null, null, mapBuilder, BusinessLine.Instamart, null, null, false, false, null, null, null, arrayList, f1Var, z ? 76.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 18872714));
            if (h0VarC != null) {
                Object value = h0VarC.f69889a.getValue();
                i1 i1Var = value instanceof i1 ? (i1) value : null;
                boolean zIsEmpty = true;
                if (i1Var != null && (bVar = i1Var.f71620d) != null) {
                    zIsEmpty = true ^ bVar.isEmpty();
                }
                if (zIsEmpty) {
                    return h0VarC;
                }
            }
        }
        return null;
    }

    @Override // in.swiggy.android.bottombar.f
    public void h(in.swiggy.android.bottombar.j jVar, int i2, in.swiggy.android.bottombar.j jVar2) {
        in.swiggy.android.composer.feature.referral.ui.e0 e0Var = new in.swiggy.android.composer.feature.referral.ui.e0((in.swiggy.android.feature.bottombar.l1bottombar.e) this.b, jVar, i2, 8);
        if (jVar == null || jVar2 == null) {
            return;
        }
        e0Var.invoke(jVar, jVar2);
    }

    @Override // in.swiggy.android.bottombar.f
    public void i(in.swiggy.android.bottombar.j jVar, int i2, in.swiggy.android.bottombar.j jVar2) {
        Map<String, String> mapC;
        AnalyticsData analyticsData;
        in.swiggy.android.feature.bottombar.l1bottombar.e eVar = (in.swiggy.android.feature.bottombar.l1bottombar.e) this.b;
        BottomBarType bottomBarType = jVar != null ? jVar.s : null;
        if (jVar == null || (analyticsData = jVar.B) == null || (mapC = analyticsData.getExtraData()) == null) {
            mapC = p0.c();
        }
        HashMap mapD = eVar.d(bottomBarType, mapC);
        if ((jVar != null ? jVar.s : null) == BottomBarType.TYPE_FULL_IMAGE) {
            String str = jVar.f30806d;
            if (str == null) {
                str = "";
            }
            mapD.put("asset_id", str);
        }
        in.swiggy.android.composer.feature.referral.ui.e0 e0Var = new in.swiggy.android.composer.feature.referral.ui.e0(eVar, i2, mapD, 7);
        if (jVar == null || jVar2 == null) {
            return;
        }
        e0Var.invoke(jVar, jVar2);
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        switch (this.f45515a) {
            case 26:
                androidx.work.impl.utils.a.q((ShapeableImageView) ((CouponCardViewV2) this.b).f80311a.f80487l, false);
                break;
        }
    }

    @Override // in.swiggy.dls.im.componentkit.items.d1
    public void k() {
        String itemId;
        String strC;
        u uVar = (u) this.b;
        Variation variationP4 = uVar.p4();
        if (variationP4 == null || (itemId = variationP4.getItemId()) == null) {
            itemId = "";
        }
        try {
            Pair pair = new Pair("itemId", itemId);
            in.swiggy.android.instamart.repository.k kVarR4 = uVar.r4();
            StoreType storeType = StoreType.PRIMARY;
            String strF = kVarR4.f(storeType);
            if (strF == null) {
                strF = uVar.q4(storeType);
            }
            Pair pair2 = new Pair("storeId", strF);
            in.swiggy.android.instamart.repository.k kVarR5 = uVar.r4();
            StoreType storeType2 = StoreType.SECONDARY;
            String strF2 = kVarR5.f(storeType2);
            if (strF2 == null) {
                strF2 = uVar.q4(storeType2);
            }
            strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.i(pair, pair2, new Pair("secondaryStoreId", strF2)));
        } catch (Exception e2) {
            w.g(e2.getMessage());
            strC = null;
        }
        HashMap map = new HashMap();
        ArrayList arrayList = uVar.Y1;
        if (arrayList != null) {
            x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, arrayList, map, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
        }
        map.put("bl", "IM");
        in.swiggy.android.analytics.gtm.c cVarS = uVar.k().s("store-item-view-instamart", "item-play-video", "-", 9999, strC, map);
        if (cVarS != null) {
            uVar.k().a(cVarS);
        }
        Variation variationP5 = uVar.p4();
        if (variationP5 != null) {
            in.swiggy.android.widget.instamart.item.kit.analytics.b bVar = uVar.u;
            if (bVar == null) {
                Intrinsics.l("videoAnalyticsHandler");
                throw null;
            }
            String itemId2 = variationP5.getItemId();
            dagger.a aVar = uVar.F;
            if (aVar == null) {
                Intrinsics.l("searchDataRepository");
                throw null;
            }
            ((in.swiggy.android.instamart.repository.g) aVar.get()).a();
            bVar.c(itemId2, u.S3(uVar));
        }
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.g
    public void l() {
        m mVar = (m) this.b;
        if (mVar.x()) {
            kotlin.k kVar = Result.b;
            mVar.resumeWith(Boolean.FALSE);
        }
    }

    @Override // in.swiggy.dls.im.componentkit.items.d1
    public void o() {
        u uVar = (u) this.b;
        Variation variationP4 = uVar.p4();
        if (variationP4 != null) {
            in.swiggy.android.widget.instamart.item.kit.analytics.b bVar = uVar.u;
            if (bVar == null) {
                Intrinsics.l("videoAnalyticsHandler");
                throw null;
            }
            String itemId = variationP4.getItemId();
            dagger.a aVar = uVar.F;
            if (aVar == null) {
                Intrinsics.l("searchDataRepository");
                throw null;
            }
            ((in.swiggy.android.instamart.repository.g) aVar.get()).a();
            bVar.b(itemId, u.S3(uVar));
        }
    }

    @Override // in.swiggy.android.menucommons.intefaces.d
    public void q(int i2, String str) {
        String str2;
        String str3;
        str.getClass();
        t tVar = (t) this.b;
        tVar.a4(str, "store-selector");
        in.swiggy.android.analytics.interfaces.a aVarK = tVar.k();
        Restaurant restaurant = tVar.f55997d;
        tVar.k().d(aVarK.i("menu", "click-outlet-dropdown", restaurant.mId, "", tVar.X3(false), tVar.f55998e));
        String str4 = restaurant.mId;
        str4.getClass();
        Integer numValueOf = Integer.valueOf(Integer.parseInt(str4));
        Map map = tVar.f55998e;
        tVar.k().k(new in.swiggy.android.analytics.attribution.b("outlet_selector", "outlet", restaurant.mId, (String) null, new in.swiggy.android.analytics.attribution.a(null, null, numValueOf, null, null, null, null, null, null, (map == null || (str3 = (String) map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID)) == null) ? "null" : str3, (map == null || (str2 = (String) map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID)) == null) ? "null" : str2, null, null, null, 14843), 32));
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void s(Drawable drawable) {
        ((p) this.b).h4(drawable);
    }

    public void t() {
        in.swiggy.android.commons.utils.e0 e0Var = (in.swiggy.android.commons.utils.e0) this.b;
        if (e0Var != null) {
            e0Var.run();
        }
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void u() {
        int iIntValue = in.swiggy.android.commonsui.ui.h.red_placeholder;
        Integer num = com.bumptech.glide.d.f14991h;
        if (num != null) {
            iIntValue = num.intValue();
        }
        p pVar = (p) this.b;
        pVar.h4(pVar.f50125f.f(iIntValue));
    }

    public double v() {
        double dNextGaussian = ((Random) this.b).nextGaussian() / 3.0d;
        return (dNextGaussian <= -1.0d || dNextGaussian >= 1.0d) ? v() : dNextGaussian;
    }

    public int w(int i2, int i3, boolean z) {
        int i4 = i3 - i2;
        return (z ? (int) (Math.abs(v()) * ((double) (i4 + 1))) : ((Random) this.b).nextInt(i4 + 1)) + i2;
    }

    private final void m() {
    }

    private final void n() {
    }

    private final void p() {
    }

    private final void r() {
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void e() {
    }

    public b(dagger.a aVar) {
        this.f45515a = 19;
        aVar.getClass();
        this.b = aVar;
    }

    public b(IMenuListingAPI iMenuListingAPI) {
        this.f45515a = 8;
        iMenuListingAPI.getClass();
        this.b = iMenuListingAPI;
    }

    public /* synthetic */ b(Object obj, int i2) {
        this.f45515a = i2;
        this.b = obj;
    }

    public b(IFeatureFlags iFeatureFlags) {
        this.f45515a = 16;
        iFeatureFlags.getClass();
        this.b = iFeatureFlags;
    }

    public b(ImmutableSet immutableSet) {
        this.f45515a = 6;
        immutableSet.getClass();
        this.b = immutableSet;
    }

    public b(in.swiggy.android.feature.collection.compose.b bVar, in.swiggy.android.mxn.grid.nativemxn.i iVar) {
        this.f45515a = 14;
        this.b = bVar;
    }
}
