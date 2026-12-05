package in.swiggy.android.compose.screen.host;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails;
import in.swiggy.android.tejas.feature.menuprogressbar.model.OfferNudgePresentationInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b6 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34667a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f34668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f34669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f34670e;

    public /* synthetic */ b6(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f34667a = i2;
        this.b = obj;
        this.f34668c = obj2;
        this.f34669d = obj3;
        this.f34670e = obj4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f34667a;
        Object obj2 = this.f34670e;
        Object obj3 = this.f34669d;
        Object obj4 = this.f34668c;
        Object obj5 = this.b;
        switch (i2) {
            case 0:
                j1 j1Var = (j1) obj5;
                ((androidx.compose.runtime.d0) obj).getClass();
                in.swiggy.android.commons.utils.m mVar = new in.swiggy.android.commons.utils.m(new t7((l6) obj3, (Context) obj2, j1Var));
                j1Var.p0.observe((LifecycleOwner) obj4, mVar);
                return new i(1, j1Var, mVar);
            default:
                NudgeOfferDetails nudgeOfferDetails = (NudgeOfferDetails) obj5;
                OfferNudgePresentationInfo offerNudgePresentationInfo = (OfferNudgePresentationInfo) obj4;
                z7 z7Var = (z7) obj3;
                String str = (String) obj2;
                in.swiggy.android.repositories.cart.interfaces.cart.a aVar = (in.swiggy.android.repositories.cart.interfaces.cart.a) obj;
                aVar.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("is_forward_progress", nudgeOfferDetails.getIsForwardProgress() ? "1" : "0");
                String header = offerNudgePresentationInfo.getHeader();
                if (header == null) {
                    header = "";
                }
                String subHeader = offerNudgePresentationInfo.getSubHeader();
                jSONObject.put("coupon_text", header + " " + (subHeader != null ? subHeader : ""));
                jSONObject.put("unlock_item_total", aVar.l());
                String nudgeOffersMeta = nudgeOfferDetails.getNudgeOffersMeta();
                if (nudgeOffersMeta != null) {
                    if (StringsKt.T(nudgeOffersMeta)) {
                        nudgeOffersMeta = null;
                    }
                    if (nudgeOffersMeta != null) {
                        jSONObject.put("nudge_offers_meta", nudgeOffersMeta);
                    }
                }
                String lockedOfferId = nudgeOfferDetails.getLockedOfferId();
                if (lockedOfferId != null) {
                    if (StringsKt.T(lockedOfferId)) {
                        lockedOfferId = null;
                    }
                    if (lockedOfferId != null) {
                        jSONObject.put("locked_offer_id", lockedOfferId);
                    }
                }
                List unlockedOfferIds = nudgeOfferDetails.getUnlockedOfferIds();
                if (unlockedOfferIds != null) {
                    List list = unlockedOfferIds.isEmpty() ? null : unlockedOfferIds;
                    if (list != null) {
                        jSONObject.put("unlocked_offer_id", CollectionsKt.b0(list, ", ", null, null, null, 62));
                    }
                }
                in.swiggy.android.analytics.interfaces.a aVar2 = z7Var.f35972e;
                aVar2.a(aVar2.q("menu", "impression-offer-progress-nudge", str, null, JSONObjectInstrumentation.toString(jSONObject)));
                return Unit.f87273a;
        }
    }
}
