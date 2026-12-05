package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h7 extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0028. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        boolean zBooleanValue;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        boolean z = false;
        RestaurantBadges restaurantBadgesDecode = null;
        VegOnlyDetails vegOnlyDetailsDecode = null;
        ImageViewToggle imageViewToggleDecode = null;
        Filter filterDecode = null;
        Filter filterDecode2 = null;
        Filter filterDecode3 = null;
        Filter filterDecode4 = null;
        Filter filterDecode5 = null;
        Filter filterDecode6 = null;
        boolean zBooleanValue2 = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            boolean z2 = zBooleanValue2;
            if (iNextTag == -1) {
                return new MenuVegFilterAndBadge(z, z2, restaurantBadgesDecode, arrayList, vegOnlyDetailsDecode, imageViewToggleDecode, filterDecode, filterDecode2, filterDecode3, filterDecode4, filterDecode5, filterDecode6, arrayList2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    zBooleanValue2 = z2;
                    break;
                case 2:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    zBooleanValue = z;
                    break;
                case 3:
                    restaurantBadgesDecode = RestaurantBadges.ADAPTER.decode(protoReader);
                    zBooleanValue2 = z2;
                    zBooleanValue = z;
                    break;
                case 4:
                    arrayList.add(RestaurantAttributes.ADAPTER.decode(protoReader));
                    zBooleanValue = z;
                    zBooleanValue2 = z2;
                    break;
                case 5:
                    vegOnlyDetailsDecode = VegOnlyDetails.ADAPTER.decode(protoReader);
                    zBooleanValue2 = z2;
                    zBooleanValue = z;
                    break;
                case 6:
                    imageViewToggleDecode = ImageViewToggle.ADAPTER.decode(protoReader);
                    zBooleanValue2 = z2;
                    zBooleanValue = z;
                    break;
                case 7:
                    filterDecode = Filter.ADAPTER.decode(protoReader);
                    zBooleanValue2 = z2;
                    zBooleanValue = z;
                    break;
                case 8:
                    filterDecode2 = Filter.ADAPTER.decode(protoReader);
                    zBooleanValue2 = z2;
                    zBooleanValue = z;
                    break;
                case 9:
                    filterDecode3 = Filter.ADAPTER.decode(protoReader);
                    zBooleanValue2 = z2;
                    zBooleanValue = z;
                    break;
                case 10:
                    filterDecode4 = Filter.ADAPTER.decode(protoReader);
                    zBooleanValue2 = z2;
                    zBooleanValue = z;
                    break;
                case 11:
                    filterDecode5 = Filter.ADAPTER.decode(protoReader);
                    zBooleanValue2 = z2;
                    zBooleanValue = z;
                    break;
                case 12:
                    filterDecode6 = Filter.ADAPTER.decode(protoReader);
                    zBooleanValue2 = z2;
                    zBooleanValue = z;
                    break;
                case 13:
                    arrayList2.add(Filter.ADAPTER.decode(protoReader));
                    zBooleanValue = z;
                    zBooleanValue2 = z2;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    zBooleanValue = z;
                    zBooleanValue2 = z2;
                    break;
            }
            z = zBooleanValue;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MenuVegFilterAndBadge menuVegFilterAndBadge = (MenuVegFilterAndBadge) obj;
        if (menuVegFilterAndBadge.getIs_pure_veg()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(menuVegFilterAndBadge.getIs_pure_veg()));
        }
        if (menuVegFilterAndBadge.getIs_pure_non_veg()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(menuVegFilterAndBadge.getIs_pure_non_veg()));
        }
        if (menuVegFilterAndBadge.getBadges() != null) {
            RestaurantBadges.ADAPTER.encodeWithTag(protoWriter, 3, menuVegFilterAndBadge.getBadges());
        }
        RestaurantAttributes.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, menuVegFilterAndBadge.getAttributes());
        if (menuVegFilterAndBadge.getVeg_only_details() != null) {
            VegOnlyDetails.ADAPTER.encodeWithTag(protoWriter, 5, menuVegFilterAndBadge.getVeg_only_details());
        }
        if (menuVegFilterAndBadge.getImage_view_toggle() != null) {
            ImageViewToggle.ADAPTER.encodeWithTag(protoWriter, 6, menuVegFilterAndBadge.getImage_view_toggle());
        }
        if (menuVegFilterAndBadge.getOffers_filter() != null) {
            Filter.ADAPTER.encodeWithTag(protoWriter, 7, menuVegFilterAndBadge.getOffers_filter());
        }
        if (menuVegFilterAndBadge.getTop_rated_filter() != null) {
            Filter.ADAPTER.encodeWithTag(protoWriter, 8, menuVegFilterAndBadge.getTop_rated_filter());
        }
        if (menuVegFilterAndBadge.getKids_category_filter() != null) {
            Filter.ADAPTER.encodeWithTag(protoWriter, 9, menuVegFilterAndBadge.getKids_category_filter());
        }
        if (menuVegFilterAndBadge.getVeg_filter() != null) {
            Filter.ADAPTER.encodeWithTag(protoWriter, 10, menuVegFilterAndBadge.getVeg_filter());
        }
        if (menuVegFilterAndBadge.getNonveg_filter() != null) {
            Filter.ADAPTER.encodeWithTag(protoWriter, 11, menuVegFilterAndBadge.getNonveg_filter());
        }
        if (menuVegFilterAndBadge.getBolt() != null) {
            Filter.ADAPTER.encodeWithTag(protoWriter, 12, menuVegFilterAndBadge.getBolt());
        }
        Filter.ADAPTER.asRepeated().encodeWithTag(protoWriter, 13, menuVegFilterAndBadge.getBxgy_offers_filter());
        protoWriter.writeBytes(menuVegFilterAndBadge.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MenuVegFilterAndBadge menuVegFilterAndBadge = (MenuVegFilterAndBadge) obj;
        int iE = menuVegFilterAndBadge.unknownFields().e();
        if (menuVegFilterAndBadge.getIs_pure_veg()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(menuVegFilterAndBadge.getIs_pure_veg()));
        }
        if (menuVegFilterAndBadge.getIs_pure_non_veg()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(menuVegFilterAndBadge.getIs_pure_non_veg()));
        }
        if (menuVegFilterAndBadge.getBadges() != null) {
            iE += RestaurantBadges.ADAPTER.encodedSizeWithTag(3, menuVegFilterAndBadge.getBadges());
        }
        int iEncodedSizeWithTag = RestaurantAttributes.ADAPTER.asRepeated().encodedSizeWithTag(4, menuVegFilterAndBadge.getAttributes()) + iE;
        if (menuVegFilterAndBadge.getVeg_only_details() != null) {
            iEncodedSizeWithTag += VegOnlyDetails.ADAPTER.encodedSizeWithTag(5, menuVegFilterAndBadge.getVeg_only_details());
        }
        if (menuVegFilterAndBadge.getImage_view_toggle() != null) {
            iEncodedSizeWithTag += ImageViewToggle.ADAPTER.encodedSizeWithTag(6, menuVegFilterAndBadge.getImage_view_toggle());
        }
        if (menuVegFilterAndBadge.getOffers_filter() != null) {
            iEncodedSizeWithTag += Filter.ADAPTER.encodedSizeWithTag(7, menuVegFilterAndBadge.getOffers_filter());
        }
        if (menuVegFilterAndBadge.getTop_rated_filter() != null) {
            iEncodedSizeWithTag += Filter.ADAPTER.encodedSizeWithTag(8, menuVegFilterAndBadge.getTop_rated_filter());
        }
        if (menuVegFilterAndBadge.getKids_category_filter() != null) {
            iEncodedSizeWithTag += Filter.ADAPTER.encodedSizeWithTag(9, menuVegFilterAndBadge.getKids_category_filter());
        }
        if (menuVegFilterAndBadge.getVeg_filter() != null) {
            iEncodedSizeWithTag += Filter.ADAPTER.encodedSizeWithTag(10, menuVegFilterAndBadge.getVeg_filter());
        }
        if (menuVegFilterAndBadge.getNonveg_filter() != null) {
            iEncodedSizeWithTag += Filter.ADAPTER.encodedSizeWithTag(11, menuVegFilterAndBadge.getNonveg_filter());
        }
        if (menuVegFilterAndBadge.getBolt() != null) {
            iEncodedSizeWithTag += Filter.ADAPTER.encodedSizeWithTag(12, menuVegFilterAndBadge.getBolt());
        }
        return Filter.ADAPTER.asRepeated().encodedSizeWithTag(13, menuVegFilterAndBadge.getBxgy_offers_filter()) + iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MenuVegFilterAndBadge menuVegFilterAndBadge = (MenuVegFilterAndBadge) obj;
        RestaurantBadges badges = menuVegFilterAndBadge.getBadges();
        RestaurantBadges restaurantBadgesRedact = badges != null ? RestaurantBadges.ADAPTER.redact(badges) : null;
        List listM256redactElements = Internal.m256redactElements(menuVegFilterAndBadge.getAttributes(), RestaurantAttributes.ADAPTER);
        VegOnlyDetails veg_only_details = menuVegFilterAndBadge.getVeg_only_details();
        VegOnlyDetails vegOnlyDetailsRedact = veg_only_details != null ? VegOnlyDetails.ADAPTER.redact(veg_only_details) : null;
        ImageViewToggle image_view_toggle = menuVegFilterAndBadge.getImage_view_toggle();
        ImageViewToggle imageViewToggleRedact = image_view_toggle != null ? ImageViewToggle.ADAPTER.redact(image_view_toggle) : null;
        Filter offers_filter = menuVegFilterAndBadge.getOffers_filter();
        Filter filterRedact = offers_filter != null ? Filter.ADAPTER.redact(offers_filter) : null;
        Filter top_rated_filter = menuVegFilterAndBadge.getTop_rated_filter();
        Filter filterRedact2 = top_rated_filter != null ? Filter.ADAPTER.redact(top_rated_filter) : null;
        Filter kids_category_filter = menuVegFilterAndBadge.getKids_category_filter();
        Filter filterRedact3 = kids_category_filter != null ? Filter.ADAPTER.redact(kids_category_filter) : null;
        Filter veg_filter = menuVegFilterAndBadge.getVeg_filter();
        Filter filterRedact4 = veg_filter != null ? Filter.ADAPTER.redact(veg_filter) : null;
        Filter nonveg_filter = menuVegFilterAndBadge.getNonveg_filter();
        Filter filterRedact5 = nonveg_filter != null ? Filter.ADAPTER.redact(nonveg_filter) : null;
        Filter bolt = menuVegFilterAndBadge.getBolt();
        return MenuVegFilterAndBadge.a(menuVegFilterAndBadge, restaurantBadgesRedact, listM256redactElements, vegOnlyDetailsRedact, imageViewToggleRedact, filterRedact, filterRedact2, filterRedact3, filterRedact4, filterRedact5, bolt != null ? Filter.ADAPTER.redact(bolt) : null, Internal.m256redactElements(menuVegFilterAndBadge.getBxgy_offers_filter(), Filter.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MenuVegFilterAndBadge menuVegFilterAndBadge = (MenuVegFilterAndBadge) obj;
        reverseProtoWriter.writeBytes(menuVegFilterAndBadge.unknownFields());
        ProtoAdapter<Filter> protoAdapter = Filter.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 13, menuVegFilterAndBadge.getBxgy_offers_filter());
        if (menuVegFilterAndBadge.getBolt() != null) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 12, menuVegFilterAndBadge.getBolt());
        }
        if (menuVegFilterAndBadge.getNonveg_filter() != null) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 11, menuVegFilterAndBadge.getNonveg_filter());
        }
        if (menuVegFilterAndBadge.getVeg_filter() != null) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 10, menuVegFilterAndBadge.getVeg_filter());
        }
        if (menuVegFilterAndBadge.getKids_category_filter() != null) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 9, menuVegFilterAndBadge.getKids_category_filter());
        }
        if (menuVegFilterAndBadge.getTop_rated_filter() != null) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 8, menuVegFilterAndBadge.getTop_rated_filter());
        }
        if (menuVegFilterAndBadge.getOffers_filter() != null) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 7, menuVegFilterAndBadge.getOffers_filter());
        }
        if (menuVegFilterAndBadge.getImage_view_toggle() != null) {
            ImageViewToggle.ADAPTER.encodeWithTag(reverseProtoWriter, 6, menuVegFilterAndBadge.getImage_view_toggle());
        }
        if (menuVegFilterAndBadge.getVeg_only_details() != null) {
            VegOnlyDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 5, menuVegFilterAndBadge.getVeg_only_details());
        }
        RestaurantAttributes.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, menuVegFilterAndBadge.getAttributes());
        if (menuVegFilterAndBadge.getBadges() != null) {
            RestaurantBadges.ADAPTER.encodeWithTag(reverseProtoWriter, 3, menuVegFilterAndBadge.getBadges());
        }
        if (menuVegFilterAndBadge.getIs_pure_non_veg()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(menuVegFilterAndBadge.getIs_pure_non_veg()));
        }
        if (menuVegFilterAndBadge.getIs_pure_veg()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(menuVegFilterAndBadge.getIs_pure_veg()));
        }
    }
}
