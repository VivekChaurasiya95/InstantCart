package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B?\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Style;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "Lcom/swiggy/gandalf/widgets/v2/Alignment;", "alignment", "Lcom/swiggy/gandalf/widgets/v2/Style$Background;", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Dimension;Lcom/swiggy/gandalf/widgets/v2/Dimension;Lcom/swiggy/gandalf/widgets/v2/Alignment;Lcom/swiggy/gandalf/widgets/v2/Style$Background;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getWidth", "()Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getHeight", "Lcom/swiggy/gandalf/widgets/v2/Alignment;", "getAlignment", "()Lcom/swiggy/gandalf/widgets/v2/Alignment;", "Lcom/swiggy/gandalf/widgets/v2/Style$Background;", "getBackground", "()Lcom/swiggy/gandalf/widgets/v2/Style$Background;", "Background", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Style extends Message {

    @NotNull
    public static final ProtoAdapter<Style> ADAPTER = new cn(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Style.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Style", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/common_style.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Alignment#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final Alignment alignment;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Style$Background#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Background background;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Dimension height;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Dimension width;

    public /* synthetic */ Style(Dimension dimension, Dimension dimension2, Alignment alignment, Background background, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : dimension, (i2 & 2) != 0 ? null : dimension2, (i2 & 4) != 0 ? Alignment.ALIGNMENT_INVALID.INSTANCE : alignment, (i2 & 8) != 0 ? null : background, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static Style a(Style style, Dimension dimension, Dimension dimension2, Background background, ByteString byteString) {
        Alignment alignment = style.alignment;
        style.getClass();
        return new Style(dimension, dimension2, alignment, background, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Style)) {
            return false;
        }
        Style style = (Style) obj;
        return Intrinsics.e(unknownFields(), style.unknownFields()) && Intrinsics.e(this.width, style.width) && Intrinsics.e(this.height, style.height) && Intrinsics.e(this.alignment, style.alignment) && Intrinsics.e(this.background, style.background);
    }

    @NotNull
    public final Alignment getAlignment() {
        return this.alignment;
    }

    public final Background getBackground() {
        return this.background;
    }

    public final Dimension getHeight() {
        return this.height;
    }

    public final Dimension getWidth() {
        return this.width;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Dimension dimension = this.width;
        int iHashCode2 = (iHashCode + (dimension != null ? dimension.hashCode() : 0)) * 37;
        Dimension dimension2 = this.height;
        int iHashCode3 = (this.alignment.hashCode() + ((iHashCode2 + (dimension2 != null ? dimension2.hashCode() : 0)) * 37)) * 37;
        Background background = this.background;
        int iHashCode4 = iHashCode3 + (background != null ? background.hashCode() : 0);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Dimension dimension = this.width;
        if (dimension != null) {
            com.swiggy.assure.v1.x0.y("width=", dimension, arrayList);
        }
        Dimension dimension2 = this.height;
        if (dimension2 != null) {
            com.swiggy.assure.v1.x0.y("height=", dimension2, arrayList);
        }
        arrayList.add("alignment=" + this.alignment);
        Background background = this.background;
        if (background != null) {
            arrayList.add("background=" + background);
        }
        return CollectionsKt.b0(arrayList, ", ", "Style{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Style$Background;", "Lcom/squareup/wire/Message;", "", "", "color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getColor", "()Ljava/lang/String;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Background extends Message {

        @NotNull
        public static final ProtoAdapter<Background> ADAPTER = new bn(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Background.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Style.Background", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/common_style.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String color;

        public /* synthetic */ Background(String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public static Background a(Background background, ByteString byteString) {
            String str = background.color;
            background.getClass();
            return new Background(str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Background)) {
                return false;
            }
            Background background = (Background) obj;
            return Intrinsics.e(unknownFields(), background.unknownFields()) && Intrinsics.e(this.color, background.color);
        }

        @NotNull
        public final String getColor() {
            return this.color;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.color.hashCode() + (unknownFields().hashCode() * 37);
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
            com.google.android.gms.internal.ads.a.v("color=", Internal.sanitize(this.color), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Background{", "}", null, 56);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Background() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public Background(@NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.color = str;
        }
    }

    public Style() {
        this(null, null, null, null, null, 31, null);
    }

    public Style(Dimension dimension, Dimension dimension2, @NotNull Alignment alignment, Background background, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.width = dimension;
        this.height = dimension2;
        this.alignment = alignment;
        this.background = background;
    }
}
