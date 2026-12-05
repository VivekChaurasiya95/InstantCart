package in.swiggy.android.mxn.feature.dineout.entityTile.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.h3;
import androidx.compose.runtime.h1;
import androidx.databinding.ObservableField;
import androidx.databinding.i;
import androidx.work.impl.model.p;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.facebook.appevents.iap.t;
import com.facebook.appevents.j;
import com.google.android.gms.maps.l;
import in.swiggy.android.commons.liteListing.h;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mxn.databinding.r1;
import in.swiggy.android.nux.databinding.c0;
import in.swiggy.android.nux.databinding.n;
import in.swiggy.android.nux.loginsignup.e0;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remoterive.RiveEventAction;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.r;
import in.swiggy.dls.componentkit.deals.DealInfoCard;
import in.swiggy.dls.componentkit.ratingbar.CustomRatingBar;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestaurantListItem;
import in.swiggy.dls.do_component_kit.databinding.e1;
import in.swiggy.dls.do_component_kit.digitalMenuMasthead.ui.DoMenuMastheadView;
import in.swiggy.dls.do_component_kit.offerwidget.v2.AddonOfferItemV2;
import in.swiggy.dls.do_component_kit.offerwidget.v3.DineCashOfferItem;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import kotlinx.datetime.internal.format.k;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements in.swiggy.android.dls.imageloading.f, i, in.swiggy.android.dls.imageloading.b, in.swiggy.android.rive.g, in.swiggy.android.payment.utility.a, in.swiggy.android.dls.imageloading.c, rx.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58516a;
    public final Object b;

    public g(in.swiggy.klytics.model.input.c cVar) {
        this.f58516a = 19;
        this.b = new in.swiggy.klytics.transformer.c(0);
        in.swiggy.klytics.singleton.a.b = cVar.f84629a;
        l lVar = new l();
        lVar.f21193a = new co.touchlab.kermit.e(null);
        lVar.b = new co.touchlab.kermit.e(null);
        lVar.f21194c = new co.touchlab.kermit.e(null);
        lVar.f21195d = new co.touchlab.kermit.e("");
        lVar.f21196e = new co.touchlab.kermit.e("");
        lVar.f21197f = new co.touchlab.kermit.e("");
        lVar.f21198g = new co.touchlab.kermit.e("");
        lVar.f21199h = new co.touchlab.kermit.e("");
        lVar.f21200i = new co.touchlab.kermit.e(null);
        in.swiggy.klytics.singleton.a.f84653c = lVar;
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        int i2 = this.f58516a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((LargeEntityTileWidget) obj).b.B.setStrokeWidth(0);
                break;
            case 14:
                ((DealInfoCard) obj).f80834a.w.setImageDrawable(null);
                break;
            case 15:
                ((RestaurantListItem) obj).f81838a.f80401m.setVisibility(8);
                break;
            case 16:
                e1 e1Var = ((DoMenuMastheadView) obj).f82684a;
                e1Var.z.setVisibility(8);
                e1Var.y.setVisibility(8);
                break;
            case 17:
                ((AddonOfferItemV2) obj).f83074d.setBackground(null);
                break;
            default:
                ((DineCashOfferItem) obj).f83145e.setImageDrawable(null);
                break;
        }
    }

    @Override // in.swiggy.android.rive.g
    public void Q(RiveEventAction riveEventAction) {
        Map<String, String> extraData;
        String screenName;
        String clickObjectName;
        String value;
        String context;
        Integer position;
        in.swiggy.android.rive.e eVar = (in.swiggy.android.rive.e) this.b;
        AnalyticsData analytics = riveEventAction.getAnalytics();
        LinkedHashMap linkedHashMapS = p0.s(eVar.R0());
        if (analytics == null || (extraData = analytics.getExtraData()) == null) {
            AnalyticsData analyticsData = eVar.y;
            extraData = analyticsData != null ? analyticsData.getExtraData() : null;
            if (extraData == null) {
                extraData = p0.c();
            }
        }
        linkedHashMapS.putAll(extraData);
        if (eVar.c0) {
            linkedHashMapS.put("motionSensorEnabled", "true");
        }
        Map map = eVar.v;
        BusinessLine businessLine = eVar.s;
        int i2 = eVar.f69576h;
        int i3 = eVar.t;
        int i4 = eVar.u;
        GridItemOrdering gridItemOrdering = eVar.w;
        if (gridItemOrdering == null) {
            gridItemOrdering = GridItemOrdering.COLUMN_WISE;
        }
        in.swiggy.android.dovoucher.di.a.C(linkedHashMapS, map, businessLine, i2, i3, i4, gridItemOrdering, eVar.x);
        in.swiggy.android.analytics.interfaces.a aVar = eVar.f69570a;
        if (analytics == null || (screenName = analytics.getScreenName()) == null) {
            screenName = eVar.p;
        }
        if (analytics == null || (clickObjectName = analytics.getClickObjectName()) == null) {
            clickObjectName = eVar.f69573e;
        }
        if ((analytics == null || (value = analytics.getValue()) == null) && (value = eVar.f69574f) == null) {
            value = "-";
        }
        int iIntValue = (analytics == null || (position = analytics.getPosition()) == null) ? eVar.f69576h : position.intValue();
        if (analytics == null || (context = analytics.getContext()) == null) {
            context = eVar.f69575g;
        }
        eVar.f69570a.d(aVar.s(screenName, clickObjectName, value, iIntValue, context, linkedHashMapS));
        CTA action = riveEventAction.getAction();
        if (action == null || StringsKt.T(action.getType())) {
            return;
        }
        eVar.n.invoke(action.getType(), action.getLink(), null, eVar.P0(linkedHashMapS));
    }

    @Override // in.swiggy.android.dls.imageloading.c
    public void R(String str, in.swiggy.android.dls.imageloading.b bVar) {
        int resourceId;
        str.getClass();
        Context applicationContext = ((in.swiggy.android.commonsui.utils.dls.i) ((h3) this.b).f711d).b.getApplicationContext();
        applicationContext.getClass();
        in.swiggy.android.commonsui.utils.dls.b bVar2 = new in.swiggy.android.commonsui.utils.dls.b(applicationContext, str, bVar);
        in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.b(applicationContext).f(applicationContext);
        eVar.getClass();
        SharedPreferences sharedPreferences = (SharedPreferences) ((h3) this.b).f710c;
        sharedPreferences.getClass();
        j.O(sharedPreferences.getString("image_decoding_rgb_565_enabled", "true"), true);
        androidx.appcompat.widget.a aVar = new androidx.appcompat.widget.a(r.ERROR_CODE_BAD_REQUEST, true);
        h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
        if (in.swiggy.android.commons.liteListing.g.f31891a.b) {
            TypedArray typedArrayObtainStyledAttributes = ((in.swiggy.android.commonsui.utils.dls.i) ((h3) this.b).f711d).b.getTheme().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.imageCardDefaultPlaceholder});
            typedArrayObtainStyledAttributes.getClass();
            resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            resourceId = in.swiggy.dls.componentkit.d.dls_ck_rx_card_placeholder_bg_color;
        }
        com.bumptech.glide.l lVarL = ((com.bumptech.glide.l) ((com.bumptech.glide.l) eVar.l().v(resourceId)).X(str).C(new com.bumptech.glide.load.engine.d(BucketKey$BucketKeyValue.AGGRESSIVE))).K(bVar2).a(new in.swiggy.android.commonsui.glide.g(applicationContext, true));
        if (!in.swiggy.android.commons.liteListing.g.b()) {
            com.bumptech.glide.load.resource.drawable.d dVar = new com.bumptech.glide.load.resource.drawable.d();
            dVar.f15532a = aVar;
            lVarL = lVarL.d0(dVar);
        }
        lVarL.b0();
    }

    @Override // androidx.databinding.i
    public void b() {
        ObservableField observableField;
        ObservableField observableField2;
        int i2 = this.f58516a;
        Object obj = this.b;
        switch (i2) {
            case 2:
                n nVar = (n) obj;
                String strS = com.bumptech.glide.d.S(nVar.J);
                in.swiggy.android.nux.login.f fVar = nVar.M;
                if (fVar != null && (observableField = fVar.S) != null) {
                    observableField.f(strS);
                    break;
                }
                break;
            case 3:
                c0 c0Var = (c0) obj;
                String strS2 = com.bumptech.glide.d.S(c0Var.G);
                e0 e0Var = c0Var.J;
                if (e0Var != null && (observableField2 = e0Var.p0) != null) {
                    observableField2.f(strS2);
                    break;
                }
                break;
            default:
                in.swiggy.android.clusterwidget.databinding.i iVar = (in.swiggy.android.clusterwidget.databinding.i) obj;
                float rating = ((CustomRatingBar) iVar.A).getRating();
                in.swiggy.android.overlays.imRatingCrouton.ui.b bVar = (in.swiggy.android.overlays.imRatingCrouton.ui.b) iVar.B;
                if (bVar != null) {
                    bVar.f61398d.f(rating);
                }
                break;
        }
    }

    @Override // in.swiggy.android.payment.utility.a
    public void c(String str, String str2) {
        in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.e eVar = (in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.e) this.b;
        eVar.getClass();
        JSONObject jSONObject = new JSONObject(m.t().c(new in.swiggy.android.tejas.payment.model.juspay.request.r(new in.swiggy.android.tejas.payment.model.juspay.request.r.a(str))));
        eVar.u(jSONObject);
        eVar.t(jSONObject, null);
    }

    public void d(k kVar) {
        ArrayList arrayList = (ArrayList) this.b;
        if (kVar instanceof kotlinx.datetime.internal.format.m) {
            arrayList.add(kVar);
        } else {
            if (!(kVar instanceof kotlinx.datetime.internal.format.f)) {
                p.j();
                return;
            }
            Iterator it = ((kotlinx.datetime.internal.format.f) kVar).f88363a.iterator();
            while (it.hasNext()) {
                arrayList.add((kotlinx.datetime.internal.format.m) it.next());
            }
        }
    }

    @Override // rx.c
    public Object f(rx.j jVar) {
        rx.internal.operators.e eVar = new rx.internal.operators.e(jVar, (rx.a) this.b);
        jVar.f91066a.c(eVar);
        jVar.f(eVar.f91003i);
        return eVar;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00da A[PHI: r2
  0x00da: PHI (r2v18 java.lang.String) = (r2v16 java.lang.String), (r2v20 java.lang.String) binds: [B:43:0x00e8, B:34:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ea  */
    public String g(in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.h hVar) {
        String context;
        String requestId;
        Map<String, String> extraData;
        String str;
        AnalyticsData analyticsData = hVar.f73410e;
        Restaurant restaurant = hVar.f73409d;
        if (analyticsData == null || (context = analyticsData.getContext()) == null) {
            context = "{}";
        }
        String strB = in.swiggy.android.searchutils.c.b(context, "adFlag", String.valueOf(restaurant.isPromoted));
        String str2 = hVar.f73408c.getMenuItem().mImagePath;
        String strD = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.e(in.swiggy.android.searchutils.c.f(in.swiggy.android.searchutils.c.a(strB, !(str2 == null || str2.length() == 0)), "direct"), String.valueOf(hVar.b)), "source_item_id", hVar.f73414i), "source_item_section", hVar.f73413h), "section", "cross sell");
        ArrayList arrayListB = ((in.swiggy.android.mndutils.m) this.b).m(restaurant).getCart().B();
        ArrayList arrayList = new ArrayList(b0.q(arrayListB, 10));
        Iterator it = arrayListB.iterator();
        while (it.hasNext()) {
            arrayList.add(((MenuItemInCart) it.next()).m().mId);
        }
        String strD2 = in.swiggy.android.searchutils.c.d(strD, "soft_cart_items", arrayList.toString());
        String str3 = restaurant.mId;
        str3.getClass();
        String strD3 = in.swiggy.android.searchutils.c.d(strD2, "restaurantid", str3);
        Map map = hVar.f73417l;
        if (map != null && (str = (String) map.get("tab_name")) != null) {
            strD3 = in.swiggy.android.searchutils.c.d(strD3, "tab_name", str);
        }
        String str4 = hVar.o;
        if (str4 == null) {
            str4 = "";
        }
        String strD4 = in.swiggy.android.searchutils.c.d(strD3, "rig_title", str4);
        RequestContextMetadata requestContextMetadata = hVar.f73418m;
        String str5 = null;
        if (requestContextMetadata == null || (requestId = requestContextMetadata.getRequestId()) == null) {
            requestId = hVar.f73415j;
            if (requestId != null || StringsKt.T(requestId)) {
                requestId = null;
            }
            if (requestId == null) {
                str5 = requestId;
            } else if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
                str5 = extraData.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
            }
        } else {
            if (StringsKt.T(requestId)) {
                requestId = null;
            }
            if (requestId == null) {
                requestId = hVar.f73415j;
                if (requestId != null) {
                    requestId = null;
                } else {
                    requestId = null;
                }
                if (requestId == null) {
                    str5 = requestId;
                } else if (analyticsData != null) {
                    str5 = extraData.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
                }
            } else {
                str5 = requestId;
            }
        }
        if (str5 != null) {
            strD4 = in.swiggy.android.searchutils.c.d(strD4, "requestId", str5);
        }
        String str6 = hVar.n;
        if (str6 != null) {
            strD4 = in.swiggy.android.searchutils.c.d(strD4, "widget_name", str6);
        }
        String str7 = restaurant.adTrackingID;
        if (str7 == null || StringsKt.T(str7)) {
            return strD4;
        }
        String str8 = restaurant.adTrackingID;
        str8.getClass();
        return in.swiggy.android.searchutils.c.d(strD4, "adTrackingId", str8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MenuItemV2Entity h(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar) {
        aVar.getClass();
        MenuItemV2Entity menuItemV2Entity = new MenuItemV2Entity(aVar.getMenuItem(), null, true, null, null, null, null, 96, null);
        String str = menuItemV2Entity.getData().getMenuItem().mId;
        str.getClass();
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        menuItemV2Entity.setDeeplink(in.swiggy.android.menucommons.util.a.a(str, menuItemV2Entity.getData().getMenuItem().menuScrollConfig, aVar.getCta(), (in.swiggy.android.menucommons.generator.b) this.b, new RestaurantEntity(menuItemV2Entity.getData().getRestaurant(), objArr2, null, objArr, null, null, false, null, null, 510, null), new LinkedHashMap()));
        return menuItemV2Entity;
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        int i2 = this.f58516a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                r1 r1Var = ((LargeEntityTileWidget) obj).b;
                r1Var.B.setStrokeWidth(r1Var.f10142e.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp));
                break;
            case 14:
                break;
            case 15:
                ((RestaurantListItem) obj).f81838a.f80401m.setVisibility(0);
                break;
            case 16:
                e1 e1Var = ((DoMenuMastheadView) obj).f82684a;
                e1Var.z.setVisibility(0);
                e1Var.y.setVisibility(0);
                break;
        }
    }

    @Override // in.swiggy.android.rive.g
    public void l() {
        AnalyticsData analyticsDataCopyWithExtraParams;
        Map<String, String> extraData;
        in.swiggy.android.rive.e eVar = (in.swiggy.android.rive.e) this.b;
        AnalyticsData analyticsData = eVar.y;
        Map mapR0 = (analyticsData == null || (analyticsDataCopyWithExtraParams = analyticsData.copyWithExtraParams(eVar.R0())) == null || (extraData = analyticsDataCopyWithExtraParams.getExtraData()) == null) ? eVar.R0() : new LinkedHashMap(extraData);
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.putAll(mapR0);
        mapBuilder.put("rive_tap", "true");
        if (eVar.c0) {
            mapBuilder.put("motionSensorEnabled", "true");
        }
        eVar.Z0(mapBuilder.b());
    }

    @Override // in.swiggy.android.rive.g
    public void n() {
        ((in.swiggy.android.rive.e) this.b).onClick();
    }

    public ArrayList p(in.swiggy.koordinates.core.e eVar, ArrayList arrayList) {
        eVar.getClass();
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = new ArrayList();
        if (arrayList2.size() > 1) {
            kotlin.collections.e0.t(arrayList2, new androidx.camera.core.impl.utils.a(this, eVar, 2));
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((in.swiggy.koordinates.core.a) it.next()).f85041a);
        }
        return arrayList3;
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void s(Drawable drawable) {
        int i2 = this.f58516a;
        Object obj = this.b;
        switch (i2) {
            case 5:
                ((h1) obj).setValue((drawable == null || drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) ? null : new androidx.compose.ui.graphics.painter.a(new androidx.compose.ui.graphics.i(t.S(drawable, 0, 0, 7))));
                break;
            default:
                ((in.swiggy.android.widget.grid.dish.first.compose.factory.j) obj).invoke(drawable);
                break;
        }
    }

    public String toString() {
        switch (this.f58516a) {
            case 23:
                return ((StringBuilder) this.b).toString();
            default:
                return super.toString();
        }
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void u() {
        switch (this.f58516a) {
            case 5:
                ((h1) this.b).setValue(null);
                break;
        }
    }

    private final void i() {
    }

    private final void k() {
    }

    private final void m() {
    }

    private final void o() {
    }

    @Override // in.swiggy.android.payment.utility.a
    public void a() {
    }

    @Override // in.swiggy.android.payment.utility.a
    public void e() {
    }

    public g(in.swiggy.android.web.tejas.resources.g gVar, in.swiggy.android.mxn_common.helpers.b bVar) {
        this.f58516a = 9;
        this.b = gVar;
    }

    public /* synthetic */ g(Object obj, int i2) {
        this.f58516a = i2;
        this.b = obj;
    }

    public g(int i2) {
        this.f58516a = i2;
        switch (i2) {
            case 21:
                this.b = new ArrayList();
                return;
            case 22:
            default:
                this.b = new in.swiggy.android.menucommons.generator.b();
                return;
            case 23:
                this.b = new StringBuilder();
                return;
            case 24:
                try {
                    this.b = CertificateFactory.getInstance("X.509");
                    return;
                } catch (CertificateException e2) {
                    kotlinx.io.a.l("Couldn't find X.509 CertificateFactory!?!", e2);
                    throw null;
                }
            case 25:
                this.b = rx.a.f90963a;
                return;
        }
    }
}
