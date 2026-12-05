package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ActionMenu.Action(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ActionMenu.Action action = (ActionMenu.Action) obj;
        if (!Intrinsics.e(action.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, action.getText());
        }
        if (!Intrinsics.e(action.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, action.getIcon());
        }
        if (!Intrinsics.e(action.getCta(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, action.getCta());
        }
        protoWriter.writeBytes(action.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ActionMenu.Action action = (ActionMenu.Action) obj;
        int iE = action.unknownFields().e();
        if (!Intrinsics.e(action.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, action.getText());
        }
        if (!Intrinsics.e(action.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, action.getIcon());
        }
        return !Intrinsics.e(action.getCta(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, action.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ActionMenu.Action.a((ActionMenu.Action) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ActionMenu.Action action = (ActionMenu.Action) obj;
        reverseProtoWriter.writeBytes(action.unknownFields());
        if (!Intrinsics.e(action.getCta(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, action.getCta());
        }
        if (!Intrinsics.e(action.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, action.getIcon());
        }
        if (Intrinsics.e(action.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, action.getText());
    }
}
