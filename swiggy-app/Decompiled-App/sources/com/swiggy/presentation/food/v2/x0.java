package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        long jLongValue = 0;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CategoryOrderValueConstraints(strDecode, jLongValue, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CategoryOrderValueConstraints categoryOrderValueConstraints = (CategoryOrderValueConstraints) obj;
        if (!Intrinsics.e(categoryOrderValueConstraints.getMin_order_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, categoryOrderValueConstraints.getMin_order_icon());
        }
        if (categoryOrderValueConstraints.getMin_order_value() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(categoryOrderValueConstraints.getMin_order_value()));
        }
        if (!Intrinsics.e(categoryOrderValueConstraints.getMin_order_value_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, categoryOrderValueConstraints.getMin_order_value_message());
        }
        if (!Intrinsics.e(categoryOrderValueConstraints.getMin_order_value_crouton_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, categoryOrderValueConstraints.getMin_order_value_crouton_message());
        }
        protoWriter.writeBytes(categoryOrderValueConstraints.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CategoryOrderValueConstraints categoryOrderValueConstraints = (CategoryOrderValueConstraints) obj;
        int iE = categoryOrderValueConstraints.unknownFields().e();
        if (!Intrinsics.e(categoryOrderValueConstraints.getMin_order_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, categoryOrderValueConstraints.getMin_order_icon());
        }
        if (categoryOrderValueConstraints.getMin_order_value() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(categoryOrderValueConstraints.getMin_order_value()));
        }
        if (!Intrinsics.e(categoryOrderValueConstraints.getMin_order_value_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, categoryOrderValueConstraints.getMin_order_value_message());
        }
        return !Intrinsics.e(categoryOrderValueConstraints.getMin_order_value_crouton_message(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, categoryOrderValueConstraints.getMin_order_value_crouton_message()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return CategoryOrderValueConstraints.a((CategoryOrderValueConstraints) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CategoryOrderValueConstraints categoryOrderValueConstraints = (CategoryOrderValueConstraints) obj;
        reverseProtoWriter.writeBytes(categoryOrderValueConstraints.unknownFields());
        if (!Intrinsics.e(categoryOrderValueConstraints.getMin_order_value_crouton_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, categoryOrderValueConstraints.getMin_order_value_crouton_message());
        }
        if (!Intrinsics.e(categoryOrderValueConstraints.getMin_order_value_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, categoryOrderValueConstraints.getMin_order_value_message());
        }
        if (categoryOrderValueConstraints.getMin_order_value() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 2, Long.valueOf(categoryOrderValueConstraints.getMin_order_value()));
        }
        if (Intrinsics.e(categoryOrderValueConstraints.getMin_order_icon(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, categoryOrderValueConstraints.getMin_order_icon());
    }
}
