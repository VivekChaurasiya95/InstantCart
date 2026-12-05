package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0085\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b \u0010\u001fR\u001a\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b!\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b\"\u0010\u001fR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b$\u0010%R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010#\u001a\u0004\b&\u0010%R&\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/SettingsResponse;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/sf/foundation/gateway/v1/SettingsInfo;", "info", "", "status_code", "", "status_message", "device_id", "tid", "sid", "", "Lcom/swiggy/sf/foundation/gateway/v1/DownstreamDebugResponse;", "debug_response", "Lcom/swiggy/sf/foundation/gateway/v1/RequestEnricherDebugResponse;", "request_enricher_debug_response", "", "app_config_list", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/sf/foundation/gateway/v1/SettingsInfo;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lokio/ByteString;)V", "Lcom/swiggy/sf/foundation/gateway/v1/SettingsInfo;", "getInfo", "()Lcom/swiggy/sf/foundation/gateway/v1/SettingsInfo;", "I", "getStatus_code", "()I", "Ljava/lang/String;", "getStatus_message", "()Ljava/lang/String;", "getDevice_id", "getTid", "getSid", "Ljava/util/List;", "getDebug_response", "()Ljava/util/List;", "getRequest_enricher_debug_response", "Ljava/util/Map;", "getApp_config_list", "()Ljava/util/Map;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SettingsResponse extends Message {

    @NotNull
    public static final ProtoAdapter<SettingsResponse> ADAPTER = new w0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SettingsResponse.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "appConfigList", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 8, tag = 9)
    @NotNull
    private final Map<String, String> app_config_list;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.DownstreamDebugResponse#ADAPTER", jsonName = "debugResponse", label = WireField.Label.REPEATED, schemaIndex = 6, tag = 7)
    @NotNull
    private final List<DownstreamDebugResponse> debug_response;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = CLConstants.SALT_FIELD_DEVICE_ID, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String device_id;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.SettingsInfo#ADAPTER", jsonName = "data", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final SettingsInfo info;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.RequestEnricherDebugResponse#ADAPTER", jsonName = "requestEnricherDebugResponse", label = WireField.Label.REPEATED, schemaIndex = 7, tag = 8)
    @NotNull
    private final List<RequestEnricherDebugResponse> request_enricher_debug_response;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String sid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "statusCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int status_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "statusMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String status_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String tid;

    public SettingsResponse(SettingsInfo settingsInfo, int i2, String str, String str2, String str3, String str4, List list, List list2, Map map, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : settingsInfo, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? "" : str, (i3 & 8) != 0 ? "" : str2, (i3 & 16) != 0 ? "" : str3, (i3 & 32) != 0 ? "" : str4, (i3 & 64) != 0 ? EmptyList.f87280a : list, (i3 & 128) != 0 ? EmptyList.f87280a : list2, (i3 & 256) != 0 ? kotlin.collections.p0.c() : map, (i3 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static SettingsResponse a(SettingsResponse settingsResponse, SettingsInfo settingsInfo, List list, List list2, ByteString byteString) {
        int i2 = settingsResponse.status_code;
        String str = settingsResponse.status_message;
        String str2 = settingsResponse.device_id;
        String str3 = settingsResponse.tid;
        String str4 = settingsResponse.sid;
        Map<String, String> map = settingsResponse.app_config_list;
        settingsResponse.getClass();
        return new SettingsResponse(settingsInfo, i2, str, str2, str3, str4, list, list2, map, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SettingsResponse)) {
            return false;
        }
        SettingsResponse settingsResponse = (SettingsResponse) obj;
        return Intrinsics.e(unknownFields(), settingsResponse.unknownFields()) && Intrinsics.e(this.info, settingsResponse.info) && this.status_code == settingsResponse.status_code && Intrinsics.e(this.status_message, settingsResponse.status_message) && Intrinsics.e(this.device_id, settingsResponse.device_id) && Intrinsics.e(this.tid, settingsResponse.tid) && Intrinsics.e(this.sid, settingsResponse.sid) && Intrinsics.e(this.debug_response, settingsResponse.debug_response) && Intrinsics.e(this.request_enricher_debug_response, settingsResponse.request_enricher_debug_response) && Intrinsics.e(this.app_config_list, settingsResponse.app_config_list);
    }

    @NotNull
    public final Map<String, String> getApp_config_list() {
        return this.app_config_list;
    }

    @NotNull
    public final List<DownstreamDebugResponse> getDebug_response() {
        return this.debug_response;
    }

    @NotNull
    public final String getDevice_id() {
        return this.device_id;
    }

    public final SettingsInfo getInfo() {
        return this.info;
    }

    @NotNull
    public final List<RequestEnricherDebugResponse> getRequest_enricher_debug_response() {
        return this.request_enricher_debug_response;
    }

    @NotNull
    public final String getSid() {
        return this.sid;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    @NotNull
    public final String getStatus_message() {
        return this.status_message;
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
        SettingsInfo settingsInfo = this.info;
        int iHashCode2 = this.app_config_list.hashCode() + androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.status_code, (iHashCode + (settingsInfo != null ? settingsInfo.hashCode() : 0)) * 37, 37), 37, this.status_message), 37, this.device_id), 37, this.tid), 37, this.sid), 37, this.debug_response), 37, this.request_enricher_debug_response);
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
        SettingsInfo settingsInfo = this.info;
        if (settingsInfo != null) {
            arrayList.add("info=" + settingsInfo);
        }
        com.appsflyer.internal.k.q(this.status_code, "status_code=", arrayList);
        com.google.android.gms.internal.ads.a.v("status_message=", Internal.sanitize(this.status_message), arrayList);
        com.google.android.gms.internal.ads.a.v("device_id=", Internal.sanitize(this.device_id), arrayList);
        com.google.android.gms.internal.ads.a.v("tid=", Internal.sanitize(this.tid), arrayList);
        com.google.android.gms.internal.ads.a.v("sid=", Internal.sanitize(this.sid), arrayList);
        if (!this.debug_response.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("debug_response=", arrayList, this.debug_response);
        }
        if (!this.request_enricher_debug_response.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("request_enricher_debug_response=", arrayList, this.request_enricher_debug_response);
        }
        if (!this.app_config_list.isEmpty()) {
            com.swiggy.assure.v1.x0.A("app_config_list=", this.app_config_list, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "SettingsResponse{", "}", null, 56);
    }

    public SettingsResponse() {
        this(null, 0, null, null, null, null, null, null, null, null, 1023, null);
    }

    public SettingsResponse(SettingsInfo settingsInfo, int i2, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull List<DownstreamDebugResponse> list, @NotNull List<RequestEnricherDebugResponse> list2, @NotNull Map<String, String> map, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.info = settingsInfo;
        this.status_code = i2;
        this.status_message = str;
        this.device_id = str2;
        this.tid = str3;
        this.sid = str4;
        this.debug_response = Internal.immutableCopyOf("debug_response", list);
        this.request_enricher_debug_response = Internal.immutableCopyOf("request_enricher_debug_response", list2);
        this.app_config_list = Internal.immutableCopyOf("app_config_list", map);
    }
}
