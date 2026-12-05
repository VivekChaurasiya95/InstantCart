package in.swiggy.android.tejas.feature.menu.nestedCategory.model;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final String categoryId;
    private final HeaderStyling headerStyling;
    private final Integer itemCount;
    private final String scrollIdentifier;
    private final boolean showInTabLayout;
    private final String subTitle;
    private final String title;

    public b(String str, Integer num, String str2, boolean z, HeaderStyling headerStyling, String str3, String str4) {
        this.title = str;
        this.itemCount = num;
        this.subTitle = str2;
        this.showInTabLayout = z;
        this.headerStyling = headerStyling;
        this.scrollIdentifier = str3;
        this.categoryId = str4;
    }

    public final HeaderStyling a() {
        return this.headerStyling;
    }

    public final Integer b() {
        return this.itemCount;
    }

    public final String c() {
        return this.scrollIdentifier;
    }

    public final boolean d() {
        return this.showInTabLayout;
    }

    public final String e() {
        return this.subTitle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.title, bVar.title) && Intrinsics.e(this.itemCount, bVar.itemCount) && Intrinsics.e(this.subTitle, bVar.subTitle) && this.showInTabLayout == bVar.showInTabLayout && Intrinsics.e(this.headerStyling, bVar.headerStyling) && Intrinsics.e(this.scrollIdentifier, bVar.scrollIdentifier) && Intrinsics.e(this.categoryId, bVar.categoryId);
    }

    public final String f() {
        return this.title;
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.itemCount;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.subTitle;
        int iC = w.c((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.showInTabLayout);
        HeaderStyling headerStyling = this.headerStyling;
        int iHashCode3 = (iC + (headerStyling == null ? 0 : headerStyling.hashCode())) * 31;
        String str3 = this.scrollIdentifier;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.categoryId;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.title;
        Integer num = this.itemCount;
        String str2 = this.subTitle;
        boolean z = this.showInTabLayout;
        HeaderStyling headerStyling = this.headerStyling;
        String str3 = this.scrollIdentifier;
        String str4 = this.categoryId;
        StringBuilder sbM = k.m("MenuNestedCategoryHeader(title=", str, ", itemCount=", ", subTitle=", num);
        androidx.compose.ui.unit.a.A(sbM, str2, ", showInTabLayout=", z, ", headerStyling=");
        sbM.append(headerStyling);
        sbM.append(", scrollIdentifier=");
        sbM.append(str3);
        sbM.append(", categoryId=");
        return l.v(sbM, str4, ")");
    }

    public b() {
        this(null, 0, null, false, null, null, null);
    }
}
