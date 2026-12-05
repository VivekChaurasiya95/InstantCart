package in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollAnchorBehaviourType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/EntityInfoWithMastheadEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/EntityInfoWithMastheadData;", "Lin/swiggy/android/tejas/commons/listing/grid/model/IScrollAnchor;", "data", "scrollAnchorId", "", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/EntityInfoWithMastheadData;Ljava/lang/String;)V", "getData", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/EntityInfoWithMastheadData;", "getScrollAnchorId", "()Ljava/lang/String;", "setScrollAnchorId", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class EntityInfoWithMastheadEntity extends ListingCardEntity<EntityInfoWithMastheadData> implements IScrollAnchor {

    @NotNull
    private final EntityInfoWithMastheadData data;
    private String scrollAnchorId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntityInfoWithMastheadEntity(@NotNull EntityInfoWithMastheadData entityInfoWithMastheadData, String str) {
        super(null, null, false, null, 15, null);
        entityInfoWithMastheadData.getClass();
        this.data = entityInfoWithMastheadData;
        this.scrollAnchorId = str;
    }

    public static /* synthetic */ EntityInfoWithMastheadEntity copy$default(EntityInfoWithMastheadEntity entityInfoWithMastheadEntity, EntityInfoWithMastheadData entityInfoWithMastheadData, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            entityInfoWithMastheadData = entityInfoWithMastheadEntity.data;
        }
        if ((i2 & 2) != 0) {
            str = entityInfoWithMastheadEntity.scrollAnchorId;
        }
        return entityInfoWithMastheadEntity.copy(entityInfoWithMastheadData, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EntityInfoWithMastheadData getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScrollAnchorId() {
        return this.scrollAnchorId;
    }

    @NotNull
    public final EntityInfoWithMastheadEntity copy(@NotNull EntityInfoWithMastheadData data, String scrollAnchorId) {
        data.getClass();
        return new EntityInfoWithMastheadEntity(data, scrollAnchorId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntityInfoWithMastheadEntity)) {
            return false;
        }
        EntityInfoWithMastheadEntity entityInfoWithMastheadEntity = (EntityInfoWithMastheadEntity) other;
        return Intrinsics.e(this.data, entityInfoWithMastheadEntity.data) && Intrinsics.e(this.scrollAnchorId, entityInfoWithMastheadEntity.scrollAnchorId);
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public /* bridge */ Integer getAnchorItemCount() {
        return super.getAnchorItemCount();
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public /* bridge */ String getAnchorName() {
        return super.getAnchorName();
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public /* bridge */ ScrollAnchorBehaviourType getBehaviourType() {
        return super.getBehaviourType();
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public String getScrollAnchorId() {
        return this.scrollAnchorId;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public /* bridge */ boolean getScrollToAnchorPosition() {
        return super.getScrollToAnchorPosition();
    }

    public int hashCode() {
        int iHashCode = this.data.hashCode() * 31;
        String str = this.scrollAnchorId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public void setScrollAnchorId(String str) {
        this.scrollAnchorId = str;
    }

    @NotNull
    public String toString() {
        return "EntityInfoWithMastheadEntity(data=" + this.data + ", scrollAnchorId=" + this.scrollAnchorId + ")";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public EntityInfoWithMastheadData getData() {
        return this.data;
    }
}
