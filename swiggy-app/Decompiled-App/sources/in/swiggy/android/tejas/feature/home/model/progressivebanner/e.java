package in.swiggy.android.tejas.feature.home.model.progressivebanner;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends ListingCardEntity {

    @NotNull
    private final f data;

    public e(f fVar) {
        super(null, null, false, null, 15, null);
        this.data = fVar;
    }

    public final f a() {
        return this.data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.data, ((e) obj).data);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final int hashCode() {
        return this.data.hashCode();
    }

    public final String toString() {
        return "ProgressiveBannerEntryPointEntity(data=" + this.data + ")";
    }
}
