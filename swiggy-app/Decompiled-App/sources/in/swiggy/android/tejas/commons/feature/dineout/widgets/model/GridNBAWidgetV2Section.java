package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\tHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GridNBAWidgetV2Section;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridWidgetItem;", "data", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAWidgetV2Data;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAWidgetV2Data;)V", "getData", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAWidgetV2Data;", "getItemsCount", "", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridNBAWidgetV2Section extends GridWidgetItem {

    @NotNull
    private final NBAWidgetV2Data data;

    public GridNBAWidgetV2Section(@NotNull NBAWidgetV2Data nBAWidgetV2Data) {
        nBAWidgetV2Data.getClass();
        this.data = nBAWidgetV2Data;
    }

    public static /* synthetic */ GridNBAWidgetV2Section copy$default(GridNBAWidgetV2Section gridNBAWidgetV2Section, NBAWidgetV2Data nBAWidgetV2Data, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            nBAWidgetV2Data = gridNBAWidgetV2Section.data;
        }
        return gridNBAWidgetV2Section.copy(nBAWidgetV2Data);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NBAWidgetV2Data getData() {
        return this.data;
    }

    @NotNull
    public final GridNBAWidgetV2Section copy(@NotNull NBAWidgetV2Data data) {
        data.getClass();
        return new GridNBAWidgetV2Section(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GridNBAWidgetV2Section) && Intrinsics.e(this.data, ((GridNBAWidgetV2Section) other).data);
    }

    @NotNull
    public final NBAWidgetV2Data getData() {
        return this.data;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public int getItemsCount() {
        return this.data.getInfo().size();
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "GridNBAWidgetV2Section(data=" + this.data + ")";
    }
}
