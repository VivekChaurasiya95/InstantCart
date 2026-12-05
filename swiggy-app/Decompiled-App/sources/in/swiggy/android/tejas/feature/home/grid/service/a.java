package in.swiggy.android.tejas.feature.home.grid.service;

import defpackage.e;
import in.swiggy.android.tejas.feature.home.grid.service.data.c;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final b riveDownloadService;

    public a(b bVar) {
        this.riveDownloadService = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, ContinuationImpl continuationImpl) {
        RiveCacheService$downloadRiveAsset$1 riveCacheService$downloadRiveAsset$1;
        if (continuationImpl instanceof RiveCacheService$downloadRiveAsset$1) {
            riveCacheService$downloadRiveAsset$1 = (RiveCacheService$downloadRiveAsset$1) continuationImpl;
            int i2 = riveCacheService$downloadRiveAsset$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                riveCacheService$downloadRiveAsset$1.label = i2 - Integer.MIN_VALUE;
            } else {
                riveCacheService$downloadRiveAsset$1 = new RiveCacheService$downloadRiveAsset$1(this, continuationImpl);
            }
        } else {
            riveCacheService$downloadRiveAsset$1 = new RiveCacheService$downloadRiveAsset$1(this, continuationImpl);
        }
        Object objA = riveCacheService$downloadRiveAsset$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = riveCacheService$downloadRiveAsset$1.label;
        try {
            if (i3 == 0) {
                l.b(objA);
                b bVar = this.riveDownloadService;
                riveCacheService$downloadRiveAsset$1.L$0 = null;
                riveCacheService$downloadRiveAsset$1.label = 1;
                objA = bVar.a(str, riveCacheService$downloadRiveAsset$1);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objA);
            }
            return new c(((ResponseBody) objA).bytes());
        } catch (IOException e2) {
            return new in.swiggy.android.tejas.feature.home.grid.service.data.b(e2);
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e4) {
            return new in.swiggy.android.tejas.feature.home.grid.service.data.b(e4);
        }
    }
}
