package in.swiggy.android.tejas.feature.menu.vegfilter.model;

import androidx.appcompat.widget.a1;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    @NotNull
    private final List<e> descriptionList;
    private final String iconImage;
    private final String type;

    public f(String str, String str2, ArrayList arrayList) {
        this.type = str;
        this.iconImage = str2;
        this.descriptionList = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.type, fVar.type) && Intrinsics.e(this.iconImage, fVar.iconImage) && Intrinsics.e(this.descriptionList, fVar.descriptionList);
    }

    public final int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.iconImage;
        return this.descriptionList.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.type;
        String str2 = this.iconImage;
        return a1.m(w.w("RestaurantAttributes(type=", str, ", iconImage=", str2, ", descriptionList="), this.descriptionList, ")");
    }
}
