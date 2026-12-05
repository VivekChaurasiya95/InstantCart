package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HeaderType headerTypeDecode = HeaderType.HEADER_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        boolean zBooleanValue = false;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AggregatedDiscountInfo(strDecode4, arrayList, arrayList2, strDecode, zBooleanValue, strDecode2, headerTypeDecode, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    arrayList.add(DiscountMeta.ADAPTER.decode(protoReader));
                    break;
                case 3:
                    arrayList2.add(DiscountMeta.ADAPTER.decode(protoReader));
                    break;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 6:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    try {
                        headerTypeDecode = HeaderType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 8:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AggregatedDiscountInfo aggregatedDiscountInfo = (AggregatedDiscountInfo) obj;
        if (!Intrinsics.e(aggregatedDiscountInfo.getHeader_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, aggregatedDiscountInfo.getHeader_());
        }
        ProtoAdapter<DiscountMeta> protoAdapter = DiscountMeta.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, aggregatedDiscountInfo.getShort_description_list());
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, aggregatedDiscountInfo.getDescription_list());
        if (!Intrinsics.e(aggregatedDiscountInfo.getCoupon_details_cta(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, aggregatedDiscountInfo.getCoupon_details_cta());
        }
        if (aggregatedDiscountInfo.getVisible()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(aggregatedDiscountInfo.getVisible()));
        }
        if (!Intrinsics.e(aggregatedDiscountInfo.getSub_header(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, aggregatedDiscountInfo.getSub_header());
        }
        if (!Intrinsics.e(aggregatedDiscountInfo.getHeader_type(), HeaderType.HEADER_TYPE_INVALID.INSTANCE)) {
            HeaderType.ADAPTER.encodeWithTag(protoWriter, 7, aggregatedDiscountInfo.getHeader_type());
        }
        if (!Intrinsics.e(aggregatedDiscountInfo.getSuper_free_del(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, aggregatedDiscountInfo.getSuper_free_del());
        }
        protoWriter.writeBytes(aggregatedDiscountInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AggregatedDiscountInfo aggregatedDiscountInfo = (AggregatedDiscountInfo) obj;
        int iE = aggregatedDiscountInfo.unknownFields().e();
        if (!Intrinsics.e(aggregatedDiscountInfo.getHeader_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, aggregatedDiscountInfo.getHeader_());
        }
        ProtoAdapter<DiscountMeta> protoAdapter = DiscountMeta.ADAPTER;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(3, aggregatedDiscountInfo.getDescription_list()) + protoAdapter.asRepeated().encodedSizeWithTag(2, aggregatedDiscountInfo.getShort_description_list()) + iE;
        if (!Intrinsics.e(aggregatedDiscountInfo.getCoupon_details_cta(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(4, aggregatedDiscountInfo.getCoupon_details_cta());
        }
        if (aggregatedDiscountInfo.getVisible()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(aggregatedDiscountInfo.getVisible()));
        }
        if (!Intrinsics.e(aggregatedDiscountInfo.getSub_header(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(6, aggregatedDiscountInfo.getSub_header());
        }
        if (!Intrinsics.e(aggregatedDiscountInfo.getHeader_type(), HeaderType.HEADER_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += HeaderType.ADAPTER.encodedSizeWithTag(7, aggregatedDiscountInfo.getHeader_type());
        }
        return !Intrinsics.e(aggregatedDiscountInfo.getSuper_free_del(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(8, aggregatedDiscountInfo.getSuper_free_del()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AggregatedDiscountInfo aggregatedDiscountInfo = (AggregatedDiscountInfo) obj;
        List<DiscountMeta> short_description_list = aggregatedDiscountInfo.getShort_description_list();
        ProtoAdapter<DiscountMeta> protoAdapter = DiscountMeta.ADAPTER;
        return AggregatedDiscountInfo.a(aggregatedDiscountInfo, Internal.m256redactElements(short_description_list, protoAdapter), Internal.m256redactElements(aggregatedDiscountInfo.getDescription_list(), protoAdapter), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AggregatedDiscountInfo aggregatedDiscountInfo = (AggregatedDiscountInfo) obj;
        reverseProtoWriter.writeBytes(aggregatedDiscountInfo.unknownFields());
        if (!Intrinsics.e(aggregatedDiscountInfo.getSuper_free_del(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, aggregatedDiscountInfo.getSuper_free_del());
        }
        if (!Intrinsics.e(aggregatedDiscountInfo.getHeader_type(), HeaderType.HEADER_TYPE_INVALID.INSTANCE)) {
            HeaderType.ADAPTER.encodeWithTag(reverseProtoWriter, 7, aggregatedDiscountInfo.getHeader_type());
        }
        if (!Intrinsics.e(aggregatedDiscountInfo.getSub_header(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, aggregatedDiscountInfo.getSub_header());
        }
        if (aggregatedDiscountInfo.getVisible()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(aggregatedDiscountInfo.getVisible()));
        }
        if (!Intrinsics.e(aggregatedDiscountInfo.getCoupon_details_cta(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, aggregatedDiscountInfo.getCoupon_details_cta());
        }
        ProtoAdapter<DiscountMeta> protoAdapter = DiscountMeta.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 3, aggregatedDiscountInfo.getDescription_list());
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 2, aggregatedDiscountInfo.getShort_description_list());
        if (Intrinsics.e(aggregatedDiscountInfo.getHeader_(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, aggregatedDiscountInfo.getHeader_());
    }
}
