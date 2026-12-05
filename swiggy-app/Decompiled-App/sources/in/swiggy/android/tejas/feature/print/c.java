package in.swiggy.android.tejas.feature.print;

import defpackage.w;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private int copies;

    @NotNull
    private String orientation;

    @NotNull
    private ArrayList<Integer> pageNumbers;
    private boolean printBothSides;

    @NotNull
    private String printColor;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ c(int i2, int i3, String str, String str2, boolean z) {
        String str3 = str2;
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 4) != 0 ? "" : str, (i3 & 8) != 0 ? "" : str3, new ArrayList(), (i3 & 16) != 0 ? false : z);
    }

    public static c a(c cVar, int i2, String str, String str2, boolean z, int i3) {
        if ((i3 & 1) != 0) {
            i2 = cVar.copies;
        }
        int i4 = i2;
        ArrayList<Integer> arrayList = cVar.pageNumbers;
        if ((i3 & 4) != 0) {
            str = cVar.orientation;
        }
        String str3 = str;
        if ((i3 & 8) != 0) {
            str2 = cVar.printColor;
        }
        String str4 = str2;
        if ((i3 & 16) != 0) {
            z = cVar.printBothSides;
        }
        arrayList.getClass();
        str3.getClass();
        str4.getClass();
        return new c(i4, str3, str4, arrayList, z);
    }

    public final int b() {
        return this.copies;
    }

    public final String c() {
        return this.orientation;
    }

    public final boolean d() {
        return this.printBothSides;
    }

    public final String e() {
        return this.printColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.copies == cVar.copies && Intrinsics.e(this.pageNumbers, cVar.pageNumbers) && Intrinsics.e(this.orientation, cVar.orientation) && Intrinsics.e(this.printColor, cVar.printColor) && this.printBothSides == cVar.printBothSides;
    }

    public final void f(int i2) {
        this.copies = i2;
    }

    public final void g(String str) {
        str.getClass();
        this.orientation = str;
    }

    public final void h(boolean z) {
        this.printBothSides = z;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.printBothSides) + w.b(w.b((this.pageNumbers.hashCode() + (Integer.hashCode(this.copies) * 31)) * 31, 31, this.orientation), 31, this.printColor);
    }

    public final void i(String str) {
        str.getClass();
        this.printColor = str;
    }

    public final String toString() {
        int i2 = this.copies;
        ArrayList<Integer> arrayList = this.pageNumbers;
        String str = this.orientation;
        String str2 = this.printColor;
        boolean z = this.printBothSides;
        StringBuilder sb = new StringBuilder("PageConfiguration(copies=");
        sb.append(i2);
        sb.append(", pageNumbers=");
        sb.append(arrayList);
        sb.append(", orientation=");
        androidx.compose.ui.unit.a.z(sb, str, ", printColor=", str2, ", printBothSides=");
        return w.q(sb, z, ")");
    }

    public c(int i2, String str, String str2, ArrayList arrayList, boolean z) {
        str.getClass();
        str2.getClass();
        this.copies = i2;
        this.pageNumbers = arrayList;
        this.orientation = str;
        this.printColor = str2;
        this.printBothSides = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c() {
        int i2 = 0;
        this(i2, 31, (String) null, (String) null, false);
    }
}
