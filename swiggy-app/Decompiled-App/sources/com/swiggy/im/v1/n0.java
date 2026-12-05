package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class n0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ItemCollectionCard.ViewType.VIEW_TYPE_INVALID view_type_invalid = ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        MultiCategoryCard.Background backgroundDecode = null;
        MultiCategoryCard.Background backgroundDecode2 = null;
        ItemCollectionCard.ViewType viewTypeDecode = view_type_invalid;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FeaturedProductsCardStyling(strDecode4, strDecode, strDecode2, strDecode3, backgroundDecode, backgroundDecode2, viewTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    backgroundDecode = MultiCategoryCard.Background.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    backgroundDecode2 = MultiCategoryCard.Background.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    try {
                        viewTypeDecode = ItemCollectionCard.ViewType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FeaturedProductsCardStyling featuredProductsCardStyling = (FeaturedProductsCardStyling) obj;
        if (!Intrinsics.e(featuredProductsCardStyling.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, featuredProductsCardStyling.getText_color());
        }
        if (!Intrinsics.e(featuredProductsCardStyling.getSub_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, featuredProductsCardStyling.getSub_text_color());
        }
        if (!Intrinsics.e(featuredProductsCardStyling.getShimmer_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, featuredProductsCardStyling.getShimmer_color());
        }
        if (!Intrinsics.e(featuredProductsCardStyling.getLoader_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, featuredProductsCardStyling.getLoader_text_color());
        }
        if (featuredProductsCardStyling.getBackground() != null) {
            MultiCategoryCard.Background.ADAPTER.encodeWithTag(protoWriter, 5, featuredProductsCardStyling.getBackground());
        }
        if (featuredProductsCardStyling.getText_background() != null) {
            MultiCategoryCard.Background.ADAPTER.encodeWithTag(protoWriter, 6, featuredProductsCardStyling.getText_background());
        }
        if (!Intrinsics.e(featuredProductsCardStyling.getItem_view_type(), ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            ItemCollectionCard.ViewType.ADAPTER.encodeWithTag(protoWriter, 7, featuredProductsCardStyling.getItem_view_type());
        }
        protoWriter.writeBytes(featuredProductsCardStyling.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FeaturedProductsCardStyling featuredProductsCardStyling = (FeaturedProductsCardStyling) obj;
        int iE = featuredProductsCardStyling.unknownFields().e();
        if (!Intrinsics.e(featuredProductsCardStyling.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, featuredProductsCardStyling.getText_color());
        }
        if (!Intrinsics.e(featuredProductsCardStyling.getSub_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, featuredProductsCardStyling.getSub_text_color());
        }
        if (!Intrinsics.e(featuredProductsCardStyling.getShimmer_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, featuredProductsCardStyling.getShimmer_color());
        }
        if (!Intrinsics.e(featuredProductsCardStyling.getLoader_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, featuredProductsCardStyling.getLoader_text_color());
        }
        if (featuredProductsCardStyling.getBackground() != null) {
            iE += MultiCategoryCard.Background.ADAPTER.encodedSizeWithTag(5, featuredProductsCardStyling.getBackground());
        }
        if (featuredProductsCardStyling.getText_background() != null) {
            iE += MultiCategoryCard.Background.ADAPTER.encodedSizeWithTag(6, featuredProductsCardStyling.getText_background());
        }
        return !Intrinsics.e(featuredProductsCardStyling.getItem_view_type(), ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE) ? ItemCollectionCard.ViewType.ADAPTER.encodedSizeWithTag(7, featuredProductsCardStyling.getItem_view_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FeaturedProductsCardStyling featuredProductsCardStyling = (FeaturedProductsCardStyling) obj;
        MultiCategoryCard.Background background = featuredProductsCardStyling.getBackground();
        MultiCategoryCard.Background backgroundRedact = background != null ? MultiCategoryCard.Background.ADAPTER.redact(background) : null;
        MultiCategoryCard.Background text_background = featuredProductsCardStyling.getText_background();
        return FeaturedProductsCardStyling.a(featuredProductsCardStyling, backgroundRedact, text_background != null ? MultiCategoryCard.Background.ADAPTER.redact(text_background) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FeaturedProductsCardStyling featuredProductsCardStyling = (FeaturedProductsCardStyling) obj;
        reverseProtoWriter.writeBytes(featuredProductsCardStyling.unknownFields());
        if (!Intrinsics.e(featuredProductsCardStyling.getItem_view_type(), ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            ItemCollectionCard.ViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 7, featuredProductsCardStyling.getItem_view_type());
        }
        if (featuredProductsCardStyling.getText_background() != null) {
            MultiCategoryCard.Background.ADAPTER.encodeWithTag(reverseProtoWriter, 6, featuredProductsCardStyling.getText_background());
        }
        if (featuredProductsCardStyling.getBackground() != null) {
            MultiCategoryCard.Background.ADAPTER.encodeWithTag(reverseProtoWriter, 5, featuredProductsCardStyling.getBackground());
        }
        if (!Intrinsics.e(featuredProductsCardStyling.getLoader_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, featuredProductsCardStyling.getLoader_text_color());
        }
        if (!Intrinsics.e(featuredProductsCardStyling.getShimmer_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, featuredProductsCardStyling.getShimmer_color());
        }
        if (!Intrinsics.e(featuredProductsCardStyling.getSub_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, featuredProductsCardStyling.getSub_text_color());
        }
        if (Intrinsics.e(featuredProductsCardStyling.getText_color(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, featuredProductsCardStyling.getText_color());
    }
}
