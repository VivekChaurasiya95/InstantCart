package com.swiggy.rng.growth.offersfoodbusiness.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        HeaderTypeV2 headerTypeV2Decode = HeaderTypeV2.HEADER_TYPE_V2_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        LogoCtx logoCtxDecode = null;
        String strDecode = "";
        LogoCtx logoCtxDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OfferComm(logoCtxDecode2, logoCtxDecode, strDecode, headerTypeV2Decode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                logoCtxDecode2 = LogoCtx.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                logoCtxDecode = LogoCtx.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    headerTypeV2Decode = HeaderTypeV2.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OfferComm offerComm = (OfferComm) obj;
        if (offerComm.getPrefix_logo() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 1, offerComm.getPrefix_logo());
        }
        if (offerComm.getSuffix_logo() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 2, offerComm.getSuffix_logo());
        }
        if (!Intrinsics.e(offerComm.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, offerComm.getDescription());
        }
        if (!Intrinsics.e(offerComm.getHeader_type_v2(), HeaderTypeV2.HEADER_TYPE_V2_INVALID.INSTANCE)) {
            HeaderTypeV2.ADAPTER.encodeWithTag(protoWriter, 4, offerComm.getHeader_type_v2());
        }
        protoWriter.writeBytes(offerComm.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferComm offerComm = (OfferComm) obj;
        int iE = offerComm.unknownFields().e();
        if (offerComm.getPrefix_logo() != null) {
            iE += LogoCtx.ADAPTER.encodedSizeWithTag(1, offerComm.getPrefix_logo());
        }
        if (offerComm.getSuffix_logo() != null) {
            iE += LogoCtx.ADAPTER.encodedSizeWithTag(2, offerComm.getSuffix_logo());
        }
        if (!Intrinsics.e(offerComm.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, offerComm.getDescription());
        }
        return !Intrinsics.e(offerComm.getHeader_type_v2(), HeaderTypeV2.HEADER_TYPE_V2_INVALID.INSTANCE) ? HeaderTypeV2.ADAPTER.encodedSizeWithTag(4, offerComm.getHeader_type_v2()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OfferComm offerComm = (OfferComm) obj;
        LogoCtx prefix_logo = offerComm.getPrefix_logo();
        LogoCtx logoCtxRedact = prefix_logo != null ? LogoCtx.ADAPTER.redact(prefix_logo) : null;
        LogoCtx suffix_logo = offerComm.getSuffix_logo();
        return OfferComm.a(offerComm, logoCtxRedact, suffix_logo != null ? LogoCtx.ADAPTER.redact(suffix_logo) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferComm offerComm = (OfferComm) obj;
        reverseProtoWriter.writeBytes(offerComm.unknownFields());
        if (!Intrinsics.e(offerComm.getHeader_type_v2(), HeaderTypeV2.HEADER_TYPE_V2_INVALID.INSTANCE)) {
            HeaderTypeV2.ADAPTER.encodeWithTag(reverseProtoWriter, 4, offerComm.getHeader_type_v2());
        }
        if (!Intrinsics.e(offerComm.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, offerComm.getDescription());
        }
        if (offerComm.getSuffix_logo() != null) {
            LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 2, offerComm.getSuffix_logo());
        }
        if (offerComm.getPrefix_logo() != null) {
            LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 1, offerComm.getPrefix_logo());
        }
    }
}
