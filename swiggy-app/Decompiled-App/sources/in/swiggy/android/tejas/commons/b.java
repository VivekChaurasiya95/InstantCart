package in.swiggy.android.tejas.commons;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final a creative;

    public b(a aVar) {
        this.creative = aVar;
    }

    public final a a() {
        return this.creative;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.creative, ((b) obj).creative);
    }

    public final int hashCode() {
        a aVar = this.creative;
        if (aVar == null) {
            return 0;
        }
        return aVar.hashCode();
    }

    public final String toString() {
        return "CreatorContentsItem(creative=" + this.creative + ")";
    }

    public b() {
        this(null);
    }
}
