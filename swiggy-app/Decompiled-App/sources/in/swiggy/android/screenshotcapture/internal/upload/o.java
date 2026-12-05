package in.swiggy.android.screenshotcapture.internal.upload;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/screenshotcapture/internal/upload/o;", "", "Lin/swiggy/android/screenshotcapture/kit/i;", "request", "Lretrofit2/Response;", "Lin/swiggy/android/screenshotcapture/kit/j;", "a", "(Lin/swiggy/android/screenshotcapture/kit/i;Lkotlin/coroutines/d;)Ljava/lang/Object;", "screenshot-capture"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface o {
    @POST("/api/v1/app/screenshots/upload-urls")
    Object a(@Body @NotNull in.swiggy.android.screenshotcapture.kit.i iVar, @NotNull kotlin.coroutines.d<? super Response<in.swiggy.android.screenshotcapture.kit.j>> dVar);
}
