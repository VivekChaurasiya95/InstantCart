package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ContextTriggerWidget.ContextTriggerLottie(strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        ContextTriggerWidget.ContextTriggerLottie contextTriggerLottie = (ContextTriggerWidget.ContextTriggerLottie) obj;
        if (!Intrinsics.e(contextTriggerLottie.getLottie_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, contextTriggerLottie.getLottie_url());
        }
        protoWriter.writeBytes(contextTriggerLottie.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ContextTriggerWidget.ContextTriggerLottie contextTriggerLottie = (ContextTriggerWidget.ContextTriggerLottie) obj;
        int iE = contextTriggerLottie.unknownFields().e();
        return !Intrinsics.e(contextTriggerLottie.getLottie_url(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(1, contextTriggerLottie.getLottie_url()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ContextTriggerWidget.ContextTriggerLottie.a((ContextTriggerWidget.ContextTriggerLottie) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ContextTriggerWidget.ContextTriggerLottie contextTriggerLottie = (ContextTriggerWidget.ContextTriggerLottie) obj;
        reverseProtoWriter.writeBytes(contextTriggerLottie.unknownFields());
        if (Intrinsics.e(contextTriggerLottie.getLottie_url(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, contextTriggerLottie.getLottie_url());
    }
}
