package in.swiggy.android.tejas.commons.feature.healthhub;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final String name;
    private final String unit;
    private final String value;

    public a(String str, String str2, String str3) {
        this.name = str;
        this.value = str2;
        this.unit = str3;
    }

    public final String a() {
        return this.name;
    }

    public final String b() {
        return this.unit;
    }

    public final String c() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.name, aVar.name) && Intrinsics.e(this.value, aVar.value) && Intrinsics.e(this.unit, aVar.unit);
    }

    public final int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.value;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.unit;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.name;
        String str2 = this.value;
        return l.v(w.w("NutrientInfo(name=", str, ", value=", str2, ", unit="), this.unit, ")");
    }

    public a() {
        this(null, null, null);
    }
}
