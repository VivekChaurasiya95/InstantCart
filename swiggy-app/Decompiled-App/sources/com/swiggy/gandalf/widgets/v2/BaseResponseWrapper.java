package com.swiggy.gandalf.widgets.v2;

import com.payu.threeDS2.constants.LoggingConstants;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BaseResponseWrapper;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/SuccessResponse;", "success", "Lcom/swiggy/gandalf/widgets/v2/FailureResponse;", LoggingConstants.FAILURE, "Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse;", "skeleton", "Lcom/swiggy/gandalf/widgets/v2/PollingResponse;", "polling_widgets", "Lcom/swiggy/gandalf/widgets/v2/AggregatedBLResponse;", "aggregated_bl_response", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/SuccessResponse;Lcom/swiggy/gandalf/widgets/v2/FailureResponse;Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse;Lcom/swiggy/gandalf/widgets/v2/PollingResponse;Lcom/swiggy/gandalf/widgets/v2/AggregatedBLResponse;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/SuccessResponse;", "getSuccess", "()Lcom/swiggy/gandalf/widgets/v2/SuccessResponse;", "Lcom/swiggy/gandalf/widgets/v2/FailureResponse;", "getFailure", "()Lcom/swiggy/gandalf/widgets/v2/FailureResponse;", "Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse;", "getSkeleton", "()Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse;", "Lcom/swiggy/gandalf/widgets/v2/PollingResponse;", "getPolling_widgets", "()Lcom/swiggy/gandalf/widgets/v2/PollingResponse;", "Lcom/swiggy/gandalf/widgets/v2/AggregatedBLResponse;", "getAggregated_bl_response", "()Lcom/swiggy/gandalf/widgets/v2/AggregatedBLResponse;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BaseResponseWrapper extends Message {

    @NotNull
    public static final ProtoAdapter<BaseResponseWrapper> ADAPTER = new u0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BaseResponseWrapper.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.BaseResponseWrapper", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AggregatedBLResponse#ADAPTER", jsonName = "aggregatedBlResponse", oneofName = "base_response", schemaIndex = 4, tag = 5)
    private final AggregatedBLResponse aggregated_bl_response;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FailureResponse#ADAPTER", oneofName = "base_response", schemaIndex = 1, tag = 2)
    private final FailureResponse failure;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PollingResponse#ADAPTER", jsonName = "pollingWidgets", oneofName = "base_response", schemaIndex = 3, tag = 4)
    private final PollingResponse polling_widgets;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SkeletonAPISuccessResponse#ADAPTER", oneofName = "base_response", schemaIndex = 2, tag = 3)
    private final SkeletonAPISuccessResponse skeleton;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SuccessResponse#ADAPTER", oneofName = "base_response", schemaIndex = 0, tag = 1)
    private final SuccessResponse success;

    public /* synthetic */ BaseResponseWrapper(SuccessResponse successResponse, FailureResponse failureResponse, SkeletonAPISuccessResponse skeletonAPISuccessResponse, PollingResponse pollingResponse, AggregatedBLResponse aggregatedBLResponse, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : successResponse, (i2 & 2) != 0 ? null : failureResponse, (i2 & 4) != 0 ? null : skeletonAPISuccessResponse, (i2 & 8) != 0 ? null : pollingResponse, (i2 & 16) != 0 ? null : aggregatedBLResponse, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BaseResponseWrapper)) {
            return false;
        }
        BaseResponseWrapper baseResponseWrapper = (BaseResponseWrapper) obj;
        return Intrinsics.e(unknownFields(), baseResponseWrapper.unknownFields()) && Intrinsics.e(this.success, baseResponseWrapper.success) && Intrinsics.e(this.failure, baseResponseWrapper.failure) && Intrinsics.e(this.skeleton, baseResponseWrapper.skeleton) && Intrinsics.e(this.polling_widgets, baseResponseWrapper.polling_widgets) && Intrinsics.e(this.aggregated_bl_response, baseResponseWrapper.aggregated_bl_response);
    }

    public final AggregatedBLResponse getAggregated_bl_response() {
        return this.aggregated_bl_response;
    }

    public final FailureResponse getFailure() {
        return this.failure;
    }

    public final PollingResponse getPolling_widgets() {
        return this.polling_widgets;
    }

    public final SkeletonAPISuccessResponse getSkeleton() {
        return this.skeleton;
    }

    public final SuccessResponse getSuccess() {
        return this.success;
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
        int iHashCode3 = (iHashCode2 + (failureResponse != null ? failureResponse.hashCode() : 0)) * 37;
        SkeletonAPISuccessResponse skeletonAPISuccessResponse = this.skeleton;
        int iHashCode4 = (iHashCode3 + (skeletonAPISuccessResponse != null ? skeletonAPISuccessResponse.hashCode() : 0)) * 37;
        PollingResponse pollingResponse = this.polling_widgets;
        int iHashCode5 = (iHashCode4 + (pollingResponse != null ? pollingResponse.hashCode() : 0)) * 37;
        AggregatedBLResponse aggregatedBLResponse = this.aggregated_bl_response;
        int iHashCode6 = iHashCode5 + (aggregatedBLResponse != null ? aggregatedBLResponse.hashCode() : 0);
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
        return CollectionsKt.b0(arrayList, ", ", "BaseResponseWrapper{", "}", null, 56);
    }

    public BaseResponseWrapper() {
        this(null, null, null, null, null, null, 63, null);
    }

    public BaseResponseWrapper(SuccessResponse successResponse, FailureResponse failureResponse, SkeletonAPISuccessResponse skeletonAPISuccessResponse, PollingResponse pollingResponse, AggregatedBLResponse aggregatedBLResponse, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.success = successResponse;
        this.failure = failureResponse;
        this.skeleton = skeletonAPISuccessResponse;
        this.polling_widgets = pollingResponse;
        this.aggregated_bl_response = aggregatedBLResponse;
        if (Internal.countNonNull(successResponse, failureResponse, skeletonAPISuccessResponse, pollingResponse, aggregatedBLResponse) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of success, failure, skeleton, polling_widgets, aggregated_bl_response may be non-null");
        throw null;
    }
}
