package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BookingDataEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BookingData;", "data", "headerEntity", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridHeaderData;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BookingData;Lin/swiggy/android/tejas/commons/listing/grid/model/GridHeaderData;)V", "getData", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BookingData;", "getHeaderEntity", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridHeaderData;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class BookingDataEntity extends ListingCardEntity<BookingData> {

    @NotNull
    private final BookingData data;
    private final GridHeaderData headerEntity;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookingDataEntity(@NotNull BookingData bookingData, GridHeaderData gridHeaderData) {
        super(null, null, false, null, 15, null);
        bookingData.getClass();
        this.data = bookingData;
        this.headerEntity = gridHeaderData;
    }

    public static /* synthetic */ BookingDataEntity copy$default(BookingDataEntity bookingDataEntity, BookingData bookingData, GridHeaderData gridHeaderData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bookingData = bookingDataEntity.data;
        }
        if ((i2 & 2) != 0) {
            gridHeaderData = bookingDataEntity.headerEntity;
        }
        return bookingDataEntity.copy(bookingData, gridHeaderData);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BookingData getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GridHeaderData getHeaderEntity() {
        return this.headerEntity;
    }

    @NotNull
    public final BookingDataEntity copy(@NotNull BookingData data, GridHeaderData headerEntity) {
        data.getClass();
        return new BookingDataEntity(data, headerEntity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingDataEntity)) {
            return false;
        }
        BookingDataEntity bookingDataEntity = (BookingDataEntity) other;
        return Intrinsics.e(this.data, bookingDataEntity.data) && Intrinsics.e(this.headerEntity, bookingDataEntity.headerEntity);
    }

    public final GridHeaderData getHeaderEntity() {
        return this.headerEntity;
    }

    public int hashCode() {
        int iHashCode = this.data.hashCode() * 31;
        GridHeaderData gridHeaderData = this.headerEntity;
        return iHashCode + (gridHeaderData == null ? 0 : gridHeaderData.hashCode());
    }

    @NotNull
    public String toString() {
        return "BookingDataEntity(data=" + this.data + ", headerEntity=" + this.headerEntity + ")";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public BookingData getData() {
        return this.data;
    }

    public /* synthetic */ BookingDataEntity(BookingData bookingData, GridHeaderData gridHeaderData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bookingData, (i2 & 2) != 0 ? null : gridHeaderData);
    }
}
