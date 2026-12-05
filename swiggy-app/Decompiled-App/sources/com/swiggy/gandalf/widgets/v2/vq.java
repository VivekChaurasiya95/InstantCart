package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class vq extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f26841a;

    public vq(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.gandalf.widgets.v2.Videos", syntax, (Object) null, "swiggy/gandalf/widgets/v2/video_popup.proto");
        this.f26841a = LazyKt.lazy(new cp(1));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        Cta ctaDecode = null;
        FrequencyCapping frequencyCappingDecode = null;
        Analytics analyticsDecode = null;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Videos(strDecode, strDecode2, iIntValue, ctaDecode, linkedHashMap, frequencyCappingDecode, strDecode3, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 4:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    linkedHashMap.putAll((Map) ((ProtoAdapter) this.f26841a.getF87262a()).decode(protoReader));
                    break;
                case 6:
                    frequencyCappingDecode = FrequencyCapping.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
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
        Videos videos = (Videos) obj;
        if (!Intrinsics.e(videos.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, videos.getId());
        }
        if (!Intrinsics.e(videos.getUrl(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, videos.getUrl());
        }
        if (videos.getMax_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(videos.getMax_count()));
        }
        if (videos.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, videos.getCta());
        }
        ((ProtoAdapter) this.f26841a.getF87262a()).encodeWithTag(protoWriter, 5, videos.getMeta_info());
        if (videos.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(protoWriter, 6, videos.getFrequency_capping());
        }
        if (!Intrinsics.e(videos.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, videos.getEntity_type());
        }
        if (videos.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 8, videos.getAnalytics());
        }
        protoWriter.writeBytes(videos.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Videos videos = (Videos) obj;
        int iE = videos.unknownFields().e();
        if (!Intrinsics.e(videos.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, videos.getId());
        }
        if (!Intrinsics.e(videos.getUrl(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, videos.getUrl());
        }
        if (videos.getMax_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(videos.getMax_count()));
        }
        if (videos.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(4, videos.getCta());
        }
        int iEncodedSizeWithTag = ((ProtoAdapter) this.f26841a.getF87262a()).encodedSizeWithTag(5, videos.getMeta_info()) + iE;
        if (videos.getFrequency_capping() != null) {
            iEncodedSizeWithTag += FrequencyCapping.ADAPTER.encodedSizeWithTag(6, videos.getFrequency_capping());
        }
        if (!Intrinsics.e(videos.getEntity_type(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, videos.getEntity_type());
        }
        return videos.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(8, videos.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Videos videos = (Videos) obj;
        Cta cta = videos.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        FrequencyCapping frequency_capping = videos.getFrequency_capping();
        FrequencyCapping frequencyCappingRedact = frequency_capping != null ? FrequencyCapping.ADAPTER.redact(frequency_capping) : null;
        Analytics analytics = videos.getAnalytics();
        return Videos.a(videos, ctaRedact, frequencyCappingRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Videos videos = (Videos) obj;
        reverseProtoWriter.writeBytes(videos.unknownFields());
        if (videos.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 8, videos.getAnalytics());
        }
        if (!Intrinsics.e(videos.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, videos.getEntity_type());
        }
        if (videos.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(reverseProtoWriter, 6, videos.getFrequency_capping());
        }
        ((ProtoAdapter) this.f26841a.getF87262a()).encodeWithTag(reverseProtoWriter, 5, videos.getMeta_info());
        if (videos.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, videos.getCta());
        }
        if (videos.getMax_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(videos.getMax_count()));
        }
        if (!Intrinsics.e(videos.getUrl(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, videos.getUrl());
        }
        if (Intrinsics.e(videos.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, videos.getId());
    }
}
