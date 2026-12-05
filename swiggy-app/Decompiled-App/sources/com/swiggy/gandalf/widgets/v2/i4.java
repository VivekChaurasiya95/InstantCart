package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ContextTriggerWidget.ContextTriggerImage(strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        ContextTriggerWidget.ContextTriggerImage contextTriggerImage = (ContextTriggerWidget.ContextTriggerImage) obj;
        if (!Intrinsics.e(contextTriggerImage.getImage_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, contextTriggerImage.getImage_url());
        }
        protoWriter.writeBytes(contextTriggerImage.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ContextTriggerWidget.ContextTriggerImage contextTriggerImage = (ContextTriggerWidget.ContextTriggerImage) obj;
        int iE = contextTriggerImage.unknownFields().e();
        return !Intrinsics.e(contextTriggerImage.getImage_url(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(1, contextTriggerImage.getImage_url()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ContextTriggerWidget.ContextTriggerImage.a((ContextTriggerWidget.ContextTriggerImage) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ContextTriggerWidget.ContextTriggerImage contextTriggerImage = (ContextTriggerWidget.ContextTriggerImage) obj;
        reverseProtoWriter.writeBytes(contextTriggerImage.unknownFields());
        if (Intrinsics.e(contextTriggerImage.getImage_url(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, contextTriggerImage.getImage_url());
    }
}
