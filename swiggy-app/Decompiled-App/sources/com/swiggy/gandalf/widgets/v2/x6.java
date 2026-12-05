package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FacetWidget.Type.TYPE_INVALID type_invalid = FacetWidget.Type.TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        int iIntValue = 0;
        Analytics analyticsDecode = null;
        CornerRadius cornerRadiusDecode = null;
        FacetWidget.Type typeDecode = type_invalid;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FacetWidget.FacetInfo(strDecode6, strDecode7, zBooleanValue, strDecode, strDecode2, analyticsDecode, zBooleanValue2, zBooleanValue3, typeDecode, strDecode3, cornerRadiusDecode, strDecode4, strDecode5, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 2:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 3:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    continue;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 6:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    continue;
                case 7:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    continue;
                case 8:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    continue;
                case 9:
                    try {
                        typeDecode = FacetWidget.Type.ADAPTER.decode(protoReader);
                        continue;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        typeDecode = typeDecode;
                        strDecode6 = strDecode6;
                        strDecode7 = strDecode7;
                    }
                    break;
                case 10:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 11:
                    cornerRadiusDecode = CornerRadius.ADAPTER.decode(protoReader);
                    continue;
                case 12:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 13:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 14:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    continue;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            typeDecode = typeDecode;
            strDecode6 = strDecode6;
            strDecode7 = strDecode7;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FacetWidget.FacetInfo facetInfo = (FacetWidget.FacetInfo) obj;
        if (!Intrinsics.e(facetInfo.getLabel(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, facetInfo.getLabel());
        }
        if (!Intrinsics.e(facetInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, facetInfo.getId());
        }
        if (facetInfo.getSelected()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(facetInfo.getSelected()));
        }
        if (!Intrinsics.e(facetInfo.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, facetInfo.getDescription());
        }
        if (!Intrinsics.e(facetInfo.getOperator_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, facetInfo.getOperator_());
        }
        if (facetInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, facetInfo.getAnalytics());
        }
        if (facetInfo.getQuick_selectable()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 7, Boolean.valueOf(facetInfo.getQuick_selectable()));
        }
        if (facetInfo.getOpen_filter()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, Boolean.valueOf(facetInfo.getOpen_filter()));
        }
        if (!Intrinsics.e(facetInfo.getType(), FacetWidget.Type.TYPE_INVALID.INSTANCE)) {
            FacetWidget.Type.ADAPTER.encodeWithTag(protoWriter, 9, facetInfo.getType());
        }
        if (!Intrinsics.e(facetInfo.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, facetInfo.getIcon());
        }
        if (facetInfo.getCorner_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(protoWriter, 11, facetInfo.getCorner_radius());
        }
        if (!Intrinsics.e(facetInfo.getSelected_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, facetInfo.getSelected_icon());
        }
        if (!Intrinsics.e(facetInfo.getUnselected_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, facetInfo.getUnselected_background_color());
        }
        if (facetInfo.getRanking() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 14, Integer.valueOf(facetInfo.getRanking()));
        }
        protoWriter.writeBytes(facetInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FacetWidget.FacetInfo facetInfo = (FacetWidget.FacetInfo) obj;
        int iE = facetInfo.unknownFields().e();
        if (!Intrinsics.e(facetInfo.getLabel(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, facetInfo.getLabel());
        }
        if (!Intrinsics.e(facetInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, facetInfo.getId());
        }
        if (facetInfo.getSelected()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(facetInfo.getSelected()));
        }
        if (!Intrinsics.e(facetInfo.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, facetInfo.getDescription());
        }
        if (!Intrinsics.e(facetInfo.getOperator_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, facetInfo.getOperator_());
        }
        if (facetInfo.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(6, facetInfo.getAnalytics());
        }
        if (facetInfo.getQuick_selectable()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(7, Boolean.valueOf(facetInfo.getQuick_selectable()));
        }
        if (facetInfo.getOpen_filter()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(facetInfo.getOpen_filter()));
        }
        if (!Intrinsics.e(facetInfo.getType(), FacetWidget.Type.TYPE_INVALID.INSTANCE)) {
            iE += FacetWidget.Type.ADAPTER.encodedSizeWithTag(9, facetInfo.getType());
        }
        if (!Intrinsics.e(facetInfo.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, facetInfo.getIcon());
        }
        if (facetInfo.getCorner_radius() != null) {
            iE += CornerRadius.ADAPTER.encodedSizeWithTag(11, facetInfo.getCorner_radius());
        }
        if (!Intrinsics.e(facetInfo.getSelected_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(12, facetInfo.getSelected_icon());
        }
        if (!Intrinsics.e(facetInfo.getUnselected_background_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(13, facetInfo.getUnselected_background_color());
        }
        return facetInfo.getRanking() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(14, Integer.valueOf(facetInfo.getRanking())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FacetWidget.FacetInfo facetInfo = (FacetWidget.FacetInfo) obj;
        Analytics analytics = facetInfo.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        CornerRadius corner_radius = facetInfo.getCorner_radius();
        return FacetWidget.FacetInfo.a(facetInfo, analyticsRedact, corner_radius != null ? CornerRadius.ADAPTER.redact(corner_radius) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FacetWidget.FacetInfo facetInfo = (FacetWidget.FacetInfo) obj;
        reverseProtoWriter.writeBytes(facetInfo.unknownFields());
        if (facetInfo.getRanking() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 14, Integer.valueOf(facetInfo.getRanking()));
        }
        if (!Intrinsics.e(facetInfo.getUnselected_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, facetInfo.getUnselected_background_color());
        }
        if (!Intrinsics.e(facetInfo.getSelected_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, facetInfo.getSelected_icon());
        }
        if (facetInfo.getCorner_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 11, facetInfo.getCorner_radius());
        }
        if (!Intrinsics.e(facetInfo.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, facetInfo.getIcon());
        }
        if (!Intrinsics.e(facetInfo.getType(), FacetWidget.Type.TYPE_INVALID.INSTANCE)) {
            FacetWidget.Type.ADAPTER.encodeWithTag(reverseProtoWriter, 9, facetInfo.getType());
        }
        if (facetInfo.getOpen_filter()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 8, Boolean.valueOf(facetInfo.getOpen_filter()));
        }
        if (facetInfo.getQuick_selectable()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 7, Boolean.valueOf(facetInfo.getQuick_selectable()));
        }
        if (facetInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, facetInfo.getAnalytics());
        }
        if (!Intrinsics.e(facetInfo.getOperator_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, facetInfo.getOperator_());
        }
        if (!Intrinsics.e(facetInfo.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, facetInfo.getDescription());
        }
        if (facetInfo.getSelected()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(facetInfo.getSelected()));
        }
        if (!Intrinsics.e(facetInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, facetInfo.getId());
        }
        if (Intrinsics.e(facetInfo.getLabel(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, facetInfo.getLabel());
    }
}
