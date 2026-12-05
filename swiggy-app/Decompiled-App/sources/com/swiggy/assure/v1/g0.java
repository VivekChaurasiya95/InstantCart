package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class g0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        int iIntValue4 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.Dimensions(iIntValue, iIntValue2, iIntValue3, iIntValue4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 3) {
                iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue4 = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation.Dimensions dimensions = (Variation.Dimensions) obj;
        if (dimensions.getLength_in_cm() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(dimensions.getLength_in_cm()));
        }
        if (dimensions.getWidth_in_cm() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(dimensions.getWidth_in_cm()));
        }
        if (dimensions.getHeight_in_cm() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(dimensions.getHeight_in_cm()));
        }
        if (dimensions.getVolume_in_cc() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(dimensions.getVolume_in_cc()));
        }
        protoWriter.writeBytes(dimensions.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.Dimensions dimensions = (Variation.Dimensions) obj;
        int iE = dimensions.unknownFields().e();
        if (dimensions.getLength_in_cm() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(dimensions.getLength_in_cm()));
        }
        if (dimensions.getWidth_in_cm() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(dimensions.getWidth_in_cm()));
        }
        if (dimensions.getHeight_in_cm() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(dimensions.getHeight_in_cm()));
        }
        return dimensions.getVolume_in_cc() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(dimensions.getVolume_in_cc())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Variation.Dimensions.a((Variation.Dimensions) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.Dimensions dimensions = (Variation.Dimensions) obj;
        reverseProtoWriter.writeBytes(dimensions.unknownFields());
        if (dimensions.getVolume_in_cc() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(dimensions.getVolume_in_cc()));
        }
        if (dimensions.getHeight_in_cm() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(dimensions.getHeight_in_cm()));
        }
        if (dimensions.getWidth_in_cm() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(dimensions.getWidth_in_cm()));
        }
        if (dimensions.getLength_in_cm() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(dimensions.getLength_in_cm()));
        }
    }
}
