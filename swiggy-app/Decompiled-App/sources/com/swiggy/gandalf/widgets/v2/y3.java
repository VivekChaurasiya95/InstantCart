package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Dimension dimensionDecode = null;
        Dimension dimensionDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Container.ContainerSize(dimensionDecode, dimensionDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                dimensionDecode = Dimension.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                dimensionDecode2 = Dimension.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Container.ContainerSize containerSize = (Container.ContainerSize) obj;
        if (containerSize.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 1, containerSize.getWidth());
        }
        if (containerSize.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 2, containerSize.getHeight());
        }
        protoWriter.writeBytes(containerSize.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Container.ContainerSize containerSize = (Container.ContainerSize) obj;
        int iE = containerSize.unknownFields().e();
        if (containerSize.getWidth() != null) {
            iE += Dimension.ADAPTER.encodedSizeWithTag(1, containerSize.getWidth());
        }
        return containerSize.getHeight() != null ? Dimension.ADAPTER.encodedSizeWithTag(2, containerSize.getHeight()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Container.ContainerSize containerSize = (Container.ContainerSize) obj;
        Dimension width = containerSize.getWidth();
        Dimension dimensionRedact = width != null ? Dimension.ADAPTER.redact(width) : null;
        Dimension height = containerSize.getHeight();
        return new Container.ContainerSize(dimensionRedact, height != null ? Dimension.ADAPTER.redact(height) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Container.ContainerSize containerSize = (Container.ContainerSize) obj;
        reverseProtoWriter.writeBytes(containerSize.unknownFields());
        if (containerSize.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 2, containerSize.getHeight());
        }
        if (containerSize.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 1, containerSize.getWidth());
        }
    }
}
