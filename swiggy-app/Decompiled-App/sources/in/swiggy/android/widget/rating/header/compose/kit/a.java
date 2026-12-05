package in.swiggy.android.widget.rating.header.compose.kit;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f76567d;

    public a(String str, String str2) {
        str2.getClass();
        this.f76566c = str;
        this.f76567d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f76566c, aVar.f76566c) && Intrinsics.e(this.f76567d, aVar.f76567d);
    }

    public final int hashCode() {
        return this.f76567d.hashCode() + (this.f76566c.hashCode() * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f76566c;
    }

    public final String toString() {
        return l.q("RatingHeaderUiItem(id=", this.f76566c, ", title=", this.f76567d, ")");
    }
}
