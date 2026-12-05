package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Item.CalloutInfo.Type typeDecode = Item.CalloutInfo.Type.TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Item.CalloutInfo.SwitchCallout switchCalloutDecode = null;
        Item.CalloutInfo.LpgCallout lpgCalloutDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Item.CalloutInfo(typeDecode, switchCalloutDecode, lpgCalloutDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    typeDecode = Item.CalloutInfo.Type.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                switchCalloutDecode = Item.CalloutInfo.SwitchCallout.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                lpgCalloutDecode = Item.CalloutInfo.LpgCallout.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Item.CalloutInfo calloutInfo = (Item.CalloutInfo) obj;
        if (!Intrinsics.e(calloutInfo.getType(), Item.CalloutInfo.Type.TYPE_INVALID.INSTANCE)) {
            Item.CalloutInfo.Type.ADAPTER.encodeWithTag(protoWriter, 1, calloutInfo.getType());
        }
        Item.CalloutInfo.SwitchCallout.ADAPTER.encodeWithTag(protoWriter, 2, calloutInfo.getSwitch_callout());
        Item.CalloutInfo.LpgCallout.ADAPTER.encodeWithTag(protoWriter, 3, calloutInfo.getLpg_callout());
        protoWriter.writeBytes(calloutInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Item.CalloutInfo calloutInfo = (Item.CalloutInfo) obj;
        int iE = calloutInfo.unknownFields().e();
        if (!Intrinsics.e(calloutInfo.getType(), Item.CalloutInfo.Type.TYPE_INVALID.INSTANCE)) {
            iE += Item.CalloutInfo.Type.ADAPTER.encodedSizeWithTag(1, calloutInfo.getType());
        }
        return Item.CalloutInfo.LpgCallout.ADAPTER.encodedSizeWithTag(3, calloutInfo.getLpg_callout()) + Item.CalloutInfo.SwitchCallout.ADAPTER.encodedSizeWithTag(2, calloutInfo.getSwitch_callout()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Item.CalloutInfo calloutInfo = (Item.CalloutInfo) obj;
        Item.CalloutInfo.SwitchCallout switch_callout = calloutInfo.getSwitch_callout();
        Item.CalloutInfo.SwitchCallout switchCalloutRedact = switch_callout != null ? Item.CalloutInfo.SwitchCallout.ADAPTER.redact(switch_callout) : null;
        Item.CalloutInfo.LpgCallout lpg_callout = calloutInfo.getLpg_callout();
        return Item.CalloutInfo.a(calloutInfo, switchCalloutRedact, lpg_callout != null ? Item.CalloutInfo.LpgCallout.ADAPTER.redact(lpg_callout) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Item.CalloutInfo calloutInfo = (Item.CalloutInfo) obj;
        reverseProtoWriter.writeBytes(calloutInfo.unknownFields());
        Item.CalloutInfo.LpgCallout.ADAPTER.encodeWithTag(reverseProtoWriter, 3, calloutInfo.getLpg_callout());
        Item.CalloutInfo.SwitchCallout.ADAPTER.encodeWithTag(reverseProtoWriter, 2, calloutInfo.getSwitch_callout());
        if (Intrinsics.e(calloutInfo.getType(), Item.CalloutInfo.Type.TYPE_INVALID.INSTANCE)) {
            return;
        }
        Item.CalloutInfo.Type.ADAPTER.encodeWithTag(reverseProtoWriter, 1, calloutInfo.getType());
    }
}
