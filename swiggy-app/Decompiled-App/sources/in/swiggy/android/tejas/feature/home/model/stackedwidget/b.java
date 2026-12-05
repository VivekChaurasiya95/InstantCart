package in.swiggy.android.tejas.feature.home.model.stackedwidget;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final String barColor;

    @NotNull
    private final CornerRadius cornerRadius;
    private final int height;
    private final int timer;

    @NotNull
    private final String trackColor;

    public b(int i2, int i3, String str, String str2, CornerRadius cornerRadius) {
        this.timer = i2;
        this.height = i3;
        this.barColor = str;
        this.trackColor = str2;
        this.cornerRadius = cornerRadius;
    }

    public final String a() {
        return this.barColor;
    }

    public final CornerRadius b() {
        return this.cornerRadius;
    }

    public final int c() {
        return this.height;
    }

    public final int d() {
        return this.timer;
    }

    public final String e() {
        return this.trackColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.timer == bVar.timer && this.height == bVar.height && Intrinsics.e(this.barColor, bVar.barColor) && Intrinsics.e(this.trackColor, bVar.trackColor) && Intrinsics.e(this.cornerRadius, bVar.cornerRadius);
    }

    public final int hashCode() {
        return this.cornerRadius.hashCode() + w.b(w.b(l.b(this.height, Integer.hashCode(this.timer) * 31, 31), 31, this.barColor), 31, this.trackColor);
    }

    public final String toString() {
        int i2 = this.timer;
        int i3 = this.height;
        String str = this.barColor;
        String str2 = this.trackColor;
        CornerRadius cornerRadius = this.cornerRadius;
        StringBuilder sbU = w.u("ProgressBarConfig(timer=", ", height=", i2, i3, ", barColor=");
        androidx.compose.ui.unit.a.z(sbU, str, ", trackColor=", str2, ", cornerRadius=");
        sbU.append(cornerRadius);
        sbU.append(")");
        return sbU.toString();
    }
}
