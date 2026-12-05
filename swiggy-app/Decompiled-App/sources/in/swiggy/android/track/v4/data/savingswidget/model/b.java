package in.swiggy.android.track.v4.data.savingswidget.model;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66582a;
    public final String b;

    public b(String str, String str2) {
        this.f66582a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f66582a.equals(bVar.f66582a) && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f66582a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return l.q("TrackSavingsTextEntry(text=", this.f66582a, ", textColor=", this.b, ")");
    }
}
