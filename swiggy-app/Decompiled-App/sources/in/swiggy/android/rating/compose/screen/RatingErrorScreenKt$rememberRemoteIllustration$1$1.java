package in.swiggy.android.rating.compose.screen;

import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.rating.compose.screen.RatingErrorScreenKt$rememberRemoteIllustration$1$1", f = "RatingErrorScreen.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RatingErrorScreenKt$rememberRemoteIllustration$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f62362a;
    public final /* synthetic */ in.swiggy.android.dls.imageloading.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f62363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f62364d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RatingErrorScreenKt$rememberRemoteIllustration$1$1(long j2, in.swiggy.android.dls.imageloading.a aVar, String str, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f62362a = j2;
        this.b = aVar;
        this.f62363c = str;
        this.f62364d = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RatingErrorScreenKt$rememberRemoteIllustration$1$1(this.f62362a, this.b, this.f62363c, this.f62364d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RatingErrorScreenKt$rememberRemoteIllustration$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        long j2 = this.f62362a;
        int i3 = (int) (j2 >> 32);
        if (i3 <= 0 || (i2 = (int) (j2 & 4294967295L)) <= 0) {
            return Unit.f87273a;
        }
        in.swiggy.android.dls.imageloading.a aVar = this.b;
        aVar.b.R(aVar.f45171a.b(i2, i3, this.f62363c), new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(this.f62364d, 5));
        return Unit.f87273a;
    }
}
