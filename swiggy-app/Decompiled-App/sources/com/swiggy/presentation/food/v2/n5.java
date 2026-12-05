package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class n5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        InlineImagePosition inlineImagePositionDecode = InlineImagePosition.INLINE_IMAGE_POSITION_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new InlineImage(strDecode, strDecode2, inlineImagePositionDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    inlineImagePositionDecode = InlineImagePosition.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        InlineImage inlineImage = (InlineImage) obj;
        if (!Intrinsics.e(inlineImage.getUrl(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, inlineImage.getUrl());
        }
        if (!Intrinsics.e(inlineImage.getPlaceholder_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, inlineImage.getPlaceholder_text());
        }
        if (!Intrinsics.e(inlineImage.getImage_position(), InlineImagePosition.INLINE_IMAGE_POSITION_INVALID.INSTANCE)) {
            InlineImagePosition.ADAPTER.encodeWithTag(protoWriter, 3, inlineImage.getImage_position());
        }
        protoWriter.writeBytes(inlineImage.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InlineImage inlineImage = (InlineImage) obj;
        int iE = inlineImage.unknownFields().e();
        if (!Intrinsics.e(inlineImage.getUrl(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, inlineImage.getUrl());
        }
        if (!Intrinsics.e(inlineImage.getPlaceholder_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, inlineImage.getPlaceholder_text());
        }
        return !Intrinsics.e(inlineImage.getImage_position(), InlineImagePosition.INLINE_IMAGE_POSITION_INVALID.INSTANCE) ? InlineImagePosition.ADAPTER.encodedSizeWithTag(3, inlineImage.getImage_position()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return InlineImage.a((InlineImage) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InlineImage inlineImage = (InlineImage) obj;
        reverseProtoWriter.writeBytes(inlineImage.unknownFields());
        if (!Intrinsics.e(inlineImage.getImage_position(), InlineImagePosition.INLINE_IMAGE_POSITION_INVALID.INSTANCE)) {
            InlineImagePosition.ADAPTER.encodeWithTag(reverseProtoWriter, 3, inlineImage.getImage_position());
        }
        if (!Intrinsics.e(inlineImage.getPlaceholder_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, inlineImage.getPlaceholder_text());
        }
        if (Intrinsics.e(inlineImage.getUrl(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, inlineImage.getUrl());
    }
}
