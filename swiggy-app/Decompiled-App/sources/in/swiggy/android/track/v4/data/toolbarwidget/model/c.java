package in.swiggy.android.track.v4.data.toolbarwidget.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66678a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f66679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66680d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f66681e;

    public c(String str, String str2, b bVar, String str3, String str4) {
        this.f66678a = str;
        this.b = str2;
        this.f66679c = bVar;
        this.f66680d = str3;
        this.f66681e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f66678a, cVar.f66678a) && Intrinsics.e(this.b, cVar.b) && this.f66679c.equals(cVar.f66679c) && Intrinsics.e(this.f66680d, cVar.f66680d) && Intrinsics.e(this.f66681e, cVar.f66681e);
    }

    public final int hashCode() {
        String str = this.f66678a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (this.f66679c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.f66680d;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f66681e;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("TrackToolbarOrderData(orderId=", this.f66678a, ", restaurantName=", this.b, ", hamburgerMenu=");
        sbW.append(this.f66679c);
        sbW.append(", header=");
        sbW.append(this.f66680d);
        sbW.append(", trackingId=");
        return l.v(sbW, this.f66681e, ")");
    }
}
