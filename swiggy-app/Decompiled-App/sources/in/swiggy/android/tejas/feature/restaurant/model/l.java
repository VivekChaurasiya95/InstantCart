package in.swiggy.android.tejas.feature.restaurant.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class l {

    @NotNull
    private final String benefitName;

    @NotNull
    private final String categoryName;
    private final int remainingBenefitCount;
    private final int totalBenefitCount;

    @NotNull
    private final String trackerColor;

    @NotNull
    private final String trackerEndColor;

    @NotNull
    private final String trackerStartColor;

    public l(int i2, int i3, String str, String str2, String str3, String str4, String str5) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        this.categoryName = str;
        this.benefitName = str2;
        this.totalBenefitCount = i2;
        this.remainingBenefitCount = i3;
        this.trackerStartColor = str3;
        this.trackerEndColor = str4;
        this.trackerColor = str5;
    }

    public final String a() {
        return this.benefitName;
    }

    public final String b() {
        return this.categoryName;
    }

    public final int c() {
        return this.remainingBenefitCount;
    }

    public final int d() {
        return this.totalBenefitCount;
    }

    public final String e() {
        return this.trackerEndColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.categoryName, lVar.categoryName) && Intrinsics.e(this.benefitName, lVar.benefitName) && this.totalBenefitCount == lVar.totalBenefitCount && this.remainingBenefitCount == lVar.remainingBenefitCount && Intrinsics.e(this.trackerStartColor, lVar.trackerStartColor) && Intrinsics.e(this.trackerEndColor, lVar.trackerEndColor) && Intrinsics.e(this.trackerColor, lVar.trackerColor);
    }

    public final String f() {
        return this.trackerStartColor;
    }

    public final int hashCode() {
        return this.trackerColor.hashCode() + w.b(w.b(androidx.camera.camera2.internal.l.b(this.remainingBenefitCount, androidx.camera.camera2.internal.l.b(this.totalBenefitCount, w.b(this.categoryName.hashCode() * 31, 31, this.benefitName), 31), 31), 31, this.trackerStartColor), 31, this.trackerEndColor);
    }

    public final String toString() {
        String str = this.categoryName;
        String str2 = this.benefitName;
        int i2 = this.totalBenefitCount;
        int i3 = this.remainingBenefitCount;
        String str3 = this.trackerStartColor;
        String str4 = this.trackerEndColor;
        String str5 = this.trackerColor;
        StringBuilder sbW = w.w("SuperCategoryBenefitTracker(categoryName=", str, ", benefitName=", str2, ", totalBenefitCount=");
        androidx.camera.camera2.internal.l.B(i2, i3, ", remainingBenefitCount=", ", trackerStartColor=", sbW);
        androidx.compose.ui.unit.a.z(sbW, str3, ", trackerEndColor=", str4, ", trackerColor=");
        return androidx.camera.camera2.internal.l.v(sbW, str5, ")");
    }
}
