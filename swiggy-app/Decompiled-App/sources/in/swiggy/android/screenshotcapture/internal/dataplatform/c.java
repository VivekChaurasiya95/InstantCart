package in.swiggy.android.screenshotcapture.internal.dataplatform;

import in.swiggy.android.screenshotcapture.kit.k;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f63097a;
    public final String b;

    public c(k kVar, String str) {
        this.f63097a = kVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f63097a.equals(cVar.f63097a) && this.b.equals(cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f63097a.hashCode() * 31);
    }

    public final String toString() {
        return "UploadedScreenshot(screenshot=" + this.f63097a + ", screenshotUrl=" + this.b + ")";
    }
}
