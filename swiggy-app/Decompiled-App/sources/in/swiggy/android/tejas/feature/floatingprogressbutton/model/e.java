package in.swiggy.android.tejas.feature.floatingprogressbutton.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e {
    private final String strokeDefaultColor;
    private final String strokeProgressColor;
    private final int strokeWidth;

    public e(String str, String str2, int i2) {
        this.strokeDefaultColor = str;
        this.strokeProgressColor = str2;
        this.strokeWidth = i2;
    }

    public final String a() {
        return this.strokeDefaultColor;
    }

    public final String b() {
        return this.strokeProgressColor;
    }

    public final int c() {
        return this.strokeWidth;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.strokeDefaultColor, eVar.strokeDefaultColor) && Intrinsics.e(this.strokeProgressColor, eVar.strokeProgressColor) && this.strokeWidth == eVar.strokeWidth;
    }

    public final int hashCode() {
        String str = this.strokeDefaultColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.strokeProgressColor;
        return Integer.hashCode(this.strokeWidth) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.strokeDefaultColor;
        String str2 = this.strokeProgressColor;
        return l.r(w.w("StrokeConfig(strokeDefaultColor=", str, ", strokeProgressColor=", str2, ", strokeWidth="), this.strokeWidth, ")");
    }
}
