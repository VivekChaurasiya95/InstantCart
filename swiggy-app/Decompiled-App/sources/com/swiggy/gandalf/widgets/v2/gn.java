package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class gn extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f26826a;

    public gn(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.gandalf.widgets.v2.SuccessResponse", syntax, (Object) null, "swiggy/gandalf/widgets/v2/response.proto");
        this.f26826a = LazyKt.lazy(new com.swiggy.android.dw.schema.properties.a8(28));
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0032. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        PageOffset pageOffsetDecode = null;
        int iIntValue = 0;
        int iIntValue2 = 0;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        long jLongValue = 0;
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        Communication communicationDecode = null;
        boolean zBooleanValue3 = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str = strDecode2;
            if (iNextTag == -1) {
                return new SuccessResponse(strDecode, pageOffsetDecode, arrayList, communicationDecode, zBooleanValue3, arrayList2, iIntValue, iIntValue2, linkedHashMap, zBooleanValue, str, jLongValue, zBooleanValue2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    strDecode2 = str;
                    break;
                case 2:
                    pageOffsetDecode = PageOffset.ADAPTER.decode(protoReader);
                    strDecode2 = str;
                    break;
                case 3:
                    arrayList.add(CardInfo.ADAPTER.decode(protoReader));
                    strDecode2 = str;
                    break;
                case 4:
                    communicationDecode = Communication.ADAPTER.decode(protoReader);
                    strDecode2 = str;
                    break;
                case 5:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode2 = str;
                    break;
                case 6:
                    arrayList2.add(Ribbon.ADAPTER.decode(protoReader));
                    strDecode2 = str;
                    break;
                case 7:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    strDecode2 = str;
                    break;
                case 8:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    strDecode2 = str;
                    break;
                case 9:
                    linkedHashMap.putAll((Map) ((ProtoAdapter) this.f26826a.getF87262a()).decode(protoReader));
                    strDecode2 = str;
                    break;
                case 10:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode2 = str;
                    break;
                case 11:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 12:
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    strDecode2 = str;
                    break;
                case 13:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode2 = str;
                    break;
                case 14:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode2 = str;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode2 = str;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SuccessResponse successResponse = (SuccessResponse) obj;
        if (!Intrinsics.e(successResponse.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, successResponse.getStatus_message());
        }
        if (successResponse.getPage_offset() != null) {
            PageOffset.ADAPTER.encodeWithTag(protoWriter, 2, successResponse.getPage_offset());
        }
        CardInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, successResponse.getCards());
        if (successResponse.getCommunication() != null) {
            Communication.ADAPTER.encodeWithTag(protoWriter, 4, successResponse.getCommunication());
        }
        if (successResponse.getFirst_offset_request()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(successResponse.getFirst_offset_request()));
        }
        Ribbon.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, successResponse.getRibbons());
        if (successResponse.getCache_expiry_time() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, Integer.valueOf(successResponse.getCache_expiry_time()));
        }
        if (successResponse.getNext_fetch() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 8, Integer.valueOf(successResponse.getNext_fetch()));
        }
        ((ProtoAdapter) this.f26826a.getF87262a()).encodeWithTag(protoWriter, 9, successResponse.getConfigs());
        if (successResponse.getHas_footer()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 10, Boolean.valueOf(successResponse.getHas_footer()));
        }
        if (!Intrinsics.e(successResponse.getEncoded_irctc_info(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, successResponse.getEncoded_irctc_info());
        }
        if (successResponse.getSearch_results_offset() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 12, Long.valueOf(successResponse.getSearch_results_offset()));
        }
        if (successResponse.getIs_onboarded()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 13, Boolean.valueOf(successResponse.getIs_onboarded()));
        }
        if (!Intrinsics.e(successResponse.getPoi_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, successResponse.getPoi_type());
        }
        protoWriter.writeBytes(successResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SuccessResponse successResponse = (SuccessResponse) obj;
        int iE = successResponse.unknownFields().e();
        if (!Intrinsics.e(successResponse.getStatus_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, successResponse.getStatus_message());
        }
        if (successResponse.getPage_offset() != null) {
            iE += PageOffset.ADAPTER.encodedSizeWithTag(2, successResponse.getPage_offset());
        }
        int iEncodedSizeWithTag = CardInfo.ADAPTER.asRepeated().encodedSizeWithTag(3, successResponse.getCards()) + iE;
        if (successResponse.getCommunication() != null) {
            iEncodedSizeWithTag += Communication.ADAPTER.encodedSizeWithTag(4, successResponse.getCommunication());
        }
        if (successResponse.getFirst_offset_request()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(successResponse.getFirst_offset_request()));
        }
        int iEncodedSizeWithTag2 = Ribbon.ADAPTER.asRepeated().encodedSizeWithTag(6, successResponse.getRibbons()) + iEncodedSizeWithTag;
        if (successResponse.getCache_expiry_time() != 0) {
            iEncodedSizeWithTag2 += ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(successResponse.getCache_expiry_time()));
        }
        if (successResponse.getNext_fetch() != 0) {
            iEncodedSizeWithTag2 += ProtoAdapter.INT32.encodedSizeWithTag(8, Integer.valueOf(successResponse.getNext_fetch()));
        }
        int iEncodedSizeWithTag3 = ((ProtoAdapter) this.f26826a.getF87262a()).encodedSizeWithTag(9, successResponse.getConfigs()) + iEncodedSizeWithTag2;
        if (successResponse.getHas_footer()) {
            iEncodedSizeWithTag3 += ProtoAdapter.BOOL.encodedSizeWithTag(10, Boolean.valueOf(successResponse.getHas_footer()));
        }
        if (!Intrinsics.e(successResponse.getEncoded_irctc_info(), "")) {
            iEncodedSizeWithTag3 += ProtoAdapter.STRING.encodedSizeWithTag(11, successResponse.getEncoded_irctc_info());
        }
        if (successResponse.getSearch_results_offset() != 0) {
            iEncodedSizeWithTag3 += ProtoAdapter.INT64.encodedSizeWithTag(12, Long.valueOf(successResponse.getSearch_results_offset()));
        }
        if (successResponse.getIs_onboarded()) {
            iEncodedSizeWithTag3 += ProtoAdapter.BOOL.encodedSizeWithTag(13, Boolean.valueOf(successResponse.getIs_onboarded()));
        }
        return !Intrinsics.e(successResponse.getPoi_type(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(14, successResponse.getPoi_type()) + iEncodedSizeWithTag3 : iEncodedSizeWithTag3;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SuccessResponse successResponse = (SuccessResponse) obj;
        PageOffset page_offset = successResponse.getPage_offset();
        PageOffset pageOffsetRedact = page_offset != null ? PageOffset.ADAPTER.redact(page_offset) : null;
        List listM256redactElements = Internal.m256redactElements(successResponse.getCards(), CardInfo.ADAPTER);
        Communication communication = successResponse.getCommunication();
        return SuccessResponse.a(successResponse, pageOffsetRedact, listM256redactElements, communication != null ? Communication.ADAPTER.redact(communication) : null, Internal.m256redactElements(successResponse.getRibbons(), Ribbon.ADAPTER), Internal.m257redactElements(successResponse.getConfigs(), SuccessResponse.PageConfigs.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SuccessResponse successResponse = (SuccessResponse) obj;
        reverseProtoWriter.writeBytes(successResponse.unknownFields());
        if (!Intrinsics.e(successResponse.getPoi_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, successResponse.getPoi_type());
        }
        if (successResponse.getIs_onboarded()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 13, Boolean.valueOf(successResponse.getIs_onboarded()));
        }
        if (successResponse.getSearch_results_offset() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 12, Long.valueOf(successResponse.getSearch_results_offset()));
        }
        if (!Intrinsics.e(successResponse.getEncoded_irctc_info(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, successResponse.getEncoded_irctc_info());
        }
        if (successResponse.getHas_footer()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 10, Boolean.valueOf(successResponse.getHas_footer()));
        }
        ((ProtoAdapter) this.f26826a.getF87262a()).encodeWithTag(reverseProtoWriter, 9, successResponse.getConfigs());
        if (successResponse.getNext_fetch() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 8, Integer.valueOf(successResponse.getNext_fetch()));
        }
        if (successResponse.getCache_expiry_time() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 7, Integer.valueOf(successResponse.getCache_expiry_time()));
        }
        Ribbon.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 6, successResponse.getRibbons());
        if (successResponse.getFirst_offset_request()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(successResponse.getFirst_offset_request()));
        }
        if (successResponse.getCommunication() != null) {
            Communication.ADAPTER.encodeWithTag(reverseProtoWriter, 4, successResponse.getCommunication());
        }
        CardInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, successResponse.getCards());
        if (successResponse.getPage_offset() != null) {
            PageOffset.ADAPTER.encodeWithTag(reverseProtoWriter, 2, successResponse.getPage_offset());
        }
        if (Intrinsics.e(successResponse.getStatus_message(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, successResponse.getStatus_message());
    }
}
