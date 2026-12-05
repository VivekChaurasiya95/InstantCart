package in.swiggy.android.tejas.feature.scratchcards.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class z {
    private final y reward;
    private final String rewardSerializedJson;

    public z(y yVar, String str) {
        this.reward = yVar;
        this.rewardSerializedJson = str;
    }

    public final y a() {
        return this.reward;
    }

    public final String b() {
        return this.rewardSerializedJson;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Intrinsics.e(this.reward, zVar.reward) && Intrinsics.e(this.rewardSerializedJson, zVar.rewardSerializedJson);
    }

    public final int hashCode() {
        y yVar = this.reward;
        int iHashCode = (yVar == null ? 0 : yVar.hashCode()) * 31;
        String str = this.rewardSerializedJson;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "RewardOfferResponse(reward=" + this.reward + ", rewardSerializedJson=" + this.rewardSerializedJson + ")";
    }
}
