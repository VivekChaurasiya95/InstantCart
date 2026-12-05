package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        ItemCollectionCard.Callout.SwitchCallout switchCalloutDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemCollectionCard.Callout(switchCalloutDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                switchCalloutDecode = ItemCollectionCard.Callout.SwitchCallout.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemCollectionCard.Callout callout = (ItemCollectionCard.Callout) obj;
        ItemCollectionCard.Callout.SwitchCallout.ADAPTER.encodeWithTag(protoWriter, 1, callout.getSwitch_callout());
        protoWriter.writeBytes(callout.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemCollectionCard.Callout callout = (ItemCollectionCard.Callout) obj;
        return ItemCollectionCard.Callout.SwitchCallout.ADAPTER.encodedSizeWithTag(1, callout.getSwitch_callout()) + callout.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ItemCollectionCard.Callout.SwitchCallout switch_callout = ((ItemCollectionCard.Callout) obj).getSwitch_callout();
        return new ItemCollectionCard.Callout(switch_callout != null ? ItemCollectionCard.Callout.SwitchCallout.ADAPTER.redact(switch_callout) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemCollectionCard.Callout callout = (ItemCollectionCard.Callout) obj;
        reverseProtoWriter.writeBytes(callout.unknownFields());
        ItemCollectionCard.Callout.SwitchCallout.ADAPTER.encodeWithTag(reverseProtoWriter, 1, callout.getSwitch_callout());
    }
}
