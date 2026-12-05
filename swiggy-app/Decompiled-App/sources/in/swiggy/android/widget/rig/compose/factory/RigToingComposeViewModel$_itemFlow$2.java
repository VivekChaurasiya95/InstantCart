package in.swiggy.android.widget.rig.compose.factory;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonComms;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonCommsItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.rig.compose.kit.u1;
import in.swiggy.android.widget.rig.compose.kit.x1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class RigToingComposeViewModel$_itemFlow$2 extends FunctionReferenceImpl implements Function1<in.swiggy.android.widget.rig.compose.kit.n, Unit> {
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
        o0 o0Var;
        Integer position;
        PriceComparisonComms priceComparisonComms;
        ArrayList data;
        OrderabilityCommunication orderabilityCommunication;
        TextMessage title;
        in.swiggy.android.widget.rig.compose.kit.n nVar = (in.swiggy.android.widget.rig.compose.kit.n) obj;
        nVar.getClass();
        q0 q0Var = (q0) this.receiver;
        AnalyticsData analyticsData = q0Var.b;
        if (!q0Var.x && ((Boolean) q0Var.o.invoke()).booleanValue()) {
            int iIntValue = 0;
            iIntValue = 0;
            if (nVar.equals(x1.f77846a)) {
                Restaurant restaurant = q0Var.p;
                if (!q0Var.z && restaurant.q()) {
                    OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
                    if ((orderabilityCommunication2 != null ? orderabilityCommunication2.getTitle() : null) != null && (orderabilityCommunication = restaurant.orderabilityCommunication) != null && (title = orderabilityCommunication.getTitle()) != null) {
                        q0Var.z = true;
                        in.swiggy.android.analytics.interfaces.a aVar = q0Var.f77566h;
                        aVar.a(aVar.i(analyticsData != null ? analyticsData.getScreenName() : null, "impression-dish-preorder-comm", restaurant.mId, null, title.getText(), androidx.compose.ui.unit.a.q("category", x0.l("PH", String.valueOf(in.swiggy.android.dish.dishviewmodels.h0.T(restaurant) || restaurant.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a()))));
                    }
                }
            } else if (nVar.equals(u1.f77824a)) {
                ArrayList arrayList = q0Var.s;
                if (!q0Var.A) {
                    if (arrayList.size() + (q0Var.t == null ? 0 : 1) > 1 && (o0Var = (o0) CollectionsKt.d0(arrayList)) != null) {
                        LinkedHashMap linkedHashMapS = kotlin.collections.p0.s(q0Var.r);
                        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) q0Var.f77569k).a();
                        if (appTypeA != null && com.bumptech.glide.d.h0(appTypeA) && (priceComparisonComms = o0Var.f77556a.getMenuItem().priceComparisonComms) != null && (data = priceComparisonComms.getData()) != null) {
                            if (data.isEmpty()) {
                                data = null;
                            }
                            if (data != null) {
                                PriceComparisonCommsItem priceComparisonCommsItem = (PriceComparisonCommsItem) CollectionsKt.U(data);
                                PriceComparisonCommsItem priceComparisonCommsItem2 = (PriceComparisonCommsItem) CollectionsKt.W(1, data);
                                if (priceComparisonCommsItem2 == null) {
                                    priceComparisonCommsItem2 = priceComparisonCommsItem;
                                }
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("default_state", q0.h(priceComparisonCommsItem));
                                jSONObject.put("flipped_state", q0.h(priceComparisonCommsItem2));
                                linkedHashMapS.put("flip_text", JSONObjectInstrumentation.toString(jSONObject));
                            }
                        }
                        q0Var.A = true;
                        in.swiggy.android.analytics.interfaces.a aVar2 = q0Var.f77566h;
                        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
                        String value = analyticsData != null ? analyticsData.getValue() : null;
                        if (value == null) {
                            value = "";
                        }
                        String str = value;
                        if (analyticsData != null && (position = analyticsData.getPosition()) != null) {
                            iIntValue = position.intValue();
                        }
                        aVar2.a(aVar2.s(screenName, "impression-horizontal-end", str, iIntValue, (String) o0Var.b.f73393c.invoke(), linkedHashMapS));
                    }
                }
            }
        }
        return Unit.f87273a;
    }
}
