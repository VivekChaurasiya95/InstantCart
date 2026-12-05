package in.swiggy.android.tejas.commons.feature.home;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/PaginationErrorEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/commons/feature/home/a;", "data", "<init>", "(Lin/swiggy/android/tejas/commons/feature/home/a;)V", "component1", "()Lin/swiggy/android/tejas/commons/feature/home/a;", "copy", "(Lin/swiggy/android/tejas/commons/feature/home/a;)Lin/swiggy/android/tejas/commons/feature/home/PaginationErrorEntity;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/tejas/commons/feature/home/a;", "getData", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PaginationErrorEntity extends ListingCardEntity<a> {

    @NotNull
    private final a data;

    public PaginationErrorEntity(@NotNull a aVar) {
        throw null;
    }

    public static /* synthetic */ PaginationErrorEntity copy$default(PaginationErrorEntity paginationErrorEntity, a aVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            paginationErrorEntity.getClass();
            aVar = null;
        }
        return paginationErrorEntity.copy(aVar);
    }

    @NotNull
    public final a component1() {
        return null;
    }

    @NotNull
    public final PaginationErrorEntity copy(@NotNull a data) {
        throw null;
    }

    public boolean equals(Object other) {
        return this == other || (other instanceof PaginationErrorEntity);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public /* bridge */ /* synthetic */ a getData() {
        getData();
        return null;
    }

    public int hashCode() {
        throw null;
    }

    @NotNull
    public String toString() {
        return "PaginationErrorEntity(data=null)";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public a getData() {
        return null;
    }
}
