package in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel;

import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final List<b> list;

    @NotNull
    private final WidgetMargin margin;
    private final boolean showShimmerLoader;

    public c(ArrayList arrayList, WidgetMargin widgetMargin, boolean z) {
        this.list = arrayList;
        this.margin = widgetMargin;
        this.showShimmerLoader = z;
    }

    public final List a() {
        return this.list;
    }

    public final WidgetMargin b() {
        return this.margin;
    }

    public final boolean c() {
        return this.showShimmerLoader;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.list, cVar.list) && Intrinsics.e(this.margin, cVar.margin) && this.showShimmerLoader == cVar.showShimmerLoader;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.showShimmerLoader) + ((this.margin.hashCode() + (this.list.hashCode() * 31)) * 31);
    }

    public final String toString() {
        List<b> list = this.list;
        WidgetMargin widgetMargin = this.margin;
        boolean z = this.showShimmerLoader;
        StringBuilder sb = new StringBuilder("BackgroundLayoutInfo(list=");
        sb.append(list);
        sb.append(", margin=");
        sb.append(widgetMargin);
        sb.append(", showShimmerLoader=");
        return w.q(sb, z, ")");
    }
}
