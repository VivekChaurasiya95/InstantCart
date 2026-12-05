package in.swiggy.android.tejas.im.userPrefrence;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/im/userPrefrence/ReelEntity;", "", "reelIds", "", "", "<init>", "(Ljava/util/List;)V", "getReelIds", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ReelEntity {

    @SerializedName("reel_ids")
    @NotNull
    private final List<String> reelIds;

    public ReelEntity(@NotNull List<String> list) {
        list.getClass();
        this.reelIds = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReelEntity copy$default(ReelEntity reelEntity, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = reelEntity.reelIds;
        }
        return reelEntity.copy(list);
    }

    @NotNull
    public final List<String> component1() {
        return this.reelIds;
    }

    @NotNull
    public final ReelEntity copy(@NotNull List<String> reelIds) {
        reelIds.getClass();
        return new ReelEntity(reelIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ReelEntity) && Intrinsics.e(this.reelIds, ((ReelEntity) other).reelIds);
    }

    @NotNull
    public final List<String> getReelIds() {
        return this.reelIds;
    }

    public int hashCode() {
        return this.reelIds.hashCode();
    }

    @NotNull
    public String toString() {
        return androidx.activity.a.k("ReelEntity(reelIds=", ")", this.reelIds);
    }
}
