package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        DineoutEntityLottie dineoutEntityLottieDecode = null;
        String strDecode = "";
        ImageInfoLayoutCard.Accessibility accessibilityDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ShareEntity(dineoutEntityLottieDecode, strDecode, accessibilityDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                dineoutEntityLottieDecode = DineoutEntityLottie.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                accessibilityDecode = ImageInfoLayoutCard.Accessibility.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ShareEntity shareEntity = (ShareEntity) obj;
        if (shareEntity.getEntity_lotte() != null) {
            DineoutEntityLottie.ADAPTER.encodeWithTag(protoWriter, 1, shareEntity.getEntity_lotte());
        }
        if (!Intrinsics.e(shareEntity.getShare_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, shareEntity.getShare_url());
        }
        if (shareEntity.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(protoWriter, 3, shareEntity.getAccessibility());
        }
        protoWriter.writeBytes(shareEntity.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ShareEntity shareEntity = (ShareEntity) obj;
        int iE = shareEntity.unknownFields().e();
        if (shareEntity.getEntity_lotte() != null) {
            iE += DineoutEntityLottie.ADAPTER.encodedSizeWithTag(1, shareEntity.getEntity_lotte());
        }
        if (!Intrinsics.e(shareEntity.getShare_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, shareEntity.getShare_url());
        }
        return shareEntity.getAccessibility() != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.encodedSizeWithTag(3, shareEntity.getAccessibility()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ShareEntity shareEntity = (ShareEntity) obj;
        DineoutEntityLottie entity_lotte = shareEntity.getEntity_lotte();
        DineoutEntityLottie dineoutEntityLottieRedact = entity_lotte != null ? DineoutEntityLottie.ADAPTER.redact(entity_lotte) : null;
        ImageInfoLayoutCard.Accessibility accessibility = shareEntity.getAccessibility();
        return ShareEntity.a(shareEntity, dineoutEntityLottieRedact, accessibility != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.redact(accessibility) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ShareEntity shareEntity = (ShareEntity) obj;
        reverseProtoWriter.writeBytes(shareEntity.unknownFields());
        if (shareEntity.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 3, shareEntity.getAccessibility());
        }
        if (!Intrinsics.e(shareEntity.getShare_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, shareEntity.getShare_url());
        }
        if (shareEntity.getEntity_lotte() != null) {
            DineoutEntityLottie.ADAPTER.encodeWithTag(reverseProtoWriter, 1, shareEntity.getEntity_lotte());
        }
    }
}
