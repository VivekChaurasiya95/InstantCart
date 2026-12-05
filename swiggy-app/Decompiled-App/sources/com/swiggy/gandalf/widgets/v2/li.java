package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class li extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        FontName fontNameDecode = FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        int iIntValue2 = 0;
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PositionNetflixStyle(strDecode2, strDecode, iIntValue, iIntValue2, arrayList, arrayList2, arrayList3, fontNameDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    iIntValue = ProtoAdapter.UINT32.decode(protoReader).intValue();
                    break;
                case 4:
                    iIntValue2 = ProtoAdapter.UINT32.decode(protoReader).intValue();
                    break;
                case 5:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    break;
                case 6:
                    arrayList2.add(ProtoAdapter.STRING.decode(protoReader));
                    break;
                case 7:
                    arrayList3.add(ProtoAdapter.STRING.decode(protoReader));
                    break;
                case 8:
                    try {
                        fontNameDecode = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PositionNetflixStyle positionNetflixStyle = (PositionNetflixStyle) obj;
        if (!Intrinsics.e(positionNetflixStyle.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, positionNetflixStyle.getText());
        }
        if (!Intrinsics.e(positionNetflixStyle.getAsset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, positionNetflixStyle.getAsset_id());
        }
        if (positionNetflixStyle.getOuter_stroke() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(protoWriter, 3, Integer.valueOf(positionNetflixStyle.getOuter_stroke()));
        }
        if (positionNetflixStyle.getInner_stroke() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(protoWriter, 4, Integer.valueOf(positionNetflixStyle.getInner_stroke()));
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 5, positionNetflixStyle.getOuter_gradient_colours());
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 6, positionNetflixStyle.getInner_gradient_colours());
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 7, positionNetflixStyle.getFill_gradient_colours());
        if (!Intrinsics.e(positionNetflixStyle.getFont_name(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 8, positionNetflixStyle.getFont_name());
        }
        protoWriter.writeBytes(positionNetflixStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PositionNetflixStyle positionNetflixStyle = (PositionNetflixStyle) obj;
        int iE = positionNetflixStyle.unknownFields().e();
        if (!Intrinsics.e(positionNetflixStyle.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, positionNetflixStyle.getText());
        }
        if (!Intrinsics.e(positionNetflixStyle.getAsset_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, positionNetflixStyle.getAsset_id());
        }
        if (positionNetflixStyle.getOuter_stroke() != 0) {
            iE += ProtoAdapter.UINT32.encodedSizeWithTag(3, Integer.valueOf(positionNetflixStyle.getOuter_stroke()));
        }
        if (positionNetflixStyle.getInner_stroke() != 0) {
            iE += ProtoAdapter.UINT32.encodedSizeWithTag(4, Integer.valueOf(positionNetflixStyle.getInner_stroke()));
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(7, positionNetflixStyle.getFill_gradient_colours()) + protoAdapter.asRepeated().encodedSizeWithTag(6, positionNetflixStyle.getInner_gradient_colours()) + protoAdapter.asRepeated().encodedSizeWithTag(5, positionNetflixStyle.getOuter_gradient_colours()) + iE;
        return !Intrinsics.e(positionNetflixStyle.getFont_name(), FontName.FONT_NAME_INVALID.INSTANCE) ? FontName.ADAPTER.encodedSizeWithTag(8, positionNetflixStyle.getFont_name()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return PositionNetflixStyle.a((PositionNetflixStyle) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PositionNetflixStyle positionNetflixStyle = (PositionNetflixStyle) obj;
        reverseProtoWriter.writeBytes(positionNetflixStyle.unknownFields());
        if (!Intrinsics.e(positionNetflixStyle.getFont_name(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 8, positionNetflixStyle.getFont_name());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 7, positionNetflixStyle.getFill_gradient_colours());
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 6, positionNetflixStyle.getInner_gradient_colours());
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 5, positionNetflixStyle.getOuter_gradient_colours());
        if (positionNetflixStyle.getInner_stroke() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(positionNetflixStyle.getInner_stroke()));
        }
        if (positionNetflixStyle.getOuter_stroke() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(positionNetflixStyle.getOuter_stroke()));
        }
        if (!Intrinsics.e(positionNetflixStyle.getAsset_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, positionNetflixStyle.getAsset_id());
        }
        if (Intrinsics.e(positionNetflixStyle.getText(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, positionNetflixStyle.getText());
    }
}
