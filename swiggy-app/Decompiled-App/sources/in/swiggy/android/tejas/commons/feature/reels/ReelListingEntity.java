package in.swiggy.android.tejas.commons.feature.reels;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/reels/ReelListingEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/commons/feature/reels/d;", "data", "<init>", "(Lin/swiggy/android/tejas/commons/feature/reels/d;)V", "Lin/swiggy/android/tejas/commons/feature/reels/d;", "getData", "()Lin/swiggy/android/tejas/commons/feature/reels/d;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ReelListingEntity extends ListingCardEntity<d> {

    @NotNull
    private final d data;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReelListingEntity(@NotNull d dVar) {
        super(null, null, false, null, 15, null);
        dVar.getClass();
        this.data = dVar;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public d getData() {
        return this.data;
    }
}
