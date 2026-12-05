package in.swiggy.android.notificationkit.pushnotification;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60411a;
    public final String b;

    public h(String str, String str2) {
        this.f60411a = str;
        this.b = str2;
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.o
    public final String a() {
        return "digital-menu-live";
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.o
    public final String b() {
        return "dm_live_notifications";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f60411a.equals(hVar.f60411a) && Intrinsics.e(this.b, hVar.b);
    }

    public final int hashCode() {
        int iB = w.b(743991546, 31, this.f60411a);
        String str = this.b;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("Error(category=digital-menu-live, channelId=dm_live_notifications, stage=", this.f60411a, ", message=", this.b, ")");
    }
}
