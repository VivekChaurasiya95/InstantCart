package in.swiggy.android.feature.home.viewmodel.delegates;

import android.net.Uri;
import android.os.Bundle;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.imCart.v;
import in.swiggy.android.instamart.utils.b;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.swiggylynx.utils.f;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.oldapi.models.listing.LongDistanceData;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import in.swiggy.android.tejas.giftStore.models.ProductCardWidgetDataModel;
import in.swiggy.android.tejas.im.feedback.data.IMFeedback;
import in.swiggy.android.tejas.oldapi.models.c;
import in.swiggy.android.widget.rxcards.viewmodels.rig.h;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public class a implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f49101a;

    public a(p pVar) {
        pVar.getClass();
        this.f49101a = pVar;
    }

    @Override // in.swiggy.android.listingkit.interfaces.k
    public final void c(HashMap map, String str, String str2) {
        str.getClass();
        h(str, str2, null, map);
    }

    @Override // in.swiggy.android.listingkit.interfaces.k
    public final void h(String str, String str2, ArrayList arrayList, HashMap map) {
        str.getClass();
        r(str, str2, map, arrayList, null);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // in.swiggy.android.listingkit.interfaces.k
    public final void r(String str, String str2, HashMap map, ArrayList arrayList, HashMap map2) {
        v vVarC;
        String string;
        Object obj;
        Uri uriE;
        str.getClass();
        Locale locale = Locale.getDefault();
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        boolean zC = n0.C("collection", lowerCase);
        p pVar = this.f49101a;
        if (zC || n0.C("collection", lowerCase)) {
            pVar.K(str2, false);
            return;
        }
        queryParameter = null;
        String queryParameter = null;
        String spinId = null;
        if (n0.C("menu", lowerCase)) {
            pVar.J(str2, "cta", null, map);
            return;
        }
        if (lowerCase.equals("restaurant")) {
            pVar.J(str2, "carousel", null, map);
            return;
        }
        if (lowerCase.equals("similar_restaurants")) {
            pVar.J(str2, str, str, map);
            return;
        }
        if (n0.C(CTAData.TYPE_POP, lowerCase) || n0.C(c.ITEM_LINK_POP, lowerCase) || n0.C(CTAData.TYPE_REFERRAL, lowerCase) || n0.C(c.ITEM_LINK_REFERRAL, lowerCase) || n0.C(LongDistanceData.ITEM_LINK_REFERRAL, lowerCase)) {
            pVar.n();
            return;
        }
        if (n0.C(CTAData.TYPE_FAVORITES, lowerCase)) {
            pVar.L();
            return;
        }
        Locale locale2 = Locale.ROOT;
        String lowerCase2 = CTAData.TYPE_HIDDEN.toLowerCase(locale2);
        lowerCase2.getClass();
        if (lowerCase.equals(lowerCase2)) {
            pVar.p();
            return;
        }
        if (n0.C("swiggy_super", lowerCase) || n0.C(c.ITEM_LINK_SUPER, lowerCase) || n0.C("SWIGGY_SUPER", lowerCase)) {
            pVar.z();
            return;
        }
        if (n0.C(CTAData.TYPE_RESTAURANT_COLLECTION_V2, lowerCase) || n0.C(c.CAROUSEL_TYPE_COLLECTION_V2, lowerCase)) {
            pVar.K(str2, true);
            return;
        }
        if (n0.C("deeplink", lowerCase)) {
            pVar.I(str2, arrayList, map);
            return;
        }
        if (n0.C(CTAData.TYPE_TRANSITION, lowerCase)) {
            pVar.I(str2, arrayList, map);
            return;
        }
        String lowerCase3 = CTAData.TYPE_MAPS_DIRECTION.toLowerCase(locale2);
        lowerCase3.getClass();
        if (lowerCase.equals(lowerCase3)) {
            pVar.C(str2);
            return;
        }
        String lowerCase4 = CTAData.TYPE_INTERNAL.toLowerCase(locale2);
        lowerCase4.getClass();
        if (lowerCase.equals(lowerCase4)) {
            pVar.B(str2);
            return;
        }
        if (n0.C("static", lowerCase)) {
            String strO = str2 != null ? o6.o(str2) : null;
            Locale locale3 = Locale.getDefault();
            locale3.getClass();
            String lowerCase5 = "back".toLowerCase(locale3);
            lowerCase5.getClass();
            if (Intrinsics.e(strO, lowerCase5)) {
                pVar.m();
                return;
            }
            return;
        }
        if (n0.C("clear_recent_search", lowerCase)) {
            Object obj2 = map != null ? map.get("business_line") : null;
            String str3 = obj2 instanceof String ? (String) obj2 : null;
            if (str3 == null) {
                return;
            }
            pVar.l(str3);
            return;
        }
        if (n0.C("web_cart", lowerCase)) {
            pVar.F(map);
            return;
        }
        String str4 = "";
        if (n0.C("login", lowerCase)) {
            Object obj3 = map != null ? map.get("screen_name") : null;
            String str5 = obj3 instanceof String ? (String) obj3 : null;
            str4 = str5 != null ? str5 : "";
            Object orDefault = map != null ? map.getOrDefault("enforce_login", Boolean.FALSE) : null;
            Boolean bool = orDefault instanceof Boolean ? (Boolean) orDefault : null;
            pVar.q(str4, bool != null ? bool.booleanValue() : false);
            return;
        }
        if (lowerCase.equals("clear_cart_popup")) {
            pVar.g(map);
            return;
        }
        if (lowerCase.equals(CTAData.TYPE_DIALER)) {
            if (str2 != null && (uriE = h.E(str2)) != null) {
                queryParameter = uriE.getQueryParameter(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER);
            }
            if (queryParameter == null || queryParameter.length() == 0) {
                return;
            }
            pVar.A(queryParameter);
            return;
        }
        if (lowerCase.equals("call")) {
            Object obj4 = map != null ? map.get("contactNo") : null;
            pVar.A(obj4 instanceof String ? (String) obj4 : null);
            return;
        }
        if (lowerCase.equals(CTAData.TYPE_REFRESH)) {
            pVar.t(str2);
            return;
        }
        String lowerCase6 = CTAData.TYPE_PN_RESUB.toLowerCase(locale2);
        lowerCase6.getClass();
        if (lowerCase.equals(lowerCase6)) {
            pVar.r(str2);
            return;
        }
        if (n0.C("IM_FEEDBACK_CARD", lowerCase)) {
            Object obj5 = map != null ? map.get("im_feedback_data") : null;
            IMFeedback iMFeedback = obj5 instanceof IMFeedback ? (IMFeedback) obj5 : null;
            if (iMFeedback != null) {
                pVar.j(iMFeedback);
                return;
            }
            return;
        }
        if (n0.C("OPEN_VARIANT_SELECTION", lowerCase)) {
            Object obj6 = map != null ? map.get("INSTAMART_PRODUCT") : null;
            IMProductWithAnalytics iMProductWithAnalytics = obj6 instanceof IMProductWithAnalytics ? (IMProductWithAnalytics) obj6 : null;
            Object obj7 = map != null ? map.get("INSTAMART_SHOW_CROSS_SELL") : null;
            Boolean bool2 = obj7 instanceof Boolean ? (Boolean) obj7 : null;
            boolean zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
            Object obj8 = str4;
            if (map != null) {
                Object obj9 = map.get("pathwayTabVal");
                obj8 = str4;
                if (obj9 != null) {
                    obj8 = obj9;
                }
            }
            Object obj10 = map != null ? map.get("INSTAMART_SHOW_MULTI_VARIANT_HC") : null;
            Boolean bool3 = obj10 instanceof Boolean ? (Boolean) obj10 : null;
            boolean zBooleanValue2 = bool3 != null ? bool3.booleanValue() : false;
            HashMap map3 = map2 == null ? new HashMap() : map2;
            map3.put("pathwayTabVal", obj8.toString());
            Object obj11 = map != null ? map.get("searchString") : null;
            String str6 = obj11 instanceof String ? (String) obj11 : null;
            if (str6 != null) {
                map3.put("searchString", str6);
            }
            if (map != null) {
                try {
                    obj = map.get("variantParentWidgetData");
                } catch (Exception unused) {
                }
            } else {
                obj = null;
            }
            HashMap map4 = obj instanceof HashMap ? (HashMap) obj : null;
            if (map4 != null) {
                for (Map.Entry entry : map4.entrySet()) {
                    String str7 = (String) entry.getKey();
                    String str8 = (String) entry.getValue();
                    if (!map3.containsKey(str7)) {
                        map3.put(str7, str8);
                    }
                }
            }
            if (iMProductWithAnalytics != null) {
                if (!zBooleanValue2) {
                    pVar.G(iMProductWithAnalytics, zBooleanValue, arrayList, map3);
                    return;
                }
                String frontSpinId = iMProductWithAnalytics.getFrontSpinId();
                if (frontSpinId == null) {
                    Variation variationE = b.e(iMProductWithAnalytics.getItem());
                    if (variationE != null) {
                        spinId = variationE.getSpinId();
                    }
                } else {
                    spinId = frontSpinId;
                }
                this.f49101a.u(iMProductWithAnalytics, spinId, zBooleanValue, arrayList, map3);
                return;
            }
            return;
        }
        if (n0.C("OPEN_GIFTING_VARIANT_SELECTION", lowerCase)) {
            Object obj12 = map != null ? map.get("INSTAMART_PRODUCT") : null;
            IMProductWithAnalytics iMProductWithAnalytics2 = obj12 instanceof IMProductWithAnalytics ? (IMProductWithAnalytics) obj12 : null;
            if (iMProductWithAnalytics2 != null) {
                pVar.b(iMProductWithAnalytics2);
                return;
            }
            return;
        }
        if (n0.C("OPEN_PDP", lowerCase)) {
            Object obj13 = map != null ? map.get("INSTAMART_PRODUCT_ID") : null;
            String str9 = obj13 instanceof String ? (String) obj13 : null;
            Object obj14 = map != null ? map.get("INSTAMART_PARENT_PRODUCT_ID") : null;
            String str10 = obj14 instanceof String ? (String) obj14 : null;
            Object obj15 = map != null ? map.get("INSTAMART_SPIN_ID") : null;
            String str11 = obj15 instanceof String ? (String) obj15 : null;
            Object obj16 = map != null ? map.get("INSTAMART_IS_IN_STOCK") : null;
            Boolean bool4 = obj16 instanceof Boolean ? (Boolean) obj16 : null;
            if (str9 != null) {
                p.d(pVar, in.swiggy.android.instamart.deeplink.b.d(bool4, str9, str11, str10, false), arrayList, 2);
                return;
            }
            return;
        }
        if (n0.C("OPEN_BRAND_OFFERS_CARD", lowerCase)) {
            Object obj17 = map != null ? map.get("INSTAMART_PRODUCT_ID") : null;
            String str12 = obj17 instanceof String ? (String) obj17 : null;
            Object obj18 = map != null ? map.get("INSTAMART_OFFER_ID") : null;
            String str13 = obj18 instanceof String ? (String) obj18 : null;
            if (str12 == null || str13 == null) {
                return;
            }
            pVar.H(str12, str13);
            return;
        }
        if (n0.C("OPEN_OOS", lowerCase)) {
            Object obj19 = map != null ? map.get("INSTAMART_TITLE") : null;
            String str14 = obj19 instanceof String ? (String) obj19 : null;
            Object obj20 = map != null ? map.get("INSTAMART_PRODUCT") : null;
            List list = obj20 instanceof List ? (List) obj20 : null;
            Object obj21 = map != null ? map.get("INSTAMART_WIDGET_TYPE") : null;
            String str15 = obj21 instanceof String ? (String) obj21 : null;
            if (str14 == null || list == null || str15 == null) {
                return;
            }
            this.f49101a.s(str14, list, str15, arrayList, map2);
            return;
        }
        if (n0.C("OPEN_QUICK_OVERLAY", lowerCase)) {
            Object obj22 = map != null ? map.get("INSTAMART_PRODUCT") : null;
            IMProductWithAnalytics iMProductWithAnalytics3 = obj22 instanceof IMProductWithAnalytics ? (IMProductWithAnalytics) obj22 : null;
            Object obj23 = map != null ? map.get("INSTAMART_EXTRA_ANALYTICS_DATA") : null;
            HashMap map5 = obj23 instanceof HashMap ? (HashMap) obj23 : null;
            Object obj24 = map != null ? map.get("QUICK_OVERLAY_SHARED_VIEWS") : null;
            List list2 = obj24 instanceof List ? (List) obj24 : null;
            if (iMProductWithAnalytics3 != null) {
                if (list2 == null) {
                    list2 = EmptyList.f87280a;
                }
                pVar.x(iMProductWithAnalytics3, arrayList, map5, list2);
                return;
            }
            return;
        }
        if (n0.C("share_cta", lowerCase)) {
            pVar.k(map);
            return;
        }
        String lowerCase7 = "OPEN_GRID_MARKER_BOTTOM_SHEET".toLowerCase(locale2);
        lowerCase7.getClass();
        if (lowerCase.equals(lowerCase7)) {
            if (map != null) {
                pVar.h(arrayList, map, map2);
                return;
            }
            return;
        }
        String lowerCase8 = "IM_PDP_V2".toLowerCase(locale2);
        lowerCase8.getClass();
        if (lowerCase.equals(lowerCase8)) {
            Object obj25 = map != null ? map.get("INSTAMART_PRODUCT") : null;
            IMProductWithAnalytics iMProductWithAnalytics4 = obj25 instanceof IMProductWithAnalytics ? (IMProductWithAnalytics) obj25 : null;
            Object obj26 = map != null ? map.get("INSTAMART_EXTRA_ANALYTICS_DATA") : null;
            HashMap map6 = obj26 instanceof HashMap ? (HashMap) obj26 : null;
            Object obj27 = map != null ? map.get("QUICK_OVERLAY_SHARED_VIEWS") : null;
            List list3 = obj27 instanceof List ? (List) obj27 : null;
            Object obj28 = map != null ? map.get("OPEN_IN_FULL_SCREEN") : null;
            Boolean bool5 = obj28 instanceof Boolean ? (Boolean) obj28 : null;
            boolean zBooleanValue3 = bool5 != null ? bool5.booleanValue() : false;
            if (iMProductWithAnalytics4 != null) {
                if (list3 == null) {
                    list3 = EmptyList.f87280a;
                }
                this.f49101a.c(iMProductWithAnalytics4, arrayList, map6, list3, zBooleanValue3);
                return;
            }
            return;
        }
        if (n0.C("OPEN_MINI_PDP", lowerCase)) {
            Object obj29 = map != null ? map.get("INSTAMART_PRODUCT_ID") : null;
            String str16 = obj29 instanceof String ? (String) obj29 : null;
            Object obj30 = map != null ? map.get("INSTAMART_SPIN_ID") : null;
            String str17 = obj30 instanceof String ? (String) obj30 : null;
            Object obj31 = map != null ? map.get("INSTAMART_PARENT_PRODUCT_ID") : null;
            String str18 = obj31 instanceof String ? (String) obj31 : null;
            if (str16 != null) {
                p.d(pVar, in.swiggy.android.instamart.deeplink.b.d(null, str16, str17, str18, true), arrayList, 2);
                return;
            }
            return;
        }
        if (n0.C("OPEN_GIFTING_PDP", lowerCase)) {
            Object obj32 = map != null ? map.get("INSTAMART_PRODUCT_ID") : null;
            String str19 = obj32 instanceof String ? (String) obj32 : null;
            Object obj33 = map != null ? map.get("INSTAMART_SPIN_ID") : null;
            String str20 = obj33 instanceof String ? (String) obj33 : null;
            Object obj34 = map != null ? map.get("INSTAMART_PARENT_PRODUCT_ID") : null;
            String str21 = obj34 instanceof String ? (String) obj34 : null;
            if (str19 != null) {
                p.d(pVar, in.swiggy.android.instamart.deeplink.b.d(null, str19, str20, str21, false), arrayList, 2);
            }
            Object obj35 = map != null ? map.get("GIFTING_PRODUCT") : null;
            ProductCardWidgetDataModel productCardWidgetDataModel = obj35 instanceof ProductCardWidgetDataModel ? (ProductCardWidgetDataModel) obj35 : null;
            Object obj36 = map != null ? map.get("QUICK_OVERLAY_SHARED_VIEWS") : null;
            List list4 = obj36 instanceof List ? (List) obj36 : null;
            if (productCardWidgetDataModel != null) {
                if (list4 == null) {
                    list4 = EmptyList.f87280a;
                }
                pVar.y(productCardWidgetDataModel, list4);
                return;
            }
            return;
        }
        if (lowerCase.equals("fragment_action")) {
            Object obj37 = map != null ? map.get("bundle_type") : null;
            Bundle bundle = obj37 instanceof Bundle ? (Bundle) obj37 : null;
            if (bundle == null) {
                return;
            }
            Object obj38 = map.get("screen_name");
            String str22 = obj38 instanceof String ? (String) obj38 : null;
            if (str22 != null && (string = bundle.getString("page_type")) != null && string.hashCode() == -1766307262 && string.equals("contextual_discovery")) {
                String string2 = bundle.getString("theme_id");
                String string3 = bundle.getString("query");
                String string4 = bundle.getString("selected_category_id");
                Serializable serializable = bundle.getSerializable("parentData");
                this.f49101a.i(str22, string2, string3, string4, serializable instanceof ArrayList ? (ArrayList) serializable : null);
                return;
            }
            return;
        }
        String lowerCase9 = "OPEN_WEB_VIEW_HALF_CARD".toLowerCase(locale2);
        lowerCase9.getClass();
        if (lowerCase.equals(lowerCase9)) {
            if (str2 != null) {
                Object obj39 = map != null ? map.get("IS_DYNAMIC_HEIGHT") : null;
                Boolean bool6 = obj39 instanceof Boolean ? (Boolean) obj39 : null;
                Object obj40 = map != null ? map.get("CROSS_BUTTON_POSITION") : null;
                PopUpWidgetCrossButtonPosition popUpWidgetCrossButtonPosition = obj40 instanceof PopUpWidgetCrossButtonPosition ? (PopUpWidgetCrossButtonPosition) obj40 : null;
                Object obj41 = map != null ? map.get("SEND_GENERIC_DYNAMIC_WIDGET_EVENTS") : null;
                String strB = in.swiggy.android.instamart.deeplink.b.b(str2, p0.g(new Pair("is_dynamic_widget", bool6), new Pair("cross_button_position", popUpWidgetCrossButtonPosition), new Pair("sendGenericDynamicWidgetEvents", obj41 instanceof Boolean ? (Boolean) obj41 : null)));
                if (StringsKt.T(strB)) {
                    return;
                }
                pVar.I(strB, arrayList, map);
                return;
            }
            return;
        }
        if (n0.C(CTAData.TYPE_SHOPPING_LIST, lowerCase) || n0.C("OPEN_SHOPPING_LIST", lowerCase)) {
            pVar.I(str2, arrayList, map);
            return;
        }
        String lowerCase10 = "OPEN_ITEM_IMAGE_STATIC_HC".toLowerCase(locale2);
        lowerCase10.getClass();
        if (lowerCase.equals(lowerCase10)) {
            Object obj42 = map != null ? map.get(EntityTileTextContainer.TITLE) : null;
            String str23 = obj42 instanceof String ? (String) obj42 : null;
            Object obj43 = map != null ? map.get(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE) : null;
            pVar.E(str23, obj43 instanceof String ? (String) obj43 : null);
            return;
        }
        String lowerCase11 = "OPEN_GIFT_CARD_CUSTOMIZATION".toLowerCase(locale2);
        lowerCase11.getClass();
        if (!lowerCase.equals(lowerCase11) || (vVarC = f.C(str2)) == null) {
            return;
        }
        pVar.e(vVarC.a());
    }
}
