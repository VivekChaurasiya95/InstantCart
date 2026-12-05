package in.swiggy.android.notificationkit.models;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f60392a;
    public final Intent b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f60393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f60394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bitmap f60395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Uri f60396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f60397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f60398h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Map f60399i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f60400j;

    public d(int i2, Intent intent, String str, String str2, Bitmap bitmap, Uri uri, int i3, String str3, HashMap map, boolean z) {
        str.getClass();
        this.f60392a = i2;
        this.b = intent;
        this.f60393c = str;
        this.f60394d = str2;
        this.f60395e = bitmap;
        this.f60396f = uri;
        this.f60397g = i3;
        this.f60398h = str3;
        this.f60399i = map;
        this.f60400j = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f60392a == dVar.f60392a && this.b.equals(dVar.b) && Intrinsics.e(this.f60393c, dVar.f60393c) && this.f60394d.equals(dVar.f60394d) && Intrinsics.e(this.f60395e, dVar.f60395e) && Intrinsics.e(this.f60396f, dVar.f60396f) && this.f60397g == dVar.f60397g && Intrinsics.e(this.f60398h, dVar.f60398h) && Intrinsics.e(this.f60399i, dVar.f60399i) && this.f60400j == dVar.f60400j;
    }

    public final int hashCode() {
        int iB = w.b(w.b((this.b.hashCode() + (Integer.hashCode(this.f60392a) * 31)) * 31, 31, this.f60393c), 31, this.f60394d);
        Bitmap bitmap = this.f60395e;
        int iHashCode = (iB + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        Uri uri = this.f60396f;
        int iB2 = l.b(this.f60397g, (iHashCode + (uri == null ? 0 : uri.hashCode())) * 31, 31);
        String str = this.f60398h;
        int iHashCode2 = (iB2 + (str == null ? 0 : str.hashCode())) * 31;
        Map map = this.f60399i;
        return Boolean.hashCode(this.f60400j) + ((iHashCode2 + (map != null ? map.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotificationBuilderData(notificationId=");
        sb.append(this.f60392a);
        sb.append(", intent=");
        sb.append(this.b);
        sb.append(", title=");
        androidx.compose.ui.unit.a.z(sb, this.f60393c, ", message=", this.f60394d, ", bitmap=");
        sb.append(this.f60395e);
        sb.append(", soundUri=");
        sb.append(this.f60396f);
        sb.append(", smallIconBgColor=");
        androidx.compose.ui.unit.a.x(sb, this.f60397g, ", soundId=", this.f60398h, ", liveUpdateIcons=");
        sb.append(this.f60399i);
        sb.append(", heroImageEnabled=");
        sb.append(this.f60400j);
        sb.append(")");
        return sb.toString();
    }
}
