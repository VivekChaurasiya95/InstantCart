package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GlobalPmmWidget.ElongatedLogo(strDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        GlobalPmmWidget.ElongatedLogo elongatedLogo = (GlobalPmmWidget.ElongatedLogo) obj;
        if (!Intrinsics.e(elongatedLogo.getLogo_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, elongatedLogo.getLogo_url());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 2, elongatedLogo.getText());
        protoWriter.writeBytes(elongatedLogo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GlobalPmmWidget.ElongatedLogo elongatedLogo = (GlobalPmmWidget.ElongatedLogo) obj;
        int iE = elongatedLogo.unknownFields().e();
        if (!Intrinsics.e(elongatedLogo.getLogo_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, elongatedLogo.getLogo_url());
        }
        return ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(2, elongatedLogo.getText()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return GlobalPmmWidget.ElongatedLogo.a((GlobalPmmWidget.ElongatedLogo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GlobalPmmWidget.ElongatedLogo elongatedLogo = (GlobalPmmWidget.ElongatedLogo) obj;
        reverseProtoWriter.writeBytes(elongatedLogo.unknownFields());
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 2, elongatedLogo.getText());
        if (Intrinsics.e(elongatedLogo.getLogo_url(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, elongatedLogo.getLogo_url());
    }
}
