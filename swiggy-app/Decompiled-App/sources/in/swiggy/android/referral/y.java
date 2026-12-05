package in.swiggy.android.referral;

import android.content.SharedPreferences;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import androidx.lifecycle.ViewModel;
import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.StatusCard;
import com.swiggy.pos.service.grpc.v1.DeliveryInstructions;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.instamart.discovery.landing.compose.screen.g1;
import in.swiggy.android.referral.faq.FaqModel;
import in.swiggy.android.referral.faq.ReferralFaqModel;
import in.swiggy.android.repositories.cart.services.CartService;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.CartUpdateParams;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.UpdateLocalCartRequestPayload;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.offers.PostableOfferRequest;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuItem;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuVariation;
import in.swiggy.android.track.editreceiverdetails.data.FieldUpdateState;
import in.swiggy.android.widget.dish.compose.kit.o0;
import in.swiggy.android.widget.restaurant.card.compose.v0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class y implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62719a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f62720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f62721d;

    public /* synthetic */ y(int i2, Object obj, Object obj2, Object obj3) {
        this.f62719a = i2;
        this.b = obj;
        this.f62720c = obj2;
        this.f62721d = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:268:0x052b  */
    /* JADX WARN: Code duplicated, block: B:287:0x056d  */
    /* JADX WARN: Code duplicated, block: B:320:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:331:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:342:0x0609  */
    /* JADX WARN: Code duplicated, block: B:356:0x0667  */
    /* JADX WARN: Code duplicated, block: B:368:0x0681  */
    /* JADX WARN: Code duplicated, block: B:380:0x069c  */
    /* JADX WARN: Code duplicated, block: B:392:0x06b9  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.analytics.gtm.c cVarF;
        in.swiggy.android.analytics.interfaces.a aVar;
        String str;
        String str2;
        String object_value;
        String str3;
        String context;
        String click_object_name;
        String screen_name;
        String str4;
        String str5;
        String value;
        String clickObjectName;
        String screenName;
        Long lValueOf;
        JsonObject asJsonObject;
        String asString;
        JsonObject asJsonObject2;
        Long l2;
        String context2;
        String screenName2;
        String clickObjectName2;
        String value2;
        String context3;
        String screenName3;
        String clickObjectName3;
        String value3;
        String context4;
        int i2;
        MenuItemV2Entity menuItemV2EntityC;
        ListingMenuItem data;
        MenuItem menuItem;
        int i3 = this.f62719a;
        boolean z = false;
        i = 0;
        int i4 = 0;
        int i5 = 0;
        z = false;
        z = false;
        int i6 = 1;
        Object obj = this.f62721d;
        Object obj2 = this.f62720c;
        Object obj3 = this.b;
        switch (i3) {
            case 0:
                a0 a0Var = (a0) obj3;
                String str6 = (String) obj2;
                String str7 = (String) obj;
                String strT3 = a0Var.T3();
                in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = a0Var.f62568a;
                bVar.getClass();
                if (str6 == null) {
                    str6 = "";
                }
                String strB = in.swiggy.android.searchutils.c.b("{}", "error_title", str6);
                if (str7 == null) {
                    str7 = "";
                }
                String strD = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(strB, AuthorizationResponseParser.ERROR_DESCRIPTION, str7), "flow_type", strT3 != null ? strT3 : "");
                in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
                if (aVar2 != null && (cVarF = aVar2.f(9999, "referral-landing", "impression-error-contact-card", "", strD)) != null && (aVar = bVar.f39164a) != null) {
                    aVar.a(cVarF);
                }
                return Unit.f87273a;
            case 1:
                kotlin.reflect.k[] kVarArr = in.swiggy.android.referral.faq.a.f62601h;
                String str8 = ((FaqModel) obj2).f62598a;
                String str9 = ((ReferralFaqModel) obj).b;
                str8.getClass();
                ((in.swiggy.android.referral.faq.a) obj3).f62602d.f(str8, str9);
                return Unit.f87273a;
            case 2:
                return ((CartService) obj3).lambda$incrementInstamartItemInCart$6((MartMenuItem) obj2, (MartMenuVariation) obj);
            case 3:
                return ((ICartServiceProvider) obj3).getCartService(new CartServiceProviderContext((String) obj2, (String) obj));
            case 4:
                ((in.swiggy.android.swiggylynx.plugin.cart.e) obj3).f65018d.syncDeliveryAddressToRemainingCarts((Address) obj2, (LinkedHashSet) obj);
                return Unit.f87273a;
            case 5:
                ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) obj3;
                String str10 = (String) obj2;
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    String str11 = ((CartUpdateParams) it.next()).f65106a;
                    if (str11 == null || StringsKt.T(str11)) {
                        str11 = null;
                    }
                    if (str11 != null) {
                        arrayList.add(str11);
                    }
                }
                Set setI0 = CollectionsKt.I0(arrayList);
                List<MroCartEntry> activeCartEntriesForScope = iCartServiceProvider.getActiveCartEntriesForScope(str10);
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it2 = activeCartEntriesForScope.iterator();
                while (it2.hasNext()) {
                    String restaurantId = ((MroCartEntry) it2.next()).getContext().getRestaurantId();
                    if (StringsKt.T(restaurantId)) {
                        restaurantId = null;
                    }
                    if (restaurantId != null) {
                        arrayList2.add(restaurantId);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : arrayList2) {
                    if (!setI0.contains((String) obj4)) {
                        arrayList3.add(obj4);
                    }
                }
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    iCartServiceProvider.clearFoodCart(new CartServiceProviderContext((String) it3.next(), str10));
                }
                return Unit.f87273a;
            case 6:
                ((in.swiggy.android.swiggylynx.plugin.cart.e) obj3).L((String) obj2, (UpdateLocalCartRequestPayload) obj);
                return Unit.f87273a;
            case 7:
                in.swiggy.android.swiggylynx.ui.fragment.viewmodel.e eVar = (in.swiggy.android.swiggylynx.ui.fragment.viewmodel.e) obj3;
                eVar.e4((String) obj2, true, (LinkedHashMap) obj, true, null);
                if (eVar.f66001j != null) {
                    return Unit.f87273a;
                }
                Intrinsics.l(LogSubCategory.Action.USER);
                throw null;
            case 8:
                in.swiggy.android.swiggylynx.ui.fragment.viewmodel.e eVar2 = (in.swiggy.android.swiggylynx.ui.fragment.viewmodel.e) obj3;
                eVar2.f4((LynxData) obj, true, (String) obj2);
                eVar2.v = false;
                eVar2.x = false;
                return Unit.f87273a;
            case 9:
                in.swiggy.android.track.addressUpdate.l lVar = (in.swiggy.android.track.addressUpdate.l) obj3;
                String str12 = (String) obj2;
                String str13 = (String) obj;
                q0 q0Var = lVar.v;
                Boolean bool = Boolean.FALSE;
                q0Var.getClass();
                q0Var.l(null, bool);
                in.swiggy.android.analytics.interfaces.a aVarT3 = lVar.T3();
                String str14 = lVar.f66213f;
                Address address = lVar.f66215h;
                lVar.T3().a(aVarT3.f(9999, str14, "impression-half-card-address-update-successful", str12, in.swiggy.android.track.addressUpdate.l.S3(str13, address != null ? address.getId() : null, Float.valueOf(lVar.f66217j))));
                lVar.u.setValue(in.swiggy.android.composer.feature.poac.ui.event.e.f38127a);
                return Unit.f87273a;
            case 10:
                in.swiggy.android.track.deliveryInstructions.c cVar = (in.swiggy.android.track.deliveryInstructions.c) obj3;
                String string = cVar.f66285d.getString(in.swiggy.android.track.n.error_save_instructions);
                cVar.p.setValue(Boolean.FALSE);
                cVar.f66292k.setValue(new in.swiggy.android.composer.feature.deliveryInstructions.data.a(string, new g1(cVar, string, (ArrayList) obj2, (DeliveryInstructions) obj, 8)));
                return Unit.f87273a;
            case 11:
                in.swiggy.android.track.deliveryInstructions.c cVar2 = (in.swiggy.android.track.deliveryInstructions.c) obj3;
                String str15 = (String) obj;
                cVar2.f66294m.i((String) obj2);
                str15.getClass();
                cVar2.N3(null, new in.swiggy.android.track.deliveryInstructions.b(cVar2, str15, i6), new in.swiggy.android.orderdetails.viewmodel.account.c(23, cVar2, str15), true);
                return Unit.f87273a;
            case 12:
                y2 y2Var = (y2) obj2;
                y2 y2Var2 = (y2) obj;
                if (((Boolean) ((y2) obj3).getValue()).booleanValue() && (((FieldUpdateState) y2Var.getValue()).getFieldState().f37695f instanceof in.swiggy.android.composer.common.generictextfield.data.f) && (((FieldUpdateState) y2Var2.getValue()).getFieldState().f37695f instanceof in.swiggy.android.composer.common.generictextfield.data.f)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 13:
                in.swiggy.android.track.v4.viewmodels.i iVar = (in.swiggy.android.track.v4.viewmodels.i) obj3;
                StatusCard.PillItems pillItems = (StatusCard.PillItems) obj2;
                in.swiggy.android.tejas.feature.listing.trackactions.model.d dVar = (in.swiggy.android.tejas.feature.listing.trackactions.model.d) obj;
                in.swiggy.android.analytics.interfaces.a aVar3 = iVar.f67508i;
                Analytics item_analytics = pillItems.getItem_analytics();
                if (item_analytics == null || (screen_name = item_analytics.getScreen_name()) == null) {
                    str = "order_info_and_instructions";
                } else {
                    if (StringsKt.T(screen_name)) {
                        screen_name = null;
                    }
                    if (screen_name == null) {
                        str = "order_info_and_instructions";
                    } else {
                        str = screen_name;
                    }
                }
                Analytics item_analytics2 = pillItems.getItem_analytics();
                if (item_analytics2 == null || (click_object_name = item_analytics2.getClick_object_name()) == null) {
                    str2 = "click-actionable-info";
                } else {
                    if (StringsKt.T(click_object_name)) {
                        click_object_name = null;
                    }
                    if (click_object_name == null) {
                        str2 = "click-actionable-info";
                    } else {
                        str2 = click_object_name;
                    }
                }
                Analytics item_analytics3 = pillItems.getItem_analytics();
                if (item_analytics3 == null || (object_value = item_analytics3.getObject_value()) == null) {
                    object_value = iVar.v;
                } else {
                    if (StringsKt.T(object_value)) {
                        object_value = null;
                    }
                    if (object_value == null) {
                        object_value = iVar.v;
                    }
                }
                String str16 = object_value;
                Analytics item_analytics4 = pillItems.getItem_analytics();
                if (item_analytics4 == null || (context = item_analytics4.getContext()) == null) {
                    str3 = "-";
                } else {
                    if (StringsKt.T(context)) {
                        context = null;
                    }
                    if (context == null) {
                        str3 = "-";
                    } else {
                        str3 = context;
                    }
                }
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String str17 = iVar.x;
                String id = dVar.a().getId();
                aVar4.getClass();
                aVar3.d(aVar3.s(str, str2, str16, 9999, str3, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str17, id)));
                in.swiggy.android.track.v4.navigation.b bVar2 = iVar.f67504e;
                Cta item_cta = pillItems.getItem_cta();
                bVar2.b(item_cta != null ? item_cta.getLink() : null, null, null);
                return Unit.f87273a;
            case 14:
                in.swiggy.android.track.v4.viewmodels.i iVar2 = (in.swiggy.android.track.v4.viewmodels.i) obj3;
                String str18 = (String) obj2;
                in.swiggy.android.analytics.interfaces.a aVar5 = iVar2.f67508i;
                AnalyticsData analyticsData = ((in.swiggy.android.track.v4.data.trackactions.model.e) obj).f66776e;
                if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                    str4 = "order_info_and_instructions";
                } else {
                    if (StringsKt.T(screenName)) {
                        screenName = null;
                    }
                    if (screenName == null) {
                        str4 = "order_info_and_instructions";
                    } else {
                        str4 = screenName;
                    }
                }
                if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                    str5 = "click-actionable-info";
                } else {
                    if (StringsKt.T(clickObjectName)) {
                        clickObjectName = null;
                    }
                    if (clickObjectName == null) {
                        str5 = "click-actionable-info";
                    } else {
                        str5 = clickObjectName;
                    }
                }
                if (analyticsData == null || (value = analyticsData.getValue()) == null) {
                    value = iVar2.v;
                } else {
                    if (StringsKt.T(value)) {
                        value = null;
                    }
                    if (value == null) {
                        value = iVar2.v;
                    }
                }
                String str19 = value;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar6 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                LinkedHashMap linkedHashMapI = p0.i(new Pair("restaurant_call_visible", "true"), new Pair("subtype", "cta-restaurant"));
                aVar6.getClass();
                aVar5.d(aVar5.s(str4, str5, str19, 9999, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.a(linkedHashMapI), in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(iVar2.x, "-")));
                iVar2.f67504e.b(str18, null, null);
                return Unit.f87273a;
            case 15:
                in.swiggy.android.track.v4.viewmodels.widgetvm.q qVar = (in.swiggy.android.track.v4.viewmodels.widgetvm.q) obj3;
                AnalyticsData analyticsData2 = (AnalyticsData) obj2;
                CTA cta = (CTA) obj;
                if (qVar.q != null) {
                    return Unit.f87273a;
                }
                in.swiggy.android.analytics.interfaces.a aVar7 = qVar.n;
                if (aVar7 == null) {
                    Intrinsics.l("swiggyEventHandler");
                    throw null;
                }
                if (aVar7 == null) {
                    Intrinsics.l("swiggyEventHandler");
                    throw null;
                }
                String str20 = qVar.f67776j;
                int i7 = qVar.f67774h;
                String str21 = (analyticsData2 == null || (context2 = analyticsData2.getContext()) == null) ? "-" : context2;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar8 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String str22 = qVar.f67775i;
                Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                if (extraData == null) {
                    extraData = p0.c();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, String> entry : extraData.entrySet()) {
                    String key = entry.getKey();
                    if (!Intrinsics.e(key, "colour") && !Intrinsics.e(key, "color")) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                in.swiggy.android.track.v4.data.criticalcomms.model.c cVar3 = qVar.f67770d.f66457f;
                if (cVar3 == null || (l2 = cVar3.f66443d) == null) {
                    lValueOf = null;
                } else {
                    long jLongValue = l2.longValue() - ((Number) qVar.f67778l.invoke()).longValue();
                    if (jLongValue < 0) {
                        jLongValue = 0;
                    }
                    lValueOf = Long.valueOf(in.swiggy.android.track.v4.viewmodels.widgetvm.q.S3(jLongValue));
                }
                String str23 = (String) linkedHashMap2.get("timer");
                if (str23 != null) {
                    try {
                        JsonElement string2 = JsonParser.parseString(str23);
                        if (!string2.isJsonObject()) {
                            string2 = null;
                        }
                        asJsonObject = string2 != null ? string2.getAsJsonObject() : null;
                    } catch (JsonParseException e2) {
                        in.swiggy.android.commons.utils.w.l("TrackCriticalCommsWidgetViewModel", e2);
                    }
                    if (asJsonObject == null) {
                        linkedHashMap2.remove("timer");
                    } else {
                        asJsonObject.remove("colour");
                        asJsonObject.remove("color");
                        JsonElement jsonElement = asJsonObject.get("visibility");
                        if (jsonElement == null) {
                            asString = null;
                        } else {
                            if (!jsonElement.isJsonPrimitive()) {
                                jsonElement = null;
                            }
                            if (jsonElement != null) {
                                asString = jsonElement.getAsString();
                            } else {
                                asString = null;
                            }
                        }
                        if (Intrinsics.e(asString, "hidden")) {
                            asJsonObject.add("remaining_seconds", JsonNull.INSTANCE);
                        } else if (lValueOf != null) {
                            asJsonObject.addProperty("remaining_seconds", lValueOf);
                        } else {
                            asJsonObject.remove("remaining_seconds");
                        }
                        linkedHashMap2.put("timer", asJsonObject.toString());
                    }
                    break;
                }
                String str24 = (String) linkedHashMap2.get("state_context");
                if (str24 != null) {
                    try {
                        JsonElement string3 = JsonParser.parseString(str24);
                        if (!string3.isJsonObject()) {
                            string3 = null;
                        }
                        if (string3 != null) {
                            asJsonObject2 = string3.getAsJsonObject();
                        } else {
                            asJsonObject2 = null;
                        }
                    } catch (JsonParseException e3) {
                        in.swiggy.android.commons.utils.w.l("TrackCriticalCommsWidgetViewModel", e3);
                    }
                    break;
                } else {
                    asJsonObject2 = null;
                }
                if (asJsonObject2 != null || lValueOf != null) {
                    if (asJsonObject2 == null) {
                        asJsonObject2 = new JsonObject();
                    }
                    if (lValueOf != null) {
                        asJsonObject2.addProperty("timer_remaining_seconds", lValueOf);
                    } else {
                        asJsonObject2.remove("timer_remaining_seconds");
                    }
                    linkedHashMap2.put("state_context", asJsonObject2.toString());
                }
                aVar8.getClass();
                aVar7.d(aVar7.s("track_v4", "click-nba-critical-widget", str20, i7, str21, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str22, null, linkedHashMap2)));
                in.swiggy.android.track.v4.navigation.a.b(qVar.f67773g, cta != null ? cta.getLink() : null, cta != null ? cta.getCtaInfo() : null, 4);
                return Unit.f87273a;
            case 16:
                in.swiggy.android.track.v4.viewmodels.widgetvm.v vVar = (in.swiggy.android.track.v4.viewmodels.widgetvm.v) obj3;
                CTA cta2 = (CTA) obj2;
                AnalyticsData analyticsData3 = (AnalyticsData) obj;
                in.swiggy.android.track.v4.navigation.a.b(vVar.f67805h, cta2 != null ? cta2.getLink() : null, cta2 != null ? cta2.getCtaInfo() : null, 4);
                in.swiggy.android.analytics.interfaces.a aVar9 = vVar.o;
                if (aVar9 == null) {
                    Intrinsics.l("swiggyEventHandler");
                    throw null;
                }
                if (aVar9 == null) {
                    Intrinsics.l("swiggyEventHandler");
                    throw null;
                }
                if ((analyticsData3 == null || (screenName2 = analyticsData3.getScreenName()) == null) && (screenName2 = vVar.n) == null) {
                    Intrinsics.l("screenName");
                    throw null;
                }
                String str25 = screenName2;
                if (analyticsData3 == null || (clickObjectName2 = analyticsData3.getClickObjectName()) == null) {
                    clickObjectName2 = "click-nba-widget";
                }
                String str26 = clickObjectName2;
                if (analyticsData3 == null || (value2 = analyticsData3.getValue()) == null) {
                    value2 = vVar.f67808k;
                }
                String str27 = value2;
                int i8 = vVar.f67806i;
                String str28 = (analyticsData3 == null || (context3 = analyticsData3.getContext()) == null) ? "-" : context3;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar10 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String str29 = vVar.f67807j;
                String str30 = vVar.f67801d.f66510a;
                Map<String, String> extraData2 = analyticsData3 != null ? analyticsData3.getExtraData() : null;
                aVar10.getClass();
                aVar9.d(aVar9.s(str25, str26, str27, i8, str28, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str29, str30, extraData2)));
                return Unit.f87273a;
            case 17:
                in.swiggy.android.track.v4.viewmodels.widgetvm.x xVar = (in.swiggy.android.track.v4.viewmodels.widgetvm.x) obj3;
                CTA cta3 = (CTA) obj2;
                AnalyticsData analyticsData4 = (AnalyticsData) obj;
                in.swiggy.android.track.v4.navigation.a.b(xVar.f67812e, cta3 != null ? cta3.getLink() : null, cta3 != null ? cta3.getCtaInfo() : null, 4);
                in.swiggy.android.analytics.interfaces.a aVar11 = xVar.f67819l;
                if (analyticsData4 == null || (screenName3 = analyticsData4.getScreenName()) == null) {
                    screenName3 = xVar.f67818k;
                }
                String str31 = screenName3;
                if (analyticsData4 == null || (clickObjectName3 = analyticsData4.getClickObjectName()) == null) {
                    clickObjectName3 = "click-saving-widget";
                }
                String str32 = clickObjectName3;
                if (analyticsData4 == null || (value3 = analyticsData4.getValue()) == null) {
                    value3 = xVar.f67817j;
                }
                String str33 = value3;
                int i9 = xVar.f67815h;
                String str34 = (analyticsData4 == null || (context4 = analyticsData4.getContext()) == null) ? "-" : context4;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar12 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String str35 = xVar.f67816i;
                String str36 = xVar.f67811d.f66583a;
                Map<String, String> extraData3 = analyticsData4 != null ? analyticsData4.getExtraData() : null;
                aVar12.getClass();
                aVar11.d(aVar11.s(str31, str32, str33, i9, str34, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str35, str36, extraData3)));
                return Unit.f87273a;
            case 18:
                in.swiggy.android.track.v4.viewmodels.widgetvm.d0 d0Var = (in.swiggy.android.track.v4.viewmodels.widgetvm.d0) obj3;
                d0Var.X3().d(d0Var.X3().f(d0Var.f67678l, d0Var.j(), "click-dismiss-tooltip", d0Var.f67676j, in.swiggy.android.track.v4.viewmodels.widgetvm.d0.Y3((String) obj2, (AnalyticsData) obj)));
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((in.swiggy.android.track.v4.viewmodels.widgetvm.d0) obj3).Z3((CTA) obj2, (AnalyticsData) obj);
                return Unit.f87273a;
            case 20:
                in.swiggy.android.widget.animated.carousel.compose.factory.f fVar = (in.swiggy.android.widget.animated.carousel.compose.factory.f) obj2;
                io.reactivex.disposables.a aVar13 = (io.reactivex.disposables.a) obj;
                try {
                    ((in.swiggy.android.widget.animated.carousel.compose.factory.b) obj3).a();
                    return Unit.f87273a;
                } finally {
                    fVar.i(aVar13);
                }
            case 21:
                in.swiggy.android.widget.commons.cardheader.g gVar = (in.swiggy.android.widget.commons.cardheader.g) obj3;
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) obj2;
                in.swiggy.android.commonsui.view.fonts.d dVar2 = (in.swiggy.android.commonsui.view.fonts.d) obj;
                Lazy lazy = gVar.s;
                in.swiggy.android.tejas.feature.home.model.f fVar2 = gVar.f69546a;
                if (!((Boolean) lazy.getF87262a()).booleanValue()) {
                    Pattern pattern = in.swiggy.android.commonsui.utils.a0.f32549a;
                    return in.swiggy.android.commonsui.utils.a0.a(fVar2.m(), dVar2);
                }
                Pattern pattern2 = in.swiggy.android.commonsui.utils.a0.f32549a;
                String strM = fVar2.m();
                int iA = gVar.f69551g == BusinessLine.Instamart ? kVar.a(in.swiggy.android.widget.commons.e.primary_blue) : kVar.a(in.swiggy.android.widget.commons.e.primary_orange);
                strM.getClass();
                Pattern pattern3 = in.swiggy.android.commonsui.utils.a0.b;
                pattern3.getClass();
                StringBuffer stringBuffer = new StringBuffer();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                Matcher matcher = pattern3.matcher(strM);
                while (matcher.find()) {
                    stringBuffer.setLength(0);
                    String strGroup = matcher.group();
                    strGroup.getClass();
                    String strSubstring = strGroup.substring(2, strGroup.length() - 2);
                    matcher.appendReplacement(stringBuffer, strSubstring);
                    spannableStringBuilder.append((CharSequence) stringBuffer.toString());
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(iA), spannableStringBuilder.length() - strSubstring.length(), spannableStringBuilder.length(), 33);
                }
                stringBuffer.setLength(0);
                matcher.appendTail(stringBuffer);
                spannableStringBuilder.append((CharSequence) stringBuffer.toString());
                return spannableStringBuilder;
            case 22:
                Function1 function1 = (Function1) obj3;
                List list = (List) obj2;
                in.swiggy.android.widget.dish.compose.factory.m mVar = (in.swiggy.android.widget.dish.compose.factory.m) obj;
                Restaurant restaurantA = mVar.f70805k.a();
                String str37 = restaurantA != null ? restaurantA.mId : null;
                function1.invoke(new o0(new PostableOfferRequest(str37 != null ? str37 : "", 4, list)));
                in.swiggy.android.analytics.interfaces.a aVar14 = mVar.f70796a;
                aVar14.d(aVar14.q("menu", "click-menu-category-learn-more", "", "", CollectionsKt.b0(list, ",", null, null, null, 62)));
                return Unit.f87273a;
            case 23:
                androidx.compose.foundation.lazy.grid.y yVar = (androidx.compose.foundation.lazy.grid.y) obj3;
                List list2 = (List) ((Function0) obj2).invoke();
                ((in.swiggy.android.instamart.crosssell.core.f) obj).getClass();
                Iterator it4 = list2.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        i5 = -1;
                    } else if (!Intrinsics.e(((in.swiggy.android.widget.compose.kit.h0) it4.next()).f69891d, "im_cross_sell_transient")) {
                        i5++;
                    }
                }
                if (i5 < 0 || yVar.h().p != list2.size()) {
                    return null;
                }
                return Integer.valueOf(i5);
            case 24:
                in.swiggy.android.widget.list.paging.c0 c0Var = (in.swiggy.android.widget.list.paging.c0) obj;
                kotlinx.collections.immutable.b bVar3 = (kotlinx.collections.immutable.b) ((y2) obj3).getValue();
                androidx.compose.foundation.lazy.grid.q qVar2 = (androidx.compose.foundation.lazy.grid.q) CollectionsKt.d0(((androidx.compose.foundation.lazy.grid.y) obj2).h().f3849m);
                List listW0 = CollectionsKt.w0(bVar3, (qVar2 != null ? qVar2.f3850a : 0) + 1);
                if ((listW0 instanceof Collection) && listW0.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator it5 = listW0.iterator();
                    i2 = 0;
                    while (it5.hasNext()) {
                        if (!((in.swiggy.android.widget.compose.kit.h0) it5.next()).f69892e && (i2 = i2 + 1) < 0) {
                            kotlin.collections.a0.o();
                            throw null;
                        }
                    }
                }
                int i10 = i2 - 1;
                if (i10 < 0) {
                    i10 = 0;
                }
                if (!bVar3.isEmpty()) {
                    Iterator<E> it6 = bVar3.iterator();
                    while (it6.hasNext()) {
                        if (!((in.swiggy.android.widget.compose.kit.h0) it6.next()).f69892e && (i4 = i4 + 1) < 0) {
                            kotlin.collections.a0.o();
                            throw null;
                        }
                    }
                }
                return new in.swiggy.android.widget.list.paging.l0(i10, i4, c0Var.f74653j.f74668d.size(), ((Boolean) c0Var.F.f87960a.getValue()).booleanValue());
            case 25:
                in.swiggy.android.widget.menu.horizontal.carousel.compose.factory.a aVar15 = (in.swiggy.android.widget.menu.horizontal.carousel.compose.factory.a) obj3;
                in.swiggy.android.tejas.feature.menu.carousel.model.c cVar4 = (in.swiggy.android.tejas.feature.menu.carousel.model.c) obj2;
                in.swiggy.android.widget.compose.kit.h hVar = (in.swiggy.android.widget.compose.kit.h) obj;
                in.swiggy.android.tejas.feature.menu.carousel.model.b bVar4 = (in.swiggy.android.tejas.feature.menu.carousel.model.b) CollectionsKt.firstOrNull(cVar4.a().a());
                if (bVar4 != null && (menuItemV2EntityC = bVar4.c()) != null && (data = menuItemV2EntityC.getData()) != null && (menuItem = data.getMenuItem()) != null) {
                    in.swiggy.android.analytics.interfaces.a aVar16 = aVar15.f75681a;
                    String str38 = hVar.f69878c;
                    if (StringsKt.T(str38)) {
                        str38 = null;
                    }
                    if (str38 == null) {
                        str38 = aVar15.f75682c;
                    }
                    String str39 = menuItem.mId;
                    String strE = in.swiggy.android.widget.menu.horizontal.carousel.compose.factory.a.e(cVar4);
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar17 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    RequestContextMetadata contextMetadata = cVar4.getContextMetadata();
                    String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                    String widgetId = cVar4.getWidgetId();
                    aVar17.getClass();
                    aVar16.a(aVar16.s(str38, "impression-item", str39, 1, strE, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId)));
                }
                return Unit.f87273a;
            case 26:
                in.swiggy.android.widget.multisizemxn.item.o oVar = (in.swiggy.android.widget.multisizemxn.item.o) obj3;
                in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj2;
                in.swiggy.android.repositories.interfaces.b bVar6 = (in.swiggy.android.repositories.interfaces.b) obj;
                in.swiggy.android.tejas.feature.home.model.staggeredgrid.g gVar2 = oVar.o;
                int i11 = oVar.C;
                int i12 = oVar.D;
                in.swiggy.android.mvvm.services.k kVar2 = oVar.f75971g;
                SharedPreferences sharedPreferences = oVar.n;
                in.swiggy.android.analytics.interfaces.a aVar18 = oVar.f75969e;
                in.swiggy.android.mndutils.h hVar2 = oVar.q;
                in.swiggy.android.mndutils.n nVar = oVar.r;
                String str40 = oVar.f75972h;
                int i13 = oVar.f75970f + 1;
                GridImageItem gridImageItem = oVar.f75966a;
                String id2 = gridImageItem.getId();
                String link = gridImageItem.getAction().getLink();
                return new in.swiggy.android.widget.multisizemxn.item.g(gVar2, i11, i12, kVar2, sharedPreferences, bVar5, bVar6, hVar2, nVar, aVar18, new AnalyticsData(str40, id2, link == null ? "" : link, null, null, Integer.valueOf(i13), null, oVar.f75975k, 88, null), new in.swiggy.android.widget.multisizemxn.item.l(oVar, z ? 1 : 0), new in.swiggy.android.widget.multisizemxn.item.k(oVar, i6), new in.swiggy.android.widget.multisizemxn.item.l(oVar, i6));
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                Float f2 = (Float) obj2;
                in.swiggy.android.widget.compose.kit.y yVar2 = (in.swiggy.android.widget.compose.kit.y) obj;
                if (((in.swiggy.dls.do_component_kit.floatingProgressWidget.model.b) obj3) != null && f2 != null) {
                    yVar2.f69998a.invoke(in.swiggy.android.widget.paybill.generation.compose.c.f76093a);
                }
                return Unit.f87273a;
            case 28:
                ((h1) obj).setValue(Boolean.TRUE);
                ((in.swiggy.android.widget.compose.kit.y) obj3).f69998a.invoke(new in.swiggy.android.widget.restaurant.card.compose.b0(((v0) obj2).f77121c));
                return Unit.f87273a;
            default:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, Haptic.Weak);
                ((in.swiggy.android.widget.compose.kit.y) obj2).f69998a.invoke(new in.swiggy.android.widget.restaurant.card.compose.a0(((v0) obj).f77121c));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ y(ViewModel viewModel, Object obj, String str, int i2) {
        this.f62719a = i2;
        this.b = viewModel;
        this.f62721d = obj;
        this.f62720c = str;
    }

    public /* synthetic */ y(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f62719a = i2;
        this.b = obj2;
        this.f62720c = obj3;
        this.f62721d = obj4;
    }
}
