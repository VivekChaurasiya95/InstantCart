package in.swiggy.android.tejas.feature.menu.filter.model;

import defpackage.w;
import in.swiggy.android.tejas.feature.menu.vegfilter.model.d;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final String description;
    private final boolean disableCrossSellOnSelection;

    @NotNull
    private final String filterId;

    @NotNull
    private final MenuFilterType filterType;
    private final boolean isSelected;
    private final String selectedImage;
    private final String title;
    private final d tooltip;
    private final String unselectedImage;

    public a(MenuFilterType menuFilterType, d dVar, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2) {
        menuFilterType.getClass();
        this.title = str;
        this.description = str2;
        this.isSelected = z;
        this.selectedImage = str3;
        this.unselectedImage = str4;
        this.tooltip = dVar;
        this.filterId = str5;
        this.filterType = menuFilterType;
        this.disableCrossSellOnSelection = z2;
    }

    public static a a(a aVar, boolean z, String str, int i2) {
        String str2 = aVar.title;
        String str3 = aVar.description;
        String str4 = aVar.selectedImage;
        String str5 = aVar.unselectedImage;
        d dVar = aVar.tooltip;
        if ((i2 & 64) != 0) {
            str = aVar.filterId;
        }
        String str6 = str;
        MenuFilterType menuFilterType = aVar.filterType;
        boolean z2 = aVar.disableCrossSellOnSelection;
        aVar.getClass();
        str6.getClass();
        menuFilterType.getClass();
        return new a(menuFilterType, dVar, str2, str3, str4, str5, str6, z, z2);
    }

    public final String b() {
        return this.description;
    }

    public final boolean c() {
        return this.disableCrossSellOnSelection;
    }

    public final String d() {
        return this.filterId;
    }

    public final MenuFilterType e() {
        return this.filterType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.title, aVar.title) && Intrinsics.e(this.description, aVar.description) && this.isSelected == aVar.isSelected && Intrinsics.e(this.selectedImage, aVar.selectedImage) && Intrinsics.e(this.unselectedImage, aVar.unselectedImage) && Intrinsics.e(this.tooltip, aVar.tooltip) && Intrinsics.e(this.filterId, aVar.filterId) && this.filterType == aVar.filterType && this.disableCrossSellOnSelection == aVar.disableCrossSellOnSelection;
    }

    public final String f() {
        return this.selectedImage;
    }

    public final String g() {
        return this.title;
    }

    public final d h() {
        return this.tooltip;
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.description;
        int iC = w.c((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.isSelected);
        String str3 = this.selectedImage;
        int iHashCode2 = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.unselectedImage;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        d dVar = this.tooltip;
        return Boolean.hashCode(this.disableCrossSellOnSelection) + ((this.filterType.hashCode() + w.b((iHashCode3 + (dVar != null ? dVar.hashCode() : 0)) * 31, 31, this.filterId)) * 31);
    }

    public final String i() {
        return this.unselectedImage;
    }

    public final boolean j() {
        return this.isSelected;
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.description;
        boolean z = this.isSelected;
        String str3 = this.selectedImage;
        String str4 = this.unselectedImage;
        d dVar = this.tooltip;
        String str5 = this.filterId;
        MenuFilterType menuFilterType = this.filterType;
        boolean z2 = this.disableCrossSellOnSelection;
        StringBuilder sbW = w.w("MenuFilterChipV2(title=", str, ", description=", str2, ", isSelected=");
        androidx.compose.ui.unit.a.B(sbW, z, ", selectedImage=", str3, ", unselectedImage=");
        sbW.append(str4);
        sbW.append(", tooltip=");
        sbW.append(dVar);
        sbW.append(", filterId=");
        sbW.append(str5);
        sbW.append(", filterType=");
        sbW.append(menuFilterType);
        sbW.append(", disableCrossSellOnSelection=");
        return w.q(sbW, z2, ")");
    }
}
