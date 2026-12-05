package com.swiggy.discountgateway.discountshared.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        protoReader.getClass();
        DiscoveryMedium.Type typeDecode = DiscoveryMedium.Type.TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        ScratchCard scratchCardDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DiscoveryMedium(typeDecode, scratchCardDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    typeDecode = DiscoveryMedium.Type.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                scratchCardDecode = ScratchCard.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DiscoveryMedium discoveryMedium = (DiscoveryMedium) obj;
        protoWriter.getClass();
        discoveryMedium.getClass();
        if (!Intrinsics.e(discoveryMedium.getDiscovery_medium_type(), DiscoveryMedium.Type.TYPE_INVALID.INSTANCE)) {
            DiscoveryMedium.Type.ADAPTER.encodeWithTag(protoWriter, 1, discoveryMedium.getDiscovery_medium_type());
        }
        ScratchCard.ADAPTER.encodeWithTag(protoWriter, 2, discoveryMedium.getScratch_card());
        protoWriter.writeBytes(discoveryMedium.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DiscoveryMedium discoveryMedium = (DiscoveryMedium) obj;
        discoveryMedium.getClass();
        int iE = discoveryMedium.unknownFields().e();
        if (!Intrinsics.e(discoveryMedium.getDiscovery_medium_type(), DiscoveryMedium.Type.TYPE_INVALID.INSTANCE)) {
            iE += DiscoveryMedium.Type.ADAPTER.encodedSizeWithTag(1, discoveryMedium.getDiscovery_medium_type());
        }
        return ScratchCard.ADAPTER.encodedSizeWithTag(2, discoveryMedium.getScratch_card()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DiscoveryMedium discoveryMedium = (DiscoveryMedium) obj;
        discoveryMedium.getClass();
        ScratchCard scratch_card = discoveryMedium.getScratch_card();
        return DiscoveryMedium.a(discoveryMedium, scratch_card != null ? ScratchCard.ADAPTER.redact(scratch_card) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DiscoveryMedium discoveryMedium = (DiscoveryMedium) obj;
        reverseProtoWriter.getClass();
        discoveryMedium.getClass();
        reverseProtoWriter.writeBytes(discoveryMedium.unknownFields());
        ScratchCard.ADAPTER.encodeWithTag(reverseProtoWriter, 2, discoveryMedium.getScratch_card());
        if (Intrinsics.e(discoveryMedium.getDiscovery_medium_type(), DiscoveryMedium.Type.TYPE_INVALID.INSTANCE)) {
            return;
        }
        DiscoveryMedium.Type.ADAPTER.encodeWithTag(reverseProtoWriter, 1, discoveryMedium.getDiscovery_medium_type());
    }
}
