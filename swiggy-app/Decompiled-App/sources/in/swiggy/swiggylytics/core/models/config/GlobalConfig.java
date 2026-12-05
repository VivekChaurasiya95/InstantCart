package in.swiggy.swiggylytics.core.models.config;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes3.dex */
public class GlobalConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("non_real_batch_size")
    public int f85634a;

    @SerializedName("real_time_batch_size")
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("background_batch_size")
    public int f85635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("retry_times")
    public int f85636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("timeout_in_ms")
    public int f85637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("log_failure")
    public boolean f85638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("max_persist_events_limit")
    public int f85639g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("network_type_restriction")
    public int f85640h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SerializedName("beacon_duration_in_ms")
    public int f85641i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SerializedName("early_background_service_in_ms")
    public int f85642j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @SerializedName("early_background_service_flex_in_ms")
    public int f85643k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @SerializedName("late_background_service_in_ms")
    public int f85644l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @SerializedName("late_background_service_flex_in_ms")
    public int f85645m;

    @SerializedName("real_time_window_size_in_ms")
    public int n;

    @SerializedName("non_real_time_window_size_in_ms")
    public int o;

    @SerializedName("real_time_max_in_memory")
    public int p;

    @SerializedName("non_real_max_in_memory")
    public int q;

    @SerializedName("minimum_battery_level_to_dispatch_events")
    public int r;

    @SerializedName("block_non_real_time_events")
    public int s;
}
