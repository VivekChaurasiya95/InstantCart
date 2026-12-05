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
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class t extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Header headerDecode = null;
        AnimationConfig animationConfigDecode = null;
        ContainerStyle containerStyleDecode = null;
        Analytics analyticsDecode = null;
        ScrollAnchor scrollAnchorDecode = null;
        String strDecode = "";
        Layout layoutDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AnimatedCarouselCard(headerDecode, layoutDecode, arrayList, animationConfigDecode, containerStyleDecode, analyticsDecode, strDecode, scrollAnchorDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    headerDecode = Header.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    layoutDecode = Layout.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    arrayList.add(AnyMessage.ADAPTER.decode(protoReader));
                    break;
                case 4:
                    animationConfigDecode = AnimationConfig.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    containerStyleDecode = ContainerStyle.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    scrollAnchorDecode = ScrollAnchor.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AnimatedCarouselCard animatedCarouselCard = (AnimatedCarouselCard) obj;
        if (animatedCarouselCard.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(protoWriter, 1, animatedCarouselCard.getHeader_());
        }
        if (animatedCarouselCard.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(protoWriter, 2, animatedCarouselCard.getLayout());
        }
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, animatedCarouselCard.getInfo());
        if (animatedCarouselCard.getAnimation() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(protoWriter, 4, animatedCarouselCard.getAnimation());
        }
        if (animatedCarouselCard.getStyle() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 5, animatedCarouselCard.getStyle());
        }
        if (animatedCarouselCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, animatedCarouselCard.getAnalytics());
        }
        if (!Intrinsics.e(animatedCarouselCard.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, animatedCarouselCard.getId());
        }
        if (animatedCarouselCard.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(protoWriter, 8, animatedCarouselCard.getScroll_anchor());
        }
        protoWriter.writeBytes(animatedCarouselCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AnimatedCarouselCard animatedCarouselCard = (AnimatedCarouselCard) obj;
        int iE = animatedCarouselCard.unknownFields().e();
        if (animatedCarouselCard.getHeader_() != null) {
            iE += Header.ADAPTER.encodedSizeWithTag(1, animatedCarouselCard.getHeader_());
        }
        if (animatedCarouselCard.getLayout() != null) {
            iE += Layout.ADAPTER.encodedSizeWithTag(2, animatedCarouselCard.getLayout());
        }
        int iEncodedSizeWithTag = AnyMessage.ADAPTER.asRepeated().encodedSizeWithTag(3, animatedCarouselCard.getInfo()) + iE;
        if (animatedCarouselCard.getAnimation() != null) {
            iEncodedSizeWithTag += AnimationConfig.ADAPTER.encodedSizeWithTag(4, animatedCarouselCard.getAnimation());
        }
        if (animatedCarouselCard.getStyle() != null) {
            iEncodedSizeWithTag += ContainerStyle.ADAPTER.encodedSizeWithTag(5, animatedCarouselCard.getStyle());
        }
        if (animatedCarouselCard.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(6, animatedCarouselCard.getAnalytics());
        }
        if (!Intrinsics.e(animatedCarouselCard.getId(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, animatedCarouselCard.getId());
        }
        return animatedCarouselCard.getScroll_anchor() != null ? ScrollAnchor.ADAPTER.encodedSizeWithTag(8, animatedCarouselCard.getScroll_anchor()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AnimatedCarouselCard animatedCarouselCard = (AnimatedCarouselCard) obj;
        Header header_ = animatedCarouselCard.getHeader_();
        Header headerRedact = header_ != null ? Header.ADAPTER.redact(header_) : null;
        Layout layout = animatedCarouselCard.getLayout();
        Layout layoutRedact = layout != null ? Layout.ADAPTER.redact(layout) : null;
        List listM256redactElements = Internal.m256redactElements(animatedCarouselCard.getInfo(), AnyMessage.ADAPTER);
        AnimationConfig animation = animatedCarouselCard.getAnimation();
        AnimationConfig animationConfigRedact = animation != null ? AnimationConfig.ADAPTER.redact(animation) : null;
        ContainerStyle style = animatedCarouselCard.getStyle();
        ContainerStyle containerStyleRedact = style != null ? ContainerStyle.ADAPTER.redact(style) : null;
        Analytics analytics = animatedCarouselCard.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        ScrollAnchor scroll_anchor = animatedCarouselCard.getScroll_anchor();
        return AnimatedCarouselCard.a(animatedCarouselCard, headerRedact, layoutRedact, listM256redactElements, animationConfigRedact, containerStyleRedact, analyticsRedact, scroll_anchor != null ? ScrollAnchor.ADAPTER.redact(scroll_anchor) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AnimatedCarouselCard animatedCarouselCard = (AnimatedCarouselCard) obj;
        reverseProtoWriter.writeBytes(animatedCarouselCard.unknownFields());
        if (animatedCarouselCard.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(reverseProtoWriter, 8, animatedCarouselCard.getScroll_anchor());
        }
        if (!Intrinsics.e(animatedCarouselCard.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, animatedCarouselCard.getId());
        }
        if (animatedCarouselCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, animatedCarouselCard.getAnalytics());
        }
        if (animatedCarouselCard.getStyle() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 5, animatedCarouselCard.getStyle());
        }
        if (animatedCarouselCard.getAnimation() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 4, animatedCarouselCard.getAnimation());
        }
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, animatedCarouselCard.getInfo());
        if (animatedCarouselCard.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(reverseProtoWriter, 2, animatedCarouselCard.getLayout());
        }
        if (animatedCarouselCard.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(reverseProtoWriter, 1, animatedCarouselCard.getHeader_());
        }
    }
}
