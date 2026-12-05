package in.swiggy.android.services.devicedetails;

import android.content.SharedPreferences;
import com.appsflyer.attribution.RequestError;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.services.devicedetails.DeviceDetailCommonTaskExecutor", f = "DeviceDetailCommonTaskExecutor.kt", l = {RequestError.NO_DEV_KEY, 45}, m = "makeApiCallWithRetry", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DeviceDetailCommonTaskExecutor$makeApiCallWithRetry$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f64355a;
    public in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.dataplatform.b f64356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SharedPreferences f64357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f64358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f64359f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f64360g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f64361h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a f64362i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f64363j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceDetailCommonTaskExecutor$makeApiCallWithRetry$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f64362i = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f64361h = obj;
        this.f64363j |= Integer.MIN_VALUE;
        return this.f64362i.b(null, null, null, null, 0L, 0, this);
    }
}
