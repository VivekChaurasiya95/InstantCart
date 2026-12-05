package l;

import android.net.Uri;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import defpackage.w;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f88754a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JSONObject f88755c;

    public b(Uri uri) {
        String queryParameter = uri.getQueryParameter("workflow_result");
        JSONObject jSONObject = null;
        if (queryParameter != null) {
            try {
                jSONObject = new JSONObject(queryParameter);
            } catch (JSONException unused) {
            }
        }
        this.f88755c = jSONObject;
        this.f88754a = uri.getQueryParameter("error");
        this.b = uri.getQueryParameter(AuthorizationResponseParser.ERROR_DESCRIPTION);
        Boolean.parseBoolean(uri.getQueryParameter("error_recoverable"));
    }

    public final AuthError a() {
        String str;
        String str2 = this.f88754a;
        if (str2 != null && (str = this.b) != null) {
            return new AuthError(w.n("error=", str2, " error_description=", str), AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
        }
        if (this.f88755c == null) {
            return new AuthError("Failed to parse workflow response", AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
        }
        return null;
    }
}
