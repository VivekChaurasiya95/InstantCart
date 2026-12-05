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
public final class dg extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName fontNameDecode = FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        LogoCtx logoCtxDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Offer(strDecode3, logoCtxDecode, strDecode, strDecode2, fontNameDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                logoCtxDecode = LogoCtx.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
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
        Offer offer = (Offer) obj;
        if (!Intrinsics.e(offer.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, offer.getText());
        }
        if (offer.getLogo_ctx() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 2, offer.getLogo_ctx());
        }
        if (!Intrinsics.e(offer.getOne_exclusive(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, offer.getOne_exclusive());
        }
        if (!Intrinsics.e(offer.getText_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, offer.getText_colour());
        }
        if (!Intrinsics.e(offer.getFont(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 5, offer.getFont());
        }
        protoWriter.writeBytes(offer.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Offer offer = (Offer) obj;
        int iE = offer.unknownFields().e();
        if (!Intrinsics.e(offer.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, offer.getText());
        }
        if (offer.getLogo_ctx() != null) {
            iE += LogoCtx.ADAPTER.encodedSizeWithTag(2, offer.getLogo_ctx());
        }
        if (!Intrinsics.e(offer.getOne_exclusive(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, offer.getOne_exclusive());
        }
        if (!Intrinsics.e(offer.getText_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, offer.getText_colour());
        }
        return !Intrinsics.e(offer.getFont(), FontName.FONT_NAME_INVALID.INSTANCE) ? FontName.ADAPTER.encodedSizeWithTag(5, offer.getFont()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Offer offer = (Offer) obj;
        LogoCtx logo_ctx = offer.getLogo_ctx();
        return Offer.a(offer, logo_ctx != null ? LogoCtx.ADAPTER.redact(logo_ctx) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Offer offer = (Offer) obj;
        reverseProtoWriter.writeBytes(offer.unknownFields());
        if (!Intrinsics.e(offer.getFont(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 5, offer.getFont());
        }
        if (!Intrinsics.e(offer.getText_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, offer.getText_colour());
        }
        if (!Intrinsics.e(offer.getOne_exclusive(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, offer.getOne_exclusive());
        }
        if (offer.getLogo_ctx() != null) {
            LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 2, offer.getLogo_ctx());
        }
        if (Intrinsics.e(offer.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, offer.getText());
    }
}
