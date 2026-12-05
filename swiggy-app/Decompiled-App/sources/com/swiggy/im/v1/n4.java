package com.swiggy.im.v1;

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
public final class n4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        ReelsCollectionCard.VideoItem.BorderConfig borderConfigDecode = null;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ReelsCollectionCard.VideoItem(strDecode, strDecode2, strDecode3, zBooleanValue, borderConfigDecode, ctaDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 5:
                    borderConfigDecode = ReelsCollectionCard.VideoItem.BorderConfig.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ReelsCollectionCard.VideoItem videoItem = (ReelsCollectionCard.VideoItem) obj;
        if (!Intrinsics.e(videoItem.getAutoplay_video_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, videoItem.getAutoplay_video_id());
        }
        if (!Intrinsics.e(videoItem.getThumbnail_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, videoItem.getThumbnail_id());
        }
        if (!Intrinsics.e(videoItem.getReel_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, videoItem.getReel_id());
        }
        if (videoItem.getIs_viewed()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(videoItem.getIs_viewed()));
        }
        if (videoItem.getBorder_config() != null) {
            ReelsCollectionCard.VideoItem.BorderConfig.ADAPTER.encodeWithTag(protoWriter, 5, videoItem.getBorder_config());
        }
        if (videoItem.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 6, videoItem.getCta());
        }
        if (videoItem.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 7, videoItem.getAnalytics());
        }
        protoWriter.writeBytes(videoItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReelsCollectionCard.VideoItem videoItem = (ReelsCollectionCard.VideoItem) obj;
        int iE = videoItem.unknownFields().e();
        if (!Intrinsics.e(videoItem.getAutoplay_video_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, videoItem.getAutoplay_video_id());
        }
        if (!Intrinsics.e(videoItem.getThumbnail_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, videoItem.getThumbnail_id());
        }
        if (!Intrinsics.e(videoItem.getReel_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, videoItem.getReel_id());
        }
        if (videoItem.getIs_viewed()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(videoItem.getIs_viewed()));
        }
        if (videoItem.getBorder_config() != null) {
            iE += ReelsCollectionCard.VideoItem.BorderConfig.ADAPTER.encodedSizeWithTag(5, videoItem.getBorder_config());
        }
        if (videoItem.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(6, videoItem.getCta());
        }
        return videoItem.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(7, videoItem.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ReelsCollectionCard.VideoItem videoItem = (ReelsCollectionCard.VideoItem) obj;
        ReelsCollectionCard.VideoItem.BorderConfig border_config = videoItem.getBorder_config();
        ReelsCollectionCard.VideoItem.BorderConfig borderConfigRedact = border_config != null ? ReelsCollectionCard.VideoItem.BorderConfig.ADAPTER.redact(border_config) : null;
        Cta cta = videoItem.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = videoItem.getAnalytics();
        return ReelsCollectionCard.VideoItem.a(videoItem, borderConfigRedact, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReelsCollectionCard.VideoItem videoItem = (ReelsCollectionCard.VideoItem) obj;
        reverseProtoWriter.writeBytes(videoItem.unknownFields());
        if (videoItem.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 7, videoItem.getAnalytics());
        }
        if (videoItem.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 6, videoItem.getCta());
        }
        if (videoItem.getBorder_config() != null) {
            ReelsCollectionCard.VideoItem.BorderConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 5, videoItem.getBorder_config());
        }
        if (videoItem.getIs_viewed()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(videoItem.getIs_viewed()));
        }
        if (!Intrinsics.e(videoItem.getReel_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, videoItem.getReel_id());
        }
        if (!Intrinsics.e(videoItem.getThumbnail_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, videoItem.getThumbnail_id());
        }
        if (Intrinsics.e(videoItem.getAutoplay_video_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, videoItem.getAutoplay_video_id());
    }
}
