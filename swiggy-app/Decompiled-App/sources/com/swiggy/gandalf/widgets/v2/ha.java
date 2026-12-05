package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ha extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new HeaderWidget.Icon(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        HeaderWidget.Icon icon = (HeaderWidget.Icon) obj;
        if (!Intrinsics.e(icon.getIcon_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, icon.getIcon_type());
        }
        if (!Intrinsics.e(icon.getIcon_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, icon.getIcon_color());
        }
        protoWriter.writeBytes(icon.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        HeaderWidget.Icon icon = (HeaderWidget.Icon) obj;
        int iE = icon.unknownFields().e();
        if (!Intrinsics.e(icon.getIcon_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, icon.getIcon_type());
        }
        return !Intrinsics.e(icon.getIcon_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, icon.getIcon_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return HeaderWidget.Icon.a((HeaderWidget.Icon) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        HeaderWidget.Icon icon = (HeaderWidget.Icon) obj;
        reverseProtoWriter.writeBytes(icon.unknownFields());
        if (!Intrinsics.e(icon.getIcon_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, icon.getIcon_color());
        }
        if (Intrinsics.e(icon.getIcon_type(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, icon.getIcon_type());
    }
}
