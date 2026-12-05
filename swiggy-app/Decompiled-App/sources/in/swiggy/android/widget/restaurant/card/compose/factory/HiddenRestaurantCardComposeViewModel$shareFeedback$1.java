package in.swiggy.android.widget.restaurant.card.compose.factory;

import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.restaurant.card.compose.HiddenRestaurantCardState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class HiddenRestaurantCardComposeViewModel$shareFeedback$1 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m346invoke() {
        c cVar = (c) this.receiver;
        RestaurantEntity restaurantEntity = cVar.f76847a;
        if (cVar.f76855j) {
            return;
        }
        in.swiggy.android.analytics.interfaces.a aVar = cVar.f76849d.f76860a;
        String str = cVar.b;
        String str2 = restaurantEntity.getData().mId;
        int i2 = cVar.f76848c;
        AnalyticsData analyticsData = restaurantEntity.getAnalyticsData();
        aVar.d(aVar.v(i2, str, "click-submit-feedback", str2, analyticsData != null ? analyticsData.getExtraData() : null));
        q0 q0Var = cVar.f76857l;
        in.swiggy.android.widget.restaurant.card.compose.m mVarG = cVar.g(HiddenRestaurantCardState.FeedbackReceived);
        q0Var.getClass();
        q0Var.l(null, mVarG);
        kotlinx.coroutines.n.w(cVar.f76856k, null, null, new HiddenRestaurantCardComposeViewModel$onFeedbackReceived$1(cVar, null), 3);
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        m346invoke();
        return Unit.f87273a;
    }
}
