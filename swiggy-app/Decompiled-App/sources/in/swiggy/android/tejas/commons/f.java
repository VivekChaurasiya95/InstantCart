package in.swiggy.android.tejas.commons;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f {
    private final b creatorContents;
    private String id;
    private boolean isPromoted;

    public f(String str, boolean z, b bVar) {
        this.id = str;
        this.isPromoted = z;
        this.creatorContents = bVar;
    }

    public final b a() {
        return this.creatorContents;
    }

    public final String b() {
        return this.id;
    }

    public final boolean c() {
        return this.isPromoted;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.id, fVar.id) && this.isPromoted == fVar.isPromoted && Intrinsics.e(this.creatorContents, fVar.creatorContents);
    }

    public final int hashCode() {
        String str = this.id;
        int iC = w.c((str == null ? 0 : str.hashCode()) * 31, 31, this.isPromoted);
        b bVar = this.creatorContents;
        return iC + (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.id;
        boolean z = this.isPromoted;
        b bVar = this.creatorContents;
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("RestaurantItem(id=", str, ", isPromoted=", z, ", creatorContents=");
        sbR.append(bVar);
        sbR.append(")");
        return sbR.toString();
    }

    public f() {
        this(null, false, null);
    }
}
