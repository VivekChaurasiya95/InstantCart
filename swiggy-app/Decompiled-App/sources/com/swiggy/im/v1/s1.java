package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemCollectionCard.StyleAttributes(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        ItemCollectionCard.StyleAttributes styleAttributes = (ItemCollectionCard.StyleAttributes) obj;
        if (!Intrinsics.e(styleAttributes.getBorder_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, styleAttributes.getBorder_color());
        }
        if (!Intrinsics.e(styleAttributes.getOffer_price_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, styleAttributes.getOffer_price_color());
        }
        protoWriter.writeBytes(styleAttributes.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemCollectionCard.StyleAttributes styleAttributes = (ItemCollectionCard.StyleAttributes) obj;
        int iE = styleAttributes.unknownFields().e();
        if (!Intrinsics.e(styleAttributes.getBorder_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, styleAttributes.getBorder_color());
        }
        return !Intrinsics.e(styleAttributes.getOffer_price_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, styleAttributes.getOffer_price_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ItemCollectionCard.StyleAttributes.a((ItemCollectionCard.StyleAttributes) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemCollectionCard.StyleAttributes styleAttributes = (ItemCollectionCard.StyleAttributes) obj;
        reverseProtoWriter.writeBytes(styleAttributes.unknownFields());
        if (!Intrinsics.e(styleAttributes.getOffer_price_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, styleAttributes.getOffer_price_color());
        }
        if (Intrinsics.e(styleAttributes.getBorder_color(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, styleAttributes.getBorder_color());
    }
}
