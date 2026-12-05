package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.presentation.food.v2.ConfigurationGroup;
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

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b \u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0097\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010.\u001a\u0004\b/\u00100R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00101\u001a\u0004\b2\u00103R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00101\u001a\u0004\b4\u00103R&\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00105\u001a\u0004\b6\u00107¨\u00068"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/LaunchResponse;", "Lcom/squareup/wire/Message;", "", "", "status_code", "", "status_message", "Lcom/swiggy/sf/foundation/gateway/v1/Food;", "food", "Lcom/swiggy/sf/foundation/gateway/v1/Dash;", "dash", "Lcom/swiggy/sf/foundation/gateway/v1/UserServiceResponse;", "abuse", "Lcom/swiggy/sf/foundation/gateway/v1/Notification;", "notification", "", "Lcom/swiggy/sf/foundation/gateway/v1/DownstreamDebugResponse;", "debug_response", "Lcom/swiggy/sf/foundation/gateway/v1/RequestEnricherDebugResponse;", "request_enricher_debug_response", "Lcom/swiggy/presentation/food/v2/ConfigurationGroup;", "configuration_v2", "", "app_config_list", "Lokio/ByteString;", "unknownFields", "<init>", "(ILjava/lang/String;Lcom/swiggy/sf/foundation/gateway/v1/Food;Lcom/swiggy/sf/foundation/gateway/v1/Dash;Lcom/swiggy/sf/foundation/gateway/v1/UserServiceResponse;Lcom/swiggy/sf/foundation/gateway/v1/Notification;Ljava/util/List;Ljava/util/List;Lcom/swiggy/presentation/food/v2/ConfigurationGroup;Ljava/util/Map;Lokio/ByteString;)V", "I", "getStatus_code", "()I", "Ljava/lang/String;", "getStatus_message", "()Ljava/lang/String;", "Lcom/swiggy/sf/foundation/gateway/v1/Food;", "getFood", "()Lcom/swiggy/sf/foundation/gateway/v1/Food;", "Lcom/swiggy/sf/foundation/gateway/v1/Dash;", "getDash", "()Lcom/swiggy/sf/foundation/gateway/v1/Dash;", "Lcom/swiggy/sf/foundation/gateway/v1/UserServiceResponse;", "getAbuse", "()Lcom/swiggy/sf/foundation/gateway/v1/UserServiceResponse;", "Lcom/swiggy/sf/foundation/gateway/v1/Notification;", "getNotification", "()Lcom/swiggy/sf/foundation/gateway/v1/Notification;", "Lcom/swiggy/presentation/food/v2/ConfigurationGroup;", "getConfiguration_v2", "()Lcom/swiggy/presentation/food/v2/ConfigurationGroup;", "Ljava/util/List;", "getDebug_response", "()Ljava/util/List;", "getRequest_enricher_debug_response", "Ljava/util/Map;", "getApp_config_list", "()Ljava/util/Map;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LaunchResponse extends Message {

    @NotNull
    public static final ProtoAdapter<LaunchResponse> ADAPTER = new q(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LaunchResponse.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.UserServiceResponse#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final UserServiceResponse abuse;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "appConfigList", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 9, tag = 10)
    @NotNull
    private final Map<String, String> app_config_list;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ConfigurationGroup#ADAPTER", jsonName = "configurationV2", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final ConfigurationGroup configuration_v2;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.Dash#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Dash dash;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.DownstreamDebugResponse#ADAPTER", jsonName = "debugResponse", label = WireField.Label.REPEATED, schemaIndex = 6, tag = 7)
    @NotNull
    private final List<DownstreamDebugResponse> debug_response;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.Food#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Food food;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.Notification#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Notification notification;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.RequestEnricherDebugResponse#ADAPTER", jsonName = "requestEnricherDebugResponse", label = WireField.Label.REPEATED, schemaIndex = 7, tag = 8)
    @NotNull
    private final List<RequestEnricherDebugResponse> request_enricher_debug_response;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "statusCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int status_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "statusMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String status_message;

    public LaunchResponse(int i2, String str, Food food, Dash dash, UserServiceResponse userServiceResponse, Notification notification, List list, List list2, ConfigurationGroup configurationGroup, Map map, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? null : food, (i3 & 8) != 0 ? null : dash, (i3 & 16) != 0 ? null : userServiceResponse, (i3 & 32) != 0 ? null : notification, (i3 & 64) != 0 ? EmptyList.f87280a : list, (i3 & 128) != 0 ? EmptyList.f87280a : list2, (i3 & 256) != 0 ? null : configurationGroup, (i3 & 512) != 0 ? kotlin.collections.p0.c() : map, (i3 & 1024) != 0 ? ByteString.f88811d : byteString);
    }

    public static LaunchResponse a(LaunchResponse launchResponse, Food food, Dash dash, UserServiceResponse userServiceResponse, Notification notification, List list, List list2, ConfigurationGroup configurationGroup, ByteString byteString) {
        int i2 = launchResponse.status_code;
        String str = launchResponse.status_message;
        Map<String, String> map = launchResponse.app_config_list;
        launchResponse.getClass();
        return new LaunchResponse(i2, str, food, dash, userServiceResponse, notification, list, list2, configurationGroup, map, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LaunchResponse)) {
            return false;
        }
        LaunchResponse launchResponse = (LaunchResponse) obj;
        return Intrinsics.e(unknownFields(), launchResponse.unknownFields()) && this.status_code == launchResponse.status_code && Intrinsics.e(this.status_message, launchResponse.status_message) && Intrinsics.e(this.food, launchResponse.food) && Intrinsics.e(this.dash, launchResponse.dash) && Intrinsics.e(this.abuse, launchResponse.abuse) && Intrinsics.e(this.notification, launchResponse.notification) && Intrinsics.e(this.debug_response, launchResponse.debug_response) && Intrinsics.e(this.request_enricher_debug_response, launchResponse.request_enricher_debug_response) && Intrinsics.e(this.configuration_v2, launchResponse.configuration_v2) && Intrinsics.e(this.app_config_list, launchResponse.app_config_list);
    }

    public final UserServiceResponse getAbuse() {
        return this.abuse;
    }

    @NotNull
    public final Map<String, String> getApp_config_list() {
        return this.app_config_list;
    }

    public final ConfigurationGroup getConfiguration_v2() {
        return this.configuration_v2;
    }

    public final Dash getDash() {
        return this.dash;
    }

    @NotNull
    public final List<DownstreamDebugResponse> getDebug_response() {
        return this.debug_response;
    }

    public final Food getFood() {
        return this.food;
    }

    public final Notification getNotification() {
        return this.notification;
    }

    @NotNull
    public final List<RequestEnricherDebugResponse> getRequest_enricher_debug_response() {
        return this.request_enricher_debug_response;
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
        Food food = this.food;
        int iHashCode = (iB + (food != null ? food.hashCode() : 0)) * 37;
        Dash dash = this.dash;
        int iHashCode2 = (iHashCode + (dash != null ? dash.hashCode() : 0)) * 37;
        UserServiceResponse userServiceResponse = this.abuse;
        int iHashCode3 = (iHashCode2 + (userServiceResponse != null ? userServiceResponse.hashCode() : 0)) * 37;
        Notification notification = this.notification;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iHashCode3 + (notification != null ? notification.hashCode() : 0)) * 37, 37, this.debug_response), 37, this.request_enricher_debug_response);
        ConfigurationGroup configurationGroup = this.configuration_v2;
        int iHashCode4 = this.app_config_list.hashCode() + ((iD + (configurationGroup != null ? configurationGroup.hashCode() : 0)) * 37);
        this.hashCode = iHashCode4;
        return iHashCode4;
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
        Food food = this.food;
        if (food != null) {
            arrayList.add("food=" + food);
        }
        Dash dash = this.dash;
        if (dash != null) {
            arrayList.add("dash=" + dash);
        }
        UserServiceResponse userServiceResponse = this.abuse;
        if (userServiceResponse != null) {
            arrayList.add("abuse=" + userServiceResponse);
        }
        Notification notification = this.notification;
        if (notification != null) {
            arrayList.add("notification=" + notification);
        }
        if (!this.debug_response.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("debug_response=", arrayList, this.debug_response);
        }
        if (!this.request_enricher_debug_response.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("request_enricher_debug_response=", arrayList, this.request_enricher_debug_response);
        }
        ConfigurationGroup configurationGroup = this.configuration_v2;
        if (configurationGroup != null) {
            arrayList.add("configuration_v2=" + configurationGroup);
        }
        if (!this.app_config_list.isEmpty()) {
            com.swiggy.assure.v1.x0.A("app_config_list=", this.app_config_list, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "LaunchResponse{", "}", null, 56);
    }

    public LaunchResponse() {
        this(0, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public LaunchResponse(int i2, @NotNull String str, Food food, Dash dash, UserServiceResponse userServiceResponse, Notification notification, @NotNull List<DownstreamDebugResponse> list, @NotNull List<RequestEnricherDebugResponse> list2, ConfigurationGroup configurationGroup, @NotNull Map<String, String> map, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.status_code = i2;
        this.status_message = str;
        this.food = food;
        this.dash = dash;
        this.abuse = userServiceResponse;
        this.notification = notification;
        this.configuration_v2 = configurationGroup;
        this.debug_response = Internal.immutableCopyOf("debug_response", list);
        this.request_enricher_debug_response = Internal.immutableCopyOf("request_enricher_debug_response", list2);
        this.app_config_list = Internal.immutableCopyOf("app_config_list", map);
    }
}
