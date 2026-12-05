package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemCustomization(ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemCustomization itemCustomization = (ItemCustomization) obj;
        if (itemCustomization.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 1, itemCustomization.getCta());
        }
        protoWriter.writeBytes(itemCustomization.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemCustomization itemCustomization = (ItemCustomization) obj;
        int iE = itemCustomization.unknownFields().e();
        return itemCustomization.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(1, itemCustomization.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Cta cta = ((ItemCustomization) obj).getCta();
        return new ItemCustomization(cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemCustomization itemCustomization = (ItemCustomization) obj;
        reverseProtoWriter.writeBytes(itemCustomization.unknownFields());
        if (itemCustomization.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 1, itemCustomization.getCta());
        }
    }
}
