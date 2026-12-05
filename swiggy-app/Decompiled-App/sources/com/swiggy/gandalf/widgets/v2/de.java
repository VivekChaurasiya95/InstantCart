package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class de extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        MediaInfoLayoutCard mediaInfoLayoutCardDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MapWidgetImmersiveAdsContainer(mediaInfoLayoutCardDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                mediaInfoLayoutCardDecode = MediaInfoLayoutCard.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MapWidgetImmersiveAdsContainer mapWidgetImmersiveAdsContainer = (MapWidgetImmersiveAdsContainer) obj;
        if (mapWidgetImmersiveAdsContainer.getMedia_card() != null) {
            MediaInfoLayoutCard.ADAPTER.encodeWithTag(protoWriter, 1, mapWidgetImmersiveAdsContainer.getMedia_card());
        }
        protoWriter.writeBytes(mapWidgetImmersiveAdsContainer.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MapWidgetImmersiveAdsContainer mapWidgetImmersiveAdsContainer = (MapWidgetImmersiveAdsContainer) obj;
        int iE = mapWidgetImmersiveAdsContainer.unknownFields().e();
        return mapWidgetImmersiveAdsContainer.getMedia_card() != null ? MediaInfoLayoutCard.ADAPTER.encodedSizeWithTag(1, mapWidgetImmersiveAdsContainer.getMedia_card()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MediaInfoLayoutCard media_card = ((MapWidgetImmersiveAdsContainer) obj).getMedia_card();
        return new MapWidgetImmersiveAdsContainer(media_card != null ? MediaInfoLayoutCard.ADAPTER.redact(media_card) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MapWidgetImmersiveAdsContainer mapWidgetImmersiveAdsContainer = (MapWidgetImmersiveAdsContainer) obj;
        reverseProtoWriter.writeBytes(mapWidgetImmersiveAdsContainer.unknownFields());
        if (mapWidgetImmersiveAdsContainer.getMedia_card() != null) {
            MediaInfoLayoutCard.ADAPTER.encodeWithTag(reverseProtoWriter, 1, mapWidgetImmersiveAdsContainer.getMedia_card());
        }
    }
}
