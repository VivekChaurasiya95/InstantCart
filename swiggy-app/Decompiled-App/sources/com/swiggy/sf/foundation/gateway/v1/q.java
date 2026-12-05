package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import com.swiggy.presentation.food.v2.ConfigurationGroup;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27163a;

    public q(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.sf.foundation.gateway.v1.LaunchResponse", syntax, (Object) null, "swiggy/sf/foundation/gateway/v1/launch_response.proto");
        this.f27163a = LazyKt.lazy(new com.swiggy.sand.badges.v1.a(5));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        Food foodDecode = null;
        Dash dashDecode = null;
        UserServiceResponse userServiceResponseDecode = null;
        Notification notificationDecode = null;
        ConfigurationGroup configurationGroupDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LaunchResponse(iIntValue, strDecode, foodDecode, dashDecode, userServiceResponseDecode, notificationDecode, arrayList, arrayList2, configurationGroupDecode, linkedHashMap, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    foodDecode = Food.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    dashDecode = Dash.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    userServiceResponseDecode = UserServiceResponse.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    notificationDecode = Notification.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    arrayList.add(DownstreamDebugResponse.ADAPTER.decode(protoReader));
                    break;
                case 8:
                    arrayList2.add(RequestEnricherDebugResponse.ADAPTER.decode(protoReader));
                    break;
                case 9:
                    configurationGroupDecode = ConfigurationGroup.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27163a.getF87262a()).decode(protoReader));
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LaunchResponse launchResponse = (LaunchResponse) obj;
        if (launchResponse.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(launchResponse.getStatus_code()));
        }
        if (!Intrinsics.e(launchResponse.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, launchResponse.getStatus_message());
        }
        if (launchResponse.getFood() != null) {
            Food.ADAPTER.encodeWithTag(protoWriter, 3, launchResponse.getFood());
        }
        if (launchResponse.getDash() != null) {
            Dash.ADAPTER.encodeWithTag(protoWriter, 4, launchResponse.getDash());
        }
        if (launchResponse.getAbuse() != null) {
            UserServiceResponse.ADAPTER.encodeWithTag(protoWriter, 5, launchResponse.getAbuse());
        }
        if (launchResponse.getNotification() != null) {
            Notification.ADAPTER.encodeWithTag(protoWriter, 6, launchResponse.getNotification());
        }
        DownstreamDebugResponse.ADAPTER.asRepeated().encodeWithTag(protoWriter, 7, launchResponse.getDebug_response());
        RequestEnricherDebugResponse.ADAPTER.asRepeated().encodeWithTag(protoWriter, 8, launchResponse.getRequest_enricher_debug_response());
        if (launchResponse.getConfiguration_v2() != null) {
            ConfigurationGroup.ADAPTER.encodeWithTag(protoWriter, 9, launchResponse.getConfiguration_v2());
        }
        ((ProtoAdapter) this.f27163a.getF87262a()).encodeWithTag(protoWriter, 10, launchResponse.getApp_config_list());
        protoWriter.writeBytes(launchResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LaunchResponse launchResponse = (LaunchResponse) obj;
        int iE = launchResponse.unknownFields().e();
        if (launchResponse.getStatus_code() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(launchResponse.getStatus_code()));
        }
        if (!Intrinsics.e(launchResponse.getStatus_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, launchResponse.getStatus_message());
        }
        if (launchResponse.getFood() != null) {
            iE += Food.ADAPTER.encodedSizeWithTag(3, launchResponse.getFood());
        }
        if (launchResponse.getDash() != null) {
            iE += Dash.ADAPTER.encodedSizeWithTag(4, launchResponse.getDash());
        }
        if (launchResponse.getAbuse() != null) {
            iE += UserServiceResponse.ADAPTER.encodedSizeWithTag(5, launchResponse.getAbuse());
        }
        if (launchResponse.getNotification() != null) {
            iE += Notification.ADAPTER.encodedSizeWithTag(6, launchResponse.getNotification());
        }
        int iEncodedSizeWithTag = RequestEnricherDebugResponse.ADAPTER.asRepeated().encodedSizeWithTag(8, launchResponse.getRequest_enricher_debug_response()) + DownstreamDebugResponse.ADAPTER.asRepeated().encodedSizeWithTag(7, launchResponse.getDebug_response()) + iE;
        if (launchResponse.getConfiguration_v2() != null) {
            iEncodedSizeWithTag += ConfigurationGroup.ADAPTER.encodedSizeWithTag(9, launchResponse.getConfiguration_v2());
        }
        return ((ProtoAdapter) this.f27163a.getF87262a()).encodedSizeWithTag(10, launchResponse.getApp_config_list()) + iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        LaunchResponse launchResponse = (LaunchResponse) obj;
        Food food = launchResponse.getFood();
        Food foodRedact = food != null ? Food.ADAPTER.redact(food) : null;
        Dash dash = launchResponse.getDash();
        Dash dashRedact = dash != null ? Dash.ADAPTER.redact(dash) : null;
        UserServiceResponse abuse = launchResponse.getAbuse();
        UserServiceResponse userServiceResponseRedact = abuse != null ? UserServiceResponse.ADAPTER.redact(abuse) : null;
        Notification notification = launchResponse.getNotification();
        Notification notificationRedact = notification != null ? Notification.ADAPTER.redact(notification) : null;
        List listM256redactElements = Internal.m256redactElements(launchResponse.getDebug_response(), DownstreamDebugResponse.ADAPTER);
        List listM256redactElements2 = Internal.m256redactElements(launchResponse.getRequest_enricher_debug_response(), RequestEnricherDebugResponse.ADAPTER);
        ConfigurationGroup configuration_v2 = launchResponse.getConfiguration_v2();
        return LaunchResponse.a(launchResponse, foodRedact, dashRedact, userServiceResponseRedact, notificationRedact, listM256redactElements, listM256redactElements2, configuration_v2 != null ? ConfigurationGroup.ADAPTER.redact(configuration_v2) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LaunchResponse launchResponse = (LaunchResponse) obj;
        reverseProtoWriter.writeBytes(launchResponse.unknownFields());
        ((ProtoAdapter) this.f27163a.getF87262a()).encodeWithTag(reverseProtoWriter, 10, launchResponse.getApp_config_list());
        if (launchResponse.getConfiguration_v2() != null) {
            ConfigurationGroup.ADAPTER.encodeWithTag(reverseProtoWriter, 9, launchResponse.getConfiguration_v2());
        }
        RequestEnricherDebugResponse.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 8, launchResponse.getRequest_enricher_debug_response());
        DownstreamDebugResponse.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 7, launchResponse.getDebug_response());
        if (launchResponse.getNotification() != null) {
            Notification.ADAPTER.encodeWithTag(reverseProtoWriter, 6, launchResponse.getNotification());
        }
        if (launchResponse.getAbuse() != null) {
            UserServiceResponse.ADAPTER.encodeWithTag(reverseProtoWriter, 5, launchResponse.getAbuse());
        }
        if (launchResponse.getDash() != null) {
            Dash.ADAPTER.encodeWithTag(reverseProtoWriter, 4, launchResponse.getDash());
        }
        if (launchResponse.getFood() != null) {
            Food.ADAPTER.encodeWithTag(reverseProtoWriter, 3, launchResponse.getFood());
        }
        if (!Intrinsics.e(launchResponse.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, launchResponse.getStatus_message());
        }
        if (launchResponse.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(launchResponse.getStatus_code()));
        }
    }
}
