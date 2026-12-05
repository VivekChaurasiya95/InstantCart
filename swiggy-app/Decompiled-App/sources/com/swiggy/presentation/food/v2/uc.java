package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class uc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        DiscoverCardEntity discoverCardEntityDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StoryDiscoverCard.StoryCardInfo(discoverCardEntityDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                discoverCardEntityDecode = DiscoverCardEntity.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StoryDiscoverCard.StoryCardInfo storyCardInfo = (StoryDiscoverCard.StoryCardInfo) obj;
        if (storyCardInfo.getEntity() != null) {
            DiscoverCardEntity.ADAPTER.encodeWithTag(protoWriter, 1, storyCardInfo.getEntity());
        }
        protoWriter.writeBytes(storyCardInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StoryDiscoverCard.StoryCardInfo storyCardInfo = (StoryDiscoverCard.StoryCardInfo) obj;
        int iE = storyCardInfo.unknownFields().e();
        return storyCardInfo.getEntity() != null ? DiscoverCardEntity.ADAPTER.encodedSizeWithTag(1, storyCardInfo.getEntity()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DiscoverCardEntity entity = ((StoryDiscoverCard.StoryCardInfo) obj).getEntity();
        return new StoryDiscoverCard.StoryCardInfo(entity != null ? DiscoverCardEntity.ADAPTER.redact(entity) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StoryDiscoverCard.StoryCardInfo storyCardInfo = (StoryDiscoverCard.StoryCardInfo) obj;
        reverseProtoWriter.writeBytes(storyCardInfo.unknownFields());
        if (storyCardInfo.getEntity() != null) {
            DiscoverCardEntity.ADAPTER.encodeWithTag(reverseProtoWriter, 1, storyCardInfo.getEntity());
        }
    }
}
