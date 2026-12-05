package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        ExpansionCta expansionCtaDecode = null;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestaurantCollection(strDecode, strDecode6, arrayList, ctaDecode, strDecode2, strDecode3, analyticsDecode, strDecode4, strDecode5, expansionCtaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    arrayList.add(Restaurant.ADAPTER.decode(protoReader));
                    break;
                case 4:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 5:
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
                case 6:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 10:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 11:
                    expansionCtaDecode = ExpansionCta.ADAPTER.decode(protoReader);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RestaurantCollection restaurantCollection = (RestaurantCollection) obj;
        if (!Intrinsics.e(restaurantCollection.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, restaurantCollection.getTitle());
        }
        if (!Intrinsics.e(restaurantCollection.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, restaurantCollection.getSub_title());
        }
        Restaurant.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, restaurantCollection.getRestaurants());
        if (restaurantCollection.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, restaurantCollection.getCta());
        }
        if (!Intrinsics.e(restaurantCollection.getHeader_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, restaurantCollection.getHeader_image_id());
        }
        if (!Intrinsics.e(restaurantCollection.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, restaurantCollection.getId());
        }
        if (restaurantCollection.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 8, restaurantCollection.getAnalytics());
        }
        if (!Intrinsics.e(restaurantCollection.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, restaurantCollection.getTheme());
        }
        if (!Intrinsics.e(restaurantCollection.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, restaurantCollection.getWidget_id());
        }
        if (restaurantCollection.getExpansion_cta() != null) {
            ExpansionCta.ADAPTER.encodeWithTag(protoWriter, 11, restaurantCollection.getExpansion_cta());
        }
        protoWriter.writeBytes(restaurantCollection.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantCollection restaurantCollection = (RestaurantCollection) obj;
        int iE = restaurantCollection.unknownFields().e();
        if (!Intrinsics.e(restaurantCollection.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, restaurantCollection.getTitle());
        }
        if (!Intrinsics.e(restaurantCollection.getSub_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, restaurantCollection.getSub_title());
        }
        int iEncodedSizeWithTag = Restaurant.ADAPTER.asRepeated().encodedSizeWithTag(3, restaurantCollection.getRestaurants()) + iE;
        if (restaurantCollection.getCta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(4, restaurantCollection.getCta());
        }
        if (!Intrinsics.e(restaurantCollection.getHeader_image_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(6, restaurantCollection.getHeader_image_id());
        }
        if (!Intrinsics.e(restaurantCollection.getId(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, restaurantCollection.getId());
        }
        if (restaurantCollection.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(8, restaurantCollection.getAnalytics());
        }
        if (!Intrinsics.e(restaurantCollection.getTheme(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(9, restaurantCollection.getTheme());
        }
        if (!Intrinsics.e(restaurantCollection.getWidget_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(10, restaurantCollection.getWidget_id());
        }
        return restaurantCollection.getExpansion_cta() != null ? ExpansionCta.ADAPTER.encodedSizeWithTag(11, restaurantCollection.getExpansion_cta()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RestaurantCollection restaurantCollection = (RestaurantCollection) obj;
        List listM256redactElements = Internal.m256redactElements(restaurantCollection.getRestaurants(), Restaurant.ADAPTER);
        Cta cta = restaurantCollection.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = restaurantCollection.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        ExpansionCta expansion_cta = restaurantCollection.getExpansion_cta();
        return RestaurantCollection.a(restaurantCollection, listM256redactElements, ctaRedact, analyticsRedact, expansion_cta != null ? ExpansionCta.ADAPTER.redact(expansion_cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantCollection restaurantCollection = (RestaurantCollection) obj;
        reverseProtoWriter.writeBytes(restaurantCollection.unknownFields());
        if (restaurantCollection.getExpansion_cta() != null) {
            ExpansionCta.ADAPTER.encodeWithTag(reverseProtoWriter, 11, restaurantCollection.getExpansion_cta());
        }
        if (!Intrinsics.e(restaurantCollection.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, restaurantCollection.getWidget_id());
        }
        if (!Intrinsics.e(restaurantCollection.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, restaurantCollection.getTheme());
        }
        if (restaurantCollection.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 8, restaurantCollection.getAnalytics());
        }
        if (!Intrinsics.e(restaurantCollection.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, restaurantCollection.getId());
        }
        if (!Intrinsics.e(restaurantCollection.getHeader_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, restaurantCollection.getHeader_image_id());
        }
        if (restaurantCollection.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, restaurantCollection.getCta());
        }
        Restaurant.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, restaurantCollection.getRestaurants());
        if (!Intrinsics.e(restaurantCollection.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, restaurantCollection.getSub_title());
        }
        if (Intrinsics.e(restaurantCollection.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, restaurantCollection.getTitle());
    }
}
