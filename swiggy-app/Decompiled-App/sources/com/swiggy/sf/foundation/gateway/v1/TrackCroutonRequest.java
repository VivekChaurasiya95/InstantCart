package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/TrackCroutonRequest;", "Lcom/squareup/wire/Message;", "", "", "business_line", "", "order_ids", "Lcom/swiggy/sf/foundation/gateway/v1/ReturnPollInfo;", "returns", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getBusiness_line", "()Ljava/lang/String;", "Ljava/util/List;", "getOrder_ids", "()Ljava/util/List;", "getReturns", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackCroutonRequest extends Message {

    @NotNull
    public static final ProtoAdapter<TrackCroutonRequest> ADAPTER = new y0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TrackCroutonRequest.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.TrackCroutonRequest", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/overlay_polling_request.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "businessLine", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String business_line;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderIds", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<String> order_ids;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.ReturnPollInfo#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<ReturnPollInfo> returns;

    public TrackCroutonRequest(String str, List list, List list2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? EmptyList.f87280a : list2, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static TrackCroutonRequest a(TrackCroutonRequest trackCroutonRequest, List list, ByteString byteString) {
        String str = trackCroutonRequest.business_line;
        List<String> list2 = trackCroutonRequest.order_ids;
        trackCroutonRequest.getClass();
        return new TrackCroutonRequest(str, list2, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrackCroutonRequest)) {
            return false;
        }
        TrackCroutonRequest trackCroutonRequest = (TrackCroutonRequest) obj;
        return Intrinsics.e(unknownFields(), trackCroutonRequest.unknownFields()) && Intrinsics.e(this.business_line, trackCroutonRequest.business_line) && Intrinsics.e(this.order_ids, trackCroutonRequest.order_ids) && Intrinsics.e(this.returns, trackCroutonRequest.returns);
    }

    @NotNull
    public final String getBusiness_line() {
        return this.business_line;
    }

    @NotNull
    public final List<String> getOrder_ids() {
        return this.order_ids;
    }

    @NotNull
    public final List<ReturnPollInfo> getReturns() {
        return this.returns;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.returns.hashCode() + androidx.camera.camera2.internal.l.d(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.business_line), 37, this.order_ids);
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
        com.google.android.gms.internal.ads.a.v("business_line=", Internal.sanitize(this.business_line), arrayList);
        if (!this.order_ids.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("order_ids=", Internal.sanitize(this.order_ids), arrayList);
        }
        if (!this.returns.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("returns=", arrayList, this.returns);
        }
        return CollectionsKt.b0(arrayList, ", ", "TrackCroutonRequest{", "}", null, 56);
    }

    public TrackCroutonRequest() {
        this(null, null, null, null, 15, null);
    }

    public TrackCroutonRequest(@NotNull String str, @NotNull List<String> list, @NotNull List<ReturnPollInfo> list2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.business_line = str;
        this.order_ids = Internal.immutableCopyOf("order_ids", list);
        this.returns = Internal.immutableCopyOf("returns", list2);
    }
}
