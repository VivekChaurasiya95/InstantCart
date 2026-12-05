package in.swiggy.android.tejas.network.retrofit.calladapter;

import kotlinx.coroutines.channels.m;
import kotlinx.coroutines.channels.n;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements Callback {
    final /* synthetic */ n $$this$callbackFlow;

    public a(n nVar) {
        this.$$this$callbackFlow = nVar;
    }

    @Override // retrofit2.Callback
    public final void onFailure(Call call, Throwable th) {
        call.getClass();
        th.getClass();
        ((m) this.$$this$callbackFlow).k0(th);
    }

    @Override // retrofit2.Callback
    public final void onResponse(Call call, Response response) {
        call.getClass();
        response.getClass();
        try {
            n nVar = this.$$this$callbackFlow;
            Object objBody = response.body();
            objBody.getClass();
            ((m) nVar).f87766d.g(objBody);
        } catch (Exception e2) {
            ((m) this.$$this$callbackFlow).k0(e2);
        }
    }
}
