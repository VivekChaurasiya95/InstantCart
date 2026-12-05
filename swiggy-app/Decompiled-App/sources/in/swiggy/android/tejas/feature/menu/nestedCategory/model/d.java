package in.swiggy.android.tejas.feature.menu.nestedCategory.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.CategoryStyle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {
    private final boolean allItemInStock;
    private final CategoryStyle categoryStyle;
    private final boolean collapse;
    private final c header;

    @NotNull
    private List<? extends ListingCardEntity<?>> itemCategory;
    private final int visibleItemCount;

    public d(c cVar, List list, boolean z, CategoryStyle categoryStyle, int i2, boolean z2) {
        this.header = cVar;
        this.itemCategory = list;
        this.allItemInStock = z;
        this.categoryStyle = categoryStyle;
        this.visibleItemCount = i2;
        this.collapse = z2;
    }

    public static d a(d dVar, ArrayList arrayList) {
        c cVar = dVar.header;
        boolean z = dVar.allItemInStock;
        CategoryStyle categoryStyle = dVar.categoryStyle;
        int i2 = dVar.visibleItemCount;
        boolean z2 = dVar.collapse;
        dVar.getClass();
        return new d(cVar, arrayList, z, categoryStyle, i2, z2);
    }

    public final boolean b() {
        return this.allItemInStock;
    }

    public final CategoryStyle c() {
        return this.categoryStyle;
    }

    public final boolean d() {
        return this.collapse;
    }

    public final c e() {
        return this.header;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.header, dVar.header) && Intrinsics.e(this.itemCategory, dVar.itemCategory) && this.allItemInStock == dVar.allItemInStock && Intrinsics.e(this.categoryStyle, dVar.categoryStyle) && this.visibleItemCount == dVar.visibleItemCount && this.collapse == dVar.collapse;
    }

    public final List f() {
        return this.itemCategory;
    }

    public final int g() {
        return this.visibleItemCount;
    }

    public final int hashCode() {
        c cVar = this.header;
        int iC = w.c(l.d((cVar == null ? 0 : cVar.hashCode()) * 31, 31, this.itemCategory), 31, this.allItemInStock);
        CategoryStyle categoryStyle = this.categoryStyle;
        return Boolean.hashCode(this.collapse) + l.b(this.visibleItemCount, (iC + (categoryStyle != null ? categoryStyle.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        return "MenuNestedCategoryItem(header=" + this.header + ", itemCategory=" + this.itemCategory + ", allItemInStock=" + this.allItemInStock + ", categoryStyle=" + this.categoryStyle + ", visibleItemCount=" + this.visibleItemCount + ", collapse=" + this.collapse + ")";
    }
}
