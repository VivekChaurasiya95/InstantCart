package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class vf extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        VegClassifier vegClassifierDecode = VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NBAWidget.DishItem(vegClassifierDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    vegClassifierDecode = VegClassifier.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        NBAWidget.DishItem dishItem = (NBAWidget.DishItem) obj;
        if (!Intrinsics.e(dishItem.getVeg_classifier(), VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE)) {
            VegClassifier.ADAPTER.encodeWithTag(protoWriter, 1, dishItem.getVeg_classifier());
        }
        if (!Intrinsics.e(dishItem.getItem_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dishItem.getItem_name());
        }
        protoWriter.writeBytes(dishItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NBAWidget.DishItem dishItem = (NBAWidget.DishItem) obj;
        int iE = dishItem.unknownFields().e();
        if (!Intrinsics.e(dishItem.getVeg_classifier(), VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE)) {
            iE += VegClassifier.ADAPTER.encodedSizeWithTag(1, dishItem.getVeg_classifier());
        }
        return !Intrinsics.e(dishItem.getItem_name(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, dishItem.getItem_name()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return NBAWidget.DishItem.a((NBAWidget.DishItem) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NBAWidget.DishItem dishItem = (NBAWidget.DishItem) obj;
        reverseProtoWriter.writeBytes(dishItem.unknownFields());
        if (!Intrinsics.e(dishItem.getItem_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, dishItem.getItem_name());
        }
        if (Intrinsics.e(dishItem.getVeg_classifier(), VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE)) {
            return;
        }
        VegClassifier.ADAPTER.encodeWithTag(reverseProtoWriter, 1, dishItem.getVeg_classifier());
    }
}
