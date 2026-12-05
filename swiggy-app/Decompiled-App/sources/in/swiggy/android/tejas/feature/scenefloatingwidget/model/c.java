package in.swiggy.android.tejas.feature.scenefloatingwidget.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private final String color;

    @NotNull
    private final String id;
    private final String lottieUrl;

    public c(String str, String str2, String str3) {
        this.id = str;
        this.color = str2;
        this.lottieUrl = str3;
    }

    public final String a() {
        return this.color;
    }

    public final String b() {
        return this.id;
    }

    public final String c() {
        return this.lottieUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.id, cVar.id) && Intrinsics.e(this.color, cVar.color) && Intrinsics.e(this.lottieUrl, cVar.lottieUrl);
    }

    public final int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.color;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.lottieUrl;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.color;
        return l.v(w.w("Icon(id=", str, ", color=", str2, ", lottieUrl="), this.lottieUrl, ")");
    }
}
