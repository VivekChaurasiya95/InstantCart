package in.swiggy.android.swiggylynx.plugin.dash.instamart;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dash/instamart/StoreInfo;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class StoreInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65210a;
    public final Double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Double f65211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f65212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BulkCartConstraints f65213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f65214f;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dash/instamart/StoreInfo$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dash/instamart/StoreInfo;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return StoreInfo$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ StoreInfo(int i2, int i3, Double d2, Double d3, Integer num, BulkCartConstraints bulkCartConstraints, String str) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, StoreInfo$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65210a = i3;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = d2;
        }
        if ((i2 & 4) == 0) {
            this.f65211c = null;
        } else {
            this.f65211c = d3;
        }
        if ((i2 & 8) == 0) {
            this.f65212d = null;
        } else {
            this.f65212d = num;
        }
        if ((i2 & 16) == 0) {
            this.f65213e = null;
        } else {
            this.f65213e = bulkCartConstraints;
        }
        if ((i2 & 32) == 0) {
            this.f65214f = null;
        } else {
            this.f65214f = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreInfo)) {
            return false;
        }
        StoreInfo storeInfo = (StoreInfo) obj;
        return this.f65210a == storeInfo.f65210a && Intrinsics.e(this.b, storeInfo.b) && Intrinsics.e(this.f65211c, storeInfo.f65211c) && Intrinsics.e(this.f65212d, storeInfo.f65212d) && Intrinsics.e(this.f65213e, storeInfo.f65213e) && Intrinsics.e(this.f65214f, storeInfo.f65214f);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f65210a) * 31;
        Double d2 = this.b;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.f65211c;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Integer num = this.f65212d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        BulkCartConstraints bulkCartConstraints = this.f65213e;
        int iHashCode5 = (iHashCode4 + (bulkCartConstraints == null ? 0 : bulkCartConstraints.hashCode())) * 31;
        String str = this.f65214f;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "StoreInfo(storeId=" + this.f65210a + ", maxAllowedCartVolumeInCc=" + this.b + ", maxAllowedCartWeightInGrams=" + this.f65211c + ", maxAllowedItemsInCart=" + this.f65212d + ", bulkCartConstraints=" + this.f65213e + ", storeType=" + this.f65214f + ")";
    }
}
