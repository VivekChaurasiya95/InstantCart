package in.swiggy.android.tejas.commons.listing.grid.model;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/CompositeCardSection;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridWidgetItem;", "info", "", "Lin/swiggy/android/tejas/commons/listing/grid/model/CompositeMediaCardItem;", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "<init>", "(Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;)V", "getInfo", "()Ljava/util/List;", "getStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "getItemsCount", "", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CompositeCardSection extends GridWidgetItem {

    @NotNull
    private final List<CompositeMediaCardItem> info;
    private final ItemStyle style;

    public CompositeCardSection(@NotNull List<CompositeMediaCardItem> list, ItemStyle itemStyle) {
        list.getClass();
        this.info = list;
        this.style = itemStyle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CompositeCardSection copy$default(CompositeCardSection compositeCardSection, List list, ItemStyle itemStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = compositeCardSection.info;
        }
        if ((i2 & 2) != 0) {
            itemStyle = compositeCardSection.style;
        }
        return compositeCardSection.copy(list, itemStyle);
    }

    @NotNull
    public final List<CompositeMediaCardItem> component1() {
        return this.info;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ItemStyle getStyle() {
        return this.style;
    }

    @NotNull
    public final CompositeCardSection copy(@NotNull List<CompositeMediaCardItem> info, ItemStyle style) {
        info.getClass();
        return new CompositeCardSection(info, style);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompositeCardSection)) {
            return false;
        }
        CompositeCardSection compositeCardSection = (CompositeCardSection) other;
        return Intrinsics.e(this.info, compositeCardSection.info) && Intrinsics.e(this.style, compositeCardSection.style);
    }

    @NotNull
    public final List<CompositeMediaCardItem> getInfo() {
        return this.info;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public int getItemsCount() {
        return this.info.size();
    }

    public final ItemStyle getStyle() {
        return this.style;
    }

    public int hashCode() {
        int iHashCode = this.info.hashCode() * 31;
        ItemStyle itemStyle = this.style;
        return iHashCode + (itemStyle == null ? 0 : itemStyle.hashCode());
    }

    @NotNull
    public String toString() {
        return "CompositeCardSection(info=" + this.info + ", style=" + this.style + ")";
    }
}
