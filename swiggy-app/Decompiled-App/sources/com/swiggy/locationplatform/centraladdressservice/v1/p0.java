package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.cp;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p0 extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f26926a;
    public final Lazy b;

    public p0(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.NotificationTimeStamps", syntax, (Object) null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
        this.f26926a = LazyKt.lazy(new cp(3));
        this.b = LazyKt.lazy(new cp(4));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NotificationTimeStamps(linkedHashMap, linkedHashMap2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                linkedHashMap.putAll((Map) ((ProtoAdapter) this.f26926a.getF87262a()).decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                linkedHashMap2.putAll((Map) ((ProtoAdapter) this.b.getF87262a()).decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        NotificationTimeStamps notificationTimeStamps = (NotificationTimeStamps) obj;
        ((ProtoAdapter) this.f26926a.getF87262a()).encodeWithTag(protoWriter, 1, notificationTimeStamps.getPush_notifications());
        ((ProtoAdapter) this.b.getF87262a()).encodeWithTag(protoWriter, 2, notificationTimeStamps.getIn_app_notifications());
        protoWriter.writeBytes(notificationTimeStamps.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NotificationTimeStamps notificationTimeStamps = (NotificationTimeStamps) obj;
        return ((ProtoAdapter) this.b.getF87262a()).encodedSizeWithTag(2, notificationTimeStamps.getIn_app_notifications()) + ((ProtoAdapter) this.f26926a.getF87262a()).encodedSizeWithTag(1, notificationTimeStamps.getPush_notifications()) + notificationTimeStamps.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        NotificationTimeStamps notificationTimeStamps = (NotificationTimeStamps) obj;
        return new NotificationTimeStamps(Internal.m257redactElements(notificationTimeStamps.getPush_notifications(), TimestampList.ADAPTER), Internal.m257redactElements(notificationTimeStamps.getIn_app_notifications(), ScreenTimeStamps.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NotificationTimeStamps notificationTimeStamps = (NotificationTimeStamps) obj;
        reverseProtoWriter.writeBytes(notificationTimeStamps.unknownFields());
        ((ProtoAdapter) this.b.getF87262a()).encodeWithTag(reverseProtoWriter, 2, notificationTimeStamps.getIn_app_notifications());
        ((ProtoAdapter) this.f26926a.getF87262a()).encodeWithTag(reverseProtoWriter, 1, notificationTimeStamps.getPush_notifications());
    }
}
