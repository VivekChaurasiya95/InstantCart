package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class u extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        AnimationConfig animationConfigDecode = null;
        Style styleDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AnimatedMediaCards(arrayList, animationConfigDecode, styleDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(AnyMessage.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                animationConfigDecode = AnimationConfig.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                styleDecode = Style.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AnimatedMediaCards animatedMediaCards = (AnimatedMediaCards) obj;
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, animatedMediaCards.getCards());
        if (animatedMediaCards.getAnimation_config() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(protoWriter, 2, animatedMediaCards.getAnimation_config());
        }
        if (animatedMediaCards.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 3, animatedMediaCards.getStyle());
        }
        if (animatedMediaCards.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 4, animatedMediaCards.getAnalytics());
        }
        protoWriter.writeBytes(animatedMediaCards.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AnimatedMediaCards animatedMediaCards = (AnimatedMediaCards) obj;
        int iEncodedSizeWithTag = AnyMessage.ADAPTER.asRepeated().encodedSizeWithTag(1, animatedMediaCards.getCards()) + animatedMediaCards.unknownFields().e();
        if (animatedMediaCards.getAnimation_config() != null) {
            iEncodedSizeWithTag += AnimationConfig.ADAPTER.encodedSizeWithTag(2, animatedMediaCards.getAnimation_config());
        }
        if (animatedMediaCards.getStyle() != null) {
            iEncodedSizeWithTag += Style.ADAPTER.encodedSizeWithTag(3, animatedMediaCards.getStyle());
        }
        return animatedMediaCards.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(4, animatedMediaCards.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AnimatedMediaCards animatedMediaCards = (AnimatedMediaCards) obj;
        List listM256redactElements = Internal.m256redactElements(animatedMediaCards.getCards(), AnyMessage.ADAPTER);
        AnimationConfig animation_config = animatedMediaCards.getAnimation_config();
        AnimationConfig animationConfigRedact = animation_config != null ? AnimationConfig.ADAPTER.redact(animation_config) : null;
        Style style = animatedMediaCards.getStyle();
        Style styleRedact = style != null ? Style.ADAPTER.redact(style) : null;
        Analytics analytics = animatedMediaCards.getAnalytics();
        return new AnimatedMediaCards(listM256redactElements, animationConfigRedact, styleRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AnimatedMediaCards animatedMediaCards = (AnimatedMediaCards) obj;
        reverseProtoWriter.writeBytes(animatedMediaCards.unknownFields());
        if (animatedMediaCards.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 4, animatedMediaCards.getAnalytics());
        }
        if (animatedMediaCards.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 3, animatedMediaCards.getStyle());
        }
        if (animatedMediaCards.getAnimation_config() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 2, animatedMediaCards.getAnimation_config());
        }
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, animatedMediaCards.getCards());
    }
}
