package in.swiggy.android.tejas.feature.home.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h {
    private final String color;

    @NotNull
    private final String id;
    private final String imageUrl;
    private final String lottieUrl;

    public h(String str, String str2, String str3, String str4) {
        str.getClass();
        this.id = str;
        this.color = str2;
        this.lottieUrl = str3;
        this.imageUrl = str4;
    }

    public final String a() {
        return this.color;
    }

    public final String b() {
        return this.id;
    }

    public final String c() {
        return this.imageUrl;
    }

    public final String d() {
        return this.lottieUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.id, hVar.id) && Intrinsics.e(this.color, hVar.color) && Intrinsics.e(this.lottieUrl, hVar.lottieUrl) && Intrinsics.e(this.imageUrl, hVar.imageUrl);
    }

    public final int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.color;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.lottieUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imageUrl;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.color;
        return androidx.camera.camera2.internal.l.w(w.w("FloatingCtaIcon(id=", str, ", color=", str2, ", lottieUrl="), this.lottieUrl, ", imageUrl=", this.imageUrl, ")");
    }
}
