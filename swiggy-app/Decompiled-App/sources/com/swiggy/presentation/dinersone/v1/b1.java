package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        TileType.TILE_TYPE_INVALID tile_type_invalid = TileType.TILE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        TileCaptionSection tileCaptionSectionDecode = null;
        Analytics analyticsDecode = null;
        Cta ctaDecode = null;
        String strDecode = "";
        TileType tileTypeDecode = tile_type_invalid;
        TileMediaSection tileMediaSectionDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new EntityTile(tileTypeDecode, tileMediaSectionDecode, tileCaptionSectionDecode, analyticsDecode, ctaDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    try {
                        tileTypeDecode = TileType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 2:
                    tileMediaSectionDecode = TileMediaSection.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    tileCaptionSectionDecode = TileCaptionSection.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EntityTile entityTile = (EntityTile) obj;
        if (!Intrinsics.e(entityTile.getTile_type(), TileType.TILE_TYPE_INVALID.INSTANCE)) {
            TileType.ADAPTER.encodeWithTag(protoWriter, 1, entityTile.getTile_type());
        }
        if (entityTile.getMedia_section() != null) {
            TileMediaSection.ADAPTER.encodeWithTag(protoWriter, 2, entityTile.getMedia_section());
        }
        if (entityTile.getCaption_section() != null) {
            TileCaptionSection.ADAPTER.encodeWithTag(protoWriter, 3, entityTile.getCaption_section());
        }
        if (entityTile.getAnalytics_info() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 4, entityTile.getAnalytics_info());
        }
        if (entityTile.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, entityTile.getCta());
        }
        if (!Intrinsics.e(entityTile.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, entityTile.getEntity_id());
        }
        protoWriter.writeBytes(entityTile.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EntityTile entityTile = (EntityTile) obj;
        int iE = entityTile.unknownFields().e();
        if (!Intrinsics.e(entityTile.getTile_type(), TileType.TILE_TYPE_INVALID.INSTANCE)) {
            iE += TileType.ADAPTER.encodedSizeWithTag(1, entityTile.getTile_type());
        }
        if (entityTile.getMedia_section() != null) {
            iE += TileMediaSection.ADAPTER.encodedSizeWithTag(2, entityTile.getMedia_section());
        }
        if (entityTile.getCaption_section() != null) {
            iE += TileCaptionSection.ADAPTER.encodedSizeWithTag(3, entityTile.getCaption_section());
        }
        if (entityTile.getAnalytics_info() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(4, entityTile.getAnalytics_info());
        }
        if (entityTile.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(5, entityTile.getCta());
        }
        return !Intrinsics.e(entityTile.getEntity_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(6, entityTile.getEntity_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        EntityTile entityTile = (EntityTile) obj;
        TileMediaSection media_section = entityTile.getMedia_section();
        TileMediaSection tileMediaSectionRedact = media_section != null ? TileMediaSection.ADAPTER.redact(media_section) : null;
        TileCaptionSection caption_section = entityTile.getCaption_section();
        TileCaptionSection tileCaptionSectionRedact = caption_section != null ? TileCaptionSection.ADAPTER.redact(caption_section) : null;
        Analytics analytics_info = entityTile.getAnalytics_info();
        Analytics analyticsRedact = analytics_info != null ? Analytics.ADAPTER.redact(analytics_info) : null;
        Cta cta = entityTile.getCta();
        return EntityTile.a(entityTile, tileMediaSectionRedact, tileCaptionSectionRedact, analyticsRedact, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EntityTile entityTile = (EntityTile) obj;
        reverseProtoWriter.writeBytes(entityTile.unknownFields());
        if (!Intrinsics.e(entityTile.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, entityTile.getEntity_id());
        }
        if (entityTile.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, entityTile.getCta());
        }
        if (entityTile.getAnalytics_info() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 4, entityTile.getAnalytics_info());
        }
        if (entityTile.getCaption_section() != null) {
            TileCaptionSection.ADAPTER.encodeWithTag(reverseProtoWriter, 3, entityTile.getCaption_section());
        }
        if (entityTile.getMedia_section() != null) {
            TileMediaSection.ADAPTER.encodeWithTag(reverseProtoWriter, 2, entityTile.getMedia_section());
        }
        if (Intrinsics.e(entityTile.getTile_type(), TileType.TILE_TYPE_INVALID.INSTANCE)) {
            return;
        }
        TileType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, entityTile.getTile_type());
    }
}
