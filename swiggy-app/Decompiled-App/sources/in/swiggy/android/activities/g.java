package in.swiggy.android.activities;

import android.content.Intent;
import android.net.Uri;
import android.view.KeyEvent;
import androidx.compose.ui.platform.ComposeView;
import in.juspay.hypersdk.core.PaymentConstants;
import io.reactivex.internal.operators.flowable.FlowableInternalHelper$RequestMax;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29842a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ g(KeyEvent.Callback callback, int i2) {
        this.f29842a = i2;
        this.b = callback;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Uri uri;
        Set<String> queryParameterNames;
        int i2 = this.f29842a;
        KeyEvent.Callback callback = this.b;
        switch (i2) {
            case 0:
                DeepLinkActivity deepLinkActivity = (DeepLinkActivity) callback;
                int i3 = DeepLinkActivity.P;
                Intent intent = deepLinkActivity.getIntent();
                if (intent != null) {
                    try {
                        if ("android.intent.action.VIEW".equals(intent.getAction()) && intent.getDataString() != null && (queryParameterNames = (uri = Uri.parse(intent.getDataString())).getQueryParameterNames()) != null && queryParameterNames.contains(PaymentConstants.CLIENT_ID) && queryParameterNames.contains("seller_id")) {
                            String str = "https://t.o-s.io/aclick?device_id=" + ((in.swiggy.android.repositories.saveablecontexts.f) deepLinkActivity.c1()).J() + "&" + uri.getQuery();
                            dagger.a aVar = deepLinkActivity.A;
                            if (aVar == null) {
                                Intrinsics.l("downloaderApiService");
                                throw null;
                            }
                            io.reactivex.d<Response<ResponseBody>> dVarA = ((in.swiggy.android.tejas.apiServices.d) aVar.get()).a(str);
                            io.reactivex.s sVar = io.reactivex.schedulers.f.f86927c;
                            dVarA.p(sVar).i(sVar).m(io.reactivex.internal.functions.c.f86442d, io.reactivex.internal.functions.c.f86443e, io.reactivex.internal.functions.c.f86441c, FlowableInternalHelper$RequestMax.INSTANCE);
                        }
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.l("DeepLinkActivity", e2);
                    }
                }
                return Unit.f87273a;
            case 1:
                int i4 = HomeActivity.r2;
                return Boolean.valueOf(((ComposeView) callback).performHapticFeedback(3));
            case 2:
                int i5 = RequestAddressActivity.s;
                return new in.swiggy.address.requestAddress.actionHandler.b(((RequestAddressActivity) callback).C0());
            default:
                int i6 = SearchLocationActivityV3.B;
                return new in.swiggy.address.searchLocation.actionHandler.a(((SearchLocationActivityV3) callback).C0());
        }
    }
}
