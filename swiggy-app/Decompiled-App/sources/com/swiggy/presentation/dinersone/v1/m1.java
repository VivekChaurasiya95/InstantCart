package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        TextInfo textInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GenerateBillStateRenderConfigDescription(strDecode, textInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GenerateBillStateRenderConfigDescription generateBillStateRenderConfigDescription = (GenerateBillStateRenderConfigDescription) obj;
        if (!Intrinsics.e(generateBillStateRenderConfigDescription.getLeading_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, generateBillStateRenderConfigDescription.getLeading_icon());
        }
        if (generateBillStateRenderConfigDescription.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, generateBillStateRenderConfigDescription.getText());
        }
        protoWriter.writeBytes(generateBillStateRenderConfigDescription.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GenerateBillStateRenderConfigDescription generateBillStateRenderConfigDescription = (GenerateBillStateRenderConfigDescription) obj;
        int iE = generateBillStateRenderConfigDescription.unknownFields().e();
        if (!Intrinsics.e(generateBillStateRenderConfigDescription.getLeading_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, generateBillStateRenderConfigDescription.getLeading_icon());
        }
        return generateBillStateRenderConfigDescription.getText() != null ? TextInfo.ADAPTER.encodedSizeWithTag(2, generateBillStateRenderConfigDescription.getText()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GenerateBillStateRenderConfigDescription generateBillStateRenderConfigDescription = (GenerateBillStateRenderConfigDescription) obj;
        TextInfo text = generateBillStateRenderConfigDescription.getText();
        return GenerateBillStateRenderConfigDescription.a(generateBillStateRenderConfigDescription, text != null ? TextInfo.ADAPTER.redact(text) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GenerateBillStateRenderConfigDescription generateBillStateRenderConfigDescription = (GenerateBillStateRenderConfigDescription) obj;
        reverseProtoWriter.writeBytes(generateBillStateRenderConfigDescription.unknownFields());
        if (generateBillStateRenderConfigDescription.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, generateBillStateRenderConfigDescription.getText());
        }
        if (Intrinsics.e(generateBillStateRenderConfigDescription.getLeading_icon(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, generateBillStateRenderConfigDescription.getLeading_icon());
    }
}
