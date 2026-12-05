package in.swiggy.android.tejas;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d {
    private final in.swiggy.android.tejas.commons.b creatorContents;
    private String id;
    private String name;

    public d(String str, String str2, in.swiggy.android.tejas.commons.b bVar) {
        this.id = str;
        this.name = str2;
        this.creatorContents = bVar;
    }

    public final in.swiggy.android.tejas.commons.b a() {
        return this.creatorContents;
    }

    public final String b() {
        return this.id;
    }

    public final String c() {
        return this.name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.id, dVar.id) && Intrinsics.e(this.name, dVar.name) && Intrinsics.e(this.creatorContents, dVar.creatorContents);
    }

    public final int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        in.swiggy.android.tejas.commons.b bVar = this.creatorContents;
        return iHashCode2 + (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.name;
        in.swiggy.android.tejas.commons.b bVar = this.creatorContents;
        StringBuilder sbW = defpackage.w.w("MenuItem(id=", str, ", name=", str2, ", creatorContents=");
        sbW.append(bVar);
        sbW.append(")");
        return sbW.toString();
    }

    public d() {
        this(null, null, null);
    }
}
