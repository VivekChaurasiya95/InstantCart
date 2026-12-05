package in.swiggy.android.tejas.im.reels.models;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final String seenBorderColor;
    private final String unseenBorderColor;

    public a(String str, String str2) {
        this.seenBorderColor = str;
        this.unseenBorderColor = str2;
    }

    public final String a() {
        return this.seenBorderColor;
    }

    public final String b() {
        return this.unseenBorderColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.seenBorderColor, aVar.seenBorderColor) && Intrinsics.e(this.unseenBorderColor, aVar.unseenBorderColor);
    }

    public final int hashCode() {
        String str = this.seenBorderColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.unseenBorderColor;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.q("BorderConfig(seenBorderColor=", this.seenBorderColor, ", unseenBorderColor=", this.unseenBorderColor, ")");
    }

    public a() {
        this(null, null);
    }
}
