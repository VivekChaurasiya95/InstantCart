package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class kf extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Layout.AutoScrollConfig autoScrollConfigDecode = null;
        Layout.AutoScrollConfig autoScrollConfigDecode2 = null;
        Layout.AutoScrollConfig autoScrollConfigDecode3 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MultiTypeCreativeInfoWithStyle.CreativeScrollConfiguration(autoScrollConfigDecode, autoScrollConfigDecode2, autoScrollConfigDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                autoScrollConfigDecode = Layout.AutoScrollConfig.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                autoScrollConfigDecode2 = Layout.AutoScrollConfig.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                autoScrollConfigDecode3 = Layout.AutoScrollConfig.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MultiTypeCreativeInfoWithStyle.CreativeScrollConfiguration creativeScrollConfiguration = (MultiTypeCreativeInfoWithStyle.CreativeScrollConfiguration) obj;
        if (creativeScrollConfiguration.getImage_scroll_config() != null) {
            Layout.AutoScrollConfig.ADAPTER.encodeWithTag(protoWriter, 1, creativeScrollConfiguration.getImage_scroll_config());
        }
        if (creativeScrollConfiguration.getLotte_scroll_config() != null) {
            Layout.AutoScrollConfig.ADAPTER.encodeWithTag(protoWriter, 2, creativeScrollConfiguration.getLotte_scroll_config());
        }
        if (creativeScrollConfiguration.getVideo_scroll_config() != null) {
            Layout.AutoScrollConfig.ADAPTER.encodeWithTag(protoWriter, 3, creativeScrollConfiguration.getVideo_scroll_config());
        }
        protoWriter.writeBytes(creativeScrollConfiguration.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MultiTypeCreativeInfoWithStyle.CreativeScrollConfiguration creativeScrollConfiguration = (MultiTypeCreativeInfoWithStyle.CreativeScrollConfiguration) obj;
        int iE = creativeScrollConfiguration.unknownFields().e();
        if (creativeScrollConfiguration.getImage_scroll_config() != null) {
            iE += Layout.AutoScrollConfig.ADAPTER.encodedSizeWithTag(1, creativeScrollConfiguration.getImage_scroll_config());
        }
        if (creativeScrollConfiguration.getLotte_scroll_config() != null) {
            iE += Layout.AutoScrollConfig.ADAPTER.encodedSizeWithTag(2, creativeScrollConfiguration.getLotte_scroll_config());
        }
        return creativeScrollConfiguration.getVideo_scroll_config() != null ? Layout.AutoScrollConfig.ADAPTER.encodedSizeWithTag(3, creativeScrollConfiguration.getVideo_scroll_config()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MultiTypeCreativeInfoWithStyle.CreativeScrollConfiguration creativeScrollConfiguration = (MultiTypeCreativeInfoWithStyle.CreativeScrollConfiguration) obj;
        Layout.AutoScrollConfig image_scroll_config = creativeScrollConfiguration.getImage_scroll_config();
        Layout.AutoScrollConfig autoScrollConfigRedact = image_scroll_config != null ? Layout.AutoScrollConfig.ADAPTER.redact(image_scroll_config) : null;
        Layout.AutoScrollConfig lotte_scroll_config = creativeScrollConfiguration.getLotte_scroll_config();
        Layout.AutoScrollConfig autoScrollConfigRedact2 = lotte_scroll_config != null ? Layout.AutoScrollConfig.ADAPTER.redact(lotte_scroll_config) : null;
        Layout.AutoScrollConfig video_scroll_config = creativeScrollConfiguration.getVideo_scroll_config();
        return new MultiTypeCreativeInfoWithStyle.CreativeScrollConfiguration(autoScrollConfigRedact, autoScrollConfigRedact2, video_scroll_config != null ? Layout.AutoScrollConfig.ADAPTER.redact(video_scroll_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MultiTypeCreativeInfoWithStyle.CreativeScrollConfiguration creativeScrollConfiguration = (MultiTypeCreativeInfoWithStyle.CreativeScrollConfiguration) obj;
        reverseProtoWriter.writeBytes(creativeScrollConfiguration.unknownFields());
        if (creativeScrollConfiguration.getVideo_scroll_config() != null) {
            Layout.AutoScrollConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 3, creativeScrollConfiguration.getVideo_scroll_config());
        }
        if (creativeScrollConfiguration.getLotte_scroll_config() != null) {
            Layout.AutoScrollConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 2, creativeScrollConfiguration.getLotte_scroll_config());
        }
        if (creativeScrollConfiguration.getImage_scroll_config() != null) {
            Layout.AutoScrollConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 1, creativeScrollConfiguration.getImage_scroll_config());
        }
    }
}
