package in.swiggy.android.dash.feedback;

import androidx.work.g;
import androidx.work.m;
import androidx.work.p;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.feedback.FeedbackRequestBody;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "in.swiggy.android.dash.feedback.DashFeedbackWorker$doWork$2", f = "DashFeedbackWorker.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Landroidx/work/p;", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Landroidx/work/p;"}, k = 3, mv = {2, 2, 0})
final class DashFeedbackWorker$doWork$2 extends SuspendLambda implements Function2<d0, d<? super p>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DashFeedbackWorker f40793a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashFeedbackWorker$doWork$2(DashFeedbackWorker dashFeedbackWorker, d dVar) {
        super(2, dVar);
        this.f40793a = dashFeedbackWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new DashFeedbackWorker$doWork$2(this.f40793a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DashFeedbackWorker$doWork$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        p mVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        DashFeedbackWorker dashFeedbackWorker = this.f40793a;
        FeedbackRequestBody feedbackRequestBody = (FeedbackRequestBody) dashFeedbackWorker.f40789g.b(dashFeedbackWorker.getInputData().b("FEEDBACK"), new DashFeedbackWorker$doWork$2$invokeSuspend$$inlined$fromJson$1().getType());
        in.swiggy.android.tejas.feature.feedback.b bVar = dashFeedbackWorker.f40790h;
        if (bVar == null || feedbackRequestBody == null) {
            mVar = null;
        } else {
            try {
                bVar.a(feedbackRequestBody).a();
                mVar = p.b();
            } catch (Exception e2) {
                w.h("DashFeedbackWorker", e2.getStackTrace().toString());
                mVar = new m();
            }
        }
        if (mVar == null) {
            g gVar = g.b;
        }
        return p.b();
    }
}
