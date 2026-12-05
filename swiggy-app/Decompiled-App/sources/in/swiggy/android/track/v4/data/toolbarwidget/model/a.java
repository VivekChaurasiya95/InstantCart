package in.swiggy.android.track.v4.data.toolbarwidget.model;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66673a;
    public final String b;

    public a(String str, String str2) {
        this.f66673a = str;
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
        return Intrinsics.e(this.f66673a, aVar.f66673a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        String str = this.f66673a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.q("ToolTip(imageId=", this.f66673a, ", statusMessage=", this.b, ")");
    }
}
