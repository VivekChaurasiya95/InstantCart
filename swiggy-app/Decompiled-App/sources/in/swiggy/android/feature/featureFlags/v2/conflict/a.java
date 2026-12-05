package in.swiggy.android.feature.featureFlags.v2.conflict;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48722a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f48723c;

    public a(String str, String str2, String str3) {
        this.f48722a = str;
        this.b = str2;
        this.f48723c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f48722a.equals(aVar.f48722a) && this.b.equals(aVar.b) && this.f48723c.equals(aVar.f48723c);
    }

    public final int hashCode() {
        return this.f48723c.hashCode() + w.b(this.f48722a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return l.v(w.w("ConflictInfo(key=", this.f48722a, ", oldValue=", this.b, ", newValue="), this.f48723c, ")");
    }
}
