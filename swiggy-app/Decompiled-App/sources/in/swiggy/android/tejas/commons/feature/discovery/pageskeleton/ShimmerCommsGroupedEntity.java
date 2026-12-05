package in.swiggy.android.tejas.commons.feature.discovery.pageskeleton;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/ShimmerCommsGroupedEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "", "Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/a;", "data", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/ShimmerCommsGroupedEntity;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getData", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ShimmerCommsGroupedEntity extends ListingCardEntity<List<? extends a>> {

    @NotNull
    private final List<a> data;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShimmerCommsGroupedEntity(@NotNull List<a> list) {
        super(null, null, false, null, 15, null);
        list.getClass();
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShimmerCommsGroupedEntity copy$default(ShimmerCommsGroupedEntity shimmerCommsGroupedEntity, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = shimmerCommsGroupedEntity.data;
        }
        return shimmerCommsGroupedEntity.copy(list);
    }

    @NotNull
    public final List<a> component1() {
        return this.data;
    }

    @NotNull
    public final ShimmerCommsGroupedEntity copy(@NotNull List<a> data) {
        data.getClass();
        return new ShimmerCommsGroupedEntity(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ShimmerCommsGroupedEntity) && Intrinsics.e(this.data, ((ShimmerCommsGroupedEntity) other).data);
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return androidx.activity.a.k("ShimmerCommsGroupedEntity(data=", ")", this.data);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public List<? extends a> getData() {
        return this.data;
    }
}
