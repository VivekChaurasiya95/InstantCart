package in.swiggy.android.notificationkit.pushnotification;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LiveUpdateTracker$PermissionEvent f60422a;
    public final in.swiggy.android.notificationkit.utils.i b;

    public k(LiveUpdateTracker$PermissionEvent liveUpdateTracker$PermissionEvent, in.swiggy.android.notificationkit.utils.i iVar) {
        liveUpdateTracker$PermissionEvent.getClass();
        this.f60422a = liveUpdateTracker$PermissionEvent;
        this.b = iVar;
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.o
    public final String a() {
        return "digital-menu-live";
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.o
    public final String b() {
        return "dm_live_notifications";
    }

    public final LiveUpdateTracker$PermissionEvent c() {
        return this.f60422a;
    }

    public final in.swiggy.android.notificationkit.utils.i d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f60422a == kVar.f60422a && Intrinsics.e(this.b, kVar.b);
    }

    public final int hashCode() {
        int iHashCode = (this.f60422a.hashCode() + 743991546) * 31;
        in.swiggy.android.notificationkit.utils.i iVar = this.b;
        return iHashCode + (iVar == null ? 0 : iVar.hashCode());
    }

    public final String toString() {
        return "Permission(category=digital-menu-live, channelId=dm_live_notifications, event=" + this.f60422a + ", gate=" + this.b + ")";
    }
}
