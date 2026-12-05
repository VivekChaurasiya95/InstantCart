package in.swiggy.android.tejas.feature.restaurant.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class s {

    @NotNull
    private final String backgroundColor;
    private final List<r> savingsBreakUpList;

    public s(String str, ArrayList arrayList) {
        str.getClass();
        this.backgroundColor = str;
        this.savingsBreakUpList = arrayList;
    }

    public final String a() {
        return this.backgroundColor;
    }

    public final List b() {
        return this.savingsBreakUpList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.e(this.backgroundColor, sVar.backgroundColor) && Intrinsics.e(this.savingsBreakUpList, sVar.savingsBreakUpList);
    }

    public final int hashCode() {
        int iHashCode = this.backgroundColor.hashCode() * 31;
        List<r> list = this.savingsBreakUpList;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        return androidx.activity.a.j("SuperSavingsBreakUpWidget(backgroundColor=", this.backgroundColor, ", savingsBreakUpList=", this.savingsBreakUpList, ")");
    }
}
