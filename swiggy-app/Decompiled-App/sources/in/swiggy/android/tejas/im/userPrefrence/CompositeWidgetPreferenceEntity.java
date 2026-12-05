package in.swiggy.android.tejas.im.userPrefrence;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/im/userPrefrence/CompositeWidgetPreferenceEntity;", "Lin/swiggy/android/tejas/im/userPrefrence/UserPreferenceEntity;", "entityType", "", "campaignEntity", "Lin/swiggy/android/tejas/im/userPrefrence/CampaignEntity;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/im/userPrefrence/CampaignEntity;)V", "getEntityType", "()Ljava/lang/String;", "getCampaignEntity", "()Lin/swiggy/android/tejas/im/userPrefrence/CampaignEntity;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CompositeWidgetPreferenceEntity extends UserPreferenceEntity {

    @SerializedName("campaign_entity")
    @NotNull
    private final CampaignEntity campaignEntity;

    @SerializedName("entity_type")
    @NotNull
    private final String entityType;

    public CompositeWidgetPreferenceEntity(@NotNull String str, @NotNull CampaignEntity campaignEntity) {
        str.getClass();
        campaignEntity.getClass();
        this.entityType = str;
        this.campaignEntity = campaignEntity;
    }

    public static /* synthetic */ CompositeWidgetPreferenceEntity copy$default(CompositeWidgetPreferenceEntity compositeWidgetPreferenceEntity, String str, CampaignEntity campaignEntity, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = compositeWidgetPreferenceEntity.entityType;
        }
        if ((i2 & 2) != 0) {
            campaignEntity = compositeWidgetPreferenceEntity.campaignEntity;
        }
        return compositeWidgetPreferenceEntity.copy(str, campaignEntity);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEntityType() {
        return this.entityType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CampaignEntity getCampaignEntity() {
        return this.campaignEntity;
    }

    @NotNull
    public final CompositeWidgetPreferenceEntity copy(@NotNull String entityType, @NotNull CampaignEntity campaignEntity) {
        entityType.getClass();
        campaignEntity.getClass();
        return new CompositeWidgetPreferenceEntity(entityType, campaignEntity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompositeWidgetPreferenceEntity)) {
            return false;
        }
        CompositeWidgetPreferenceEntity compositeWidgetPreferenceEntity = (CompositeWidgetPreferenceEntity) other;
        return Intrinsics.e(this.entityType, compositeWidgetPreferenceEntity.entityType) && Intrinsics.e(this.campaignEntity, compositeWidgetPreferenceEntity.campaignEntity);
    }

    @NotNull
    public final CampaignEntity getCampaignEntity() {
        return this.campaignEntity;
    }

    @NotNull
    public final String getEntityType() {
        return this.entityType;
    }

    public int hashCode() {
        return this.campaignEntity.hashCode() + (this.entityType.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "CompositeWidgetPreferenceEntity(entityType=" + this.entityType + ", campaignEntity=" + this.campaignEntity + ")";
    }
}
