package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName fontNameDecode = FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Container.TextStyle(strDecode, strDecode2, fontNameDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    fontNameDecode = FontName.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Container.TextStyle textStyle = (Container.TextStyle) obj;
        if (!Intrinsics.e(textStyle.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, textStyle.getColor());
        }
        if (!Intrinsics.e(textStyle.getFont(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, textStyle.getFont());
        }
        if (!Intrinsics.e(textStyle.getFont_name(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 3, textStyle.getFont_name());
        }
        protoWriter.writeBytes(textStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Container.TextStyle textStyle = (Container.TextStyle) obj;
        int iE = textStyle.unknownFields().e();
        if (!Intrinsics.e(textStyle.getColor(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, textStyle.getColor());
        }
        if (!Intrinsics.e(textStyle.getFont(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, textStyle.getFont());
        }
        return !Intrinsics.e(textStyle.getFont_name(), FontName.FONT_NAME_INVALID.INSTANCE) ? FontName.ADAPTER.encodedSizeWithTag(3, textStyle.getFont_name()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Container.TextStyle.a((Container.TextStyle) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Container.TextStyle textStyle = (Container.TextStyle) obj;
        reverseProtoWriter.writeBytes(textStyle.unknownFields());
        if (!Intrinsics.e(textStyle.getFont_name(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 3, textStyle.getFont_name());
        }
        if (!Intrinsics.e(textStyle.getFont(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, textStyle.getFont());
        }
        if (Intrinsics.e(textStyle.getColor(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, textStyle.getColor());
    }
}
