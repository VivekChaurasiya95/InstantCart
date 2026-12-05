package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        ReelPageConfigs.HeaderInfo.Image imageDecode = null;
        LinearGradient linearGradientDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ReelPageConfigs.HeaderInfo(imageDecode, linearGradientDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                imageDecode = ReelPageConfigs.HeaderInfo.Image.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ReelPageConfigs.HeaderInfo headerInfo = (ReelPageConfigs.HeaderInfo) obj;
        if (headerInfo.getImage() != null) {
            ReelPageConfigs.HeaderInfo.Image.ADAPTER.encodeWithTag(protoWriter, 1, headerInfo.getImage());
        }
        if (headerInfo.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 2, headerInfo.getGradient());
        }
        protoWriter.writeBytes(headerInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReelPageConfigs.HeaderInfo headerInfo = (ReelPageConfigs.HeaderInfo) obj;
        int iE = headerInfo.unknownFields().e();
        if (headerInfo.getImage() != null) {
            iE += ReelPageConfigs.HeaderInfo.Image.ADAPTER.encodedSizeWithTag(1, headerInfo.getImage());
        }
        return headerInfo.getGradient() != null ? LinearGradient.ADAPTER.encodedSizeWithTag(2, headerInfo.getGradient()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ReelPageConfigs.HeaderInfo headerInfo = (ReelPageConfigs.HeaderInfo) obj;
        ReelPageConfigs.HeaderInfo.Image image = headerInfo.getImage();
        ReelPageConfigs.HeaderInfo.Image imageRedact = image != null ? ReelPageConfigs.HeaderInfo.Image.ADAPTER.redact(image) : null;
        LinearGradient gradient = headerInfo.getGradient();
        return new ReelPageConfigs.HeaderInfo(imageRedact, gradient != null ? LinearGradient.ADAPTER.redact(gradient) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReelPageConfigs.HeaderInfo headerInfo = (ReelPageConfigs.HeaderInfo) obj;
        reverseProtoWriter.writeBytes(headerInfo.unknownFields());
        if (headerInfo.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 2, headerInfo.getGradient());
        }
        if (headerInfo.getImage() != null) {
            ReelPageConfigs.HeaderInfo.Image.ADAPTER.encodeWithTag(reverseProtoWriter, 1, headerInfo.getImage());
        }
    }
}
