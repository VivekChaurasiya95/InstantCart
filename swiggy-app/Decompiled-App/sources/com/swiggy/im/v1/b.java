package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        ActionCardItemMeta actionCardItemMetaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ActionCardItem(strDecode, actionCardItemMetaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                actionCardItemMetaDecode = ActionCardItemMeta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ActionCardItem actionCardItem = (ActionCardItem) obj;
        if (!Intrinsics.e(actionCardItem.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, actionCardItem.getTitle());
        }
        if (actionCardItem.getMeta() != null) {
            ActionCardItemMeta.ADAPTER.encodeWithTag(protoWriter, 2, actionCardItem.getMeta());
        }
        protoWriter.writeBytes(actionCardItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ActionCardItem actionCardItem = (ActionCardItem) obj;
        int iE = actionCardItem.unknownFields().e();
        if (!Intrinsics.e(actionCardItem.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, actionCardItem.getTitle());
        }
        return actionCardItem.getMeta() != null ? ActionCardItemMeta.ADAPTER.encodedSizeWithTag(2, actionCardItem.getMeta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ActionCardItem actionCardItem = (ActionCardItem) obj;
        ActionCardItemMeta meta = actionCardItem.getMeta();
        return ActionCardItem.a(actionCardItem, meta != null ? ActionCardItemMeta.ADAPTER.redact(meta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ActionCardItem actionCardItem = (ActionCardItem) obj;
        reverseProtoWriter.writeBytes(actionCardItem.unknownFields());
        if (actionCardItem.getMeta() != null) {
            ActionCardItemMeta.ADAPTER.encodeWithTag(reverseProtoWriter, 2, actionCardItem.getMeta());
        }
        if (Intrinsics.e(actionCardItem.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, actionCardItem.getTitle());
    }
}
