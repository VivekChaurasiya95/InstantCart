package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Style;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Style styleDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new EntityTileList(arrayList, styleDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(EntityTile.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                styleDecode = Style.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EntityTileList entityTileList = (EntityTileList) obj;
        EntityTile.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, entityTileList.getEntity_tiles());
        if (entityTileList.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 2, entityTileList.getStyle());
        }
        if (entityTileList.getAnalytics_info() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 3, entityTileList.getAnalytics_info());
        }
        protoWriter.writeBytes(entityTileList.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EntityTileList entityTileList = (EntityTileList) obj;
        int iEncodedSizeWithTag = EntityTile.ADAPTER.asRepeated().encodedSizeWithTag(1, entityTileList.getEntity_tiles()) + entityTileList.unknownFields().e();
        if (entityTileList.getStyle() != null) {
            iEncodedSizeWithTag += Style.ADAPTER.encodedSizeWithTag(2, entityTileList.getStyle());
        }
        return entityTileList.getAnalytics_info() != null ? Analytics.ADAPTER.encodedSizeWithTag(3, entityTileList.getAnalytics_info()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        EntityTileList entityTileList = (EntityTileList) obj;
        List listM256redactElements = Internal.m256redactElements(entityTileList.getEntity_tiles(), EntityTile.ADAPTER);
        Style style = entityTileList.getStyle();
        Style styleRedact = style != null ? Style.ADAPTER.redact(style) : null;
        Analytics analytics_info = entityTileList.getAnalytics_info();
        return new EntityTileList(listM256redactElements, styleRedact, analytics_info != null ? Analytics.ADAPTER.redact(analytics_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EntityTileList entityTileList = (EntityTileList) obj;
        reverseProtoWriter.writeBytes(entityTileList.unknownFields());
        if (entityTileList.getAnalytics_info() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 3, entityTileList.getAnalytics_info());
        }
        if (entityTileList.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 2, entityTileList.getStyle());
        }
        EntityTile.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, entityTileList.getEntity_tiles());
    }
}
