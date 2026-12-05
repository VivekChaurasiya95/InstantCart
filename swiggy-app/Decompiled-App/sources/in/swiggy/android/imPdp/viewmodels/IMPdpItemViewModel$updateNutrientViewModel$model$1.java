package in.swiggy.android.imPdp.viewmodels;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.instamart_base.product.Variation;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class IMPdpItemViewModel$updateNutrientViewModel$model$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        List listB;
        u uVar = (u) this.receiver;
        uVar.k().a(uVar.l4("click-nutrients-info"));
        if (!uVar.D3.b && !uVar.E3) {
            b0 b0Var = (b0) uVar.C3.b;
            if (b0Var != null && (listB = b0Var.f52832a.b()) != null) {
                JSONObject jSONObject = new JSONObject();
                Variation variationP4 = uVar.p4();
                String itemId = variationP4 != null ? variationP4.getItemId() : null;
                if (itemId == null) {
                    itemId = "";
                }
                jSONObject.put("item_id", itemId);
                int i2 = 0;
                for (Object obj : listB) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    in.swiggy.android.tejas.commons.feature.healthhub.a aVar = (in.swiggy.android.tejas.commons.feature.healthhub.a) obj;
                    String strA = aVar.a();
                    if (strA != null) {
                        if (StringsKt.T(strA)) {
                            strA = null;
                        }
                        if (strA != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(FirebaseAnalytics.Param.INDEX, i3);
                            String strC = aVar.c();
                            if (strC == null) {
                                strC = "";
                            }
                            jSONObject2.put("value", strC);
                            String strB = aVar.b();
                            if (strB == null) {
                                strB = "";
                            }
                            jSONObject2.put("unit", strB);
                            jSONObject.put(strA, jSONObject2);
                        }
                    }
                    i2 = i3;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("nutrition_details", jSONObject);
                uVar.k().a(uVar.k().s("impression-nutrients-info-details", "store-item-view-instamart", "-", 0, JSONObjectInstrumentation.toString(jSONObject3), com.airbnb.lottie.compose.a.t("bl", "IM")));
            }
            uVar.E3 = true;
        }
        return Unit.f87273a;
    }
}
