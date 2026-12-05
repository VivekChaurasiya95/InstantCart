package in.juspay.airborne.network;

import androidx.camera.camera2.internal.l;
import com.amazon.identity.auth.device.authorization.RegionUtil;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Response;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007J\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lin/juspay/airborne/network/NetworkSummarizer;", "", "()V", "metrics", "", "Lin/juspay/airborne/network/NetworkSummarizer$Metric;", "totalLatency", "", "addMetric", "", "response", "Lokhttp3/Response;", "latency", "publishSummary", "Lin/juspay/airborne/network/NetworkSummarizer$Summary;", "sessionId", "", "updateId", "didUpdate", "", "Metric", "Summary", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NetworkSummarizer {

    @NotNull
    private List<Metric> metrics = new Vector();
    private long totalLatency;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\u0006\u0010\u001a\u001a\u00020\u001bJ\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, d2 = {"Lin/juspay/airborne/network/NetworkSummarizer$Metric;", "", PaymentConstants.URL, "Ljava/net/URL;", "status", "", "latency", "", "xCache", "(Ljava/net/URL;ILjava/lang/String;Ljava/lang/String;)V", "getLatency", "()Ljava/lang/String;", "getStatus", "()I", "getUrl", "()Ljava/net/URL;", "getXCache", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toJSON", "Lorg/json/JSONObject;", "toString", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Metric {

        @NotNull
        private final String latency;
        private final int status;

        @NotNull
        private final URL url;
        private final String xCache;

        public Metric(@NotNull URL url, int i2, @NotNull String str, String str2) {
            url.getClass();
            str.getClass();
            this.url = url;
            this.status = i2;
            this.latency = str;
            this.xCache = str2;
        }

        public static /* synthetic */ Metric copy$default(Metric metric, URL url, int i2, String str, String str2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                url = metric.url;
            }
            if ((i3 & 2) != 0) {
                i2 = metric.status;
            }
            if ((i3 & 4) != 0) {
                str = metric.latency;
            }
            if ((i3 & 8) != 0) {
                str2 = metric.xCache;
            }
            return metric.copy(url, i2, str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final URL getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getStatus() {
            return this.status;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLatency() {
            return this.latency;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getXCache() {
            return this.xCache;
        }

        @NotNull
        public final Metric copy(@NotNull URL url, int status, @NotNull String latency, String xCache) {
            url.getClass();
            latency.getClass();
            return new Metric(url, status, latency, xCache);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Metric)) {
                return false;
            }
            Metric metric = (Metric) other;
            return Intrinsics.e(this.url, metric.url) && this.status == metric.status && Intrinsics.e(this.latency, metric.latency) && Intrinsics.e(this.xCache, metric.xCache);
        }

        @NotNull
        public final String getLatency() {
            return this.latency;
        }

        public final int getStatus() {
            return this.status;
        }

        @NotNull
        public final URL getUrl() {
            return this.url;
        }

        public final String getXCache() {
            return this.xCache;
        }

        public int hashCode() {
            int iB = w.b(l.b(this.status, this.url.hashCode() * 31, 31), 31, this.latency);
            String str = this.xCache;
            return iB + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public final JSONObject toJSON() throws JSONException {
            JSONObject jSONObjectPut = new JSONObject().put(PaymentConstants.URL, this.url.toString()).put("status", this.status).put("latency", this.latency);
            String str = this.xCache;
            if (str == null) {
                str = RegionUtil.REGION_STRING_NA;
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("x_cache", str);
            jSONObjectPut2.getClass();
            return jSONObjectPut2;
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder("Metric(url=");
            sb.append(this.url);
            sb.append(", status=");
            sb.append(this.status);
            sb.append(", latency=");
            sb.append(this.latency);
            sb.append(", xCache=");
            return l.t(sb, this.xCache, ')');
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003JA\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\u0006\u0010\u001e\u001a\u00020\u001fJ\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lin/juspay/airborne/network/NetworkSummarizer$Summary;", "", "avgLatency", "", "sessionId", "updateId", "metrics", "", "Lin/juspay/airborne/network/NetworkSummarizer$Metric;", "updated", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "getAvgLatency", "()Ljava/lang/String;", "getMetrics", "()Ljava/util/List;", "getSessionId", "getUpdateId", "getUpdated", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toJSON", "Lorg/json/JSONObject;", "toString", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Summary {

        @NotNull
        private final String avgLatency;

        @NotNull
        private final List<Metric> metrics;

        @NotNull
        private final String sessionId;

        @NotNull
        private final String updateId;
        private final boolean updated;

        public Summary(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<Metric> list, boolean z) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            list.getClass();
            this.avgLatency = str;
            this.sessionId = str2;
            this.updateId = str3;
            this.metrics = list;
            this.updated = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Summary copy$default(Summary summary, String str, String str2, String str3, List list, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = summary.avgLatency;
            }
            if ((i2 & 2) != 0) {
                str2 = summary.sessionId;
            }
            if ((i2 & 4) != 0) {
                str3 = summary.updateId;
            }
            if ((i2 & 8) != 0) {
                list = summary.metrics;
            }
            if ((i2 & 16) != 0) {
                z = summary.updated;
            }
            boolean z2 = z;
            String str4 = str3;
            return summary.copy(str, str2, str4, list, z2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAvgLatency() {
            return this.avgLatency;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getUpdateId() {
            return this.updateId;
        }

        @NotNull
        public final List<Metric> component4() {
            return this.metrics;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getUpdated() {
            return this.updated;
        }

        @NotNull
        public final Summary copy(@NotNull String avgLatency, @NotNull String sessionId, @NotNull String updateId, @NotNull List<Metric> metrics, boolean updated) {
            avgLatency.getClass();
            sessionId.getClass();
            updateId.getClass();
            metrics.getClass();
            return new Summary(avgLatency, sessionId, updateId, metrics, updated);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Summary)) {
                return false;
            }
            Summary summary = (Summary) other;
            return Intrinsics.e(this.avgLatency, summary.avgLatency) && Intrinsics.e(this.sessionId, summary.sessionId) && Intrinsics.e(this.updateId, summary.updateId) && Intrinsics.e(this.metrics, summary.metrics) && this.updated == summary.updated;
        }

        @NotNull
        public final String getAvgLatency() {
            return this.avgLatency;
        }

        @NotNull
        public final List<Metric> getMetrics() {
            return this.metrics;
        }

        @NotNull
        public final String getSessionId() {
            return this.sessionId;
        }

        @NotNull
        public final String getUpdateId() {
            return this.updateId;
        }

        public final boolean getUpdated() {
            return this.updated;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v6, types: [int] */
        /* JADX WARN: Type inference failed for: r3v2, types: [int] */
        /* JADX WARN: Type inference failed for: r3v3 */
        /* JADX WARN: Type inference failed for: r3v4 */
        public int hashCode() {
            int iD = l.d(w.b(w.b(this.avgLatency.hashCode() * 31, 31, this.sessionId), 31, this.updateId), 31, this.metrics);
            boolean z = this.updated;
            ?? r3 = z;
            if (z) {
                r3 = 1;
            }
            return iD + r3;
        }

        @NotNull
        public final JSONObject toJSON() throws JSONException {
            JSONObject jSONObjectPut = new JSONObject().put("avg_latency", this.avgLatency).put("session_id", this.sessionId).put("update_id", this.updateId);
            List<Metric> list = this.metrics;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Metric) it.next()).toJSON());
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("metrics", arrayList).put("updated", this.updated);
            jSONObjectPut2.getClass();
            return jSONObjectPut2;
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder("Summary(avgLatency=");
            sb.append(this.avgLatency);
            sb.append(", sessionId=");
            sb.append(this.sessionId);
            sb.append(", updateId=");
            sb.append(this.updateId);
            sb.append(", metrics=");
            sb.append(this.metrics);
            sb.append(", updated=");
            return l.x(sb, this.updated, ')');
        }
    }

    public final void addMetric(@NotNull Response response, long latency) {
        response.getClass();
        URL url = response.getRequest().getUrl().url();
        this.totalLatency += latency;
        url.getClass();
        Response networkResponse = response.getNetworkResponse();
        this.metrics.add(new Metric(url, networkResponse != null ? networkResponse.getCode() : response.getCode(), String.format("%dms", Arrays.copyOf(new Object[]{Long.valueOf(latency)}, 1)), response.header("x-cache")));
    }

    @NotNull
    public final Summary publishSummary(@NotNull String sessionId, @NotNull String updateId, boolean didUpdate) {
        sessionId.getClass();
        updateId.getClass();
        Summary summary = new Summary(String.format("%dms", Arrays.copyOf(new Object[]{Integer.valueOf(Integer.max(1, (int) (this.totalLatency / ((long) this.metrics.size()))))}, 1)), sessionId, updateId, this.metrics, didUpdate);
        this.metrics = new Vector();
        this.totalLatency = 0L;
        return summary;
    }
}
