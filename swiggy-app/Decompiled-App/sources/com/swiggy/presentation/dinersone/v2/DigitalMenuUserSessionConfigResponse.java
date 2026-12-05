package com.swiggy.presentation.dinersone.v2;

import androidx.camera.camera2.internal.l;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/DigitalMenuUserSessionConfigResponse;", "Lcom/squareup/wire/Message;", "", "", "status_code", "", "status_message", "Lcom/swiggy/presentation/dinersone/v2/DigitalMenuUserSessionConfig;", PaymentConstants.Category.CONFIG, "Lokio/ByteString;", "unknownFields", "<init>", "(ILjava/lang/String;Lcom/swiggy/presentation/dinersone/v2/DigitalMenuUserSessionConfig;Lokio/ByteString;)V", "I", "getStatus_code", "()I", "Ljava/lang/String;", "getStatus_message", "()Ljava/lang/String;", "Lcom/swiggy/presentation/dinersone/v2/DigitalMenuUserSessionConfig;", "getConfig", "()Lcom/swiggy/presentation/dinersone/v2/DigitalMenuUserSessionConfig;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DigitalMenuUserSessionConfigResponse extends Message {

    @NotNull
    public static final ProtoAdapter<DigitalMenuUserSessionConfigResponse> ADAPTER = new d(FieldEncoding.LENGTH_DELIMITED, q.a(DigitalMenuUserSessionConfigResponse.class), "type.googleapis.com/swiggy.presentation.dinersone.v2.DigitalMenuUserSessionConfigResponse", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v2/digital_menu_user_session_config.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v2.DigitalMenuUserSessionConfig#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final DigitalMenuUserSessionConfig config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "statusCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int status_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "statusMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String status_message;

    public /* synthetic */ DigitalMenuUserSessionConfigResponse(int i2, String str, DigitalMenuUserSessionConfig digitalMenuUserSessionConfig, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? null : digitalMenuUserSessionConfig, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static DigitalMenuUserSessionConfigResponse a(DigitalMenuUserSessionConfigResponse digitalMenuUserSessionConfigResponse, DigitalMenuUserSessionConfig digitalMenuUserSessionConfig, ByteString byteString) {
        int i2 = digitalMenuUserSessionConfigResponse.status_code;
        String str = digitalMenuUserSessionConfigResponse.status_message;
        digitalMenuUserSessionConfigResponse.getClass();
        return new DigitalMenuUserSessionConfigResponse(i2, str, digitalMenuUserSessionConfig, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DigitalMenuUserSessionConfigResponse)) {
            return false;
        }
        DigitalMenuUserSessionConfigResponse digitalMenuUserSessionConfigResponse = (DigitalMenuUserSessionConfigResponse) obj;
        return Intrinsics.e(unknownFields(), digitalMenuUserSessionConfigResponse.unknownFields()) && this.status_code == digitalMenuUserSessionConfigResponse.status_code && Intrinsics.e(this.status_message, digitalMenuUserSessionConfigResponse.status_message) && Intrinsics.e(this.config, digitalMenuUserSessionConfigResponse.config);
    }

    public final DigitalMenuUserSessionConfig getConfig() {
        return this.config;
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
        int iB = w.b(l.b(this.status_code, unknownFields().hashCode() * 37, 37), 37, this.status_message);
        DigitalMenuUserSessionConfig digitalMenuUserSessionConfig = this.config;
        int iHashCode = iB + (digitalMenuUserSessionConfig != null ? digitalMenuUserSessionConfig.hashCode() : 0);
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
        DigitalMenuUserSessionConfig digitalMenuUserSessionConfig = this.config;
        if (digitalMenuUserSessionConfig != null) {
            arrayList.add("config=" + digitalMenuUserSessionConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "DigitalMenuUserSessionConfigResponse{", "}", null, 56);
    }

    public DigitalMenuUserSessionConfigResponse() {
        this(0, null, null, null, 15, null);
    }

    public DigitalMenuUserSessionConfigResponse(int i2, @NotNull String str, DigitalMenuUserSessionConfig digitalMenuUserSessionConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.status_code = i2;
        this.status_message = str;
        this.config = digitalMenuUserSessionConfig;
    }
}
