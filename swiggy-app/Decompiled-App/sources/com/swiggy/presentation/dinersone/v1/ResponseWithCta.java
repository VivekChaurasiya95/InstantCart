package com.swiggy.presentation.dinersone.v1;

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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/ResponseWithCta;", "Lcom/squareup/wire/Message;", "", "", "status_code", "", "status_message", "status_title", "cta_text", "Lcom/swiggy/presentation/dinersone/v1/CtaAction;", "cta_action", "Lcom/swiggy/presentation/dinersone/v1/Info;", "info", "Lokio/ByteString;", "unknownFields", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/dinersone/v1/CtaAction;Lcom/swiggy/presentation/dinersone/v1/Info;Lokio/ByteString;)V", "I", "getStatus_code", "()I", "Ljava/lang/String;", "getStatus_message", "()Ljava/lang/String;", "getStatus_title", "getCta_text", "Lcom/swiggy/presentation/dinersone/v1/CtaAction;", "getCta_action", "()Lcom/swiggy/presentation/dinersone/v1/CtaAction;", "Lcom/swiggy/presentation/dinersone/v1/Info;", "getInfo", "()Lcom/swiggy/presentation/dinersone/v1/Info;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ResponseWithCta extends Message {

    @NotNull
    public static final ProtoAdapter<ResponseWithCta> ADAPTER = new r2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ResponseWithCta.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.ResponseWithCta", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/response_with_cta.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.CtaAction#ADAPTER", jsonName = "ctaAction", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final CtaAction cta_action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String cta_text;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.Info#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Info info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "statusCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int status_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "statusMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String status_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "statusTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String status_title;

    public /* synthetic */ ResponseWithCta(int i2, String str, String str2, String str3, CtaAction ctaAction, Info info, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? "" : str3, (i3 & 16) != 0 ? null : ctaAction, (i3 & 32) != 0 ? null : info, (i3 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static ResponseWithCta a(ResponseWithCta responseWithCta, CtaAction ctaAction, Info info, ByteString byteString) {
        int i2 = responseWithCta.status_code;
        String str = responseWithCta.status_message;
        String str2 = responseWithCta.status_title;
        String str3 = responseWithCta.cta_text;
        responseWithCta.getClass();
        return new ResponseWithCta(i2, str, str2, str3, ctaAction, info, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ResponseWithCta)) {
            return false;
        }
        ResponseWithCta responseWithCta = (ResponseWithCta) obj;
        return Intrinsics.e(unknownFields(), responseWithCta.unknownFields()) && this.status_code == responseWithCta.status_code && Intrinsics.e(this.status_message, responseWithCta.status_message) && Intrinsics.e(this.status_title, responseWithCta.status_title) && Intrinsics.e(this.cta_text, responseWithCta.cta_text) && Intrinsics.e(this.cta_action, responseWithCta.cta_action) && Intrinsics.e(this.info, responseWithCta.info);
    }

    public final CtaAction getCta_action() {
        return this.cta_action;
    }

    @NotNull
    public final String getCta_text() {
        return this.cta_text;
    }

    public final Info getInfo() {
        return this.info;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    @NotNull
    public final String getStatus_message() {
        return this.status_message;
    }

    @NotNull
    public final String getStatus_title() {
        return this.status_title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.status_code, unknownFields().hashCode() * 37, 37), 37, this.status_message), 37, this.status_title), 37, this.cta_text);
        CtaAction ctaAction = this.cta_action;
        int iHashCode = (iB + (ctaAction != null ? ctaAction.hashCode() : 0)) * 37;
        Info info = this.info;
        int iHashCode2 = iHashCode + (info != null ? info.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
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
        com.google.android.gms.internal.ads.a.v("status_title=", Internal.sanitize(this.status_title), arrayList);
        com.google.android.gms.internal.ads.a.v("cta_text=", Internal.sanitize(this.cta_text), arrayList);
        CtaAction ctaAction = this.cta_action;
        if (ctaAction != null) {
            arrayList.add("cta_action=" + ctaAction);
        }
        Info info = this.info;
        if (info != null) {
            arrayList.add("info=" + info);
        }
        return CollectionsKt.b0(arrayList, ", ", "ResponseWithCta{", "}", null, 56);
    }

    public ResponseWithCta() {
        this(0, null, null, null, null, null, null, 127, null);
    }

    public ResponseWithCta(int i2, @NotNull String str, @NotNull String str2, @NotNull String str3, CtaAction ctaAction, Info info, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.status_code = i2;
        this.status_message = str;
        this.status_title = str2;
        this.cta_text = str3;
        this.cta_action = ctaAction;
        this.info = info;
    }
}
