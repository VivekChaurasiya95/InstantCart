package in.swiggy.android.commonapp.search.compose.result.overlays;

import com.google.mlkit.vision.common.InputImage;
import io.reactivex.internal.operators.flowable.FlowableInternalHelper$RequestMax;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonapp.search.compose.result.overlays.SearchFeedbackAcknowledgementSourceImpl$links$1", f = "SearchFeedbackAcknowledgementSourceImpl.kt", l = {InputImage.IMAGE_FORMAT_YUV_420_888}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/n;", "", "", "<anonymous>", "(Lkotlinx/coroutines/channels/n;)V"}, k = 3, mv = {2, 2, 0})
final class SearchFeedbackAcknowledgementSourceImpl$links$1 extends SuspendLambda implements Function2<kotlinx.coroutines.channels.n, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31602a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f31603c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchFeedbackAcknowledgementSourceImpl$links$1(n nVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f31603c = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchFeedbackAcknowledgementSourceImpl$links$1 searchFeedbackAcknowledgementSourceImpl$links$1 = new SearchFeedbackAcknowledgementSourceImpl$links$1(this.f31603c, dVar);
        searchFeedbackAcknowledgementSourceImpl$links$1.b = obj;
        return searchFeedbackAcknowledgementSourceImpl$links$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchFeedbackAcknowledgementSourceImpl$links$1) create((kotlinx.coroutines.channels.n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.channels.n nVar = (kotlinx.coroutines.channels.n) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f31602a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.accounts.components.ui.header.c cVar = new in.swiggy.android.accounts.components.ui.header.c((LambdaSubscriber) this.f31603c.f31653a.i(io.reactivex.android.schedulers.b.a()).m(new com.google.firebase.crashlytics.internal.concurrency.b(new l(nVar, 0), 26), new com.google.firebase.crashlytics.internal.concurrency.b(new l(nVar, 1), 27), new m(nVar, 0), FlowableInternalHelper$RequestMax.INSTANCE), 19);
            this.b = null;
            this.f31602a = 1;
            if (kotlinx.coroutines.channels.l.b(nVar, cVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
