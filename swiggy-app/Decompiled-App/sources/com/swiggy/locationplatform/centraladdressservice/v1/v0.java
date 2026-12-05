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
public final class v0 extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f26927a;

    public v0(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.ScreenTimeStamps", syntax, (Object) null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
        this.f26927a = LazyKt.lazy(new cp(5));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ScreenTimeStamps(linkedHashMap, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                linkedHashMap.putAll((Map) ((ProtoAdapter) this.f26927a.getF87262a()).decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ScreenTimeStamps screenTimeStamps = (ScreenTimeStamps) obj;
        ((ProtoAdapter) this.f26927a.getF87262a()).encodeWithTag(protoWriter, 1, screenTimeStamps.getTs_list());
        protoWriter.writeBytes(screenTimeStamps.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ScreenTimeStamps screenTimeStamps = (ScreenTimeStamps) obj;
        return ((ProtoAdapter) this.f26927a.getF87262a()).encodedSizeWithTag(1, screenTimeStamps.getTs_list()) + screenTimeStamps.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new ScreenTimeStamps(Internal.m257redactElements(((ScreenTimeStamps) obj).getTs_list(), TimestampList.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ScreenTimeStamps screenTimeStamps = (ScreenTimeStamps) obj;
        reverseProtoWriter.writeBytes(screenTimeStamps.unknownFields());
        ((ProtoAdapter) this.f26927a.getF87262a()).encodeWithTag(reverseProtoWriter, 1, screenTimeStamps.getTs_list());
    }
}
