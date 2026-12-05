package d;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.amazon.android.apay.commonlibrary.commonlib.utils.InstrumentUtil;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.authorization.AmazonAuthorizationServiceInterface;
import com.amazon.identity.auth.device.authorization.ServiceConnectionState;
import com.amazon.identity.auth.device.authorization.ThirdPartyAuthorizationHelper;
import com.amazon.identity.auth.device.authorization.ThirdPartyServiceHelper;
import com.amazon.identity.auth.device.authorization.TokenHelper;
import com.amazon.identity.auth.device.endpoint.TokenVendor;
import com.amazon.identity.auth.device.utils.LWAServiceWrapper;
import f.f;
import f.h;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends LWAServiceWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27355a = 1;
    public final /* synthetic */ String[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27356c;

    public d(String str, String[] strArr) {
        this.b = strArr;
        this.f27356c = str;
    }

    @Override // com.amazon.identity.auth.device.utils.LWAServiceWrapper
    public final Object a(Context context, AmazonAuthorizationServiceInterface amazonAuthorizationServiceInterface) throws AuthError, RemoteException {
        int i2 = this.f27355a;
        Object obj = this.f27356c;
        String[] strArr = this.b;
        switch (i2) {
            case 0:
                int i3 = ThirdPartyAuthorizationHelper.f14750c + 1;
                ThirdPartyAuthorizationHelper.f14750c = i3;
                Bundle bundle = (Bundle) obj;
                if (i3 > 1) {
                    InstrumentUtil.addMetricEvent("RetryingAuthWithService", "LWA_LITE_SDK.AUTHORIZE_WITH_SERVICE", context, (String) null, (String) null);
                    InstrumentUtil.addMetricEvent("LoginWithSSORetry", "LWA_LITE_SDK.BUSINESS_METRICS", context, (String) null, (String) null);
                } else {
                    InstrumentUtil.addMetricEvent("StartingAuthWithService", "LWA_LITE_SDK.AUTHORIZE_WITH_SERVICE", context, (String) null, (String) null);
                    InstrumentUtil.addMetricEvent("LoginWithSSOInvoked", "LWA_LITE_SDK.BUSINESS_METRICS", context, (String) null, (String) null);
                }
                Bundle bundleAuthorize = amazonAuthorizationServiceInterface.authorize(bundle, context.getPackageName(), strArr);
                if (bundleAuthorize != null) {
                    bundleAuthorize.setClassLoader(context.getClassLoader());
                }
                return bundleAuthorize;
            default:
                TokenVendor tokenVendor = TokenHelper.f14753a;
                f.e(context);
                h.J(context).j();
                Bundle token = amazonAuthorizationServiceInterface.getToken(null, (String) obj, strArr);
                if (token == null) {
                    return null;
                }
                token.setClassLoader(context.getClassLoader());
                String string = token.getString("accessAtzToken");
                if (!TextUtils.isEmpty(string)) {
                    return string;
                }
                AuthError authError = (AuthError) token.getParcelable(AuthError.AUTH_ERROR_EXECEPTION);
                if (authError == null) {
                    return null;
                }
                if (AuthError.ERROR_TYPE.ERROR_INVALID_TOKEN == authError.getType()) {
                    h.J(context).j();
                    return null;
                }
                authError.getMessage();
                ThirdPartyServiceHelper.clearCachedService(context);
                throw authError;
        }
    }

    @Override // com.amazon.identity.auth.device.utils.LWAServiceWrapper
    public void c(ServiceConnectionState serviceConnectionState) {
        switch (this.f27355a) {
            case 0:
                ThirdPartyAuthorizationHelper.serviceStatus = serviceConnectionState;
                break;
        }
    }

    public d(String[] strArr, Bundle bundle) {
        this.b = strArr;
        this.f27356c = bundle;
    }
}
