package com.swiggy.im.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0089\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b\"\u0010!R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b#\u0010!R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b'\u0010!R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010+\u001a\u0004\b,\u0010-R\u001a\u0010\u0012\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010+\u001a\u0004\b.\u0010-R\u001a\u0010\u0014\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010/\u001a\u0004\b0\u00101¨\u00062"}, d2 = {"Lcom/swiggy/im/v1/StealDealInfo;", "Lcom/squareup/wire/Message;", "", "", "offer_id", "Lcom/swiggy/im/v1/StealDealStatus;", "status", "Lcom/swiggy/im/v1/StealDealComm;", "disabled_toast_msg", "status_comm", "limit_breach_toast_msg", "Lcom/swiggy/im/v1/ProgressBarStyle;", "progress_bar_style", "ready_to_order_toast_msg", "Lcom/swiggy/im/v1/PreselectStatus;", "preselect_status", "", "max_allowed_campaign_quantity", "campaign_mov", "", "rating_threshold_crossed", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/im/v1/StealDealStatus;Lcom/swiggy/im/v1/StealDealComm;Lcom/swiggy/im/v1/StealDealComm;Lcom/swiggy/im/v1/StealDealComm;Lcom/swiggy/im/v1/ProgressBarStyle;Lcom/swiggy/im/v1/StealDealComm;Lcom/swiggy/im/v1/PreselectStatus;JJZLokio/ByteString;)V", "Ljava/lang/String;", "getOffer_id", "()Ljava/lang/String;", "Lcom/swiggy/im/v1/StealDealStatus;", "getStatus", "()Lcom/swiggy/im/v1/StealDealStatus;", "Lcom/swiggy/im/v1/StealDealComm;", "getDisabled_toast_msg", "()Lcom/swiggy/im/v1/StealDealComm;", "getStatus_comm", "getLimit_breach_toast_msg", "Lcom/swiggy/im/v1/ProgressBarStyle;", "getProgress_bar_style", "()Lcom/swiggy/im/v1/ProgressBarStyle;", "getReady_to_order_toast_msg", "Lcom/swiggy/im/v1/PreselectStatus;", "getPreselect_status", "()Lcom/swiggy/im/v1/PreselectStatus;", "J", "getMax_allowed_campaign_quantity", "()J", "getCampaign_mov", "Z", "getRating_threshold_crossed", "()Z", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StealDealInfo extends Message {

    @NotNull
    public static final ProtoAdapter<StealDealInfo> ADAPTER = new c5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StealDealInfo.class), "type.googleapis.com/swiggy.im.v1.StealDealInfo", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "campaignMov", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final long campaign_mov;

    @WireField(adapter = "com.swiggy.im.v1.StealDealComm#ADAPTER", jsonName = "disabledToastMsg", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final StealDealComm disabled_toast_msg;

    @WireField(adapter = "com.swiggy.im.v1.StealDealComm#ADAPTER", jsonName = "limitBreachToastMsg", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final StealDealComm limit_breach_toast_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "maxAllowedCampaignQuantity", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final long max_allowed_campaign_quantity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String offer_id;

    @WireField(adapter = "com.swiggy.im.v1.PreselectStatus#ADAPTER", jsonName = "preselectStatus", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final PreselectStatus preselect_status;

    @WireField(adapter = "com.swiggy.im.v1.ProgressBarStyle#ADAPTER", jsonName = "progressBarStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final ProgressBarStyle progress_bar_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "ratingThresholdCrossed", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final boolean rating_threshold_crossed;

    @WireField(adapter = "com.swiggy.im.v1.StealDealComm#ADAPTER", jsonName = "readyToOrderToastMsg", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final StealDealComm ready_to_order_toast_msg;

    @WireField(adapter = "com.swiggy.im.v1.StealDealStatus#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final StealDealStatus status;

    @WireField(adapter = "com.swiggy.im.v1.StealDealComm#ADAPTER", jsonName = "statusComm", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final StealDealComm status_comm;

    public /* synthetic */ StealDealInfo(String str, StealDealStatus stealDealStatus, StealDealComm stealDealComm, StealDealComm stealDealComm2, StealDealComm stealDealComm3, ProgressBarStyle progressBarStyle, StealDealComm stealDealComm4, PreselectStatus preselectStatus, long j2, long j3, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? StealDealStatus.STEAL_DEAL_STATUS_INVALID.INSTANCE : stealDealStatus, (i2 & 4) != 0 ? null : stealDealComm, (i2 & 8) != 0 ? null : stealDealComm2, (i2 & 16) != 0 ? null : stealDealComm3, (i2 & 32) != 0 ? null : progressBarStyle, (i2 & 64) == 0 ? stealDealComm4 : null, (i2 & 128) != 0 ? PreselectStatus.PRESELECT_STATUS_INVALID.INSTANCE : preselectStatus, (i2 & 256) != 0 ? 0L : j2, (i2 & 512) == 0 ? j3 : 0L, (i2 & 1024) != 0 ? false : z, (i2 & Barcode.FORMAT_PDF417) != 0 ? ByteString.f88811d : byteString);
    }

    public static StealDealInfo a(StealDealInfo stealDealInfo, StealDealComm stealDealComm, StealDealComm stealDealComm2, StealDealComm stealDealComm3, ProgressBarStyle progressBarStyle, StealDealComm stealDealComm4, ByteString byteString) {
        String str = stealDealInfo.offer_id;
        StealDealStatus stealDealStatus = stealDealInfo.status;
        PreselectStatus preselectStatus = stealDealInfo.preselect_status;
        long j2 = stealDealInfo.max_allowed_campaign_quantity;
        long j3 = stealDealInfo.campaign_mov;
        boolean z = stealDealInfo.rating_threshold_crossed;
        stealDealInfo.getClass();
        return new StealDealInfo(str, stealDealStatus, stealDealComm, stealDealComm2, stealDealComm3, progressBarStyle, stealDealComm4, preselectStatus, j2, j3, z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StealDealInfo)) {
            return false;
        }
        StealDealInfo stealDealInfo = (StealDealInfo) obj;
        return Intrinsics.e(unknownFields(), stealDealInfo.unknownFields()) && Intrinsics.e(this.offer_id, stealDealInfo.offer_id) && Intrinsics.e(this.status, stealDealInfo.status) && Intrinsics.e(this.disabled_toast_msg, stealDealInfo.disabled_toast_msg) && Intrinsics.e(this.status_comm, stealDealInfo.status_comm) && Intrinsics.e(this.limit_breach_toast_msg, stealDealInfo.limit_breach_toast_msg) && Intrinsics.e(this.progress_bar_style, stealDealInfo.progress_bar_style) && Intrinsics.e(this.ready_to_order_toast_msg, stealDealInfo.ready_to_order_toast_msg) && Intrinsics.e(this.preselect_status, stealDealInfo.preselect_status) && this.max_allowed_campaign_quantity == stealDealInfo.max_allowed_campaign_quantity && this.campaign_mov == stealDealInfo.campaign_mov && this.rating_threshold_crossed == stealDealInfo.rating_threshold_crossed;
    }

    public final long getCampaign_mov() {
        return this.campaign_mov;
    }

    public final StealDealComm getDisabled_toast_msg() {
        return this.disabled_toast_msg;
    }

    public final StealDealComm getLimit_breach_toast_msg() {
        return this.limit_breach_toast_msg;
    }

    public final long getMax_allowed_campaign_quantity() {
        return this.max_allowed_campaign_quantity;
    }

    @NotNull
    public final String getOffer_id() {
        return this.offer_id;
    }

    @NotNull
    public final PreselectStatus getPreselect_status() {
        return this.preselect_status;
    }

    public final ProgressBarStyle getProgress_bar_style() {
        return this.progress_bar_style;
    }

    public final boolean getRating_threshold_crossed() {
        return this.rating_threshold_crossed;
    }

    public final StealDealComm getReady_to_order_toast_msg() {
        return this.ready_to_order_toast_msg;
    }

    @NotNull
    public final StealDealStatus getStatus() {
        return this.status;
    }

    public final StealDealComm getStatus_comm() {
        return this.status_comm;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.status.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.offer_id)) * 37;
        StealDealComm stealDealComm = this.disabled_toast_msg;
        int iHashCode2 = (iHashCode + (stealDealComm != null ? stealDealComm.hashCode() : 0)) * 37;
        StealDealComm stealDealComm2 = this.status_comm;
        int iHashCode3 = (iHashCode2 + (stealDealComm2 != null ? stealDealComm2.hashCode() : 0)) * 37;
        StealDealComm stealDealComm3 = this.limit_breach_toast_msg;
        int iHashCode4 = (iHashCode3 + (stealDealComm3 != null ? stealDealComm3.hashCode() : 0)) * 37;
        ProgressBarStyle progressBarStyle = this.progress_bar_style;
        int iHashCode5 = (iHashCode4 + (progressBarStyle != null ? progressBarStyle.hashCode() : 0)) * 37;
        StealDealComm stealDealComm4 = this.ready_to_order_toast_msg;
        int iHashCode6 = Boolean.hashCode(this.rating_threshold_crossed) + androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c((this.preselect_status.hashCode() + ((iHashCode5 + (stealDealComm4 != null ? stealDealComm4.hashCode() : 0)) * 37)) * 37, 37, this.max_allowed_campaign_quantity), 37, this.campaign_mov);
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
        com.google.android.gms.internal.ads.a.v("offer_id=", Internal.sanitize(this.offer_id), arrayList);
        arrayList.add("status=" + this.status);
        StealDealComm stealDealComm = this.disabled_toast_msg;
        if (stealDealComm != null) {
            arrayList.add("disabled_toast_msg=" + stealDealComm);
        }
        StealDealComm stealDealComm2 = this.status_comm;
        if (stealDealComm2 != null) {
            arrayList.add("status_comm=" + stealDealComm2);
        }
        StealDealComm stealDealComm3 = this.limit_breach_toast_msg;
        if (stealDealComm3 != null) {
            arrayList.add("limit_breach_toast_msg=" + stealDealComm3);
        }
        ProgressBarStyle progressBarStyle = this.progress_bar_style;
        if (progressBarStyle != null) {
            arrayList.add("progress_bar_style=" + progressBarStyle);
        }
        StealDealComm stealDealComm4 = this.ready_to_order_toast_msg;
        if (stealDealComm4 != null) {
            arrayList.add("ready_to_order_toast_msg=" + stealDealComm4);
        }
        arrayList.add("preselect_status=" + this.preselect_status);
        com.google.android.gms.internal.ads.a.o(this.max_allowed_campaign_quantity, "max_allowed_campaign_quantity=", arrayList);
        com.google.android.gms.internal.ads.a.o(this.campaign_mov, "campaign_mov=", arrayList);
        com.appsflyer.internal.k.y("rating_threshold_crossed=", arrayList, this.rating_threshold_crossed);
        return CollectionsKt.b0(arrayList, ", ", "StealDealInfo{", "}", null, 56);
    }

    public StealDealInfo() {
        this(null, null, null, null, null, null, null, null, 0L, 0L, false, null, 4095, null);
    }

    public StealDealInfo(@NotNull String str, @NotNull StealDealStatus stealDealStatus, StealDealComm stealDealComm, StealDealComm stealDealComm2, StealDealComm stealDealComm3, ProgressBarStyle progressBarStyle, StealDealComm stealDealComm4, @NotNull PreselectStatus preselectStatus, long j2, long j3, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.offer_id = str;
        this.status = stealDealStatus;
        this.disabled_toast_msg = stealDealComm;
        this.status_comm = stealDealComm2;
        this.limit_breach_toast_msg = stealDealComm3;
        this.progress_bar_style = progressBarStyle;
        this.ready_to_order_toast_msg = stealDealComm4;
        this.preselect_status = preselectStatus;
        this.max_allowed_campaign_quantity = j2;
        this.campaign_mov = j3;
        this.rating_threshold_crossed = z;
    }
}
