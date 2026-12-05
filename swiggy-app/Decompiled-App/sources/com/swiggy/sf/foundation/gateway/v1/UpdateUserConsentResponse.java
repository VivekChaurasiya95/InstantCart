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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/UpdateUserConsentResponse;", "Lcom/squareup/wire/Message;", "", "", "status_code", "", "status_message", "Lokio/ByteString;", "unknownFields", "<init>", "(ILjava/lang/String;Lokio/ByteString;)V", "I", "getStatus_code", "()I", "Ljava/lang/String;", "getStatus_message", "()Ljava/lang/String;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class UpdateUserConsentResponse extends Message {

    @NotNull
    public static final ProtoAdapter<UpdateUserConsentResponse> ADAPTER = new a1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(UpdateUserConsentResponse.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.UpdateUserConsentResponse", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/user_consent.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "statusCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int status_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "statusMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String status_message;

    public /* synthetic */ UpdateUserConsentResponse(int i2, String str, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static UpdateUserConsentResponse a(UpdateUserConsentResponse updateUserConsentResponse, ByteString byteString) {
        int i2 = updateUserConsentResponse.status_code;
        String str = updateUserConsentResponse.status_message;
        updateUserConsentResponse.getClass();
        return new UpdateUserConsentResponse(i2, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateUserConsentResponse)) {
            return false;
        }
        UpdateUserConsentResponse updateUserConsentResponse = (UpdateUserConsentResponse) obj;
        return Intrinsics.e(unknownFields(), updateUserConsentResponse.unknownFields()) && this.status_code == updateUserConsentResponse.status_code && Intrinsics.e(this.status_message, updateUserConsentResponse.status_message);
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
        int iHashCode = this.status_message.hashCode() + androidx.camera.camera2.internal.l.b(this.status_code, unknownFields().hashCode() * 37, 37);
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
        return CollectionsKt.b0(arrayList, ", ", "UpdateUserConsentResponse{", "}", null, 56);
    }

    public UpdateUserConsentResponse() {
        this(0, null, null, 7, null);
    }

    public UpdateUserConsentResponse(int i2, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.status_code = i2;
        this.status_message = str;
    }
}
