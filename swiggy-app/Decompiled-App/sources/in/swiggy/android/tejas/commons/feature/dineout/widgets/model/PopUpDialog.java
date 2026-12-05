package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/PopUpDialog;", "", "header", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridHeaderData;", "cta", "", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/model/GridHeaderData;Ljava/util/List;)V", "getHeader", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridHeaderData;", "getCta", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PopUpDialog {
    private final List<CTA> cta;
    private final GridHeaderData header;

    public /* synthetic */ PopUpDialog(GridHeaderData gridHeaderData, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : gridHeaderData, (i2 & 2) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PopUpDialog copy$default(PopUpDialog popUpDialog, GridHeaderData gridHeaderData, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            gridHeaderData = popUpDialog.header;
        }
        if ((i2 & 2) != 0) {
            list = popUpDialog.cta;
        }
        return popUpDialog.copy(gridHeaderData, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GridHeaderData getHeader() {
        return this.header;
    }

    public final List<CTA> component2() {
        return this.cta;
    }

    @NotNull
    public final PopUpDialog copy(GridHeaderData header, List<CTA> cta) {
        return new PopUpDialog(header, cta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PopUpDialog)) {
            return false;
        }
        PopUpDialog popUpDialog = (PopUpDialog) other;
        return Intrinsics.e(this.header, popUpDialog.header) && Intrinsics.e(this.cta, popUpDialog.cta);
    }

    public final List<CTA> getCta() {
        return this.cta;
    }

    public final GridHeaderData getHeader() {
        return this.header;
    }

    public int hashCode() {
        GridHeaderData gridHeaderData = this.header;
        int iHashCode = (gridHeaderData == null ? 0 : gridHeaderData.hashCode()) * 31;
        List<CTA> list = this.cta;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PopUpDialog(header=" + this.header + ", cta=" + this.cta + ")";
    }

    public PopUpDialog(GridHeaderData gridHeaderData, List<CTA> list) {
        this.header = gridHeaderData;
        this.cta = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PopUpDialog() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
