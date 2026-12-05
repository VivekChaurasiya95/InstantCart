package in.swiggy.android.swiggylynx.model;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64864a;
    public final String b;

    public a(String str, String str2) {
        str.getClass();
        this.f64864a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f64864a, aVar.f64864a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f64864a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("HeaderModel(locationAnnotation=", this.f64864a, ", locationDisplayableName=", this.b, ")");
    }
}
