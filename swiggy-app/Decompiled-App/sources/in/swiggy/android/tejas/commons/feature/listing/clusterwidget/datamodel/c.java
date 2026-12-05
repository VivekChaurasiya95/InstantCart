package in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends b {

    @NotNull
    private final String imageId;

    public c(String str) {
        super(0);
        this.imageId = str;
    }

    public final String b() {
        return this.imageId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.imageId, ((c) obj).imageId);
    }

    public final int hashCode() {
        return this.imageId.hashCode();
    }

    public final String toString() {
        return w.D("Image(imageId=", this.imageId, ")");
    }
}
