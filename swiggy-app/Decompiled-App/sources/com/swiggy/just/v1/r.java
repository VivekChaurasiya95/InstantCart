package com.swiggy.just.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ListingVariantOption(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        ListingVariantOption listingVariantOption = (ListingVariantOption) obj;
        if (!Intrinsics.e(listingVariantOption.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, listingVariantOption.getId());
        }
        if (!Intrinsics.e(listingVariantOption.getValue_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, listingVariantOption.getValue_());
        }
        protoWriter.writeBytes(listingVariantOption.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ListingVariantOption listingVariantOption = (ListingVariantOption) obj;
        int iE = listingVariantOption.unknownFields().e();
        if (!Intrinsics.e(listingVariantOption.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, listingVariantOption.getId());
        }
        return !Intrinsics.e(listingVariantOption.getValue_(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, listingVariantOption.getValue_()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ListingVariantOption.a((ListingVariantOption) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ListingVariantOption listingVariantOption = (ListingVariantOption) obj;
        reverseProtoWriter.writeBytes(listingVariantOption.unknownFields());
        if (!Intrinsics.e(listingVariantOption.getValue_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, listingVariantOption.getValue_());
        }
        if (Intrinsics.e(listingVariantOption.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, listingVariantOption.getId());
    }
}
