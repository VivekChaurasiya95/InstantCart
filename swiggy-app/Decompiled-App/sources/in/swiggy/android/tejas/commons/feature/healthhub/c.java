package in.swiggy.android.tejas.commons.feature.healthhub;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private final String icon;
    private final String title;

    public c(String str, String str2) {
        this.icon = str;
        this.title = str2;
    }

    public final String a() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.icon, cVar.icon) && Intrinsics.e(this.title, cVar.title);
    }

    public final int hashCode() {
        String str = this.icon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.q("NutrientsHeader(icon=", this.icon, ", title=", this.title, ")");
    }

    public c() {
        this(null, null);
    }
}
