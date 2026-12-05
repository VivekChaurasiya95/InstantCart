package in.swiggy.android.tejas.feature.scratchcards.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b(0);

    @NotNull
    private final String couponCode;
    private final int rewardBenefitType;

    public /* synthetic */ c(int i2, int i3, String str) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, a.INSTANCE.getDescriptor());
            throw null;
        }
        this.rewardBenefitType = i3;
        this.couponCode = str;
    }

    public static final /* synthetic */ void a(c cVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.u(0, cVar.rewardBenefitType, serialDescriptor);
        bVar.z(serialDescriptor, 1, cVar.couponCode);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.rewardBenefitType == cVar.rewardBenefitType && Intrinsics.e(this.couponCode, cVar.couponCode);
    }

    public final int hashCode() {
        return this.couponCode.hashCode() + (Integer.hashCode(this.rewardBenefitType) * 31);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.k(this.rewardBenefitType, "Benefit(rewardBenefitType=", ", couponCode=", this.couponCode, ")");
    }

    public c(int i2, String str) {
        this.rewardBenefitType = i2;
        this.couponCode = str;
    }
}
