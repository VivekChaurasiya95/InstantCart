package com.swiggy.sand.badges.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.f;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27154a;

    public b(FieldEncoding fieldEncoding, f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.sand.badges.v1.BadgeObject", syntax, (Object) null, "swiggy/sand/badges/v1/badges.proto");
        this.f27154a = LazyKt.lazy(new a(0));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BadgeObject(strDecode, linkedHashMap, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27154a.getF87262a()).decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BadgeObject badgeObject = (BadgeObject) obj;
        if (!Intrinsics.e(badgeObject.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, badgeObject.getId());
        }
        ((ProtoAdapter) this.f27154a.getF87262a()).encodeWithTag(protoWriter, 2, badgeObject.getAttributes());
        protoWriter.writeBytes(badgeObject.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BadgeObject badgeObject = (BadgeObject) obj;
        int iE = badgeObject.unknownFields().e();
        if (!Intrinsics.e(badgeObject.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, badgeObject.getId());
        }
        return ((ProtoAdapter) this.f27154a.getF87262a()).encodedSizeWithTag(2, badgeObject.getAttributes()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return BadgeObject.a((BadgeObject) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BadgeObject badgeObject = (BadgeObject) obj;
        reverseProtoWriter.writeBytes(badgeObject.unknownFields());
        ((ProtoAdapter) this.f27154a.getF87262a()).encodeWithTag(reverseProtoWriter, 2, badgeObject.getAttributes());
        if (Intrinsics.e(badgeObject.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, badgeObject.getId());
    }
}
