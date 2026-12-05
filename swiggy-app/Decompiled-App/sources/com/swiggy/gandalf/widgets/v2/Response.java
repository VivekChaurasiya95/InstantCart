package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.payu.threeDS2.constants.LoggingConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import j$.time.Instant;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b$\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BÃ\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\f\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\"R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\"R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b(\u0010\"R\"\u0010\f\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b,\u0010\"R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010-\u001a\u0004\b.\u0010/R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00100\u001a\u0004\b1\u00102R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00103\u001a\u0004\b4\u00105R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00106\u001a\u0004\b7\u00108R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00109\u001a\u0004\b:\u0010;R\u001a\u0010\u0018\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010 \u001a\u0004\b<\u0010\"R\u001a\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010 \u001a\u0004\b=\u0010\"R\u001a\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010 \u001a\u0004\b>\u0010\"R\u001a\u0010\u001b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b?\u0010\"¨\u0006@"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Response;", "Lcom/squareup/wire/Message;", "", "", "tid", "sid", "device_id", "", "bcp_mode", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "j$/time/Instant", "Lcom/squareup/wire/Instant;", "api_time", "source", "Lcom/swiggy/gandalf/widgets/v2/SuccessResponse;", "success", "Lcom/swiggy/gandalf/widgets/v2/FailureResponse;", LoggingConstants.FAILURE, "Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse;", "skeleton", "Lcom/swiggy/gandalf/widgets/v2/PollingResponse;", "polling_widgets", "Lcom/swiggy/gandalf/widgets/v2/AggregatedBLResponse;", "aggregated_bl_response", "jid", "encoded_location_ctx", "encoded_loyalty_ctx", "first_psegment_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lj$/time/Instant;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/SuccessResponse;Lcom/swiggy/gandalf/widgets/v2/FailureResponse;Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse;Lcom/swiggy/gandalf/widgets/v2/PollingResponse;Lcom/swiggy/gandalf/widgets/v2/AggregatedBLResponse;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTid", "()Ljava/lang/String;", "getSid", "getDevice_id", "Z", "getBcp_mode", "()Z", "getRequest_id", "Lj$/time/Instant;", "getApi_time", "()Lj$/time/Instant;", "getSource", "Lcom/swiggy/gandalf/widgets/v2/SuccessResponse;", "getSuccess", "()Lcom/swiggy/gandalf/widgets/v2/SuccessResponse;", "Lcom/swiggy/gandalf/widgets/v2/FailureResponse;", "getFailure", "()Lcom/swiggy/gandalf/widgets/v2/FailureResponse;", "Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse;", "getSkeleton", "()Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse;", "Lcom/swiggy/gandalf/widgets/v2/PollingResponse;", "getPolling_widgets", "()Lcom/swiggy/gandalf/widgets/v2/PollingResponse;", "Lcom/swiggy/gandalf/widgets/v2/AggregatedBLResponse;", "getAggregated_bl_response", "()Lcom/swiggy/gandalf/widgets/v2/AggregatedBLResponse;", "getJid", "getEncoded_location_ctx", "getEncoded_loyalty_ctx", "getFirst_psegment_id", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Response extends Message {

    @NotNull
    public static final ProtoAdapter<Response> ADAPTER = new gk(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Response.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Response", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AggregatedBLResponse#ADAPTER", jsonName = "aggregatedBlResponse", oneofName = "base_response", schemaIndex = 11, tag = 25)
    private final AggregatedBLResponse aggregated_bl_response;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INSTANT", jsonName = "apiTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Instant api_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "bcpMode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean bcp_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = CLConstants.SALT_FIELD_DEVICE_ID, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String device_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "encodedLocationCtx", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 9)
    @NotNull
    private final String encoded_location_ctx;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "encodedLoyaltyCtx", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 10)
    @NotNull
    private final String encoded_loyalty_ctx;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FailureResponse#ADAPTER", oneofName = "base_response", schemaIndex = 8, tag = 22)
    private final FailureResponse failure;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "firstPsegmentId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 11)
    @NotNull
    private final String first_psegment_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 8)
    @NotNull
    private final String jid;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PollingResponse#ADAPTER", jsonName = "pollingWidgets", oneofName = "base_response", schemaIndex = 10, tag = 24)
    private final PollingResponse polling_widgets;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "requestId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String request_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String sid;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SkeletonAPISuccessResponse#ADAPTER", oneofName = "base_response", schemaIndex = 9, tag = 23)
    private final SkeletonAPISuccessResponse skeleton;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String source;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SuccessResponse#ADAPTER", oneofName = "base_response", schemaIndex = 7, tag = 21)
    private final SuccessResponse success;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String tid;

    public /* synthetic */ Response(String str, String str2, String str3, boolean z, String str4, Instant instant, String str5, SuccessResponse successResponse, FailureResponse failureResponse, SkeletonAPISuccessResponse skeletonAPISuccessResponse, PollingResponse pollingResponse, AggregatedBLResponse aggregatedBLResponse, String str6, String str7, String str8, String str9, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? null : instant, (i2 & 64) != 0 ? "" : str5, (i2 & 128) != 0 ? null : successResponse, (i2 & 256) != 0 ? null : failureResponse, (i2 & 512) != 0 ? null : skeletonAPISuccessResponse, (i2 & 1024) != 0 ? null : pollingResponse, (i2 & Barcode.FORMAT_PDF417) == 0 ? aggregatedBLResponse : null, (i2 & 4096) != 0 ? "" : str6, (i2 & 8192) != 0 ? "" : str7, (i2 & 16384) != 0 ? "" : str8, (i2 & MessageValidator.MAX_MESSAGE_LEN) == 0 ? str9 : "", (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ByteString.f88811d : byteString);
    }

    public static Response a(Response response, Instant instant, SuccessResponse successResponse, FailureResponse failureResponse, SkeletonAPISuccessResponse skeletonAPISuccessResponse, PollingResponse pollingResponse, AggregatedBLResponse aggregatedBLResponse, ByteString byteString) {
        String str = response.tid;
        String str2 = response.sid;
        String str3 = response.device_id;
        boolean z = response.bcp_mode;
        String str4 = response.request_id;
        String str5 = response.source;
        String str6 = response.jid;
        String str7 = response.encoded_location_ctx;
        String str8 = response.encoded_loyalty_ctx;
        String str9 = response.first_psegment_id;
        response.getClass();
        return new Response(str, str2, str3, z, str4, instant, str5, successResponse, failureResponse, skeletonAPISuccessResponse, pollingResponse, aggregatedBLResponse, str6, str7, str8, str9, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Response)) {
            return false;
        }
        Response response = (Response) obj;
        return Intrinsics.e(unknownFields(), response.unknownFields()) && Intrinsics.e(this.tid, response.tid) && Intrinsics.e(this.sid, response.sid) && Intrinsics.e(this.device_id, response.device_id) && this.bcp_mode == response.bcp_mode && Intrinsics.e(this.request_id, response.request_id) && Intrinsics.e(this.api_time, response.api_time) && Intrinsics.e(this.source, response.source) && Intrinsics.e(this.success, response.success) && Intrinsics.e(this.failure, response.failure) && Intrinsics.e(this.skeleton, response.skeleton) && Intrinsics.e(this.polling_widgets, response.polling_widgets) && Intrinsics.e(this.aggregated_bl_response, response.aggregated_bl_response) && Intrinsics.e(this.jid, response.jid) && Intrinsics.e(this.encoded_location_ctx, response.encoded_location_ctx) && Intrinsics.e(this.encoded_loyalty_ctx, response.encoded_loyalty_ctx) && Intrinsics.e(this.first_psegment_id, response.first_psegment_id);
    }

    public final AggregatedBLResponse getAggregated_bl_response() {
        return this.aggregated_bl_response;
    }

    public final Instant getApi_time() {
        return this.api_time;
    }

    public final boolean getBcp_mode() {
        return this.bcp_mode;
    }

    @NotNull
    public final String getDevice_id() {
        return this.device_id;
    }

    @NotNull
    public final String getEncoded_location_ctx() {
        return this.encoded_location_ctx;
    }

    @NotNull
    public final String getEncoded_loyalty_ctx() {
        return this.encoded_loyalty_ctx;
    }

    public final FailureResponse getFailure() {
        return this.failure;
    }

    @NotNull
    public final String getFirst_psegment_id() {
        return this.first_psegment_id;
    }

    @NotNull
    public final String getJid() {
        return this.jid;
    }

    public final PollingResponse getPolling_widgets() {
        return this.polling_widgets;
    }

    @NotNull
    public final String getRequest_id() {
        return this.request_id;
    }

    @NotNull
    public final String getSid() {
        return this.sid;
    }

    public final SkeletonAPISuccessResponse getSkeleton() {
        return this.skeleton;
    }

    @NotNull
    public final String getSource() {
        return this.source;
    }

    public final SuccessResponse getSuccess() {
        return this.success;
    }

    @NotNull
    public final String getTid() {
        return this.tid;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.tid), 37, this.sid), 37, this.device_id), 37, this.bcp_mode), 37, this.request_id);
        Instant instant = this.api_time;
        int iB2 = defpackage.w.b((iB + (instant != null ? instant.hashCode() : 0)) * 37, 37, this.source);
        SuccessResponse successResponse = this.success;
        int iHashCode = (iB2 + (successResponse != null ? successResponse.hashCode() : 0)) * 37;
        FailureResponse failureResponse = this.failure;
        int iHashCode2 = (iHashCode + (failureResponse != null ? failureResponse.hashCode() : 0)) * 37;
        SkeletonAPISuccessResponse skeletonAPISuccessResponse = this.skeleton;
        int iHashCode3 = (iHashCode2 + (skeletonAPISuccessResponse != null ? skeletonAPISuccessResponse.hashCode() : 0)) * 37;
        PollingResponse pollingResponse = this.polling_widgets;
        int iHashCode4 = (iHashCode3 + (pollingResponse != null ? pollingResponse.hashCode() : 0)) * 37;
        AggregatedBLResponse aggregatedBLResponse = this.aggregated_bl_response;
        int iHashCode5 = this.first_psegment_id.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b((iHashCode4 + (aggregatedBLResponse != null ? aggregatedBLResponse.hashCode() : 0)) * 37, 37, this.jid), 37, this.encoded_location_ctx), 37, this.encoded_loyalty_ctx);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("tid=", Internal.sanitize(this.tid), arrayList);
        com.google.android.gms.internal.ads.a.v("sid=", Internal.sanitize(this.sid), arrayList);
        com.google.android.gms.internal.ads.a.v("device_id=", Internal.sanitize(this.device_id), arrayList);
        com.appsflyer.internal.k.y("bcp_mode=", arrayList, this.bcp_mode);
        com.google.android.gms.internal.ads.a.v("request_id=", Internal.sanitize(this.request_id), arrayList);
        Instant instant = this.api_time;
        if (instant != null) {
            arrayList.add("api_time=" + instant);
        }
        com.google.android.gms.internal.ads.a.v("source=", Internal.sanitize(this.source), arrayList);
        SuccessResponse successResponse = this.success;
        if (successResponse != null) {
            arrayList.add("success=" + successResponse);
        }
        FailureResponse failureResponse = this.failure;
        if (failureResponse != null) {
            arrayList.add("failure=" + failureResponse);
        }
        SkeletonAPISuccessResponse skeletonAPISuccessResponse = this.skeleton;
        if (skeletonAPISuccessResponse != null) {
            arrayList.add("skeleton=" + skeletonAPISuccessResponse);
        }
        PollingResponse pollingResponse = this.polling_widgets;
        if (pollingResponse != null) {
            arrayList.add("polling_widgets=" + pollingResponse);
        }
        AggregatedBLResponse aggregatedBLResponse = this.aggregated_bl_response;
        if (aggregatedBLResponse != null) {
            arrayList.add("aggregated_bl_response=" + aggregatedBLResponse);
        }
        com.google.android.gms.internal.ads.a.v("jid=", Internal.sanitize(this.jid), arrayList);
        com.google.android.gms.internal.ads.a.v("encoded_location_ctx=", Internal.sanitize(this.encoded_location_ctx), arrayList);
        com.google.android.gms.internal.ads.a.v("encoded_loyalty_ctx=", Internal.sanitize(this.encoded_loyalty_ctx), arrayList);
        com.google.android.gms.internal.ads.a.v("first_psegment_id=", Internal.sanitize(this.first_psegment_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Response{", "}", null, 56);
    }

    public Response() {
        this(null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
    }

    public Response(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @NotNull String str4, Instant instant, @NotNull String str5, SuccessResponse successResponse, FailureResponse failureResponse, SkeletonAPISuccessResponse skeletonAPISuccessResponse, PollingResponse pollingResponse, AggregatedBLResponse aggregatedBLResponse, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.tid = str;
        this.sid = str2;
        this.device_id = str3;
        this.bcp_mode = z;
        this.request_id = str4;
        this.api_time = instant;
        this.source = str5;
        this.success = successResponse;
        this.failure = failureResponse;
        this.skeleton = skeletonAPISuccessResponse;
        this.polling_widgets = pollingResponse;
        this.aggregated_bl_response = aggregatedBLResponse;
        this.jid = str6;
        this.encoded_location_ctx = str7;
        this.encoded_loyalty_ctx = str8;
        this.first_psegment_id = str9;
        if (Internal.countNonNull(successResponse, failureResponse, skeletonAPISuccessResponse, pollingResponse, aggregatedBLResponse) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of success, failure, skeleton, polling_widgets, aggregated_bl_response may be non-null");
        throw null;
    }
}
