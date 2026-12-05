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
public final class h0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        SpiceLevel spiceLevelDecode = SpiceLevel.SPICE_LEVEL_INVALID.INSTANCE;
        VegClassifier vegClassifierDecode = VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        while (true) {
            VegClassifier vegClassifier = vegClassifierDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new Attributes(strDecode, spiceLevelDecode, vegClassifier, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag == 1) {
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                } else if (iNextTag == 2) {
                    try {
                        spiceLevelDecode = SpiceLevel.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                } else if (iNextTag == 3) {
                    try {
                        vegClassifierDecode = VegClassifier.ADAPTER.decode(protoReader);
                        break;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                    }
                } else if (iNextTag != 4) {
                    protoReader.readUnknownField(iNextTag);
                } else {
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Attributes attributes = (Attributes) obj;
        if (!Intrinsics.e(attributes.getPortion_size(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, attributes.getPortion_size());
        }
        if (!Intrinsics.e(attributes.getSpice_level(), SpiceLevel.SPICE_LEVEL_INVALID.INSTANCE)) {
            SpiceLevel.ADAPTER.encodeWithTag(protoWriter, 2, attributes.getSpice_level());
        }
        if (!Intrinsics.e(attributes.getVeg_classifier(), VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE)) {
            VegClassifier.ADAPTER.encodeWithTag(protoWriter, 3, attributes.getVeg_classifier());
        }
        if (!Intrinsics.e(attributes.getAccompaniments(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, attributes.getAccompaniments());
        }
        protoWriter.writeBytes(attributes.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Attributes attributes = (Attributes) obj;
        int iE = attributes.unknownFields().e();
        if (!Intrinsics.e(attributes.getPortion_size(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, attributes.getPortion_size());
        }
        if (!Intrinsics.e(attributes.getSpice_level(), SpiceLevel.SPICE_LEVEL_INVALID.INSTANCE)) {
            iE += SpiceLevel.ADAPTER.encodedSizeWithTag(2, attributes.getSpice_level());
        }
        if (!Intrinsics.e(attributes.getVeg_classifier(), VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE)) {
            iE += VegClassifier.ADAPTER.encodedSizeWithTag(3, attributes.getVeg_classifier());
        }
        return !Intrinsics.e(attributes.getAccompaniments(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, attributes.getAccompaniments()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Attributes.a((Attributes) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Attributes attributes = (Attributes) obj;
        reverseProtoWriter.writeBytes(attributes.unknownFields());
        if (!Intrinsics.e(attributes.getAccompaniments(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, attributes.getAccompaniments());
        }
        if (!Intrinsics.e(attributes.getVeg_classifier(), VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE)) {
            VegClassifier.ADAPTER.encodeWithTag(reverseProtoWriter, 3, attributes.getVeg_classifier());
        }
        if (!Intrinsics.e(attributes.getSpice_level(), SpiceLevel.SPICE_LEVEL_INVALID.INSTANCE)) {
            SpiceLevel.ADAPTER.encodeWithTag(reverseProtoWriter, 2, attributes.getSpice_level());
        }
        if (Intrinsics.e(attributes.getPortion_size(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, attributes.getPortion_size());
    }
}
