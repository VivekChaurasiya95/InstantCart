package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.AdditionalInfo;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s1 extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0029. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        String strDecode;
        long jBeginMessage = protoReader.beginMessage();
        String str = "";
        String strDecode2 = str;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        String strDecode10 = strDecode9;
        String strDecode11 = strDecode10;
        City cityDecode = null;
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        AdditionalInfo additionalInfoDecode = null;
        Analytics analyticsDecode = null;
        String strDecode12 = strDecode11;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str2 = strDecode12;
            if (iNextTag == -1) {
                return new LocationInfo(str, str2, strDecode2, strDecode3, strDecode4, strDecode5, cityDecode, strDecode6, textInfoDecode, textInfoDecode2, strDecode7, additionalInfoDecode, analyticsDecode, strDecode8, strDecode9, strDecode10, strDecode11, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    strDecode12 = str2;
                    break;
                case 2:
                    strDecode12 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 5:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 6:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 7:
                    cityDecode = City.ADAPTER.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 8:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 9:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 10:
                    textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 11:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 12:
                    additionalInfoDecode = AdditionalInfo.ADAPTER.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 13:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 14:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 15:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 16:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 17:
                    strDecode11 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode = str;
                    strDecode12 = str2;
                    break;
            }
            str = strDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LocationInfo locationInfo = (LocationInfo) obj;
        if (!Intrinsics.e(locationInfo.getDistance_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, locationInfo.getDistance_string());
        }
        if (!Intrinsics.e(locationInfo.getAddress(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, locationInfo.getAddress());
        }
        if (!Intrinsics.e(locationInfo.getNavigation_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, locationInfo.getNavigation_url());
        }
        if (!Intrinsics.e(locationInfo.getLat(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, locationInfo.getLat());
        }
        if (!Intrinsics.e(locationInfo.getLong(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, locationInfo.getLong());
        }
        if (!Intrinsics.e(locationInfo.getLandmark_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, locationInfo.getLandmark_name());
        }
        if (locationInfo.getCity() != null) {
            City.ADAPTER.encodeWithTag(protoWriter, 7, locationInfo.getCity());
        }
        if (!Intrinsics.e(locationInfo.getFormatted_address(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, locationInfo.getFormatted_address());
        }
        if (locationInfo.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 9, locationInfo.getText());
        }
        if (locationInfo.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 10, locationInfo.getSubtext());
        }
        if (!Intrinsics.e(locationInfo.getIcon_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, locationInfo.getIcon_url());
        }
        if (locationInfo.getAdditional_info() != null) {
            AdditionalInfo.ADAPTER.encodeWithTag(protoWriter, 12, locationInfo.getAdditional_info());
        }
        if (locationInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 13, locationInfo.getAnalytics());
        }
        if (!Intrinsics.e(locationInfo.getNavigation_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, locationInfo.getNavigation_icon());
        }
        if (!Intrinsics.e(locationInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 15, locationInfo.getTitle());
        }
        if (!Intrinsics.e(locationInfo.getPostal_code(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 16, locationInfo.getPostal_code());
        }
        if (!Intrinsics.e(locationInfo.getDisplay_area_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 17, locationInfo.getDisplay_area_name());
        }
        protoWriter.writeBytes(locationInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LocationInfo locationInfo = (LocationInfo) obj;
        int iE = locationInfo.unknownFields().e();
        if (!Intrinsics.e(locationInfo.getDistance_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, locationInfo.getDistance_string());
        }
        if (!Intrinsics.e(locationInfo.getAddress(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, locationInfo.getAddress());
        }
        if (!Intrinsics.e(locationInfo.getNavigation_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, locationInfo.getNavigation_url());
        }
        if (!Intrinsics.e(locationInfo.getLat(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, locationInfo.getLat());
        }
        if (!Intrinsics.e(locationInfo.getLong(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, locationInfo.getLong());
        }
        if (!Intrinsics.e(locationInfo.getLandmark_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, locationInfo.getLandmark_name());
        }
        if (locationInfo.getCity() != null) {
            iE += City.ADAPTER.encodedSizeWithTag(7, locationInfo.getCity());
        }
        if (!Intrinsics.e(locationInfo.getFormatted_address(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, locationInfo.getFormatted_address());
        }
        if (locationInfo.getText() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(9, locationInfo.getText());
        }
        if (locationInfo.getSubtext() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(10, locationInfo.getSubtext());
        }
        if (!Intrinsics.e(locationInfo.getIcon_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, locationInfo.getIcon_url());
        }
        if (locationInfo.getAdditional_info() != null) {
            iE += AdditionalInfo.ADAPTER.encodedSizeWithTag(12, locationInfo.getAdditional_info());
        }
        if (locationInfo.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(13, locationInfo.getAnalytics());
        }
        if (!Intrinsics.e(locationInfo.getNavigation_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(14, locationInfo.getNavigation_icon());
        }
        if (!Intrinsics.e(locationInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(15, locationInfo.getTitle());
        }
        if (!Intrinsics.e(locationInfo.getPostal_code(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(16, locationInfo.getPostal_code());
        }
        return !Intrinsics.e(locationInfo.getDisplay_area_name(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(17, locationInfo.getDisplay_area_name()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        LocationInfo locationInfo = (LocationInfo) obj;
        City city = locationInfo.getCity();
        City cityRedact = city != null ? City.ADAPTER.redact(city) : null;
        TextInfo text = locationInfo.getText();
        TextInfo textInfoRedact = text != null ? TextInfo.ADAPTER.redact(text) : null;
        TextInfo subtext = locationInfo.getSubtext();
        TextInfo textInfoRedact2 = subtext != null ? TextInfo.ADAPTER.redact(subtext) : null;
        AdditionalInfo additional_info = locationInfo.getAdditional_info();
        AdditionalInfo additionalInfoRedact = additional_info != null ? AdditionalInfo.ADAPTER.redact(additional_info) : null;
        Analytics analytics = locationInfo.getAnalytics();
        return LocationInfo.a(locationInfo, cityRedact, textInfoRedact, textInfoRedact2, additionalInfoRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LocationInfo locationInfo = (LocationInfo) obj;
        reverseProtoWriter.writeBytes(locationInfo.unknownFields());
        if (!Intrinsics.e(locationInfo.getDisplay_area_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 17, locationInfo.getDisplay_area_name());
        }
        if (!Intrinsics.e(locationInfo.getPostal_code(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 16, locationInfo.getPostal_code());
        }
        if (!Intrinsics.e(locationInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 15, locationInfo.getTitle());
        }
        if (!Intrinsics.e(locationInfo.getNavigation_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, locationInfo.getNavigation_icon());
        }
        if (locationInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 13, locationInfo.getAnalytics());
        }
        if (locationInfo.getAdditional_info() != null) {
            AdditionalInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 12, locationInfo.getAdditional_info());
        }
        if (!Intrinsics.e(locationInfo.getIcon_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, locationInfo.getIcon_url());
        }
        if (locationInfo.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 10, locationInfo.getSubtext());
        }
        if (locationInfo.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 9, locationInfo.getText());
        }
        if (!Intrinsics.e(locationInfo.getFormatted_address(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, locationInfo.getFormatted_address());
        }
        if (locationInfo.getCity() != null) {
            City.ADAPTER.encodeWithTag(reverseProtoWriter, 7, locationInfo.getCity());
        }
        if (!Intrinsics.e(locationInfo.getLandmark_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, locationInfo.getLandmark_name());
        }
        if (!Intrinsics.e(locationInfo.getLong(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, locationInfo.getLong());
        }
        if (!Intrinsics.e(locationInfo.getLat(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, locationInfo.getLat());
        }
        if (!Intrinsics.e(locationInfo.getNavigation_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, locationInfo.getNavigation_url());
        }
        if (!Intrinsics.e(locationInfo.getAddress(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, locationInfo.getAddress());
        }
        if (Intrinsics.e(locationInfo.getDistance_string(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, locationInfo.getDistance_string());
    }
}
