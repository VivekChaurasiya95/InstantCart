package in.swiggy.android.tejas.im.prebook;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final in.swiggy.android.tejas.commons.gradient.b gradient;
    private final String imageId;

    public a(in.swiggy.android.tejas.commons.gradient.b bVar, String str) {
        this.imageId = str;
        this.gradient = bVar;
    }

    public final in.swiggy.android.tejas.commons.gradient.b a() {
        return this.gradient;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.imageId, aVar.imageId) && Intrinsics.e(this.gradient, aVar.gradient);
    }

    public final int hashCode() {
        String str = this.imageId;
        return this.gradient.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "BackgroundInfo(imageId=" + this.imageId + ", gradient=" + this.gradient + ")";
    }
}
