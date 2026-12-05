package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B©\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0002\b\u0003\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b%\u0010$R\u001a\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b&\u0010$R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b\f\u0010(R\u001a\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\"\u001a\u0004\b)\u0010$R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010*\u001a\u0004\b+\u0010,R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010-\u001a\u0004\b.\u0010/R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010-\u001a\u0004\b0\u0010/R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010-\u001a\u0004\b1\u0010/R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00102\u001a\u0004\b3\u00104R&\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0002\b\u0003\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00105\u001a\u0004\b6\u00107¨\u00068"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PastOrderCTA;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum;", "type", "", HexAttribute.HEX_ATTR_THREAD_PRI, "", EntityTileTextContainer.TITLE, "sub_title", "super_script_text", "", "is_enabled", "link", "", "cta_meta", "Lcom/swiggy/gandalf/widgets/v2/ReorderCTAMeta;", "reorder_meta", "Lcom/swiggy/gandalf/widgets/v2/RatingCTAMeta;", "rate_order_meta", "rate_food_meta", "rate_delivery_meta", "Lcom/swiggy/gandalf/widgets/v2/RefundDetailsCTAMeta;", "refund_details_meta", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/Map;Lcom/swiggy/gandalf/widgets/v2/ReorderCTAMeta;Lcom/swiggy/gandalf/widgets/v2/RatingCTAMeta;Lcom/swiggy/gandalf/widgets/v2/RatingCTAMeta;Lcom/swiggy/gandalf/widgets/v2/RatingCTAMeta;Lcom/swiggy/gandalf/widgets/v2/RefundDetailsCTAMeta;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum;", "getType", "()Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum;", "I", "getPriority", "()I", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSub_title", "getSuper_script_text", "Z", "()Z", "getLink", "Lcom/swiggy/gandalf/widgets/v2/ReorderCTAMeta;", "getReorder_meta", "()Lcom/swiggy/gandalf/widgets/v2/ReorderCTAMeta;", "Lcom/swiggy/gandalf/widgets/v2/RatingCTAMeta;", "getRate_order_meta", "()Lcom/swiggy/gandalf/widgets/v2/RatingCTAMeta;", "getRate_food_meta", "getRate_delivery_meta", "Lcom/swiggy/gandalf/widgets/v2/RefundDetailsCTAMeta;", "getRefund_details_meta", "()Lcom/swiggy/gandalf/widgets/v2/RefundDetailsCTAMeta;", "Ljava/util/Map;", "getCta_meta", "()Ljava/util/Map;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PastOrderCTA extends Message {

    @NotNull
    public static final ProtoAdapter<PastOrderCTA> ADAPTER = new jh(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PastOrderCTA.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PastOrderCTA", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/order_details.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRUCT_MAP", jsonName = "ctaMeta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Map<String, ?> cta_meta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean is_enabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String link;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int priority;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RatingCTAMeta#ADAPTER", jsonName = "rateDeliveryMeta", oneofName = "cta_meta_info", schemaIndex = 11, tag = 12)
    private final RatingCTAMeta rate_delivery_meta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RatingCTAMeta#ADAPTER", jsonName = "rateFoodMeta", oneofName = "cta_meta_info", schemaIndex = 10, tag = 11)
    private final RatingCTAMeta rate_food_meta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RatingCTAMeta#ADAPTER", jsonName = "rateOrderMeta", oneofName = "cta_meta_info", schemaIndex = 9, tag = 10)
    private final RatingCTAMeta rate_order_meta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RefundDetailsCTAMeta#ADAPTER", jsonName = "refundDetailsMeta", oneofName = "cta_meta_info", schemaIndex = 12, tag = 13)
    private final RefundDetailsCTAMeta refund_details_meta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ReorderCTAMeta#ADAPTER", jsonName = "reorderMeta", oneofName = "cta_meta_info", schemaIndex = 8, tag = 9)
    private final ReorderCTAMeta reorder_meta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String sub_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "superScriptText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String super_script_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PastOrderCTAEnum#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final PastOrderCTAEnum type;

    public /* synthetic */ PastOrderCTA(PastOrderCTAEnum pastOrderCTAEnum, int i2, String str, String str2, String str3, boolean z, String str4, Map map, ReorderCTAMeta reorderCTAMeta, RatingCTAMeta ratingCTAMeta, RatingCTAMeta ratingCTAMeta2, RatingCTAMeta ratingCTAMeta3, RefundDetailsCTAMeta refundDetailsCTAMeta, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? PastOrderCTAEnum.PAST_ORDER_CTA_ENUM_INVALID.INSTANCE : pastOrderCTAEnum, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? "" : str, (i3 & 8) != 0 ? "" : str2, (i3 & 16) != 0 ? "" : str3, (i3 & 32) == 0 ? z : false, (i3 & 64) == 0 ? str4 : "", (i3 & 128) != 0 ? null : map, (i3 & 256) != 0 ? null : reorderCTAMeta, (i3 & 512) != 0 ? null : ratingCTAMeta, (i3 & 1024) != 0 ? null : ratingCTAMeta2, (i3 & Barcode.FORMAT_PDF417) != 0 ? null : ratingCTAMeta3, (i3 & 4096) == 0 ? refundDetailsCTAMeta : null, (i3 & 8192) != 0 ? ByteString.f88811d : byteString);
    }

    public static PastOrderCTA a(PastOrderCTA pastOrderCTA, Map map, ReorderCTAMeta reorderCTAMeta, RatingCTAMeta ratingCTAMeta, RatingCTAMeta ratingCTAMeta2, RatingCTAMeta ratingCTAMeta3, RefundDetailsCTAMeta refundDetailsCTAMeta, ByteString byteString) {
        PastOrderCTAEnum pastOrderCTAEnum = pastOrderCTA.type;
        int i2 = pastOrderCTA.priority;
        String str = pastOrderCTA.title;
        String str2 = pastOrderCTA.sub_title;
        String str3 = pastOrderCTA.super_script_text;
        boolean z = pastOrderCTA.is_enabled;
        String str4 = pastOrderCTA.link;
        pastOrderCTA.getClass();
        return new PastOrderCTA(pastOrderCTAEnum, i2, str, str2, str3, z, str4, map, reorderCTAMeta, ratingCTAMeta, ratingCTAMeta2, ratingCTAMeta3, refundDetailsCTAMeta, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PastOrderCTA)) {
            return false;
        }
        PastOrderCTA pastOrderCTA = (PastOrderCTA) obj;
        return Intrinsics.e(unknownFields(), pastOrderCTA.unknownFields()) && Intrinsics.e(this.type, pastOrderCTA.type) && this.priority == pastOrderCTA.priority && Intrinsics.e(this.title, pastOrderCTA.title) && Intrinsics.e(this.sub_title, pastOrderCTA.sub_title) && Intrinsics.e(this.super_script_text, pastOrderCTA.super_script_text) && this.is_enabled == pastOrderCTA.is_enabled && Intrinsics.e(this.link, pastOrderCTA.link) && Intrinsics.e(this.cta_meta, pastOrderCTA.cta_meta) && Intrinsics.e(this.reorder_meta, pastOrderCTA.reorder_meta) && Intrinsics.e(this.rate_order_meta, pastOrderCTA.rate_order_meta) && Intrinsics.e(this.rate_food_meta, pastOrderCTA.rate_food_meta) && Intrinsics.e(this.rate_delivery_meta, pastOrderCTA.rate_delivery_meta) && Intrinsics.e(this.refund_details_meta, pastOrderCTA.refund_details_meta);
    }

    public final Map<String, ?> getCta_meta() {
        return this.cta_meta;
    }

    @NotNull
    public final String getLink() {
        return this.link;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final RatingCTAMeta getRate_delivery_meta() {
        return this.rate_delivery_meta;
    }

    public final RatingCTAMeta getRate_food_meta() {
        return this.rate_food_meta;
    }

    public final RatingCTAMeta getRate_order_meta() {
        return this.rate_order_meta;
    }

    public final RefundDetailsCTAMeta getRefund_details_meta() {
        return this.refund_details_meta;
    }

    public final ReorderCTAMeta getReorder_meta() {
        return this.reorder_meta;
    }

    @NotNull
    public final String getSub_title() {
        return this.sub_title;
    }

    @NotNull
    public final String getSuper_script_text() {
        return this.super_script_text;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final PastOrderCTAEnum getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.priority, (this.type.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37), 37, this.title), 37, this.sub_title), 37, this.super_script_text), 37, this.is_enabled), 37, this.link);
        Map<String, ?> map = this.cta_meta;
        int iHashCode = (iB + (map != null ? map.hashCode() : 0)) * 37;
        ReorderCTAMeta reorderCTAMeta = this.reorder_meta;
        int iHashCode2 = (iHashCode + (reorderCTAMeta != null ? reorderCTAMeta.hashCode() : 0)) * 37;
        RatingCTAMeta ratingCTAMeta = this.rate_order_meta;
        int iHashCode3 = (iHashCode2 + (ratingCTAMeta != null ? ratingCTAMeta.hashCode() : 0)) * 37;
        RatingCTAMeta ratingCTAMeta2 = this.rate_food_meta;
        int iHashCode4 = (iHashCode3 + (ratingCTAMeta2 != null ? ratingCTAMeta2.hashCode() : 0)) * 37;
        RatingCTAMeta ratingCTAMeta3 = this.rate_delivery_meta;
        int iHashCode5 = (iHashCode4 + (ratingCTAMeta3 != null ? ratingCTAMeta3.hashCode() : 0)) * 37;
        RefundDetailsCTAMeta refundDetailsCTAMeta = this.refund_details_meta;
        int iHashCode6 = iHashCode5 + (refundDetailsCTAMeta != null ? refundDetailsCTAMeta.hashCode() : 0);
        this.hashCode = iHashCode6;
        return iHashCode6;
    }

    /* JADX INFO: renamed from: is_enabled, reason: from getter */
    public final boolean getIs_enabled() {
        return this.is_enabled;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("type=" + this.type);
        com.appsflyer.internal.k.q(this.priority, "priority=", arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_title=", Internal.sanitize(this.sub_title), arrayList);
        com.google.android.gms.internal.ads.a.v("super_script_text=", Internal.sanitize(this.super_script_text), arrayList);
        com.appsflyer.internal.k.y("is_enabled=", arrayList, this.is_enabled);
        com.google.android.gms.internal.ads.a.v("link=", Internal.sanitize(this.link), arrayList);
        Map<String, ?> map = this.cta_meta;
        if (map != null) {
            com.swiggy.assure.v1.x0.A("cta_meta=", map, arrayList);
        }
        ReorderCTAMeta reorderCTAMeta = this.reorder_meta;
        if (reorderCTAMeta != null) {
            arrayList.add("reorder_meta=" + reorderCTAMeta);
        }
        RatingCTAMeta ratingCTAMeta = this.rate_order_meta;
        if (ratingCTAMeta != null) {
            arrayList.add("rate_order_meta=" + ratingCTAMeta);
        }
        RatingCTAMeta ratingCTAMeta2 = this.rate_food_meta;
        if (ratingCTAMeta2 != null) {
            arrayList.add("rate_food_meta=" + ratingCTAMeta2);
        }
        RatingCTAMeta ratingCTAMeta3 = this.rate_delivery_meta;
        if (ratingCTAMeta3 != null) {
            arrayList.add("rate_delivery_meta=" + ratingCTAMeta3);
        }
        RefundDetailsCTAMeta refundDetailsCTAMeta = this.refund_details_meta;
        if (refundDetailsCTAMeta != null) {
            arrayList.add("refund_details_meta=" + refundDetailsCTAMeta);
        }
        return CollectionsKt.b0(arrayList, ", ", "PastOrderCTA{", "}", null, 56);
    }

    public PastOrderCTA() {
        this(null, 0, null, null, null, false, null, null, null, null, null, null, null, null, 16383, null);
    }

    public PastOrderCTA(@NotNull PastOrderCTAEnum pastOrderCTAEnum, int i2, @NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @NotNull String str4, Map<String, ?> map, ReorderCTAMeta reorderCTAMeta, RatingCTAMeta ratingCTAMeta, RatingCTAMeta ratingCTAMeta2, RatingCTAMeta ratingCTAMeta3, RefundDetailsCTAMeta refundDetailsCTAMeta, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = pastOrderCTAEnum;
        this.priority = i2;
        this.title = str;
        this.sub_title = str2;
        this.super_script_text = str3;
        this.is_enabled = z;
        this.link = str4;
        this.reorder_meta = reorderCTAMeta;
        this.rate_order_meta = ratingCTAMeta;
        this.rate_food_meta = ratingCTAMeta2;
        this.rate_delivery_meta = ratingCTAMeta3;
        this.refund_details_meta = refundDetailsCTAMeta;
        this.cta_meta = (Map) Internal.immutableCopyOfStruct("cta_meta", map);
        if (Internal.countNonNull(reorderCTAMeta, ratingCTAMeta, ratingCTAMeta2, ratingCTAMeta3, refundDetailsCTAMeta) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of reorder_meta, rate_order_meta, rate_food_meta, rate_delivery_meta, refund_details_meta may be non-null");
        throw null;
    }
}
