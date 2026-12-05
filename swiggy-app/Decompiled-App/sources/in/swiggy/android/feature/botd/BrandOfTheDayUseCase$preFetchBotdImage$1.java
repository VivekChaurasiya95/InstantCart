package in.swiggy.android.feature.botd;

import android.content.Context;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.contextservice.b;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.glide.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.feature.botd.BrandOfTheDayUseCase$preFetchBotdImage$1", f = "BrandOfTheDayUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BrandOfTheDayUseCase$preFetchBotdImage$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f47746a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrandOfTheDayUseCase$preFetchBotdImage$1(a aVar, String str, d dVar) {
        super(2, dVar);
        this.f47746a = aVar;
        this.b = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new BrandOfTheDayUseCase$preFetchBotdImage$1(this.f47746a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BrandOfTheDayUseCase$preFetchBotdImage$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        a aVar = this.f47746a;
        in.swiggy.android.commons.utils.contextservice.c cVar = aVar.f47748c;
        String strI = in.swiggy.android.commons.utils.contextservice.c.i(((b) cVar).b.d(), ((b) aVar.f47748c).b.c(), 192, cVar, aVar.f47749d, this.b, false, false);
        Context f30397e = aVar.f47750e.f42432a.getF30397e();
        if (f30397e != null) {
            try {
                ((in.swiggy.android.commonsui.glide.d) ((e) com.bumptech.glide.c.d(f30397e.getApplicationContext())).l().Y(strI)).p0(new com.bumptech.glide.load.engine.d(BucketKey$BucketKeyValue.AGGRESSIVE)).a0(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
            } catch (Exception e2) {
                w.l("ImagePreFetcher", e2);
            }
        }
        return Unit.f87273a;
    }
}
