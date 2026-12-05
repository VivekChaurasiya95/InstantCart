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
public final class p5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Dimension.Type typeDecode = Dimension.Type.TYPE_INVALID.INSTANCE;
        Dimension.RelativeDimensionReference relativeDimensionReferenceDecode = Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Dimension(typeDecode, fFloatValue, relativeDimensionReferenceDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    typeDecode = Dimension.Type.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    relativeDimensionReferenceDecode = Dimension.RelativeDimensionReference.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Dimension dimension = (Dimension) obj;
        if (!Intrinsics.e(dimension.getType(), Dimension.Type.TYPE_INVALID.INSTANCE)) {
            Dimension.Type.ADAPTER.encodeWithTag(protoWriter, 1, dimension.getType());
        }
        if (!Float.valueOf(dimension.getValue_()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, Float.valueOf(dimension.getValue_()));
        }
        if (!Intrinsics.e(dimension.getReference(), Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE)) {
            Dimension.RelativeDimensionReference.ADAPTER.encodeWithTag(protoWriter, 3, dimension.getReference());
        }
        protoWriter.writeBytes(dimension.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Dimension dimension = (Dimension) obj;
        int iE = dimension.unknownFields().e();
        if (!Intrinsics.e(dimension.getType(), Dimension.Type.TYPE_INVALID.INSTANCE)) {
            iE += Dimension.Type.ADAPTER.encodedSizeWithTag(1, dimension.getType());
        }
        if (!Float.valueOf(dimension.getValue_()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(2, Float.valueOf(dimension.getValue_()));
        }
        return !Intrinsics.e(dimension.getReference(), Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE) ? Dimension.RelativeDimensionReference.ADAPTER.encodedSizeWithTag(3, dimension.getReference()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Dimension.a((Dimension) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Dimension dimension = (Dimension) obj;
        reverseProtoWriter.writeBytes(dimension.unknownFields());
        if (!Intrinsics.e(dimension.getReference(), Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE)) {
            Dimension.RelativeDimensionReference.ADAPTER.encodeWithTag(reverseProtoWriter, 3, dimension.getReference());
        }
        if (!Float.valueOf(dimension.getValue_()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 2, Float.valueOf(dimension.getValue_()));
        }
        if (Intrinsics.e(dimension.getType(), Dimension.Type.TYPE_INVALID.INSTANCE)) {
            return;
        }
        Dimension.Type.ADAPTER.encodeWithTag(reverseProtoWriter, 1, dimension.getType());
    }
}
