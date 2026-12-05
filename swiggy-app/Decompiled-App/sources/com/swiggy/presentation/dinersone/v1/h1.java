package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.LeftToRightLinearGradient;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        LeftToRightLinearGradient leftToRightLinearGradientDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FeaturedDineoutRestaurants(arrayList, leftToRightLinearGradientDecode, strDecode, itemStyleDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    arrayList.add(DinersoneRestaurant.ADAPTER.decode(protoReader));
                    break;
                case 2:
                    leftToRightLinearGradientDecode = LeftToRightLinearGradient.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FeaturedDineoutRestaurants featuredDineoutRestaurants = (FeaturedDineoutRestaurants) obj;
        DinersoneRestaurant.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, featuredDineoutRestaurants.getRestaurants());
        if (featuredDineoutRestaurants.getBackground_gradient() != null) {
            LeftToRightLinearGradient.ADAPTER.encodeWithTag(protoWriter, 2, featuredDineoutRestaurants.getBackground_gradient());
        }
        if (!Intrinsics.e(featuredDineoutRestaurants.getDisplay_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, featuredDineoutRestaurants.getDisplay_type());
        }
        if (featuredDineoutRestaurants.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 4, featuredDineoutRestaurants.getStyle());
        }
        if (!Intrinsics.e(featuredDineoutRestaurants.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, featuredDineoutRestaurants.getCollection_id());
        }
        if (!Intrinsics.e(featuredDineoutRestaurants.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, featuredDineoutRestaurants.getWidget_id());
        }
        if (!Intrinsics.e(featuredDineoutRestaurants.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, featuredDineoutRestaurants.getTheme());
        }
        protoWriter.writeBytes(featuredDineoutRestaurants.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FeaturedDineoutRestaurants featuredDineoutRestaurants = (FeaturedDineoutRestaurants) obj;
        int iEncodedSizeWithTag = DinersoneRestaurant.ADAPTER.asRepeated().encodedSizeWithTag(1, featuredDineoutRestaurants.getRestaurants()) + featuredDineoutRestaurants.unknownFields().e();
        if (featuredDineoutRestaurants.getBackground_gradient() != null) {
            iEncodedSizeWithTag += LeftToRightLinearGradient.ADAPTER.encodedSizeWithTag(2, featuredDineoutRestaurants.getBackground_gradient());
        }
        if (!Intrinsics.e(featuredDineoutRestaurants.getDisplay_type(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(3, featuredDineoutRestaurants.getDisplay_type());
        }
        if (featuredDineoutRestaurants.getStyle() != null) {
            iEncodedSizeWithTag += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(4, featuredDineoutRestaurants.getStyle());
        }
        if (!Intrinsics.e(featuredDineoutRestaurants.getCollection_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(5, featuredDineoutRestaurants.getCollection_id());
        }
        if (!Intrinsics.e(featuredDineoutRestaurants.getWidget_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(6, featuredDineoutRestaurants.getWidget_id());
        }
        return !Intrinsics.e(featuredDineoutRestaurants.getTheme(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(7, featuredDineoutRestaurants.getTheme()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FeaturedDineoutRestaurants featuredDineoutRestaurants = (FeaturedDineoutRestaurants) obj;
        List listM256redactElements = Internal.m256redactElements(featuredDineoutRestaurants.getRestaurants(), DinersoneRestaurant.ADAPTER);
        LeftToRightLinearGradient background_gradient = featuredDineoutRestaurants.getBackground_gradient();
        LeftToRightLinearGradient leftToRightLinearGradientRedact = background_gradient != null ? LeftToRightLinearGradient.ADAPTER.redact(background_gradient) : null;
        ImageInfoLayoutCard.ItemStyle style = featuredDineoutRestaurants.getStyle();
        return FeaturedDineoutRestaurants.a(featuredDineoutRestaurants, listM256redactElements, leftToRightLinearGradientRedact, style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FeaturedDineoutRestaurants featuredDineoutRestaurants = (FeaturedDineoutRestaurants) obj;
        reverseProtoWriter.writeBytes(featuredDineoutRestaurants.unknownFields());
        if (!Intrinsics.e(featuredDineoutRestaurants.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, featuredDineoutRestaurants.getTheme());
        }
        if (!Intrinsics.e(featuredDineoutRestaurants.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, featuredDineoutRestaurants.getWidget_id());
        }
        if (!Intrinsics.e(featuredDineoutRestaurants.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, featuredDineoutRestaurants.getCollection_id());
        }
        if (featuredDineoutRestaurants.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, featuredDineoutRestaurants.getStyle());
        }
        if (!Intrinsics.e(featuredDineoutRestaurants.getDisplay_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, featuredDineoutRestaurants.getDisplay_type());
        }
        if (featuredDineoutRestaurants.getBackground_gradient() != null) {
            LeftToRightLinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 2, featuredDineoutRestaurants.getBackground_gradient());
        }
        DinersoneRestaurant.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, featuredDineoutRestaurants.getRestaurants());
    }
}
