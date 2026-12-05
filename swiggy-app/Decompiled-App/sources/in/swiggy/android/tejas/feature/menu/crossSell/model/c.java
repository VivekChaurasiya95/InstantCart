package in.swiggy.android.tejas.feature.menu.crossSell.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final b crossSellPerItem;
    private final TextInfoV2 descriptionV2;
    private final Integer frequencyCapping;
    private final String imageUrl;
    private final int maxItem;
    private final int minItem;

    @NotNull
    private final String title;
    private final TextInfoV2 titleV2;

    public c(b bVar, int i2, int i3, String str, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, String str2, Integer num) {
        str.getClass();
        this.crossSellPerItem = bVar;
        this.minItem = i2;
        this.maxItem = i3;
        this.title = str;
        this.titleV2 = textInfoV2;
        this.descriptionV2 = textInfoV3;
        this.imageUrl = str2;
        this.frequencyCapping = num;
    }

    public static c a(c cVar, b bVar) {
        int i2 = cVar.minItem;
        int i3 = cVar.maxItem;
        String str = cVar.title;
        TextInfoV2 textInfoV2 = cVar.titleV2;
        TextInfoV2 textInfoV3 = cVar.descriptionV2;
        String str2 = cVar.imageUrl;
        Integer num = cVar.frequencyCapping;
        cVar.getClass();
        str.getClass();
        return new c(bVar, i2, i3, str, textInfoV2, textInfoV3, str2, num);
    }

    public final b b() {
        return this.crossSellPerItem;
    }

    public final TextInfoV2 c() {
        return this.descriptionV2;
    }

    public final Integer d() {
        return this.frequencyCapping;
    }

    public final String e() {
        return this.imageUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.crossSellPerItem, cVar.crossSellPerItem) && this.minItem == cVar.minItem && this.maxItem == cVar.maxItem && Intrinsics.e(this.title, cVar.title) && Intrinsics.e(this.titleV2, cVar.titleV2) && Intrinsics.e(this.descriptionV2, cVar.descriptionV2) && Intrinsics.e(this.imageUrl, cVar.imageUrl) && Intrinsics.e(this.frequencyCapping, cVar.frequencyCapping);
    }

    public final int f() {
        return this.maxItem;
    }

    public final int g() {
        return this.minItem;
    }

    public final String h() {
        return this.title;
    }

    public final int hashCode() {
        int iB = w.b(l.b(this.maxItem, l.b(this.minItem, this.crossSellPerItem.hashCode() * 31, 31), 31), 31, this.title);
        TextInfoV2 textInfoV2 = this.titleV2;
        int iHashCode = (iB + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        TextInfoV2 textInfoV3 = this.descriptionV2;
        int iHashCode2 = (iHashCode + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        String str = this.imageUrl;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.frequencyCapping;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final TextInfoV2 i() {
        return this.titleV2;
    }

    public final String toString() {
        b bVar = this.crossSellPerItem;
        int i2 = this.minItem;
        int i3 = this.maxItem;
        String str = this.title;
        TextInfoV2 textInfoV2 = this.titleV2;
        TextInfoV2 textInfoV3 = this.descriptionV2;
        String str2 = this.imageUrl;
        Integer num = this.frequencyCapping;
        StringBuilder sb = new StringBuilder("MenuCrossSellTable(crossSellPerItem=");
        sb.append(bVar);
        sb.append(", minItem=");
        sb.append(i2);
        sb.append(", maxItem=");
        androidx.compose.ui.unit.a.x(sb, i3, ", title=", str, ", titleV2=");
        sb.append(textInfoV2);
        sb.append(", descriptionV2=");
        sb.append(textInfoV3);
        sb.append(", imageUrl=");
        sb.append(str2);
        sb.append(", frequencyCapping=");
        sb.append(num);
        sb.append(")");
        return sb.toString();
    }

    public c() {
        this(0);
    }

    public /* synthetic */ c(int i2) {
        this(new b(0), 0, 0, "", null, null, "", 0);
    }
}
