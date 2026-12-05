package in.swiggy.android.screenshotcapture.internal.upload;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f63293a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f63294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f63295d;

    public i(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f63293a = arrayList;
        this.b = arrayList2;
        this.f63294c = arrayList3;
        this.f63295d = arrayList4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f63293a.equals(iVar.f63293a) && this.b.equals(iVar.b) && this.f63294c.equals(iVar.f63294c) && this.f63295d.equals(iVar.f63295d);
    }

    public final int hashCode() {
        return this.f63295d.hashCode() + androidx.activity.a.c(this.f63294c, androidx.activity.a.c(this.b, this.f63293a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "S3UploadResult(uploaded=" + this.f63293a + ", retryableFailedIds=" + this.b + ", nonRetryableFailedIds=" + this.f63294c + ", failureReasons=" + this.f63295d + ")";
    }
}
