package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ve extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        MediaInfoOverlay.RenderType renderTypeDecode = MediaInfoOverlay.RenderType.RENDER_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        TextInfo textInfoDecode3 = null;
        CountdownTimer countdownTimerDecode = null;
        GradientStyle gradientStyleDecode = null;
        while (true) {
            MediaInfoOverlay.RenderType renderType = renderTypeDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new MediaInfoOverlay(textInfoDecode, textInfoDecode2, textInfoDecode3, countdownTimerDecode, gradientStyleDecode, renderType, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                        break;
                    case 2:
                        textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
                        break;
                    case 3:
                        textInfoDecode3 = TextInfo.ADAPTER.decode(protoReader);
                        break;
                    case 4:
                        countdownTimerDecode = CountdownTimer.ADAPTER.decode(protoReader);
                        break;
                    case 5:
                        gradientStyleDecode = GradientStyle.ADAPTER.decode(protoReader);
                        break;
                    case 6:
                        try {
                            renderTypeDecode = MediaInfoOverlay.RenderType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    default:
                        protoReader.readUnknownField(iNextTag);
                        break;
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MediaInfoOverlay mediaInfoOverlay = (MediaInfoOverlay) obj;
        if (mediaInfoOverlay.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, mediaInfoOverlay.getTitle());
        }
        if (mediaInfoOverlay.getSubtitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, mediaInfoOverlay.getSubtitle());
        }
        if (mediaInfoOverlay.getDescription() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 3, mediaInfoOverlay.getDescription());
        }
        if (mediaInfoOverlay.getCountdown() != null) {
            CountdownTimer.ADAPTER.encodeWithTag(protoWriter, 4, mediaInfoOverlay.getCountdown());
        }
        if (mediaInfoOverlay.getGradient() != null) {
            GradientStyle.ADAPTER.encodeWithTag(protoWriter, 5, mediaInfoOverlay.getGradient());
        }
        if (!Intrinsics.e(mediaInfoOverlay.getTitle_render_type(), MediaInfoOverlay.RenderType.RENDER_TYPE_INVALID.INSTANCE)) {
            MediaInfoOverlay.RenderType.ADAPTER.encodeWithTag(protoWriter, 6, mediaInfoOverlay.getTitle_render_type());
        }
        protoWriter.writeBytes(mediaInfoOverlay.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MediaInfoOverlay mediaInfoOverlay = (MediaInfoOverlay) obj;
        int iE = mediaInfoOverlay.unknownFields().e();
        if (mediaInfoOverlay.getTitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, mediaInfoOverlay.getTitle());
        }
        if (mediaInfoOverlay.getSubtitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, mediaInfoOverlay.getSubtitle());
        }
        if (mediaInfoOverlay.getDescription() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(3, mediaInfoOverlay.getDescription());
        }
        if (mediaInfoOverlay.getCountdown() != null) {
            iE += CountdownTimer.ADAPTER.encodedSizeWithTag(4, mediaInfoOverlay.getCountdown());
        }
        if (mediaInfoOverlay.getGradient() != null) {
            iE += GradientStyle.ADAPTER.encodedSizeWithTag(5, mediaInfoOverlay.getGradient());
        }
        return !Intrinsics.e(mediaInfoOverlay.getTitle_render_type(), MediaInfoOverlay.RenderType.RENDER_TYPE_INVALID.INSTANCE) ? MediaInfoOverlay.RenderType.ADAPTER.encodedSizeWithTag(6, mediaInfoOverlay.getTitle_render_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MediaInfoOverlay mediaInfoOverlay = (MediaInfoOverlay) obj;
        TextInfo title = mediaInfoOverlay.getTitle();
        TextInfo textInfoRedact = title != null ? TextInfo.ADAPTER.redact(title) : null;
        TextInfo subtitle = mediaInfoOverlay.getSubtitle();
        TextInfo textInfoRedact2 = subtitle != null ? TextInfo.ADAPTER.redact(subtitle) : null;
        TextInfo description = mediaInfoOverlay.getDescription();
        TextInfo textInfoRedact3 = description != null ? TextInfo.ADAPTER.redact(description) : null;
        CountdownTimer countdown = mediaInfoOverlay.getCountdown();
        CountdownTimer countdownTimerRedact = countdown != null ? CountdownTimer.ADAPTER.redact(countdown) : null;
        GradientStyle gradient = mediaInfoOverlay.getGradient();
        return MediaInfoOverlay.a(mediaInfoOverlay, textInfoRedact, textInfoRedact2, textInfoRedact3, countdownTimerRedact, gradient != null ? GradientStyle.ADAPTER.redact(gradient) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MediaInfoOverlay mediaInfoOverlay = (MediaInfoOverlay) obj;
        reverseProtoWriter.writeBytes(mediaInfoOverlay.unknownFields());
        if (!Intrinsics.e(mediaInfoOverlay.getTitle_render_type(), MediaInfoOverlay.RenderType.RENDER_TYPE_INVALID.INSTANCE)) {
            MediaInfoOverlay.RenderType.ADAPTER.encodeWithTag(reverseProtoWriter, 6, mediaInfoOverlay.getTitle_render_type());
        }
        if (mediaInfoOverlay.getGradient() != null) {
            GradientStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 5, mediaInfoOverlay.getGradient());
        }
        if (mediaInfoOverlay.getCountdown() != null) {
            CountdownTimer.ADAPTER.encodeWithTag(reverseProtoWriter, 4, mediaInfoOverlay.getCountdown());
        }
        if (mediaInfoOverlay.getDescription() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, mediaInfoOverlay.getDescription());
        }
        if (mediaInfoOverlay.getSubtitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, mediaInfoOverlay.getSubtitle());
        }
        if (mediaInfoOverlay.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, mediaInfoOverlay.getTitle());
        }
    }
}
