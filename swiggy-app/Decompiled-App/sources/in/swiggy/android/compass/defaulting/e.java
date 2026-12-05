package in.swiggy.android.compass.defaulting;

import androidx.appcompat.widget.a1;
import com.appsflyer.internal.k;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33070a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f33071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f33073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f33074f;

    public e(String str, double d2, double d3, String str2, String str3, boolean z) {
        str3.getClass();
        this.f33070a = str;
        this.b = d2;
        this.f33071c = d3;
        this.f33072d = str2;
        this.f33073e = str3;
        this.f33074f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f33070a.equals(eVar.f33070a) && Double.compare(this.b, eVar.b) == 0 && Double.compare(this.f33071c, eVar.f33071c) == 0 && this.f33072d.equals(eVar.f33072d) && Intrinsics.e(this.f33073e, eVar.f33073e) && this.f33074f == eVar.f33074f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f33074f) + w.b(w.b(a1.b(this.f33071c, a1.b(this.b, this.f33070a.hashCode() * 31, 31), 31), 31, this.f33072d), 31, this.f33073e);
    }

    public final String toString() {
        StringBuilder sbL = k.l("DefaultingBundle(mType=", this.f33070a, this.b, ", mLat=");
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbL, ", mLng=", this.f33071c, ", gpsEventSource=");
        androidx.compose.ui.unit.a.z(sbL, this.f33072d, ", halfCardSource=", this.f33073e, ", isFromPN=");
        return w.q(sbL, this.f33074f, ")");
    }
}
