package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fBW\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", EntityTileTextContainer.TITLE, "subtitle", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lcom/swiggy/gandalf/widgets/v2/CountdownTimer;", "countdown", "Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "gradient", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay$RenderType;", "title_render_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/CountdownTimer;Lcom/swiggy/gandalf/widgets/v2/GradientStyle;Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay$RenderType;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getSubtitle", "getDescription", "Lcom/swiggy/gandalf/widgets/v2/CountdownTimer;", "getCountdown", "()Lcom/swiggy/gandalf/widgets/v2/CountdownTimer;", "Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "getGradient", "()Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay$RenderType;", "getTitle_render_type", "()Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay$RenderType;", "RenderType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MediaInfoOverlay extends Message {

    @NotNull
    public static final ProtoAdapter<MediaInfoOverlay> ADAPTER = new ve(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MediaInfoOverlay.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MediaInfoOverlay", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CountdownTimer#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final CountdownTimer countdown;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final TextInfo description;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GradientStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final GradientStyle gradient;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TextInfo subtitle;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextInfo title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaInfoOverlay$RenderType#ADAPTER", jsonName = "titleRenderType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final RenderType title_render_type;

    public /* synthetic */ MediaInfoOverlay(TextInfo textInfo, TextInfo textInfo2, TextInfo textInfo3, CountdownTimer countdownTimer, GradientStyle gradientStyle, RenderType renderType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? null : textInfo2, (i2 & 4) != 0 ? null : textInfo3, (i2 & 8) != 0 ? null : countdownTimer, (i2 & 16) != 0 ? null : gradientStyle, (i2 & 32) != 0 ? RenderType.RENDER_TYPE_INVALID.INSTANCE : renderType, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static MediaInfoOverlay a(MediaInfoOverlay mediaInfoOverlay, TextInfo textInfo, TextInfo textInfo2, TextInfo textInfo3, CountdownTimer countdownTimer, GradientStyle gradientStyle, ByteString byteString) {
        RenderType renderType = mediaInfoOverlay.title_render_type;
        mediaInfoOverlay.getClass();
        return new MediaInfoOverlay(textInfo, textInfo2, textInfo3, countdownTimer, gradientStyle, renderType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MediaInfoOverlay)) {
            return false;
        }
        MediaInfoOverlay mediaInfoOverlay = (MediaInfoOverlay) obj;
        return Intrinsics.e(unknownFields(), mediaInfoOverlay.unknownFields()) && Intrinsics.e(this.title, mediaInfoOverlay.title) && Intrinsics.e(this.subtitle, mediaInfoOverlay.subtitle) && Intrinsics.e(this.description, mediaInfoOverlay.description) && Intrinsics.e(this.countdown, mediaInfoOverlay.countdown) && Intrinsics.e(this.gradient, mediaInfoOverlay.gradient) && Intrinsics.e(this.title_render_type, mediaInfoOverlay.title_render_type);
    }

    public final CountdownTimer getCountdown() {
        return this.countdown;
    }

    public final TextInfo getDescription() {
        return this.description;
    }

    public final GradientStyle getGradient() {
        return this.gradient;
    }

    public final TextInfo getSubtitle() {
        return this.subtitle;
    }

    public final TextInfo getTitle() {
        return this.title;
    }

    @NotNull
    public final RenderType getTitle_render_type() {
        return this.title_render_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TextInfo textInfo = this.title;
        int iHashCode2 = (iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        TextInfo textInfo2 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37;
        TextInfo textInfo3 = this.description;
        int iHashCode4 = (iHashCode3 + (textInfo3 != null ? textInfo3.hashCode() : 0)) * 37;
        CountdownTimer countdownTimer = this.countdown;
        int iHashCode5 = (iHashCode4 + (countdownTimer != null ? countdownTimer.hashCode() : 0)) * 37;
        GradientStyle gradientStyle = this.gradient;
        int iHashCode6 = this.title_render_type.hashCode() + ((iHashCode5 + (gradientStyle != null ? gradientStyle.hashCode() : 0)) * 37);
        this.hashCode = iHashCode6;
        return iHashCode6;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        TextInfo textInfo = this.title;
        if (textInfo != null) {
            h.z("title=", textInfo, arrayList);
        }
        TextInfo textInfo2 = this.subtitle;
        if (textInfo2 != null) {
            h.z("subtitle=", textInfo2, arrayList);
        }
        TextInfo textInfo3 = this.description;
        if (textInfo3 != null) {
            h.z("description=", textInfo3, arrayList);
        }
        CountdownTimer countdownTimer = this.countdown;
        if (countdownTimer != null) {
            arrayList.add("countdown=" + countdownTimer);
        }
        GradientStyle gradientStyle = this.gradient;
        if (gradientStyle != null) {
            arrayList.add("gradient=" + gradientStyle);
        }
        arrayList.add("title_render_type=" + this.title_render_type);
        return CollectionsKt.b0(arrayList, ", ", "MediaInfoOverlay{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay$RenderType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "RENDER_TYPE_INVALID", "RENDER_TYPE_OVERLAY", "RENDER_TYPE_BOTTOM", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay$RenderType$RENDER_TYPE_BOTTOM;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay$RenderType$RENDER_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay$RenderType$RENDER_TYPE_OVERLAY;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay$RenderType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class RenderType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<RenderType> ADAPTER = new we(kotlin.jvm.internal.q.a(RenderType.class), Syntax.PROTO_3, RENDER_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26767a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay$RenderType$RENDER_TYPE_BOTTOM;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay$RenderType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RENDER_TYPE_BOTTOM extends RenderType {

            @NotNull
            public static final RENDER_TYPE_BOTTOM INSTANCE = new RENDER_TYPE_BOTTOM();

            private RENDER_TYPE_BOTTOM() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RENDER_TYPE_BOTTOM);
            }

            public final int hashCode() {
                return 2117351064;
            }

            public final String toString() {
                return "RENDER_TYPE_BOTTOM";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay$RenderType$RENDER_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay$RenderType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RENDER_TYPE_INVALID extends RenderType {

            @NotNull
            public static final RENDER_TYPE_INVALID INSTANCE = new RENDER_TYPE_INVALID();

            private RENDER_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RENDER_TYPE_INVALID);
            }

            public final int hashCode() {
                return -1191386358;
            }

            public final String toString() {
                return "RENDER_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay$RenderType$RENDER_TYPE_OVERLAY;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay$RenderType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RENDER_TYPE_OVERLAY extends RenderType {

            @NotNull
            public static final RENDER_TYPE_OVERLAY INSTANCE = new RENDER_TYPE_OVERLAY();

            private RENDER_TYPE_OVERLAY() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RENDER_TYPE_OVERLAY);
            }

            public final int hashCode() {
                return 52508003;
            }

            public final String toString() {
                return "RENDER_TYPE_OVERLAY";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay$RenderType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay$RenderType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends RenderType {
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

            @Override // com.swiggy.gandalf.widgets.v2.MediaInfoOverlay.RenderType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26804a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private RenderType(int i2) {
            this.f26767a = i2;
        }

        @NotNull
        public static final RenderType fromValue(int i2) {
            if (i2 == 0) {
                return RENDER_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : RENDER_TYPE_BOTTOM.INSTANCE;
            }
            return RENDER_TYPE_OVERLAY.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26804a() {
            return this.f26767a;
        }

        public /* synthetic */ RenderType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public MediaInfoOverlay() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public MediaInfoOverlay(TextInfo textInfo, TextInfo textInfo2, TextInfo textInfo3, CountdownTimer countdownTimer, GradientStyle gradientStyle, @NotNull RenderType renderType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = textInfo;
        this.subtitle = textInfo2;
        this.description = textInfo3;
        this.countdown = countdownTimer;
        this.gradient = gradientStyle;
        this.title_render_type = renderType;
    }
}
