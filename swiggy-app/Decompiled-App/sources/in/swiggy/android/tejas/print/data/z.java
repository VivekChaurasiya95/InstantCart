package in.swiggy.android.tejas.print.data;

import com.swiggy.assure.v1.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class z extends t {

    @NotNull
    private final String defaultIconId;
    private final boolean isSelected;

    @NotNull
    private final String selectedColor;

    @NotNull
    private final String selectedIconId;

    @NotNull
    private final String selectionGroupId;

    @NotNull
    private final String subTitle;

    @NotNull
    private final String title;

    @NotNull
    private final String value;

    public z(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z) {
        androidx.compose.ui.unit.a.w(str2, str3, str4, str5, str6);
        str7.getClass();
        this.selectionGroupId = str;
        this.value = str2;
        this.title = str3;
        this.subTitle = str4;
        this.selectedColor = str5;
        this.defaultIconId = str6;
        this.selectedIconId = str7;
        this.isSelected = z;
    }

    public final String a() {
        return this.defaultIconId;
    }

    public final String b() {
        return this.selectedColor;
    }

    public final String c() {
        return this.selectedIconId;
    }

    public final String d() {
        return this.selectionGroupId;
    }

    public final String e() {
        return this.subTitle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Intrinsics.e(this.selectionGroupId, zVar.selectionGroupId) && Intrinsics.e(this.value, zVar.value) && Intrinsics.e(this.title, zVar.title) && Intrinsics.e(this.subTitle, zVar.subTitle) && Intrinsics.e(this.selectedColor, zVar.selectedColor) && Intrinsics.e(this.defaultIconId, zVar.defaultIconId) && Intrinsics.e(this.selectedIconId, zVar.selectedIconId) && this.isSelected == zVar.isSelected;
    }

    public final String f() {
        return this.title;
    }

    public final String g() {
        return this.value;
    }

    public final boolean h() {
        return this.isSelected;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isSelected) + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(this.selectionGroupId.hashCode() * 31, 31, this.value), 31, this.title), 31, this.subTitle), 31, this.selectedColor), 31, this.defaultIconId), 31, this.selectedIconId);
    }

    public final String toString() {
        String str = this.selectionGroupId;
        String str2 = this.value;
        String str3 = this.title;
        String str4 = this.subTitle;
        String str5 = this.selectedColor;
        String str6 = this.defaultIconId;
        String str7 = this.selectedIconId;
        boolean z = this.isSelected;
        StringBuilder sbW = defpackage.w.w("SelectorOptionData(selectionGroupId=", str, ", value=", str2, ", title=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", subTitle=", str4, ", selectedColor=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", defaultIconId=", str6, ", selectedIconId=");
        return x0.n(sbW, str7, ", isSelected=", z, ")");
    }
}
