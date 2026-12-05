package in.swiggy.android.widget.background.layout.compose.factory;

import android.content.Context;
import coil.request.s;
import java.io.Serializable;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f68985a;

    public c(Context context) {
        context.getClass();
        this.f68985a = context;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Serializable a(c cVar, String str, kotlin.coroutines.d dVar) {
        BackgroundLayoutAssetPreloader$preloadImage$1 backgroundLayoutAssetPreloader$preloadImage$1;
        Serializable failure;
        Context context = cVar.f68985a;
        if (dVar instanceof BackgroundLayoutAssetPreloader$preloadImage$1) {
            backgroundLayoutAssetPreloader$preloadImage$1 = (BackgroundLayoutAssetPreloader$preloadImage$1) dVar;
            int i2 = backgroundLayoutAssetPreloader$preloadImage$1.f68964c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                backgroundLayoutAssetPreloader$preloadImage$1.f68964c = i2 - Integer.MIN_VALUE;
            } else {
                backgroundLayoutAssetPreloader$preloadImage$1 = new BackgroundLayoutAssetPreloader$preloadImage$1(cVar, dVar);
            }
        } else {
            backgroundLayoutAssetPreloader$preloadImage$1 = new BackgroundLayoutAssetPreloader$preloadImage$1(cVar, dVar);
        }
        Object objC = backgroundLayoutAssetPreloader$preloadImage$1.f68963a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = backgroundLayoutAssetPreloader$preloadImage$1.f68964c;
        try {
            if (i3 == 0) {
                l.b(objC);
                k kVar = Result.b;
                coil.request.i iVar = new coil.request.i(context);
                iVar.f13340c = str;
                iVar.n = Boolean.FALSE;
                coil.request.k kVarB = iVar.b();
                coil.g gVarA = coil.a.a(context);
                backgroundLayoutAssetPreloader$preloadImage$1.f68964c = 1;
                objC = gVarA.c(kVarB, backgroundLayoutAssetPreloader$preloadImage$1);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objC);
            }
            failure = Boolean.valueOf(objC instanceof s);
            k kVar2 = Result.b;
        } catch (Throwable th) {
            k kVar3 = Result.b;
            failure = new Result.Failure(th);
        }
        Boolean bool = Boolean.FALSE;
        if (failure instanceof Result.Failure) {
            failure = bool;
        }
        return failure;
    }

    public final Object b(a aVar, SuspendLambda suspendLambda) {
        return n.k(new BackgroundLayoutAssetPreloaderKt$preloadBackgroundLayoutAssets$2(aVar, new BackgroundLayoutAssetPreloader$preload$2(2, this, c.class, "preloadImage", "preloadImage(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0), new BackgroundLayoutAssetPreloader$preload$3(2, this, c.class, "preloadLottie", "preloadLottie(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0), null), suspendLambda);
    }
}
