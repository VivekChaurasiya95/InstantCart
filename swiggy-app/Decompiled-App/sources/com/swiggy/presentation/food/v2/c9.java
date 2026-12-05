package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ViewType viewTypeDecode = ViewType.VIEW_TYPE_INVALID.INSTANCE;
        ThemeType themeTypeDecode = ThemeType.THEME_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Style styleDecode = null;
        LinearGradient linearGradientDecode = null;
        String strDecode = "";
        while (true) {
            ThemeType themeType = themeTypeDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new ProductItemCard(arrayList, viewTypeDecode, strDecode, styleDecode, themeType, linearGradientDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        arrayList.add(ProductInfo.ADAPTER.decode(protoReader));
                        break;
                    case 2:
                        try {
                            viewTypeDecode = ViewType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    case 3:
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        styleDecode = Style.ADAPTER.decode(protoReader);
                        break;
                    case 5:
                        try {
                            themeTypeDecode = ThemeType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        }
                        break;
                    case 6:
                        linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
                        break;
                    default:
                        protoReader.readUnknownField(iNextTag);
                        break;
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ProductItemCard productItemCard = (ProductItemCard) obj;
        ProductInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, productItemCard.getProduct_info());
        if (!Intrinsics.e(productItemCard.getView_type(), ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            ViewType.ADAPTER.encodeWithTag(protoWriter, 2, productItemCard.getView_type());
        }
        if (!Intrinsics.e(productItemCard.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, productItemCard.getCollection_id());
        }
        if (productItemCard.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 4, productItemCard.getStyle());
        }
        if (!Intrinsics.e(productItemCard.getTheme_type(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            ThemeType.ADAPTER.encodeWithTag(protoWriter, 5, productItemCard.getTheme_type());
        }
        if (productItemCard.getItem_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 6, productItemCard.getItem_gradient());
        }
        protoWriter.writeBytes(productItemCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ProductItemCard productItemCard = (ProductItemCard) obj;
        int iEncodedSizeWithTag = ProductInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, productItemCard.getProduct_info()) + productItemCard.unknownFields().e();
        if (!Intrinsics.e(productItemCard.getView_type(), ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += ViewType.ADAPTER.encodedSizeWithTag(2, productItemCard.getView_type());
        }
        if (!Intrinsics.e(productItemCard.getCollection_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(3, productItemCard.getCollection_id());
        }
        if (productItemCard.getStyle() != null) {
            iEncodedSizeWithTag += Style.ADAPTER.encodedSizeWithTag(4, productItemCard.getStyle());
        }
        if (!Intrinsics.e(productItemCard.getTheme_type(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += ThemeType.ADAPTER.encodedSizeWithTag(5, productItemCard.getTheme_type());
        }
        return productItemCard.getItem_gradient() != null ? LinearGradient.ADAPTER.encodedSizeWithTag(6, productItemCard.getItem_gradient()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ProductItemCard productItemCard = (ProductItemCard) obj;
        List listM256redactElements = Internal.m256redactElements(productItemCard.getProduct_info(), ProductInfo.ADAPTER);
        Style style = productItemCard.getStyle();
        Style styleRedact = style != null ? Style.ADAPTER.redact(style) : null;
        LinearGradient item_gradient = productItemCard.getItem_gradient();
        return ProductItemCard.a(productItemCard, listM256redactElements, styleRedact, item_gradient != null ? LinearGradient.ADAPTER.redact(item_gradient) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ProductItemCard productItemCard = (ProductItemCard) obj;
        reverseProtoWriter.writeBytes(productItemCard.unknownFields());
        if (productItemCard.getItem_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 6, productItemCard.getItem_gradient());
        }
        if (!Intrinsics.e(productItemCard.getTheme_type(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            ThemeType.ADAPTER.encodeWithTag(reverseProtoWriter, 5, productItemCard.getTheme_type());
        }
        if (productItemCard.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 4, productItemCard.getStyle());
        }
        if (!Intrinsics.e(productItemCard.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, productItemCard.getCollection_id());
        }
        if (!Intrinsics.e(productItemCard.getView_type(), ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            ViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, productItemCard.getView_type());
        }
        ProductInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, productItemCard.getProduct_info());
    }
}
