package in.swiggy.android.tejas.feature.home.model.stackedwidget;

import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g {
    private final a ctaDetail;

    @NotNull
    private final GridWidgetItem gridWidgetItem;
    private final GridHeaderData header;
    private final boolean isDineoutContainer;
    private final boolean isGiftingContainer;
    private final boolean isInstamartContainer;

    @NotNull
    private final GridLayout layout;
    private Relevance relevance;

    @NotNull
    private final String tabId;

    public g(String str, GridWidgetItem gridWidgetItem, GridLayout gridLayout, boolean z, boolean z2, a aVar, Relevance relevance, boolean z3, GridHeaderData gridHeaderData) {
        str.getClass();
        this.tabId = str;
        this.gridWidgetItem = gridWidgetItem;
        this.layout = gridLayout;
        this.isInstamartContainer = z;
        this.isDineoutContainer = z2;
        this.ctaDetail = aVar;
        this.relevance = relevance;
        this.isGiftingContainer = z3;
        this.header = gridHeaderData;
    }

    public static g a(g gVar, String str, GridWidgetItem gridWidgetItem, GridLayout gridLayout, int i2) {
        if ((i2 & 1) != 0) {
            str = gVar.tabId;
        }
        String str2 = str;
        if ((i2 & 4) != 0) {
            gridLayout = gVar.layout;
        }
        GridLayout gridLayout2 = gridLayout;
        boolean z = gVar.isInstamartContainer;
        boolean z2 = gVar.isDineoutContainer;
        a aVar = (i2 & 32) != 0 ? gVar.ctaDetail : null;
        Relevance relevance = (i2 & 64) != 0 ? gVar.relevance : null;
        boolean z3 = gVar.isGiftingContainer;
        GridHeaderData gridHeaderData = (i2 & 256) != 0 ? gVar.header : null;
        str2.getClass();
        gridWidgetItem.getClass();
        gridLayout2.getClass();
        return new g(str2, gridWidgetItem, gridLayout2, z, z2, aVar, relevance, z3, gridHeaderData);
    }

    public final a b() {
        return this.ctaDetail;
    }

    public final GridWidgetItem c() {
        return this.gridWidgetItem;
    }

    public final GridHeaderData d() {
        return this.header;
    }

    public final GridLayout e() {
        return this.layout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.tabId, gVar.tabId) && Intrinsics.e(this.gridWidgetItem, gVar.gridWidgetItem) && Intrinsics.e(this.layout, gVar.layout) && this.isInstamartContainer == gVar.isInstamartContainer && this.isDineoutContainer == gVar.isDineoutContainer && Intrinsics.e(this.ctaDetail, gVar.ctaDetail) && Intrinsics.e(this.relevance, gVar.relevance) && this.isGiftingContainer == gVar.isGiftingContainer && Intrinsics.e(this.header, gVar.header);
    }

    public final Relevance f() {
        return this.relevance;
    }

    public final String g() {
        return this.tabId;
    }

    public final boolean h() {
        return this.isDineoutContainer;
    }

    public final int hashCode() {
        int iC = w.c(w.c((this.layout.hashCode() + ((this.gridWidgetItem.hashCode() + (this.tabId.hashCode() * 31)) * 31)) * 31, 31, this.isInstamartContainer), 31, this.isDineoutContainer);
        a aVar = this.ctaDetail;
        int iHashCode = (iC + (aVar == null ? 0 : aVar.hashCode())) * 31;
        Relevance relevance = this.relevance;
        int iC2 = w.c((iHashCode + (relevance == null ? 0 : relevance.hashCode())) * 31, 31, this.isGiftingContainer);
        GridHeaderData gridHeaderData = this.header;
        return iC2 + (gridHeaderData != null ? gridHeaderData.hashCode() : 0);
    }

    public final boolean i() {
        return this.isGiftingContainer;
    }

    public final boolean j() {
        return this.isInstamartContainer;
    }

    public final String toString() {
        return "StackedWidgetTabContainer(tabId=" + this.tabId + ", gridWidgetItem=" + this.gridWidgetItem + ", layout=" + this.layout + ", isInstamartContainer=" + this.isInstamartContainer + ", isDineoutContainer=" + this.isDineoutContainer + ", ctaDetail=" + this.ctaDetail + ", relevance=" + this.relevance + ", isGiftingContainer=" + this.isGiftingContainer + ", header=" + this.header + ")";
    }
}
