package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.InlineSeparatorConfig;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001c\u001dBC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "position", "", "Lcom/swiggy/presentation/food/v2/WidgetBadgeElement;", "badges", "Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList$LayoutStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig;", "inline_separator_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/BadgePosition;Ljava/util/List;Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList$LayoutStyle;Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "getPosition", "()Lcom/swiggy/presentation/food/v2/BadgePosition;", "Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList$LayoutStyle;", "getStyle", "()Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList$LayoutStyle;", "Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig;", "getInline_separator_config", "()Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig;", "Ljava/util/List;", "getBadges", "()Ljava/util/List;", "LayoutStyle", "LayoutStyleType", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PositionedWidgetBadgeList extends Message {

    @NotNull
    public static final ProtoAdapter<PositionedWidgetBadgeList> ADAPTER = new r8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PositionedWidgetBadgeList.class), "type.googleapis.com/swiggy.presentation.food.v2.PositionedWidgetBadgeList", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/widget_badge_element.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.WidgetBadgeElement#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<WidgetBadgeElement> badges;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.InlineSeparatorConfig#ADAPTER", jsonName = "inlineSeparatorConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final InlineSeparatorConfig inline_separator_config;

    @WireField(adapter = "com.swiggy.presentation.food.v2.BadgePosition#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final BadgePosition position;

    @WireField(adapter = "com.swiggy.presentation.food.v2.PositionedWidgetBadgeList$LayoutStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final LayoutStyle style;

    public PositionedWidgetBadgeList(BadgePosition badgePosition, List list, LayoutStyle layoutStyle, InlineSeparatorConfig inlineSeparatorConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? BadgePosition.BADGE_POSITION_INVALID.INSTANCE : badgePosition, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? null : layoutStyle, (i2 & 8) != 0 ? null : inlineSeparatorConfig, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static PositionedWidgetBadgeList a(PositionedWidgetBadgeList positionedWidgetBadgeList, List list, LayoutStyle layoutStyle, InlineSeparatorConfig inlineSeparatorConfig, ByteString byteString) {
        BadgePosition badgePosition = positionedWidgetBadgeList.position;
        positionedWidgetBadgeList.getClass();
        return new PositionedWidgetBadgeList(badgePosition, list, layoutStyle, inlineSeparatorConfig, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PositionedWidgetBadgeList)) {
            return false;
        }
        PositionedWidgetBadgeList positionedWidgetBadgeList = (PositionedWidgetBadgeList) obj;
        return Intrinsics.e(unknownFields(), positionedWidgetBadgeList.unknownFields()) && Intrinsics.e(this.position, positionedWidgetBadgeList.position) && Intrinsics.e(this.badges, positionedWidgetBadgeList.badges) && Intrinsics.e(this.style, positionedWidgetBadgeList.style) && Intrinsics.e(this.inline_separator_config, positionedWidgetBadgeList.inline_separator_config);
    }

    @NotNull
    public final List<WidgetBadgeElement> getBadges() {
        return this.badges;
    }

    public final InlineSeparatorConfig getInline_separator_config() {
        return this.inline_separator_config;
    }

    @NotNull
    public final BadgePosition getPosition() {
        return this.position;
    }

    public final LayoutStyle getStyle() {
        return this.style;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d((this.position.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37, this.badges);
        LayoutStyle layoutStyle = this.style;
        int iHashCode = (iD + (layoutStyle != null ? layoutStyle.hashCode() : 0)) * 37;
        InlineSeparatorConfig inlineSeparatorConfig = this.inline_separator_config;
        int iHashCode2 = iHashCode + (inlineSeparatorConfig != null ? inlineSeparatorConfig.hashCode() : 0);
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
        arrayList.add("position=" + this.position);
        if (!this.badges.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("badges=", arrayList, this.badges);
        }
        LayoutStyle layoutStyle = this.style;
        if (layoutStyle != null) {
            arrayList.add("style=" + layoutStyle);
        }
        InlineSeparatorConfig inlineSeparatorConfig = this.inline_separator_config;
        if (inlineSeparatorConfig != null) {
            arrayList.add("inline_separator_config=" + inlineSeparatorConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "PositionedWidgetBadgeList{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList$LayoutStyleType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "LAYOUT_STYLE_TYPE_INVALID", "LAYOUT_STYLE_TYPE_DEFAULT", "LAYOUT_STYLE_TYPE_FLEX", "Unrecognized", "Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList$LayoutStyleType$LAYOUT_STYLE_TYPE_DEFAULT;", "Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList$LayoutStyleType$LAYOUT_STYLE_TYPE_FLEX;", "Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList$LayoutStyleType$LAYOUT_STYLE_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList$LayoutStyleType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class LayoutStyleType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<LayoutStyleType> ADAPTER = new t8(kotlin.jvm.internal.q.a(LayoutStyleType.class), Syntax.PROTO_3, LAYOUT_STYLE_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27116a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList$LayoutStyleType$LAYOUT_STYLE_TYPE_DEFAULT;", "Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList$LayoutStyleType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LAYOUT_STYLE_TYPE_DEFAULT extends LayoutStyleType {

            @NotNull
            public static final LAYOUT_STYLE_TYPE_DEFAULT INSTANCE = new LAYOUT_STYLE_TYPE_DEFAULT();

            private LAYOUT_STYLE_TYPE_DEFAULT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LAYOUT_STYLE_TYPE_DEFAULT);
            }

            public final int hashCode() {
                return -1807297264;
            }

            public final String toString() {
                return "LAYOUT_STYLE_TYPE_DEFAULT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList$LayoutStyleType$LAYOUT_STYLE_TYPE_FLEX;", "Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList$LayoutStyleType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LAYOUT_STYLE_TYPE_FLEX extends LayoutStyleType {

            @NotNull
            public static final LAYOUT_STYLE_TYPE_FLEX INSTANCE = new LAYOUT_STYLE_TYPE_FLEX();

            private LAYOUT_STYLE_TYPE_FLEX() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LAYOUT_STYLE_TYPE_FLEX);
            }

            public final int hashCode() {
                return 74253162;
            }

            public final String toString() {
                return "LAYOUT_STYLE_TYPE_FLEX";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList$LayoutStyleType$LAYOUT_STYLE_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList$LayoutStyleType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LAYOUT_STYLE_TYPE_INVALID extends LayoutStyleType {

            @NotNull
            public static final LAYOUT_STYLE_TYPE_INVALID INSTANCE = new LAYOUT_STYLE_TYPE_INVALID();

            private LAYOUT_STYLE_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LAYOUT_STYLE_TYPE_INVALID);
            }

            public final int hashCode() {
                return -1392316218;
            }

            public final String toString() {
                return "LAYOUT_STYLE_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList$LayoutStyleType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList$LayoutStyleType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends LayoutStyleType {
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

            @Override // com.swiggy.presentation.food.v2.PositionedWidgetBadgeList.LayoutStyleType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26850a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private LayoutStyleType(int i2) {
            this.f27116a = i2;
        }

        @NotNull
        public static final LayoutStyleType fromValue(int i2) {
            if (i2 == 0) {
                return LAYOUT_STYLE_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : LAYOUT_STYLE_TYPE_FLEX.INSTANCE;
            }
            return LAYOUT_STYLE_TYPE_DEFAULT.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26850a() {
            return this.f27116a;
        }

        public /* synthetic */ LayoutStyleType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList$LayoutStyle;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList$LayoutStyleType;", "type", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList$LayoutStyleType;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList$LayoutStyleType;", "getType", "()Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList$LayoutStyleType;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class LayoutStyle extends Message {

        @NotNull
        public static final ProtoAdapter<LayoutStyle> ADAPTER = new s8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LayoutStyle.class), "type.googleapis.com/swiggy.presentation.food.v2.PositionedWidgetBadgeList.LayoutStyle", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/widget_badge_element.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.presentation.food.v2.PositionedWidgetBadgeList$LayoutStyleType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final LayoutStyleType type;

        public /* synthetic */ LayoutStyle(LayoutStyleType layoutStyleType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? LayoutStyleType.LAYOUT_STYLE_TYPE_INVALID.INSTANCE : layoutStyleType, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public static LayoutStyle a(LayoutStyle layoutStyle, ByteString byteString) {
            LayoutStyleType layoutStyleType = layoutStyle.type;
            layoutStyle.getClass();
            return new LayoutStyle(layoutStyleType, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof LayoutStyle)) {
                return false;
            }
            LayoutStyle layoutStyle = (LayoutStyle) obj;
            return Intrinsics.e(unknownFields(), layoutStyle.unknownFields()) && Intrinsics.e(this.type, layoutStyle.type);
        }

        @NotNull
        public final LayoutStyleType getType() {
            return this.type;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.type.hashCode() + (unknownFields().hashCode() * 37);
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
            return CollectionsKt.b0(arrayList, ", ", "LayoutStyle{", "}", null, 56);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public LayoutStyle() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public LayoutStyle(@NotNull LayoutStyleType layoutStyleType, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.type = layoutStyleType;
        }
    }

    public PositionedWidgetBadgeList() {
        this(null, null, null, null, null, 31, null);
    }

    public PositionedWidgetBadgeList(@NotNull BadgePosition badgePosition, @NotNull List<WidgetBadgeElement> list, LayoutStyle layoutStyle, InlineSeparatorConfig inlineSeparatorConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.position = badgePosition;
        this.style = layoutStyle;
        this.inline_separator_config = inlineSeparatorConfig;
        this.badges = Internal.immutableCopyOf("badges", list);
    }
}
