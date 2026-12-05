package com.swiggy.discountgateway.reward.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.discountgateway.discountshared.v1.RewardBenefitType;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/discountgateway/reward/v1/Benefit;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/discountgateway/discountshared/v1/RewardBenefitType;", "reward_benefit_type", "", "coupon_code", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/discountgateway/discountshared/v1/RewardBenefitType;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/discountgateway/discountshared/v1/RewardBenefitType;", "getReward_benefit_type", "()Lcom/swiggy/discountgateway/discountshared/v1/RewardBenefitType;", "Ljava/lang/String;", "getCoupon_code", "()Ljava/lang/String;", "discountgateway_reward_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Benefit extends Message {

    @NotNull
    public static final ProtoAdapter<Benefit> ADAPTER = new c(FieldEncoding.LENGTH_DELIMITED, q.a(Benefit.class), "type.googleapis.com/com.swiggy.discountgateway.reward.v1.Benefit", Syntax.PROTO_3, null, "com/swiggy/discountgateway/reward/v1/reward_offer.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "couponCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String coupon_code;

    @WireField(adapter = "com.swiggy.discountgateway.discountshared.v1.RewardBenefitType#ADAPTER", jsonName = "rewardBenefitType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final RewardBenefitType reward_benefit_type;

    public /* synthetic */ Benefit(RewardBenefitType rewardBenefitType, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? RewardBenefitType.REWARD_BENEFIT_TYPE_INVALID.INSTANCE : rewardBenefitType, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static Benefit a(Benefit benefit, ByteString byteString) {
        RewardBenefitType rewardBenefitType = benefit.reward_benefit_type;
        String str = benefit.coupon_code;
        benefit.getClass();
        rewardBenefitType.getClass();
        str.getClass();
        byteString.getClass();
        return new Benefit(rewardBenefitType, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Benefit)) {
            return false;
        }
        Benefit benefit = (Benefit) obj;
        return Intrinsics.e(unknownFields(), benefit.unknownFields()) && Intrinsics.e(this.reward_benefit_type, benefit.reward_benefit_type) && Intrinsics.e(this.coupon_code, benefit.coupon_code);
    }

    @NotNull
    public final String getCoupon_code() {
        return this.coupon_code;
    }

    @NotNull
    public final RewardBenefitType getReward_benefit_type() {
        return this.reward_benefit_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.coupon_code.hashCode() + ((this.reward_benefit_type.hashCode() + (unknownFields().hashCode() * 37)) * 37);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("reward_benefit_type=" + this.reward_benefit_type);
        com.google.android.gms.internal.ads.a.v("coupon_code=", Internal.sanitize(this.coupon_code), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Benefit{", "}", null, 56);
    }

    public Benefit() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Benefit(@NotNull RewardBenefitType rewardBenefitType, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        rewardBenefitType.getClass();
        str.getClass();
        byteString.getClass();
        this.reward_benefit_type = rewardBenefitType;
        this.coupon_code = str;
    }
}
