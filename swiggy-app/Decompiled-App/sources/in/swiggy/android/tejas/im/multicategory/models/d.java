package in.swiggy.android.tejas.im.multicategory.models;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    private final AnimationType animationType;
    private final c background;
    private final in.swiggy.android.tejas.commons.gradient.b borderGradient;
    private final List<a> entities;
    private final String imageId;
    private final ItemStyle itemStyle;
    private final String subtitle;
    private final String title;

    @NotNull
    private final String uniqueItemId;

    @NotNull
    private final ViewType viewType;

    public d(String str, String str2, List list, c cVar, in.swiggy.android.tejas.commons.gradient.b bVar, String str3, ViewType viewType, ItemStyle itemStyle, AnimationType animationType, int i2) {
        str = (i2 & 1) != 0 ? null : str;
        str2 = (i2 & 2) != 0 ? null : str2;
        list = (i2 & 4) != 0 ? null : list;
        cVar = (i2 & 8) != 0 ? null : cVar;
        bVar = (i2 & 16) != 0 ? null : bVar;
        str3 = (i2 & 32) != 0 ? null : str3;
        viewType = (i2 & 64) != 0 ? ViewType.INVALID : viewType;
        itemStyle = (i2 & 128) != 0 ? null : itemStyle;
        animationType = (i2 & 256) != 0 ? AnimationType.INVALID : animationType;
        String string = UUID.randomUUID().toString();
        string.getClass();
        viewType.getClass();
        animationType.getClass();
        this.title = str;
        this.subtitle = str2;
        this.entities = list;
        this.background = cVar;
        this.borderGradient = bVar;
        this.imageId = str3;
        this.viewType = viewType;
        this.itemStyle = itemStyle;
        this.animationType = animationType;
        this.uniqueItemId = string;
    }

    public final AnimationType a() {
        return this.animationType;
    }

    public final c b() {
        return this.background;
    }

    public final in.swiggy.android.tejas.commons.gradient.b c() {
        return this.borderGradient;
    }

    public final List d() {
        return this.entities;
    }

    public final String e() {
        return this.imageId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.title, dVar.title) && Intrinsics.e(this.subtitle, dVar.subtitle) && Intrinsics.e(this.entities, dVar.entities) && Intrinsics.e(this.background, dVar.background) && Intrinsics.e(this.borderGradient, dVar.borderGradient) && Intrinsics.e(this.imageId, dVar.imageId) && this.viewType == dVar.viewType && Intrinsics.e(this.itemStyle, dVar.itemStyle) && this.animationType == dVar.animationType && Intrinsics.e(this.uniqueItemId, dVar.uniqueItemId);
    }

    public final ItemStyle f() {
        return this.itemStyle;
    }

    public final String g() {
        return this.subtitle;
    }

    public final String h() {
        return this.title;
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<a> list = this.entities;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        c cVar = this.background;
        int iHashCode4 = (iHashCode3 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        in.swiggy.android.tejas.commons.gradient.b bVar = this.borderGradient;
        int iHashCode5 = (iHashCode4 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        String str3 = this.imageId;
        int iHashCode6 = (this.viewType.hashCode() + ((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
        ItemStyle itemStyle = this.itemStyle;
        int iHashCode7 = itemStyle != null ? itemStyle.hashCode() : 0;
        return this.uniqueItemId.hashCode() + ((this.animationType.hashCode() + ((iHashCode6 + iHashCode7) * 31)) * 31);
    }

    public final ViewType i() {
        return this.viewType;
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        List<a> list = this.entities;
        c cVar = this.background;
        in.swiggy.android.tejas.commons.gradient.b bVar = this.borderGradient;
        String str3 = this.imageId;
        ViewType viewType = this.viewType;
        ItemStyle itemStyle = this.itemStyle;
        AnimationType animationType = this.animationType;
        String str4 = this.uniqueItemId;
        StringBuilder sbW = w.w("MultiCategoryProduct(title=", str, ", subtitle=", str2, ", entities=");
        sbW.append(list);
        sbW.append(", background=");
        sbW.append(cVar);
        sbW.append(", borderGradient=");
        sbW.append(bVar);
        sbW.append(", imageId=");
        sbW.append(str3);
        sbW.append(", viewType=");
        sbW.append(viewType);
        sbW.append(", itemStyle=");
        sbW.append(itemStyle);
        sbW.append(", animationType=");
        sbW.append(animationType);
        sbW.append(", uniqueItemId=");
        sbW.append(str4);
        sbW.append(")");
        return sbW.toString();
    }

    public d() {
        this(null, null, null, null, null, null, null, null, null, 1023);
    }
}
