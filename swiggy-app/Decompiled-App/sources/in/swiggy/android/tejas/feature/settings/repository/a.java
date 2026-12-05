package in.swiggy.android.tejas.feature.settings.repository;

import com.swiggy.sf.foundation.gateway.v1.SettingsResponse;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.feature.settings.api.ISettingsApi;
import in.swiggy.android.tejas.oldapi.network.requests.u;
import in.swiggy.android.tejas.r;
import io.reactivex.d;
import io.reactivex.internal.operators.flowable.z;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final ISettingsApi settingsApi;

    @NotNull
    private final c transformer;

    public a(ISettingsApi iSettingsApi, c cVar) {
        cVar.getClass();
        this.settingsApi = iSettingsApi;
        this.transformer = cVar;
    }

    public static f a(a aVar, Response response) {
        response.getClass();
        return r.INSTANCE.c(response, aVar.transformer);
    }

    public final z b(u uVar, String str) {
        d<Response<SettingsResponse>> settingsResponse = this.settingsApi.getSettingsResponse(uVar, true, str);
        in.swiggy.android.tejas.feature.order.a aVar = new in.swiggy.android.tejas.feature.order.a(19, new in.swiggy.android.swiggylynx.webchromeclient.a(this, 4));
        settingsResponse.getClass();
        return new z(settingsResponse, aVar);
    }
}
