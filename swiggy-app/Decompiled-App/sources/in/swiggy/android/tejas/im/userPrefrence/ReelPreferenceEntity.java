package in.swiggy.android.tejas.im.userPrefrence;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/im/userPrefrence/ReelPreferenceEntity;", "Lin/swiggy/android/tejas/im/userPrefrence/UserPreferenceEntity;", "entityType", "", "reelEntity", "Lin/swiggy/android/tejas/im/userPrefrence/ReelEntity;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/im/userPrefrence/ReelEntity;)V", "getEntityType", "()Ljava/lang/String;", "getReelEntity", "()Lin/swiggy/android/tejas/im/userPrefrence/ReelEntity;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ReelPreferenceEntity extends UserPreferenceEntity {

    @SerializedName("entity_type")
    @NotNull
    private final String entityType;

    @SerializedName("reel_entity")
    @NotNull
    private final ReelEntity reelEntity;

    public ReelPreferenceEntity(@NotNull String str, @NotNull ReelEntity reelEntity) {
        str.getClass();
        reelEntity.getClass();
        this.entityType = str;
        this.reelEntity = reelEntity;
    }

    public static /* synthetic */ ReelPreferenceEntity copy$default(ReelPreferenceEntity reelPreferenceEntity, String str, ReelEntity reelEntity, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = reelPreferenceEntity.entityType;
        }
        if ((i2 & 2) != 0) {
            reelEntity = reelPreferenceEntity.reelEntity;
        }
        return reelPreferenceEntity.copy(str, reelEntity);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEntityType() {
        return this.entityType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ReelEntity getReelEntity() {
        return this.reelEntity;
    }

    @NotNull
    public final ReelPreferenceEntity copy(@NotNull String entityType, @NotNull ReelEntity reelEntity) {
        entityType.getClass();
        reelEntity.getClass();
        return new ReelPreferenceEntity(entityType, reelEntity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReelPreferenceEntity)) {
            return false;
        }
        ReelPreferenceEntity reelPreferenceEntity = (ReelPreferenceEntity) other;
        return Intrinsics.e(this.entityType, reelPreferenceEntity.entityType) && Intrinsics.e(this.reelEntity, reelPreferenceEntity.reelEntity);
    }

    @NotNull
    public final String getEntityType() {
        return this.entityType;
    }

    @NotNull
    public final ReelEntity getReelEntity() {
        return this.reelEntity;
    }

    public int hashCode() {
        return this.reelEntity.hashCode() + (this.entityType.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "ReelPreferenceEntity(entityType=" + this.entityType + ", reelEntity=" + this.reelEntity + ")";
    }
}
