package in.swiggy.android.services;

import android.content.Context;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commons.utils.w;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f64392a;

    public f(CommonAppApplication commonAppApplication) {
        commonAppApplication.getClass();
        this.f64392a = commonAppApplication;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, Function1 function1, ContinuationImpl continuationImpl) throws Throwable {
        ImageDownLoadOnlyService$saveCompleteImageUrlToCache$1 imageDownLoadOnlyService$saveCompleteImageUrlToCache$1;
        if (continuationImpl instanceof ImageDownLoadOnlyService$saveCompleteImageUrlToCache$1) {
            imageDownLoadOnlyService$saveCompleteImageUrlToCache$1 = (ImageDownLoadOnlyService$saveCompleteImageUrlToCache$1) continuationImpl;
            int i2 = imageDownLoadOnlyService$saveCompleteImageUrlToCache$1.f64288c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                imageDownLoadOnlyService$saveCompleteImageUrlToCache$1.f64288c = i2 - Integer.MIN_VALUE;
            } else {
                imageDownLoadOnlyService$saveCompleteImageUrlToCache$1 = new ImageDownLoadOnlyService$saveCompleteImageUrlToCache$1(this, continuationImpl);
            }
        } else {
            imageDownLoadOnlyService$saveCompleteImageUrlToCache$1 = new ImageDownLoadOnlyService$saveCompleteImageUrlToCache$1(this, continuationImpl);
        }
        Object objD = imageDownLoadOnlyService$saveCompleteImageUrlToCache$1.f64287a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = imageDownLoadOnlyService$saveCompleteImageUrlToCache$1.f64288c;
        try {
            if (i3 == 0) {
                l.b(objD);
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
                ImageDownLoadOnlyService$saveCompleteImageUrlToCache$2 imageDownLoadOnlyService$saveCompleteImageUrlToCache$2 = new ImageDownLoadOnlyService$saveCompleteImageUrlToCache$2(this, str, function1, null);
                imageDownLoadOnlyService$saveCompleteImageUrlToCache$1.f64288c = 1;
                objD = n.D(dVar, imageDownLoadOnlyService$saveCompleteImageUrlToCache$2, imageDownLoadOnlyService$saveCompleteImageUrlToCache$1);
                if (objD == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objD);
            }
            objD.getClass();
        } catch (Exception e2) {
            w.l("ImageDownLoadOnlyService", e2);
        }
        return Unit.f87273a;
    }
}
