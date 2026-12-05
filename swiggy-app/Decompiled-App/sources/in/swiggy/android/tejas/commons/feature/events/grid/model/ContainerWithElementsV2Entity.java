package in.swiggy.android.tejas.commons.feature.events.grid.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/events/grid/model/ContainerWithElementsV2Entity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/commons/feature/events/grid/model/ContainerWithElementsV2;", "data", "<init>", "(Lin/swiggy/android/tejas/commons/feature/events/grid/model/ContainerWithElementsV2;)V", "getData", "()Lin/swiggy/android/tejas/commons/feature/events/grid/model/ContainerWithElementsV2;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ContainerWithElementsV2Entity extends ListingCardEntity<ContainerWithElementsV2> {
    private final ContainerWithElementsV2 data;

    public ContainerWithElementsV2Entity(ContainerWithElementsV2 containerWithElementsV2) {
        super(null, null, false, null, 15, null);
        this.data = containerWithElementsV2;
    }

    public static /* synthetic */ ContainerWithElementsV2Entity copy$default(ContainerWithElementsV2Entity containerWithElementsV2Entity, ContainerWithElementsV2 containerWithElementsV2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            containerWithElementsV2 = containerWithElementsV2Entity.data;
        }
        return containerWithElementsV2Entity.copy(containerWithElementsV2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ContainerWithElementsV2 getData() {
        return this.data;
    }

    @NotNull
    public final ContainerWithElementsV2Entity copy(ContainerWithElementsV2 data) {
        return new ContainerWithElementsV2Entity(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ContainerWithElementsV2Entity) && Intrinsics.e(this.data, ((ContainerWithElementsV2Entity) other).data);
    }

    public int hashCode() {
        ContainerWithElementsV2 containerWithElementsV2 = this.data;
        if (containerWithElementsV2 == null) {
            return 0;
        }
        return containerWithElementsV2.hashCode();
    }

    @NotNull
    public String toString() {
        return "ContainerWithElementsV2Entity(data=" + this.data + ")";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public ContainerWithElementsV2 getData() {
        return this.data;
    }
}
