package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Dimension;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Dimension dimensionDecode = null;
        Dimension dimensionDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ReelPageConfigs.HeaderInfo.Image(strDecode, dimensionDecode, dimensionDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                dimensionDecode = Dimension.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                dimensionDecode2 = Dimension.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ReelPageConfigs.HeaderInfo.Image image = (ReelPageConfigs.HeaderInfo.Image) obj;
        if (!Intrinsics.e(image.getImage_path(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, image.getImage_path());
        }
        if (image.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 2, image.getHeight());
        }
        if (image.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 3, image.getWidth());
        }
        protoWriter.writeBytes(image.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReelPageConfigs.HeaderInfo.Image image = (ReelPageConfigs.HeaderInfo.Image) obj;
        int iE = image.unknownFields().e();
        if (!Intrinsics.e(image.getImage_path(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, image.getImage_path());
        }
        if (image.getHeight() != null) {
            iE += Dimension.ADAPTER.encodedSizeWithTag(2, image.getHeight());
        }
        return image.getWidth() != null ? Dimension.ADAPTER.encodedSizeWithTag(3, image.getWidth()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ReelPageConfigs.HeaderInfo.Image image = (ReelPageConfigs.HeaderInfo.Image) obj;
        Dimension height = image.getHeight();
        Dimension dimensionRedact = height != null ? Dimension.ADAPTER.redact(height) : null;
        Dimension width = image.getWidth();
        return ReelPageConfigs.HeaderInfo.Image.a(image, dimensionRedact, width != null ? Dimension.ADAPTER.redact(width) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReelPageConfigs.HeaderInfo.Image image = (ReelPageConfigs.HeaderInfo.Image) obj;
        reverseProtoWriter.writeBytes(image.unknownFields());
        if (image.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 3, image.getWidth());
        }
        if (image.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 2, image.getHeight());
        }
        if (Intrinsics.e(image.getImage_path(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, image.getImage_path());
    }
}
