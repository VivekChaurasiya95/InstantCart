package in.swiggy.android.tejas.im.multicategory.models;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private final in.swiggy.android.tejas.commons.gradient.b gradientBackground;
    private final String imageId;

    public c(in.swiggy.android.tejas.commons.gradient.b bVar, String str) {
        this.gradientBackground = bVar;
        this.imageId = str;
    }

    public final in.swiggy.android.tejas.commons.gradient.b a() {
        return this.gradientBackground;
    }

    public final String b() {
        return this.imageId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.gradientBackground, cVar.gradientBackground) && Intrinsics.e(this.imageId, cVar.imageId);
    }

    public final int hashCode() {
        in.swiggy.android.tejas.commons.gradient.b bVar = this.gradientBackground;
        int iHashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
        String str = this.imageId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "MultiCategoryBackground(gradientBackground=" + this.gradientBackground + ", imageId=" + this.imageId + ")";
    }

    public c() {
        this(null, null);
    }
}
