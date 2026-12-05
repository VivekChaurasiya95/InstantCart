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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/DigitalMenuConfigResponse;", "Lcom/squareup/wire/Message;", "", "", "status_code", "", "status_message", "Lcom/swiggy/presentation/dinersone/v2/DigitalMenuConfig;", PaymentConstants.Category.CONFIG, "Lokio/ByteString;", "unknownFields", "<init>", "(ILjava/lang/String;Lcom/swiggy/presentation/dinersone/v2/DigitalMenuConfig;Lokio/ByteString;)V", "I", "getStatus_code", "()I", "Ljava/lang/String;", "getStatus_message", "()Ljava/lang/String;", "Lcom/swiggy/presentation/dinersone/v2/DigitalMenuConfig;", "getConfig", "()Lcom/swiggy/presentation/dinersone/v2/DigitalMenuConfig;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DigitalMenuConfigResponse extends Message {

    @NotNull
    public static final ProtoAdapter<DigitalMenuConfigResponse> ADAPTER = new b(FieldEncoding.LENGTH_DELIMITED, q.a(DigitalMenuConfigResponse.class), "type.googleapis.com/swiggy.presentation.dinersone.v2.DigitalMenuConfigResponse", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v2/digital_menu_config.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v2.DigitalMenuConfig#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final DigitalMenuConfig config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "statusCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int status_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "statusMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String status_message;

    public /* synthetic */ DigitalMenuConfigResponse(int i2, String str, DigitalMenuConfig digitalMenuConfig, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? null : digitalMenuConfig, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static DigitalMenuConfigResponse a(DigitalMenuConfigResponse digitalMenuConfigResponse, DigitalMenuConfig digitalMenuConfig, ByteString byteString) {
        int i2 = digitalMenuConfigResponse.status_code;
        String str = digitalMenuConfigResponse.status_message;
        digitalMenuConfigResponse.getClass();
        return new DigitalMenuConfigResponse(i2, str, digitalMenuConfig, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DigitalMenuConfigResponse)) {
            return false;
        }
        DigitalMenuConfigResponse digitalMenuConfigResponse = (DigitalMenuConfigResponse) obj;
        return Intrinsics.e(unknownFields(), digitalMenuConfigResponse.unknownFields()) && this.status_code == digitalMenuConfigResponse.status_code && Intrinsics.e(this.status_message, digitalMenuConfigResponse.status_message) && Intrinsics.e(this.config, digitalMenuConfigResponse.config);
    }

    public final DigitalMenuConfig getConfig() {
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
        DigitalMenuConfig digitalMenuConfig = this.config;
        int iHashCode = iB + (digitalMenuConfig != null ? digitalMenuConfig.hashCode() : 0);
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
        DigitalMenuConfig digitalMenuConfig = this.config;
        if (digitalMenuConfig != null) {
            arrayList.add("config=" + digitalMenuConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "DigitalMenuConfigResponse{", "}", null, 56);
    }

    public DigitalMenuConfigResponse() {
        this(0, null, null, null, 15, null);
    }

    public DigitalMenuConfigResponse(int i2, @NotNull String str, DigitalMenuConfig digitalMenuConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.status_code = i2;
        this.status_message = str;
        this.config = digitalMenuConfig;
    }
}
