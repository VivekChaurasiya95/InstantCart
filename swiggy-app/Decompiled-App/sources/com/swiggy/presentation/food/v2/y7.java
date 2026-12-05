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
public final class y7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        IconSource iconSourceDecode = IconSource.ICON_SOURCE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OfferIcon(iconSourceDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    iconSourceDecode = IconSource.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OfferIcon offerIcon = (OfferIcon) obj;
        if (!Intrinsics.e(offerIcon.getSource(), IconSource.ICON_SOURCE_INVALID.INSTANCE)) {
            IconSource.ADAPTER.encodeWithTag(protoWriter, 1, offerIcon.getSource());
        }
        if (!Intrinsics.e(offerIcon.getRelative_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, offerIcon.getRelative_url());
        }
        protoWriter.writeBytes(offerIcon.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferIcon offerIcon = (OfferIcon) obj;
        int iE = offerIcon.unknownFields().e();
        if (!Intrinsics.e(offerIcon.getSource(), IconSource.ICON_SOURCE_INVALID.INSTANCE)) {
            iE += IconSource.ADAPTER.encodedSizeWithTag(1, offerIcon.getSource());
        }
        return !Intrinsics.e(offerIcon.getRelative_url(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, offerIcon.getRelative_url()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return OfferIcon.a((OfferIcon) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferIcon offerIcon = (OfferIcon) obj;
        reverseProtoWriter.writeBytes(offerIcon.unknownFields());
        if (!Intrinsics.e(offerIcon.getRelative_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, offerIcon.getRelative_url());
        }
        if (Intrinsics.e(offerIcon.getSource(), IconSource.ICON_SOURCE_INVALID.INSTANCE)) {
            return;
        }
        IconSource.ADAPTER.encodeWithTag(reverseProtoWriter, 1, offerIcon.getSource());
    }
}
