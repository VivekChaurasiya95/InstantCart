package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class bc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        StackedWidgetCity stackedWidgetCityDecode = null;
        String strDecode7 = strDecode6;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedWidgetLocationInfo(strDecode, strDecode7, strDecode2, strDecode3, strDecode4, strDecode5, stackedWidgetCityDecode, strDecode6, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    stackedWidgetCityDecode = StackedWidgetCity.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StackedWidgetLocationInfo stackedWidgetLocationInfo = (StackedWidgetLocationInfo) obj;
        if (!Intrinsics.e(stackedWidgetLocationInfo.getDistance_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, stackedWidgetLocationInfo.getDistance_string());
        }
        if (!Intrinsics.e(stackedWidgetLocationInfo.getAddress(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, stackedWidgetLocationInfo.getAddress());
        }
        if (!Intrinsics.e(stackedWidgetLocationInfo.getNavigation_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, stackedWidgetLocationInfo.getNavigation_url());
        }
        if (!Intrinsics.e(stackedWidgetLocationInfo.getLat(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, stackedWidgetLocationInfo.getLat());
        }
        if (!Intrinsics.e(stackedWidgetLocationInfo.getLong(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, stackedWidgetLocationInfo.getLong());
        }
        if (!Intrinsics.e(stackedWidgetLocationInfo.getLandmark_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, stackedWidgetLocationInfo.getLandmark_name());
        }
        if (stackedWidgetLocationInfo.getCity() != null) {
            StackedWidgetCity.ADAPTER.encodeWithTag(protoWriter, 7, stackedWidgetLocationInfo.getCity());
        }
        if (!Intrinsics.e(stackedWidgetLocationInfo.getFormatted_address(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, stackedWidgetLocationInfo.getFormatted_address());
        }
        protoWriter.writeBytes(stackedWidgetLocationInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidgetLocationInfo stackedWidgetLocationInfo = (StackedWidgetLocationInfo) obj;
        int iE = stackedWidgetLocationInfo.unknownFields().e();
        if (!Intrinsics.e(stackedWidgetLocationInfo.getDistance_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, stackedWidgetLocationInfo.getDistance_string());
        }
        if (!Intrinsics.e(stackedWidgetLocationInfo.getAddress(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, stackedWidgetLocationInfo.getAddress());
        }
        if (!Intrinsics.e(stackedWidgetLocationInfo.getNavigation_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, stackedWidgetLocationInfo.getNavigation_url());
        }
        if (!Intrinsics.e(stackedWidgetLocationInfo.getLat(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, stackedWidgetLocationInfo.getLat());
        }
        if (!Intrinsics.e(stackedWidgetLocationInfo.getLong(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, stackedWidgetLocationInfo.getLong());
        }
        if (!Intrinsics.e(stackedWidgetLocationInfo.getLandmark_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, stackedWidgetLocationInfo.getLandmark_name());
        }
        if (stackedWidgetLocationInfo.getCity() != null) {
            iE += StackedWidgetCity.ADAPTER.encodedSizeWithTag(7, stackedWidgetLocationInfo.getCity());
        }
        return !Intrinsics.e(stackedWidgetLocationInfo.getFormatted_address(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(8, stackedWidgetLocationInfo.getFormatted_address()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedWidgetLocationInfo stackedWidgetLocationInfo = (StackedWidgetLocationInfo) obj;
        StackedWidgetCity city = stackedWidgetLocationInfo.getCity();
        return StackedWidgetLocationInfo.a(stackedWidgetLocationInfo, city != null ? StackedWidgetCity.ADAPTER.redact(city) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidgetLocationInfo stackedWidgetLocationInfo = (StackedWidgetLocationInfo) obj;
        reverseProtoWriter.writeBytes(stackedWidgetLocationInfo.unknownFields());
        if (!Intrinsics.e(stackedWidgetLocationInfo.getFormatted_address(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, stackedWidgetLocationInfo.getFormatted_address());
        }
        if (stackedWidgetLocationInfo.getCity() != null) {
            StackedWidgetCity.ADAPTER.encodeWithTag(reverseProtoWriter, 7, stackedWidgetLocationInfo.getCity());
        }
        if (!Intrinsics.e(stackedWidgetLocationInfo.getLandmark_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, stackedWidgetLocationInfo.getLandmark_name());
        }
        if (!Intrinsics.e(stackedWidgetLocationInfo.getLong(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, stackedWidgetLocationInfo.getLong());
        }
        if (!Intrinsics.e(stackedWidgetLocationInfo.getLat(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, stackedWidgetLocationInfo.getLat());
        }
        if (!Intrinsics.e(stackedWidgetLocationInfo.getNavigation_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, stackedWidgetLocationInfo.getNavigation_url());
        }
        if (!Intrinsics.e(stackedWidgetLocationInfo.getAddress(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, stackedWidgetLocationInfo.getAddress());
        }
        if (Intrinsics.e(stackedWidgetLocationInfo.getDistance_string(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, stackedWidgetLocationInfo.getDistance_string());
    }
}
