package in.swiggy.android.mvvm.home.viewmodel;

import in.swiggy.android.mvvm.home.k0;
import in.swiggy.android.tejas.feature.edm.model.EdmPostableRating;
import in.swiggy.android.tejas.feature.edm.model.EdmRatingType;
import in.swiggy.android.tejas.feature.edm.model.RatingSource;
import in.swiggy.android.tejas.feature.launch.model.consumable.FeedbackLaunchItem;
import in.swiggy.android.tejas.oldapi.network.responses.FeedbackOrder;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements io.reactivex.functions.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f57845a;

    public /* synthetic */ g(w wVar) {
        this.f57845a = wVar;
    }

    @Override // io.reactivex.functions.a
    public final void run() {
        String str;
        w wVar = this.f57845a;
        wVar.u3.f(false);
        FeedbackOrder feedbackOrder = ((in.swiggy.android.launchApi.consumers.b) wVar.M4().get()).B;
        FeedbackLaunchItem feedbackLaunchItem = ((in.swiggy.android.launchApi.consumers.b) wVar.M4().get()).z;
        if (feedbackLaunchItem != null) {
            HashMap map = new HashMap();
            map.put("order_job_id", Long.valueOf(feedbackLaunchItem.getOrderJobId()));
            dagger.a aVar = wVar.x1;
            if (aVar == null) {
                Intrinsics.l("dashRatingsManager");
                throw null;
            }
            io.reactivex.internal.operators.single.d dVar = new io.reactivex.internal.operators.single.d(((in.swiggy.android.tejas.feature.feedback.a) aVar.get()).a(map).e(io.reactivex.schedulers.f.f86927c), io.reactivex.android.schedulers.b.a(), 0);
            ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(io.reactivex.internal.functions.c.f86442d, io.reactivex.internal.functions.c.f86443e);
            dVar.c(consumerSingleObserver);
            wVar.V3.b(consumerSingleObserver);
        } else if (feedbackOrder != null && (str = feedbackOrder.mOrderId) != null) {
            EdmPostableRating.a aVar2 = new EdmPostableRating.a();
            EdmRatingType.Companion companion = EdmRatingType.INSTANCE;
            EdmRatingType edmRatingType = EdmRatingType.restaurant;
            RatingSource ratingSource = RatingSource.HOME_CROUTON;
            companion.getClass();
            EdmRatingType.Companion.a(edmRatingType, ratingSource);
            aVar2.d(edmRatingType);
            aVar2.c(str);
            aVar2.e();
            wVar.R4().a(new k0(aVar2.a()));
            in.swiggy.android.analytics.gtm.c cVarF = ((in.swiggy.android.analytics.interfaces.a) wVar.a5().get()).f(9999, "restaurant-listing", "click-dismiss-scale ", feedbackOrder.mOrderId, feedbackOrder.orderType);
            cVarF.getClass();
            ((in.swiggy.android.analytics.interfaces.a) wVar.a5().get()).d(cVarF);
        }
        wVar.C5(true);
    }
}
