package in.swiggy.android.compass.reverseGeocode;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class g {

    @NotNull
    public static final f Companion = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33086a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f33088d;

    public /* synthetic */ g(int i2, String str, String str2, String str3, j jVar) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, e.f33085a.getDescriptor());
            throw null;
        }
        this.f33086a = str;
        this.b = str2;
        this.f33087c = str3;
        if ((i2 & 8) == 0) {
            this.f33088d = null;
        } else {
            this.f33088d = jVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f33086a, gVar.f33086a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f33087c, gVar.f33087c) && Intrinsics.e(this.f33088d, gVar.f33088d);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.b(this.f33086a.hashCode() * 31, 31, this.b), 31, this.f33087c);
        j jVar = this.f33088d;
        return iB + (jVar == null ? 0 : jVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("PoiComponent(id=", this.f33086a, ", name=", this.b, ", componentType=");
        sbW.append(this.f33087c);
        sbW.append(", geometry=");
        sbW.append(this.f33088d);
        sbW.append(")");
        return sbW.toString();
    }
}
