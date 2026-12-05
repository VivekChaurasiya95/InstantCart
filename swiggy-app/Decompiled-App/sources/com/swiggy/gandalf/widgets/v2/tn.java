package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class tn extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SurgeWidget.BackgroundLottie(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SurgeWidget.BackgroundLottie backgroundLottie = (SurgeWidget.BackgroundLottie) obj;
        if (!Intrinsics.e(backgroundLottie.getDark(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, backgroundLottie.getDark());
        }
        if (!Intrinsics.e(backgroundLottie.getLight(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, backgroundLottie.getLight());
        }
        protoWriter.writeBytes(backgroundLottie.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SurgeWidget.BackgroundLottie backgroundLottie = (SurgeWidget.BackgroundLottie) obj;
        int iE = backgroundLottie.unknownFields().e();
        if (!Intrinsics.e(backgroundLottie.getDark(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, backgroundLottie.getDark());
        }
        return !Intrinsics.e(backgroundLottie.getLight(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, backgroundLottie.getLight()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return SurgeWidget.BackgroundLottie.a((SurgeWidget.BackgroundLottie) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SurgeWidget.BackgroundLottie backgroundLottie = (SurgeWidget.BackgroundLottie) obj;
        reverseProtoWriter.writeBytes(backgroundLottie.unknownFields());
        if (!Intrinsics.e(backgroundLottie.getLight(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, backgroundLottie.getLight());
        }
        if (Intrinsics.e(backgroundLottie.getDark(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, backgroundLottie.getDark());
    }
}
