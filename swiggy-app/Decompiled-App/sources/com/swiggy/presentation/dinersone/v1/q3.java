package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TermsAndConditions(strDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(ProtoAdapter.STRING.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TermsAndConditions termsAndConditions = (TermsAndConditions) obj;
        if (!Intrinsics.e(termsAndConditions.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, termsAndConditions.getTitle());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 2, termsAndConditions.getTexts());
        protoWriter.writeBytes(termsAndConditions.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TermsAndConditions termsAndConditions = (TermsAndConditions) obj;
        int iE = termsAndConditions.unknownFields().e();
        if (!Intrinsics.e(termsAndConditions.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, termsAndConditions.getTitle());
        }
        return ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(2, termsAndConditions.getTexts()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TermsAndConditions.a((TermsAndConditions) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TermsAndConditions termsAndConditions = (TermsAndConditions) obj;
        reverseProtoWriter.writeBytes(termsAndConditions.unknownFields());
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 2, termsAndConditions.getTexts());
        if (Intrinsics.e(termsAndConditions.getTitle(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, termsAndConditions.getTitle());
    }
}
