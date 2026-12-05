package com.swiggy.discountgateway.reward.v1;

import androidx.camera.camera2.internal.l;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.discountgateway.discountshared.v1.BannerType;
import com.swiggy.discountgateway.discountshared.v1.DiscoveryMedium;
import com.swiggy.discountgateway.discountshared.v1.RewardCampaignType;
import com.swiggy.sharedgateway.time.v1.TimeRange;
import defpackage.w;
import j$.time.Instant;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001AB¿\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0018\u00010\u0014j\u0004\u0018\u0001`\u0015\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0018\u00010\u0014j\u0004\u0018\u0001`\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b-\u0010.R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010/\u001a\u0004\b0\u00101R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00102\u001a\u0004\b3\u00104R\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010 \u001a\u0004\b5\u0010\"R\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010 \u001a\u0004\b6\u0010\"R\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010 \u001a\u0004\b7\u0010\"R\"\u0010\u0016\u001a\n\u0018\u00010\u0014j\u0004\u0018\u0001`\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00108\u001a\u0004\b9\u0010:R\"\u0010\u0017\u001a\n\u0018\u00010\u0014j\u0004\u0018\u0001`\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00108\u001a\u0004\b;\u0010:R\u001a\u0010\u0018\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010 \u001a\u0004\b<\u0010\"R\u001a\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010 \u001a\u0004\b=\u0010\"R\u001a\u0010\u001b\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010>\u001a\u0004\b?\u0010@¨\u0006B"}, d2 = {"Lcom/swiggy/discountgateway/reward/v1/RewardOffer;", "Lcom/squareup/wire/Message;", "", "", "id", "Lcom/swiggy/discountgateway/discountshared/v1/RewardCampaignType;", "type", "Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State;", "state", "Lcom/swiggy/sharedgateway/time/v1/TimeRange;", "validity", "Lcom/swiggy/discountgateway/reward/v1/Benefit;", "benefit", "Lcom/swiggy/discountgateway/reward/v1/RewardOfferComm;", "reward_comm", "Lcom/swiggy/discountgateway/discountshared/v1/DiscoveryMedium;", "discovery_medium", "brand_id", "reward_campaign_id", "consumer_id", "j$/time/Instant", "Lcom/squareup/wire/Instant;", "created_at", "updated_at", "order_id", "business_line_id", "Lcom/swiggy/discountgateway/discountshared/v1/BannerType;", "banner_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/discountgateway/discountshared/v1/RewardCampaignType;Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State;Lcom/swiggy/sharedgateway/time/v1/TimeRange;Lcom/swiggy/discountgateway/reward/v1/Benefit;Lcom/swiggy/discountgateway/reward/v1/RewardOfferComm;Lcom/swiggy/discountgateway/discountshared/v1/DiscoveryMedium;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lj$/time/Instant;Lj$/time/Instant;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/discountgateway/discountshared/v1/BannerType;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/discountgateway/discountshared/v1/RewardCampaignType;", "getType", "()Lcom/swiggy/discountgateway/discountshared/v1/RewardCampaignType;", "Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State;", "getState", "()Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State;", "Lcom/swiggy/sharedgateway/time/v1/TimeRange;", "getValidity", "()Lcom/swiggy/sharedgateway/time/v1/TimeRange;", "Lcom/swiggy/discountgateway/reward/v1/Benefit;", "getBenefit", "()Lcom/swiggy/discountgateway/reward/v1/Benefit;", "Lcom/swiggy/discountgateway/reward/v1/RewardOfferComm;", "getReward_comm", "()Lcom/swiggy/discountgateway/reward/v1/RewardOfferComm;", "Lcom/swiggy/discountgateway/discountshared/v1/DiscoveryMedium;", "getDiscovery_medium", "()Lcom/swiggy/discountgateway/discountshared/v1/DiscoveryMedium;", "getBrand_id", "getReward_campaign_id", "getConsumer_id", "Lj$/time/Instant;", "getCreated_at", "()Lj$/time/Instant;", "getUpdated_at", "getOrder_id", "getBusiness_line_id", "Lcom/swiggy/discountgateway/discountshared/v1/BannerType;", "getBanner_type", "()Lcom/swiggy/discountgateway/discountshared/v1/BannerType;", "State", "discountgateway_reward_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RewardOffer extends Message {

    @NotNull
    public static final ProtoAdapter<RewardOffer> ADAPTER = new d(FieldEncoding.LENGTH_DELIMITED, q.a(RewardOffer.class), "type.googleapis.com/com.swiggy.discountgateway.reward.v1.RewardOffer", Syntax.PROTO_3, null, "com/swiggy/discountgateway/reward/v1/reward_offer.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.discountgateway.discountshared.v1.BannerType#ADAPTER", jsonName = "bannerType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final BannerType banner_type;

    @WireField(adapter = "com.swiggy.discountgateway.reward.v1.Benefit#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Benefit benefit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "brandId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String brand_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "businessLineId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final String business_line_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "consumerId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String consumer_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INSTANT", jsonName = "createdAt", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final Instant created_at;

    @WireField(adapter = "com.swiggy.discountgateway.discountshared.v1.DiscoveryMedium#ADAPTER", jsonName = "discoveryMedium", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final DiscoveryMedium discovery_medium;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String order_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "rewardCampaignId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String reward_campaign_id;

    @WireField(adapter = "com.swiggy.discountgateway.reward.v1.RewardOfferComm#ADAPTER", jsonName = "rewardComm", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final RewardOfferComm reward_comm;

    @WireField(adapter = "com.swiggy.discountgateway.reward.v1.RewardOffer$State#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final State state;

    @WireField(adapter = "com.swiggy.discountgateway.discountshared.v1.RewardCampaignType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final RewardCampaignType type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INSTANT", jsonName = "updatedAt", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final Instant updated_at;

    @WireField(adapter = "com.swiggy.sharedgateway.time.v1.TimeRange#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final TimeRange validity;

    public /* synthetic */ RewardOffer(String str, RewardCampaignType rewardCampaignType, State state, TimeRange timeRange, Benefit benefit, RewardOfferComm rewardOfferComm, DiscoveryMedium discoveryMedium, String str2, String str3, String str4, Instant instant, Instant instant2, String str5, String str6, BannerType bannerType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? RewardCampaignType.REWARD_CAMPAIGN_TYPE_INVALID.INSTANCE : rewardCampaignType, (i2 & 4) != 0 ? State.STATE_INVALID.INSTANCE : state, (i2 & 8) != 0 ? null : timeRange, (i2 & 16) != 0 ? null : benefit, (i2 & 32) != 0 ? null : rewardOfferComm, (i2 & 64) != 0 ? null : discoveryMedium, (i2 & 128) != 0 ? "" : str2, (i2 & 256) != 0 ? "" : str3, (i2 & 512) != 0 ? "" : str4, (i2 & 1024) != 0 ? null : instant, (i2 & Barcode.FORMAT_PDF417) == 0 ? instant2 : null, (i2 & 4096) != 0 ? "" : str5, (i2 & 8192) == 0 ? str6 : "", (i2 & 16384) != 0 ? BannerType.BANNER_TYPE_UNSPECIFIED_INVALID.INSTANCE : bannerType, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? ByteString.f88811d : byteString);
    }

    public static RewardOffer a(RewardOffer rewardOffer, TimeRange timeRange, Benefit benefit, RewardOfferComm rewardOfferComm, DiscoveryMedium discoveryMedium, Instant instant, Instant instant2, ByteString byteString) {
        String str = rewardOffer.id;
        RewardCampaignType rewardCampaignType = rewardOffer.type;
        State state = rewardOffer.state;
        String str2 = rewardOffer.brand_id;
        String str3 = rewardOffer.reward_campaign_id;
        String str4 = rewardOffer.consumer_id;
        String str5 = rewardOffer.order_id;
        String str6 = rewardOffer.business_line_id;
        BannerType bannerType = rewardOffer.banner_type;
        rewardOffer.getClass();
        str.getClass();
        rewardCampaignType.getClass();
        state.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        bannerType.getClass();
        byteString.getClass();
        return new RewardOffer(str, rewardCampaignType, state, timeRange, benefit, rewardOfferComm, discoveryMedium, str2, str3, str4, instant, instant2, str5, str6, bannerType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RewardOffer)) {
            return false;
        }
        RewardOffer rewardOffer = (RewardOffer) obj;
        return Intrinsics.e(unknownFields(), rewardOffer.unknownFields()) && Intrinsics.e(this.id, rewardOffer.id) && Intrinsics.e(this.type, rewardOffer.type) && Intrinsics.e(this.state, rewardOffer.state) && Intrinsics.e(this.validity, rewardOffer.validity) && Intrinsics.e(this.benefit, rewardOffer.benefit) && Intrinsics.e(this.reward_comm, rewardOffer.reward_comm) && Intrinsics.e(this.discovery_medium, rewardOffer.discovery_medium) && Intrinsics.e(this.brand_id, rewardOffer.brand_id) && Intrinsics.e(this.reward_campaign_id, rewardOffer.reward_campaign_id) && Intrinsics.e(this.consumer_id, rewardOffer.consumer_id) && Intrinsics.e(this.created_at, rewardOffer.created_at) && Intrinsics.e(this.updated_at, rewardOffer.updated_at) && Intrinsics.e(this.order_id, rewardOffer.order_id) && Intrinsics.e(this.business_line_id, rewardOffer.business_line_id) && Intrinsics.e(this.banner_type, rewardOffer.banner_type);
    }

    @NotNull
    public final BannerType getBanner_type() {
        return this.banner_type;
    }

    public final Benefit getBenefit() {
        return this.benefit;
    }

    @NotNull
    public final String getBrand_id() {
        return this.brand_id;
    }

    @NotNull
    public final String getBusiness_line_id() {
        return this.business_line_id;
    }

    @NotNull
    public final String getConsumer_id() {
        return this.consumer_id;
    }

    public final Instant getCreated_at() {
        return this.created_at;
    }

    public final DiscoveryMedium getDiscovery_medium() {
        return this.discovery_medium;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getOrder_id() {
        return this.order_id;
    }

    @NotNull
    public final String getReward_campaign_id() {
        return this.reward_campaign_id;
    }

    public final RewardOfferComm getReward_comm() {
        return this.reward_comm;
    }

    @NotNull
    public final State getState() {
        return this.state;
    }

    @NotNull
    public final RewardCampaignType getType() {
        return this.type;
    }

    public final Instant getUpdated_at() {
        return this.updated_at;
    }

    public final TimeRange getValidity() {
        return this.validity;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.state.hashCode() + ((this.type.hashCode() + w.b(unknownFields().hashCode() * 37, 37, this.id)) * 37)) * 37;
        TimeRange timeRange = this.validity;
        int iHashCode2 = (iHashCode + (timeRange != null ? timeRange.hashCode() : 0)) * 37;
        Benefit benefit = this.benefit;
        int iHashCode3 = (iHashCode2 + (benefit != null ? benefit.hashCode() : 0)) * 37;
        RewardOfferComm rewardOfferComm = this.reward_comm;
        int iHashCode4 = (iHashCode3 + (rewardOfferComm != null ? rewardOfferComm.hashCode() : 0)) * 37;
        DiscoveryMedium discoveryMedium = this.discovery_medium;
        int iB = w.b(w.b(w.b((iHashCode4 + (discoveryMedium != null ? discoveryMedium.hashCode() : 0)) * 37, 37, this.brand_id), 37, this.reward_campaign_id), 37, this.consumer_id);
        Instant instant = this.created_at;
        int iHashCode5 = (iB + (instant != null ? instant.hashCode() : 0)) * 37;
        Instant instant2 = this.updated_at;
        int iHashCode6 = this.banner_type.hashCode() + w.b(w.b((iHashCode5 + (instant2 != null ? instant2.hashCode() : 0)) * 37, 37, this.order_id), 37, this.business_line_id);
        this.hashCode = iHashCode6;
        return iHashCode6;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        arrayList.add("type=" + this.type);
        arrayList.add("state=" + this.state);
        TimeRange timeRange = this.validity;
        if (timeRange != null) {
            arrayList.add("validity=" + timeRange);
        }
        Benefit benefit = this.benefit;
        if (benefit != null) {
            arrayList.add("benefit=" + benefit);
        }
        RewardOfferComm rewardOfferComm = this.reward_comm;
        if (rewardOfferComm != null) {
            arrayList.add("reward_comm=" + rewardOfferComm);
        }
        DiscoveryMedium discoveryMedium = this.discovery_medium;
        if (discoveryMedium != null) {
            arrayList.add("discovery_medium=" + discoveryMedium);
        }
        com.google.android.gms.internal.ads.a.v("brand_id=", Internal.sanitize(this.brand_id), arrayList);
        com.google.android.gms.internal.ads.a.v("reward_campaign_id=", Internal.sanitize(this.reward_campaign_id), arrayList);
        com.google.android.gms.internal.ads.a.v("consumer_id=", Internal.sanitize(this.consumer_id), arrayList);
        Instant instant = this.created_at;
        if (instant != null) {
            arrayList.add("created_at=" + instant);
        }
        Instant instant2 = this.updated_at;
        if (instant2 != null) {
            arrayList.add("updated_at=" + instant2);
        }
        com.google.android.gms.internal.ads.a.v("order_id=", Internal.sanitize(this.order_id), arrayList);
        com.google.android.gms.internal.ads.a.v("business_line_id=", Internal.sanitize(this.business_line_id), arrayList);
        arrayList.add("banner_type=" + this.banner_type);
        return CollectionsKt.b0(arrayList, ", ", "RewardOffer{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "STATE_INVALID", "STATE_UNASSIGNED", "STATE_RESERVED", "STATE_ASSIGNED", "STATE_UNLOCKED", "STATE_REVOKED", "Unrecognized", "Companion", "Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State$STATE_ASSIGNED;", "Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State$STATE_INVALID;", "Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State$STATE_RESERVED;", "Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State$STATE_REVOKED;", "Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State$STATE_UNASSIGNED;", "Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State$STATE_UNLOCKED;", "Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State$Unrecognized;", "discountgateway_reward_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class State implements WireEnum {

        @NotNull
        public static final ProtoAdapter<State> ADAPTER = new e(q.a(State.class), Syntax.PROTO_3, STATE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26672a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "discountgateway_reward_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static State a(int i2) {
                if (i2 == 0) {
                    return STATE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return STATE_UNASSIGNED.INSTANCE;
                }
                if (i2 == 2) {
                    return STATE_ASSIGNED.INSTANCE;
                }
                if (i2 == 3) {
                    return STATE_UNLOCKED.INSTANCE;
                }
                if (i2 != 4) {
                    return i2 != 5 ? new Unrecognized(i2) : STATE_RESERVED.INSTANCE;
                }
                return STATE_REVOKED.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State$STATE_ASSIGNED;", "Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State;", "<init>", "()V", "discountgateway_reward_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class STATE_ASSIGNED extends State {

            @NotNull
            public static final STATE_ASSIGNED INSTANCE = new STATE_ASSIGNED();

            private STATE_ASSIGNED() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof STATE_ASSIGNED);
            }

            public final int hashCode() {
                return 410690758;
            }

            public final String toString() {
                return "STATE_ASSIGNED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State$STATE_INVALID;", "Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State;", "<init>", "()V", "discountgateway_reward_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class STATE_INVALID extends State {

            @NotNull
            public static final STATE_INVALID INSTANCE = new STATE_INVALID();

            private STATE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof STATE_INVALID);
            }

            public final int hashCode() {
                return 1846417375;
            }

            public final String toString() {
                return "STATE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State$STATE_RESERVED;", "Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State;", "<init>", "()V", "discountgateway_reward_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class STATE_RESERVED extends State {

            @NotNull
            public static final STATE_RESERVED INSTANCE = new STATE_RESERVED();

            private STATE_RESERVED() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof STATE_RESERVED);
            }

            public final int hashCode() {
                return 430187040;
            }

            public final String toString() {
                return "STATE_RESERVED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State$STATE_REVOKED;", "Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State;", "<init>", "()V", "discountgateway_reward_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class STATE_REVOKED extends State {

            @NotNull
            public static final STATE_REVOKED INSTANCE = new STATE_REVOKED();

            private STATE_REVOKED() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof STATE_REVOKED);
            }

            public final int hashCode() {
                return 986769542;
            }

            public final String toString() {
                return "STATE_REVOKED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State$STATE_UNASSIGNED;", "Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State;", "<init>", "()V", "discountgateway_reward_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class STATE_UNASSIGNED extends State {

            @NotNull
            public static final STATE_UNASSIGNED INSTANCE = new STATE_UNASSIGNED();

            private STATE_UNASSIGNED() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof STATE_UNASSIGNED);
            }

            public final int hashCode() {
                return -332847009;
            }

            public final String toString() {
                return "STATE_UNASSIGNED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State$STATE_UNLOCKED;", "Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State;", "<init>", "()V", "discountgateway_reward_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class STATE_UNLOCKED extends State {

            @NotNull
            public static final STATE_UNLOCKED INSTANCE = new STATE_UNLOCKED();

            private STATE_UNLOCKED() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof STATE_UNLOCKED);
            }

            public final int hashCode() {
                return 569623003;
            }

            public final String toString() {
                return "STATE_UNLOCKED";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State$Unrecognized;", "Lcom/swiggy/discountgateway/reward/v1/RewardOffer$State;", "", "value", "<init>", "(I)V", "discountgateway_reward_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends State {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.discountgateway.reward.v1.RewardOffer.State, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26668a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private State(int i2) {
            this.f26672a = i2;
        }

        @NotNull
        public static final State fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26668a() {
            return this.f26672a;
        }

        public /* synthetic */ State(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public RewardOffer() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardOffer(@NotNull String str, @NotNull RewardCampaignType rewardCampaignType, @NotNull State state, TimeRange timeRange, Benefit benefit, RewardOfferComm rewardOfferComm, DiscoveryMedium discoveryMedium, @NotNull String str2, @NotNull String str3, @NotNull String str4, Instant instant, Instant instant2, @NotNull String str5, @NotNull String str6, @NotNull BannerType bannerType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        str.getClass();
        rewardCampaignType.getClass();
        state.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        bannerType.getClass();
        byteString.getClass();
        this.id = str;
        this.type = rewardCampaignType;
        this.state = state;
        this.validity = timeRange;
        this.benefit = benefit;
        this.reward_comm = rewardOfferComm;
        this.discovery_medium = discoveryMedium;
        this.brand_id = str2;
        this.reward_campaign_id = str3;
        this.consumer_id = str4;
        this.created_at = instant;
        this.updated_at = instant2;
        this.order_id = str5;
        this.business_line_id = str6;
        this.banner_type = bannerType;
    }
}
