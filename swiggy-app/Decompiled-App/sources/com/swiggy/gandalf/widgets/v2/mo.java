package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class mo extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        TextInfo textInfoDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Tags(strDecode, strDecode3, strDecode2, textInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Tags tags = (Tags) obj;
        if (!Intrinsics.e(tags.getCategory(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, tags.getCategory());
        }
        if (!Intrinsics.e(tags.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, tags.getTitle());
        }
        if (!Intrinsics.e(tags.getImg_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, tags.getImg_url());
        }
        if (tags.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 4, tags.getText());
        }
        protoWriter.writeBytes(tags.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Tags tags = (Tags) obj;
        int iE = tags.unknownFields().e();
        if (!Intrinsics.e(tags.getCategory(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, tags.getCategory());
        }
        if (!Intrinsics.e(tags.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, tags.getTitle());
        }
        if (!Intrinsics.e(tags.getImg_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, tags.getImg_url());
        }
        return tags.getText() != null ? TextInfo.ADAPTER.encodedSizeWithTag(4, tags.getText()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Tags tags = (Tags) obj;
        TextInfo text = tags.getText();
        return Tags.a(tags, text != null ? TextInfo.ADAPTER.redact(text) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Tags tags = (Tags) obj;
        reverseProtoWriter.writeBytes(tags.unknownFields());
        if (tags.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, tags.getText());
        }
        if (!Intrinsics.e(tags.getImg_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, tags.getImg_url());
        }
        if (!Intrinsics.e(tags.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, tags.getTitle());
        }
        if (Intrinsics.e(tags.getCategory(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, tags.getCategory());
    }
}
