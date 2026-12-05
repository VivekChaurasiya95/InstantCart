package in.swiggy.android.tejas.im.userPrefrence;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/im/userPrefrence/UserWishlistEntity;", "Lin/swiggy/android/tejas/im/userPrefrence/UserPreferenceEntity;", "entityType", "", "userListEntity", "Lin/swiggy/android/tejas/im/userPrefrence/UserListEntity;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/im/userPrefrence/UserListEntity;)V", "getEntityType", "()Ljava/lang/String;", "getUserListEntity", "()Lin/swiggy/android/tejas/im/userPrefrence/UserListEntity;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class UserWishlistEntity extends UserPreferenceEntity {

    @SerializedName("entity_type")
    @NotNull
    private final String entityType;

    @SerializedName("user_list_entity")
    @NotNull
    private final UserListEntity userListEntity;

    public UserWishlistEntity(@NotNull String str, @NotNull UserListEntity userListEntity) {
        str.getClass();
        userListEntity.getClass();
        this.entityType = str;
        this.userListEntity = userListEntity;
    }

    public static /* synthetic */ UserWishlistEntity copy$default(UserWishlistEntity userWishlistEntity, String str, UserListEntity userListEntity, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = userWishlistEntity.entityType;
        }
        if ((i2 & 2) != 0) {
            userListEntity = userWishlistEntity.userListEntity;
        }
        return userWishlistEntity.copy(str, userListEntity);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEntityType() {
        return this.entityType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UserListEntity getUserListEntity() {
        return this.userListEntity;
    }

    @NotNull
    public final UserWishlistEntity copy(@NotNull String entityType, @NotNull UserListEntity userListEntity) {
        entityType.getClass();
        userListEntity.getClass();
        return new UserWishlistEntity(entityType, userListEntity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserWishlistEntity)) {
            return false;
        }
        UserWishlistEntity userWishlistEntity = (UserWishlistEntity) other;
        return Intrinsics.e(this.entityType, userWishlistEntity.entityType) && Intrinsics.e(this.userListEntity, userWishlistEntity.userListEntity);
    }

    @NotNull
    public final String getEntityType() {
        return this.entityType;
    }

    @NotNull
    public final UserListEntity getUserListEntity() {
        return this.userListEntity;
    }

    public int hashCode() {
        return this.userListEntity.hashCode() + (this.entityType.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "UserWishlistEntity(entityType=" + this.entityType + ", userListEntity=" + this.userListEntity + ")";
    }
}
