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
public final class ze extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        MenuImages.MenuImagesType menuImagesTypeDecode = MenuImages.MenuImagesType.MENU_IMAGES_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        Cta ctaDecode = null;
        Cta ctaDecode2 = null;
        Analytics analyticsDecode = null;
        Layout.Theme themeDecode = null;
        ContainerStyle containerStyleDecode = null;
        ScrollAnchor scrollAnchorDecode = null;
        String strDecode5 = strDecode4;
        while (true) {
            MenuImages.MenuImagesType menuImagesType = menuImagesTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MenuImages(strDecode5, strDecode, strDecode2, arrayList, strDecode3, ctaDecode, strDecode4, ctaDecode2, analyticsDecode, themeDecode, containerStyleDecode, scrollAnchorDecode, menuImagesType, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    menuImagesTypeDecode = menuImagesType;
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    menuImagesTypeDecode = menuImagesType;
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    menuImagesTypeDecode = menuImagesType;
                    break;
                case 4:
                    arrayList.add(MediaCard.ADAPTER.decode(protoReader));
                    menuImagesTypeDecode = menuImagesType;
                    strDecode5 = strDecode5;
                    strDecode = strDecode;
                    strDecode2 = strDecode2;
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    menuImagesTypeDecode = menuImagesType;
                    break;
                case 6:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    menuImagesTypeDecode = menuImagesType;
                    break;
                case 7:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    menuImagesTypeDecode = menuImagesType;
                    break;
                case 8:
                    ctaDecode2 = Cta.ADAPTER.decode(protoReader);
                    menuImagesTypeDecode = menuImagesType;
                    break;
                case 9:
                default:
                    protoReader.readUnknownField(iNextTag);
                    menuImagesTypeDecode = menuImagesType;
                    strDecode5 = strDecode5;
                    strDecode = strDecode;
                    strDecode2 = strDecode2;
                    break;
                case 10:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    menuImagesTypeDecode = menuImagesType;
                    break;
                case 11:
                    themeDecode = Layout.Theme.ADAPTER.decode(protoReader);
                    menuImagesTypeDecode = menuImagesType;
                    break;
                case 12:
                    containerStyleDecode = ContainerStyle.ADAPTER.decode(protoReader);
                    menuImagesTypeDecode = menuImagesType;
                    break;
                case 13:
                    scrollAnchorDecode = ScrollAnchor.ADAPTER.decode(protoReader);
                    menuImagesTypeDecode = menuImagesType;
                    break;
                case 14:
                    try {
                        menuImagesTypeDecode = MenuImages.MenuImagesType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        menuImagesTypeDecode = menuImagesType;
                        strDecode5 = strDecode5;
                        strDecode = strDecode;
                        strDecode2 = strDecode2;
                    }
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MenuImages menuImages = (MenuImages) obj;
        if (!Intrinsics.e(menuImages.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, menuImages.getTitle());
        }
        if (!Intrinsics.e(menuImages.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, menuImages.getDescription());
        }
        if (!Intrinsics.e(menuImages.getRestaurant_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, menuImages.getRestaurant_name());
        }
        MediaCard.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, menuImages.getMedia_cards());
        if (!Intrinsics.e(menuImages.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, menuImages.getTheme());
        }
        if (menuImages.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 6, menuImages.getCta());
        }
        if (!Intrinsics.e(menuImages.getBg_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, menuImages.getBg_image());
        }
        if (menuImages.getSearch_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 8, menuImages.getSearch_cta());
        }
        if (menuImages.getAnalytics_info() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 10, menuImages.getAnalytics_info());
        }
        if (menuImages.getWidget_theme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(protoWriter, 11, menuImages.getWidget_theme());
        }
        if (menuImages.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 12, menuImages.getContainer_style());
        }
        if (menuImages.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(protoWriter, 13, menuImages.getScroll_anchor());
        }
        if (!Intrinsics.e(menuImages.getType(), MenuImages.MenuImagesType.MENU_IMAGES_TYPE_INVALID.INSTANCE)) {
            MenuImages.MenuImagesType.ADAPTER.encodeWithTag(protoWriter, 14, menuImages.getType());
        }
        protoWriter.writeBytes(menuImages.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MenuImages menuImages = (MenuImages) obj;
        int iE = menuImages.unknownFields().e();
        if (!Intrinsics.e(menuImages.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, menuImages.getTitle());
        }
        if (!Intrinsics.e(menuImages.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, menuImages.getDescription());
        }
        if (!Intrinsics.e(menuImages.getRestaurant_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, menuImages.getRestaurant_name());
        }
        int iEncodedSizeWithTag = MediaCard.ADAPTER.asRepeated().encodedSizeWithTag(4, menuImages.getMedia_cards()) + iE;
        if (!Intrinsics.e(menuImages.getTheme(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(5, menuImages.getTheme());
        }
        if (menuImages.getCta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(6, menuImages.getCta());
        }
        if (!Intrinsics.e(menuImages.getBg_image(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, menuImages.getBg_image());
        }
        if (menuImages.getSearch_cta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(8, menuImages.getSearch_cta());
        }
        if (menuImages.getAnalytics_info() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(10, menuImages.getAnalytics_info());
        }
        if (menuImages.getWidget_theme() != null) {
            iEncodedSizeWithTag += Layout.Theme.ADAPTER.encodedSizeWithTag(11, menuImages.getWidget_theme());
        }
        if (menuImages.getContainer_style() != null) {
            iEncodedSizeWithTag += ContainerStyle.ADAPTER.encodedSizeWithTag(12, menuImages.getContainer_style());
        }
        if (menuImages.getScroll_anchor() != null) {
            iEncodedSizeWithTag += ScrollAnchor.ADAPTER.encodedSizeWithTag(13, menuImages.getScroll_anchor());
        }
        return !Intrinsics.e(menuImages.getType(), MenuImages.MenuImagesType.MENU_IMAGES_TYPE_INVALID.INSTANCE) ? MenuImages.MenuImagesType.ADAPTER.encodedSizeWithTag(14, menuImages.getType()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MenuImages menuImages = (MenuImages) obj;
        List listM256redactElements = Internal.m256redactElements(menuImages.getMedia_cards(), MediaCard.ADAPTER);
        Cta cta = menuImages.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Cta search_cta = menuImages.getSearch_cta();
        Cta ctaRedact2 = search_cta != null ? Cta.ADAPTER.redact(search_cta) : null;
        Analytics analytics_info = menuImages.getAnalytics_info();
        Analytics analyticsRedact = analytics_info != null ? Analytics.ADAPTER.redact(analytics_info) : null;
        Layout.Theme widget_theme = menuImages.getWidget_theme();
        Layout.Theme themeRedact = widget_theme != null ? Layout.Theme.ADAPTER.redact(widget_theme) : null;
        ContainerStyle container_style = menuImages.getContainer_style();
        ContainerStyle containerStyleRedact = container_style != null ? ContainerStyle.ADAPTER.redact(container_style) : null;
        ScrollAnchor scroll_anchor = menuImages.getScroll_anchor();
        return MenuImages.a(menuImages, listM256redactElements, ctaRedact, ctaRedact2, analyticsRedact, themeRedact, containerStyleRedact, scroll_anchor != null ? ScrollAnchor.ADAPTER.redact(scroll_anchor) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MenuImages menuImages = (MenuImages) obj;
        reverseProtoWriter.writeBytes(menuImages.unknownFields());
        if (!Intrinsics.e(menuImages.getType(), MenuImages.MenuImagesType.MENU_IMAGES_TYPE_INVALID.INSTANCE)) {
            MenuImages.MenuImagesType.ADAPTER.encodeWithTag(reverseProtoWriter, 14, menuImages.getType());
        }
        if (menuImages.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(reverseProtoWriter, 13, menuImages.getScroll_anchor());
        }
        if (menuImages.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 12, menuImages.getContainer_style());
        }
        if (menuImages.getWidget_theme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(reverseProtoWriter, 11, menuImages.getWidget_theme());
        }
        if (menuImages.getAnalytics_info() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 10, menuImages.getAnalytics_info());
        }
        if (menuImages.getSearch_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 8, menuImages.getSearch_cta());
        }
        if (!Intrinsics.e(menuImages.getBg_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, menuImages.getBg_image());
        }
        if (menuImages.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 6, menuImages.getCta());
        }
        if (!Intrinsics.e(menuImages.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, menuImages.getTheme());
        }
        MediaCard.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, menuImages.getMedia_cards());
        if (!Intrinsics.e(menuImages.getRestaurant_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, menuImages.getRestaurant_name());
        }
        if (!Intrinsics.e(menuImages.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, menuImages.getDescription());
        }
        if (Intrinsics.e(menuImages.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, menuImages.getTitle());
    }
}
