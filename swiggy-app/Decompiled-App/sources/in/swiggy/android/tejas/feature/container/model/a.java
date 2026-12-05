package in.swiggy.android.tejas.feature.container.model;

import in.swiggy.android.tejas.commons.container.model.ContainerData;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends ListingCardEntity {

    @NotNull
    private final ContainerData data;

    public a(ContainerData containerData) {
        super(null, null, false, null, 15, null);
        this.data = containerData;
    }

    public final ContainerData a() {
        return this.data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.data, ((a) obj).data);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final int hashCode() {
        return this.data.hashCode();
    }

    public final String toString() {
        return "ContainerEntity(data=" + this.data + ")";
    }
}
