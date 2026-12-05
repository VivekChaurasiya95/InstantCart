package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ItemCollectionCard.ViewType viewTypeDecode = ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CategoryCollectionCard(arrayList, viewTypeDecode, itemStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(CategoryCollectionInfo.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                try {
                    viewTypeDecode = ItemCollectionCard.ViewType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CategoryCollectionCard categoryCollectionCard = (CategoryCollectionCard) obj;
        CategoryCollectionInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, categoryCollectionCard.getInfo());
        if (!Intrinsics.e(categoryCollectionCard.getView_type(), ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            ItemCollectionCard.ViewType.ADAPTER.encodeWithTag(protoWriter, 2, categoryCollectionCard.getView_type());
        }
        if (categoryCollectionCard.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 3, categoryCollectionCard.getItem_style());
        }
        protoWriter.writeBytes(categoryCollectionCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CategoryCollectionCard categoryCollectionCard = (CategoryCollectionCard) obj;
        int iEncodedSizeWithTag = CategoryCollectionInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, categoryCollectionCard.getInfo()) + categoryCollectionCard.unknownFields().e();
        if (!Intrinsics.e(categoryCollectionCard.getView_type(), ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += ItemCollectionCard.ViewType.ADAPTER.encodedSizeWithTag(2, categoryCollectionCard.getView_type());
        }
        return categoryCollectionCard.getItem_style() != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(3, categoryCollectionCard.getItem_style()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CategoryCollectionCard categoryCollectionCard = (CategoryCollectionCard) obj;
        List listM256redactElements = Internal.m256redactElements(categoryCollectionCard.getInfo(), CategoryCollectionInfo.ADAPTER);
        ImageInfoLayoutCard.ItemStyle item_style = categoryCollectionCard.getItem_style();
        return CategoryCollectionCard.a(categoryCollectionCard, listM256redactElements, item_style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(item_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CategoryCollectionCard categoryCollectionCard = (CategoryCollectionCard) obj;
        reverseProtoWriter.writeBytes(categoryCollectionCard.unknownFields());
        if (categoryCollectionCard.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, categoryCollectionCard.getItem_style());
        }
        if (!Intrinsics.e(categoryCollectionCard.getView_type(), ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            ItemCollectionCard.ViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, categoryCollectionCard.getView_type());
        }
        CategoryCollectionInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, categoryCollectionCard.getInfo());
    }
}
