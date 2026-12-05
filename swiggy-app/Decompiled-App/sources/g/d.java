package g;

import com.payu.threedsbase.constants.APIConstants;
import java.net.ProtocolException;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d extends e {
    @Override // g.e, com.amazon.identity.auth.device.endpoint.AbstractHTTPSRequest
    public final void h(HttpsURLConnection httpsURLConnection) throws ProtocolException {
        httpsURLConnection.setRequestMethod(APIConstants.HTTP_REQUEST_TYPE_GET);
    }

    @Override // g.e, com.amazon.identity.auth.device.endpoint.AbstractHTTPSRequest
    public final void j(HttpsURLConnection httpsURLConnection) {
    }
}
