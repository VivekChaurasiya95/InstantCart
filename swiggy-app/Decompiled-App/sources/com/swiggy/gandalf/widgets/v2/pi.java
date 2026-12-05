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
public final class pi extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        AnimationType animationType;
        ViewType viewType;
        String str;
        ArrayList arrayList = new ArrayList();
        FacetSelectionBehaviour facetSelectionBehaviourDecode = FacetSelectionBehaviour.FACET_SELECTION_BEHAVIOUR_INVALID.INSTANCE;
        AnimationType.ANIMATION_TYPE_INVALID animation_type_invalid = AnimationType.ANIMATION_TYPE_INVALID.INSTANCE;
        ViewType.VIEW_TYPE_INVALID view_type_invalid = ViewType.VIEW_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Layout.Theme themeDecode = null;
        float fFloatValue = 0.0f;
        long jLongValue = 0;
        boolean zBooleanValue = false;
        String strDecode = "";
        Layout.Theme themeDecode2 = null;
        Padding paddingDecode = null;
        PrimaryFacetWidget.VegModeFacet vegModeFacetDecode = null;
        PrimaryFacetWidget.SeeAllFacet seeAllFacetDecode = null;
        ViewType viewTypeDecode = view_type_invalid;
        AnimationType animationTypeDecode = animation_type_invalid;
        while (true) {
            FacetSelectionBehaviour facetSelectionBehaviour = facetSelectionBehaviourDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PrimaryFacetWidget(arrayList, strDecode, themeDecode2, paddingDecode, vegModeFacetDecode, fFloatValue, facetSelectionBehaviour, animationTypeDecode, jLongValue, seeAllFacetDecode, themeDecode, viewTypeDecode, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    animationType = animationTypeDecode;
                    viewType = viewTypeDecode;
                    str = strDecode;
                    arrayList.add(PrimaryFacetWidget.PrimaryFacet.ADAPTER.decode(protoReader));
                    facetSelectionBehaviourDecode = facetSelectionBehaviour;
                    animationTypeDecode = animationType;
                    strDecode = str;
                    viewTypeDecode = viewType;
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    facetSelectionBehaviourDecode = facetSelectionBehaviour;
                    break;
                case 3:
                    themeDecode2 = Layout.Theme.ADAPTER.decode(protoReader);
                    facetSelectionBehaviourDecode = facetSelectionBehaviour;
                    break;
                case 4:
                    paddingDecode = Padding.ADAPTER.decode(protoReader);
                    facetSelectionBehaviourDecode = facetSelectionBehaviour;
                    break;
                case 5:
                    vegModeFacetDecode = PrimaryFacetWidget.VegModeFacet.ADAPTER.decode(protoReader);
                    facetSelectionBehaviourDecode = facetSelectionBehaviour;
                    break;
                case 6:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    facetSelectionBehaviourDecode = facetSelectionBehaviour;
                    break;
                case 7:
                    animationType = animationTypeDecode;
                    viewType = viewTypeDecode;
                    str = strDecode;
                    try {
                        facetSelectionBehaviourDecode = FacetSelectionBehaviour.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        facetSelectionBehaviourDecode = facetSelectionBehaviour;
                    }
                    animationTypeDecode = animationType;
                    strDecode = str;
                    viewTypeDecode = viewType;
                    break;
                case 8:
                    animationType = animationTypeDecode;
                    viewType = viewTypeDecode;
                    str = strDecode;
                    try {
                        animationTypeDecode = AnimationType.ADAPTER.decode(protoReader);
                        strDecode = str;
                        viewTypeDecode = viewType;
                        facetSelectionBehaviourDecode = facetSelectionBehaviour;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        facetSelectionBehaviourDecode = facetSelectionBehaviour;
                        animationTypeDecode = animationType;
                        strDecode = str;
                        viewTypeDecode = viewType;
                    }
                    break;
                case 9:
                    facetSelectionBehaviourDecode = facetSelectionBehaviour;
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    animationTypeDecode = animationTypeDecode;
                    break;
                case 10:
                    seeAllFacetDecode = PrimaryFacetWidget.SeeAllFacet.ADAPTER.decode(protoReader);
                    facetSelectionBehaviourDecode = facetSelectionBehaviour;
                    break;
                case 11:
                    themeDecode = Layout.Theme.ADAPTER.decode(protoReader);
                    facetSelectionBehaviourDecode = facetSelectionBehaviour;
                    break;
                case 12:
                    try {
                        viewTypeDecode = ViewType.ADAPTER.decode(protoReader);
                        facetSelectionBehaviourDecode = facetSelectionBehaviour;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                        animationType = animationTypeDecode;
                        viewType = viewTypeDecode;
                        str = strDecode;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                        facetSelectionBehaviourDecode = facetSelectionBehaviour;
                        animationTypeDecode = animationType;
                        strDecode = str;
                        viewTypeDecode = viewType;
                    }
                    break;
                case 13:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    facetSelectionBehaviourDecode = facetSelectionBehaviour;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    animationType = animationTypeDecode;
                    viewType = viewTypeDecode;
                    str = strDecode;
                    facetSelectionBehaviourDecode = facetSelectionBehaviour;
                    animationTypeDecode = animationType;
                    strDecode = str;
                    viewTypeDecode = viewType;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PrimaryFacetWidget primaryFacetWidget = (PrimaryFacetWidget) obj;
        PrimaryFacetWidget.PrimaryFacet.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, primaryFacetWidget.getFacets());
        if (!Intrinsics.e(primaryFacetWidget.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, primaryFacetWidget.getId());
        }
        if (primaryFacetWidget.getWidget_theme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(protoWriter, 3, primaryFacetWidget.getWidget_theme());
        }
        if (primaryFacetWidget.getWidget_padding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 4, primaryFacetWidget.getWidget_padding());
        }
        if (primaryFacetWidget.getVeg_mode_facet() != null) {
            PrimaryFacetWidget.VegModeFacet.ADAPTER.encodeWithTag(protoWriter, 5, primaryFacetWidget.getVeg_mode_facet());
        }
        if (!Float.valueOf(primaryFacetWidget.getItem_spacing()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 6, Float.valueOf(primaryFacetWidget.getItem_spacing()));
        }
        if (!Intrinsics.e(primaryFacetWidget.getSelection_behaviour(), FacetSelectionBehaviour.FACET_SELECTION_BEHAVIOUR_INVALID.INSTANCE)) {
            FacetSelectionBehaviour.ADAPTER.encodeWithTag(protoWriter, 7, primaryFacetWidget.getSelection_behaviour());
        }
        if (!Intrinsics.e(primaryFacetWidget.getAnimation_type(), AnimationType.ANIMATION_TYPE_INVALID.INSTANCE)) {
            AnimationType.ADAPTER.encodeWithTag(protoWriter, 8, primaryFacetWidget.getAnimation_type());
        }
        if (primaryFacetWidget.getHorizontal_facet_threshold() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 9, Long.valueOf(primaryFacetWidget.getHorizontal_facet_threshold()));
        }
        if (primaryFacetWidget.getSee_all_facet() != null) {
            PrimaryFacetWidget.SeeAllFacet.ADAPTER.encodeWithTag(protoWriter, 10, primaryFacetWidget.getSee_all_facet());
        }
        if (primaryFacetWidget.getFacet_theme_selected() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(protoWriter, 11, primaryFacetWidget.getFacet_theme_selected());
        }
        if (!Intrinsics.e(primaryFacetWidget.getView_type(), ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            ViewType.ADAPTER.encodeWithTag(protoWriter, 12, primaryFacetWidget.getView_type());
        }
        if (primaryFacetWidget.getHide_navigation_tabs()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 13, Boolean.valueOf(primaryFacetWidget.getHide_navigation_tabs()));
        }
        protoWriter.writeBytes(primaryFacetWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PrimaryFacetWidget primaryFacetWidget = (PrimaryFacetWidget) obj;
        int iEncodedSizeWithTag = PrimaryFacetWidget.PrimaryFacet.ADAPTER.asRepeated().encodedSizeWithTag(1, primaryFacetWidget.getFacets()) + primaryFacetWidget.unknownFields().e();
        if (!Intrinsics.e(primaryFacetWidget.getId(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(2, primaryFacetWidget.getId());
        }
        if (primaryFacetWidget.getWidget_theme() != null) {
            iEncodedSizeWithTag += Layout.Theme.ADAPTER.encodedSizeWithTag(3, primaryFacetWidget.getWidget_theme());
        }
        if (primaryFacetWidget.getWidget_padding() != null) {
            iEncodedSizeWithTag += Padding.ADAPTER.encodedSizeWithTag(4, primaryFacetWidget.getWidget_padding());
        }
        if (primaryFacetWidget.getVeg_mode_facet() != null) {
            iEncodedSizeWithTag += PrimaryFacetWidget.VegModeFacet.ADAPTER.encodedSizeWithTag(5, primaryFacetWidget.getVeg_mode_facet());
        }
        if (!Float.valueOf(primaryFacetWidget.getItem_spacing()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iEncodedSizeWithTag += ProtoAdapter.FLOAT.encodedSizeWithTag(6, Float.valueOf(primaryFacetWidget.getItem_spacing()));
        }
        if (!Intrinsics.e(primaryFacetWidget.getSelection_behaviour(), FacetSelectionBehaviour.FACET_SELECTION_BEHAVIOUR_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += FacetSelectionBehaviour.ADAPTER.encodedSizeWithTag(7, primaryFacetWidget.getSelection_behaviour());
        }
        if (!Intrinsics.e(primaryFacetWidget.getAnimation_type(), AnimationType.ANIMATION_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += AnimationType.ADAPTER.encodedSizeWithTag(8, primaryFacetWidget.getAnimation_type());
        }
        if (primaryFacetWidget.getHorizontal_facet_threshold() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT64.encodedSizeWithTag(9, Long.valueOf(primaryFacetWidget.getHorizontal_facet_threshold()));
        }
        if (primaryFacetWidget.getSee_all_facet() != null) {
            iEncodedSizeWithTag += PrimaryFacetWidget.SeeAllFacet.ADAPTER.encodedSizeWithTag(10, primaryFacetWidget.getSee_all_facet());
        }
        if (primaryFacetWidget.getFacet_theme_selected() != null) {
            iEncodedSizeWithTag += Layout.Theme.ADAPTER.encodedSizeWithTag(11, primaryFacetWidget.getFacet_theme_selected());
        }
        if (!Intrinsics.e(primaryFacetWidget.getView_type(), ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += ViewType.ADAPTER.encodedSizeWithTag(12, primaryFacetWidget.getView_type());
        }
        return primaryFacetWidget.getHide_navigation_tabs() ? ProtoAdapter.BOOL.encodedSizeWithTag(13, Boolean.valueOf(primaryFacetWidget.getHide_navigation_tabs())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PrimaryFacetWidget primaryFacetWidget = (PrimaryFacetWidget) obj;
        List listM256redactElements = Internal.m256redactElements(primaryFacetWidget.getFacets(), PrimaryFacetWidget.PrimaryFacet.ADAPTER);
        Layout.Theme widget_theme = primaryFacetWidget.getWidget_theme();
        Layout.Theme themeRedact = widget_theme != null ? Layout.Theme.ADAPTER.redact(widget_theme) : null;
        Padding widget_padding = primaryFacetWidget.getWidget_padding();
        Padding paddingRedact = widget_padding != null ? Padding.ADAPTER.redact(widget_padding) : null;
        PrimaryFacetWidget.VegModeFacet veg_mode_facet = primaryFacetWidget.getVeg_mode_facet();
        PrimaryFacetWidget.VegModeFacet vegModeFacetRedact = veg_mode_facet != null ? PrimaryFacetWidget.VegModeFacet.ADAPTER.redact(veg_mode_facet) : null;
        PrimaryFacetWidget.SeeAllFacet see_all_facet = primaryFacetWidget.getSee_all_facet();
        PrimaryFacetWidget.SeeAllFacet seeAllFacetRedact = see_all_facet != null ? PrimaryFacetWidget.SeeAllFacet.ADAPTER.redact(see_all_facet) : null;
        Layout.Theme facet_theme_selected = primaryFacetWidget.getFacet_theme_selected();
        return PrimaryFacetWidget.a(primaryFacetWidget, listM256redactElements, themeRedact, paddingRedact, vegModeFacetRedact, seeAllFacetRedact, facet_theme_selected != null ? Layout.Theme.ADAPTER.redact(facet_theme_selected) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PrimaryFacetWidget primaryFacetWidget = (PrimaryFacetWidget) obj;
        reverseProtoWriter.writeBytes(primaryFacetWidget.unknownFields());
        if (primaryFacetWidget.getHide_navigation_tabs()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 13, Boolean.valueOf(primaryFacetWidget.getHide_navigation_tabs()));
        }
        if (!Intrinsics.e(primaryFacetWidget.getView_type(), ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            ViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 12, primaryFacetWidget.getView_type());
        }
        if (primaryFacetWidget.getFacet_theme_selected() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(reverseProtoWriter, 11, primaryFacetWidget.getFacet_theme_selected());
        }
        if (primaryFacetWidget.getSee_all_facet() != null) {
            PrimaryFacetWidget.SeeAllFacet.ADAPTER.encodeWithTag(reverseProtoWriter, 10, primaryFacetWidget.getSee_all_facet());
        }
        if (primaryFacetWidget.getHorizontal_facet_threshold() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 9, Long.valueOf(primaryFacetWidget.getHorizontal_facet_threshold()));
        }
        if (!Intrinsics.e(primaryFacetWidget.getAnimation_type(), AnimationType.ANIMATION_TYPE_INVALID.INSTANCE)) {
            AnimationType.ADAPTER.encodeWithTag(reverseProtoWriter, 8, primaryFacetWidget.getAnimation_type());
        }
        if (!Intrinsics.e(primaryFacetWidget.getSelection_behaviour(), FacetSelectionBehaviour.FACET_SELECTION_BEHAVIOUR_INVALID.INSTANCE)) {
            FacetSelectionBehaviour.ADAPTER.encodeWithTag(reverseProtoWriter, 7, primaryFacetWidget.getSelection_behaviour());
        }
        if (!Float.valueOf(primaryFacetWidget.getItem_spacing()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 6, Float.valueOf(primaryFacetWidget.getItem_spacing()));
        }
        if (primaryFacetWidget.getVeg_mode_facet() != null) {
            PrimaryFacetWidget.VegModeFacet.ADAPTER.encodeWithTag(reverseProtoWriter, 5, primaryFacetWidget.getVeg_mode_facet());
        }
        if (primaryFacetWidget.getWidget_padding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 4, primaryFacetWidget.getWidget_padding());
        }
        if (primaryFacetWidget.getWidget_theme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(reverseProtoWriter, 3, primaryFacetWidget.getWidget_theme());
        }
        if (!Intrinsics.e(primaryFacetWidget.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, primaryFacetWidget.getId());
        }
        PrimaryFacetWidget.PrimaryFacet.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, primaryFacetWidget.getFacets());
    }
}
