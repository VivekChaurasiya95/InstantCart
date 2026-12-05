package in.swiggy.android.notificationkit.pushnotification;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60426a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f60427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f60428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f60429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LiveUpdateTracker$FailureReason f60430f;

    public m(String str, String str2, int i2, String str3, String str4, LiveUpdateTracker$FailureReason liveUpdateTracker$FailureReason) {
        liveUpdateTracker$FailureReason.getClass();
        this.f60426a = str;
        this.b = str2;
        this.f60427c = i2;
        this.f60428d = str3;
        this.f60429e = str4;
        this.f60430f = liveUpdateTracker$FailureReason;
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.o
    public final String a() {
        return this.f60426a;
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.o
    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.f60428d;
    }

    public final String d() {
        return this.f60429e;
    }

    public final int e() {
        return this.f60427c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f60426a.equals(mVar.f60426a) && this.b.equals(mVar.b) && this.f60427c == mVar.f60427c && this.f60428d.equals(mVar.f60428d) && this.f60429e.equals(mVar.f60429e) && this.f60430f == mVar.f60430f;
    }

    public final LiveUpdateTracker$FailureReason f() {
        return this.f60430f;
    }

    public final int hashCode() {
        return this.f60430f.hashCode() + w.b(w.b(androidx.camera.camera2.internal.l.b(this.f60427c, w.b(this.f60426a.hashCode() * 31, 31, this.b), 31), 31, this.f60428d), 31, this.f60429e);
    }

    public final String toString() {
        StringBuilder sbW = w.w("RouteFailed(category=", this.f60426a, ", channelId=", this.b, ", notificationId=");
        androidx.compose.ui.unit.a.x(sbW, this.f60427c, ", actionKey=", this.f60428d, ", deeplink=");
        sbW.append(this.f60429e);
        sbW.append(", reason=");
        sbW.append(this.f60430f);
        sbW.append(")");
        return sbW.toString();
    }
}
