package com.swiggy.presentation.food.v2;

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
public final class p6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Masthead.MediaType mediaTypeDecode = Masthead.MediaType.MEDIA_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Analytics analyticsDecode = null;
        Cta ctaDecode = null;
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Masthead.Media(strDecode2, strDecode, mediaTypeDecode, analyticsDecode, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                try {
                    mediaTypeDecode = Masthead.MediaType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 4) {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Masthead.Media media = (Masthead.Media) obj;
        if (!Intrinsics.e(media.getUrl(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, media.getUrl());
        }
        if (!Intrinsics.e(media.getThumbnail_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, media.getThumbnail_url());
        }
        if (!Intrinsics.e(media.getType(), Masthead.MediaType.MEDIA_TYPE_INVALID.INSTANCE)) {
            Masthead.MediaType.ADAPTER.encodeWithTag(protoWriter, 3, media.getType());
        }
        if (media.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 4, media.getAnalytics());
        }
        if (media.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, media.getCta());
        }
        protoWriter.writeBytes(media.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Masthead.Media media = (Masthead.Media) obj;
        int iE = media.unknownFields().e();
        if (!Intrinsics.e(media.getUrl(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, media.getUrl());
        }
        if (!Intrinsics.e(media.getThumbnail_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, media.getThumbnail_url());
        }
        if (!Intrinsics.e(media.getType(), Masthead.MediaType.MEDIA_TYPE_INVALID.INSTANCE)) {
            iE += Masthead.MediaType.ADAPTER.encodedSizeWithTag(3, media.getType());
        }
        if (media.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(4, media.getAnalytics());
        }
        return media.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(5, media.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Masthead.Media media = (Masthead.Media) obj;
        Analytics analytics = media.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        Cta cta = media.getCta();
        return Masthead.Media.a(media, analyticsRedact, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Masthead.Media media = (Masthead.Media) obj;
        reverseProtoWriter.writeBytes(media.unknownFields());
        if (media.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, media.getCta());
        }
        if (media.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 4, media.getAnalytics());
        }
        if (!Intrinsics.e(media.getType(), Masthead.MediaType.MEDIA_TYPE_INVALID.INSTANCE)) {
            Masthead.MediaType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, media.getType());
        }
        if (!Intrinsics.e(media.getThumbnail_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, media.getThumbnail_url());
        }
        if (Intrinsics.e(media.getUrl(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, media.getUrl());
    }
}
