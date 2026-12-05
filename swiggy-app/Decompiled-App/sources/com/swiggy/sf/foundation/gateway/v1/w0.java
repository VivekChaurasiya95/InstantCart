package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w0 extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27165a;

    public w0(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.sf.foundation.gateway.v1.SettingsResponse", syntax, (Object) null, "swiggy/sf/foundation/gateway/v1/settings_response.proto");
        this.f27165a = LazyKt.lazy(new com.swiggy.sand.badges.v1.a(9));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        SettingsInfo settingsInfoDecode = null;
        int iIntValue = 0;
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SettingsResponse(settingsInfoDecode, iIntValue, strDecode, strDecode2, strDecode3, strDecode4, arrayList, arrayList2, linkedHashMap, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    settingsInfoDecode = SettingsInfo.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    arrayList.add(DownstreamDebugResponse.ADAPTER.decode(protoReader));
                    break;
                case 8:
                    arrayList2.add(RequestEnricherDebugResponse.ADAPTER.decode(protoReader));
                    break;
                case 9:
                    linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27165a.getF87262a()).decode(protoReader));
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SettingsResponse settingsResponse = (SettingsResponse) obj;
        if (settingsResponse.getInfo() != null) {
            SettingsInfo.ADAPTER.encodeWithTag(protoWriter, 1, settingsResponse.getInfo());
        }
        if (settingsResponse.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(settingsResponse.getStatus_code()));
        }
        if (!Intrinsics.e(settingsResponse.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, settingsResponse.getStatus_message());
        }
        if (!Intrinsics.e(settingsResponse.getDevice_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, settingsResponse.getDevice_id());
        }
        if (!Intrinsics.e(settingsResponse.getTid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, settingsResponse.getTid());
        }
        if (!Intrinsics.e(settingsResponse.getSid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, settingsResponse.getSid());
        }
        DownstreamDebugResponse.ADAPTER.asRepeated().encodeWithTag(protoWriter, 7, settingsResponse.getDebug_response());
        RequestEnricherDebugResponse.ADAPTER.asRepeated().encodeWithTag(protoWriter, 8, settingsResponse.getRequest_enricher_debug_response());
        ((ProtoAdapter) this.f27165a.getF87262a()).encodeWithTag(protoWriter, 9, settingsResponse.getApp_config_list());
        protoWriter.writeBytes(settingsResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SettingsResponse settingsResponse = (SettingsResponse) obj;
        int iE = settingsResponse.unknownFields().e();
        if (settingsResponse.getInfo() != null) {
            iE += SettingsInfo.ADAPTER.encodedSizeWithTag(1, settingsResponse.getInfo());
        }
        if (settingsResponse.getStatus_code() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(settingsResponse.getStatus_code()));
        }
        if (!Intrinsics.e(settingsResponse.getStatus_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, settingsResponse.getStatus_message());
        }
        if (!Intrinsics.e(settingsResponse.getDevice_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, settingsResponse.getDevice_id());
        }
        if (!Intrinsics.e(settingsResponse.getTid(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, settingsResponse.getTid());
        }
        if (!Intrinsics.e(settingsResponse.getSid(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, settingsResponse.getSid());
        }
        return ((ProtoAdapter) this.f27165a.getF87262a()).encodedSizeWithTag(9, settingsResponse.getApp_config_list()) + RequestEnricherDebugResponse.ADAPTER.asRepeated().encodedSizeWithTag(8, settingsResponse.getRequest_enricher_debug_response()) + DownstreamDebugResponse.ADAPTER.asRepeated().encodedSizeWithTag(7, settingsResponse.getDebug_response()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SettingsResponse settingsResponse = (SettingsResponse) obj;
        SettingsInfo info = settingsResponse.getInfo();
        return SettingsResponse.a(settingsResponse, info != null ? SettingsInfo.ADAPTER.redact(info) : null, Internal.m256redactElements(settingsResponse.getDebug_response(), DownstreamDebugResponse.ADAPTER), Internal.m256redactElements(settingsResponse.getRequest_enricher_debug_response(), RequestEnricherDebugResponse.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SettingsResponse settingsResponse = (SettingsResponse) obj;
        reverseProtoWriter.writeBytes(settingsResponse.unknownFields());
        ((ProtoAdapter) this.f27165a.getF87262a()).encodeWithTag(reverseProtoWriter, 9, settingsResponse.getApp_config_list());
        RequestEnricherDebugResponse.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 8, settingsResponse.getRequest_enricher_debug_response());
        DownstreamDebugResponse.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 7, settingsResponse.getDebug_response());
        if (!Intrinsics.e(settingsResponse.getSid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, settingsResponse.getSid());
        }
        if (!Intrinsics.e(settingsResponse.getTid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, settingsResponse.getTid());
        }
        if (!Intrinsics.e(settingsResponse.getDevice_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, settingsResponse.getDevice_id());
        }
        if (!Intrinsics.e(settingsResponse.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, settingsResponse.getStatus_message());
        }
        if (settingsResponse.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(settingsResponse.getStatus_code()));
        }
        if (settingsResponse.getInfo() != null) {
            SettingsInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, settingsResponse.getInfo());
        }
    }
}
