package in.swiggy.android.widget.rig.compose.factory;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonComms;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonCommsItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class RigBaseComposeViewModel$_itemFlow$1 extends FunctionReferenceImpl implements Function1<in.swiggy.android.widget.rig.compose.kit.n, Unit> {
    /* JADX WARN: Code duplicated, block: B:68:0x0127  */
    /* JADX WARN: Code duplicated, block: B:69:0x012d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0130  */
    /* JADX WARN: Code duplicated, block: B:72:0x0135  */
    /* JADX WARN: Code duplicated, block: B:74:0x0138  */
    /* JADX WARN: Code duplicated, block: B:80:0x0149  */
    /* JADX WARN: Code duplicated, block: B:92:0x0182  */
    /* JADX WARN: Code duplicated, block: B:94:0x0185  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a5  */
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
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws JSONException {
        String strB;
        String screenName;
        String value;
        int iIntValue;
        LinkedHashMap linkedHashMapS;
        ListingMenuItem listingMenuItem;
        MenuItem menuItem;
        PriceComparisonComms priceComparisonComms;
        PriceComparisonComms priceComparisonComms2;
        ArrayList data;
        Object obj2;
        Integer position;
        TextMessage title;
        in.swiggy.android.widget.rig.compose.kit.n nVar = (in.swiggy.android.widget.rig.compose.kit.n) obj;
        nVar.getClass();
        e eVar = (e) this.receiver;
        AnalyticsData analyticsData = eVar.b;
        if (!eVar.D && ((Boolean) eVar.r.invoke()).booleanValue()) {
            if (nVar.equals(in.swiggy.android.widget.rig.compose.kit.j.f77730a)) {
                Restaurant restaurant = eVar.s;
                if (!eVar.E && restaurant.q()) {
                    OrderabilityCommunication orderabilityCommunication = restaurant.orderabilityCommunication;
                    if ((orderabilityCommunication != null ? orderabilityCommunication.getTitle() : null) != null) {
                        eVar.E = true;
                        OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
                        if (orderabilityCommunication2 != null && (title = orderabilityCommunication2.getTitle()) != null) {
                            in.swiggy.android.analytics.interfaces.a aVar = eVar.f77487k;
                            aVar.a(aVar.i(analyticsData != null ? analyticsData.getScreenName() : null, "impression-dish-preorder-comm", restaurant.mId, null, title.getText(), androidx.compose.ui.unit.a.q("category", x0.l("PH", String.valueOf(in.swiggy.android.dish.dishviewmodels.h0.T(restaurant) || restaurant.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a()))));
                        }
                    }
                }
            } else if (nVar.equals(in.swiggy.android.widget.rig.compose.kit.d.f77670a)) {
                int size = eVar.y.size();
                if (!eVar.F && size > 1) {
                    if (eVar.t) {
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.k kVar = (in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.k) CollectionsKt.d0(eVar.x);
                        if (kVar != null) {
                            in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.d dVar = eVar.f77485i;
                            com.google.net.cronet.okhttptransport.b bVar = dVar.f73259d;
                            in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.k kVarN = in.swiggy.android.swiggylynx.utils.f.N(kVar);
                            IFeatureFlags iFeatureFlags = dVar.f73262g;
                            String str = kVar.b.adTrackingID;
                            strB = bVar.m(in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.k.a(kVarN, null, null, null, (!com.airbnb.lottie.compose.a.C(iFeatureFlags, "fmp_rdg_collection_ads", false) || str == null || StringsKt.T(str)) ? false : true, 98303), "direct");
                            String str2 = strB;
                            eVar.F = true;
                            in.swiggy.android.analytics.interfaces.a aVar2 = eVar.f77487k;
                            if (analyticsData != null) {
                                screenName = analyticsData.getScreenName();
                            } else {
                                screenName = null;
                            }
                            if (analyticsData != null) {
                                value = analyticsData.getValue();
                            } else {
                                value = null;
                            }
                            if (value == null) {
                                value = "";
                            }
                            String str3 = value;
                            if (analyticsData != null || (position = analyticsData.getPosition()) == null) {
                                iIntValue = 0;
                            } else {
                                iIntValue = position.intValue();
                            }
                            linkedHashMapS = kotlin.collections.p0.s((Map) eVar.v.getF87262a());
                            if (eVar.f77489m && (listingMenuItem = (ListingMenuItem) CollectionsKt.d0(eVar.f77478a.getData().getMenuItems())) != null && (menuItem = listingMenuItem.getMenuItem()) != null && (priceComparisonComms = menuItem.priceComparisonComms) != null) {
                                priceComparisonComms2 = priceComparisonComms.getData().isEmpty() ? null : priceComparisonComms;
                                if (priceComparisonComms2 != null) {
                                    Object obj3 = priceComparisonComms2.getData().get(0);
                                    obj3.getClass();
                                    JSONObject jSONObjectO = e.o((PriceComparisonCommsItem) obj3);
                                    data = priceComparisonComms2.getData();
                                    if (1 < data.size()) {
                                        obj2 = data.get(1);
                                    } else {
                                        Object obj4 = priceComparisonComms2.getData().get(0);
                                        obj4.getClass();
                                        obj2 = (PriceComparisonCommsItem) obj4;
                                    }
                                    JSONObject jSONObjectO2 = e.o((PriceComparisonCommsItem) obj2);
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("default_state", jSONObjectO);
                                    jSONObject.put("flipped_state", jSONObjectO2);
                                    linkedHashMapS.put("flip_text", JSONObjectInstrumentation.toString(jSONObject));
                                }
                            }
                            aVar2.a(aVar2.s(screenName, "impression-horizontal-end", str3, iIntValue, str2, linkedHashMapS));
                        }
                    } else {
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.j jVar = (in.swiggy.android.widget.horizontal.menu.item.compose.factory.j) CollectionsKt.d0(eVar.w);
                        if (jVar != null) {
                            in.swiggy.android.widget.horizontal.menu.item.compose.factory.d dVar2 = eVar.f77484h;
                            in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar3 = dVar2.f73128d;
                            in.swiggy.android.widget.horizontal.menu.item.compose.factory.j jVarL = com.bumptech.glide.f.L(jVar);
                            IFeatureFlags iFeatureFlags2 = dVar2.f73131g;
                            String str4 = jVar.b.adTrackingID;
                            strB = aVar3.B(in.swiggy.android.widget.horizontal.menu.item.compose.factory.j.a(jVarL, null, null, null, (!com.airbnb.lottie.compose.a.C(iFeatureFlags2, "fmp_rdg_collection_ads", false) || str4 == null || StringsKt.T(str4)) ? false : true, 98303), "direct");
                            String str5 = strB;
                            eVar.F = true;
                            in.swiggy.android.analytics.interfaces.a aVar4 = eVar.f77487k;
                            if (analyticsData != null) {
                                screenName = analyticsData.getScreenName();
                            } else {
                                screenName = null;
                            }
                            if (analyticsData != null) {
                                value = analyticsData.getValue();
                            } else {
                                value = null;
                            }
                            if (value == null) {
                                value = "";
                            }
                            String str6 = value;
                            if (analyticsData != null) {
                                iIntValue = 0;
                            } else {
                                iIntValue = 0;
                            }
                            linkedHashMapS = kotlin.collections.p0.s((Map) eVar.v.getF87262a());
                            if (eVar.f77489m) {
                                if (priceComparisonComms.getData().isEmpty()) {
                                }
                                if (priceComparisonComms2 != null) {
                                    Object obj5 = priceComparisonComms2.getData().get(0);
                                    obj5.getClass();
                                    JSONObject jSONObjectO3 = e.o((PriceComparisonCommsItem) obj5);
                                    data = priceComparisonComms2.getData();
                                    if (1 < data.size()) {
                                        obj2 = data.get(1);
                                    } else {
                                        Object obj6 = priceComparisonComms2.getData().get(0);
                                        obj6.getClass();
                                        obj2 = (PriceComparisonCommsItem) obj6;
                                    }
                                    JSONObject jSONObjectO4 = e.o((PriceComparisonCommsItem) obj2);
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("default_state", jSONObjectO3);
                                    jSONObject2.put("flipped_state", jSONObjectO4);
                                    linkedHashMapS.put("flip_text", JSONObjectInstrumentation.toString(jSONObject2));
                                }
                            }
                            aVar4.a(aVar4.s(screenName, "impression-horizontal-end", str6, iIntValue, str5, linkedHashMapS));
                        }
                    }
                }
            }
        }
        return Unit.f87273a;
    }
}
