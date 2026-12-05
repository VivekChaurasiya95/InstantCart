package in.swiggy.android.widget.background.layout.compose.factory;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.background.layout.compose.factory.BackgroundLayoutAssetPreloaderKt$preloadBackgroundLayoutAssets$2$results$1$2$1", f = "BackgroundLayoutAssetPreloader.kt", l = {213}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/d0;", "Lkotlin/Pair;", "", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lkotlin/Pair;"}, k = 3, mv = {2, 2, 0})
final class BackgroundLayoutAssetPreloaderKt$preloadBackgroundLayoutAssets$2$results$1$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Pair<? extends String, ? extends Boolean>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f68972a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f68973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function2 f68974d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundLayoutAssetPreloaderKt$preloadBackgroundLayoutAssets$2$results$1$2$1(String str, Function2 function2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f68973c = str;
        this.f68974d = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BackgroundLayoutAssetPreloaderKt$preloadBackgroundLayoutAssets$2$results$1$2$1(this.f68973c, this.f68974d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BackgroundLayoutAssetPreloaderKt$preloadBackgroundLayoutAssets$2$results$1$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 == 0) {
            l.b(obj);
            String str2 = this.f68973c;
            this.f68972a = str2;
            this.b = 1;
            Object objInvoke = ((BackgroundLayoutAssetPreloader$preload$3) this.f68974d).invoke(str2, this);
            if (objInvoke == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objInvoke;
            str = str2;
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = this.f68972a;
            l.b(obj);
        }
        return new Pair(str, obj);
    }
}
