package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class db extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ImageInfoLayoutCard.SlaDetails.BlockPosition blockPositionDecode = ImageInfoLayoutCard.SlaDetails.BlockPosition.BLOCK_POSITION_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ImageInfoLayoutCard.SlaDetails(blockPositionDecode, strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    blockPositionDecode = ImageInfoLayoutCard.SlaDetails.BlockPosition.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ImageInfoLayoutCard.SlaDetails slaDetails = (ImageInfoLayoutCard.SlaDetails) obj;
        if (!Intrinsics.e(slaDetails.getBlock_position(), ImageInfoLayoutCard.SlaDetails.BlockPosition.BLOCK_POSITION_INVALID.INSTANCE)) {
            ImageInfoLayoutCard.SlaDetails.BlockPosition.ADAPTER.encodeWithTag(protoWriter, 1, slaDetails.getBlock_position());
        }
        if (!Intrinsics.e(slaDetails.getBackground_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, slaDetails.getBackground_colour());
        }
        if (!Intrinsics.e(slaDetails.getText_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, slaDetails.getText_colour());
        }
        if (!Intrinsics.e(slaDetails.getText_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, slaDetails.getText_string());
        }
        protoWriter.writeBytes(slaDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ImageInfoLayoutCard.SlaDetails slaDetails = (ImageInfoLayoutCard.SlaDetails) obj;
        int iE = slaDetails.unknownFields().e();
        if (!Intrinsics.e(slaDetails.getBlock_position(), ImageInfoLayoutCard.SlaDetails.BlockPosition.BLOCK_POSITION_INVALID.INSTANCE)) {
            iE += ImageInfoLayoutCard.SlaDetails.BlockPosition.ADAPTER.encodedSizeWithTag(1, slaDetails.getBlock_position());
        }
        if (!Intrinsics.e(slaDetails.getBackground_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, slaDetails.getBackground_colour());
        }
        if (!Intrinsics.e(slaDetails.getText_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, slaDetails.getText_colour());
        }
        return !Intrinsics.e(slaDetails.getText_string(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, slaDetails.getText_string()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ImageInfoLayoutCard.SlaDetails.a((ImageInfoLayoutCard.SlaDetails) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ImageInfoLayoutCard.SlaDetails slaDetails = (ImageInfoLayoutCard.SlaDetails) obj;
        reverseProtoWriter.writeBytes(slaDetails.unknownFields());
        if (!Intrinsics.e(slaDetails.getText_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, slaDetails.getText_string());
        }
        if (!Intrinsics.e(slaDetails.getText_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, slaDetails.getText_colour());
        }
        if (!Intrinsics.e(slaDetails.getBackground_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, slaDetails.getBackground_colour());
        }
        if (Intrinsics.e(slaDetails.getBlock_position(), ImageInfoLayoutCard.SlaDetails.BlockPosition.BLOCK_POSITION_INVALID.INSTANCE)) {
            return;
        }
        ImageInfoLayoutCard.SlaDetails.BlockPosition.ADAPTER.encodeWithTag(reverseProtoWriter, 1, slaDetails.getBlock_position());
    }
}
