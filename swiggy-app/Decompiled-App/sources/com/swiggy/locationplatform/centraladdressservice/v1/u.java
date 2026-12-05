package com.swiggy.locationplatform.centraladdressservice.v1;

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
public final class u extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x002c. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        String strDecode;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String str = "";
        Address addressDecode = null;
        SuggestedAddress suggestedAddressDecode = null;
        AddressIntelligence addressIntelligenceDecode = null;
        EntityCtx entityCtxDecode = null;
        AddressDefaulting addressDefaultingDecode = null;
        CustomerEnrichmentBlock customerEnrichmentBlockDecode = null;
        GeoTags geoTagsDecode = null;
        long jLongValue = 0;
        long jLongValue2 = 0;
        String strDecode2 = str;
        String strDecode3 = strDecode2;
        int iIntValue = 0;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str2 = strDecode4;
            if (iNextTag == -1) {
                return new EnrichedAddress(str, iIntValue, addressDecode, suggestedAddressDecode, addressIntelligenceDecode, jLongValue, jLongValue2, str2, strDecode2, entityCtxDecode, addressDefaultingDecode, customerEnrichmentBlockDecode, geoTagsDecode, arrayList, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    strDecode4 = str2;
                    break;
                case 2:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 3:
                    addressDecode = Address.ADAPTER.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 4:
                    suggestedAddressDecode = SuggestedAddress.ADAPTER.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 5:
                    addressIntelligenceDecode = AddressIntelligence.ADAPTER.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 6:
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 7:
                    jLongValue2 = ProtoAdapter.INT64.decode(protoReader).longValue();
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 8:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    break;
                case 9:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 10:
                    entityCtxDecode = EntityCtx.ADAPTER.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 11:
                    addressDefaultingDecode = AddressDefaulting.ADAPTER.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 12:
                    customerEnrichmentBlockDecode = CustomerEnrichmentBlock.ADAPTER.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 13:
                    geoTagsDecode = GeoTags.ADAPTER.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 14:
                    arrayList.add(POIInfo.ADAPTER.decode(protoReader));
                    strDecode = str;
                    strDecode4 = str2;
                    break;
                case 15:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode = str;
                    strDecode4 = str2;
                    break;
            }
            str = strDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EnrichedAddress enrichedAddress = (EnrichedAddress) obj;
        if (!Intrinsics.e(enrichedAddress.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, enrichedAddress.getId());
        }
        if (enrichedAddress.getVersion() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(enrichedAddress.getVersion()));
        }
        if (enrichedAddress.getActual_address() != null) {
            Address.ADAPTER.encodeWithTag(protoWriter, 3, enrichedAddress.getActual_address());
        }
        if (enrichedAddress.getSuggested_address() != null) {
            SuggestedAddress.ADAPTER.encodeWithTag(protoWriter, 4, enrichedAddress.getSuggested_address());
        }
        if (enrichedAddress.getIntelligence_block() != null) {
            AddressIntelligence.ADAPTER.encodeWithTag(protoWriter, 5, enrichedAddress.getIntelligence_block());
        }
        if (enrichedAddress.getCreated_at() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 6, Long.valueOf(enrichedAddress.getCreated_at()));
        }
        if (enrichedAddress.getUpdated_at() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 7, Long.valueOf(enrichedAddress.getUpdated_at()));
        }
        if (!Intrinsics.e(enrichedAddress.getCreated_by(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, enrichedAddress.getCreated_by());
        }
        if (!Intrinsics.e(enrichedAddress.getUpdated_by(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, enrichedAddress.getUpdated_by());
        }
        if (enrichedAddress.getEntity_ctx() != null) {
            EntityCtx.ADAPTER.encodeWithTag(protoWriter, 10, enrichedAddress.getEntity_ctx());
        }
        if (enrichedAddress.getDefaulting_info() != null) {
            AddressDefaulting.ADAPTER.encodeWithTag(protoWriter, 11, enrichedAddress.getDefaulting_info());
        }
        if (enrichedAddress.getGeo_tags() != null) {
            GeoTags.ADAPTER.encodeWithTag(protoWriter, 13, enrichedAddress.getGeo_tags());
        }
        POIInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 14, enrichedAddress.getPoi_info());
        if (!Intrinsics.e(enrichedAddress.getDisplay_address(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 15, enrichedAddress.getDisplay_address());
        }
        CustomerEnrichmentBlock.ADAPTER.encodeWithTag(protoWriter, 12, enrichedAddress.getCustomer_enrichment_block());
        protoWriter.writeBytes(enrichedAddress.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EnrichedAddress enrichedAddress = (EnrichedAddress) obj;
        int iE = enrichedAddress.unknownFields().e();
        if (!Intrinsics.e(enrichedAddress.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, enrichedAddress.getId());
        }
        if (enrichedAddress.getVersion() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(enrichedAddress.getVersion()));
        }
        if (enrichedAddress.getActual_address() != null) {
            iE += Address.ADAPTER.encodedSizeWithTag(3, enrichedAddress.getActual_address());
        }
        if (enrichedAddress.getSuggested_address() != null) {
            iE += SuggestedAddress.ADAPTER.encodedSizeWithTag(4, enrichedAddress.getSuggested_address());
        }
        if (enrichedAddress.getIntelligence_block() != null) {
            iE += AddressIntelligence.ADAPTER.encodedSizeWithTag(5, enrichedAddress.getIntelligence_block());
        }
        if (enrichedAddress.getCreated_at() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(6, Long.valueOf(enrichedAddress.getCreated_at()));
        }
        if (enrichedAddress.getUpdated_at() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(7, Long.valueOf(enrichedAddress.getUpdated_at()));
        }
        if (!Intrinsics.e(enrichedAddress.getCreated_by(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, enrichedAddress.getCreated_by());
        }
        if (!Intrinsics.e(enrichedAddress.getUpdated_by(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, enrichedAddress.getUpdated_by());
        }
        if (enrichedAddress.getEntity_ctx() != null) {
            iE += EntityCtx.ADAPTER.encodedSizeWithTag(10, enrichedAddress.getEntity_ctx());
        }
        if (enrichedAddress.getDefaulting_info() != null) {
            iE += AddressDefaulting.ADAPTER.encodedSizeWithTag(11, enrichedAddress.getDefaulting_info());
        }
        int iEncodedSizeWithTag = CustomerEnrichmentBlock.ADAPTER.encodedSizeWithTag(12, enrichedAddress.getCustomer_enrichment_block()) + iE;
        if (enrichedAddress.getGeo_tags() != null) {
            iEncodedSizeWithTag += GeoTags.ADAPTER.encodedSizeWithTag(13, enrichedAddress.getGeo_tags());
        }
        int iEncodedSizeWithTag2 = POIInfo.ADAPTER.asRepeated().encodedSizeWithTag(14, enrichedAddress.getPoi_info()) + iEncodedSizeWithTag;
        return !Intrinsics.e(enrichedAddress.getDisplay_address(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(15, enrichedAddress.getDisplay_address()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        EnrichedAddress enrichedAddress = (EnrichedAddress) obj;
        Address actual_address = enrichedAddress.getActual_address();
        Address addressRedact = actual_address != null ? Address.ADAPTER.redact(actual_address) : null;
        SuggestedAddress suggested_address = enrichedAddress.getSuggested_address();
        SuggestedAddress suggestedAddressRedact = suggested_address != null ? SuggestedAddress.ADAPTER.redact(suggested_address) : null;
        AddressIntelligence intelligence_block = enrichedAddress.getIntelligence_block();
        AddressIntelligence addressIntelligenceRedact = intelligence_block != null ? AddressIntelligence.ADAPTER.redact(intelligence_block) : null;
        EntityCtx entity_ctx = enrichedAddress.getEntity_ctx();
        EntityCtx entityCtxRedact = entity_ctx != null ? EntityCtx.ADAPTER.redact(entity_ctx) : null;
        AddressDefaulting defaulting_info = enrichedAddress.getDefaulting_info();
        AddressDefaulting addressDefaultingRedact = defaulting_info != null ? AddressDefaulting.ADAPTER.redact(defaulting_info) : null;
        CustomerEnrichmentBlock customer_enrichment_block = enrichedAddress.getCustomer_enrichment_block();
        CustomerEnrichmentBlock customerEnrichmentBlockRedact = customer_enrichment_block != null ? CustomerEnrichmentBlock.ADAPTER.redact(customer_enrichment_block) : null;
        GeoTags geo_tags = enrichedAddress.getGeo_tags();
        return EnrichedAddress.a(enrichedAddress, addressRedact, suggestedAddressRedact, addressIntelligenceRedact, entityCtxRedact, addressDefaultingRedact, customerEnrichmentBlockRedact, geo_tags != null ? GeoTags.ADAPTER.redact(geo_tags) : null, Internal.m256redactElements(enrichedAddress.getPoi_info(), POIInfo.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EnrichedAddress enrichedAddress = (EnrichedAddress) obj;
        reverseProtoWriter.writeBytes(enrichedAddress.unknownFields());
        CustomerEnrichmentBlock.ADAPTER.encodeWithTag(reverseProtoWriter, 12, enrichedAddress.getCustomer_enrichment_block());
        if (!Intrinsics.e(enrichedAddress.getDisplay_address(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 15, enrichedAddress.getDisplay_address());
        }
        POIInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 14, enrichedAddress.getPoi_info());
        if (enrichedAddress.getGeo_tags() != null) {
            GeoTags.ADAPTER.encodeWithTag(reverseProtoWriter, 13, enrichedAddress.getGeo_tags());
        }
        if (enrichedAddress.getDefaulting_info() != null) {
            AddressDefaulting.ADAPTER.encodeWithTag(reverseProtoWriter, 11, enrichedAddress.getDefaulting_info());
        }
        if (enrichedAddress.getEntity_ctx() != null) {
            EntityCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 10, enrichedAddress.getEntity_ctx());
        }
        if (!Intrinsics.e(enrichedAddress.getUpdated_by(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, enrichedAddress.getUpdated_by());
        }
        if (!Intrinsics.e(enrichedAddress.getCreated_by(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, enrichedAddress.getCreated_by());
        }
        if (enrichedAddress.getUpdated_at() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 7, Long.valueOf(enrichedAddress.getUpdated_at()));
        }
        if (enrichedAddress.getCreated_at() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 6, Long.valueOf(enrichedAddress.getCreated_at()));
        }
        if (enrichedAddress.getIntelligence_block() != null) {
            AddressIntelligence.ADAPTER.encodeWithTag(reverseProtoWriter, 5, enrichedAddress.getIntelligence_block());
        }
        if (enrichedAddress.getSuggested_address() != null) {
            SuggestedAddress.ADAPTER.encodeWithTag(reverseProtoWriter, 4, enrichedAddress.getSuggested_address());
        }
        if (enrichedAddress.getActual_address() != null) {
            Address.ADAPTER.encodeWithTag(reverseProtoWriter, 3, enrichedAddress.getActual_address());
        }
        if (enrichedAddress.getVersion() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(enrichedAddress.getVersion()));
        }
        if (Intrinsics.e(enrichedAddress.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, enrichedAddress.getId());
    }
}
