package in.swiggy.android.tejas.im.featuredproducts;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends GridWidgetItem {
    private final CTA cta;

    @NotNull
    private final b header;

    @NotNull
    private final List<c> highlights;

    @NotNull
    private final List<IMProductWithAnalytics> items;
    private final String loaderText;

    @NotNull
    private final a styling;

    @NotNull
    private final String subText;

    @NotNull
    private final String text;

    public d(List list, b bVar, String str, String str2, a aVar, List list2, CTA cta, String str3) {
        list.getClass();
        bVar.getClass();
        str.getClass();
        str2.getClass();
        aVar.getClass();
        list2.getClass();
        this.items = list;
        this.header = bVar;
        this.text = str;
        this.subText = str2;
        this.styling = aVar;
        this.highlights = list2;
        this.cta = cta;
        this.loaderText = str3;
    }

    public final b a() {
        return this.header;
    }

    public final List b() {
        return this.highlights;
    }

    public final a c() {
        return this.styling;
    }

    public final String d() {
        return this.subText;
    }

    public final String e() {
        return this.text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.items, dVar.items) && Intrinsics.e(this.header, dVar.header) && Intrinsics.e(this.text, dVar.text) && Intrinsics.e(this.subText, dVar.subText) && Intrinsics.e(this.styling, dVar.styling) && Intrinsics.e(this.highlights, dVar.highlights) && Intrinsics.e(this.cta, dVar.cta) && Intrinsics.e(this.loaderText, dVar.loaderText);
    }

    public final List getItems() {
        return this.items;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public final int getItemsCount() {
        return this.items.size();
    }

    public final int hashCode() {
        int iD = l.d((this.styling.hashCode() + w.b(w.b((this.header.hashCode() + (this.items.hashCode() * 31)) * 31, 31, this.text), 31, this.subText)) * 31, 31, this.highlights);
        CTA cta = this.cta;
        int iHashCode = (iD + (cta == null ? 0 : cta.hashCode())) * 31;
        String str = this.loaderText;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        List<IMProductWithAnalytics> list = this.items;
        b bVar = this.header;
        String str = this.text;
        String str2 = this.subText;
        a aVar = this.styling;
        List<c> list2 = this.highlights;
        CTA cta = this.cta;
        String str3 = this.loaderText;
        StringBuilder sb = new StringBuilder("FeaturedProductsSection(items=");
        sb.append(list);
        sb.append(", header=");
        sb.append(bVar);
        sb.append(", text=");
        androidx.compose.ui.unit.a.z(sb, str, ", subText=", str2, ", styling=");
        sb.append(aVar);
        sb.append(", highlights=");
        sb.append(list2);
        sb.append(", cta=");
        sb.append(cta);
        sb.append(", loaderText=");
        sb.append(str3);
        sb.append(")");
        return sb.toString();
    }
}
