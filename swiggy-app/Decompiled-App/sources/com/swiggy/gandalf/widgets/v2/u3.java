package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class u3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        BlackZone blackZoneDecode = null;
        SwiggyNotPresent swiggyNotPresentDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Communication(blackZoneDecode, swiggyNotPresentDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                blackZoneDecode = BlackZone.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                swiggyNotPresentDecode = SwiggyNotPresent.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Communication communication = (Communication) obj;
        BlackZone.ADAPTER.encodeWithTag(protoWriter, 1, communication.getBlack_zone());
        SwiggyNotPresent.ADAPTER.encodeWithTag(protoWriter, 2, communication.getSwiggy_not_present());
        protoWriter.writeBytes(communication.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Communication communication = (Communication) obj;
        return SwiggyNotPresent.ADAPTER.encodedSizeWithTag(2, communication.getSwiggy_not_present()) + BlackZone.ADAPTER.encodedSizeWithTag(1, communication.getBlack_zone()) + communication.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Communication communication = (Communication) obj;
        BlackZone black_zone = communication.getBlack_zone();
        BlackZone blackZoneRedact = black_zone != null ? BlackZone.ADAPTER.redact(black_zone) : null;
        SwiggyNotPresent swiggy_not_present = communication.getSwiggy_not_present();
        return new Communication(blackZoneRedact, swiggy_not_present != null ? SwiggyNotPresent.ADAPTER.redact(swiggy_not_present) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Communication communication = (Communication) obj;
        reverseProtoWriter.writeBytes(communication.unknownFields());
        SwiggyNotPresent.ADAPTER.encodeWithTag(reverseProtoWriter, 2, communication.getSwiggy_not_present());
        BlackZone.ADAPTER.encodeWithTag(reverseProtoWriter, 1, communication.getBlack_zone());
    }
}
