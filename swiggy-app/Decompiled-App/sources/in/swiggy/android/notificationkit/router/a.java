package in.swiggy.android.notificationkit.router;

import android.content.ComponentName;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ComponentName f60437a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f60438c;

    public a(ComponentName componentName, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f60437a = componentName;
        this.b = str;
        this.f60438c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f60437a.equals(aVar.f60437a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f60438c, aVar.f60438c);
    }

    public final int hashCode() {
        return ((Integer.hashCode(0) + w.b(w.b((in.swiggy.android.dodigitalmenu.liveupdate.b.b.hashCode() + ((this.f60437a.hashCode() + ((in.swiggy.android.dodigitalmenu.liveupdate.b.f45931a.hashCode() - 161199339) * 31)) * 31)) * 31, 31, this.b), 31, this.f60438c)) * 31) - 1229477056;
    }

    public final String toString() {
        in.swiggy.android.dodigitalmenu.liveupdate.b bVar = in.swiggy.android.dodigitalmenu.liveupdate.b.f45931a;
        in.swiggy.android.dodigitalmenu.liveupdate.b bVar2 = in.swiggy.android.dodigitalmenu.liveupdate.b.b;
        StringBuilder sb = new StringBuilder("LiveUpdateConfig(channelId=dm_live_notifications, router=");
        sb.append(bVar);
        sb.append(", tapEntry=");
        sb.append(this.f60437a);
        sb.append(", iconResolver=");
        sb.append(bVar2);
        sb.append(", channelName=");
        sb.append(this.b);
        sb.append(", channelDescription=");
        return l.v(sb, this.f60438c, ", smallIconRes=0, themeColor=#FC8019)");
    }
}
