package rmqfk;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public final class hnxwl implements jmjou.rmqfk {

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public jmjou.cqqlq f90951cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public ArrayList f90952irjuc;

    @Override // jmjou.rmqfk
    public final void init(jmjou.jmjou jmjouVar, jmjou.jmjou.chmha chmhaVar) {
        this.f90951cqqlq = (jmjou.cqqlq) jmjouVar.irjuc(jmjou.cqqlq.class);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void irjuc(JSONObject jSONObject) {
        int i2;
        int i3;
        String str = "showPhonePeEnabled";
        if (jSONObject != null) {
            try {
                if (jSONObject.has("sdkConfig")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("sdkConfig");
                    JSONObject jSONObjectIrjuc = krrvc.auttf.irjuc(jSONObject2, "precache", false, false);
                    if (jSONObjectIrjuc != null) {
                        if (jSONObjectIrjuc.has("enabled")) {
                            this.f90951cqqlq.irjuc("isPrecacheEnabled", krrvc.auttf.irjuc(jSONObjectIrjuc));
                        }
                        this.f90951cqqlq.irjuc("precacheUrl", !jSONObjectIrjuc.isNull(PaymentConstants.URL) ? jSONObjectIrjuc.getString(PaymentConstants.URL) : null);
                    }
                    if (jSONObject2.has("cache")) {
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("cache");
                        if (jSONObject3.has("usePrecache")) {
                            this.f90951cqqlq.irjuc("usePrecache", jSONObject3.getBoolean("usePrecache"));
                        }
                        if (jSONObject3.has("webviewCacheEnabled")) {
                            this.f90951cqqlq.irjuc("isWebViewCacheEnabled", jSONObject3.getBoolean("webviewCacheEnabled"));
                        }
                        if (jSONObject3.has("fileTypes")) {
                            JSONArray jSONArray = jSONObject3.getJSONArray("fileTypes");
                            this.f90951cqqlq.irjuc("fileTypes", jSONArray == null ? jSONArray.toString() : JSONArrayInstrumentation.toString(jSONArray));
                        }
                    }
                    if (jSONObject2.has("androidLogs")) {
                        JSONObject jSONObject4 = jSONObject2.getJSONObject("androidLogs");
                        if (jSONObject4.has("enabled")) {
                            this.f90951cqqlq.irjuc("areAndroidLogsEnabled", jSONObject4.getBoolean("enabled"));
                        }
                        if (jSONObject4.has("logLevel")) {
                            String string = jSONObject4.getString("logLevel");
                            if (string.matches("DEBUG")) {
                                i3 = 0;
                            } else if (string.matches("INFO")) {
                                i3 = 1;
                            } else {
                                i3 = string.matches("WARN") ? 2 : 3;
                            }
                            this.f90951cqqlq.irjuc("androidLogsLevel", i3);
                        }
                        if (jSONObject4.has("reportingLevel")) {
                            this.f90951cqqlq.irjuc("androidLogsReportingLocation", jSONObject4.getString("reportingLevel").matches("REMOTE") ? 1 : 0);
                        }
                    } else {
                        str = "showPhonePeEnabled";
                    }
                    if (jSONObject2.has("webLogs")) {
                        JSONObject jSONObject5 = jSONObject2.getJSONObject("webLogs");
                        if (jSONObject5.has("enabled")) {
                            this.f90951cqqlq.irjuc("areWebLogsEnabled", jSONObject5.getBoolean("enabled"));
                        }
                        if (jSONObject5.has("logLevel")) {
                            String string2 = jSONObject5.getString("logLevel");
                            if (string2.matches("DEBUG")) {
                                i2 = 0;
                            } else if (string2.matches("INFO")) {
                                i2 = 1;
                            } else {
                                i2 = string2.matches("WARN") ? 2 : 3;
                            }
                            this.f90951cqqlq.irjuc("webLogsLevel", i2);
                        }
                        if (jSONObject5.has("reportingLevel")) {
                            this.f90951cqqlq.irjuc("webLogsReportingLocation", jSONObject5.getString("reportingLevel").matches("REMOTE") ? 1 : 0);
                        }
                    }
                    if (jSONObject2.has("cacheMetricsReporting")) {
                        JSONObject jSONObject6 = jSONObject2.getJSONObject("cacheMetricsReporting");
                        if (jSONObject6.has("enabled")) {
                            this.f90951cqqlq.irjuc("isCacheReportingEnabled", jSONObject6.getBoolean("enabled"));
                        }
                    }
                    if (jSONObject2.has("sdkToAppCommunication")) {
                        JSONObject jSONObject7 = jSONObject2.getJSONObject("sdkToAppCommunication");
                        String str2 = str;
                        if (jSONObject7.has(str2)) {
                            this.f90951cqqlq.irjuc(str2, jSONObject7.getBoolean(str2));
                        }
                    }
                }
            } catch (Exception e2) {
                krrvc.rcibs.irjuc("SDKConfig", e2.getMessage(), e2);
            }
        }
    }

    @Override // jmjou.rmqfk
    public final boolean isCachingAllowed() {
        return true;
    }

    public final List<String> irjuc() {
        this.f90952irjuc = new ArrayList();
        String string = this.f90951cqqlq.irjuc().getString("fileTypes", "");
        if (string != null && !string.isEmpty()) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    this.f90952irjuc.add(jSONArray.getString(i2));
                }
            } catch (JSONException e2) {
                krrvc.rcibs.irjuc("SDKConfig", e2.getMessage(), e2);
            }
        }
        return this.f90952irjuc;
    }
}
