package in.swiggy.android.dataencryption.userdetails;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class d {

    @NotNull
    public static final c Companion = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f41396a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f41397c;

    public /* synthetic */ d(int i2, String str, String str2, String str3) {
        if ((i2 & 1) == 0) {
            this.f41396a = null;
        } else {
            this.f41396a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f41397c = null;
        } else {
            this.f41397c = str3;
        }
    }

    public static d a(d dVar, String str) {
        String str2 = dVar.f41396a;
        String str3 = dVar.f41397c;
        dVar.getClass();
        return new d(str2, str, str3);
    }

    public final String b() {
        return this.f41397c;
    }

    public final String c() {
        return this.f41396a;
    }

    public final String d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f41396a, dVar.f41396a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f41397c, dVar.f41397c);
    }

    public final int hashCode() {
        String str = this.f41396a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f41397c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return l.v(w.w("UserDetails(name=", this.f41396a, ", phoneNumber=", this.b, ", emailId="), this.f41397c, ")");
    }

    public d(String str, String str2, String str3) {
        this.f41396a = str;
        this.b = str2;
        this.f41397c = str3;
    }

    public /* synthetic */ d() {
        this(null, null, null);
    }
}
