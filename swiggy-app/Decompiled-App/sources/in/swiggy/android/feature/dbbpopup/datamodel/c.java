package in.swiggy.android.feature.dbbpopup.datamodel;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48303a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f48304c;

    public c(String str, int i2, int i3) {
        str.getClass();
        this.f48303a = str;
        this.b = i2;
        this.f48304c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f48303a, cVar.f48303a) && this.b == cVar.b && this.f48304c == cVar.f48304c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f48304c) + l.b(this.b, this.f48303a.hashCode() * 31, 31);
    }

    public final String toString() {
        return l.r(androidx.activity.a.r(this.b, "CloseIcon(assetId=", this.f48303a, ", width=", ", height="), this.f48304c, ")");
    }
}
