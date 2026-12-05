package com.swiggy.discountgateway.reward.v1;

import com.google.rpc.Status;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB!\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/discountgateway/reward/v1/UnlockRewardOffersResponse;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/discountgateway/reward/v1/UnlockRewardOffersResponse$UnlockRewardOfferResponse;", "responses", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lokio/ByteString;)V", "Ljava/util/List;", "getResponses", "()Ljava/util/List;", "UnlockRewardOfferResponse", "discountgateway_reward_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class UnlockRewardOffersResponse extends Message {

    @NotNull
    public static final ProtoAdapter<UnlockRewardOffersResponse> ADAPTER = new g(FieldEncoding.LENGTH_DELIMITED, q.a(UnlockRewardOffersResponse.class), "type.googleapis.com/com.swiggy.discountgateway.reward.v1.UnlockRewardOffersResponse", Syntax.PROTO_3, null, "com/swiggy/discountgateway/reward/v1/reward_offer_api.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.discountgateway.reward.v1.UnlockRewardOffersResponse$UnlockRewardOfferResponse#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<UnlockRewardOfferResponse> responses;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnlockRewardOffersResponse(@NotNull List<UnlockRewardOfferResponse> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        list.getClass();
        byteString.getClass();
        this.responses = Internal.immutableCopyOf("responses", list);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UnlockRewardOffersResponse)) {
            return false;
        }
        UnlockRewardOffersResponse unlockRewardOffersResponse = (UnlockRewardOffersResponse) obj;
        return Intrinsics.e(unknownFields(), unlockRewardOffersResponse.unknownFields()) && Intrinsics.e(this.responses, unlockRewardOffersResponse.responses);
    }

    @NotNull
    public final List<UnlockRewardOfferResponse> getResponses() {
        return this.responses;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.responses.hashCode() + (unknownFields().hashCode() * 37);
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
        if (!this.responses.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("responses=", arrayList, this.responses);
        }
        return CollectionsKt.b0(arrayList, ", ", "UnlockRewardOffersResponse{", "}", null, 56);
    }

    public UnlockRewardOffersResponse() {
        this(null, null, 3, null);
    }

    public UnlockRewardOffersResponse(List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/discountgateway/reward/v1/UnlockRewardOffersResponse$UnlockRewardOfferResponse;", "Lcom/squareup/wire/Message;", "", "", "reward_offer_id", "Lcom/swiggy/discountgateway/reward/v1/RewardOffer;", "reward_offer", "Lcom/google/rpc/Status;", "status", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/discountgateway/reward/v1/RewardOffer;Lcom/google/rpc/Status;Lokio/ByteString;)V", "Ljava/lang/String;", "getReward_offer_id", "()Ljava/lang/String;", "Lcom/swiggy/discountgateway/reward/v1/RewardOffer;", "getReward_offer", "()Lcom/swiggy/discountgateway/reward/v1/RewardOffer;", "Lcom/google/rpc/Status;", "getStatus", "()Lcom/google/rpc/Status;", "discountgateway_reward_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class UnlockRewardOfferResponse extends Message {

        @NotNull
        public static final ProtoAdapter<UnlockRewardOfferResponse> ADAPTER = new h(FieldEncoding.LENGTH_DELIMITED, q.a(UnlockRewardOfferResponse.class), "type.googleapis.com/com.swiggy.discountgateway.reward.v1.UnlockRewardOffersResponse.UnlockRewardOfferResponse", Syntax.PROTO_3, null, "com/swiggy/discountgateway/reward/v1/reward_offer_api.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.discountgateway.reward.v1.RewardOffer#ADAPTER", jsonName = "rewardOffer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final RewardOffer reward_offer;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "rewardOfferId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String reward_offer_id;

        @WireField(adapter = "com.google.rpc.Status#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final Status status;

        public /* synthetic */ UnlockRewardOfferResponse(String str, RewardOffer rewardOffer, Status status, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : rewardOffer, (i2 & 4) != 0 ? null : status, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static UnlockRewardOfferResponse a(UnlockRewardOfferResponse unlockRewardOfferResponse, RewardOffer rewardOffer, Status status, ByteString byteString) {
            String str = unlockRewardOfferResponse.reward_offer_id;
            unlockRewardOfferResponse.getClass();
            str.getClass();
            byteString.getClass();
            return new UnlockRewardOfferResponse(str, rewardOffer, status, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UnlockRewardOfferResponse)) {
                return false;
            }
            UnlockRewardOfferResponse unlockRewardOfferResponse = (UnlockRewardOfferResponse) obj;
            return Intrinsics.e(unknownFields(), unlockRewardOfferResponse.unknownFields()) && Intrinsics.e(this.reward_offer_id, unlockRewardOfferResponse.reward_offer_id) && Intrinsics.e(this.reward_offer, unlockRewardOfferResponse.reward_offer) && Intrinsics.e(this.status, unlockRewardOfferResponse.status);
        }

        public final RewardOffer getReward_offer() {
            return this.reward_offer;
        }

        @NotNull
        public final String getReward_offer_id() {
            return this.reward_offer_id;
        }

        public final Status getStatus() {
            return this.status;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = w.b(unknownFields().hashCode() * 37, 37, this.reward_offer_id);
            RewardOffer rewardOffer = this.reward_offer;
            int iHashCode = (iB + (rewardOffer != null ? rewardOffer.hashCode() : 0)) * 37;
            Status status = this.status;
            int iHashCode2 = iHashCode + (status != null ? status.hashCode() : 0);
            this.hashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("reward_offer_id=", Internal.sanitize(this.reward_offer_id), arrayList);
            RewardOffer rewardOffer = this.reward_offer;
            if (rewardOffer != null) {
                arrayList.add("reward_offer=" + rewardOffer);
            }
            Status status = this.status;
            if (status != null) {
                arrayList.add("status=" + status);
            }
            return CollectionsKt.b0(arrayList, ", ", "UnlockRewardOfferResponse{", "}", null, 56);
        }

        public UnlockRewardOfferResponse() {
            this(null, null, null, null, 15, null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnlockRewardOfferResponse(@NotNull String str, RewardOffer rewardOffer, Status status, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            str.getClass();
            byteString.getClass();
            this.reward_offer_id = str;
            this.reward_offer = rewardOffer;
            this.status = status;
        }
    }
}
