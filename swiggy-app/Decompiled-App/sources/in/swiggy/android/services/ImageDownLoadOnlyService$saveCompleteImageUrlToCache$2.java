package in.swiggy.android.services;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.bumptech.glide.request.target.i;
import in.swiggy.android.mxn.bindingadapters.q;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.services.ImageDownLoadOnlyService$saveCompleteImageUrlToCache$2", f = "ImageDownLoadOnlyService.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0001\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "in/swiggy/android/mxn/bindingadapters/q", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/mxn/bindingadapters/q;"}, k = 3, mv = {2, 2, 0})
final class ImageDownLoadOnlyService$saveCompleteImageUrlToCache$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super q>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f64289a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f64290c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageDownLoadOnlyService$saveCompleteImageUrlToCache$2(f fVar, String str, Function1 function1, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f64289a = fVar;
        this.b = str;
        this.f64290c = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ImageDownLoadOnlyService$saveCompleteImageUrlToCache$2(this.f64289a, this.b, this.f64290c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImageDownLoadOnlyService$saveCompleteImageUrlToCache$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        in.swiggy.android.commonsui.glide.d dVarA = ((in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(this.f64289a.f64392a)).A();
        dVarA.getClass();
        in.swiggy.android.commonsui.glide.d dVar = (in.swiggy.android.commonsui.glide.d) dVarA.Y(this.b);
        dVar.getClass();
        in.swiggy.android.commonsui.glide.d dVarH0 = dVar.p0(new com.bumptech.glide.load.engine.d(BucketKey$BucketKeyValue.AGGRESSIVE)).h0();
        i qVar = new q(2, this.f64290c);
        dVarH0.Q(qVar, null, dVarH0, com.bumptech.glide.util.f.f15609a);
        return qVar;
    }
}
