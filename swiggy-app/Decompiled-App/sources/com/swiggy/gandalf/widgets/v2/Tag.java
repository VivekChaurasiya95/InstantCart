package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0017\u0018B7\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Tag;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/Tag$TagItem;", FirebaseAnalytics.Param.ITEMS, "Lcom/swiggy/gandalf/widgets/v2/Tag$DisplayType;", "display_type", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "animation_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Tag$DisplayType;Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Tag$DisplayType;", "getDisplay_type", "()Lcom/swiggy/gandalf/widgets/v2/Tag$DisplayType;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "getAnimation_config", "()Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "TagItem", "DisplayType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Tag extends Message {

    @NotNull
    public static final ProtoAdapter<Tag> ADAPTER = new jo(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Tag.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Tag", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/tag.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AnimationConfig#ADAPTER", jsonName = "animationConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 4)
    private final AnimationConfig animation_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Tag$DisplayType#ADAPTER", jsonName = "displayType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final DisplayType display_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Tag$TagItem#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<TagItem> items;

    public Tag(List list, DisplayType displayType, AnimationConfig animationConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? DisplayType.DISPLAY_TYPE_INVALID.INSTANCE : displayType, (i2 & 4) != 0 ? null : animationConfig, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static Tag a(Tag tag, List list, AnimationConfig animationConfig, ByteString byteString) {
        DisplayType displayType = tag.display_type;
        tag.getClass();
        return new Tag(list, displayType, animationConfig, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Tag)) {
            return false;
        }
        Tag tag = (Tag) obj;
        return Intrinsics.e(unknownFields(), tag.unknownFields()) && Intrinsics.e(this.items, tag.items) && Intrinsics.e(this.display_type, tag.display_type) && Intrinsics.e(this.animation_config, tag.animation_config);
    }

    public final AnimationConfig getAnimation_config() {
        return this.animation_config;
    }

    @NotNull
    public final DisplayType getDisplay_type() {
        return this.display_type;
    }

    @NotNull
    public final List<TagItem> getItems() {
        return this.items;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.display_type.hashCode() + androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.items)) * 37;
        AnimationConfig animationConfig = this.animation_config;
        int iHashCode2 = iHashCode + (animationConfig != null ? animationConfig.hashCode() : 0);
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
        if (!this.items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("items=", arrayList, this.items);
        }
        arrayList.add("display_type=" + this.display_type);
        AnimationConfig animationConfig = this.animation_config;
        if (animationConfig != null) {
            arrayList.add("animation_config=" + animationConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "Tag{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Tag$DisplayType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "DISPLAY_TYPE_INVALID", "DISPLAY_TYPE_SEQUENCE", "DISPLAY_TYPE_FLIP", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/Tag$DisplayType$DISPLAY_TYPE_FLIP;", "Lcom/swiggy/gandalf/widgets/v2/Tag$DisplayType$DISPLAY_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Tag$DisplayType$DISPLAY_TYPE_SEQUENCE;", "Lcom/swiggy/gandalf/widgets/v2/Tag$DisplayType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class DisplayType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<DisplayType> ADAPTER = new ko(kotlin.jvm.internal.q.a(DisplayType.class), Syntax.PROTO_3, DISPLAY_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26806a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Tag$DisplayType$DISPLAY_TYPE_FLIP;", "Lcom/swiggy/gandalf/widgets/v2/Tag$DisplayType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DISPLAY_TYPE_FLIP extends DisplayType {

            @NotNull
            public static final DISPLAY_TYPE_FLIP INSTANCE = new DISPLAY_TYPE_FLIP();

            private DISPLAY_TYPE_FLIP() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DISPLAY_TYPE_FLIP);
            }

            public final int hashCode() {
                return -557701300;
            }

            public final String toString() {
                return "DISPLAY_TYPE_FLIP";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Tag$DisplayType$DISPLAY_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Tag$DisplayType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DISPLAY_TYPE_INVALID extends DisplayType {

            @NotNull
            public static final DISPLAY_TYPE_INVALID INSTANCE = new DISPLAY_TYPE_INVALID();

            private DISPLAY_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DISPLAY_TYPE_INVALID);
            }

            public final int hashCode() {
                return 1185476248;
            }

            public final String toString() {
                return "DISPLAY_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Tag$DisplayType$DISPLAY_TYPE_SEQUENCE;", "Lcom/swiggy/gandalf/widgets/v2/Tag$DisplayType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DISPLAY_TYPE_SEQUENCE extends DisplayType {

            @NotNull
            public static final DISPLAY_TYPE_SEQUENCE INSTANCE = new DISPLAY_TYPE_SEQUENCE();

            private DISPLAY_TYPE_SEQUENCE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DISPLAY_TYPE_SEQUENCE);
            }

            public final int hashCode() {
                return -1179185376;
            }

            public final String toString() {
                return "DISPLAY_TYPE_SEQUENCE";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Tag$DisplayType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/Tag$DisplayType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends DisplayType {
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

            @Override // com.swiggy.gandalf.widgets.v2.Tag.DisplayType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26806a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private DisplayType(int i2) {
            this.f26806a = i2;
        }

        @NotNull
        public static final DisplayType fromValue(int i2) {
            if (i2 == 0) {
                return DISPLAY_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : DISPLAY_TYPE_FLIP.INSTANCE;
            }
            return DISPLAY_TYPE_SEQUENCE.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26806a() {
            return this.f26806a;
        }

        public /* synthetic */ DisplayType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public Tag(@NotNull List<TagItem> list, @NotNull DisplayType displayType, AnimationConfig animationConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.display_type = displayType;
        this.animation_config = animationConfig;
        this.items = Internal.immutableCopyOf(FirebaseAnalytics.Param.ITEMS, list);
    }

    public Tag() {
        this(null, null, null, null, 15, null);
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Tag$TagItem;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", EntityTileTextContainer.TITLE, "", "logo", "background_color", "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "border", "Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "corner_radius", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/BorderStyle;Lcom/swiggy/gandalf/widgets/v2/CornerRadius;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Ljava/lang/String;", "getLogo", "()Ljava/lang/String;", "getBackground_color", "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "getBorder", "()Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "getCorner_radius", "()Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class TagItem extends Message {

        @NotNull
        public static final ProtoAdapter<TagItem> ADAPTER = new lo(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TagItem.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Tag.TagItem", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/tag.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String background_color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BorderStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final BorderStyle border;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CornerRadius#ADAPTER", jsonName = "cornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final CornerRadius corner_radius;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String logo;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final TextInfo title;

        public /* synthetic */ TagItem(TextInfo textInfo, String str, String str2, BorderStyle borderStyle, CornerRadius cornerRadius, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? null : borderStyle, (i2 & 16) != 0 ? null : cornerRadius, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static TagItem a(TagItem tagItem, TextInfo textInfo, BorderStyle borderStyle, CornerRadius cornerRadius, ByteString byteString) {
            String str = tagItem.logo;
            String str2 = tagItem.background_color;
            tagItem.getClass();
            return new TagItem(textInfo, str, str2, borderStyle, cornerRadius, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TagItem)) {
                return false;
            }
            TagItem tagItem = (TagItem) obj;
            return Intrinsics.e(unknownFields(), tagItem.unknownFields()) && Intrinsics.e(this.title, tagItem.title) && Intrinsics.e(this.logo, tagItem.logo) && Intrinsics.e(this.background_color, tagItem.background_color) && Intrinsics.e(this.border, tagItem.border) && Intrinsics.e(this.corner_radius, tagItem.corner_radius);
        }

        @NotNull
        public final String getBackground_color() {
            return this.background_color;
        }

        public final BorderStyle getBorder() {
            return this.border;
        }

        public final CornerRadius getCorner_radius() {
            return this.corner_radius;
        }

        @NotNull
        public final String getLogo() {
            return this.logo;
        }

        public final TextInfo getTitle() {
            return this.title;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            TextInfo textInfo = this.title;
            int iB = defpackage.w.b(defpackage.w.b((iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37, 37, this.logo), 37, this.background_color);
            BorderStyle borderStyle = this.border;
            int iHashCode2 = (iB + (borderStyle != null ? borderStyle.hashCode() : 0)) * 37;
            CornerRadius cornerRadius = this.corner_radius;
            int iHashCode3 = iHashCode2 + (cornerRadius != null ? cornerRadius.hashCode() : 0);
            this.hashCode = iHashCode3;
            return iHashCode3;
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
            com.google.android.gms.internal.ads.a.v("logo=", Internal.sanitize(this.logo), arrayList);
            com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
            BorderStyle borderStyle = this.border;
            if (borderStyle != null) {
                arrayList.add("border=" + borderStyle);
            }
            CornerRadius cornerRadius = this.corner_radius;
            if (cornerRadius != null) {
                arrayList.add("corner_radius=" + cornerRadius);
            }
            return CollectionsKt.b0(arrayList, ", ", "TagItem{", "}", null, 56);
        }

        public TagItem() {
            this(null, null, null, null, null, null, 63, null);
        }

        public TagItem(TextInfo textInfo, @NotNull String str, @NotNull String str2, BorderStyle borderStyle, CornerRadius cornerRadius, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.title = textInfo;
            this.logo = str;
            this.background_color = str2;
            this.border = borderStyle;
            this.corner_radius = cornerRadius;
        }
    }
}
