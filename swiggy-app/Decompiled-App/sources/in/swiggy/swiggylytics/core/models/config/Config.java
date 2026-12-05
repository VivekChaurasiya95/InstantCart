package in.swiggy.swiggylytics.core.models.config;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import in.swiggy.swiggylytics.core.utils.NetworkUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class Config {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("statusCode")
    public int f85630a;

    @SerializedName("data")
    public ConfigData b;

    public class ConfigData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("global_config")
        public GlobalConfig f85631a;

        @SerializedName("real_time_event_list")
        public List<BasicEvent> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("drop_event_list")
        public List<BasicEvent> f85632c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @SerializedName("config_version")
        public int f85633d;
    }

    public Config() {
        ConfigData configData = new ConfigData();
        configData.b = new ArrayList();
        configData.f85632c = new ArrayList();
        this.b = configData;
    }

    public final String toString() {
        Gson gsonA = NetworkUtils.a();
        return gsonA == null ? gsonA.toJson(this) : GsonInstrumentation.toJson(gsonA, this);
    }
}
