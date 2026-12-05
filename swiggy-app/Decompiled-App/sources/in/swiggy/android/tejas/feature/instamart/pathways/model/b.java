package in.swiggy.android.tejas.feature.instamart.pathways.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final int bgColor;

    @NotNull
    private final String description;
    private final boolean isPageLoader;

    @NotNull
    private final String loaderLottie;

    @NotNull
    private final LoaderAnimationStats playLoaderStats;

    @NotNull
    private final String userName;

    public b(int i2, boolean z, LoaderAnimationStats loaderAnimationStats, String str, String str2, String str3) {
        loaderAnimationStats.getClass();
        str.getClass();
        this.bgColor = i2;
        this.isPageLoader = z;
        this.playLoaderStats = loaderAnimationStats;
        this.userName = str;
        this.description = str2;
        this.loaderLottie = str3;
    }

    public static b a(b bVar, LoaderAnimationStats loaderAnimationStats) {
        int i2 = bVar.bgColor;
        boolean z = bVar.isPageLoader;
        String str = bVar.userName;
        String str2 = bVar.description;
        String str3 = bVar.loaderLottie;
        bVar.getClass();
        loaderAnimationStats.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new b(i2, z, loaderAnimationStats, str, str2, str3);
    }

    public final String b() {
        return this.description;
    }

    public final String c() {
        return this.loaderLottie;
    }

    public final LoaderAnimationStats d() {
        return this.playLoaderStats;
    }

    public final String e() {
        return this.userName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.bgColor == bVar.bgColor && this.isPageLoader == bVar.isPageLoader && this.playLoaderStats == bVar.playLoaderStats && Intrinsics.e(this.userName, bVar.userName) && Intrinsics.e(this.description, bVar.description) && Intrinsics.e(this.loaderLottie, bVar.loaderLottie);
    }

    public final boolean f() {
        return this.isPageLoader;
    }

    public final int hashCode() {
        return this.loaderLottie.hashCode() + w.b(w.b((this.playLoaderStats.hashCode() + w.c(Integer.hashCode(this.bgColor) * 31, 31, this.isPageLoader)) * 31, 31, this.userName), 31, this.description);
    }

    public final String toString() {
        int i2 = this.bgColor;
        boolean z = this.isPageLoader;
        LoaderAnimationStats loaderAnimationStats = this.playLoaderStats;
        String str = this.userName;
        String str2 = this.description;
        String str3 = this.loaderLottie;
        StringBuilder sb = new StringBuilder("PathwayOnboardingData(bgColor=");
        sb.append(i2);
        sb.append(", isPageLoader=");
        sb.append(z);
        sb.append(", playLoaderStats=");
        sb.append(loaderAnimationStats);
        sb.append(", userName=");
        sb.append(str);
        sb.append(", description=");
        return l.w(sb, str2, ", loaderLottie=", str3, ")");
    }
}
