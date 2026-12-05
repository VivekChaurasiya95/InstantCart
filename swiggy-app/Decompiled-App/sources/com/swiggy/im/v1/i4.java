package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Dimension dimensionDecode = null;
        Dimension dimensionDecode2 = null;
        LinearGradient linearGradientDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ReelPageConfigs.ScrollBarConfig(dimensionDecode, dimensionDecode2, linearGradientDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                dimensionDecode = Dimension.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                dimensionDecode2 = Dimension.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ReelPageConfigs.ScrollBarConfig scrollBarConfig = (ReelPageConfigs.ScrollBarConfig) obj;
        if (scrollBarConfig.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 1, scrollBarConfig.getWidth());
        }
        if (scrollBarConfig.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 2, scrollBarConfig.getHeight());
        }
        if (scrollBarConfig.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 3, scrollBarConfig.getGradient());
        }
        protoWriter.writeBytes(scrollBarConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReelPageConfigs.ScrollBarConfig scrollBarConfig = (ReelPageConfigs.ScrollBarConfig) obj;
        int iE = scrollBarConfig.unknownFields().e();
        if (scrollBarConfig.getWidth() != null) {
            iE += Dimension.ADAPTER.encodedSizeWithTag(1, scrollBarConfig.getWidth());
        }
        if (scrollBarConfig.getHeight() != null) {
            iE += Dimension.ADAPTER.encodedSizeWithTag(2, scrollBarConfig.getHeight());
        }
        return scrollBarConfig.getGradient() != null ? LinearGradient.ADAPTER.encodedSizeWithTag(3, scrollBarConfig.getGradient()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ReelPageConfigs.ScrollBarConfig scrollBarConfig = (ReelPageConfigs.ScrollBarConfig) obj;
        Dimension width = scrollBarConfig.getWidth();
        Dimension dimensionRedact = width != null ? Dimension.ADAPTER.redact(width) : null;
        Dimension height = scrollBarConfig.getHeight();
        Dimension dimensionRedact2 = height != null ? Dimension.ADAPTER.redact(height) : null;
        LinearGradient gradient = scrollBarConfig.getGradient();
        return new ReelPageConfigs.ScrollBarConfig(dimensionRedact, dimensionRedact2, gradient != null ? LinearGradient.ADAPTER.redact(gradient) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReelPageConfigs.ScrollBarConfig scrollBarConfig = (ReelPageConfigs.ScrollBarConfig) obj;
        reverseProtoWriter.writeBytes(scrollBarConfig.unknownFields());
        if (scrollBarConfig.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 3, scrollBarConfig.getGradient());
        }
        if (scrollBarConfig.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 2, scrollBarConfig.getHeight());
        }
        if (scrollBarConfig.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 1, scrollBarConfig.getWidth());
        }
    }
}
