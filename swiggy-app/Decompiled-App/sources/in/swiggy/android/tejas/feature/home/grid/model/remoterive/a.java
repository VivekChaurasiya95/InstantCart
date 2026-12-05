package in.swiggy.android.tejas.feature.home.grid.model.remoterive;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends ListingCardEntity {

    @NotNull
    private final b data;

    @NotNull
    private final String widgetId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, String str) {
        super(bVar.getAnalytics(), null, false, null, 14, null);
        str.getClass();
        this.data = bVar;
        this.widgetId = str;
    }

    public final b a() {
        return this.data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.data, aVar.data) && Intrinsics.e(this.widgetId, aVar.widgetId);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final int hashCode() {
        return this.widgetId.hashCode() + (this.data.hashCode() * 31);
    }

    public final String toString() {
        return "RemoteRiveEntity(data=" + this.data + ", widgetId=" + this.widgetId + ")";
    }
}
