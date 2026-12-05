package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0003%&'BU\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$StoryWidget;", "story_widget", "Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$ElongatedLogo;", "elongated_logo_widget", "Lcom/swiggy/gandalf/widgets/v2/PeriodicFrequencyCappingInfo;", "periodic_frequency_capping", "Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence;", "animation_sequence", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$StoryWidget;Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$ElongatedLogo;Lcom/swiggy/gandalf/widgets/v2/PeriodicFrequencyCappingInfo;Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$StoryWidget;", "getStory_widget", "()Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$StoryWidget;", "Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$ElongatedLogo;", "getElongated_logo_widget", "()Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$ElongatedLogo;", "Lcom/swiggy/gandalf/widgets/v2/PeriodicFrequencyCappingInfo;", "getPeriodic_frequency_capping", "()Lcom/swiggy/gandalf/widgets/v2/PeriodicFrequencyCappingInfo;", "Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence;", "getAnimation_sequence", "()Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence;", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "ElongatedLogo", "StoryWidget", "AnimationSequence", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GlobalPmmWidget extends Message {

    @NotNull
    public static final ProtoAdapter<GlobalPmmWidget> ADAPTER = new e9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GlobalPmmWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.GlobalPmmWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/global_pmm.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Cta action;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GlobalPmmWidget$AnimationSequence#ADAPTER", jsonName = "animationSequence", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final AnimationSequence animation_sequence;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GlobalPmmWidget$ElongatedLogo#ADAPTER", jsonName = "elongatedLogoWidget", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ElongatedLogo elongated_logo_widget;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PeriodicFrequencyCappingInfo#ADAPTER", jsonName = "periodicFrequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final PeriodicFrequencyCappingInfo periodic_frequency_capping;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GlobalPmmWidget$StoryWidget#ADAPTER", jsonName = "storyWidget", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final StoryWidget story_widget;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String widget_id;

    public /* synthetic */ GlobalPmmWidget(Cta cta, StoryWidget storyWidget, ElongatedLogo elongatedLogo, PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo, AnimationSequence animationSequence, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : cta, (i2 & 2) != 0 ? null : storyWidget, (i2 & 4) != 0 ? null : elongatedLogo, (i2 & 8) != 0 ? null : periodicFrequencyCappingInfo, (i2 & 16) != 0 ? AnimationSequence.ANIMATION_SEQUENCE_INVALID.INSTANCE : animationSequence, (i2 & 32) != 0 ? "" : str, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static GlobalPmmWidget a(GlobalPmmWidget globalPmmWidget, Cta cta, StoryWidget storyWidget, ElongatedLogo elongatedLogo, PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo, ByteString byteString) {
        AnimationSequence animationSequence = globalPmmWidget.animation_sequence;
        String str = globalPmmWidget.widget_id;
        globalPmmWidget.getClass();
        return new GlobalPmmWidget(cta, storyWidget, elongatedLogo, periodicFrequencyCappingInfo, animationSequence, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GlobalPmmWidget)) {
            return false;
        }
        GlobalPmmWidget globalPmmWidget = (GlobalPmmWidget) obj;
        return Intrinsics.e(unknownFields(), globalPmmWidget.unknownFields()) && Intrinsics.e(this.action, globalPmmWidget.action) && Intrinsics.e(this.story_widget, globalPmmWidget.story_widget) && Intrinsics.e(this.elongated_logo_widget, globalPmmWidget.elongated_logo_widget) && Intrinsics.e(this.periodic_frequency_capping, globalPmmWidget.periodic_frequency_capping) && Intrinsics.e(this.animation_sequence, globalPmmWidget.animation_sequence) && Intrinsics.e(this.widget_id, globalPmmWidget.widget_id);
    }

    public final Cta getAction() {
        return this.action;
    }

    @NotNull
    public final AnimationSequence getAnimation_sequence() {
        return this.animation_sequence;
    }

    public final ElongatedLogo getElongated_logo_widget() {
        return this.elongated_logo_widget;
    }

    public final PeriodicFrequencyCappingInfo getPeriodic_frequency_capping() {
        return this.periodic_frequency_capping;
    }

    public final StoryWidget getStory_widget() {
        return this.story_widget;
    }

    @NotNull
    public final String getWidget_id() {
        return this.widget_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Cta cta = this.action;
        int iHashCode2 = (iHashCode + (cta != null ? cta.hashCode() : 0)) * 37;
        StoryWidget storyWidget = this.story_widget;
        int iHashCode3 = (iHashCode2 + (storyWidget != null ? storyWidget.hashCode() : 0)) * 37;
        ElongatedLogo elongatedLogo = this.elongated_logo_widget;
        int iHashCode4 = (iHashCode3 + (elongatedLogo != null ? elongatedLogo.hashCode() : 0)) * 37;
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo = this.periodic_frequency_capping;
        int iHashCode5 = this.widget_id.hashCode() + ((this.animation_sequence.hashCode() + ((iHashCode4 + (periodicFrequencyCappingInfo != null ? periodicFrequencyCappingInfo.hashCode() : 0)) * 37)) * 37);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Cta cta = this.action;
        if (cta != null) {
            com.appsflyer.internal.k.u("action=", cta, arrayList);
        }
        StoryWidget storyWidget = this.story_widget;
        if (storyWidget != null) {
            arrayList.add("story_widget=" + storyWidget);
        }
        ElongatedLogo elongatedLogo = this.elongated_logo_widget;
        if (elongatedLogo != null) {
            arrayList.add("elongated_logo_widget=" + elongatedLogo);
        }
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo = this.periodic_frequency_capping;
        if (periodicFrequencyCappingInfo != null) {
            arrayList.add("periodic_frequency_capping=" + periodicFrequencyCappingInfo);
        }
        arrayList.add("animation_sequence=" + this.animation_sequence);
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "GlobalPmmWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ANIMATION_SEQUENCE_INVALID", "ANIMATION_SEQUENCE_STORY_LOGO", "ANIMATION_SEQUENCE_LOGO_ELONGATED", "ANIMATION_SEQUENCE_STORY_LOGO_ELONGATED", "ANIMATION_SEQUENCE_STORY_LOGO_ELONGATED_LOGO", "ANIMATION_SEQUENCE_LOGO_ELONGATED_LOGO", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence$ANIMATION_SEQUENCE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence$ANIMATION_SEQUENCE_LOGO_ELONGATED;", "Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence$ANIMATION_SEQUENCE_LOGO_ELONGATED_LOGO;", "Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence$ANIMATION_SEQUENCE_STORY_LOGO;", "Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence$ANIMATION_SEQUENCE_STORY_LOGO_ELONGATED;", "Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence$ANIMATION_SEQUENCE_STORY_LOGO_ELONGATED_LOGO;", "Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class AnimationSequence implements WireEnum {

        @NotNull
        public static final ProtoAdapter<AnimationSequence> ADAPTER = new d9(kotlin.jvm.internal.q.a(AnimationSequence.class), Syntax.PROTO_3, ANIMATION_SEQUENCE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26734a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence$ANIMATION_SEQUENCE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ANIMATION_SEQUENCE_INVALID extends AnimationSequence {

            @NotNull
            public static final ANIMATION_SEQUENCE_INVALID INSTANCE = new ANIMATION_SEQUENCE_INVALID();

            private ANIMATION_SEQUENCE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ANIMATION_SEQUENCE_INVALID);
            }

            public final int hashCode() {
                return -319487587;
            }

            public final String toString() {
                return "ANIMATION_SEQUENCE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence$ANIMATION_SEQUENCE_LOGO_ELONGATED;", "Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ANIMATION_SEQUENCE_LOGO_ELONGATED extends AnimationSequence {

            @NotNull
            public static final ANIMATION_SEQUENCE_LOGO_ELONGATED INSTANCE = new ANIMATION_SEQUENCE_LOGO_ELONGATED();

            private ANIMATION_SEQUENCE_LOGO_ELONGATED() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ANIMATION_SEQUENCE_LOGO_ELONGATED);
            }

            public final int hashCode() {
                return 1283361721;
            }

            public final String toString() {
                return "ANIMATION_SEQUENCE_LOGO_ELONGATED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence$ANIMATION_SEQUENCE_LOGO_ELONGATED_LOGO;", "Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ANIMATION_SEQUENCE_LOGO_ELONGATED_LOGO extends AnimationSequence {

            @NotNull
            public static final ANIMATION_SEQUENCE_LOGO_ELONGATED_LOGO INSTANCE = new ANIMATION_SEQUENCE_LOGO_ELONGATED_LOGO();

            private ANIMATION_SEQUENCE_LOGO_ELONGATED_LOGO() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ANIMATION_SEQUENCE_LOGO_ELONGATED_LOGO);
            }

            public final int hashCode() {
                return 1156535921;
            }

            public final String toString() {
                return "ANIMATION_SEQUENCE_LOGO_ELONGATED_LOGO";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence$ANIMATION_SEQUENCE_STORY_LOGO;", "Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ANIMATION_SEQUENCE_STORY_LOGO extends AnimationSequence {

            @NotNull
            public static final ANIMATION_SEQUENCE_STORY_LOGO INSTANCE = new ANIMATION_SEQUENCE_STORY_LOGO();

            private ANIMATION_SEQUENCE_STORY_LOGO() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ANIMATION_SEQUENCE_STORY_LOGO);
            }

            public final int hashCode() {
                return -1146400433;
            }

            public final String toString() {
                return "ANIMATION_SEQUENCE_STORY_LOGO";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence$ANIMATION_SEQUENCE_STORY_LOGO_ELONGATED;", "Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ANIMATION_SEQUENCE_STORY_LOGO_ELONGATED extends AnimationSequence {

            @NotNull
            public static final ANIMATION_SEQUENCE_STORY_LOGO_ELONGATED INSTANCE = new ANIMATION_SEQUENCE_STORY_LOGO_ELONGATED();

            private ANIMATION_SEQUENCE_STORY_LOGO_ELONGATED() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ANIMATION_SEQUENCE_STORY_LOGO_ELONGATED);
            }

            public final int hashCode() {
                return 29823203;
            }

            public final String toString() {
                return "ANIMATION_SEQUENCE_STORY_LOGO_ELONGATED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence$ANIMATION_SEQUENCE_STORY_LOGO_ELONGATED_LOGO;", "Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ANIMATION_SEQUENCE_STORY_LOGO_ELONGATED_LOGO extends AnimationSequence {

            @NotNull
            public static final ANIMATION_SEQUENCE_STORY_LOGO_ELONGATED_LOGO INSTANCE = new ANIMATION_SEQUENCE_STORY_LOGO_ELONGATED_LOGO();

            private ANIMATION_SEQUENCE_STORY_LOGO_ELONGATED_LOGO() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ANIMATION_SEQUENCE_STORY_LOGO_ELONGATED_LOGO);
            }

            public final int hashCode() {
                return -656573561;
            }

            public final String toString() {
                return "ANIMATION_SEQUENCE_STORY_LOGO_ELONGATED_LOGO";
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static AnimationSequence a(int i2) {
                if (i2 == 0) {
                    return ANIMATION_SEQUENCE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return ANIMATION_SEQUENCE_STORY_LOGO.INSTANCE;
                }
                if (i2 == 2) {
                    return ANIMATION_SEQUENCE_LOGO_ELONGATED.INSTANCE;
                }
                if (i2 == 3) {
                    return ANIMATION_SEQUENCE_STORY_LOGO_ELONGATED.INSTANCE;
                }
                if (i2 != 4) {
                    return i2 != 5 ? new Unrecognized(i2) : ANIMATION_SEQUENCE_LOGO_ELONGATED_LOGO.INSTANCE;
                }
                return ANIMATION_SEQUENCE_STORY_LOGO_ELONGATED_LOGO.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$AnimationSequence;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends AnimationSequence {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.gandalf.widgets.v2.GlobalPmmWidget.AnimationSequence, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26734a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private AnimationSequence(int i2) {
            this.f26734a = i2;
        }

        @NotNull
        public static final AnimationSequence fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26734a() {
            return this.f26734a;
        }

        public /* synthetic */ AnimationSequence(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$ElongatedLogo;", "Lcom/squareup/wire/Message;", "", "", "logo_url", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getLogo_url", "()Ljava/lang/String;", "Ljava/util/List;", "getText", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ElongatedLogo extends Message {

        @NotNull
        public static final ProtoAdapter<ElongatedLogo> ADAPTER = new f9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ElongatedLogo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.GlobalPmmWidget.ElongatedLogo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/global_pmm.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "logoUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String logo_url;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
        @NotNull
        private final List<String> text;

        public ElongatedLogo(String str, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static ElongatedLogo a(ElongatedLogo elongatedLogo, ByteString byteString) {
            String str = elongatedLogo.logo_url;
            List<String> list = elongatedLogo.text;
            elongatedLogo.getClass();
            return new ElongatedLogo(str, list, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ElongatedLogo)) {
                return false;
            }
            ElongatedLogo elongatedLogo = (ElongatedLogo) obj;
            return Intrinsics.e(unknownFields(), elongatedLogo.unknownFields()) && Intrinsics.e(this.logo_url, elongatedLogo.logo_url) && Intrinsics.e(this.text, elongatedLogo.text);
        }

        @NotNull
        public final String getLogo_url() {
            return this.logo_url;
        }

        @NotNull
        public final List<String> getText() {
            return this.text;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.text.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.logo_url);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("logo_url=", Internal.sanitize(this.logo_url), arrayList);
            if (!this.text.isEmpty()) {
                com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "ElongatedLogo{", "}", null, 56);
        }

        public ElongatedLogo() {
            this(null, null, null, 7, null);
        }

        public ElongatedLogo(@NotNull String str, @NotNull List<String> list, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.logo_url = str;
            this.text = Internal.immutableCopyOf(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, list);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GlobalPmmWidget$StoryWidget;", "Lcom/squareup/wire/Message;", "", "", "lottie_url", "background_image", "", "Lcom/swiggy/gandalf/widgets/v2/DynamicInfoV2;", "dynamic_info_v2", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getLottie_url", "()Ljava/lang/String;", "getBackground_image", "Ljava/util/List;", "getDynamic_info_v2", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class StoryWidget extends Message {

        @NotNull
        public static final ProtoAdapter<StoryWidget> ADAPTER = new g9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StoryWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.GlobalPmmWidget.StoryWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/global_pmm.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String background_image;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicInfoV2#ADAPTER", jsonName = "dynamicInfoV2", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
        @NotNull
        private final List<DynamicInfoV2> dynamic_info_v2;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lottieUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String lottie_url;

        public StoryWidget(String str, String str2, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static StoryWidget a(StoryWidget storyWidget, List list, ByteString byteString) {
            String str = storyWidget.lottie_url;
            String str2 = storyWidget.background_image;
            storyWidget.getClass();
            return new StoryWidget(str, str2, list, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof StoryWidget)) {
                return false;
            }
            StoryWidget storyWidget = (StoryWidget) obj;
            return Intrinsics.e(unknownFields(), storyWidget.unknownFields()) && Intrinsics.e(this.lottie_url, storyWidget.lottie_url) && Intrinsics.e(this.background_image, storyWidget.background_image) && Intrinsics.e(this.dynamic_info_v2, storyWidget.dynamic_info_v2);
        }

        @NotNull
        public final String getBackground_image() {
            return this.background_image;
        }

        @NotNull
        public final List<DynamicInfoV2> getDynamic_info_v2() {
            return this.dynamic_info_v2;
        }

        @NotNull
        public final String getLottie_url() {
            return this.lottie_url;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.dynamic_info_v2.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.lottie_url), 37, this.background_image);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("lottie_url=", Internal.sanitize(this.lottie_url), arrayList);
            com.google.android.gms.internal.ads.a.v("background_image=", Internal.sanitize(this.background_image), arrayList);
            if (!this.dynamic_info_v2.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("dynamic_info_v2=", arrayList, this.dynamic_info_v2);
            }
            return CollectionsKt.b0(arrayList, ", ", "StoryWidget{", "}", null, 56);
        }

        public StoryWidget() {
            this(null, null, null, null, 15, null);
        }

        public StoryWidget(@NotNull String str, @NotNull String str2, @NotNull List<DynamicInfoV2> list, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.lottie_url = str;
            this.background_image = str2;
            this.dynamic_info_v2 = Internal.immutableCopyOf("dynamic_info_v2", list);
        }
    }

    public GlobalPmmWidget() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public GlobalPmmWidget(Cta cta, StoryWidget storyWidget, ElongatedLogo elongatedLogo, PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo, @NotNull AnimationSequence animationSequence, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.action = cta;
        this.story_widget = storyWidget;
        this.elongated_logo_widget = elongatedLogo;
        this.periodic_frequency_capping = periodicFrequencyCappingInfo;
        this.animation_sequence = animationSequence;
        this.widget_id = str;
    }
}
