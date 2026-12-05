package in.swiggy.android.tejas.feature.cancellation;

import defpackage.e;
import in.swiggy.android.commons.exceptions.NetworkConnectionException;
import in.swiggy.android.commons.exceptions.SwiggyExpiredTokenException;
import in.swiggy.android.tejas.commons.error.d;
import in.swiggy.android.tejas.commons.error.g;
import in.swiggy.android.tejas.commons.error.r;
import in.swiggy.android.tejas.f;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.m;
import kotlin.l;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.HttpException;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final ICancelOnlyApi api;

    public a(ICancelOnlyApi iCancelOnlyApi) {
        this.api = iCancelOnlyApi;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(String str, ContinuationImpl continuationImpl) {
        CancelOnlyManager$cancelOnlyApi$1 cancelOnlyManager$cancelOnlyApi$1;
        ResponseBody responseBodyErrorBody;
        if (continuationImpl instanceof CancelOnlyManager$cancelOnlyApi$1) {
            cancelOnlyManager$cancelOnlyApi$1 = (CancelOnlyManager$cancelOnlyApi$1) continuationImpl;
            int i2 = cancelOnlyManager$cancelOnlyApi$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cancelOnlyManager$cancelOnlyApi$1.label = i2 - Integer.MIN_VALUE;
            } else {
                cancelOnlyManager$cancelOnlyApi$1 = new CancelOnlyManager$cancelOnlyApi$1(this, continuationImpl);
            }
        } else {
            cancelOnlyManager$cancelOnlyApi$1 = new CancelOnlyManager$cancelOnlyApi$1(this, continuationImpl);
        }
        CancelOnlyManager$cancelOnlyApi$1 cancelOnlyManager$cancelOnlyApi$2 = cancelOnlyManager$cancelOnlyApi$1;
        Object objCancelOnly$default = cancelOnlyManager$cancelOnlyApi$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = cancelOnlyManager$cancelOnlyApi$2.label;
        try {
            if (i3 == 0) {
                l.b(objCancelOnly$default);
                ICancelOnlyApi iCancelOnlyApi = this.api;
                cancelOnlyManager$cancelOnlyApi$2.L$0 = null;
                cancelOnlyManager$cancelOnlyApi$2.label = 1;
                objCancelOnly$default = ICancelOnlyApi.cancelOnly$default(iCancelOnlyApi, str, null, cancelOnlyManager$cancelOnlyApi$2, 2, null);
                if (objCancelOnly$default == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objCancelOnly$default);
            }
            Response response = (Response) objCancelOnly$default;
            in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) response.body();
            if (aVar == null) {
                return f.a.a(f.Companion, new g(7, null, null, null), null, null, 30);
            }
            if (response.isSuccessful() && aVar.i()) {
                return f.a.b(f.Companion, aVar, null, 6);
            }
            return aVar.j() ? f.a.a(f.Companion, new d(aVar.getStatusMessage()), null, null, 30) : f.a.a(f.Companion, new g(aVar.getStatusTitle(), aVar.getStatusMessage(), aVar.getStatusCode()), null, null, 30);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            if (e3 instanceof HttpException) {
                Response<?> response2 = ((HttpException) e3).response();
                return f.a.a(f.Companion, new g(5, null, null, ((in.swiggy.android.tejas.commons.api.models.b) m.t().a((response2 == null || (responseBodyErrorBody = response2.errorBody()) == null) ? null : responseBodyErrorBody.string(), in.swiggy.android.tejas.commons.api.models.b.class)).getStatusMessage()), null, null, 30);
            }
            if (e3 instanceof SwiggyExpiredTokenException) {
                return f.a.a(f.Companion, new d(null), null, null, 30);
            }
            return e3 instanceof NetworkConnectionException ? f.a.a(f.Companion, new in.swiggy.android.tejas.commons.error.l(), null, null, 30) : f.a.a(f.Companion, new r(2, null, e3), null, null, 30);
        }
    }
}
