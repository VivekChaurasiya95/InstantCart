package in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final int height;

    @NotNull
    private final String icon;
    private final int width;

    public b(String str, int i2, int i3) {
        str.getClass();
        this.icon = str;
        this.width = i2;
        this.height = i3;
    }

    public final int a() {
        return this.height;
    }

    public final String b() {
        return this.icon;
    }

    public final int c() {
        return this.width;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.icon, bVar.icon) && this.width == bVar.width && this.height == bVar.height;
    }

    public final int hashCode() {
        return Integer.hashCode(this.height) + l.b(this.width, this.icon.hashCode() * 31, 31);
    }

    public final String toString() {
        String str = this.icon;
        int i2 = this.width;
        return l.r(androidx.activity.a.r(i2, "RibbonAssetData(icon=", str, ", width=", ", height="), this.height, ")");
    }
}
