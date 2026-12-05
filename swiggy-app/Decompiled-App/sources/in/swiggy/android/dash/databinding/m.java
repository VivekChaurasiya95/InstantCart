package in.swiggy.android.dash.databinding;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import in.swiggy.android.dash.feedback.DashFeedbackWorker;
import in.swiggy.android.dash.feedback.FeedbackFragment;
import in.swiggy.android.tejas.feature.feedback.FeedbackRequestBody;
import in.swiggy.android.tejas.feature.feedback.Rating;
import in.swiggy.android.tejas.feature.launch.model.consumable.FeedbackLaunchItem;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40783a;
    public in.swiggy.android.dash.feedback.b b;

    public /* synthetic */ m(int i2) {
        this.f40783a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f40783a) {
            case 0:
                in.swiggy.android.dash.feedback.b bVar = this.b;
                in.swiggy.android.dash.feedback.a aVar = bVar.f40795a;
                FeedbackRequestBody feedbackRequestBody = new FeedbackRequestBody(null, null, null);
                FeedbackLaunchItem feedbackLaunchItem = bVar.b;
                feedbackRequestBody.b(feedbackLaunchItem != null ? Long.valueOf(feedbackLaunchItem.getOrderJobId()) : null);
                feedbackRequestBody.a((String) bVar.f40798e.b);
                ArrayList arrayList = new ArrayList();
                for (in.swiggy.android.dash.feedback.viewmodels.b bVar2 : bVar.f40797d) {
                    Rating rating = new Rating(null, null, null, null);
                    rating.e(Integer.valueOf(bVar2.b));
                    rating.c(bVar2.f40805c);
                    rating.b(Integer.valueOf(bVar2.f40807e.b));
                    ArrayList arrayList2 = new ArrayList();
                    for (in.swiggy.android.dash.feedback.viewmodels.a aVar2 : bVar2.f40809g) {
                        if (aVar2.f40803c.b) {
                            arrayList2.add(Integer.valueOf(aVar2.f40802a));
                        }
                    }
                    rating.a(CollectionsKt.D0(arrayList2));
                    arrayList.add(rating);
                }
                feedbackRequestBody.c(arrayList);
                aVar.getClass();
                FeedbackFragment feedbackFragment = aVar.f40794a;
                Context f30397e = feedbackFragment.getF30397e();
                if (f30397e != null) {
                    NetworkType networkType = NetworkType.NOT_REQUIRED;
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    NetworkType networkType2 = NetworkType.CONNECTED;
                    androidx.work.e eVar = new androidx.work.e(com.airbnb.lottie.compose.a.e(networkType2, null), networkType2, false, false, false, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("FEEDBACK", kotlin.jvm.internal.m.t().c(feedbackRequestBody));
                    androidx.work.g gVar = new androidx.work.g(linkedHashMap);
                    com.bumptech.glide.e.V(gVar);
                    androidx.work.t tVar = new androidx.work.t(DashFeedbackWorker.class);
                    tVar.f12388c.f12657e = gVar;
                    tVar.f12388c.f12662j = eVar;
                    androidx.work.u uVar = (androidx.work.u) tVar.b();
                    androidx.work.impl.q qVarE = androidx.work.impl.q.e(f30397e);
                    qVarE.getClass();
                    qVarE.c("DashFeedbackWorker", ExistingWorkPolicy.APPEND, uVar);
                }
                FragmentActivity activity = feedbackFragment.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                break;
            default:
                FragmentActivity activity2 = this.b.f40795a.f40794a.getActivity();
                if (activity2 != null) {
                    activity2.finish();
                }
                break;
        }
        return null;
    }
}
