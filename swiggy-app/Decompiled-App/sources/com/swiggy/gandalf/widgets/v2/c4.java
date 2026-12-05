package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ContainerWithElements.ColumnsConfig(iIntValue, iIntValue2, iIntValue3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ContainerWithElements.ColumnsConfig columnsConfig = (ContainerWithElements.ColumnsConfig) obj;
        if (columnsConfig.getDefault() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(columnsConfig.getDefault()));
        }
        if (columnsConfig.getMin() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(columnsConfig.getMin()));
        }
        if (columnsConfig.getMax() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(columnsConfig.getMax()));
        }
        protoWriter.writeBytes(columnsConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ContainerWithElements.ColumnsConfig columnsConfig = (ContainerWithElements.ColumnsConfig) obj;
        int iE = columnsConfig.unknownFields().e();
        if (columnsConfig.getDefault() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(columnsConfig.getDefault()));
        }
        if (columnsConfig.getMin() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(columnsConfig.getMin()));
        }
        return columnsConfig.getMax() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(columnsConfig.getMax())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ContainerWithElements.ColumnsConfig.a((ContainerWithElements.ColumnsConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ContainerWithElements.ColumnsConfig columnsConfig = (ContainerWithElements.ColumnsConfig) obj;
        reverseProtoWriter.writeBytes(columnsConfig.unknownFields());
        if (columnsConfig.getMax() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(columnsConfig.getMax()));
        }
        if (columnsConfig.getMin() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(columnsConfig.getMin()));
        }
        if (columnsConfig.getDefault() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(columnsConfig.getDefault()));
        }
    }
}
