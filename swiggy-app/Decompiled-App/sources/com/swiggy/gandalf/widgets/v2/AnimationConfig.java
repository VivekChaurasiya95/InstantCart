package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001a\u001bBC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType;", "type", "", "start_delay", "duration", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator;", "interpolator", "frequency_capping", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType;IILcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator;ILokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType;", "getType", "()Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType;", "I", "getStart_delay", "()I", "getDuration", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator;", "getInterpolator", "()Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator;", "getFrequency_capping", "AnimationType", "Interpolator", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AnimationConfig extends Message {

    @NotNull
    public static final ProtoAdapter<AnimationConfig> ADAPTER = new w(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AnimationConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.AnimationConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "frequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int frequency_capping;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AnimationConfig$Interpolator#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final Interpolator interpolator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "startDelay", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int start_delay;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AnimationConfig$AnimationType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final AnimationType type;

    public /* synthetic */ AnimationConfig(AnimationType animationType, int i2, int i3, Interpolator interpolator, int i4, ByteString byteString, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? AnimationType.ANIMATION_TYPE_INVALID.INSTANCE : animationType, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? Interpolator.INTERPOLATOR_INVALID.INSTANCE : interpolator, (i5 & 16) != 0 ? 0 : i4, (i5 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static AnimationConfig a(AnimationConfig animationConfig, ByteString byteString) {
        AnimationType animationType = animationConfig.type;
        int i2 = animationConfig.start_delay;
        int i3 = animationConfig.duration;
        Interpolator interpolator = animationConfig.interpolator;
        int i4 = animationConfig.frequency_capping;
        animationConfig.getClass();
        return new AnimationConfig(animationType, i2, i3, interpolator, i4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AnimationConfig)) {
            return false;
        }
        AnimationConfig animationConfig = (AnimationConfig) obj;
        return Intrinsics.e(unknownFields(), animationConfig.unknownFields()) && Intrinsics.e(this.type, animationConfig.type) && this.start_delay == animationConfig.start_delay && this.duration == animationConfig.duration && Intrinsics.e(this.interpolator, animationConfig.interpolator) && this.frequency_capping == animationConfig.frequency_capping;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final int getFrequency_capping() {
        return this.frequency_capping;
    }

    @NotNull
    public final Interpolator getInterpolator() {
        return this.interpolator;
    }

    public final int getStart_delay() {
        return this.start_delay;
    }

    @NotNull
    public final AnimationType getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Integer.hashCode(this.frequency_capping) + ((this.interpolator.hashCode() + androidx.camera.camera2.internal.l.b(this.duration, androidx.camera.camera2.internal.l.b(this.start_delay, (this.type.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37), 37)) * 37);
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
        arrayList.add("type=" + this.type);
        com.appsflyer.internal.k.q(this.start_delay, "start_delay=", arrayList);
        com.appsflyer.internal.k.q(this.duration, "duration=", arrayList);
        arrayList.add("interpolator=" + this.interpolator);
        com.appsflyer.internal.k.q(this.frequency_capping, "frequency_capping=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "AnimationConfig{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\f\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u000b\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c¨\u0006\u001d"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ANIMATION_TYPE_INVALID", "ANIMATION_TYPE_ENTRY_PUSH_DOWN", "ANIMATION_TYPE_ENTRY_SLIDE_RIGHT_LEFT", "ANIMATION_TYPE_WIDGET_SCROLL_PARALLAX", "ANIMATION_TYPE_WIDGET_JERKY", "ANIMATION_TYPE_ENTRY_PUSH_UP", "ANIMATION_TYPE_WIDGET_DEPTH_SCROLL", "ANIMATION_TYPE_ENTRY_SLIDE_LEFT_RIGHT", "ANIMATION_TYPE_EASE_IN", "ANIMATION_TYPE_FLIP", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType$ANIMATION_TYPE_EASE_IN;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType$ANIMATION_TYPE_ENTRY_PUSH_DOWN;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType$ANIMATION_TYPE_ENTRY_PUSH_UP;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType$ANIMATION_TYPE_ENTRY_SLIDE_LEFT_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType$ANIMATION_TYPE_ENTRY_SLIDE_RIGHT_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType$ANIMATION_TYPE_FLIP;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType$ANIMATION_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType$ANIMATION_TYPE_WIDGET_DEPTH_SCROLL;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType$ANIMATION_TYPE_WIDGET_JERKY;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType$ANIMATION_TYPE_WIDGET_SCROLL_PARALLAX;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class AnimationType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<AnimationType> ADAPTER = new v(kotlin.jvm.internal.q.a(AnimationType.class), Syntax.PROTO_3, ANIMATION_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26680a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType$ANIMATION_TYPE_EASE_IN;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ANIMATION_TYPE_EASE_IN extends AnimationType {

            @NotNull
            public static final ANIMATION_TYPE_EASE_IN INSTANCE = new ANIMATION_TYPE_EASE_IN();

            private ANIMATION_TYPE_EASE_IN() {
                super(9, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ANIMATION_TYPE_EASE_IN);
            }

            public final int hashCode() {
                return -1656555769;
            }

            public final String toString() {
                return "ANIMATION_TYPE_EASE_IN";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType$ANIMATION_TYPE_ENTRY_PUSH_DOWN;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ANIMATION_TYPE_ENTRY_PUSH_DOWN extends AnimationType {

            @NotNull
            public static final ANIMATION_TYPE_ENTRY_PUSH_DOWN INSTANCE = new ANIMATION_TYPE_ENTRY_PUSH_DOWN();

            private ANIMATION_TYPE_ENTRY_PUSH_DOWN() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ANIMATION_TYPE_ENTRY_PUSH_DOWN);
            }

            public final int hashCode() {
                return -383521301;
            }

            public final String toString() {
                return "ANIMATION_TYPE_ENTRY_PUSH_DOWN";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType$ANIMATION_TYPE_ENTRY_PUSH_UP;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ANIMATION_TYPE_ENTRY_PUSH_UP extends AnimationType {

            @NotNull
            public static final ANIMATION_TYPE_ENTRY_PUSH_UP INSTANCE = new ANIMATION_TYPE_ENTRY_PUSH_UP();

            private ANIMATION_TYPE_ENTRY_PUSH_UP() {
                super(6, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ANIMATION_TYPE_ENTRY_PUSH_UP);
            }

            public final int hashCode() {
                return -1926653404;
            }

            public final String toString() {
                return "ANIMATION_TYPE_ENTRY_PUSH_UP";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType$ANIMATION_TYPE_ENTRY_SLIDE_LEFT_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ANIMATION_TYPE_ENTRY_SLIDE_LEFT_RIGHT extends AnimationType {

            @NotNull
            public static final ANIMATION_TYPE_ENTRY_SLIDE_LEFT_RIGHT INSTANCE = new ANIMATION_TYPE_ENTRY_SLIDE_LEFT_RIGHT();

            private ANIMATION_TYPE_ENTRY_SLIDE_LEFT_RIGHT() {
                super(8, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ANIMATION_TYPE_ENTRY_SLIDE_LEFT_RIGHT);
            }

            public final int hashCode() {
                return 1085320046;
            }

            public final String toString() {
                return "ANIMATION_TYPE_ENTRY_SLIDE_LEFT_RIGHT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType$ANIMATION_TYPE_ENTRY_SLIDE_RIGHT_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ANIMATION_TYPE_ENTRY_SLIDE_RIGHT_LEFT extends AnimationType {

            @NotNull
            public static final ANIMATION_TYPE_ENTRY_SLIDE_RIGHT_LEFT INSTANCE = new ANIMATION_TYPE_ENTRY_SLIDE_RIGHT_LEFT();

            private ANIMATION_TYPE_ENTRY_SLIDE_RIGHT_LEFT() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ANIMATION_TYPE_ENTRY_SLIDE_RIGHT_LEFT);
            }

            public final int hashCode() {
                return 646229012;
            }

            public final String toString() {
                return "ANIMATION_TYPE_ENTRY_SLIDE_RIGHT_LEFT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType$ANIMATION_TYPE_FLIP;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ANIMATION_TYPE_FLIP extends AnimationType {

            @NotNull
            public static final ANIMATION_TYPE_FLIP INSTANCE = new ANIMATION_TYPE_FLIP();

            private ANIMATION_TYPE_FLIP() {
                super(10, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ANIMATION_TYPE_FLIP);
            }

            public final int hashCode() {
                return -366063076;
            }

            public final String toString() {
                return "ANIMATION_TYPE_FLIP";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType$ANIMATION_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ANIMATION_TYPE_INVALID extends AnimationType {

            @NotNull
            public static final ANIMATION_TYPE_INVALID INSTANCE = new ANIMATION_TYPE_INVALID();

            private ANIMATION_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ANIMATION_TYPE_INVALID);
            }

            public final int hashCode() {
                return -2026696248;
            }

            public final String toString() {
                return "ANIMATION_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType$ANIMATION_TYPE_WIDGET_DEPTH_SCROLL;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ANIMATION_TYPE_WIDGET_DEPTH_SCROLL extends AnimationType {

            @NotNull
            public static final ANIMATION_TYPE_WIDGET_DEPTH_SCROLL INSTANCE = new ANIMATION_TYPE_WIDGET_DEPTH_SCROLL();

            private ANIMATION_TYPE_WIDGET_DEPTH_SCROLL() {
                super(7, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ANIMATION_TYPE_WIDGET_DEPTH_SCROLL);
            }

            public final int hashCode() {
                return 1581446261;
            }

            public final String toString() {
                return "ANIMATION_TYPE_WIDGET_DEPTH_SCROLL";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType$ANIMATION_TYPE_WIDGET_JERKY;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ANIMATION_TYPE_WIDGET_JERKY extends AnimationType {

            @NotNull
            public static final ANIMATION_TYPE_WIDGET_JERKY INSTANCE = new ANIMATION_TYPE_WIDGET_JERKY();

            private ANIMATION_TYPE_WIDGET_JERKY() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ANIMATION_TYPE_WIDGET_JERKY);
            }

            public final int hashCode() {
                return -921989351;
            }

            public final String toString() {
                return "ANIMATION_TYPE_WIDGET_JERKY";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType$ANIMATION_TYPE_WIDGET_SCROLL_PARALLAX;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ANIMATION_TYPE_WIDGET_SCROLL_PARALLAX extends AnimationType {

            @NotNull
            public static final ANIMATION_TYPE_WIDGET_SCROLL_PARALLAX INSTANCE = new ANIMATION_TYPE_WIDGET_SCROLL_PARALLAX();

            private ANIMATION_TYPE_WIDGET_SCROLL_PARALLAX() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ANIMATION_TYPE_WIDGET_SCROLL_PARALLAX);
            }

            public final int hashCode() {
                return 1967772349;
            }

            public final String toString() {
                return "ANIMATION_TYPE_WIDGET_SCROLL_PARALLAX";
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static AnimationType a(int i2) {
                switch (i2) {
                    case 0:
                        return ANIMATION_TYPE_INVALID.INSTANCE;
                    case 1:
                        return ANIMATION_TYPE_ENTRY_PUSH_DOWN.INSTANCE;
                    case 2:
                    default:
                        return new Unrecognized(i2);
                    case 3:
                        return ANIMATION_TYPE_ENTRY_SLIDE_RIGHT_LEFT.INSTANCE;
                    case 4:
                        return ANIMATION_TYPE_WIDGET_SCROLL_PARALLAX.INSTANCE;
                    case 5:
                        return ANIMATION_TYPE_WIDGET_JERKY.INSTANCE;
                    case 6:
                        return ANIMATION_TYPE_ENTRY_PUSH_UP.INSTANCE;
                    case 7:
                        return ANIMATION_TYPE_WIDGET_DEPTH_SCROLL.INSTANCE;
                    case 8:
                        return ANIMATION_TYPE_ENTRY_SLIDE_LEFT_RIGHT.INSTANCE;
                    case 9:
                        return ANIMATION_TYPE_EASE_IN.INSTANCE;
                    case 10:
                        return ANIMATION_TYPE_FLIP.INSTANCE;
                }
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends AnimationType {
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

            @Override // com.swiggy.gandalf.widgets.v2.AnimationConfig.AnimationType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26737a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private AnimationType(int i2) {
            this.f26680a = i2;
        }

        @NotNull
        public static final AnimationType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26737a() {
            return this.f26680a;
        }

        public /* synthetic */ AnimationType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "INTERPOLATOR_INVALID", "INTERPOLATOR_EASE", "INTERPOLATOR_LINEAR", "INTERPOLATOR_EASE_IN", "INTERPOLATOR_EASE_OUT", "INTERPOLATOR_EASE_IN_OUT", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator$INTERPOLATOR_EASE;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator$INTERPOLATOR_EASE_IN;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator$INTERPOLATOR_EASE_IN_OUT;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator$INTERPOLATOR_EASE_OUT;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator$INTERPOLATOR_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator$INTERPOLATOR_LINEAR;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class Interpolator implements WireEnum {

        @NotNull
        public static final ProtoAdapter<Interpolator> ADAPTER = new x(kotlin.jvm.internal.q.a(Interpolator.class), Syntax.PROTO_3, INTERPOLATOR_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26681a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static Interpolator a(int i2) {
                if (i2 == 0) {
                    return INTERPOLATOR_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return INTERPOLATOR_EASE.INSTANCE;
                }
                if (i2 == 2) {
                    return INTERPOLATOR_LINEAR.INSTANCE;
                }
                if (i2 == 3) {
                    return INTERPOLATOR_EASE_IN.INSTANCE;
                }
                if (i2 != 4) {
                    return i2 != 5 ? new Unrecognized(i2) : INTERPOLATOR_EASE_IN_OUT.INSTANCE;
                }
                return INTERPOLATOR_EASE_OUT.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator$INTERPOLATOR_EASE;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class INTERPOLATOR_EASE extends Interpolator {

            @NotNull
            public static final INTERPOLATOR_EASE INSTANCE = new INTERPOLATOR_EASE();

            private INTERPOLATOR_EASE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof INTERPOLATOR_EASE);
            }

            public final int hashCode() {
                return -529635542;
            }

            public final String toString() {
                return "INTERPOLATOR_EASE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator$INTERPOLATOR_EASE_IN;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class INTERPOLATOR_EASE_IN extends Interpolator {

            @NotNull
            public static final INTERPOLATOR_EASE_IN INSTANCE = new INTERPOLATOR_EASE_IN();

            private INTERPOLATOR_EASE_IN() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof INTERPOLATOR_EASE_IN);
            }

            public final int hashCode() {
                return 1337507418;
            }

            public final String toString() {
                return "INTERPOLATOR_EASE_IN";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator$INTERPOLATOR_EASE_IN_OUT;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class INTERPOLATOR_EASE_IN_OUT extends Interpolator {

            @NotNull
            public static final INTERPOLATOR_EASE_IN_OUT INSTANCE = new INTERPOLATOR_EASE_IN_OUT();

            private INTERPOLATOR_EASE_IN_OUT() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof INTERPOLATOR_EASE_IN_OUT);
            }

            public final int hashCode() {
                return 776627145;
            }

            public final String toString() {
                return "INTERPOLATOR_EASE_IN_OUT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator$INTERPOLATOR_EASE_OUT;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class INTERPOLATOR_EASE_OUT extends Interpolator {

            @NotNull
            public static final INTERPOLATOR_EASE_OUT INSTANCE = new INTERPOLATOR_EASE_OUT();

            private INTERPOLATOR_EASE_OUT() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof INTERPOLATOR_EASE_OUT);
            }

            public final int hashCode() {
                return -1486936935;
            }

            public final String toString() {
                return "INTERPOLATOR_EASE_OUT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator$INTERPOLATOR_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class INTERPOLATOR_INVALID extends Interpolator {

            @NotNull
            public static final INTERPOLATOR_INVALID INSTANCE = new INTERPOLATOR_INVALID();

            private INTERPOLATOR_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof INTERPOLATOR_INVALID);
            }

            public final int hashCode() {
                return 967366939;
            }

            public final String toString() {
                return "INTERPOLATOR_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator$INTERPOLATOR_LINEAR;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class INTERPOLATOR_LINEAR extends Interpolator {

            @NotNull
            public static final INTERPOLATOR_LINEAR INSTANCE = new INTERPOLATOR_LINEAR();

            private INTERPOLATOR_LINEAR() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof INTERPOLATOR_LINEAR);
            }

            public final int hashCode() {
                return -1965969567;
            }

            public final String toString() {
                return "INTERPOLATOR_LINEAR";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends Interpolator {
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

            @Override // com.swiggy.gandalf.widgets.v2.AnimationConfig.Interpolator, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26737a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private Interpolator(int i2) {
            this.f26681a = i2;
        }

        @NotNull
        public static final Interpolator fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26737a() {
            return this.f26681a;
        }

        public /* synthetic */ Interpolator(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public AnimationConfig() {
        this(null, 0, 0, null, 0, null, 63, null);
    }

    public AnimationConfig(@NotNull AnimationType animationType, int i2, int i3, @NotNull Interpolator interpolator, int i4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = animationType;
        this.start_delay = i2;
        this.duration = i3;
        this.interpolator = interpolator;
        this.frequency_capping = i4;
    }
}
