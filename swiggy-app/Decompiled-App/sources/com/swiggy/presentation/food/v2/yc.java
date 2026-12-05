package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class yc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        Components componentsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Surge(zBooleanValue, componentsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                componentsDecode = Components.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Surge surge = (Surge) obj;
        if (surge.getApplicable()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(surge.getApplicable()));
        }
        if (surge.getComponents() != null) {
            Components.ADAPTER.encodeWithTag(protoWriter, 2, surge.getComponents());
        }
        protoWriter.writeBytes(surge.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Surge surge = (Surge) obj;
        int iE = surge.unknownFields().e();
        if (surge.getApplicable()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(surge.getApplicable()));
        }
        return surge.getComponents() != null ? Components.ADAPTER.encodedSizeWithTag(2, surge.getComponents()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Surge surge = (Surge) obj;
        Components components = surge.getComponents();
        return Surge.a(surge, components != null ? Components.ADAPTER.redact(components) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Surge surge = (Surge) obj;
        reverseProtoWriter.writeBytes(surge.unknownFields());
        if (surge.getComponents() != null) {
            Components.ADAPTER.encodeWithTag(reverseProtoWriter, 2, surge.getComponents());
        }
        if (surge.getApplicable()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(surge.getApplicable()));
        }
    }
}
