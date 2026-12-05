package in.swiggy.android.services;

import androidx.work.m;
import androidx.work.p;
import com.facebook.appevents.j;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.edm.IEdmApi;
import in.swiggy.android.tejas.feature.edm.model.EdmPostableRating;
import in.swiggy.android.tejas.feature.edm.model.EdmRatingType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.services.EdmPostFeedbackWorker$doWork$2", f = "EdmPostFeedbackWorker.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Landroidx/work/p;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Landroidx/work/p;"}, k = 3, mv = {2, 2, 0})
final class EdmPostFeedbackWorker$doWork$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super p>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EdmPostFeedbackWorker f64262a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EdmPostFeedbackWorker$doWork$2(EdmPostFeedbackWorker edmPostFeedbackWorker, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f64262a = edmPostFeedbackWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new EdmPostFeedbackWorker$doWork$2(this.f64262a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EdmPostFeedbackWorker$doWork$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        final EdmPostFeedbackWorker edmPostFeedbackWorker = this.f64262a;
        final EdmPostableRating edmPostableRating = (EdmPostableRating) edmPostFeedbackWorker.f64260h.b(edmPostFeedbackWorker.getInputData().b("EdmPostFeedbackWorker.edmPostableFeedback"), new EdmPostFeedbackWorker$doWork$2$invokeSuspend$$inlined$fromJson$1().getType());
        p pVar = (p) j.M(edmPostFeedbackWorker.f64259g, edmPostFeedbackWorker.f64261i, edmPostableRating, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.services.b
            @Override // kotlin.jvm.functions.c
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                EdmRatingType ratingType;
                EdmPostFeedbackWorker edmPostFeedbackWorker2 = edmPostFeedbackWorker;
                IEdmApi iEdmApi = (IEdmApi) obj2;
                EdmPostableRating edmPostableRating2 = (EdmPostableRating) obj4;
                EdmPostableRating edmPostableRating3 = edmPostableRating;
                if (edmPostableRating3 != null) {
                    try {
                        ratingType = edmPostableRating3.getRatingType();
                    } catch (Exception e2) {
                        w.h("EdmPostFeedbackWorker", e2.getStackTrace().toString());
                        return new m();
                    }
                } else {
                    ratingType = null;
                }
                if (ratingType != EdmRatingType.spin) {
                }
                return p.b();
            }
        });
        return pVar == null ? new m() : pVar;
    }
}
