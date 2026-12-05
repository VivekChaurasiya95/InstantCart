package in.swiggy.android.cappingsdk.periodic;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30963a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f30966e;

    public a(String str, String str2, int i2, int i3, int i4) {
        str.getClass();
        this.f30963a = str;
        this.b = str2;
        this.f30964c = i2;
        this.f30965d = i3;
        this.f30966e = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f30963a, aVar.f30963a) && Intrinsics.e(this.b, aVar.b) && this.f30964c == aVar.f30964c && this.f30965d == aVar.f30965d && this.f30966e == aVar.f30966e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f30966e) + l.b(this.f30965d, l.b(this.f30964c, w.b(this.f30963a.hashCode() * 31, 31, this.b), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("PeriodicFrequencyCappingDataHolder(widgetId=", this.f30963a, ", entityId=", this.b, ", bannerFrequency=");
        l.B(this.f30964c, this.f30965d, ", widgetFrequency=", ", durationInDays=", sbW);
        return l.r(sbW, this.f30966e, ")");
    }

    public /* synthetic */ a(int i2, int i3, String str, String str2) {
        this(str, str2, 0, i2, i3);
    }
}
