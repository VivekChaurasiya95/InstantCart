package in.swiggy.android.widget.restaurant.card.compose.factory;

import android.net.Uri;
import com.payu.threedsbase.constants.APIConstants;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.apputils.models.ExplicitSignalConfigDetails;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.j0;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import in.swiggy.android.widget.restaurant.card.compose.HiddenRestaurantCardState;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends in.swiggy.android.widget.compose.kit.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RestaurantEntity f76847a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f76848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f76849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b2 f76850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j0 f76851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f76852g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f76853h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LambdaSubscriber f76854i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f76855j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.concurrent.futures.q f76856k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q0 f76857l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e0 f76858m;

    public c(RestaurantEntity restaurantEntity, String str, int i2, e eVar, b2 b2Var, j0 j0Var, r rVar, Function0 function0) {
        str.getClass();
        b2Var.getClass();
        j0Var.getClass();
        rVar.getClass();
        this.f76847a = restaurantEntity;
        this.b = str;
        this.f76848c = i2;
        this.f76849d = eVar;
        this.f76850e = b2Var;
        this.f76851f = j0Var;
        this.f76852g = rVar;
        this.f76853h = function0;
        w1 w1VarD = kotlinx.coroutines.n.d();
        kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
        this.f76856k = kotlinx.coroutines.n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.internal.m.f88127a.f87714d));
        q0 q0VarA = kotlinx.coroutines.flow.i.a(g(HiddenRestaurantCardState.Hidden));
        this.f76857l = q0VarA;
        this.f76858m = kotlinx.coroutines.flow.i.d(q0VarA);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void a() {
        if (this.f76855j) {
            return;
        }
        this.f76855j = true;
        kotlinx.coroutines.n.h(this.f76856k, null);
        LambdaSubscriber lambdaSubscriber = this.f76854i;
        e eVar = this.f76849d;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
            eVar.f76865g.c(lambdaSubscriber);
        }
        this.f76854i = null;
        d dVar = eVar.f76869k;
        if ((dVar != null ? dVar.f76859a : null) == this) {
            eVar.f76869k = null;
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f76858m;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        bVar.getClass();
        if (this.f76855j || !((Boolean) this.f76853h.invoke()).booleanValue()) {
            return;
        }
        in.swiggy.android.widget.restaurant.card.compose.h hVar = bVar instanceof in.swiggy.android.widget.restaurant.card.compose.h ? (in.swiggy.android.widget.restaurant.card.compose.h) bVar : null;
        if (hVar == null) {
            return;
        }
        int i2 = 1;
        if (hVar instanceof in.swiggy.android.widget.restaurant.card.compose.e) {
            h(true);
            return;
        }
        if (hVar instanceof in.swiggy.android.widget.restaurant.card.compose.g) {
            if (i().n) {
                return;
            }
            o("Undo");
            in.swiggy.android.widget.restaurant.card.compose.m mVarN = in.swiggy.android.widget.restaurant.card.compose.m.n(i(), true);
            q0 q0Var = this.f76857l;
            q0Var.getClass();
            q0Var.l(null, mVarN);
            a aVar = new a(this, 1);
            r rVar = this.f76852g;
            rVar.getClass();
            r.d(rVar, false, new q(aVar, rVar), new q(rVar, aVar, i2));
            return;
        }
        if (!(hVar instanceof in.swiggy.android.widget.restaurant.card.compose.f)) {
            androidx.work.impl.model.p.j();
            return;
        }
        if (i().n) {
            return;
        }
        d dVar = new d(this, new HiddenRestaurantCardComposeViewModel$shareFeedback$1(0, this, c.class, "onFeedbackReceived", "onFeedbackReceived()V", 0));
        e eVar = this.f76849d;
        eVar.f76869k = dVar;
        o("Tell us more");
        in.swiggy.android.analytics.interfaces.a aVar2 = eVar.f76860a;
        RestaurantEntity restaurantEntity = this.f76847a;
        String str = restaurantEntity.getData().mId;
        AnalyticsData analyticsData = restaurantEntity.getAnalyticsData();
        aVar2.a(aVar2.v(this.f76848c, this.b, "impression-submit-feedback", str, analyticsData != null ? analyticsData.getExtraData() : null));
        AnalyticsData analyticsData2 = restaurantEntity.getAnalyticsData();
        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
        String str2 = this.b;
        str2.getClass();
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("https").authority("webviews.swiggy.com").appendPath("feedback").appendPath("hide_signal_feedback.html").appendQueryParameter("restaurant_name", restaurantEntity.getData().mName).appendQueryParameter(CollectionLinkProcessor.QUERY_PARAM_REST_ID, restaurantEntity.getData().mId).appendQueryParameter(LogCategory.CONTEXT, "HideRestaurantSignalFeedback").appendQueryParameter(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, restaurantEntity.getWidgetId());
        RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, contextMetadata != null ? contextMetadata.getRequestId() : null);
        String str3 = extraData != null ? extraData.get("collection_id") : null;
        if (str3 == null) {
            str3 = "";
        }
        String string = builderAppendQueryParameter2.appendQueryParameter("collection_id", str3).appendQueryParameter("background_transparency", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).appendQueryParameter("pageType", str2).build().toString();
        string.getClass();
        String string2 = new Uri.Builder().scheme("swiggy").authority("externalWidget").appendQueryParameter("banner_type", "WEBVIEW").appendQueryParameter(APIConstants.BIN_INFO_CARD_TYPE, "HALF_CARD").appendQueryParameter(PaymentConstants.URL, string).build().toString();
        string2.getClass();
        this.f76850e.f69854a.a(new h1("deeplink", string2, null, null, null, null, null, new p(this, 3), 124));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final in.swiggy.android.widget.restaurant.card.compose.m g(HiddenRestaurantCardState hiddenRestaurantCardState) {
        ExplicitSignalConfigDetails feedbackReceived;
        String string;
        HiddenRestaurantCardState hiddenRestaurantCardState2 = HiddenRestaurantCardState.Hidden;
        e eVar = this.f76849d;
        in.swiggy.android.mvvm.services.k kVar = eVar.f76867i;
        in.swiggy.android.widget.restaurant.commons.services.i iVar = eVar.f76863e;
        if (hiddenRestaurantCardState == hiddenRestaurantCardState2) {
            in.swiggy.android.apputils.models.a aVarA = iVar.a();
            if (aVarA != null) {
                feedbackReceived = aVarA.getHiddenCard();
            } else {
                feedbackReceived = null;
            }
        } else {
            in.swiggy.android.apputils.models.a aVarA2 = iVar.a();
            if (aVarA2 != null) {
                feedbackReceived = aVarA2.getFeedbackReceived();
            } else {
                feedbackReceived = null;
            }
        }
        RestaurantEntity restaurantEntity = this.f76847a;
        String strK = defpackage.w.k("hidden-", restaurantEntity.getData().mId);
        String str = restaurantEntity.getData().mId;
        str.getClass();
        if (hiddenRestaurantCardState == hiddenRestaurantCardState2) {
            String str2 = feedbackReceived != null ? feedbackReceived.getIn.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer.TITLE java.lang.String() : null;
            String str3 = restaurantEntity.getData().mName;
            if (str3 == null) {
                str3 = "";
            }
            string = str2 != null ? StringsKt.u0(str2).toString() : null;
            if (string == null) {
                string = "";
            }
            int iQ = StringsKt.Q(string, '{', 0, 6);
            int iV = StringsKt.V(string, '}', 0, 6);
            if (iQ >= 0 && iV >= iQ) {
                string = androidx.camera.camera2.internal.l.o(StringsKt.Y(string, iQ, iV + 1).toString(), str3);
            }
        } else {
            string = feedbackReceived != null ? feedbackReceived.getIn.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer.TITLE java.lang.String() : null;
            if (string == null) {
                string = "";
            }
        }
        String subtitle = feedbackReceived != null ? feedbackReceived.getSubtitle() : null;
        if (subtitle == null) {
            subtitle = "";
        }
        String string2 = kVar.getString(in.swiggy.android.widget.restaurant.card.compose.t.restaurant_hide_undo);
        String string3 = kVar.getString(in.swiggy.android.widget.restaurant.card.compose.t.restaurant_hide_tell_us_more);
        int i2 = in.swiggy.android.widget.restaurant.card.compose.t.restaurant_hidden_card_a11y;
        String str4 = restaurantEntity.getData().mName;
        if (str4 == null) {
            str4 = "";
        }
        String str5 = restaurantEntity.getData().mName;
        return new in.swiggy.android.widget.restaurant.card.compose.m(strK, str, string, subtitle, hiddenRestaurantCardState, string2, string3, kVar.d(i2, str4, str5 != null ? str5 : ""), kVar.getString(in.swiggy.android.widget.restaurant.card.compose.t.restaurant_close_card_a11y), kVar.getString(in.swiggy.android.widget.restaurant.card.compose.t.restaurant_undo_a11y), kVar.getString(in.swiggy.android.widget.restaurant.card.compose.t.restaurant_feedback_a11y), false, new k2(1.0f), l2.b);
    }

    public final void h(boolean z) {
        e eVar = this.f76849d;
        d dVar = eVar.f76869k;
        if ((dVar != null ? dVar.f76859a : null) == this) {
            eVar.f76869k = null;
        }
        o("Hide Restaurant");
        if (z) {
            in.swiggy.android.analytics.interfaces.a aVar = eVar.f76860a;
            RestaurantEntity restaurantEntity = this.f76847a;
            String str = restaurantEntity.getData().mId;
            AnalyticsData analyticsData = restaurantEntity.getAnalyticsData();
            aVar.d(aVar.v(this.f76848c, this.b, "click-close-hide-comm", str, analyticsData != null ? analyticsData.getExtraData() : null));
        }
        this.f76851f.c(false);
    }

    public final in.swiggy.android.widget.restaurant.card.compose.m i() {
        Object value = this.f76857l.getValue();
        value.getClass();
        return (in.swiggy.android.widget.restaurant.card.compose.m) value;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        e eVar = this.f76849d;
        io.reactivex.disposables.b bVarK = eVar.f76868j.k(new b(0, new a(this, 0)));
        eVar.f76865g.b(bVarK);
        this.f76854i = (LambdaSubscriber) bVarK;
    }

    public final void o(String str) {
        in.swiggy.android.analytics.interfaces.a aVar = this.f76849d.f76860a;
        RestaurantEntity restaurantEntity = this.f76847a;
        String str2 = restaurantEntity.getData().mId;
        AnalyticsData analyticsData = restaurantEntity.getAnalyticsData();
        aVar.d(aVar.s(this.b, "click-hide-comm", str2, this.f76848c, str, analyticsData != null ? analyticsData.getExtraData() : null));
    }
}
