package in.swiggy.android.notificationkit.pushnotification;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60423a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f60424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LiveUpdateTracker$SkipReason f60425d;

    public l(String str, String str2, int i2, LiveUpdateTracker$SkipReason liveUpdateTracker$SkipReason) {
        liveUpdateTracker$SkipReason.getClass();
        this.f60423a = str;
        this.b = str2;
        this.f60424c = i2;
        this.f60425d = liveUpdateTracker$SkipReason;
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.o
    public final String a() {
        return this.f60423a;
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.o
    public final String b() {
        return this.b;
    }

    public final int c() {
        return this.f60424c;
    }

    public final LiveUpdateTracker$SkipReason d() {
        return this.f60425d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f60423a.equals(lVar.f60423a) && this.b.equals(lVar.b) && this.f60424c == lVar.f60424c && this.f60425d == lVar.f60425d;
    }

    public final int hashCode() {
        return (this.f60425d.hashCode() + androidx.camera.camera2.internal.l.b(this.f60424c, w.b(this.f60423a.hashCode() * 31, 31, this.b), 31)) * 31;
    }

    public final String toString() {
        StringBuilder sbW = w.w("RenderSkipped(category=", this.f60423a, ", channelId=", this.b, ", notificationId=");
        sbW.append(this.f60424c);
        sbW.append(", reason=");
        sbW.append(this.f60425d);
        sbW.append(", widgetVariant=null)");
        return sbW.toString();
    }
}
