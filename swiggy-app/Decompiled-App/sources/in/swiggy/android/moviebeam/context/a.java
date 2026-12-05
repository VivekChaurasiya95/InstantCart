package in.swiggy.android.moviebeam.context;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57471a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f57472c;

    public a(String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        this.f57471a = str;
        this.b = str2;
        this.f57472c = str3;
    }

    public final String a() {
        return this.f57471a;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.f57472c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f57471a, aVar.f57471a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f57472c, aVar.f57472c);
    }

    public final int hashCode() {
        int iHashCode = this.f57471a.hashCode() * 31;
        String str = this.b;
        return this.f57472c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return l.v(w.w("MovieBeamContext(hotelId=", this.f57471a, ", roomNo=", this.b, ", type="), this.f57472c, ")");
    }
}
