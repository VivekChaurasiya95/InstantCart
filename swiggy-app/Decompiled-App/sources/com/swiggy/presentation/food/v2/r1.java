package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        int iIntValue2 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CrossSellConstraints(iIntValue, iIntValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CrossSellConstraints crossSellConstraints = (CrossSellConstraints) obj;
        if (crossSellConstraints.getMin_items() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(crossSellConstraints.getMin_items()));
        }
        if (crossSellConstraints.getMax_items() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(crossSellConstraints.getMax_items()));
        }
        protoWriter.writeBytes(crossSellConstraints.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CrossSellConstraints crossSellConstraints = (CrossSellConstraints) obj;
        int iE = crossSellConstraints.unknownFields().e();
        if (crossSellConstraints.getMin_items() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(crossSellConstraints.getMin_items()));
        }
        return crossSellConstraints.getMax_items() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(crossSellConstraints.getMax_items())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return CrossSellConstraints.a((CrossSellConstraints) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CrossSellConstraints crossSellConstraints = (CrossSellConstraints) obj;
        reverseProtoWriter.writeBytes(crossSellConstraints.unknownFields());
        if (crossSellConstraints.getMax_items() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(crossSellConstraints.getMax_items()));
        }
        if (crossSellConstraints.getMin_items() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(crossSellConstraints.getMin_items()));
        }
    }
}
