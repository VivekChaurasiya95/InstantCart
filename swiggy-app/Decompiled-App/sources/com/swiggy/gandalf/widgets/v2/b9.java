package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        InlineSuggestionContainer inlineSuggestionContainerDecode = null;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        String strDecode2 = "";
        AnimationConfig animationConfigDecode = null;
        Container.Background backgroundDecode = null;
        Container.ContainerSize containerSizeDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GlobalAutoSuggestion.InlineWidgets(zBooleanValue, strDecode, inlineSuggestionContainerDecode, zBooleanValue2, animationConfigDecode, backgroundDecode, containerSizeDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    inlineSuggestionContainerDecode = InlineSuggestionContainer.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 5:
                    animationConfigDecode = AnimationConfig.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    backgroundDecode = Container.Background.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    containerSizeDecode = Container.ContainerSize.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GlobalAutoSuggestion.InlineWidgets inlineWidgets = (GlobalAutoSuggestion.InlineWidgets) obj;
        if (inlineWidgets.getShow_inline_widgets()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(inlineWidgets.getShow_inline_widgets()));
        }
        if (!Intrinsics.e(inlineWidgets.getInline_widgets_link(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, inlineWidgets.getInline_widgets_link());
        }
        if (inlineWidgets.getInline_suggestions() != null) {
            InlineSuggestionContainer.ADAPTER.encodeWithTag(protoWriter, 3, inlineWidgets.getInline_suggestions());
        }
        if (inlineWidgets.getShow_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(inlineWidgets.getShow_separator()));
        }
        if (inlineWidgets.getAnimation() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(protoWriter, 5, inlineWidgets.getAnimation());
        }
        if (inlineWidgets.getBackground() != null) {
            Container.Background.ADAPTER.encodeWithTag(protoWriter, 6, inlineWidgets.getBackground());
        }
        if (inlineWidgets.getSize() != null) {
            Container.ContainerSize.ADAPTER.encodeWithTag(protoWriter, 7, inlineWidgets.getSize());
        }
        if (!Intrinsics.e(inlineWidgets.getLottie_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, inlineWidgets.getLottie_url());
        }
        protoWriter.writeBytes(inlineWidgets.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GlobalAutoSuggestion.InlineWidgets inlineWidgets = (GlobalAutoSuggestion.InlineWidgets) obj;
        int iE = inlineWidgets.unknownFields().e();
        if (inlineWidgets.getShow_inline_widgets()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(inlineWidgets.getShow_inline_widgets()));
        }
        if (!Intrinsics.e(inlineWidgets.getInline_widgets_link(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, inlineWidgets.getInline_widgets_link());
        }
        if (inlineWidgets.getInline_suggestions() != null) {
            iE += InlineSuggestionContainer.ADAPTER.encodedSizeWithTag(3, inlineWidgets.getInline_suggestions());
        }
        if (inlineWidgets.getShow_separator()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(inlineWidgets.getShow_separator()));
        }
        if (inlineWidgets.getAnimation() != null) {
            iE += AnimationConfig.ADAPTER.encodedSizeWithTag(5, inlineWidgets.getAnimation());
        }
        if (inlineWidgets.getBackground() != null) {
            iE += Container.Background.ADAPTER.encodedSizeWithTag(6, inlineWidgets.getBackground());
        }
        if (inlineWidgets.getSize() != null) {
            iE += Container.ContainerSize.ADAPTER.encodedSizeWithTag(7, inlineWidgets.getSize());
        }
        return !Intrinsics.e(inlineWidgets.getLottie_url(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(8, inlineWidgets.getLottie_url()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GlobalAutoSuggestion.InlineWidgets inlineWidgets = (GlobalAutoSuggestion.InlineWidgets) obj;
        InlineSuggestionContainer inline_suggestions = inlineWidgets.getInline_suggestions();
        InlineSuggestionContainer inlineSuggestionContainerRedact = inline_suggestions != null ? InlineSuggestionContainer.ADAPTER.redact(inline_suggestions) : null;
        AnimationConfig animation = inlineWidgets.getAnimation();
        AnimationConfig animationConfigRedact = animation != null ? AnimationConfig.ADAPTER.redact(animation) : null;
        Container.Background background = inlineWidgets.getBackground();
        Container.Background backgroundRedact = background != null ? Container.Background.ADAPTER.redact(background) : null;
        Container.ContainerSize size = inlineWidgets.getSize();
        return GlobalAutoSuggestion.InlineWidgets.a(inlineWidgets, inlineSuggestionContainerRedact, animationConfigRedact, backgroundRedact, size != null ? Container.ContainerSize.ADAPTER.redact(size) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GlobalAutoSuggestion.InlineWidgets inlineWidgets = (GlobalAutoSuggestion.InlineWidgets) obj;
        reverseProtoWriter.writeBytes(inlineWidgets.unknownFields());
        if (!Intrinsics.e(inlineWidgets.getLottie_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, inlineWidgets.getLottie_url());
        }
        if (inlineWidgets.getSize() != null) {
            Container.ContainerSize.ADAPTER.encodeWithTag(reverseProtoWriter, 7, inlineWidgets.getSize());
        }
        if (inlineWidgets.getBackground() != null) {
            Container.Background.ADAPTER.encodeWithTag(reverseProtoWriter, 6, inlineWidgets.getBackground());
        }
        if (inlineWidgets.getAnimation() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 5, inlineWidgets.getAnimation());
        }
        if (inlineWidgets.getShow_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(inlineWidgets.getShow_separator()));
        }
        if (inlineWidgets.getInline_suggestions() != null) {
            InlineSuggestionContainer.ADAPTER.encodeWithTag(reverseProtoWriter, 3, inlineWidgets.getInline_suggestions());
        }
        if (!Intrinsics.e(inlineWidgets.getInline_widgets_link(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, inlineWidgets.getInline_widgets_link());
        }
        if (inlineWidgets.getShow_inline_widgets()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(inlineWidgets.getShow_inline_widgets()));
        }
    }
}
