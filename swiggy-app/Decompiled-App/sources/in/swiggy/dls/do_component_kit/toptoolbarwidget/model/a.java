package in.swiggy.dls.do_component_kit.toptoolbarwidget.model;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83236a;
    public final String b;

    public a(String str, String str2) {
        str.getClass();
        this.f83236a = str;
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
        return Intrinsics.e(this.f83236a, aVar.f83236a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f83236a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return l.q("Icon(id=", this.f83236a, ", color=", this.b, ")");
    }
}
