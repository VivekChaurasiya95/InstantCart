package in.swiggy.android.tejas.im.featuredproducts;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final FeaturedProductsHighlightType highlightType;

    @NotNull
    private final String icon;
    private final String labelTextColor;

    @NotNull
    private final List<String> labels;

    @NotNull
    private final String title;
    private final String titleColor;

    public c(String str, String str2, List list, String str3, String str4, FeaturedProductsHighlightType featuredProductsHighlightType) {
        str.getClass();
        str2.getClass();
        list.getClass();
        featuredProductsHighlightType.getClass();
        this.title = str;
        this.icon = str2;
        this.labels = list;
        this.titleColor = str3;
        this.labelTextColor = str4;
        this.highlightType = featuredProductsHighlightType;
    }

    public final FeaturedProductsHighlightType a() {
        return this.highlightType;
    }

    public final String b() {
        return this.icon;
    }

    public final String c() {
        return this.labelTextColor;
    }

    public final List d() {
        return this.labels;
    }

    public final String e() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.title, cVar.title) && Intrinsics.e(this.icon, cVar.icon) && Intrinsics.e(this.labels, cVar.labels) && Intrinsics.e(this.titleColor, cVar.titleColor) && Intrinsics.e(this.labelTextColor, cVar.labelTextColor) && this.highlightType == cVar.highlightType;
    }

    public final String f() {
        return this.titleColor;
    }

    public final int hashCode() {
        int iD = l.d(w.b(this.title.hashCode() * 31, 31, this.icon), 31, this.labels);
        String str = this.titleColor;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.labelTextColor;
        return this.highlightType.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.icon;
        List<String> list = this.labels;
        String str3 = this.titleColor;
        String str4 = this.labelTextColor;
        FeaturedProductsHighlightType featuredProductsHighlightType = this.highlightType;
        StringBuilder sbW = w.w("FeaturedProductsHighlight(title=", str, ", icon=", str2, ", labels=");
        androidx.activity.a.B(sbW, list, ", titleColor=", str3, ", labelTextColor=");
        sbW.append(str4);
        sbW.append(", highlightType=");
        sbW.append(featuredProductsHighlightType);
        sbW.append(")");
        return sbW.toString();
    }
}
