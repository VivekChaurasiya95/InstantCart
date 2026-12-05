package in.swiggy.android.services;

import androidx.work.m;
import androidx.work.p;
import in.swiggy.android.tejas.rating.IRatingSubmitApi;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.services.ImRatingSubmitWorker$doWork$2", f = "ImRatingSubmitWorker.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Landroidx/work/p;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Landroidx/work/p;"}, k = 3, mv = {2, 2, 0})
final class ImRatingSubmitWorker$doWork$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super p>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f64284a;
    public final /* synthetic */ ImRatingSubmitWorker b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImRatingSubmitWorker$doWork$2(ImRatingSubmitWorker imRatingSubmitWorker, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = imRatingSubmitWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ImRatingSubmitWorker$doWork$2 imRatingSubmitWorker$doWork$2 = new ImRatingSubmitWorker$doWork$2(this.b, dVar);
        imRatingSubmitWorker$doWork$2.f64284a = obj;
        return imRatingSubmitWorker$doWork$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImRatingSubmitWorker$doWork$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object mVar;
        ImRatingSubmitWorker imRatingSubmitWorker = this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        try {
            in.swiggy.android.tejas.feature.edm.model.e eVar = (in.swiggy.android.tejas.feature.edm.model.e) imRatingSubmitWorker.f64282g.b(imRatingSubmitWorker.getInputData().b("ImRatingSubmitWorker.imRatingSubmit"), new ImRatingSubmitWorker$doWork$2$invokeSuspend$$inlined$fromJson$1().getType());
            IRatingSubmitApi iRatingSubmitApi = imRatingSubmitWorker.f64283h;
            if (iRatingSubmitApi == null || eVar == null) {
                mVar = null;
            } else {
                try {
                    iRatingSubmitApi.postSubmitRating(eVar).c();
                    mVar = p.b();
                } catch (Exception unused) {
                    mVar = new m();
                }
            }
            return mVar == null ? new m() : mVar;
        } catch (Exception unused2) {
            return new m();
        }
    }
}
