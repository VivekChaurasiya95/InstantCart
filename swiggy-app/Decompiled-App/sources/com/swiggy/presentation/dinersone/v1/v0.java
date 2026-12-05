package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Rating;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        LocationInfo locationInfoDecode = null;
        TimingsInfo timingsInfoDecode = null;
        ActionButton actionButtonDecode = null;
        Rating ratingDecode = null;
        EntityShortInfo.EntityTypeInfo entityTypeInfoDecode = null;
        EntityShortInfo.EntityInfoStyle entityInfoStyleDecode = null;
        FavouriteEntity favouriteEntityDecode = null;
        ShareEntity shareEntityDecode = null;
        EntityShortInfo.EntityAttributes entityAttributesDecode = null;
        TextInfo textInfoDecode = null;
        EntityShortInfo.Callout calloutDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str = strDecode;
            if (iNextTag == -1) {
                return new EntityShortInfo(str, locationInfoDecode, timingsInfoDecode, actionButtonDecode, ratingDecode, entityTypeInfoDecode, entityInfoStyleDecode, favouriteEntityDecode, shareEntityDecode, entityAttributesDecode, textInfoDecode, calloutDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 2:
                    locationInfoDecode = LocationInfo.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    timingsInfoDecode = TimingsInfo.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    actionButtonDecode = ActionButton.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    ratingDecode = Rating.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    entityTypeInfoDecode = EntityShortInfo.EntityTypeInfo.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    entityInfoStyleDecode = EntityShortInfo.EntityInfoStyle.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    favouriteEntityDecode = FavouriteEntity.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    shareEntityDecode = ShareEntity.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    entityAttributesDecode = EntityShortInfo.EntityAttributes.ADAPTER.decode(protoReader);
                    break;
                case 11:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 12:
                    calloutDecode = EntityShortInfo.Callout.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            strDecode = str;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EntityShortInfo entityShortInfo = (EntityShortInfo) obj;
        if (!Intrinsics.e(entityShortInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, entityShortInfo.getName());
        }
        if (entityShortInfo.getLocation_info() != null) {
            LocationInfo.ADAPTER.encodeWithTag(protoWriter, 2, entityShortInfo.getLocation_info());
        }
        if (entityShortInfo.getTimings_info() != null) {
            TimingsInfo.ADAPTER.encodeWithTag(protoWriter, 3, entityShortInfo.getTimings_info());
        }
        if (entityShortInfo.getCall_detail() != null) {
            ActionButton.ADAPTER.encodeWithTag(protoWriter, 4, entityShortInfo.getCall_detail());
        }
        if (entityShortInfo.getRatings_info() != null) {
            Rating.ADAPTER.encodeWithTag(protoWriter, 5, entityShortInfo.getRatings_info());
        }
        if (entityShortInfo.getType_info() != null) {
            EntityShortInfo.EntityTypeInfo.ADAPTER.encodeWithTag(protoWriter, 6, entityShortInfo.getType_info());
        }
        if (entityShortInfo.getStyle() != null) {
            EntityShortInfo.EntityInfoStyle.ADAPTER.encodeWithTag(protoWriter, 7, entityShortInfo.getStyle());
        }
        if (entityShortInfo.getFavourite() != null) {
            FavouriteEntity.ADAPTER.encodeWithTag(protoWriter, 8, entityShortInfo.getFavourite());
        }
        if (entityShortInfo.getShare() != null) {
            ShareEntity.ADAPTER.encodeWithTag(protoWriter, 9, entityShortInfo.getShare());
        }
        if (entityShortInfo.getEntity_attributes() != null) {
            EntityShortInfo.EntityAttributes.ADAPTER.encodeWithTag(protoWriter, 10, entityShortInfo.getEntity_attributes());
        }
        if (entityShortInfo.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 11, entityShortInfo.getTitle());
        }
        if (entityShortInfo.getCallout() != null) {
            EntityShortInfo.Callout.ADAPTER.encodeWithTag(protoWriter, 12, entityShortInfo.getCallout());
        }
        protoWriter.writeBytes(entityShortInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EntityShortInfo entityShortInfo = (EntityShortInfo) obj;
        int iE = entityShortInfo.unknownFields().e();
        if (!Intrinsics.e(entityShortInfo.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, entityShortInfo.getName());
        }
        if (entityShortInfo.getLocation_info() != null) {
            iE += LocationInfo.ADAPTER.encodedSizeWithTag(2, entityShortInfo.getLocation_info());
        }
        if (entityShortInfo.getTimings_info() != null) {
            iE += TimingsInfo.ADAPTER.encodedSizeWithTag(3, entityShortInfo.getTimings_info());
        }
        if (entityShortInfo.getCall_detail() != null) {
            iE += ActionButton.ADAPTER.encodedSizeWithTag(4, entityShortInfo.getCall_detail());
        }
        if (entityShortInfo.getRatings_info() != null) {
            iE += Rating.ADAPTER.encodedSizeWithTag(5, entityShortInfo.getRatings_info());
        }
        if (entityShortInfo.getType_info() != null) {
            iE += EntityShortInfo.EntityTypeInfo.ADAPTER.encodedSizeWithTag(6, entityShortInfo.getType_info());
        }
        if (entityShortInfo.getStyle() != null) {
            iE += EntityShortInfo.EntityInfoStyle.ADAPTER.encodedSizeWithTag(7, entityShortInfo.getStyle());
        }
        if (entityShortInfo.getFavourite() != null) {
            iE += FavouriteEntity.ADAPTER.encodedSizeWithTag(8, entityShortInfo.getFavourite());
        }
        if (entityShortInfo.getShare() != null) {
            iE += ShareEntity.ADAPTER.encodedSizeWithTag(9, entityShortInfo.getShare());
        }
        if (entityShortInfo.getEntity_attributes() != null) {
            iE += EntityShortInfo.EntityAttributes.ADAPTER.encodedSizeWithTag(10, entityShortInfo.getEntity_attributes());
        }
        if (entityShortInfo.getTitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(11, entityShortInfo.getTitle());
        }
        return entityShortInfo.getCallout() != null ? EntityShortInfo.Callout.ADAPTER.encodedSizeWithTag(12, entityShortInfo.getCallout()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        EntityShortInfo entityShortInfo = (EntityShortInfo) obj;
        LocationInfo location_info = entityShortInfo.getLocation_info();
        LocationInfo locationInfoRedact = location_info != null ? LocationInfo.ADAPTER.redact(location_info) : null;
        TimingsInfo timings_info = entityShortInfo.getTimings_info();
        TimingsInfo timingsInfoRedact = timings_info != null ? TimingsInfo.ADAPTER.redact(timings_info) : null;
        ActionButton call_detail = entityShortInfo.getCall_detail();
        ActionButton actionButtonRedact = call_detail != null ? ActionButton.ADAPTER.redact(call_detail) : null;
        Rating ratings_info = entityShortInfo.getRatings_info();
        Rating ratingRedact = ratings_info != null ? Rating.ADAPTER.redact(ratings_info) : null;
        EntityShortInfo.EntityTypeInfo type_info = entityShortInfo.getType_info();
        EntityShortInfo.EntityTypeInfo entityTypeInfoRedact = type_info != null ? EntityShortInfo.EntityTypeInfo.ADAPTER.redact(type_info) : null;
        EntityShortInfo.EntityInfoStyle style = entityShortInfo.getStyle();
        EntityShortInfo.EntityInfoStyle entityInfoStyleRedact = style != null ? EntityShortInfo.EntityInfoStyle.ADAPTER.redact(style) : null;
        FavouriteEntity favourite = entityShortInfo.getFavourite();
        FavouriteEntity favouriteEntityRedact = favourite != null ? FavouriteEntity.ADAPTER.redact(favourite) : null;
        ShareEntity share = entityShortInfo.getShare();
        ShareEntity shareEntityRedact = share != null ? ShareEntity.ADAPTER.redact(share) : null;
        EntityShortInfo.EntityAttributes entity_attributes = entityShortInfo.getEntity_attributes();
        EntityShortInfo.EntityAttributes entityAttributesRedact = entity_attributes != null ? EntityShortInfo.EntityAttributes.ADAPTER.redact(entity_attributes) : null;
        TextInfo title = entityShortInfo.getTitle();
        TextInfo textInfoRedact = title != null ? TextInfo.ADAPTER.redact(title) : null;
        EntityShortInfo.Callout callout = entityShortInfo.getCallout();
        return EntityShortInfo.a(entityShortInfo, locationInfoRedact, timingsInfoRedact, actionButtonRedact, ratingRedact, entityTypeInfoRedact, entityInfoStyleRedact, favouriteEntityRedact, shareEntityRedact, entityAttributesRedact, textInfoRedact, callout != null ? EntityShortInfo.Callout.ADAPTER.redact(callout) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EntityShortInfo entityShortInfo = (EntityShortInfo) obj;
        reverseProtoWriter.writeBytes(entityShortInfo.unknownFields());
        if (entityShortInfo.getCallout() != null) {
            EntityShortInfo.Callout.ADAPTER.encodeWithTag(reverseProtoWriter, 12, entityShortInfo.getCallout());
        }
        if (entityShortInfo.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 11, entityShortInfo.getTitle());
        }
        if (entityShortInfo.getEntity_attributes() != null) {
            EntityShortInfo.EntityAttributes.ADAPTER.encodeWithTag(reverseProtoWriter, 10, entityShortInfo.getEntity_attributes());
        }
        if (entityShortInfo.getShare() != null) {
            ShareEntity.ADAPTER.encodeWithTag(reverseProtoWriter, 9, entityShortInfo.getShare());
        }
        if (entityShortInfo.getFavourite() != null) {
            FavouriteEntity.ADAPTER.encodeWithTag(reverseProtoWriter, 8, entityShortInfo.getFavourite());
        }
        if (entityShortInfo.getStyle() != null) {
            EntityShortInfo.EntityInfoStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 7, entityShortInfo.getStyle());
        }
        if (entityShortInfo.getType_info() != null) {
            EntityShortInfo.EntityTypeInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 6, entityShortInfo.getType_info());
        }
        if (entityShortInfo.getRatings_info() != null) {
            Rating.ADAPTER.encodeWithTag(reverseProtoWriter, 5, entityShortInfo.getRatings_info());
        }
        if (entityShortInfo.getCall_detail() != null) {
            ActionButton.ADAPTER.encodeWithTag(reverseProtoWriter, 4, entityShortInfo.getCall_detail());
        }
        if (entityShortInfo.getTimings_info() != null) {
            TimingsInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, entityShortInfo.getTimings_info());
        }
        if (entityShortInfo.getLocation_info() != null) {
            LocationInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, entityShortInfo.getLocation_info());
        }
        if (Intrinsics.e(entityShortInfo.getName(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, entityShortInfo.getName());
    }
}
