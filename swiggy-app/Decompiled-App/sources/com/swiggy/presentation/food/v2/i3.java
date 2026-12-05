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
public final class i3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        OrderedCount orderedCountDecode = OrderedCount.ORDERED_COUNT_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DishPersonalizedMarker(strDecode, orderedCountDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    orderedCountDecode = OrderedCount.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DishPersonalizedMarker dishPersonalizedMarker = (DishPersonalizedMarker) obj;
        if (!Intrinsics.e(dishPersonalizedMarker.getRating_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, dishPersonalizedMarker.getRating_text());
        }
        if (!Intrinsics.e(dishPersonalizedMarker.getOrdered_count(), OrderedCount.ORDERED_COUNT_INVALID.INSTANCE)) {
            OrderedCount.ADAPTER.encodeWithTag(protoWriter, 2, dishPersonalizedMarker.getOrdered_count());
        }
        protoWriter.writeBytes(dishPersonalizedMarker.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DishPersonalizedMarker dishPersonalizedMarker = (DishPersonalizedMarker) obj;
        int iE = dishPersonalizedMarker.unknownFields().e();
        if (!Intrinsics.e(dishPersonalizedMarker.getRating_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, dishPersonalizedMarker.getRating_text());
        }
        return !Intrinsics.e(dishPersonalizedMarker.getOrdered_count(), OrderedCount.ORDERED_COUNT_INVALID.INSTANCE) ? OrderedCount.ADAPTER.encodedSizeWithTag(2, dishPersonalizedMarker.getOrdered_count()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return DishPersonalizedMarker.a((DishPersonalizedMarker) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DishPersonalizedMarker dishPersonalizedMarker = (DishPersonalizedMarker) obj;
        reverseProtoWriter.writeBytes(dishPersonalizedMarker.unknownFields());
        if (!Intrinsics.e(dishPersonalizedMarker.getOrdered_count(), OrderedCount.ORDERED_COUNT_INVALID.INSTANCE)) {
            OrderedCount.ADAPTER.encodeWithTag(reverseProtoWriter, 2, dishPersonalizedMarker.getOrdered_count());
        }
        if (Intrinsics.e(dishPersonalizedMarker.getRating_text(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, dishPersonalizedMarker.getRating_text());
    }
}
