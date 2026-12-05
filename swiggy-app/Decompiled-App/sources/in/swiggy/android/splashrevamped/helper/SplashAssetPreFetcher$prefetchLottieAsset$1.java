package in.swiggy.android.splashrevamped.helper;

import android.content.Context;
import com.airbnb.lottie.n;
import in.swiggy.android.commons.utils.w;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.splashrevamped.helper.SplashAssetPreFetcher$prefetchLottieAsset$1", f = "SplashAssetPreFetcher.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SplashAssetPreFetcher$prefetchLottieAsset$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f64626a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashAssetPreFetcher$prefetchLottieAsset$1(d dVar, String str, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f64626a = dVar;
        this.b = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SplashAssetPreFetcher$prefetchLottieAsset$1(this.f64626a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SplashAssetPreFetcher$prefetchLottieAsset$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = this.b;
        Context context = this.f64626a.f64636d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        try {
            File cacheDir = context.getCacheDir();
            cacheDir.getClass();
            if (!in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.k(cacheDir, str)) {
                n.k(context, str).a(new com.airbnb.lottie.f(4));
            }
        } catch (Exception e2) {
            w.l("SplashAssetPreFetcher", e2);
        }
        return Unit.f87273a;
    }
}
