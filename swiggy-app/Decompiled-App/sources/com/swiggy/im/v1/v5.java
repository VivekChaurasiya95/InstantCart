package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.MediaConfig;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Item itemDecode = null;
        TopPicksCard.Tag tagDecode = null;
        MediaConfig mediaConfigDecode = null;
        TopPicksCard.TopPicksInfoCard.TopPicksThemeConfig topPicksThemeConfigDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TopPicksCard.TopPicksInfoCard(strDecode, itemDecode, tagDecode, mediaConfigDecode, topPicksThemeConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                itemDecode = Item.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                tagDecode = TopPicksCard.Tag.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                mediaConfigDecode = MediaConfig.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                topPicksThemeConfigDecode = TopPicksCard.TopPicksInfoCard.TopPicksThemeConfig.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TopPicksCard.TopPicksInfoCard topPicksInfoCard = (TopPicksCard.TopPicksInfoCard) obj;
        if (!Intrinsics.e(topPicksInfoCard.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, topPicksInfoCard.getImage_id());
        }
        if (topPicksInfoCard.getItem() != null) {
            Item.ADAPTER.encodeWithTag(protoWriter, 2, topPicksInfoCard.getItem());
        }
        if (topPicksInfoCard.getTag() != null) {
            TopPicksCard.Tag.ADAPTER.encodeWithTag(protoWriter, 3, topPicksInfoCard.getTag());
        }
        if (topPicksInfoCard.getMedia() != null) {
            MediaConfig.ADAPTER.encodeWithTag(protoWriter, 4, topPicksInfoCard.getMedia());
        }
        if (topPicksInfoCard.getTop_picks_theme_config() != null) {
            TopPicksCard.TopPicksInfoCard.TopPicksThemeConfig.ADAPTER.encodeWithTag(protoWriter, 5, topPicksInfoCard.getTop_picks_theme_config());
        }
        protoWriter.writeBytes(topPicksInfoCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TopPicksCard.TopPicksInfoCard topPicksInfoCard = (TopPicksCard.TopPicksInfoCard) obj;
        int iE = topPicksInfoCard.unknownFields().e();
        if (!Intrinsics.e(topPicksInfoCard.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, topPicksInfoCard.getImage_id());
        }
        if (topPicksInfoCard.getItem() != null) {
            iE += Item.ADAPTER.encodedSizeWithTag(2, topPicksInfoCard.getItem());
        }
        if (topPicksInfoCard.getTag() != null) {
            iE += TopPicksCard.Tag.ADAPTER.encodedSizeWithTag(3, topPicksInfoCard.getTag());
        }
        if (topPicksInfoCard.getMedia() != null) {
            iE += MediaConfig.ADAPTER.encodedSizeWithTag(4, topPicksInfoCard.getMedia());
        }
        return topPicksInfoCard.getTop_picks_theme_config() != null ? TopPicksCard.TopPicksInfoCard.TopPicksThemeConfig.ADAPTER.encodedSizeWithTag(5, topPicksInfoCard.getTop_picks_theme_config()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TopPicksCard.TopPicksInfoCard topPicksInfoCard = (TopPicksCard.TopPicksInfoCard) obj;
        Item item = topPicksInfoCard.getItem();
        Item itemRedact = item != null ? Item.ADAPTER.redact(item) : null;
        TopPicksCard.Tag tag = topPicksInfoCard.getTag();
        TopPicksCard.Tag tagRedact = tag != null ? TopPicksCard.Tag.ADAPTER.redact(tag) : null;
        MediaConfig media = topPicksInfoCard.getMedia();
        MediaConfig mediaConfigRedact = media != null ? MediaConfig.ADAPTER.redact(media) : null;
        TopPicksCard.TopPicksInfoCard.TopPicksThemeConfig top_picks_theme_config = topPicksInfoCard.getTop_picks_theme_config();
        return TopPicksCard.TopPicksInfoCard.a(topPicksInfoCard, itemRedact, tagRedact, mediaConfigRedact, top_picks_theme_config != null ? TopPicksCard.TopPicksInfoCard.TopPicksThemeConfig.ADAPTER.redact(top_picks_theme_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TopPicksCard.TopPicksInfoCard topPicksInfoCard = (TopPicksCard.TopPicksInfoCard) obj;
        reverseProtoWriter.writeBytes(topPicksInfoCard.unknownFields());
        if (topPicksInfoCard.getTop_picks_theme_config() != null) {
            TopPicksCard.TopPicksInfoCard.TopPicksThemeConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 5, topPicksInfoCard.getTop_picks_theme_config());
        }
        if (topPicksInfoCard.getMedia() != null) {
            MediaConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 4, topPicksInfoCard.getMedia());
        }
        if (topPicksInfoCard.getTag() != null) {
            TopPicksCard.Tag.ADAPTER.encodeWithTag(reverseProtoWriter, 3, topPicksInfoCard.getTag());
        }
        if (topPicksInfoCard.getItem() != null) {
            Item.ADAPTER.encodeWithTag(reverseProtoWriter, 2, topPicksInfoCard.getItem());
        }
        if (Intrinsics.e(topPicksInfoCard.getImage_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, topPicksInfoCard.getImage_id());
    }
}
