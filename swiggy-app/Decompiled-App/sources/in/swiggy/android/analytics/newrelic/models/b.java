package in.swiggy.android.analytics.newrelic.models;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\"\u0010\u0010\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u000f\u0010\bR\"\u0010\u0012\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u0011\u0010\bR\"\u0010\u0014\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006\"\u0004\b\u0013\u0010\b¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/analytics/newrelic/models/b;", "", "Lin/swiggy/android/analytics/newrelic/models/c;", "a", "Lin/swiggy/android/analytics/newrelic/models/c;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/analytics/newrelic/models/c;", "setMobileRequests", "(Lin/swiggy/android/analytics/newrelic/models/c;)V", "mobileRequests", "b", "c", "setGenericEvents", "genericEvents", "e", "setStatusCodeEvents", "statusCodeEvents", "setErrorEvents", "errorEvents", "setApiEvents", "apiEvents", "analytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("mobileRequests")
    @NotNull
    private c mobileRequests;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("genericEvents")
    @NotNull
    private c genericEvents;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("statusCodeEvents")
    @NotNull
    private c statusCodeEvents;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("errorEvents")
    @NotNull
    private c errorEvents;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("apiEvents")
    @NotNull
    private c apiEvents;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final c getApiEvents() {
        return this.apiEvents;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final c getErrorEvents() {
        return this.errorEvents;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final c getGenericEvents() {
        return this.genericEvents;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final c getMobileRequests() {
        return this.mobileRequests;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final c getStatusCodeEvents() {
        return this.statusCodeEvents;
    }
}
