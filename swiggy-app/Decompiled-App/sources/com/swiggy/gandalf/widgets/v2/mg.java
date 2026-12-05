package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class mg extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OneTapSwiggyOneEntryPoint.DarkMode(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        OneTapSwiggyOneEntryPoint.DarkMode darkMode = (OneTapSwiggyOneEntryPoint.DarkMode) obj;
        if (!Intrinsics.e(darkMode.getIcon_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, darkMode.getIcon_image());
        }
        if (!Intrinsics.e(darkMode.getBg_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, darkMode.getBg_image());
        }
        if (!Intrinsics.e(darkMode.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, darkMode.getText_color());
        }
        protoWriter.writeBytes(darkMode.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OneTapSwiggyOneEntryPoint.DarkMode darkMode = (OneTapSwiggyOneEntryPoint.DarkMode) obj;
        int iE = darkMode.unknownFields().e();
        if (!Intrinsics.e(darkMode.getIcon_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, darkMode.getIcon_image());
        }
        if (!Intrinsics.e(darkMode.getBg_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, darkMode.getBg_image());
        }
        return !Intrinsics.e(darkMode.getText_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, darkMode.getText_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return OneTapSwiggyOneEntryPoint.DarkMode.a((OneTapSwiggyOneEntryPoint.DarkMode) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OneTapSwiggyOneEntryPoint.DarkMode darkMode = (OneTapSwiggyOneEntryPoint.DarkMode) obj;
        reverseProtoWriter.writeBytes(darkMode.unknownFields());
        if (!Intrinsics.e(darkMode.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, darkMode.getText_color());
        }
        if (!Intrinsics.e(darkMode.getBg_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, darkMode.getBg_image());
        }
        if (Intrinsics.e(darkMode.getIcon_image(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, darkMode.getIcon_image());
    }
}
