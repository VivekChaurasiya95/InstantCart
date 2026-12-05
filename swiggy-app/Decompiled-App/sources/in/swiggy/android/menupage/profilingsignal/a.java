package in.swiggy.android.menupage.profilingsignal;

import defpackage.e;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.feature.home.signal.ISignalAPI;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ISignalAPI f56489a;

    public a(ISignalAPI iSignalAPI) {
        this.f56489a = iSignalAPI;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(in.swiggy.android.tejas.feature.home.signal.b bVar, ContinuationImpl continuationImpl) {
        ProfilingSignalManager$callSignalAPI$1 profilingSignalManager$callSignalAPI$1;
        ResponseBody responseBody;
        if (continuationImpl instanceof ProfilingSignalManager$callSignalAPI$1) {
            profilingSignalManager$callSignalAPI$1 = (ProfilingSignalManager$callSignalAPI$1) continuationImpl;
            int i2 = profilingSignalManager$callSignalAPI$1.f56486c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                profilingSignalManager$callSignalAPI$1.f56486c = i2 - Integer.MIN_VALUE;
            } else {
                profilingSignalManager$callSignalAPI$1 = new ProfilingSignalManager$callSignalAPI$1(this, continuationImpl);
            }
        } else {
            profilingSignalManager$callSignalAPI$1 = new ProfilingSignalManager$callSignalAPI$1(this, continuationImpl);
        }
        Object objCallSignalAPI = profilingSignalManager$callSignalAPI$1.f56485a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = profilingSignalManager$callSignalAPI$1.f56486c;
        if (i3 == 0) {
            l.b(objCallSignalAPI);
            profilingSignalManager$callSignalAPI$1.f56486c = 1;
            objCallSignalAPI = this.f56489a.callSignalAPI(bVar, profilingSignalManager$callSignalAPI$1);
            if (objCallSignalAPI == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objCallSignalAPI);
        }
        Response response = (Response) objCallSignalAPI;
        return (!response.isSuccessful() || (responseBody = (ResponseBody) response.body()) == null) ? f.a.a(f.Companion, new q("Error in calling signal API", null, null, null, null, 30), null, null, 30) : f.a.b(f.Companion, responseBody.string(), null, 6);
    }
}
