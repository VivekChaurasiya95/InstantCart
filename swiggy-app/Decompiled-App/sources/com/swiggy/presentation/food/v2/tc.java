package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class tc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        DiscoverCardLayout discoverCardLayoutDecode = null;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StoryDiscoverCard(arrayList, discoverCardLayoutDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(StoryDiscoverCard.StoryCardInfo.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                discoverCardLayoutDecode = DiscoverCardLayout.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StoryDiscoverCard storyDiscoverCard = (StoryDiscoverCard) obj;
        StoryDiscoverCard.StoryCardInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, storyDiscoverCard.getCards());
        if (storyDiscoverCard.getLayout() != null) {
            DiscoverCardLayout.ADAPTER.encodeWithTag(protoWriter, 2, storyDiscoverCard.getLayout());
        }
        if (!Intrinsics.e(storyDiscoverCard.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, storyDiscoverCard.getCollection_id());
        }
        protoWriter.writeBytes(storyDiscoverCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StoryDiscoverCard storyDiscoverCard = (StoryDiscoverCard) obj;
        int iEncodedSizeWithTag = StoryDiscoverCard.StoryCardInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, storyDiscoverCard.getCards()) + storyDiscoverCard.unknownFields().e();
        if (storyDiscoverCard.getLayout() != null) {
            iEncodedSizeWithTag += DiscoverCardLayout.ADAPTER.encodedSizeWithTag(2, storyDiscoverCard.getLayout());
        }
        return !Intrinsics.e(storyDiscoverCard.getCollection_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, storyDiscoverCard.getCollection_id()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StoryDiscoverCard storyDiscoverCard = (StoryDiscoverCard) obj;
        List listM256redactElements = Internal.m256redactElements(storyDiscoverCard.getCards(), StoryDiscoverCard.StoryCardInfo.ADAPTER);
        DiscoverCardLayout layout = storyDiscoverCard.getLayout();
        return StoryDiscoverCard.a(storyDiscoverCard, listM256redactElements, layout != null ? DiscoverCardLayout.ADAPTER.redact(layout) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StoryDiscoverCard storyDiscoverCard = (StoryDiscoverCard) obj;
        reverseProtoWriter.writeBytes(storyDiscoverCard.unknownFields());
        if (!Intrinsics.e(storyDiscoverCard.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, storyDiscoverCard.getCollection_id());
        }
        if (storyDiscoverCard.getLayout() != null) {
            DiscoverCardLayout.ADAPTER.encodeWithTag(reverseProtoWriter, 2, storyDiscoverCard.getLayout());
        }
        StoryDiscoverCard.StoryCardInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, storyDiscoverCard.getCards());
    }
}
