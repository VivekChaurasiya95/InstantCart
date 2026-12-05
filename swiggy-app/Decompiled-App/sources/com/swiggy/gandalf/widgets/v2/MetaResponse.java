package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0087\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\f\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018R\"\u0010\f\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b\"\u0010\u0018R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b#\u0010\u0018R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0016\u001a\u0004\b$\u0010\u0018R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b%\u0010\u0018R\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b&\u0010\u0018¨\u0006'"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MetaResponse;", "Lcom/squareup/wire/Message;", "", "", "tid", "sid", "device_id", "", "bcp_mode", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "j$/time/Instant", "Lcom/squareup/wire/Instant;", "api_time", "source", "jid", "encoded_location_ctx", "encoded_loyalty_ctx", "first_psegment_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lj$/time/Instant;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTid", "()Ljava/lang/String;", "getSid", "getDevice_id", "Z", "getBcp_mode", "()Z", "getRequest_id", "Lj$/time/Instant;", "getApi_time", "()Lj$/time/Instant;", "getSource", "getJid", "getEncoded_location_ctx", "getEncoded_loyalty_ctx", "getFirst_psegment_id", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MetaResponse extends Message {

    @NotNull
    public static final ProtoAdapter<MetaResponse> ADAPTER = new df(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MetaResponse.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MetaResponse", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INSTANT", jsonName = "apiTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Instant api_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "bcpMode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean bcp_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = CLConstants.SALT_FIELD_DEVICE_ID, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String device_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "encodedLocationCtx", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String encoded_location_ctx;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "encodedLoyaltyCtx", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String encoded_loyalty_ctx;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "firstPsegmentId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String first_psegment_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String jid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "requestId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String request_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String sid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String tid;

    public /* synthetic */ MetaResponse(String str, String str2, String str3, boolean z, String str4, Instant instant, String str5, String str6, String str7, String str8, String str9, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? null : instant, (i2 & 64) != 0 ? "" : str5, (i2 & 128) != 0 ? "" : str6, (i2 & 256) != 0 ? "" : str7, (i2 & 512) != 0 ? "" : str8, (i2 & 1024) != 0 ? "" : str9, (i2 & Barcode.FORMAT_PDF417) != 0 ? ByteString.f88811d : byteString);
    }

    public static MetaResponse a(MetaResponse metaResponse, Instant instant, ByteString byteString) {
        String str = metaResponse.tid;
        String str2 = metaResponse.sid;
        String str3 = metaResponse.device_id;
        boolean z = metaResponse.bcp_mode;
        String str4 = metaResponse.request_id;
        String str5 = metaResponse.source;
        String str6 = metaResponse.jid;
        String str7 = metaResponse.encoded_location_ctx;
        String str8 = metaResponse.encoded_loyalty_ctx;
        String str9 = metaResponse.first_psegment_id;
        metaResponse.getClass();
        return new MetaResponse(str, str2, str3, z, str4, instant, str5, str6, str7, str8, str9, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MetaResponse)) {
            return false;
        }
        MetaResponse metaResponse = (MetaResponse) obj;
        return Intrinsics.e(unknownFields(), metaResponse.unknownFields()) && Intrinsics.e(this.tid, metaResponse.tid) && Intrinsics.e(this.sid, metaResponse.sid) && Intrinsics.e(this.device_id, metaResponse.device_id) && this.bcp_mode == metaResponse.bcp_mode && Intrinsics.e(this.request_id, metaResponse.request_id) && Intrinsics.e(this.api_time, metaResponse.api_time) && Intrinsics.e(this.source, metaResponse.source) && Intrinsics.e(this.jid, metaResponse.jid) && Intrinsics.e(this.encoded_location_ctx, metaResponse.encoded_location_ctx) && Intrinsics.e(this.encoded_loyalty_ctx, metaResponse.encoded_loyalty_ctx) && Intrinsics.e(this.first_psegment_id, metaResponse.first_psegment_id);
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

    @NotNull
    public final String getFirst_psegment_id() {
        return this.first_psegment_id;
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

    @NotNull
    public final String getSource() {
        return this.source;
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
        int iHashCode = this.first_psegment_id.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((iB + (instant != null ? instant.hashCode() : 0)) * 37, 37, this.source), 37, this.jid), 37, this.encoded_location_ctx), 37, this.encoded_loyalty_ctx);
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
        com.google.android.gms.internal.ads.a.v("jid=", Internal.sanitize(this.jid), arrayList);
        com.google.android.gms.internal.ads.a.v("encoded_location_ctx=", Internal.sanitize(this.encoded_location_ctx), arrayList);
        com.google.android.gms.internal.ads.a.v("encoded_loyalty_ctx=", Internal.sanitize(this.encoded_loyalty_ctx), arrayList);
        com.google.android.gms.internal.ads.a.v("first_psegment_id=", Internal.sanitize(this.first_psegment_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "MetaResponse{", "}", null, 56);
    }

    public MetaResponse() {
        this(null, null, null, false, null, null, null, null, null, null, null, null, 4095, null);
    }

    public MetaResponse(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @NotNull String str4, Instant instant, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.tid = str;
        this.sid = str2;
        this.device_id = str3;
        this.bcp_mode = z;
        this.request_id = str4;
        this.api_time = instant;
        this.source = str5;
        this.jid = str6;
        this.encoded_location_ctx = str7;
        this.encoded_loyalty_ctx = str8;
        this.first_psegment_id = str9;
    }
}
