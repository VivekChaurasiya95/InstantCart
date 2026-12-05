package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        com.swiggy.gandalf.widgets.v2.CreativeType creativeTypeDecode = com.swiggy.gandalf.widgets.v2.CreativeType.CREATIVE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        LotteInfoLayoutCard.LotteStyle lotteStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CreativeAsset(strDecode, creativeTypeDecode, lotteStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                try {
                    creativeTypeDecode = com.swiggy.gandalf.widgets.v2.CreativeType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                lotteStyleDecode = LotteInfoLayoutCard.LotteStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CreativeAsset creativeAsset = (CreativeAsset) obj;
        if (!Intrinsics.e(creativeAsset.getAsset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, creativeAsset.getAsset_id());
        }
        if (!Intrinsics.e(creativeAsset.getAsset_media_type(), com.swiggy.gandalf.widgets.v2.CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            com.swiggy.gandalf.widgets.v2.CreativeType.ADAPTER.encodeWithTag(protoWriter, 2, creativeAsset.getAsset_media_type());
        }
        if (creativeAsset.getLotte_style() != null) {
            LotteInfoLayoutCard.LotteStyle.ADAPTER.encodeWithTag(protoWriter, 3, creativeAsset.getLotte_style());
        }
        protoWriter.writeBytes(creativeAsset.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CreativeAsset creativeAsset = (CreativeAsset) obj;
        int iE = creativeAsset.unknownFields().e();
        if (!Intrinsics.e(creativeAsset.getAsset_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, creativeAsset.getAsset_id());
        }
        if (!Intrinsics.e(creativeAsset.getAsset_media_type(), com.swiggy.gandalf.widgets.v2.CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            iE += com.swiggy.gandalf.widgets.v2.CreativeType.ADAPTER.encodedSizeWithTag(2, creativeAsset.getAsset_media_type());
        }
        return creativeAsset.getLotte_style() != null ? LotteInfoLayoutCard.LotteStyle.ADAPTER.encodedSizeWithTag(3, creativeAsset.getLotte_style()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CreativeAsset creativeAsset = (CreativeAsset) obj;
        LotteInfoLayoutCard.LotteStyle lotte_style = creativeAsset.getLotte_style();
        return CreativeAsset.a(creativeAsset, lotte_style != null ? LotteInfoLayoutCard.LotteStyle.ADAPTER.redact(lotte_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CreativeAsset creativeAsset = (CreativeAsset) obj;
        reverseProtoWriter.writeBytes(creativeAsset.unknownFields());
        if (creativeAsset.getLotte_style() != null) {
            LotteInfoLayoutCard.LotteStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, creativeAsset.getLotte_style());
        }
        if (!Intrinsics.e(creativeAsset.getAsset_media_type(), com.swiggy.gandalf.widgets.v2.CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            com.swiggy.gandalf.widgets.v2.CreativeType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, creativeAsset.getAsset_media_type());
        }
        if (Intrinsics.e(creativeAsset.getAsset_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, creativeAsset.getAsset_id());
    }
}
