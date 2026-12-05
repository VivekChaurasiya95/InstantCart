package in.juspay.hypersdk.safe;

import android.webkit.PermissionRequest;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.core.ExecutorManager;
import in.juspay.hypersdk.core.JBridge;
import in.juspay.hypersdk.core.w;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class JuspayWebChromeClient extends WebChromeClient {

    @NonNull
    private final Godel godelManager;

    public JuspayWebChromeClient(@NonNull Godel godel) {
        this.godelManager = godel;
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(PermissionRequest permissionRequest) {
        if (permissionRequest == null) {
            super.onPermissionRequest(permissionRequest);
            return;
        }
        try {
            String[] resources = permissionRequest.getResources();
            if (resources == null || resources.length <= 0) {
                super.onPermissionRequest(permissionRequest);
                return;
            }
            String strCachePermissionRequest = JBridge.cachePermissionRequest(permissionRequest);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("requestId", strCachePermissionRequest);
            JSONArray jSONArray = new JSONArray();
            for (String str : resources) {
                jSONArray.put(str);
            }
            jSONObject.put(Constants.RESOURCES_DIR_NAME, jSONArray);
            jSONObject.put(FirebaseAnalytics.Param.ORIGIN, permissionRequest.getOrigin().toString());
            this.godelManager.getDuiInterface().invokeFnInDUIWebview("onPermissionRequest", JSONObjectInstrumentation.toString(jSONObject));
        } catch (Exception unused) {
            ExecutorManager.runOnMainThread(new w(permissionRequest, 1));
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i2) {
        super.onProgressChanged(webView, i2);
        this.godelManager.getDuiInterface().invokeFnInDUIWebview("onProgressChanged", String.valueOf(i2));
    }
}
