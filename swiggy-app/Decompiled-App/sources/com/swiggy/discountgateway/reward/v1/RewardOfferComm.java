package com.swiggy.discountgateway.reward.v1;

import androidx.camera.camera2.internal.l;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.discountgateway.discountshared.v1.Callout;
import com.swiggy.discountgateway.discountshared.v1.Cta;
import com.swiggy.discountgateway.discountshared.v1.Faq;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BY\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/swiggy/discountgateway/reward/v1/RewardOfferComm;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/discountgateway/discountshared/v1/Callout;", "callout", "", "", "tnc", "claim_details", "Lcom/swiggy/discountgateway/discountshared/v1/Faq;", "faqs", "Lcom/swiggy/discountgateway/discountshared/v1/Cta;", "cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/discountgateway/discountshared/v1/Callout;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/swiggy/discountgateway/discountshared/v1/Cta;Lokio/ByteString;)V", "Lcom/swiggy/discountgateway/discountshared/v1/Callout;", "getCallout", "()Lcom/swiggy/discountgateway/discountshared/v1/Callout;", "Lcom/swiggy/discountgateway/discountshared/v1/Cta;", "getCta", "()Lcom/swiggy/discountgateway/discountshared/v1/Cta;", "Ljava/util/List;", "getTnc", "()Ljava/util/List;", "getClaim_details", "getFaqs", "discountgateway_reward_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RewardOfferComm extends Message {

    @NotNull
    public static final ProtoAdapter<RewardOfferComm> ADAPTER = new f(FieldEncoding.LENGTH_DELIMITED, q.a(RewardOfferComm.class), "type.googleapis.com/com.swiggy.discountgateway.reward.v1.RewardOfferComm", Syntax.PROTO_3, null, "com/swiggy/discountgateway/reward/v1/reward_offer.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.discountgateway.discountshared.v1.Callout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Callout callout;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "claimDetails", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<String> claim_details;

    @WireField(adapter = "com.swiggy.discountgateway.discountshared.v1.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.discountgateway.discountshared.v1.Faq#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<Faq> faqs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<String> tnc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardOfferComm(Callout callout, @NotNull List<String> list, @NotNull List<String> list2, @NotNull List<Faq> list3, Cta cta, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        list.getClass();
        list2.getClass();
        list3.getClass();
        byteString.getClass();
        this.callout = callout;
        this.cta = cta;
        this.tnc = Internal.immutableCopyOf("tnc", list);
        this.claim_details = Internal.immutableCopyOf("claim_details", list2);
        this.faqs = Internal.immutableCopyOf("faqs", list3);
    }

    public static RewardOfferComm a(RewardOfferComm rewardOfferComm, Callout callout, List list, Cta cta, ByteString byteString) {
        List<String> list2 = rewardOfferComm.tnc;
        List<String> list3 = rewardOfferComm.claim_details;
        rewardOfferComm.getClass();
        list2.getClass();
        list3.getClass();
        list.getClass();
        byteString.getClass();
        return new RewardOfferComm(callout, list2, list3, list, cta, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RewardOfferComm)) {
            return false;
        }
        RewardOfferComm rewardOfferComm = (RewardOfferComm) obj;
        return Intrinsics.e(unknownFields(), rewardOfferComm.unknownFields()) && Intrinsics.e(this.callout, rewardOfferComm.callout) && Intrinsics.e(this.tnc, rewardOfferComm.tnc) && Intrinsics.e(this.claim_details, rewardOfferComm.claim_details) && Intrinsics.e(this.faqs, rewardOfferComm.faqs) && Intrinsics.e(this.cta, rewardOfferComm.cta);
    }

    public final Callout getCallout() {
        return this.callout;
    }

    @NotNull
    public final List<String> getClaim_details() {
        return this.claim_details;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final List<Faq> getFaqs() {
        return this.faqs;
    }

    @NotNull
    public final List<String> getTnc() {
        return this.tnc;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Callout callout = this.callout;
        int iD = l.d(l.d(l.d((iHashCode + (callout != null ? callout.hashCode() : 0)) * 37, 37, this.tnc), 37, this.claim_details), 37, this.faqs);
        Cta cta = this.cta;
        int iHashCode2 = iD + (cta != null ? cta.hashCode() : 0);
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
        Callout callout = this.callout;
        if (callout != null) {
            arrayList.add("callout=" + callout);
        }
        if (!this.tnc.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("tnc=", Internal.sanitize(this.tnc), arrayList);
        }
        if (!this.claim_details.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("claim_details=", Internal.sanitize(this.claim_details), arrayList);
        }
        if (!this.faqs.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("faqs=", arrayList, this.faqs);
        }
        Cta cta = this.cta;
        if (cta != null) {
            arrayList.add("cta=" + cta);
        }
        return CollectionsKt.b0(arrayList, ", ", "RewardOfferComm{", "}", null, 56);
    }

    public RewardOfferComm() {
        this(null, null, null, null, null, null, 63, null);
    }

    public RewardOfferComm(Callout callout, List list, List list2, List list3, Cta cta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : callout, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? EmptyList.f87280a : list2, (i2 & 8) != 0 ? EmptyList.f87280a : list3, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }
}
