package in.swiggy.android.tejas.commons.feature.dineout.offers.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DealNoteEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DealNoteInfo;", "data", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DealNoteInfo;)V", "getData", "()Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DealNoteInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DealNoteEntity extends ListingCardEntity<DealNoteInfo> {

    @NotNull
    private final DealNoteInfo data;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DealNoteEntity(@NotNull DealNoteInfo dealNoteInfo) {
        super(null, null, false, null, 15, null);
        dealNoteInfo.getClass();
        this.data = dealNoteInfo;
    }

    public static /* synthetic */ DealNoteEntity copy$default(DealNoteEntity dealNoteEntity, DealNoteInfo dealNoteInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dealNoteInfo = dealNoteEntity.data;
        }
        return dealNoteEntity.copy(dealNoteInfo);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DealNoteInfo getData() {
        return this.data;
    }

    @NotNull
    public final DealNoteEntity copy(@NotNull DealNoteInfo data) {
        data.getClass();
        return new DealNoteEntity(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DealNoteEntity) && Intrinsics.e(this.data, ((DealNoteEntity) other).data);
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "DealNoteEntity(data=" + this.data + ")";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public DealNoteInfo getData() {
        return this.data;
    }
}
