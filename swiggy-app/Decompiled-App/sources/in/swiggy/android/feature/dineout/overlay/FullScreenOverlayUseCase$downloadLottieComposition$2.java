package in.swiggy.android.feature.dineout.overlay;

import com.airbnb.lottie.compose.v;
import com.airbnb.lottie.n;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.dineout.overlay.FullScreenOverlayUseCase$downloadLottieComposition$2", f = "FullScreenOverlayUseCase.kt", l = {655}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Z"}, k = 3, mv = {2, 2, 0})
final class FullScreenOverlayUseCase$downloadLottieComposition$2 extends SuspendLambda implements Function2<d0, d<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48553a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f48554c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenOverlayUseCase$downloadLottieComposition$2(c cVar, String str, d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f48554c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new FullScreenOverlayUseCase$downloadLottieComposition$2(this.b, this.f48554c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FullScreenOverlayUseCase$downloadLottieComposition$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f48553a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        this.f48553a = 1;
        m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(this));
        mVar.t();
        com.airbnb.lottie.d0 d0VarK = n.k(this.b.f48572d, this.f48554c);
        d0VarK.b(new v(mVar, 4));
        d0VarK.a(new v(mVar, 5));
        Object objS = mVar.s();
        return objS == coroutineSingletons ? coroutineSingletons : objS;
    }
}
