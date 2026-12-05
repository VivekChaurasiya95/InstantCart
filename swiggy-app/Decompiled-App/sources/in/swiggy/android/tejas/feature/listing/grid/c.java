package in.swiggy.android.tejas.feature.listing.grid;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private final int column;
    private final float heightFactorValue;

    @NotNull
    private final String heightType;

    @NotNull
    private final String id;

    @NotNull
    private final String reason;
    private final int row;
    private final float widthFactorValue;

    @NotNull
    private final String widthType;

    public c(String str, int i2, int i3, String str2, float f2, String str3, float f3, String str4) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.id = str;
        this.row = i2;
        this.column = i3;
        this.widthType = str2;
        this.widthFactorValue = f2;
        this.heightType = str3;
        this.heightFactorValue = f3;
        this.reason = str4;
    }

    public final int a() {
        return this.column;
    }

    public final float b() {
        return this.heightFactorValue;
    }

    public final String c() {
        return this.id;
    }

    public final int d() {
        return this.row;
    }

    public final float e() {
        return this.widthFactorValue;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.id, cVar.id) && this.row == cVar.row && this.column == cVar.column && Intrinsics.e(this.widthType, cVar.widthType) && Float.compare(this.widthFactorValue, cVar.widthFactorValue) == 0 && Intrinsics.e(this.heightType, cVar.heightType) && Float.compare(this.heightFactorValue, cVar.heightFactorValue) == 0 && Intrinsics.e(this.reason, cVar.reason);
    }

    public final int hashCode() {
        return this.reason.hashCode() + a1.c(this.heightFactorValue, w.b(a1.c(this.widthFactorValue, w.b(l.b(this.column, l.b(this.row, this.id.hashCode() * 31, 31), 31), 31, this.widthType), 31), 31, this.heightType), 31);
    }

    public final String toString() {
        String str = this.id;
        int i2 = this.row;
        int i3 = this.column;
        String str2 = this.widthType;
        float f2 = this.widthFactorValue;
        String str3 = this.heightType;
        float f3 = this.heightFactorValue;
        String str4 = this.reason;
        StringBuilder sbR = androidx.activity.a.r(i2, "WrongConfigData(id=", str, ", row=", ", column=");
        androidx.compose.ui.unit.a.x(sbR, i3, ", widthType=", str2, ", widthFactorValue=");
        sbR.append(f2);
        sbR.append(", heightType=");
        sbR.append(str3);
        sbR.append(", heightFactorValue=");
        sbR.append(f3);
        sbR.append(", reason=");
        sbR.append(str4);
        sbR.append(")");
        return sbR.toString();
    }
}
