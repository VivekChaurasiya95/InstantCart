package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ActionCardItemMeta(strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ActionCardItemMeta actionCardItemMeta = (ActionCardItemMeta) obj;
        if (!Intrinsics.e(actionCardItemMeta.getRecipe_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, actionCardItemMeta.getRecipe_id());
        }
        protoWriter.writeBytes(actionCardItemMeta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ActionCardItemMeta actionCardItemMeta = (ActionCardItemMeta) obj;
        int iE = actionCardItemMeta.unknownFields().e();
        return !Intrinsics.e(actionCardItemMeta.getRecipe_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(1, actionCardItemMeta.getRecipe_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ActionCardItemMeta.a((ActionCardItemMeta) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ActionCardItemMeta actionCardItemMeta = (ActionCardItemMeta) obj;
        reverseProtoWriter.writeBytes(actionCardItemMeta.unknownFields());
        if (Intrinsics.e(actionCardItemMeta.getRecipe_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, actionCardItemMeta.getRecipe_id());
    }
}
