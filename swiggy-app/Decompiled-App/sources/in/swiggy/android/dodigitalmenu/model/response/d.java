package in.swiggy.android.dodigitalmenu.model.response;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TablePinData$PinStatus f46021a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f46023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f46024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f46025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f46026g;

    public d(TablePinData$PinStatus tablePinData$PinStatus, String str, String str2, String str3, String str4, String str5, String str6) {
        tablePinData$PinStatus.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        this.f46021a = tablePinData$PinStatus;
        this.b = str;
        this.f46022c = str2;
        this.f46023d = str3;
        this.f46024e = str4;
        this.f46025f = str5;
        this.f46026g = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f46021a == dVar.f46021a && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f46022c, dVar.f46022c) && Intrinsics.e(this.f46023d, dVar.f46023d) && Intrinsics.e(this.f46024e, dVar.f46024e) && Intrinsics.e(this.f46025f, dVar.f46025f) && Intrinsics.e(this.f46026g, dVar.f46026g);
    }

    public final int hashCode() {
        return this.f46026g.hashCode() + w.b(w.b(w.b(w.b(w.b(this.f46021a.hashCode() * 31, 31, this.b), 31, this.f46022c), 31, this.f46023d), 31, this.f46024e), 31, this.f46025f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TablePinData(status=");
        sb.append(this.f46021a);
        sb.append(", pin=");
        sb.append(this.b);
        sb.append(", tableNo=");
        androidx.compose.ui.unit.a.z(sb, this.f46022c, ", hostName=", this.f46023d, ", restaurantFlow=");
        androidx.compose.ui.unit.a.z(sb, this.f46024e, ", message=", this.f46025f, ", parentOrderId=");
        return l.v(sb, this.f46026g, ")");
    }
}
