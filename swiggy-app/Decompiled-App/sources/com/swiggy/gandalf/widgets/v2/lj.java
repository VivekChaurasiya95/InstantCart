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
public final class lj extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        PastOrderIconEnum pastOrderIconEnumDecode = PastOrderIconEnum.PAST_ORDER_ICON_ENUM_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        int iIntValue = 0;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RatingInfo(zBooleanValue, strDecode, iIntValue, strDecode2, pastOrderIconEnumDecode, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    try {
                        pastOrderIconEnumDecode = PastOrderIconEnum.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 6:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RatingInfo ratingInfo = (RatingInfo) obj;
        if (ratingInfo.getIs_rating_applicable()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(ratingInfo.getIs_rating_applicable()));
        }
        if (!Intrinsics.e(ratingInfo.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, ratingInfo.getText());
        }
        if (ratingInfo.getRating() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(ratingInfo.getRating()));
        }
        if (!Intrinsics.e(ratingInfo.getRating_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, ratingInfo.getRating_text());
        }
        if (!Intrinsics.e(ratingInfo.getStar_icon(), PastOrderIconEnum.PAST_ORDER_ICON_ENUM_INVALID.INSTANCE)) {
            PastOrderIconEnum.ADAPTER.encodeWithTag(protoWriter, 5, ratingInfo.getStar_icon());
        }
        if (!Intrinsics.e(ratingInfo.getAsset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, ratingInfo.getAsset_id());
        }
        protoWriter.writeBytes(ratingInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RatingInfo ratingInfo = (RatingInfo) obj;
        int iE = ratingInfo.unknownFields().e();
        if (ratingInfo.getIs_rating_applicable()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(ratingInfo.getIs_rating_applicable()));
        }
        if (!Intrinsics.e(ratingInfo.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, ratingInfo.getText());
        }
        if (ratingInfo.getRating() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(ratingInfo.getRating()));
        }
        if (!Intrinsics.e(ratingInfo.getRating_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, ratingInfo.getRating_text());
        }
        if (!Intrinsics.e(ratingInfo.getStar_icon(), PastOrderIconEnum.PAST_ORDER_ICON_ENUM_INVALID.INSTANCE)) {
            iE += PastOrderIconEnum.ADAPTER.encodedSizeWithTag(5, ratingInfo.getStar_icon());
        }
        return !Intrinsics.e(ratingInfo.getAsset_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(6, ratingInfo.getAsset_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RatingInfo.a((RatingInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RatingInfo ratingInfo = (RatingInfo) obj;
        reverseProtoWriter.writeBytes(ratingInfo.unknownFields());
        if (!Intrinsics.e(ratingInfo.getAsset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, ratingInfo.getAsset_id());
        }
        if (!Intrinsics.e(ratingInfo.getStar_icon(), PastOrderIconEnum.PAST_ORDER_ICON_ENUM_INVALID.INSTANCE)) {
            PastOrderIconEnum.ADAPTER.encodeWithTag(reverseProtoWriter, 5, ratingInfo.getStar_icon());
        }
        if (!Intrinsics.e(ratingInfo.getRating_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, ratingInfo.getRating_text());
        }
        if (ratingInfo.getRating() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(ratingInfo.getRating()));
        }
        if (!Intrinsics.e(ratingInfo.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, ratingInfo.getText());
        }
        if (ratingInfo.getIs_rating_applicable()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(ratingInfo.getIs_rating_applicable()));
        }
    }
}
