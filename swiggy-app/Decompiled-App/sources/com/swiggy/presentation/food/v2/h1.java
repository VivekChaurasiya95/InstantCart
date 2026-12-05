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
public final class h1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CompactMenuHeader.ViewType.VIEW_TYPE_INVALID view_type_invalid = CompactMenuHeader.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Restaurant restaurantDecode = null;
        OfferInfoWithStyle offerInfoWithStyleDecode = null;
        ChinHeader chinHeaderDecode = null;
        ChinHeader chinHeaderDecode2 = null;
        Comms commsDecode = null;
        CompactMenuHeader.ViewType viewTypeDecode = view_type_invalid;
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CompactMenuHeader(strDecode2, restaurantDecode, offerInfoWithStyleDecode, chinHeaderDecode, strDecode, chinHeaderDecode2, viewTypeDecode, commsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    restaurantDecode = Restaurant.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    offerInfoWithStyleDecode = OfferInfoWithStyle.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    chinHeaderDecode = ChinHeader.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    chinHeaderDecode2 = ChinHeader.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    try {
                        viewTypeDecode = CompactMenuHeader.ViewType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 8:
                    commsDecode = Comms.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CompactMenuHeader compactMenuHeader = (CompactMenuHeader) obj;
        if (!Intrinsics.e(compactMenuHeader.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, compactMenuHeader.getId());
        }
        if (compactMenuHeader.getInfo() != null) {
            Restaurant.ADAPTER.encodeWithTag(protoWriter, 2, compactMenuHeader.getInfo());
        }
        if (compactMenuHeader.getOffers() != null) {
            OfferInfoWithStyle.ADAPTER.encodeWithTag(protoWriter, 3, compactMenuHeader.getOffers());
        }
        if (compactMenuHeader.getChin_header() != null) {
            ChinHeader.ADAPTER.encodeWithTag(protoWriter, 4, compactMenuHeader.getChin_header());
        }
        if (!Intrinsics.e(compactMenuHeader.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, compactMenuHeader.getBackground_color());
        }
        if (compactMenuHeader.getChin_header_secondary() != null) {
            ChinHeader.ADAPTER.encodeWithTag(protoWriter, 6, compactMenuHeader.getChin_header_secondary());
        }
        if (!Intrinsics.e(compactMenuHeader.getView_type(), CompactMenuHeader.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            CompactMenuHeader.ViewType.ADAPTER.encodeWithTag(protoWriter, 7, compactMenuHeader.getView_type());
        }
        if (compactMenuHeader.getComms() != null) {
            Comms.ADAPTER.encodeWithTag(protoWriter, 8, compactMenuHeader.getComms());
        }
        protoWriter.writeBytes(compactMenuHeader.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CompactMenuHeader compactMenuHeader = (CompactMenuHeader) obj;
        int iE = compactMenuHeader.unknownFields().e();
        if (!Intrinsics.e(compactMenuHeader.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, compactMenuHeader.getId());
        }
        if (compactMenuHeader.getInfo() != null) {
            iE += Restaurant.ADAPTER.encodedSizeWithTag(2, compactMenuHeader.getInfo());
        }
        if (compactMenuHeader.getOffers() != null) {
            iE += OfferInfoWithStyle.ADAPTER.encodedSizeWithTag(3, compactMenuHeader.getOffers());
        }
        if (compactMenuHeader.getChin_header() != null) {
            iE += ChinHeader.ADAPTER.encodedSizeWithTag(4, compactMenuHeader.getChin_header());
        }
        if (!Intrinsics.e(compactMenuHeader.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, compactMenuHeader.getBackground_color());
        }
        if (compactMenuHeader.getChin_header_secondary() != null) {
            iE += ChinHeader.ADAPTER.encodedSizeWithTag(6, compactMenuHeader.getChin_header_secondary());
        }
        if (!Intrinsics.e(compactMenuHeader.getView_type(), CompactMenuHeader.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            iE += CompactMenuHeader.ViewType.ADAPTER.encodedSizeWithTag(7, compactMenuHeader.getView_type());
        }
        return compactMenuHeader.getComms() != null ? Comms.ADAPTER.encodedSizeWithTag(8, compactMenuHeader.getComms()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CompactMenuHeader compactMenuHeader = (CompactMenuHeader) obj;
        Restaurant info = compactMenuHeader.getInfo();
        Restaurant restaurantRedact = info != null ? Restaurant.ADAPTER.redact(info) : null;
        OfferInfoWithStyle offers = compactMenuHeader.getOffers();
        OfferInfoWithStyle offerInfoWithStyleRedact = offers != null ? OfferInfoWithStyle.ADAPTER.redact(offers) : null;
        ChinHeader chin_header = compactMenuHeader.getChin_header();
        ChinHeader chinHeaderRedact = chin_header != null ? ChinHeader.ADAPTER.redact(chin_header) : null;
        ChinHeader chin_header_secondary = compactMenuHeader.getChin_header_secondary();
        ChinHeader chinHeaderRedact2 = chin_header_secondary != null ? ChinHeader.ADAPTER.redact(chin_header_secondary) : null;
        Comms comms = compactMenuHeader.getComms();
        return CompactMenuHeader.a(compactMenuHeader, restaurantRedact, offerInfoWithStyleRedact, chinHeaderRedact, chinHeaderRedact2, comms != null ? Comms.ADAPTER.redact(comms) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CompactMenuHeader compactMenuHeader = (CompactMenuHeader) obj;
        reverseProtoWriter.writeBytes(compactMenuHeader.unknownFields());
        if (compactMenuHeader.getComms() != null) {
            Comms.ADAPTER.encodeWithTag(reverseProtoWriter, 8, compactMenuHeader.getComms());
        }
        if (!Intrinsics.e(compactMenuHeader.getView_type(), CompactMenuHeader.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            CompactMenuHeader.ViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 7, compactMenuHeader.getView_type());
        }
        if (compactMenuHeader.getChin_header_secondary() != null) {
            ChinHeader.ADAPTER.encodeWithTag(reverseProtoWriter, 6, compactMenuHeader.getChin_header_secondary());
        }
        if (!Intrinsics.e(compactMenuHeader.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, compactMenuHeader.getBackground_color());
        }
        if (compactMenuHeader.getChin_header() != null) {
            ChinHeader.ADAPTER.encodeWithTag(reverseProtoWriter, 4, compactMenuHeader.getChin_header());
        }
        if (compactMenuHeader.getOffers() != null) {
            OfferInfoWithStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, compactMenuHeader.getOffers());
        }
        if (compactMenuHeader.getInfo() != null) {
            Restaurant.ADAPTER.encodeWithTag(reverseProtoWriter, 2, compactMenuHeader.getInfo());
        }
        if (Intrinsics.e(compactMenuHeader.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, compactMenuHeader.getId());
    }
}
