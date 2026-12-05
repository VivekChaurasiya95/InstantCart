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
public final class h8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName fontNameDecode = FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Padding paddingDecode = null;
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Footer.FooterStyle(strDecode2, paddingDecode, strDecode, fontNameDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                paddingDecode = Padding.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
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
        Footer.FooterStyle footerStyle = (Footer.FooterStyle) obj;
        if (!Intrinsics.e(footerStyle.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, footerStyle.getText_color());
        }
        if (footerStyle.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 2, footerStyle.getPadding());
        }
        if (!Intrinsics.e(footerStyle.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, footerStyle.getBackground_color());
        }
        if (!Intrinsics.e(footerStyle.getText_font(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 4, footerStyle.getText_font());
        }
        protoWriter.writeBytes(footerStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Footer.FooterStyle footerStyle = (Footer.FooterStyle) obj;
        int iE = footerStyle.unknownFields().e();
        if (!Intrinsics.e(footerStyle.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, footerStyle.getText_color());
        }
        if (footerStyle.getPadding() != null) {
            iE += Padding.ADAPTER.encodedSizeWithTag(2, footerStyle.getPadding());
        }
        if (!Intrinsics.e(footerStyle.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, footerStyle.getBackground_color());
        }
        return !Intrinsics.e(footerStyle.getText_font(), FontName.FONT_NAME_INVALID.INSTANCE) ? FontName.ADAPTER.encodedSizeWithTag(4, footerStyle.getText_font()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Footer.FooterStyle footerStyle = (Footer.FooterStyle) obj;
        Padding padding = footerStyle.getPadding();
        return Footer.FooterStyle.a(footerStyle, padding != null ? Padding.ADAPTER.redact(padding) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Footer.FooterStyle footerStyle = (Footer.FooterStyle) obj;
        reverseProtoWriter.writeBytes(footerStyle.unknownFields());
        if (!Intrinsics.e(footerStyle.getText_font(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 4, footerStyle.getText_font());
        }
        if (!Intrinsics.e(footerStyle.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, footerStyle.getBackground_color());
        }
        if (footerStyle.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 2, footerStyle.getPadding());
        }
        if (Intrinsics.e(footerStyle.getText_color(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, footerStyle.getText_color());
    }
}
