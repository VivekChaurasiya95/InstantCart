package com.swiggy.platform.shared.marketplace.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        MarketPlaceId marketPlaceIdDecode = MarketPlaceId.MARKET_PLACE_ID_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MarketPlace(marketPlaceIdDecode, arrayList, arrayList2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    marketPlaceIdDecode = MarketPlaceId.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                try {
                    Category.ADAPTER.tryDecode(protoReader, arrayList);
                } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                }
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    BusinessLine.ADAPTER.tryDecode(protoReader, arrayList2);
                } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MarketPlace marketPlace = (MarketPlace) obj;
        if (!Intrinsics.e(marketPlace.getId(), MarketPlaceId.MARKET_PLACE_ID_INVALID.INSTANCE)) {
            MarketPlaceId.ADAPTER.encodeWithTag(protoWriter, 1, marketPlace.getId());
        }
        Category.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, marketPlace.getCategories());
        BusinessLine.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, marketPlace.getBusiness_lines());
        protoWriter.writeBytes(marketPlace.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MarketPlace marketPlace = (MarketPlace) obj;
        int iE = marketPlace.unknownFields().e();
        if (!Intrinsics.e(marketPlace.getId(), MarketPlaceId.MARKET_PLACE_ID_INVALID.INSTANCE)) {
            iE += MarketPlaceId.ADAPTER.encodedSizeWithTag(1, marketPlace.getId());
        }
        return BusinessLine.ADAPTER.asRepeated().encodedSizeWithTag(3, marketPlace.getBusiness_lines()) + Category.ADAPTER.asRepeated().encodedSizeWithTag(2, marketPlace.getCategories()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return MarketPlace.a((MarketPlace) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MarketPlace marketPlace = (MarketPlace) obj;
        reverseProtoWriter.writeBytes(marketPlace.unknownFields());
        BusinessLine.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, marketPlace.getBusiness_lines());
        Category.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, marketPlace.getCategories());
        if (Intrinsics.e(marketPlace.getId(), MarketPlaceId.MARKET_PLACE_ID_INVALID.INSTANCE)) {
            return;
        }
        MarketPlaceId.ADAPTER.encodeWithTag(reverseProtoWriter, 1, marketPlace.getId());
    }
}
