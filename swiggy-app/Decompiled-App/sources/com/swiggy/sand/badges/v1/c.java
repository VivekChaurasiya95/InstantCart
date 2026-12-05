package com.swiggy.sand.badges.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.f;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27155a;

    public c(FieldEncoding fieldEncoding, f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.sand.badges.v1.BadgesEntityResponse", syntax, (Object) null, "swiggy/sand/badges/v1/badges.proto");
        this.f27155a = LazyKt.lazy(new a(1));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BadgesEntityResponse(linkedHashMap, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27155a.getF87262a()).decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BadgesEntityResponse badgesEntityResponse = (BadgesEntityResponse) obj;
        ((ProtoAdapter) this.f27155a.getF87262a()).encodeWithTag(protoWriter, 1, badgesEntityResponse.getEntity_badges());
        protoWriter.writeBytes(badgesEntityResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BadgesEntityResponse badgesEntityResponse = (BadgesEntityResponse) obj;
        return ((ProtoAdapter) this.f27155a.getF87262a()).encodedSizeWithTag(1, badgesEntityResponse.getEntity_badges()) + badgesEntityResponse.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new BadgesEntityResponse(Internal.m257redactElements(((BadgesEntityResponse) obj).getEntity_badges(), BadgesListObject.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BadgesEntityResponse badgesEntityResponse = (BadgesEntityResponse) obj;
        reverseProtoWriter.writeBytes(badgesEntityResponse.unknownFields());
        ((ProtoAdapter) this.f27155a.getF87262a()).encodeWithTag(reverseProtoWriter, 1, badgesEntityResponse.getEntity_badges());
    }
}
