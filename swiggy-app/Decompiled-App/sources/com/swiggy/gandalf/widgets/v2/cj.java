package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class cj extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ProgressBarConfig(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ProgressBarConfig progressBarConfig = (ProgressBarConfig) obj;
        if (!Intrinsics.e(progressBarConfig.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, progressBarConfig.getText());
        }
        if (!Intrinsics.e(progressBarConfig.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, progressBarConfig.getText_color());
        }
        if (!Intrinsics.e(progressBarConfig.getProgress_bar_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, progressBarConfig.getProgress_bar_color());
        }
        if (!Intrinsics.e(progressBarConfig.getProgress_bar_bg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, progressBarConfig.getProgress_bar_bg_color());
        }
        protoWriter.writeBytes(progressBarConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ProgressBarConfig progressBarConfig = (ProgressBarConfig) obj;
        int iE = progressBarConfig.unknownFields().e();
        if (!Intrinsics.e(progressBarConfig.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, progressBarConfig.getText());
        }
        if (!Intrinsics.e(progressBarConfig.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, progressBarConfig.getText_color());
        }
        if (!Intrinsics.e(progressBarConfig.getProgress_bar_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, progressBarConfig.getProgress_bar_color());
        }
        return !Intrinsics.e(progressBarConfig.getProgress_bar_bg_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, progressBarConfig.getProgress_bar_bg_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ProgressBarConfig.a((ProgressBarConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ProgressBarConfig progressBarConfig = (ProgressBarConfig) obj;
        reverseProtoWriter.writeBytes(progressBarConfig.unknownFields());
        if (!Intrinsics.e(progressBarConfig.getProgress_bar_bg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, progressBarConfig.getProgress_bar_bg_color());
        }
        if (!Intrinsics.e(progressBarConfig.getProgress_bar_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, progressBarConfig.getProgress_bar_color());
        }
        if (!Intrinsics.e(progressBarConfig.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, progressBarConfig.getText_color());
        }
        if (Intrinsics.e(progressBarConfig.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, progressBarConfig.getText());
    }
}
