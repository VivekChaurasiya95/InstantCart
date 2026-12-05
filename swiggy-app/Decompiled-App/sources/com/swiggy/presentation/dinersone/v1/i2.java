package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.PositionNetflixStyle;
import com.swiggy.gandalf.widgets.v2.Ribbon;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        PositionNetflixStyle positionNetflixStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Overlay(arrayList, positionNetflixStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(Ribbon.ADAPTER.decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                positionNetflixStyleDecode = PositionNetflixStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Overlay overlay = (Overlay) obj;
        Ribbon.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, overlay.getRibbons());
        if (overlay.getPosition_style() != null) {
            PositionNetflixStyle.ADAPTER.encodeWithTag(protoWriter, 2, overlay.getPosition_style());
        }
        protoWriter.writeBytes(overlay.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Overlay overlay = (Overlay) obj;
        int iEncodedSizeWithTag = Ribbon.ADAPTER.asRepeated().encodedSizeWithTag(1, overlay.getRibbons()) + overlay.unknownFields().e();
        return overlay.getPosition_style() != null ? PositionNetflixStyle.ADAPTER.encodedSizeWithTag(2, overlay.getPosition_style()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Overlay overlay = (Overlay) obj;
        List listM256redactElements = Internal.m256redactElements(overlay.getRibbons(), Ribbon.ADAPTER);
        PositionNetflixStyle position_style = overlay.getPosition_style();
        return new Overlay(listM256redactElements, position_style != null ? PositionNetflixStyle.ADAPTER.redact(position_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Overlay overlay = (Overlay) obj;
        reverseProtoWriter.writeBytes(overlay.unknownFields());
        if (overlay.getPosition_style() != null) {
            PositionNetflixStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, overlay.getPosition_style());
        }
        Ribbon.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, overlay.getRibbons());
    }
}
