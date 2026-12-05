package com.swiggy.sf.foundation.gateway.v1;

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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/RequestEnricherDebugResponse;", "Lcom/squareup/wire/Message;", "", "", "enricher", "enricher_response", "enricher_err", "enricher_req", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getEnricher", "()Ljava/lang/String;", "getEnricher_response", "getEnricher_err", "getEnricher_req", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RequestEnricherDebugResponse extends Message {

    @NotNull
    public static final ProtoAdapter<RequestEnricherDebugResponse> ADAPTER = new p0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RequestEnricherDebugResponse.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.RequestEnricherDebugResponse", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/settings_response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "Enricher", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String enricher;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "EnricherErr", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String enricher_err;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "EnricherReq", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String enricher_req;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "EnricherResponse", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String enricher_response;

    public /* synthetic */ RequestEnricherDebugResponse(String str, String str2, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static RequestEnricherDebugResponse a(RequestEnricherDebugResponse requestEnricherDebugResponse, ByteString byteString) {
        String str = requestEnricherDebugResponse.enricher;
        String str2 = requestEnricherDebugResponse.enricher_response;
        String str3 = requestEnricherDebugResponse.enricher_err;
        String str4 = requestEnricherDebugResponse.enricher_req;
        requestEnricherDebugResponse.getClass();
        return new RequestEnricherDebugResponse(str, str2, str3, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RequestEnricherDebugResponse)) {
            return false;
        }
        RequestEnricherDebugResponse requestEnricherDebugResponse = (RequestEnricherDebugResponse) obj;
        return Intrinsics.e(unknownFields(), requestEnricherDebugResponse.unknownFields()) && Intrinsics.e(this.enricher, requestEnricherDebugResponse.enricher) && Intrinsics.e(this.enricher_response, requestEnricherDebugResponse.enricher_response) && Intrinsics.e(this.enricher_err, requestEnricherDebugResponse.enricher_err) && Intrinsics.e(this.enricher_req, requestEnricherDebugResponse.enricher_req);
    }

    @NotNull
    public final String getEnricher() {
        return this.enricher;
    }

    @NotNull
    public final String getEnricher_err() {
        return this.enricher_err;
    }

    @NotNull
    public final String getEnricher_req() {
        return this.enricher_req;
    }

    @NotNull
    public final String getEnricher_response() {
        return this.enricher_response;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.enricher_req.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.enricher), 37, this.enricher_response), 37, this.enricher_err);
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
        com.google.android.gms.internal.ads.a.v("enricher=", Internal.sanitize(this.enricher), arrayList);
        com.google.android.gms.internal.ads.a.v("enricher_response=", Internal.sanitize(this.enricher_response), arrayList);
        com.google.android.gms.internal.ads.a.v("enricher_err=", Internal.sanitize(this.enricher_err), arrayList);
        com.google.android.gms.internal.ads.a.v("enricher_req=", Internal.sanitize(this.enricher_req), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "RequestEnricherDebugResponse{", "}", null, 56);
    }

    public RequestEnricherDebugResponse() {
        this(null, null, null, null, null, 31, null);
    }

    public RequestEnricherDebugResponse(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.enricher = str;
        this.enricher_response = str2;
        this.enricher_err = str3;
        this.enricher_req = str4;
    }
}
