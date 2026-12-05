package f;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.authorization.AmazonAuthorizationServiceInterface;
import com.amazon.identity.auth.device.utils.LWAServiceWrapper;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends LWAServiceWrapper {
    @Override // com.amazon.identity.auth.device.utils.LWAServiceWrapper
    public final Object a(Context context, AmazonAuthorizationServiceInterface amazonAuthorizationServiceInterface) throws AuthError, RemoteException {
        Bundle bundleClearAuthorizationState = amazonAuthorizationServiceInterface.clearAuthorizationState(null, context.getPackageName());
        if (bundleClearAuthorizationState == null || !bundleClearAuthorizationState.containsKey(AuthError.AUTH_ERROR_EXECEPTION)) {
            return new Bundle();
        }
        throw AuthError.extractError(bundleClearAuthorizationState);
    }
}
