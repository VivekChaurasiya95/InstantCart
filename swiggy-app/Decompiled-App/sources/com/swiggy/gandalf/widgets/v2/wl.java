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
public final class wl extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        VisibilityType visibilityTypeDecode = VisibilityType.VISIBILITY_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SortViewConfig(visibilityTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    visibilityTypeDecode = VisibilityType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SortViewConfig sortViewConfig = (SortViewConfig) obj;
        if (!Intrinsics.e(sortViewConfig.getVisibility_type(), VisibilityType.VISIBILITY_TYPE_INVALID.INSTANCE)) {
            VisibilityType.ADAPTER.encodeWithTag(protoWriter, 1, sortViewConfig.getVisibility_type());
        }
        protoWriter.writeBytes(sortViewConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SortViewConfig sortViewConfig = (SortViewConfig) obj;
        int iE = sortViewConfig.unknownFields().e();
        return !Intrinsics.e(sortViewConfig.getVisibility_type(), VisibilityType.VISIBILITY_TYPE_INVALID.INSTANCE) ? VisibilityType.ADAPTER.encodedSizeWithTag(1, sortViewConfig.getVisibility_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return SortViewConfig.a((SortViewConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SortViewConfig sortViewConfig = (SortViewConfig) obj;
        reverseProtoWriter.writeBytes(sortViewConfig.unknownFields());
        if (Intrinsics.e(sortViewConfig.getVisibility_type(), VisibilityType.VISIBILITY_TYPE_INVALID.INSTANCE)) {
            return;
        }
        VisibilityType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, sortViewConfig.getVisibility_type());
    }
}
