package in.swiggy.android.swiggylynx.model;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64910a;
    public final String b;

    public d(String str, String str2) {
        this.f64910a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f64910a, dVar.f64910a) && Intrinsics.e(this.b, dVar.b);
    }

    public final int hashCode() {
        String str = this.f64910a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.q("UpdateSearchBarEvent(query=", this.f64910a, ", action=", this.b, ")");
    }
}
