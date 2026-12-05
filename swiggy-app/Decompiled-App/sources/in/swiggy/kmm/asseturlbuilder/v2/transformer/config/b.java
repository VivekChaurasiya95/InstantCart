package in.swiggy.kmm.asseturlbuilder.v2.transformer.config;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.ImageFormat;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.Segment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DeviceQuality f84728a;
    public final com.google.firebase.crashlytics.internal.concurrency.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f84729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f84730d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageFormat f84731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BucketingStrategy f84732f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f84733g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f84734h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f84735i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f84736j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f84737k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map f84738l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Map f84739m;

    public b(DeviceQuality deviceQuality, com.google.firebase.crashlytics.internal.concurrency.b bVar, boolean z, boolean z2, ImageFormat imageFormat, BucketingStrategy bucketingStrategy, boolean z3, boolean z4, int i2, int i3, int i4, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
        imageFormat.getClass();
        bucketingStrategy.getClass();
        linkedHashMap.getClass();
        linkedHashMap2.getClass();
        this.f84728a = deviceQuality;
        this.b = bVar;
        this.f84729c = z;
        this.f84730d = z2;
        this.f84731e = imageFormat;
        this.f84732f = bucketingStrategy;
        this.f84733g = z3;
        this.f84734h = z4;
        this.f84735i = i2;
        this.f84736j = i3;
        this.f84737k = i4;
        this.f84738l = linkedHashMap;
        this.f84739m = linkedHashMap2;
    }

    public final void a(Segment segment, String str) {
        segment.getClass();
        str.getClass();
        this.f84738l.put(segment, str);
    }

    public final void b(Segment segment, String str) {
        segment.getClass();
        str.getClass();
        this.f84739m.put(segment, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f84728a == bVar.f84728a && this.b == bVar.b && this.f84729c == bVar.f84729c && this.f84730d == bVar.f84730d && this.f84731e == bVar.f84731e && this.f84732f == bVar.f84732f && this.f84733g == bVar.f84733g && this.f84734h == bVar.f84734h && this.f84735i == bVar.f84735i && this.f84736j == bVar.f84736j && this.f84737k == bVar.f84737k && Intrinsics.e(this.f84738l, bVar.f84738l) && Intrinsics.e(this.f84739m, bVar.f84739m)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v12, types: [int] */
    /* JADX WARN: Type inference failed for: r2v14, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v9, types: [int] */
    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + ((this.f84728a.hashCode() - 1804249204) * 31)) * 31;
        boolean z = this.f84729c;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        int i2 = (iHashCode + r3) * 31;
        boolean z2 = this.f84730d;
        ?? r4 = z2;
        if (z2) {
            r4 = 1;
        }
        int iHashCode2 = (this.f84732f.hashCode() + ((this.f84731e.hashCode() + ((i2 + r4) * 31)) * 29791)) * 29791;
        boolean z3 = this.f84733g;
        ?? r5 = z3;
        if (z3) {
            r5 = 1;
        }
        int i3 = (iHashCode2 + r5) * 31;
        boolean z4 = this.f84734h;
        return androidx.activity.a.d(this.f84739m, androidx.activity.a.d(this.f84738l, l.b(this.f84737k, l.b(this.f84736j, l.b(this.f84735i, (i3 + (z4 ? 1 : z4)) * 31, 31), 31), 31), 31), 961);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SDKConfiguration(appName=swiggy, deviceQuality=");
        sb.append(this.f84728a);
        sb.append(", logger=");
        sb.append(this.b);
        sb.append(", enableBestQuality=");
        com.airbnb.lottie.compose.a.A(sb, this.f84729c, ", enableEcoMode=", this.f84730d, ", defaultImageFormat=");
        sb.append(this.f84731e);
        sb.append(", defaultVideoFormat=null, enableDimensionBucketing=false, bucketingStrategy=");
        sb.append(this.f84732f);
        sb.append(", customDimensionBuckets=null, customDpBuckets=null, enableNetworkAdaptiveQuality=");
        com.airbnb.lottie.compose.a.A(sb, this.f84733g, ", enableUrlCaching=", this.f84734h, ", screenWidthPx=");
        l.B(this.f84735i, this.f84736j, ", screenHeightPx=", ", screenDensityDpi=", sb);
        sb.append(this.f84737k);
        sb.append(", imageSegmentBaseUrls=");
        sb.append(this.f84738l);
        sb.append(", videoSegmentBaseUrls=");
        return a1.n(sb, this.f84739m, ", flLossyDisabled=false, imageKitPathPrefix=null)");
    }
}
