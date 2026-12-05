package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Category.CategoryType categoryTypeDecode = Category.CategoryType.CATEGORY_TYPE_INVALID.INSTANCE;
        VegClassifier vegClassifierDecode = VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Category(categoryTypeDecode, vegClassifierDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    categoryTypeDecode = Category.CategoryType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    vegClassifierDecode = VegClassifier.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Category category = (Category) obj;
        if (!Intrinsics.e(category.getType(), Category.CategoryType.CATEGORY_TYPE_INVALID.INSTANCE)) {
            Category.CategoryType.ADAPTER.encodeWithTag(protoWriter, 1, category.getType());
        }
        if (!Intrinsics.e(category.getVeg_classifier(), VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE)) {
            VegClassifier.ADAPTER.encodeWithTag(protoWriter, 2, category.getVeg_classifier());
        }
        protoWriter.writeBytes(category.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Category category = (Category) obj;
        int iE = category.unknownFields().e();
        if (!Intrinsics.e(category.getType(), Category.CategoryType.CATEGORY_TYPE_INVALID.INSTANCE)) {
            iE += Category.CategoryType.ADAPTER.encodedSizeWithTag(1, category.getType());
        }
        return !Intrinsics.e(category.getVeg_classifier(), VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE) ? VegClassifier.ADAPTER.encodedSizeWithTag(2, category.getVeg_classifier()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Category.a((Category) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Category category = (Category) obj;
        reverseProtoWriter.writeBytes(category.unknownFields());
        if (!Intrinsics.e(category.getVeg_classifier(), VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE)) {
            VegClassifier.ADAPTER.encodeWithTag(reverseProtoWriter, 2, category.getVeg_classifier());
        }
        if (Intrinsics.e(category.getType(), Category.CategoryType.CATEGORY_TYPE_INVALID.INSTANCE)) {
            return;
        }
        Category.CategoryType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, category.getType());
    }
}
