package in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002*)B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B+\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0006\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J$\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0016J\u001a\u0010 \u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\"\u0012\u0004\b$\u0010%\u001a\u0004\b#\u0010\u0016R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010&\u0012\u0004\b(\u0010%\u001a\u0004\b'\u0010\u0018¨\u0006+"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/RewardsWidget;", "", "", "redeemableRewards", "", "rewardsRedeemed", "<init>", "(IZ)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IIZLkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/RewardsWidget;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()I", "component2", "()Z", "copy", "(IZ)Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/RewardsWidget;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getRedeemableRewards", "getRedeemableRewards$annotations", "()V", "Z", "getRewardsRedeemed", "getRewardsRedeemed$annotations", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class RewardsWidget {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final int redeemableRewards;
    private final boolean rewardsRedeemed;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/RewardsWidget$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/RewardsWidget;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return RewardsWidget$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ RewardsWidget(int i2, int i3, boolean z, u1 u1Var) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, RewardsWidget$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.redeemableRewards = i3;
        this.rewardsRedeemed = z;
    }

    public static /* synthetic */ RewardsWidget copy$default(RewardsWidget rewardsWidget, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = rewardsWidget.redeemableRewards;
        }
        if ((i3 & 2) != 0) {
            z = rewardsWidget.rewardsRedeemed;
        }
        return rewardsWidget.copy(i2, z);
    }

    public static /* synthetic */ void getRedeemableRewards$annotations() {
    }

    public static /* synthetic */ void getRewardsRedeemed$annotations() {
    }

    public static final /* synthetic */ void write$Self$swiggylynx(RewardsWidget self, b output, SerialDescriptor serialDesc) {
        output.u(0, self.redeemableRewards, serialDesc);
        output.y(serialDesc, 1, self.rewardsRedeemed);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRedeemableRewards() {
        return this.redeemableRewards;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getRewardsRedeemed() {
        return this.rewardsRedeemed;
    }

    @NotNull
    public final RewardsWidget copy(int redeemableRewards, boolean rewardsRedeemed) {
        return new RewardsWidget(redeemableRewards, rewardsRedeemed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardsWidget)) {
            return false;
        }
        RewardsWidget rewardsWidget = (RewardsWidget) other;
        return this.redeemableRewards == rewardsWidget.redeemableRewards && this.rewardsRedeemed == rewardsWidget.rewardsRedeemed;
    }

    public final int getRedeemableRewards() {
        return this.redeemableRewards;
    }

    public final boolean getRewardsRedeemed() {
        return this.rewardsRedeemed;
    }

    public int hashCode() {
        return Boolean.hashCode(this.rewardsRedeemed) + (Integer.hashCode(this.redeemableRewards) * 31);
    }

    @NotNull
    public String toString() {
        return "RewardsWidget(redeemableRewards=" + this.redeemableRewards + ", rewardsRedeemed=" + this.rewardsRedeemed + ")";
    }

    public RewardsWidget(int i2, boolean z) {
        this.redeemableRewards = i2;
        this.rewardsRedeemed = z;
    }
}
