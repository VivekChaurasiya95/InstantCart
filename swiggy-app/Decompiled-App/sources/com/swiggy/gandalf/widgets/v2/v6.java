package com.swiggy.gandalf.widgets.v2;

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
public final class v6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        FacetWidget.FacetWidgetType facetWidgetTypeDecode = FacetWidget.FacetWidgetType.FACET_WIDGET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        GradientStyle gradientStyleDecode = null;
        Analytics analyticsDecode = null;
        String strDecode = "";
        FacetWidget.Icon iconDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FacetWidget(arrayList, iconDecode, facetWidgetTypeDecode, gradientStyleDecode, strDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    arrayList.add(FacetWidget.Facet.ADAPTER.decode(protoReader));
                    break;
                case 2:
                    iconDecode = FacetWidget.Icon.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    try {
                        facetWidgetTypeDecode = FacetWidget.FacetWidgetType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 4:
                    gradientStyleDecode = GradientStyle.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FacetWidget facetWidget = (FacetWidget) obj;
        FacetWidget.Facet.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, facetWidget.getFacets());
        if (facetWidget.getIcon() != null) {
            FacetWidget.Icon.ADAPTER.encodeWithTag(protoWriter, 2, facetWidget.getIcon());
        }
        if (!Intrinsics.e(facetWidget.getType(), FacetWidget.FacetWidgetType.FACET_WIDGET_TYPE_INVALID.INSTANCE)) {
            FacetWidget.FacetWidgetType.ADAPTER.encodeWithTag(protoWriter, 3, facetWidget.getType());
        }
        if (facetWidget.getBackground_gradient() != null) {
            GradientStyle.ADAPTER.encodeWithTag(protoWriter, 4, facetWidget.getBackground_gradient());
        }
        if (!Intrinsics.e(facetWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, facetWidget.getWidget_id());
        }
        if (facetWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, facetWidget.getAnalytics());
        }
        protoWriter.writeBytes(facetWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FacetWidget facetWidget = (FacetWidget) obj;
        int iEncodedSizeWithTag = FacetWidget.Facet.ADAPTER.asRepeated().encodedSizeWithTag(1, facetWidget.getFacets()) + facetWidget.unknownFields().e();
        if (facetWidget.getIcon() != null) {
            iEncodedSizeWithTag += FacetWidget.Icon.ADAPTER.encodedSizeWithTag(2, facetWidget.getIcon());
        }
        if (!Intrinsics.e(facetWidget.getType(), FacetWidget.FacetWidgetType.FACET_WIDGET_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += FacetWidget.FacetWidgetType.ADAPTER.encodedSizeWithTag(3, facetWidget.getType());
        }
        if (facetWidget.getBackground_gradient() != null) {
            iEncodedSizeWithTag += GradientStyle.ADAPTER.encodedSizeWithTag(4, facetWidget.getBackground_gradient());
        }
        if (!Intrinsics.e(facetWidget.getWidget_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(5, facetWidget.getWidget_id());
        }
        return facetWidget.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(6, facetWidget.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FacetWidget facetWidget = (FacetWidget) obj;
        List listM256redactElements = Internal.m256redactElements(facetWidget.getFacets(), FacetWidget.Facet.ADAPTER);
        FacetWidget.Icon icon = facetWidget.getIcon();
        FacetWidget.Icon iconRedact = icon != null ? FacetWidget.Icon.ADAPTER.redact(icon) : null;
        GradientStyle background_gradient = facetWidget.getBackground_gradient();
        GradientStyle gradientStyleRedact = background_gradient != null ? GradientStyle.ADAPTER.redact(background_gradient) : null;
        Analytics analytics = facetWidget.getAnalytics();
        return FacetWidget.a(facetWidget, listM256redactElements, iconRedact, gradientStyleRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FacetWidget facetWidget = (FacetWidget) obj;
        reverseProtoWriter.writeBytes(facetWidget.unknownFields());
        if (facetWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, facetWidget.getAnalytics());
        }
        if (!Intrinsics.e(facetWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, facetWidget.getWidget_id());
        }
        if (facetWidget.getBackground_gradient() != null) {
            GradientStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, facetWidget.getBackground_gradient());
        }
        if (!Intrinsics.e(facetWidget.getType(), FacetWidget.FacetWidgetType.FACET_WIDGET_TYPE_INVALID.INSTANCE)) {
            FacetWidget.FacetWidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, facetWidget.getType());
        }
        if (facetWidget.getIcon() != null) {
            FacetWidget.Icon.ADAPTER.encodeWithTag(reverseProtoWriter, 2, facetWidget.getIcon());
        }
        FacetWidget.Facet.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, facetWidget.getFacets());
    }
}
