package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.RichText;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        Serviceability serviceabilityDecode = null;
        City cityDecode = null;
        StyleInfo styleInfoDecode = null;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str = strDecode;
            if (iNextTag == -1) {
                return new DinersoneRestaurantShortInfo(str, strDecode4, arrayList, serviceabilityDecode, arrayList2, zBooleanValue, strDecode5, strDecode2, strDecode3, cityDecode, zBooleanValue2, styleInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    break;
                case 4:
                    serviceabilityDecode = Serviceability.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    arrayList2.add(RichText.ADAPTER.decode(protoReader));
                    break;
                case 6:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 7:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 10:
                    cityDecode = City.ADAPTER.decode(protoReader);
                    break;
                case 11:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 12:
                    styleInfoDecode = StyleInfo.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            strDecode = str;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DinersoneRestaurantShortInfo dinersoneRestaurantShortInfo = (DinersoneRestaurantShortInfo) obj;
        reverseProtoWriter.writeBytes(dinersoneRestaurantShortInfo.unknownFields());
        if (dinersoneRestaurantShortInfo.getStyle_info() != null) {
            StyleInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 12, dinersoneRestaurantShortInfo.getStyle_info());
        }
        if (dinersoneRestaurantShortInfo.getIs_favourite()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 11, Boolean.valueOf(dinersoneRestaurantShortInfo.getIs_favourite()));
        }
        if (dinersoneRestaurantShortInfo.getCity() != null) {
            City.ADAPTER.encodeWithTag(reverseProtoWriter, 10, dinersoneRestaurantShortInfo.getCity());
        }
        if (!Intrinsics.e(dinersoneRestaurantShortInfo.getLandmark_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, dinersoneRestaurantShortInfo.getLandmark_name());
        }
        if (!Intrinsics.e(dinersoneRestaurantShortInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, dinersoneRestaurantShortInfo.getTitle());
        }
        if (!Intrinsics.e(dinersoneRestaurantShortInfo.getLocality(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, dinersoneRestaurantShortInfo.getLocality());
        }
        if (dinersoneRestaurantShortInfo.getIs_one_exclusive()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(dinersoneRestaurantShortInfo.getIs_one_exclusive()));
        }
        RichText.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 5, dinersoneRestaurantShortInfo.getInfo_list());
        if (dinersoneRestaurantShortInfo.getServiceability() != null) {
            Serviceability.ADAPTER.encodeWithTag(reverseProtoWriter, 4, dinersoneRestaurantShortInfo.getServiceability());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 3, dinersoneRestaurantShortInfo.getCuisines());
        if (!Intrinsics.e(dinersoneRestaurantShortInfo.getName(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, dinersoneRestaurantShortInfo.getName());
        }
        if (Intrinsics.e(dinersoneRestaurantShortInfo.getId(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, dinersoneRestaurantShortInfo.getId());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DinersoneRestaurantShortInfo dinersoneRestaurantShortInfo = (DinersoneRestaurantShortInfo) obj;
        int iE = dinersoneRestaurantShortInfo.unknownFields().e();
        if (!Intrinsics.e(dinersoneRestaurantShortInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, dinersoneRestaurantShortInfo.getId());
        }
        if (!Intrinsics.e(dinersoneRestaurantShortInfo.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, dinersoneRestaurantShortInfo.getName());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(3, dinersoneRestaurantShortInfo.getCuisines()) + iE;
        if (dinersoneRestaurantShortInfo.getServiceability() != null) {
            iEncodedSizeWithTag += Serviceability.ADAPTER.encodedSizeWithTag(4, dinersoneRestaurantShortInfo.getServiceability());
        }
        int iEncodedSizeWithTag2 = RichText.ADAPTER.asRepeated().encodedSizeWithTag(5, dinersoneRestaurantShortInfo.getInfo_list()) + iEncodedSizeWithTag;
        if (dinersoneRestaurantShortInfo.getIs_one_exclusive()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(dinersoneRestaurantShortInfo.getIs_one_exclusive()));
        }
        if (!Intrinsics.e(dinersoneRestaurantShortInfo.getLocality(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(7, dinersoneRestaurantShortInfo.getLocality());
        }
        if (!Intrinsics.e(dinersoneRestaurantShortInfo.getTitle(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(8, dinersoneRestaurantShortInfo.getTitle());
        }
        if (!Intrinsics.e(dinersoneRestaurantShortInfo.getLandmark_name(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(9, dinersoneRestaurantShortInfo.getLandmark_name());
        }
        if (dinersoneRestaurantShortInfo.getCity() != null) {
            iEncodedSizeWithTag2 += City.ADAPTER.encodedSizeWithTag(10, dinersoneRestaurantShortInfo.getCity());
        }
        if (dinersoneRestaurantShortInfo.getIs_favourite()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(11, Boolean.valueOf(dinersoneRestaurantShortInfo.getIs_favourite()));
        }
        return dinersoneRestaurantShortInfo.getStyle_info() != null ? StyleInfo.ADAPTER.encodedSizeWithTag(12, dinersoneRestaurantShortInfo.getStyle_info()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DinersoneRestaurantShortInfo dinersoneRestaurantShortInfo = (DinersoneRestaurantShortInfo) obj;
        Serviceability serviceability = dinersoneRestaurantShortInfo.getServiceability();
        Serviceability serviceabilityRedact = serviceability != null ? Serviceability.ADAPTER.redact(serviceability) : null;
        List listM256redactElements = Internal.m256redactElements(dinersoneRestaurantShortInfo.getInfo_list(), RichText.ADAPTER);
        City city = dinersoneRestaurantShortInfo.getCity();
        City cityRedact = city != null ? City.ADAPTER.redact(city) : null;
        StyleInfo style_info = dinersoneRestaurantShortInfo.getStyle_info();
        return DinersoneRestaurantShortInfo.a(dinersoneRestaurantShortInfo, serviceabilityRedact, listM256redactElements, cityRedact, style_info != null ? StyleInfo.ADAPTER.redact(style_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DinersoneRestaurantShortInfo dinersoneRestaurantShortInfo = (DinersoneRestaurantShortInfo) obj;
        if (!Intrinsics.e(dinersoneRestaurantShortInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, dinersoneRestaurantShortInfo.getId());
        }
        if (!Intrinsics.e(dinersoneRestaurantShortInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dinersoneRestaurantShortInfo.getName());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, dinersoneRestaurantShortInfo.getCuisines());
        if (dinersoneRestaurantShortInfo.getServiceability() != null) {
            Serviceability.ADAPTER.encodeWithTag(protoWriter, 4, dinersoneRestaurantShortInfo.getServiceability());
        }
        RichText.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, dinersoneRestaurantShortInfo.getInfo_list());
        if (dinersoneRestaurantShortInfo.getIs_one_exclusive()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(dinersoneRestaurantShortInfo.getIs_one_exclusive()));
        }
        if (!Intrinsics.e(dinersoneRestaurantShortInfo.getLocality(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 7, dinersoneRestaurantShortInfo.getLocality());
        }
        if (!Intrinsics.e(dinersoneRestaurantShortInfo.getTitle(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 8, dinersoneRestaurantShortInfo.getTitle());
        }
        if (!Intrinsics.e(dinersoneRestaurantShortInfo.getLandmark_name(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 9, dinersoneRestaurantShortInfo.getLandmark_name());
        }
        if (dinersoneRestaurantShortInfo.getCity() != null) {
            City.ADAPTER.encodeWithTag(protoWriter, 10, dinersoneRestaurantShortInfo.getCity());
        }
        if (dinersoneRestaurantShortInfo.getIs_favourite()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 11, Boolean.valueOf(dinersoneRestaurantShortInfo.getIs_favourite()));
        }
        if (dinersoneRestaurantShortInfo.getStyle_info() != null) {
            StyleInfo.ADAPTER.encodeWithTag(protoWriter, 12, dinersoneRestaurantShortInfo.getStyle_info());
        }
        protoWriter.writeBytes(dinersoneRestaurantShortInfo.unknownFields());
    }
}
