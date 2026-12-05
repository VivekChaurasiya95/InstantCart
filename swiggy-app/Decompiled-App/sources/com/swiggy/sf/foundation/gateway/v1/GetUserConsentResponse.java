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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/GetUserConsentResponse;", "Lcom/squareup/wire/Message;", "", "", "status_code", "", "status_message", "Lcom/swiggy/sf/foundation/gateway/v1/ConsentPageDetails;", "page_details", "Lokio/ByteString;", "unknownFields", "<init>", "(ILjava/lang/String;Lcom/swiggy/sf/foundation/gateway/v1/ConsentPageDetails;Lokio/ByteString;)V", "I", "getStatus_code", "()I", "Ljava/lang/String;", "getStatus_message", "()Ljava/lang/String;", "Lcom/swiggy/sf/foundation/gateway/v1/ConsentPageDetails;", "getPage_details", "()Lcom/swiggy/sf/foundation/gateway/v1/ConsentPageDetails;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GetUserConsentResponse extends Message {

    @NotNull
    public static final ProtoAdapter<GetUserConsentResponse> ADAPTER = new l(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GetUserConsentResponse.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.GetUserConsentResponse", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/user_consent.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.ConsentPageDetails#ADAPTER", jsonName = "pageDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ConsentPageDetails page_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "statusCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int status_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "statusMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String status_message;

    public /* synthetic */ GetUserConsentResponse(int i2, String str, ConsentPageDetails consentPageDetails, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? null : consentPageDetails, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static GetUserConsentResponse a(GetUserConsentResponse getUserConsentResponse, ConsentPageDetails consentPageDetails, ByteString byteString) {
        int i2 = getUserConsentResponse.status_code;
        String str = getUserConsentResponse.status_message;
        getUserConsentResponse.getClass();
        return new GetUserConsentResponse(i2, str, consentPageDetails, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetUserConsentResponse)) {
            return false;
        }
        GetUserConsentResponse getUserConsentResponse = (GetUserConsentResponse) obj;
        return Intrinsics.e(unknownFields(), getUserConsentResponse.unknownFields()) && this.status_code == getUserConsentResponse.status_code && Intrinsics.e(this.status_message, getUserConsentResponse.status_message) && Intrinsics.e(this.page_details, getUserConsentResponse.page_details);
    }

    public final ConsentPageDetails getPage_details() {
        return this.page_details;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    @NotNull
    public final String getStatus_message() {
        return this.status_message;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.b(this.status_code, unknownFields().hashCode() * 37, 37), 37, this.status_message);
        ConsentPageDetails consentPageDetails = this.page_details;
        int iHashCode = iB + (consentPageDetails != null ? consentPageDetails.hashCode() : 0);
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
        com.appsflyer.internal.k.q(this.status_code, "status_code=", arrayList);
        com.google.android.gms.internal.ads.a.v("status_message=", Internal.sanitize(this.status_message), arrayList);
        ConsentPageDetails consentPageDetails = this.page_details;
        if (consentPageDetails != null) {
            arrayList.add("page_details=" + consentPageDetails);
        }
        return CollectionsKt.b0(arrayList, ", ", "GetUserConsentResponse{", "}", null, 56);
    }

    public GetUserConsentResponse() {
        this(0, null, null, null, 15, null);
    }

    public GetUserConsentResponse(int i2, @NotNull String str, ConsentPageDetails consentPageDetails, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.status_code = i2;
        this.status_message = str;
        this.page_details = consentPageDetails;
    }
}
