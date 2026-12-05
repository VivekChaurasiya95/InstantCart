package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Label;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        Label labelDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ExpansionCta(iIntValue, labelDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                labelDecode = Label.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ExpansionCta expansionCta = (ExpansionCta) obj;
        if (expansionCta.getMax_restaurants_to_be_displayed() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(expansionCta.getMax_restaurants_to_be_displayed()));
        }
        if (expansionCta.getLabel() != null) {
            Label.ADAPTER.encodeWithTag(protoWriter, 2, expansionCta.getLabel());
        }
        protoWriter.writeBytes(expansionCta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ExpansionCta expansionCta = (ExpansionCta) obj;
        int iE = expansionCta.unknownFields().e();
        if (expansionCta.getMax_restaurants_to_be_displayed() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(expansionCta.getMax_restaurants_to_be_displayed()));
        }
        return expansionCta.getLabel() != null ? Label.ADAPTER.encodedSizeWithTag(2, expansionCta.getLabel()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ExpansionCta expansionCta = (ExpansionCta) obj;
        Label label = expansionCta.getLabel();
        return ExpansionCta.a(expansionCta, label != null ? Label.ADAPTER.redact(label) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ExpansionCta expansionCta = (ExpansionCta) obj;
        reverseProtoWriter.writeBytes(expansionCta.unknownFields());
        if (expansionCta.getLabel() != null) {
            Label.ADAPTER.encodeWithTag(reverseProtoWriter, 2, expansionCta.getLabel());
        }
        if (expansionCta.getMax_restaurants_to_be_displayed() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(expansionCta.getMax_restaurants_to_be_displayed()));
        }
    }
}
