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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002$%Ba\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b\u001f\u0010 R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Badge;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "background_color", "text_color", "Lcom/swiggy/gandalf/widgets/v2/Badge$Icon;", "icon", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "animation_config", "", "border_gradient", "Lcom/swiggy/gandalf/widgets/v2/Badge$Shape;", "shape", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Badge$Icon;Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Badge$Shape;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getBackground_color", "getText_color", "Lcom/swiggy/gandalf/widgets/v2/Badge$Icon;", "getIcon", "()Lcom/swiggy/gandalf/widgets/v2/Badge$Icon;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "getAnimation_config", "()Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "Lcom/swiggy/gandalf/widgets/v2/Badge$Shape;", "getShape", "()Lcom/swiggy/gandalf/widgets/v2/Badge$Shape;", "Ljava/util/List;", "getBorder_gradient", "()Ljava/util/List;", "Icon", "Shape", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Badge extends Message {

    @NotNull
    public static final ProtoAdapter<Badge> ADAPTER = new m0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Badge.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Badge", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/badge.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AnimationConfig#ADAPTER", jsonName = "animationConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final AnimationConfig animation_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "borderGradient", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<String> border_gradient;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Badge$Icon#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Icon icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Badge$Shape#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final Shape shape;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String text_color;

    public Badge(String str, String str2, String str3, Icon icon, AnimationConfig animationConfig, List list, Shape shape, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : icon, (i2 & 16) != 0 ? null : animationConfig, (i2 & 32) != 0 ? EmptyList.f87280a : list, (i2 & 64) != 0 ? Shape.SHAPE_INVALID.INSTANCE : shape, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static Badge a(Badge badge, Icon icon, AnimationConfig animationConfig, ByteString byteString) {
        String str = badge.text;
        String str2 = badge.background_color;
        String str3 = badge.text_color;
        List<String> list = badge.border_gradient;
        Shape shape = badge.shape;
        badge.getClass();
        return new Badge(str, str2, str3, icon, animationConfig, list, shape, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Badge)) {
            return false;
        }
        Badge badge = (Badge) obj;
        return Intrinsics.e(unknownFields(), badge.unknownFields()) && Intrinsics.e(this.text, badge.text) && Intrinsics.e(this.background_color, badge.background_color) && Intrinsics.e(this.text_color, badge.text_color) && Intrinsics.e(this.icon, badge.icon) && Intrinsics.e(this.animation_config, badge.animation_config) && Intrinsics.e(this.border_gradient, badge.border_gradient) && Intrinsics.e(this.shape, badge.shape);
    }

    public final AnimationConfig getAnimation_config() {
        return this.animation_config;
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    @NotNull
    public final List<String> getBorder_gradient() {
        return this.border_gradient;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    public final Shape getShape() {
        return this.shape;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getText_color() {
        return this.text_color;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.background_color), 37, this.text_color);
        Icon icon = this.icon;
        int iHashCode = (iB + (icon != null ? icon.hashCode() : 0)) * 37;
        AnimationConfig animationConfig = this.animation_config;
        int iHashCode2 = this.shape.hashCode() + androidx.camera.camera2.internal.l.d((iHashCode + (animationConfig != null ? animationConfig.hashCode() : 0)) * 37, 37, this.border_gradient);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        Icon icon = this.icon;
        if (icon != null) {
            arrayList.add("icon=" + icon);
        }
        AnimationConfig animationConfig = this.animation_config;
        if (animationConfig != null) {
            arrayList.add("animation_config=" + animationConfig);
        }
        if (!this.border_gradient.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("border_gradient=", Internal.sanitize(this.border_gradient), arrayList);
        }
        arrayList.add("shape=" + this.shape);
        return CollectionsKt.b0(arrayList, ", ", "Badge{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Badge$Shape;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "SHAPE_INVALID", "SHAPE_CIRCLE", "SHAPE_HEXAGON", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/Badge$Shape$SHAPE_CIRCLE;", "Lcom/swiggy/gandalf/widgets/v2/Badge$Shape$SHAPE_HEXAGON;", "Lcom/swiggy/gandalf/widgets/v2/Badge$Shape$SHAPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Badge$Shape$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class Shape implements WireEnum {

        @NotNull
        public static final ProtoAdapter<Shape> ADAPTER = new o0(kotlin.jvm.internal.q.a(Shape.class), Syntax.PROTO_3, SHAPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26684a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Badge$Shape$SHAPE_CIRCLE;", "Lcom/swiggy/gandalf/widgets/v2/Badge$Shape;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class SHAPE_CIRCLE extends Shape {

            @NotNull
            public static final SHAPE_CIRCLE INSTANCE = new SHAPE_CIRCLE();

            private SHAPE_CIRCLE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof SHAPE_CIRCLE);
            }

            public final int hashCode() {
                return 1443894793;
            }

            public final String toString() {
                return "SHAPE_CIRCLE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Badge$Shape$SHAPE_HEXAGON;", "Lcom/swiggy/gandalf/widgets/v2/Badge$Shape;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class SHAPE_HEXAGON extends Shape {

            @NotNull
            public static final SHAPE_HEXAGON INSTANCE = new SHAPE_HEXAGON();

            private SHAPE_HEXAGON() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof SHAPE_HEXAGON);
            }

            public final int hashCode() {
                return 1844577255;
            }

            public final String toString() {
                return "SHAPE_HEXAGON";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Badge$Shape$SHAPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Badge$Shape;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class SHAPE_INVALID extends Shape {

            @NotNull
            public static final SHAPE_INVALID INSTANCE = new SHAPE_INVALID();

            private SHAPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof SHAPE_INVALID);
            }

            public final int hashCode() {
                return -1307066434;
            }

            public final String toString() {
                return "SHAPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Badge$Shape$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/Badge$Shape;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends Shape {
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

            @Override // com.swiggy.gandalf.widgets.v2.Badge.Shape, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26685a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private Shape(int i2) {
            this.f26684a = i2;
        }

        @NotNull
        public static final Shape fromValue(int i2) {
            if (i2 == 0) {
                return SHAPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : SHAPE_HEXAGON.INSTANCE;
            }
            return SHAPE_CIRCLE.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26685a() {
            return this.f26684a;
        }

        public /* synthetic */ Shape(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Badge$Icon;", "Lcom/squareup/wire/Message;", "", "", "creative_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getCreative_id", "()Ljava/lang/String;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Icon extends Message {

        @NotNull
        public static final ProtoAdapter<Icon> ADAPTER = new n0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Icon.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Badge.Icon", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/badge.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String creative_id;

        public /* synthetic */ Icon(String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public static Icon a(Icon icon, ByteString byteString) {
            String str = icon.creative_id;
            icon.getClass();
            return new Icon(str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) obj;
            return Intrinsics.e(unknownFields(), icon.unknownFields()) && Intrinsics.e(this.creative_id, icon.creative_id);
        }

        @NotNull
        public final String getCreative_id() {
            return this.creative_id;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.creative_id.hashCode() + (unknownFields().hashCode() * 37);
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
            com.google.android.gms.internal.ads.a.v("creative_id=", Internal.sanitize(this.creative_id), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Icon{", "}", null, 56);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Icon() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public Icon(@NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.creative_id = str;
        }
    }

    public Badge() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public Badge(@NotNull String str, @NotNull String str2, @NotNull String str3, Icon icon, AnimationConfig animationConfig, @NotNull List<String> list, @NotNull Shape shape, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.background_color = str2;
        this.text_color = str3;
        this.icon = icon;
        this.animation_config = animationConfig;
        this.shape = shape;
        this.border_gradient = Internal.immutableCopyOf("border_gradient", list);
    }
}
