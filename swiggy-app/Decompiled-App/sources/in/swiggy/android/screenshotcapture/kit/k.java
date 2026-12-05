package in.swiggy.android.screenshotcapture.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63349a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f63350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f63351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ScreenshotState f63352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f63353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f63354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q f63355h;

    public k(String str, String str2, long j2, String str3, ScreenshotState screenshotState, int i2, long j3, q qVar) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        screenshotState.getClass();
        this.f63349a = str;
        this.b = str2;
        this.f63350c = j2;
        this.f63351d = str3;
        this.f63352e = screenshotState;
        this.f63353f = i2;
        this.f63354g = j3;
        this.f63355h = qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f63349a, kVar.f63349a) && Intrinsics.e(this.b, kVar.b) && this.f63350c == kVar.f63350c && Intrinsics.e(this.f63351d, kVar.f63351d) && this.f63352e == kVar.f63352e && this.f63353f == kVar.f63353f && this.f63354g == kVar.f63354g && this.f63355h.equals(kVar.f63355h);
    }

    public final int hashCode() {
        return this.f63355h.hashCode() + androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.b(this.f63353f, (this.f63352e.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.c(defpackage.w.b(this.f63349a.hashCode() * 31, 31, this.b), 31, this.f63350c), 31, this.f63351d)) * 31, 31), 31, this.f63354g);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("PendingScreenshot(screenshotId=", this.f63349a, ", filePath=", this.b, ", fileSizeBytes=");
        sbW.append(this.f63350c);
        sbW.append(", mimeType=");
        sbW.append(this.f63351d);
        sbW.append(", state=");
        sbW.append(this.f63352e);
        sbW.append(", attemptCount=");
        sbW.append(this.f63353f);
        androidx.camera.camera2.internal.l.C(this.f63354g, ", createdAtMs=", ", metadata=", sbW);
        sbW.append(this.f63355h);
        sbW.append(")");
        return sbW.toString();
    }
}
