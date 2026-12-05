package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class n3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        SlotStyle slotStyleDecode = null;
        SlotStyle slotStyleDecode2 = null;
        SlotStyle slotStyleDecode3 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Styles(slotStyleDecode, slotStyleDecode2, slotStyleDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                slotStyleDecode = SlotStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                slotStyleDecode2 = SlotStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                slotStyleDecode3 = SlotStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Styles styles = (Styles) obj;
        if (styles.getDefault() != null) {
            SlotStyle.ADAPTER.encodeWithTag(protoWriter, 1, styles.getDefault());
        }
        if (styles.getSelected() != null) {
            SlotStyle.ADAPTER.encodeWithTag(protoWriter, 2, styles.getSelected());
        }
        if (styles.getDisabled() != null) {
            SlotStyle.ADAPTER.encodeWithTag(protoWriter, 3, styles.getDisabled());
        }
        protoWriter.writeBytes(styles.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Styles styles = (Styles) obj;
        int iE = styles.unknownFields().e();
        if (styles.getDefault() != null) {
            iE += SlotStyle.ADAPTER.encodedSizeWithTag(1, styles.getDefault());
        }
        if (styles.getSelected() != null) {
            iE += SlotStyle.ADAPTER.encodedSizeWithTag(2, styles.getSelected());
        }
        return styles.getDisabled() != null ? SlotStyle.ADAPTER.encodedSizeWithTag(3, styles.getDisabled()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Styles styles = (Styles) obj;
        SlotStyle slotStyle = styles.getDefault();
        SlotStyle slotStyleRedact = slotStyle != null ? SlotStyle.ADAPTER.redact(slotStyle) : null;
        SlotStyle selected = styles.getSelected();
        SlotStyle slotStyleRedact2 = selected != null ? SlotStyle.ADAPTER.redact(selected) : null;
        SlotStyle disabled = styles.getDisabled();
        return new Styles(slotStyleRedact, slotStyleRedact2, disabled != null ? SlotStyle.ADAPTER.redact(disabled) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Styles styles = (Styles) obj;
        reverseProtoWriter.writeBytes(styles.unknownFields());
        if (styles.getDisabled() != null) {
            SlotStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, styles.getDisabled());
        }
        if (styles.getSelected() != null) {
            SlotStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, styles.getSelected());
        }
        if (styles.getDefault() != null) {
            SlotStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 1, styles.getDefault());
        }
    }
}
