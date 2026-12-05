package com.swiggy.locationplatform.centraladdressservice.v1;

import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.locationplatform.shared.v1.Location;
import com.swiggy.platform.shared.iso.v1.InSubdivision;
import com.swiggy.platform.shared.marketplace.v1.BusinessLine;
import com.swiggy.platform.shared.marketplace.v1.MarketPlaceId;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0068. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        BusinessLine businessLine;
        InSubdivision inSubdivision;
        String str;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        MarketPlaceId marketPlaceIdDecode = MarketPlaceId.MARKET_PLACE_ID_INVALID.INSTANCE;
        BusinessLine.BUSINESS_LINE_INVALID business_line_invalid = BusinessLine.BUSINESS_LINE_INVALID.INSTANCE;
        ArrayList arrayList3 = new ArrayList();
        InSubdivision.IN_SUBDIVISION_INVALID in_subdivision_invalid = InSubdivision.IN_SUBDIVISION_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        String strDecode10 = strDecode9;
        String strDecode11 = strDecode10;
        String strDecode12 = strDecode11;
        String strDecode13 = strDecode12;
        String strDecode14 = strDecode13;
        String strDecode15 = strDecode14;
        String strDecode16 = strDecode15;
        String strDecode17 = strDecode16;
        String strDecode18 = strDecode17;
        String strDecode19 = strDecode18;
        String strDecode20 = strDecode19;
        Location locationDecode = null;
        AddressMeta addressMetaDecode = null;
        CompatibilityFields compatibilityFieldsDecode = null;
        EntityMeta entityMetaDecode = null;
        UserIntent userIntentDecode = null;
        AccountDetails accountDetailsDecode = null;
        AddressMedia addressMediaDecode = null;
        TowerInfo towerInfoDecode = null;
        long jLongValue = 0;
        long jLongValue2 = 0;
        InSubdivision inSubdivisionDecode = in_subdivision_invalid;
        String strDecode21 = strDecode20;
        String strDecode22 = strDecode21;
        String strDecode23 = strDecode22;
        BusinessLine businessLineDecode = business_line_invalid;
        while (true) {
            MarketPlaceId marketPlaceId = marketPlaceIdDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Address(strDecode21, strDecode22, strDecode23, strDecode, strDecode2, strDecode3, strDecode4, strDecode5, strDecode6, strDecode7, strDecode8, strDecode9, strDecode10, locationDecode, arrayList, strDecode11, arrayList2, strDecode12, jLongValue, jLongValue2, strDecode13, marketPlaceId, businessLineDecode, strDecode14, strDecode15, arrayList3, addressMetaDecode, compatibilityFieldsDecode, strDecode16, entityMetaDecode, strDecode17, strDecode18, userIntentDecode, accountDetailsDecode, inSubdivisionDecode, addressMediaDecode, strDecode19, strDecode20, towerInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode21 = ProtoAdapter.STRING.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 2:
                    strDecode22 = ProtoAdapter.STRING.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 3:
                    strDecode23 = ProtoAdapter.STRING.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 6:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 7:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 8:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 9:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 10:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 11:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 12:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 13:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 14:
                    locationDecode = Location.ADAPTER.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 15:
                    businessLine = businessLineDecode;
                    inSubdivision = inSubdivisionDecode;
                    str = strDecode21;
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    marketPlaceIdDecode = marketPlaceId;
                    businessLineDecode = businessLine;
                    strDecode21 = str;
                    inSubdivisionDecode = inSubdivision;
                    break;
                case 16:
                    strDecode11 = ProtoAdapter.STRING.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 17:
                    businessLine = businessLineDecode;
                    inSubdivision = inSubdivisionDecode;
                    str = strDecode21;
                    arrayList2.add(ProtoAdapter.STRING.decode(protoReader));
                    marketPlaceIdDecode = marketPlaceId;
                    businessLineDecode = businessLine;
                    strDecode21 = str;
                    inSubdivisionDecode = inSubdivision;
                    break;
                case 18:
                    strDecode12 = ProtoAdapter.STRING.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    inSubdivision = inSubdivisionDecode;
                    str = strDecode21;
                    marketPlaceIdDecode = marketPlaceId;
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    strDecode21 = str;
                    inSubdivisionDecode = inSubdivision;
                    break;
                case 20:
                    inSubdivision = inSubdivisionDecode;
                    str = strDecode21;
                    marketPlaceIdDecode = marketPlaceId;
                    jLongValue2 = ProtoAdapter.INT64.decode(protoReader).longValue();
                    strDecode21 = str;
                    inSubdivisionDecode = inSubdivision;
                    break;
                case 21:
                    strDecode13 = ProtoAdapter.STRING.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 22:
                    businessLine = businessLineDecode;
                    inSubdivision = inSubdivisionDecode;
                    str = strDecode21;
                    try {
                        marketPlaceIdDecode = MarketPlaceId.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        marketPlaceIdDecode = marketPlaceId;
                    }
                    businessLineDecode = businessLine;
                    strDecode21 = str;
                    inSubdivisionDecode = inSubdivision;
                    break;
                case 23:
                    businessLine = businessLineDecode;
                    inSubdivision = inSubdivisionDecode;
                    str = strDecode21;
                    try {
                        businessLineDecode = BusinessLine.ADAPTER.decode(protoReader);
                        strDecode21 = str;
                        inSubdivisionDecode = inSubdivision;
                        marketPlaceIdDecode = marketPlaceId;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        marketPlaceIdDecode = marketPlaceId;
                        businessLineDecode = businessLine;
                        strDecode21 = str;
                        inSubdivisionDecode = inSubdivision;
                    }
                    break;
                case 24:
                    strDecode14 = ProtoAdapter.STRING.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 25:
                    strDecode15 = ProtoAdapter.STRING.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 26:
                    businessLine = businessLineDecode;
                    inSubdivision = inSubdivisionDecode;
                    str = strDecode21;
                    try {
                        AddressCategory.ADAPTER.tryDecode(protoReader, arrayList3);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                    }
                    marketPlaceIdDecode = marketPlaceId;
                    businessLineDecode = businessLine;
                    strDecode21 = str;
                    inSubdivisionDecode = inSubdivision;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    addressMetaDecode = AddressMeta.ADAPTER.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 28:
                    compatibilityFieldsDecode = CompatibilityFields.ADAPTER.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 29:
                    strDecode16 = ProtoAdapter.STRING.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 30:
                    entityMetaDecode = EntityMeta.ADAPTER.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 31:
                    strDecode17 = ProtoAdapter.STRING.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 32:
                    strDecode18 = ProtoAdapter.STRING.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 33:
                    userIntentDecode = UserIntent.ADAPTER.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 34:
                    accountDetailsDecode = AccountDetails.ADAPTER.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    try {
                        inSubdivisionDecode = InSubdivision.ADAPTER.decode(protoReader);
                        marketPlaceIdDecode = marketPlaceId;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e5) {
                        businessLine = businessLineDecode;
                        inSubdivision = inSubdivisionDecode;
                        str = strDecode21;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e5.value));
                        marketPlaceIdDecode = marketPlaceId;
                        businessLineDecode = businessLine;
                        strDecode21 = str;
                        inSubdivisionDecode = inSubdivision;
                    }
                    break;
                case 36:
                    addressMediaDecode = AddressMedia.ADAPTER.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 37:
                    strDecode19 = ProtoAdapter.STRING.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 38:
                    strDecode20 = ProtoAdapter.STRING.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                case 39:
                    towerInfoDecode = TowerInfo.ADAPTER.decode(protoReader);
                    marketPlaceIdDecode = marketPlaceId;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    businessLine = businessLineDecode;
                    inSubdivision = inSubdivisionDecode;
                    str = strDecode21;
                    marketPlaceIdDecode = marketPlaceId;
                    businessLineDecode = businessLine;
                    strDecode21 = str;
                    inSubdivisionDecode = inSubdivision;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Address address = (Address) obj;
        if (!Intrinsics.e(address.getFormatted_address(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, address.getFormatted_address());
        }
        if (!Intrinsics.e(address.getAddress_line(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, address.getAddress_line());
        }
        if (!Intrinsics.e(address.getSubpremise(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, address.getSubpremise());
        }
        if (!Intrinsics.e(address.getPremise(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, address.getPremise());
        }
        if (!Intrinsics.e(address.getStreet(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, address.getStreet());
        }
        if (!Intrinsics.e(address.getSublocality(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, address.getSublocality());
        }
        if (!Intrinsics.e(address.getLocality(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, address.getLocality());
        }
        if (!Intrinsics.e(address.getLandmark(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, address.getLandmark());
        }
        if (!Intrinsics.e(address.getCity(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, address.getCity());
        }
        if (!Intrinsics.e(address.getDistrict(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, address.getDistrict());
        }
        if (!Intrinsics.e(address.getState(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, address.getState());
        }
        if (!Intrinsics.e(address.getPostal_code(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, address.getPostal_code());
        }
        if (!Intrinsics.e(address.getCountry(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, address.getCountry());
        }
        if (address.getLocation() != null) {
            Location.ADAPTER.encodeWithTag(protoWriter, 14, address.getLocation());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 15, address.getType());
        if (!Intrinsics.e(address.getCategory(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 16, address.getCategory());
        }
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 17, address.getTags());
        if (!Intrinsics.e(address.getInstructions(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 18, address.getInstructions());
        }
        if (address.getPhone_number() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 19, Long.valueOf(address.getPhone_number()));
        }
        if (address.getAlternative_number() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 20, Long.valueOf(address.getAlternative_number()));
        }
        if (!Intrinsics.e(address.getContact_name(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 21, address.getContact_name());
        }
        if (!Intrinsics.e(address.getMarket_place_id(), MarketPlaceId.MARKET_PLACE_ID_INVALID.INSTANCE)) {
            MarketPlaceId.ADAPTER.encodeWithTag(protoWriter, 22, address.getMarket_place_id());
        }
        if (!Intrinsics.e(address.getMarketplace_business_line(), BusinessLine.BUSINESS_LINE_INVALID.INSTANCE)) {
            BusinessLine.ADAPTER.encodeWithTag(protoWriter, 23, address.getMarketplace_business_line());
        }
        if (!Intrinsics.e(address.getPhone(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 24, address.getPhone());
        }
        if (!Intrinsics.e(address.getAlternate_phone(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 25, address.getAlternate_phone());
        }
        AddressCategory.ADAPTER.asPacked().encodeWithTag(protoWriter, 26, address.getAddress_category());
        if (address.getMeta() != null) {
            AddressMeta.ADAPTER.encodeWithTag(protoWriter, 27, address.getMeta());
        }
        if (address.getCompatibility_fields() != null) {
            CompatibilityFields.ADAPTER.encodeWithTag(protoWriter, 28, address.getCompatibility_fields());
        }
        if (!Intrinsics.e(address.getAddress_line_2(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 29, address.getAddress_line_2());
        }
        if (address.getEntity_meta() != null) {
            EntityMeta.ADAPTER.encodeWithTag(protoWriter, 30, address.getEntity_meta());
        }
        if (!Intrinsics.e(address.getRg_edited_address(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 31, address.getRg_edited_address());
        }
        if (!Intrinsics.e(address.getVoice_directions_s3_uri(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 32, address.getVoice_directions_s3_uri());
        }
        if (address.getUser_intent() != null) {
            UserIntent.ADAPTER.encodeWithTag(protoWriter, 33, address.getUser_intent());
        }
        if (address.getAccount_details() != null) {
            AccountDetails.ADAPTER.encodeWithTag(protoWriter, 34, address.getAccount_details());
        }
        if (!Intrinsics.e(address.getState_code(), InSubdivision.IN_SUBDIVISION_INVALID.INSTANCE)) {
            InSubdivision.ADAPTER.encodeWithTag(protoWriter, 35, address.getState_code());
        }
        if (address.getAddress_media() != null) {
            AddressMedia.ADAPTER.encodeWithTag(protoWriter, 36, address.getAddress_media());
        }
        if (!Intrinsics.e(address.getGeo_hash(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 37, address.getGeo_hash());
        }
        if (!Intrinsics.e(address.getFloor(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 38, address.getFloor());
        }
        if (address.getTower_info() != null) {
            TowerInfo.ADAPTER.encodeWithTag(protoWriter, 39, address.getTower_info());
        }
        protoWriter.writeBytes(address.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Address address = (Address) obj;
        int iE = address.unknownFields().e();
        if (!Intrinsics.e(address.getFormatted_address(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, address.getFormatted_address());
        }
        if (!Intrinsics.e(address.getAddress_line(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, address.getAddress_line());
        }
        if (!Intrinsics.e(address.getSubpremise(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, address.getSubpremise());
        }
        if (!Intrinsics.e(address.getPremise(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, address.getPremise());
        }
        if (!Intrinsics.e(address.getStreet(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, address.getStreet());
        }
        if (!Intrinsics.e(address.getSublocality(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, address.getSublocality());
        }
        if (!Intrinsics.e(address.getLocality(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, address.getLocality());
        }
        if (!Intrinsics.e(address.getLandmark(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, address.getLandmark());
        }
        if (!Intrinsics.e(address.getCity(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, address.getCity());
        }
        if (!Intrinsics.e(address.getDistrict(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, address.getDistrict());
        }
        if (!Intrinsics.e(address.getState(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, address.getState());
        }
        if (!Intrinsics.e(address.getPostal_code(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(12, address.getPostal_code());
        }
        if (!Intrinsics.e(address.getCountry(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(13, address.getCountry());
        }
        if (address.getLocation() != null) {
            iE += Location.ADAPTER.encodedSizeWithTag(14, address.getLocation());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(15, address.getType()) + iE;
        if (!Intrinsics.e(address.getCategory(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(16, address.getCategory());
        }
        int iEncodedSizeWithTag2 = protoAdapter.asRepeated().encodedSizeWithTag(17, address.getTags()) + iEncodedSizeWithTag;
        if (!Intrinsics.e(address.getInstructions(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(18, address.getInstructions());
        }
        if (address.getPhone_number() != 0) {
            iEncodedSizeWithTag2 += ProtoAdapter.INT64.encodedSizeWithTag(19, Long.valueOf(address.getPhone_number()));
        }
        if (address.getAlternative_number() != 0) {
            iEncodedSizeWithTag2 += ProtoAdapter.INT64.encodedSizeWithTag(20, Long.valueOf(address.getAlternative_number()));
        }
        if (!Intrinsics.e(address.getContact_name(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(21, address.getContact_name());
        }
        if (!Intrinsics.e(address.getMarket_place_id(), MarketPlaceId.MARKET_PLACE_ID_INVALID.INSTANCE)) {
            iEncodedSizeWithTag2 += MarketPlaceId.ADAPTER.encodedSizeWithTag(22, address.getMarket_place_id());
        }
        if (!Intrinsics.e(address.getMarketplace_business_line(), BusinessLine.BUSINESS_LINE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag2 += BusinessLine.ADAPTER.encodedSizeWithTag(23, address.getMarketplace_business_line());
        }
        if (!Intrinsics.e(address.getPhone(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(24, address.getPhone());
        }
        if (!Intrinsics.e(address.getAlternate_phone(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(25, address.getAlternate_phone());
        }
        int iEncodedSizeWithTag3 = AddressCategory.ADAPTER.asPacked().encodedSizeWithTag(26, address.getAddress_category()) + iEncodedSizeWithTag2;
        if (address.getMeta() != null) {
            iEncodedSizeWithTag3 += AddressMeta.ADAPTER.encodedSizeWithTag(27, address.getMeta());
        }
        if (address.getCompatibility_fields() != null) {
            iEncodedSizeWithTag3 += CompatibilityFields.ADAPTER.encodedSizeWithTag(28, address.getCompatibility_fields());
        }
        if (!Intrinsics.e(address.getAddress_line_2(), "")) {
            iEncodedSizeWithTag3 += protoAdapter.encodedSizeWithTag(29, address.getAddress_line_2());
        }
        if (address.getEntity_meta() != null) {
            iEncodedSizeWithTag3 += EntityMeta.ADAPTER.encodedSizeWithTag(30, address.getEntity_meta());
        }
        if (!Intrinsics.e(address.getRg_edited_address(), "")) {
            iEncodedSizeWithTag3 += protoAdapter.encodedSizeWithTag(31, address.getRg_edited_address());
        }
        if (!Intrinsics.e(address.getVoice_directions_s3_uri(), "")) {
            iEncodedSizeWithTag3 += protoAdapter.encodedSizeWithTag(32, address.getVoice_directions_s3_uri());
        }
        if (address.getUser_intent() != null) {
            iEncodedSizeWithTag3 += UserIntent.ADAPTER.encodedSizeWithTag(33, address.getUser_intent());
        }
        if (address.getAccount_details() != null) {
            iEncodedSizeWithTag3 += AccountDetails.ADAPTER.encodedSizeWithTag(34, address.getAccount_details());
        }
        if (!Intrinsics.e(address.getState_code(), InSubdivision.IN_SUBDIVISION_INVALID.INSTANCE)) {
            iEncodedSizeWithTag3 += InSubdivision.ADAPTER.encodedSizeWithTag(35, address.getState_code());
        }
        if (address.getAddress_media() != null) {
            iEncodedSizeWithTag3 += AddressMedia.ADAPTER.encodedSizeWithTag(36, address.getAddress_media());
        }
        if (!Intrinsics.e(address.getGeo_hash(), "")) {
            iEncodedSizeWithTag3 += protoAdapter.encodedSizeWithTag(37, address.getGeo_hash());
        }
        if (!Intrinsics.e(address.getFloor(), "")) {
            iEncodedSizeWithTag3 += protoAdapter.encodedSizeWithTag(38, address.getFloor());
        }
        return address.getTower_info() != null ? TowerInfo.ADAPTER.encodedSizeWithTag(39, address.getTower_info()) + iEncodedSizeWithTag3 : iEncodedSizeWithTag3;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Address address = (Address) obj;
        Location location = address.getLocation();
        Location locationRedact = location != null ? Location.ADAPTER.redact(location) : null;
        AddressMeta meta = address.getMeta();
        AddressMeta addressMetaRedact = meta != null ? AddressMeta.ADAPTER.redact(meta) : null;
        CompatibilityFields compatibility_fields = address.getCompatibility_fields();
        CompatibilityFields compatibilityFieldsRedact = compatibility_fields != null ? CompatibilityFields.ADAPTER.redact(compatibility_fields) : null;
        EntityMeta entity_meta = address.getEntity_meta();
        EntityMeta entityMetaRedact = entity_meta != null ? EntityMeta.ADAPTER.redact(entity_meta) : null;
        UserIntent user_intent = address.getUser_intent();
        UserIntent userIntentRedact = user_intent != null ? UserIntent.ADAPTER.redact(user_intent) : null;
        AccountDetails account_details = address.getAccount_details();
        AccountDetails accountDetailsRedact = account_details != null ? AccountDetails.ADAPTER.redact(account_details) : null;
        AddressMedia address_media = address.getAddress_media();
        AddressMedia addressMediaRedact = address_media != null ? AddressMedia.ADAPTER.redact(address_media) : null;
        TowerInfo tower_info = address.getTower_info();
        return Address.a(address, locationRedact, addressMetaRedact, compatibilityFieldsRedact, entityMetaRedact, userIntentRedact, accountDetailsRedact, addressMediaRedact, tower_info != null ? TowerInfo.ADAPTER.redact(tower_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Address address = (Address) obj;
        reverseProtoWriter.writeBytes(address.unknownFields());
        if (address.getTower_info() != null) {
            TowerInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 39, address.getTower_info());
        }
        if (!Intrinsics.e(address.getFloor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 38, address.getFloor());
        }
        if (!Intrinsics.e(address.getGeo_hash(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 37, address.getGeo_hash());
        }
        if (address.getAddress_media() != null) {
            AddressMedia.ADAPTER.encodeWithTag(reverseProtoWriter, 36, address.getAddress_media());
        }
        if (!Intrinsics.e(address.getState_code(), InSubdivision.IN_SUBDIVISION_INVALID.INSTANCE)) {
            InSubdivision.ADAPTER.encodeWithTag(reverseProtoWriter, 35, address.getState_code());
        }
        if (address.getAccount_details() != null) {
            AccountDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 34, address.getAccount_details());
        }
        if (address.getUser_intent() != null) {
            UserIntent.ADAPTER.encodeWithTag(reverseProtoWriter, 33, address.getUser_intent());
        }
        if (!Intrinsics.e(address.getVoice_directions_s3_uri(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 32, address.getVoice_directions_s3_uri());
        }
        if (!Intrinsics.e(address.getRg_edited_address(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 31, address.getRg_edited_address());
        }
        if (address.getEntity_meta() != null) {
            EntityMeta.ADAPTER.encodeWithTag(reverseProtoWriter, 30, address.getEntity_meta());
        }
        if (!Intrinsics.e(address.getAddress_line_2(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 29, address.getAddress_line_2());
        }
        if (address.getCompatibility_fields() != null) {
            CompatibilityFields.ADAPTER.encodeWithTag(reverseProtoWriter, 28, address.getCompatibility_fields());
        }
        if (address.getMeta() != null) {
            AddressMeta.ADAPTER.encodeWithTag(reverseProtoWriter, 27, address.getMeta());
        }
        AddressCategory.ADAPTER.asPacked().encodeWithTag(reverseProtoWriter, 26, address.getAddress_category());
        if (!Intrinsics.e(address.getAlternate_phone(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 25, address.getAlternate_phone());
        }
        if (!Intrinsics.e(address.getPhone(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 24, address.getPhone());
        }
        if (!Intrinsics.e(address.getMarketplace_business_line(), BusinessLine.BUSINESS_LINE_INVALID.INSTANCE)) {
            BusinessLine.ADAPTER.encodeWithTag(reverseProtoWriter, 23, address.getMarketplace_business_line());
        }
        if (!Intrinsics.e(address.getMarket_place_id(), MarketPlaceId.MARKET_PLACE_ID_INVALID.INSTANCE)) {
            MarketPlaceId.ADAPTER.encodeWithTag(reverseProtoWriter, 22, address.getMarket_place_id());
        }
        if (!Intrinsics.e(address.getContact_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 21, address.getContact_name());
        }
        if (address.getAlternative_number() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 20, Long.valueOf(address.getAlternative_number()));
        }
        if (address.getPhone_number() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 19, Long.valueOf(address.getPhone_number()));
        }
        if (!Intrinsics.e(address.getInstructions(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 18, address.getInstructions());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 17, address.getTags());
        if (!Intrinsics.e(address.getCategory(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 16, address.getCategory());
        }
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 15, address.getType());
        if (address.getLocation() != null) {
            Location.ADAPTER.encodeWithTag(reverseProtoWriter, 14, address.getLocation());
        }
        if (!Intrinsics.e(address.getCountry(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 13, address.getCountry());
        }
        if (!Intrinsics.e(address.getPostal_code(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 12, address.getPostal_code());
        }
        if (!Intrinsics.e(address.getState(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 11, address.getState());
        }
        if (!Intrinsics.e(address.getDistrict(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 10, address.getDistrict());
        }
        if (!Intrinsics.e(address.getCity(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 9, address.getCity());
        }
        if (!Intrinsics.e(address.getLandmark(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 8, address.getLandmark());
        }
        if (!Intrinsics.e(address.getLocality(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 7, address.getLocality());
        }
        if (!Intrinsics.e(address.getSublocality(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 6, address.getSublocality());
        }
        if (!Intrinsics.e(address.getStreet(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 5, address.getStreet());
        }
        if (!Intrinsics.e(address.getPremise(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, address.getPremise());
        }
        if (!Intrinsics.e(address.getSubpremise(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, address.getSubpremise());
        }
        if (!Intrinsics.e(address.getAddress_line(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, address.getAddress_line());
        }
        if (Intrinsics.e(address.getFormatted_address(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, address.getFormatted_address());
    }
}
