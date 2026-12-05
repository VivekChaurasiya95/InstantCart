package in.swiggy.android.tejas.feature.restaurant.model;

import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k {

    @NotNull
    private final String bgColor;

    @NotNull
    private final ArrayList<l> categoryBenefitTrackerList;

    @NotNull
    private final List<String> notes;

    @NotNull
    private final String notesBgColor;

    public k(String str, String str2, ArrayList arrayList, List list) {
        str.getClass();
        list.getClass();
        str2.getClass();
        this.categoryBenefitTrackerList = arrayList;
        this.bgColor = str;
        this.notes = list;
        this.notesBgColor = str2;
    }

    public final String a() {
        return this.bgColor;
    }

    public final ArrayList b() {
        return this.categoryBenefitTrackerList;
    }

    public final List c() {
        return this.notes;
    }

    public final String d() {
        return this.notesBgColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.categoryBenefitTrackerList, kVar.categoryBenefitTrackerList) && Intrinsics.e(this.bgColor, kVar.bgColor) && Intrinsics.e(this.notes, kVar.notes) && Intrinsics.e(this.notesBgColor, kVar.notesBgColor);
    }

    public final int hashCode() {
        return this.notesBgColor.hashCode() + androidx.camera.camera2.internal.l.d(w.b(this.categoryBenefitTrackerList.hashCode() * 31, 31, this.bgColor), 31, this.notes);
    }

    public final String toString() {
        return "SuperBenefitTrackerWidget(categoryBenefitTrackerList=" + this.categoryBenefitTrackerList + ", bgColor=" + this.bgColor + ", notes=" + this.notes + ", notesBgColor=" + this.notesBgColor + ")";
    }
}
