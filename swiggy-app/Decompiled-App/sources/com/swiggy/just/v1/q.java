package com.swiggy.just.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ListingVariantDisplayStyle listingVariantDisplayStyleDecode = ListingVariantDisplayStyle.LISTING_VARIANT_DISPLAY_STYLE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ListingVariantInfo(listingVariantDisplayStyleDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    listingVariantDisplayStyleDecode = ListingVariantDisplayStyle.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(ListingVariantOption.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ListingVariantInfo listingVariantInfo = (ListingVariantInfo) obj;
        if (!Intrinsics.e(listingVariantInfo.getDisplay_style(), ListingVariantDisplayStyle.LISTING_VARIANT_DISPLAY_STYLE_INVALID.INSTANCE)) {
            ListingVariantDisplayStyle.ADAPTER.encodeWithTag(protoWriter, 1, listingVariantInfo.getDisplay_style());
        }
        ListingVariantOption.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, listingVariantInfo.getOptions());
        protoWriter.writeBytes(listingVariantInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ListingVariantInfo listingVariantInfo = (ListingVariantInfo) obj;
        int iE = listingVariantInfo.unknownFields().e();
        if (!Intrinsics.e(listingVariantInfo.getDisplay_style(), ListingVariantDisplayStyle.LISTING_VARIANT_DISPLAY_STYLE_INVALID.INSTANCE)) {
            iE += ListingVariantDisplayStyle.ADAPTER.encodedSizeWithTag(1, listingVariantInfo.getDisplay_style());
        }
        return ListingVariantOption.ADAPTER.asRepeated().encodedSizeWithTag(2, listingVariantInfo.getOptions()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ListingVariantInfo listingVariantInfo = (ListingVariantInfo) obj;
        return ListingVariantInfo.a(listingVariantInfo, Internal.m256redactElements(listingVariantInfo.getOptions(), ListingVariantOption.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ListingVariantInfo listingVariantInfo = (ListingVariantInfo) obj;
        reverseProtoWriter.writeBytes(listingVariantInfo.unknownFields());
        ListingVariantOption.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, listingVariantInfo.getOptions());
        if (Intrinsics.e(listingVariantInfo.getDisplay_style(), ListingVariantDisplayStyle.LISTING_VARIANT_DISPLAY_STYLE_INVALID.INSTANCE)) {
            return;
        }
        ListingVariantDisplayStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 1, listingVariantInfo.getDisplay_style());
    }
}
