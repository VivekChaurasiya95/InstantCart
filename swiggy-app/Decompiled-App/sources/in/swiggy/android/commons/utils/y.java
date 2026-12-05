package in.swiggy.android.commons.utils;

import android.os.Build;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.juspay.hyper.constants.LogSubCategory;

/* JADX INFO: loaded from: classes4.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("deviceToken")
    private String f32032a;

    @SerializedName("appId")
    private String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("os")
    private String f32033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName(AnalyticsAttribute.OS_VERSION_ATTRIBUTE)
    private String f32034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("osApiLevel")
    private int f32035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName(LogSubCategory.Context.DEVICE)
    private String f32036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("model")
    private String f32037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("manufacturer")
    private String f32038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SerializedName("product")
    private String f32039i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SerializedName("densityDpi")
    private float f32040j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @SerializedName(ComposeSessionReplayConstants.CSS.WIDTH)
    private int f32041k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @SerializedName(ComposeSessionReplayConstants.CSS.HEIGHT)
    private int f32042l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @SerializedName("deviceTz")
    private String f32043m;

    @SerializedName("deviceTzOffset")
    private String n;

    @SerializedName("deviceTs")
    private float o;

    public final void a() {
        this.b = "in.swiggy.android";
    }

    public final void b(float f2) {
        this.f32040j = f2;
    }

    public final void c(String str) {
        this.f32036f = str;
    }

    public final void d(float f2) {
        this.o = f2;
    }

    public final void e(String str) {
        this.f32043m = str;
    }

    public final void f(String str) {
        this.n = str;
    }

    public final void g(String str) {
        this.f32032a = str;
    }

    public final void h(int i2) {
        this.f32042l = i2;
    }

    public final void i() {
        this.f32038h = Build.MANUFACTURER;
    }

    public final void j() {
        this.f32037g = Build.MODEL;
    }

    public final void k() {
        this.f32033c = "android";
    }

    public final void l(int i2) {
        this.f32035e = i2;
    }

    public final void m() {
        this.f32034d = Build.VERSION.RELEASE;
    }

    public final void n() {
        this.f32039i = Build.PRODUCT;
    }

    public final void o(int i2) {
        this.f32041k = i2;
    }

    public final String toString() {
        return kotlin.jvm.internal.m.t().c(this);
    }
}
