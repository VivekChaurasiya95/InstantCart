package in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final String containerBackground = null;
    private final int height;
    private final int width;

    public a(int i2, int i3) {
        this.width = i2;
        this.height = i3;
    }

    public final int a() {
        return this.height;
    }

    public final int b() {
        return this.width;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.width == aVar.width && this.height == aVar.height && Intrinsics.e(this.containerBackground, aVar.containerBackground);
    }

    public final int hashCode() {
        int iB = l.b(this.height, Integer.hashCode(this.width) * 31, 31);
        String str = this.containerBackground;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        int i2 = this.width;
        int i3 = this.height;
        return l.v(w.u("ContainerStyle(width=", ", height=", i2, i3, ", containerBackground="), this.containerBackground, ")");
    }
}
