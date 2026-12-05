package in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends b {

    @NotNull
    private final String lottieUrl;

    public d(String str) {
        super(0);
        this.lottieUrl = str;
    }

    public final String b() {
        return this.lottieUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.lottieUrl, ((d) obj).lottieUrl);
    }

    public final int hashCode() {
        return this.lottieUrl.hashCode();
    }

    public final String toString() {
        return w.D("Lottie(lottieUrl=", this.lottieUrl, ")");
    }
}
