package in.swiggy.android.notificationkit.utils;

import defpackage.w;
import in.swiggy.android.notificationkit.pushnotification.LiveUpdateTracker$ImageSlot;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60445a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f60446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LiveUpdateTracker$ImageSlot f60447d;

    public c(String str, String str2, int i2, LiveUpdateTracker$ImageSlot liveUpdateTracker$ImageSlot) {
        liveUpdateTracker$ImageSlot.getClass();
        this.f60445a = str;
        this.b = str2;
        this.f60446c = i2;
        this.f60447d = liveUpdateTracker$ImageSlot;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f60445a.equals(cVar.f60445a) && this.b.equals(cVar.b) && this.f60446c == cVar.f60446c && this.f60447d == cVar.f60447d;
    }

    public final int hashCode() {
        return this.f60447d.hashCode() + androidx.camera.camera2.internal.l.b(this.f60446c, w.b(this.f60445a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("LiveUpdateContext(category=", this.f60445a, ", channelId=", this.b, ", notificationId=");
        sbW.append(this.f60446c);
        sbW.append(", slot=");
        sbW.append(this.f60447d);
        sbW.append(")");
        return sbW.toString();
    }
}
