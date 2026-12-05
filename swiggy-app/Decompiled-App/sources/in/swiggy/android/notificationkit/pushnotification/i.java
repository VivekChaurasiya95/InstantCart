package in.swiggy.android.notificationkit.pushnotification;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60412a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f60413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LiveUpdateTracker$ImageSlot f60414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LiveUpdateTracker$ImageStatus f60415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LiveUpdateTracker$ImageSource f60416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LiveUpdateTracker$ImageFailureReason f60417g;

    public i(String str, String str2, int i2, LiveUpdateTracker$ImageSlot liveUpdateTracker$ImageSlot, LiveUpdateTracker$ImageStatus liveUpdateTracker$ImageStatus, LiveUpdateTracker$ImageSource liveUpdateTracker$ImageSource, LiveUpdateTracker$ImageFailureReason liveUpdateTracker$ImageFailureReason) {
        liveUpdateTracker$ImageSlot.getClass();
        liveUpdateTracker$ImageStatus.getClass();
        this.f60412a = str;
        this.b = str2;
        this.f60413c = i2;
        this.f60414d = liveUpdateTracker$ImageSlot;
        this.f60415e = liveUpdateTracker$ImageStatus;
        this.f60416f = liveUpdateTracker$ImageSource;
        this.f60417g = liveUpdateTracker$ImageFailureReason;
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.o
    public final String a() {
        return this.f60412a;
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.o
    public final String b() {
        return this.b;
    }

    public final LiveUpdateTracker$ImageFailureReason c() {
        return this.f60417g;
    }

    public final int d() {
        return this.f60413c;
    }

    public final LiveUpdateTracker$ImageSlot e() {
        return this.f60414d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f60412a.equals(iVar.f60412a) && this.b.equals(iVar.b) && this.f60413c == iVar.f60413c && this.f60414d == iVar.f60414d && this.f60415e == iVar.f60415e && this.f60416f == iVar.f60416f && this.f60417g == iVar.f60417g;
    }

    public final LiveUpdateTracker$ImageSource f() {
        return this.f60416f;
    }

    public final LiveUpdateTracker$ImageStatus g() {
        return this.f60415e;
    }

    public final int hashCode() {
        int iHashCode = (this.f60415e.hashCode() + ((this.f60414d.hashCode() + androidx.camera.camera2.internal.l.b(this.f60413c, w.b(this.f60412a.hashCode() * 31, 31, this.b), 31)) * 31)) * 31;
        LiveUpdateTracker$ImageSource liveUpdateTracker$ImageSource = this.f60416f;
        int iHashCode2 = (iHashCode + (liveUpdateTracker$ImageSource == null ? 0 : liveUpdateTracker$ImageSource.hashCode())) * 31;
        LiveUpdateTracker$ImageFailureReason liveUpdateTracker$ImageFailureReason = this.f60417g;
        return iHashCode2 + (liveUpdateTracker$ImageFailureReason != null ? liveUpdateTracker$ImageFailureReason.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("HeroImage(category=", this.f60412a, ", channelId=", this.b, ", notificationId=");
        sbW.append(this.f60413c);
        sbW.append(", slot=");
        sbW.append(this.f60414d);
        sbW.append(", status=");
        sbW.append(this.f60415e);
        sbW.append(", source=");
        sbW.append(this.f60416f);
        sbW.append(", failureReason=");
        sbW.append(this.f60417g);
        sbW.append(")");
        return sbW.toString();
    }
}
