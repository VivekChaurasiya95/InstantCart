package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        FeatureType featureTypeDecode = FeatureType.FEATURE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Feature(strDecode, strDecode2, arrayList, strDecode3, strDecode4, featureTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    try {
                        featureTypeDecode = FeatureType.ADAPTER.decode(protoReader);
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
        Feature feature = (Feature) obj;
        if (!Intrinsics.e(feature.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, feature.getTitle());
        }
        if (!Intrinsics.e(feature.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, feature.getIcon());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, feature.getLabels());
        if (!Intrinsics.e(feature.getTitle_color(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 4, feature.getTitle_color());
        }
        if (!Intrinsics.e(feature.getLabel_text_color(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 5, feature.getLabel_text_color());
        }
        if (!Intrinsics.e(feature.getType(), FeatureType.FEATURE_TYPE_INVALID.INSTANCE)) {
            FeatureType.ADAPTER.encodeWithTag(protoWriter, 6, feature.getType());
        }
        protoWriter.writeBytes(feature.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Feature feature = (Feature) obj;
        int iE = feature.unknownFields().e();
        if (!Intrinsics.e(feature.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, feature.getTitle());
        }
        if (!Intrinsics.e(feature.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, feature.getIcon());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(3, feature.getLabels()) + iE;
        if (!Intrinsics.e(feature.getTitle_color(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(4, feature.getTitle_color());
        }
        if (!Intrinsics.e(feature.getLabel_text_color(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(5, feature.getLabel_text_color());
        }
        return !Intrinsics.e(feature.getType(), FeatureType.FEATURE_TYPE_INVALID.INSTANCE) ? FeatureType.ADAPTER.encodedSizeWithTag(6, feature.getType()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Feature.a((Feature) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Feature feature = (Feature) obj;
        reverseProtoWriter.writeBytes(feature.unknownFields());
        if (!Intrinsics.e(feature.getType(), FeatureType.FEATURE_TYPE_INVALID.INSTANCE)) {
            FeatureType.ADAPTER.encodeWithTag(reverseProtoWriter, 6, feature.getType());
        }
        if (!Intrinsics.e(feature.getLabel_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, feature.getLabel_text_color());
        }
        if (!Intrinsics.e(feature.getTitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, feature.getTitle_color());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 3, feature.getLabels());
        if (!Intrinsics.e(feature.getIcon(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, feature.getIcon());
        }
        if (Intrinsics.e(feature.getTitle(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, feature.getTitle());
    }
}
