package com.swiggy.instamartgateway.discovery.v1;

import com.google.gson.internal.c;
import com.payu.threeDS2.constants.LoggingConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.FailureResponse;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import defpackage.w;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B[\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001a\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/swiggy/instamartgateway/discovery/v1/EvaluatePageResponse;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/SuccessResponse;", "success", "Lcom/swiggy/gandalf/widgets/v2/FailureResponse;", LoggingConstants.FAILURE, "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "tid", "sid", "jid", "encoded_loyalty_ctx", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/SuccessResponse;Lcom/swiggy/gandalf/widgets/v2/FailureResponse;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/SuccessResponse;", "getSuccess", "()Lcom/swiggy/gandalf/widgets/v2/SuccessResponse;", "Lcom/swiggy/gandalf/widgets/v2/FailureResponse;", "getFailure", "()Lcom/swiggy/gandalf/widgets/v2/FailureResponse;", "Ljava/lang/String;", "getRequest_id", "()Ljava/lang/String;", "getTid", "getSid", "getJid", "getEncoded_loyalty_ctx", "instamartgateway_discovery_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EvaluatePageResponse extends Message {

    @NotNull
    public static final ProtoAdapter<EvaluatePageResponse> ADAPTER = new a(FieldEncoding.LENGTH_DELIMITED, q.a(EvaluatePageResponse.class), "type.googleapis.com/com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse", Syntax.PROTO_3, null, "com/swiggy/instamartgateway/discovery/v1/instamart_discovery_api.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "encodedLoyaltyCtx", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String encoded_loyalty_ctx;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FailureResponse#ADAPTER", oneofName = "base_response", schemaIndex = 1, tag = 2)
    private final FailureResponse failure;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String jid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "requestId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String request_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String sid;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SuccessResponse#ADAPTER", oneofName = "base_response", schemaIndex = 0, tag = 1)
    private final SuccessResponse success;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String tid;

    public /* synthetic */ EvaluatePageResponse(SuccessResponse successResponse, FailureResponse failureResponse, String str, String str2, String str3, String str4, String str5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : successResponse, (i2 & 2) != 0 ? null : failureResponse, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? "" : str5, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static EvaluatePageResponse a(EvaluatePageResponse evaluatePageResponse, SuccessResponse successResponse, FailureResponse failureResponse, ByteString byteString) {
        String str = evaluatePageResponse.request_id;
        String str2 = evaluatePageResponse.tid;
        String str3 = evaluatePageResponse.sid;
        String str4 = evaluatePageResponse.jid;
        String str5 = evaluatePageResponse.encoded_loyalty_ctx;
        evaluatePageResponse.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        byteString.getClass();
        return new EvaluatePageResponse(successResponse, failureResponse, str, str2, str3, str4, str5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EvaluatePageResponse)) {
            return false;
        }
        EvaluatePageResponse evaluatePageResponse = (EvaluatePageResponse) obj;
        return Intrinsics.e(unknownFields(), evaluatePageResponse.unknownFields()) && Intrinsics.e(this.success, evaluatePageResponse.success) && Intrinsics.e(this.failure, evaluatePageResponse.failure) && Intrinsics.e(this.request_id, evaluatePageResponse.request_id) && Intrinsics.e(this.tid, evaluatePageResponse.tid) && Intrinsics.e(this.sid, evaluatePageResponse.sid) && Intrinsics.e(this.jid, evaluatePageResponse.jid) && Intrinsics.e(this.encoded_loyalty_ctx, evaluatePageResponse.encoded_loyalty_ctx);
    }

    @NotNull
    public final String getEncoded_loyalty_ctx() {
        return this.encoded_loyalty_ctx;
    }

    public final FailureResponse getFailure() {
        return this.failure;
    }

    @NotNull
    public final String getJid() {
        return this.jid;
    }

    @NotNull
    public final String getRequest_id() {
        return this.request_id;
    }

    @NotNull
    public final String getSid() {
        return this.sid;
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
        int iHashCode = unknownFields().hashCode() * 37;
        SuccessResponse successResponse = this.success;
        int iHashCode2 = (iHashCode + (successResponse != null ? successResponse.hashCode() : 0)) * 37;
        FailureResponse failureResponse = this.failure;
        int iHashCode3 = this.encoded_loyalty_ctx.hashCode() + w.b(w.b(w.b(w.b((iHashCode2 + (failureResponse != null ? failureResponse.hashCode() : 0)) * 37, 37, this.request_id), 37, this.tid), 37, this.sid), 37, this.jid);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        SuccessResponse successResponse = this.success;
        if (successResponse != null) {
            arrayList.add("success=" + successResponse);
        }
        FailureResponse failureResponse = this.failure;
        if (failureResponse != null) {
            arrayList.add("failure=" + failureResponse);
        }
        com.google.android.gms.internal.ads.a.v("request_id=", Internal.sanitize(this.request_id), arrayList);
        com.google.android.gms.internal.ads.a.v("tid=", Internal.sanitize(this.tid), arrayList);
        com.google.android.gms.internal.ads.a.v("sid=", Internal.sanitize(this.sid), arrayList);
        com.google.android.gms.internal.ads.a.v("jid=", Internal.sanitize(this.jid), arrayList);
        com.google.android.gms.internal.ads.a.v("encoded_loyalty_ctx=", Internal.sanitize(this.encoded_loyalty_ctx), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "EvaluatePageResponse{", "}", null, 56);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EvaluatePageResponse(SuccessResponse successResponse, FailureResponse failureResponse, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        byteString.getClass();
        this.success = successResponse;
        this.failure = failureResponse;
        this.request_id = str;
        this.tid = str2;
        this.sid = str3;
        this.jid = str4;
        this.encoded_loyalty_ctx = str5;
        if (Internal.countNonNull(successResponse, failureResponse) <= 1) {
            return;
        }
        c.t("At most one of success, failure may be non-null");
        throw null;
    }

    public EvaluatePageResponse() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }
}
