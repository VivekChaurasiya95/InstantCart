package in.swiggy.android.tejas.print.data;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class v extends ListingCardEntity {

    @NotNull
    private final u data;

    public v(u uVar) {
        super(null, null, false, null, 15, null);
        this.data = uVar;
    }

    public final u a() {
        return this.data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && Intrinsics.e(this.data, ((v) obj).data);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final int hashCode() {
        return this.data.hashCode();
    }

    public final String toString() {
        return "PrintPreviewCardEntity(data=" + this.data + ")";
    }
}
