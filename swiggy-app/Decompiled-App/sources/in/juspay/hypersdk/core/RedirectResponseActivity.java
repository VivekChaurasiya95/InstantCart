package in.juspay.hypersdk.core;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class RedirectResponseActivity extends Activity implements TraceFieldInterface {
    public static final String DEEPLINK_RESULT_ACTION = "deeplink-result";
    public Trace _nr_trace;

    private void handleDeepLink(Intent intent) {
        if ("android.intent.action.VIEW".equals(intent.getAction())) {
            Uri data = intent.getData();
            if (data != null && "juspayexternalapp".equals(data.getScheme()) && getPackageName().equals(data.getHost())) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    for (String str : data.getQueryParameterNames()) {
                        jSONObject.put(str, data.getQueryParameter(str));
                    }
                    jSONObject.put("path", data.getPath() != null ? data.getPath() : "");
                    jSONObject.put("fragment", data.getFragment() != null ? data.getFragment() : "");
                    sendResultToWebViewUsingBroadcast(JSONObjectInstrumentation.toString(jSONObject));
                    setResult(-1);
                } catch (Exception e2) {
                    sendErrorToWebViewUsingBroadcast("Exception parsing deep link: " + e2.getMessage());
                    setResult(0);
                }
            } else {
                sendErrorToWebViewUsingBroadcast("Invalid deep link URI: " + data);
                setResult(0);
            }
        } else {
            sendErrorToWebViewUsingBroadcast("Invalid intent action");
            setResult(0);
        }
        finish();
    }

    private void sendErrorToWebViewUsingBroadcast(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error", str);
            sendResultToWebViewUsingBroadcast(JSONObjectInstrumentation.toString(jSONObject));
        } catch (Exception unused) {
            sendResultToWebViewUsingBroadcast("{\"error\":\"Unknown error\"}");
        }
    }

    private void sendResultToWebViewUsingBroadcast(String str) {
        Intent intent = new Intent(DEEPLINK_RESULT_ACTION);
        intent.putExtra("redirect_result", str);
        androidx.localbroadcastmanager.content.c.a(this).c(intent);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("RedirectResponseActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "RedirectResponseActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "RedirectResponseActivity#onCreate", null);
        }
        super.onCreate(bundle);
        handleDeepLink(getIntent());
        TraceMachine.exitMethod();
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        handleDeepLink(intent);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped(isChangingConfigurations());
    }
}
