package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.ScrollAnchor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class t2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        RestaurantHighlights.RestaurantHighlightsType restaurantHighlightsTypeDecode = RestaurantHighlights.RestaurantHighlightsType.RESTAURANT_HIGHLIGHTS_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        ScrollAnchor scrollAnchorDecode = null;
        Layout layoutDecode = null;
        int iIntValue = 0;
        int iIntValue2 = 0;
        while (true) {
            String str = strDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new RestaurantHighlights(str, arrayList, arrayList2, iIntValue, iIntValue2, scrollAnchorDecode, layoutDecode, restaurantHighlightsTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        break;
                    case 2:
                        arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 3:
                        arrayList2.add(RestaurantHighlights.TextIcon.ADAPTER.decode(protoReader));
                        break;
                    case 4:
                        iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                        break;
                    case 5:
                        iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                        break;
                    case 6:
                        scrollAnchorDecode = ScrollAnchor.ADAPTER.decode(protoReader);
                        break;
                    case 7:
                        layoutDecode = Layout.ADAPTER.decode(protoReader);
                        break;
                    case 8:
                        try {
                            restaurantHighlightsTypeDecode = RestaurantHighlights.RestaurantHighlightsType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    default:
                        protoReader.readUnknownField(iNextTag);
                        break;
                }
            }
            strDecode = ProtoAdapter.STRING.decode(protoReader);
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RestaurantHighlights restaurantHighlights = (RestaurantHighlights) obj;
        if (!Intrinsics.e(restaurantHighlights.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, restaurantHighlights.getTitle());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 2, restaurantHighlights.getElement());
        RestaurantHighlights.TextIcon.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, restaurantHighlights.getContent());
        if (restaurantHighlights.getRow_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(restaurantHighlights.getRow_count()));
        }
        if (restaurantHighlights.getCol_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(restaurantHighlights.getCol_count()));
        }
        if (restaurantHighlights.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(protoWriter, 6, restaurantHighlights.getScroll_anchor());
        }
        if (restaurantHighlights.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(protoWriter, 7, restaurantHighlights.getLayout());
        }
        if (!Intrinsics.e(restaurantHighlights.getType(), RestaurantHighlights.RestaurantHighlightsType.RESTAURANT_HIGHLIGHTS_TYPE_INVALID.INSTANCE)) {
            RestaurantHighlights.RestaurantHighlightsType.ADAPTER.encodeWithTag(protoWriter, 8, restaurantHighlights.getType());
        }
        protoWriter.writeBytes(restaurantHighlights.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantHighlights restaurantHighlights = (RestaurantHighlights) obj;
        int iE = restaurantHighlights.unknownFields().e();
        if (!Intrinsics.e(restaurantHighlights.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, restaurantHighlights.getTitle());
        }
        int iEncodedSizeWithTag = RestaurantHighlights.TextIcon.ADAPTER.asRepeated().encodedSizeWithTag(3, restaurantHighlights.getContent()) + ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(2, restaurantHighlights.getElement()) + iE;
        if (restaurantHighlights.getRow_count() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(restaurantHighlights.getRow_count()));
        }
        if (restaurantHighlights.getCol_count() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(restaurantHighlights.getCol_count()));
        }
        if (restaurantHighlights.getScroll_anchor() != null) {
            iEncodedSizeWithTag += ScrollAnchor.ADAPTER.encodedSizeWithTag(6, restaurantHighlights.getScroll_anchor());
        }
        if (restaurantHighlights.getLayout() != null) {
            iEncodedSizeWithTag += Layout.ADAPTER.encodedSizeWithTag(7, restaurantHighlights.getLayout());
        }
        return !Intrinsics.e(restaurantHighlights.getType(), RestaurantHighlights.RestaurantHighlightsType.RESTAURANT_HIGHLIGHTS_TYPE_INVALID.INSTANCE) ? RestaurantHighlights.RestaurantHighlightsType.ADAPTER.encodedSizeWithTag(8, restaurantHighlights.getType()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RestaurantHighlights restaurantHighlights = (RestaurantHighlights) obj;
        List listM256redactElements = Internal.m256redactElements(restaurantHighlights.getContent(), RestaurantHighlights.TextIcon.ADAPTER);
        ScrollAnchor scroll_anchor = restaurantHighlights.getScroll_anchor();
        ScrollAnchor scrollAnchorRedact = scroll_anchor != null ? ScrollAnchor.ADAPTER.redact(scroll_anchor) : null;
        Layout layout = restaurantHighlights.getLayout();
        return RestaurantHighlights.a(restaurantHighlights, listM256redactElements, scrollAnchorRedact, layout != null ? Layout.ADAPTER.redact(layout) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantHighlights restaurantHighlights = (RestaurantHighlights) obj;
        reverseProtoWriter.writeBytes(restaurantHighlights.unknownFields());
        if (!Intrinsics.e(restaurantHighlights.getType(), RestaurantHighlights.RestaurantHighlightsType.RESTAURANT_HIGHLIGHTS_TYPE_INVALID.INSTANCE)) {
            RestaurantHighlights.RestaurantHighlightsType.ADAPTER.encodeWithTag(reverseProtoWriter, 8, restaurantHighlights.getType());
        }
        if (restaurantHighlights.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(reverseProtoWriter, 7, restaurantHighlights.getLayout());
        }
        if (restaurantHighlights.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(reverseProtoWriter, 6, restaurantHighlights.getScroll_anchor());
        }
        if (restaurantHighlights.getCol_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(restaurantHighlights.getCol_count()));
        }
        if (restaurantHighlights.getRow_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(restaurantHighlights.getRow_count()));
        }
        RestaurantHighlights.TextIcon.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, restaurantHighlights.getContent());
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 2, restaurantHighlights.getElement());
        if (Intrinsics.e(restaurantHighlights.getTitle(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, restaurantHighlights.getTitle());
    }
}
