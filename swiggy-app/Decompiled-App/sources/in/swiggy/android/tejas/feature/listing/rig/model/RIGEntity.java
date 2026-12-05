package in.swiggy.android.tejas.feature.listing.rig.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/rig/model/RIGEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/feature/listing/rig/model/RIGItem;", "Ljava/io/Serializable;", "data", "Lin/swiggy/android/tejas/feature/listing/rig/model/RIGItem;", "a", "()Lin/swiggy/android/tejas/feature/listing/rig/model/RIGItem;", "", "widgetId", "Ljava/lang/String;", "getWidgetId", "()Ljava/lang/String;", "", "isPartOfRdgCollection", "Z", "b", "()Z", "c", "(Z)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RIGEntity extends ListingCardEntity<RIGItem> implements Serializable {

    @NotNull
    private final RIGItem data;
    private boolean isPartOfRdgCollection;

    @NotNull
    private final String widgetId;

    public RIGEntity(RIGItem rIGItem) {
        super(null, null, rIGItem.getIsMenuVisitable(), null, 11, null);
        this.data = rIGItem;
        this.widgetId = "null";
        this.isPartOfRdgCollection = false;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final RIGItem getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsPartOfRdgCollection() {
        return this.isPartOfRdgCollection;
    }

    public final void c() {
        this.isPartOfRdgCollection = true;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final RIGItem getData() {
        return this.data;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }
}
