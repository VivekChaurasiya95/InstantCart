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
public final class e9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        GlobalPmmWidget.AnimationSequence.ANIMATION_SEQUENCE_INVALID animation_sequence_invalid = GlobalPmmWidget.AnimationSequence.ANIMATION_SEQUENCE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        GlobalPmmWidget.StoryWidget storyWidgetDecode = null;
        GlobalPmmWidget.ElongatedLogo elongatedLogoDecode = null;
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfoDecode = null;
        String strDecode = "";
        GlobalPmmWidget.AnimationSequence animationSequenceDecode = animation_sequence_invalid;
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GlobalPmmWidget(ctaDecode, storyWidgetDecode, elongatedLogoDecode, periodicFrequencyCappingInfoDecode, animationSequenceDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    storyWidgetDecode = GlobalPmmWidget.StoryWidget.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    elongatedLogoDecode = GlobalPmmWidget.ElongatedLogo.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    periodicFrequencyCappingInfoDecode = PeriodicFrequencyCappingInfo.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    try {
                        animationSequenceDecode = GlobalPmmWidget.AnimationSequence.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 6:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GlobalPmmWidget globalPmmWidget = (GlobalPmmWidget) obj;
        if (globalPmmWidget.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 1, globalPmmWidget.getAction());
        }
        if (globalPmmWidget.getStory_widget() != null) {
            GlobalPmmWidget.StoryWidget.ADAPTER.encodeWithTag(protoWriter, 2, globalPmmWidget.getStory_widget());
        }
        if (globalPmmWidget.getElongated_logo_widget() != null) {
            GlobalPmmWidget.ElongatedLogo.ADAPTER.encodeWithTag(protoWriter, 3, globalPmmWidget.getElongated_logo_widget());
        }
        if (globalPmmWidget.getPeriodic_frequency_capping() != null) {
            PeriodicFrequencyCappingInfo.ADAPTER.encodeWithTag(protoWriter, 4, globalPmmWidget.getPeriodic_frequency_capping());
        }
        if (!Intrinsics.e(globalPmmWidget.getAnimation_sequence(), GlobalPmmWidget.AnimationSequence.ANIMATION_SEQUENCE_INVALID.INSTANCE)) {
            GlobalPmmWidget.AnimationSequence.ADAPTER.encodeWithTag(protoWriter, 5, globalPmmWidget.getAnimation_sequence());
        }
        if (!Intrinsics.e(globalPmmWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, globalPmmWidget.getWidget_id());
        }
        protoWriter.writeBytes(globalPmmWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GlobalPmmWidget globalPmmWidget = (GlobalPmmWidget) obj;
        int iE = globalPmmWidget.unknownFields().e();
        if (globalPmmWidget.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(1, globalPmmWidget.getAction());
        }
        if (globalPmmWidget.getStory_widget() != null) {
            iE += GlobalPmmWidget.StoryWidget.ADAPTER.encodedSizeWithTag(2, globalPmmWidget.getStory_widget());
        }
        if (globalPmmWidget.getElongated_logo_widget() != null) {
            iE += GlobalPmmWidget.ElongatedLogo.ADAPTER.encodedSizeWithTag(3, globalPmmWidget.getElongated_logo_widget());
        }
        if (globalPmmWidget.getPeriodic_frequency_capping() != null) {
            iE += PeriodicFrequencyCappingInfo.ADAPTER.encodedSizeWithTag(4, globalPmmWidget.getPeriodic_frequency_capping());
        }
        if (!Intrinsics.e(globalPmmWidget.getAnimation_sequence(), GlobalPmmWidget.AnimationSequence.ANIMATION_SEQUENCE_INVALID.INSTANCE)) {
            iE += GlobalPmmWidget.AnimationSequence.ADAPTER.encodedSizeWithTag(5, globalPmmWidget.getAnimation_sequence());
        }
        return !Intrinsics.e(globalPmmWidget.getWidget_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(6, globalPmmWidget.getWidget_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GlobalPmmWidget globalPmmWidget = (GlobalPmmWidget) obj;
        Cta action = globalPmmWidget.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        GlobalPmmWidget.StoryWidget story_widget = globalPmmWidget.getStory_widget();
        GlobalPmmWidget.StoryWidget storyWidgetRedact = story_widget != null ? GlobalPmmWidget.StoryWidget.ADAPTER.redact(story_widget) : null;
        GlobalPmmWidget.ElongatedLogo elongated_logo_widget = globalPmmWidget.getElongated_logo_widget();
        GlobalPmmWidget.ElongatedLogo elongatedLogoRedact = elongated_logo_widget != null ? GlobalPmmWidget.ElongatedLogo.ADAPTER.redact(elongated_logo_widget) : null;
        PeriodicFrequencyCappingInfo periodic_frequency_capping = globalPmmWidget.getPeriodic_frequency_capping();
        return GlobalPmmWidget.a(globalPmmWidget, ctaRedact, storyWidgetRedact, elongatedLogoRedact, periodic_frequency_capping != null ? PeriodicFrequencyCappingInfo.ADAPTER.redact(periodic_frequency_capping) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GlobalPmmWidget globalPmmWidget = (GlobalPmmWidget) obj;
        reverseProtoWriter.writeBytes(globalPmmWidget.unknownFields());
        if (!Intrinsics.e(globalPmmWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, globalPmmWidget.getWidget_id());
        }
        if (!Intrinsics.e(globalPmmWidget.getAnimation_sequence(), GlobalPmmWidget.AnimationSequence.ANIMATION_SEQUENCE_INVALID.INSTANCE)) {
            GlobalPmmWidget.AnimationSequence.ADAPTER.encodeWithTag(reverseProtoWriter, 5, globalPmmWidget.getAnimation_sequence());
        }
        if (globalPmmWidget.getPeriodic_frequency_capping() != null) {
            PeriodicFrequencyCappingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, globalPmmWidget.getPeriodic_frequency_capping());
        }
        if (globalPmmWidget.getElongated_logo_widget() != null) {
            GlobalPmmWidget.ElongatedLogo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, globalPmmWidget.getElongated_logo_widget());
        }
        if (globalPmmWidget.getStory_widget() != null) {
            GlobalPmmWidget.StoryWidget.ADAPTER.encodeWithTag(reverseProtoWriter, 2, globalPmmWidget.getStory_widget());
        }
        if (globalPmmWidget.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 1, globalPmmWidget.getAction());
        }
    }
}
