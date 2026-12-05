package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PocketHeroMenuText(strDecode, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PocketHeroMenuText pocketHeroMenuText = (PocketHeroMenuText) obj;
        if (!Intrinsics.e(pocketHeroMenuText.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, pocketHeroMenuText.getText());
        }
        if (pocketHeroMenuText.getHighlight()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(pocketHeroMenuText.getHighlight()));
        }
        protoWriter.writeBytes(pocketHeroMenuText.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PocketHeroMenuText pocketHeroMenuText = (PocketHeroMenuText) obj;
        int iE = pocketHeroMenuText.unknownFields().e();
        if (!Intrinsics.e(pocketHeroMenuText.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, pocketHeroMenuText.getText());
        }
        return pocketHeroMenuText.getHighlight() ? ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(pocketHeroMenuText.getHighlight())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return PocketHeroMenuText.a((PocketHeroMenuText) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PocketHeroMenuText pocketHeroMenuText = (PocketHeroMenuText) obj;
        reverseProtoWriter.writeBytes(pocketHeroMenuText.unknownFields());
        if (pocketHeroMenuText.getHighlight()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(pocketHeroMenuText.getHighlight()));
        }
        if (Intrinsics.e(pocketHeroMenuText.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, pocketHeroMenuText.getText());
    }
}
