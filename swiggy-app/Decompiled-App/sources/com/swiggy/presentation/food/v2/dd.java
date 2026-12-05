package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class dd extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        TokenType tokenTypeDecode = TokenType.TOKEN_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        ImageInfoLayoutCard.TextStyle textStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Token(strDecode, tokenTypeDecode, textStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                try {
                    tokenTypeDecode = TokenType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                textStyleDecode = ImageInfoLayoutCard.TextStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Token token = (Token) obj;
        if (!Intrinsics.e(token.getValue_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, token.getValue_());
        }
        if (!Intrinsics.e(token.getType(), TokenType.TOKEN_TYPE_INVALID.INSTANCE)) {
            TokenType.ADAPTER.encodeWithTag(protoWriter, 2, token.getType());
        }
        if (token.getText_style() != null) {
            ImageInfoLayoutCard.TextStyle.ADAPTER.encodeWithTag(protoWriter, 3, token.getText_style());
        }
        protoWriter.writeBytes(token.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Token token = (Token) obj;
        int iE = token.unknownFields().e();
        if (!Intrinsics.e(token.getValue_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, token.getValue_());
        }
        if (!Intrinsics.e(token.getType(), TokenType.TOKEN_TYPE_INVALID.INSTANCE)) {
            iE += TokenType.ADAPTER.encodedSizeWithTag(2, token.getType());
        }
        return token.getText_style() != null ? ImageInfoLayoutCard.TextStyle.ADAPTER.encodedSizeWithTag(3, token.getText_style()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Token token = (Token) obj;
        ImageInfoLayoutCard.TextStyle text_style = token.getText_style();
        return Token.a(token, text_style != null ? ImageInfoLayoutCard.TextStyle.ADAPTER.redact(text_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Token token = (Token) obj;
        reverseProtoWriter.writeBytes(token.unknownFields());
        if (token.getText_style() != null) {
            ImageInfoLayoutCard.TextStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, token.getText_style());
        }
        if (!Intrinsics.e(token.getType(), TokenType.TOKEN_TYPE_INVALID.INSTANCE)) {
            TokenType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, token.getType());
        }
        if (Intrinsics.e(token.getValue_(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, token.getValue_());
    }
}
