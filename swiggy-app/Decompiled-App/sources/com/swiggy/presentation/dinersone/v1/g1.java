package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        DineoutEntityLottie dineoutEntityLottieDecode = null;
        boolean zBooleanValue = false;
        ImageInfoLayoutCard.Accessibility accessibilityDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FavouriteEntity(dineoutEntityLottieDecode, zBooleanValue, accessibilityDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                dineoutEntityLottieDecode = DineoutEntityLottie.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                accessibilityDecode = ImageInfoLayoutCard.Accessibility.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FavouriteEntity favouriteEntity = (FavouriteEntity) obj;
        if (favouriteEntity.getEntity_lotte() != null) {
            DineoutEntityLottie.ADAPTER.encodeWithTag(protoWriter, 1, favouriteEntity.getEntity_lotte());
        }
        if (favouriteEntity.getIs_favourite()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(favouriteEntity.getIs_favourite()));
        }
        if (favouriteEntity.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(protoWriter, 3, favouriteEntity.getAccessibility());
        }
        protoWriter.writeBytes(favouriteEntity.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FavouriteEntity favouriteEntity = (FavouriteEntity) obj;
        int iE = favouriteEntity.unknownFields().e();
        if (favouriteEntity.getEntity_lotte() != null) {
            iE += DineoutEntityLottie.ADAPTER.encodedSizeWithTag(1, favouriteEntity.getEntity_lotte());
        }
        if (favouriteEntity.getIs_favourite()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(favouriteEntity.getIs_favourite()));
        }
        return favouriteEntity.getAccessibility() != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.encodedSizeWithTag(3, favouriteEntity.getAccessibility()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FavouriteEntity favouriteEntity = (FavouriteEntity) obj;
        DineoutEntityLottie entity_lotte = favouriteEntity.getEntity_lotte();
        DineoutEntityLottie dineoutEntityLottieRedact = entity_lotte != null ? DineoutEntityLottie.ADAPTER.redact(entity_lotte) : null;
        ImageInfoLayoutCard.Accessibility accessibility = favouriteEntity.getAccessibility();
        return FavouriteEntity.a(favouriteEntity, dineoutEntityLottieRedact, accessibility != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.redact(accessibility) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FavouriteEntity favouriteEntity = (FavouriteEntity) obj;
        reverseProtoWriter.writeBytes(favouriteEntity.unknownFields());
        if (favouriteEntity.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 3, favouriteEntity.getAccessibility());
        }
        if (favouriteEntity.getIs_favourite()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(favouriteEntity.getIs_favourite()));
        }
        if (favouriteEntity.getEntity_lotte() != null) {
            DineoutEntityLottie.ADAPTER.encodeWithTag(reverseProtoWriter, 1, favouriteEntity.getEntity_lotte());
        }
    }
}
