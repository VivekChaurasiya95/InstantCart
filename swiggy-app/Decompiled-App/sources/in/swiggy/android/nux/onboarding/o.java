package in.swiggy.android.nux.onboarding;

/* JADX INFO: loaded from: classes.dex */
public final class o extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f60888a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f60889c;

    public o(boolean z, int i2, int i3) {
        this.f60888a = z;
        this.b = i2;
        this.f60889c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f60888a == oVar.f60888a && this.b == oVar.b && this.f60889c == oVar.f60889c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f60889c) + androidx.camera.camera2.internal.l.b(this.b, defpackage.w.c(352062087, 31, this.f60888a), 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.r(com.google.android.gms.internal.ads.a.i("LaunchNotificationPermissionFragment(launchSource=location_permission, shouldShowGiftReveal=", ", currentDestinationId=", this.b, ", actionId=", this.f60888a), this.f60889c, ")");
    }
}
