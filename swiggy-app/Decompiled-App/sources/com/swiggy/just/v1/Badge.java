package com.swiggy.just.v1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u001a\u001b\u001cBE\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/swiggy/just/v1/Badge;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/just/v1/Badge$BadgeType;", "type", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "background_color", "text_color", "Lcom/swiggy/just/v1/Badge$Icon;", "icon", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/just/v1/Badge$BadgeType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/just/v1/Badge$Icon;Lokio/ByteString;)V", "Lcom/swiggy/just/v1/Badge$BadgeType;", "getType", "()Lcom/swiggy/just/v1/Badge$BadgeType;", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getBackground_color", "getText_color", "Lcom/swiggy/just/v1/Badge$Icon;", "getIcon", "()Lcom/swiggy/just/v1/Badge$Icon;", "BadgeType", "Icon", "ViewStyling", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Badge extends Message {

    @NotNull
    public static final ProtoAdapter<Badge> ADAPTER = new e(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Badge.class), "type.googleapis.com/swiggy.just.v1.Badge", Syntax.PROTO_3, null, "swiggy/just/v1/item.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.swiggy.just.v1.Badge$Icon#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Icon icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String text_color;

    @WireField(adapter = "com.swiggy.just.v1.Badge$BadgeType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final BadgeType type;

    public /* synthetic */ Badge(BadgeType badgeType, String str, String str2, String str3, Icon icon, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? BadgeType.BADGE_TYPE_INVALID.INSTANCE : badgeType, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? null : icon, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static Badge a(Badge badge, Icon icon, ByteString byteString) {
        BadgeType badgeType = badge.type;
        String str = badge.text;
        String str2 = badge.background_color;
        String str3 = badge.text_color;
        badge.getClass();
        return new Badge(badgeType, str, str2, str3, icon, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Badge)) {
            return false;
        }
        Badge badge = (Badge) obj;
        return Intrinsics.e(unknownFields(), badge.unknownFields()) && Intrinsics.e(this.type, badge.type) && Intrinsics.e(this.text, badge.text) && Intrinsics.e(this.background_color, badge.background_color) && Intrinsics.e(this.text_color, badge.text_color) && Intrinsics.e(this.icon, badge.icon);
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getText_color() {
        return this.text_color;
    }

    @NotNull
    public final BadgeType getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b((this.type.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37, this.text), 37, this.background_color), 37, this.text_color);
        Icon icon = this.icon;
        int iHashCode = iB + (icon != null ? icon.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        Icon icon = this.icon;
        if (icon != null) {
            arrayList.add("icon=" + icon);
        }
        return CollectionsKt.b0(arrayList, ", ", "Badge{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000f\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u000e\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"¨\u0006#"}, d2 = {"Lcom/swiggy/just/v1/Badge$BadgeType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "BADGE_TYPE_INVALID", "BADGE_TYPE_AD", "BADGE_TYPE_PREVIOUSLY_BOUGHT", "BADGE_TYPE_SOURCE", "BADGE_TYPE_HANDPICKED", "BADGE_TYPE_GOURMET", "BADGE_TYPE_GIFTING", "BADGE_TYPE_POWERED_BY", "BADGE_TYPE_BEST_SELLER", "BADGE_TYPE_TRENDING", "BADGE_TYPE_DEFAULT", "BADGE_TYPE_INSTA_UPGRADE", "BADGE_TYPE_PRE_BOOK", "Unrecognized", "Companion", "Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_AD;", "Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_BEST_SELLER;", "Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_DEFAULT;", "Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_GIFTING;", "Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_GOURMET;", "Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_HANDPICKED;", "Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_INSTA_UPGRADE;", "Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_INVALID;", "Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_POWERED_BY;", "Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_PREVIOUSLY_BOUGHT;", "Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_PRE_BOOK;", "Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_SOURCE;", "Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_TRENDING;", "Lcom/swiggy/just/v1/Badge$BadgeType$Unrecognized;", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class BadgeType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<BadgeType> ADAPTER = new d(kotlin.jvm.internal.q.a(BadgeType.class), Syntax.PROTO_3, BADGE_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26899a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_AD;", "Lcom/swiggy/just/v1/Badge$BadgeType;", "<init>", "()V", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BADGE_TYPE_AD extends BadgeType {

            @NotNull
            public static final BADGE_TYPE_AD INSTANCE = new BADGE_TYPE_AD();

            private BADGE_TYPE_AD() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BADGE_TYPE_AD);
            }

            public final int hashCode() {
                return 1726350002;
            }

            public final String toString() {
                return "BADGE_TYPE_AD";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_BEST_SELLER;", "Lcom/swiggy/just/v1/Badge$BadgeType;", "<init>", "()V", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BADGE_TYPE_BEST_SELLER extends BadgeType {

            @NotNull
            public static final BADGE_TYPE_BEST_SELLER INSTANCE = new BADGE_TYPE_BEST_SELLER();

            private BADGE_TYPE_BEST_SELLER() {
                super(8, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BADGE_TYPE_BEST_SELLER);
            }

            public final int hashCode() {
                return 1309671563;
            }

            public final String toString() {
                return "BADGE_TYPE_BEST_SELLER";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_DEFAULT;", "Lcom/swiggy/just/v1/Badge$BadgeType;", "<init>", "()V", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BADGE_TYPE_DEFAULT extends BadgeType {

            @NotNull
            public static final BADGE_TYPE_DEFAULT INSTANCE = new BADGE_TYPE_DEFAULT();

            private BADGE_TYPE_DEFAULT() {
                super(10, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BADGE_TYPE_DEFAULT);
            }

            public final int hashCode() {
                return 917154034;
            }

            public final String toString() {
                return "BADGE_TYPE_DEFAULT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_GIFTING;", "Lcom/swiggy/just/v1/Badge$BadgeType;", "<init>", "()V", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BADGE_TYPE_GIFTING extends BadgeType {

            @NotNull
            public static final BADGE_TYPE_GIFTING INSTANCE = new BADGE_TYPE_GIFTING();

            private BADGE_TYPE_GIFTING() {
                super(6, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BADGE_TYPE_GIFTING);
            }

            public final int hashCode() {
                return -600231069;
            }

            public final String toString() {
                return "BADGE_TYPE_GIFTING";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_GOURMET;", "Lcom/swiggy/just/v1/Badge$BadgeType;", "<init>", "()V", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BADGE_TYPE_GOURMET extends BadgeType {

            @NotNull
            public static final BADGE_TYPE_GOURMET INSTANCE = new BADGE_TYPE_GOURMET();

            private BADGE_TYPE_GOURMET() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BADGE_TYPE_GOURMET);
            }

            public final int hashCode() {
                return -414659352;
            }

            public final String toString() {
                return "BADGE_TYPE_GOURMET";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_HANDPICKED;", "Lcom/swiggy/just/v1/Badge$BadgeType;", "<init>", "()V", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BADGE_TYPE_HANDPICKED extends BadgeType {

            @NotNull
            public static final BADGE_TYPE_HANDPICKED INSTANCE = new BADGE_TYPE_HANDPICKED();

            private BADGE_TYPE_HANDPICKED() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BADGE_TYPE_HANDPICKED);
            }

            public final int hashCode() {
                return -218537666;
            }

            public final String toString() {
                return "BADGE_TYPE_HANDPICKED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_INSTA_UPGRADE;", "Lcom/swiggy/just/v1/Badge$BadgeType;", "<init>", "()V", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BADGE_TYPE_INSTA_UPGRADE extends BadgeType {

            @NotNull
            public static final BADGE_TYPE_INSTA_UPGRADE INSTANCE = new BADGE_TYPE_INSTA_UPGRADE();

            private BADGE_TYPE_INSTA_UPGRADE() {
                super(11, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BADGE_TYPE_INSTA_UPGRADE);
            }

            public final int hashCode() {
                return -1469746551;
            }

            public final String toString() {
                return "BADGE_TYPE_INSTA_UPGRADE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_INVALID;", "Lcom/swiggy/just/v1/Badge$BadgeType;", "<init>", "()V", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BADGE_TYPE_INVALID extends BadgeType {

            @NotNull
            public static final BADGE_TYPE_INVALID INSTANCE = new BADGE_TYPE_INVALID();

            private BADGE_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BADGE_TYPE_INVALID);
            }

            public final int hashCode() {
                return 1332135080;
            }

            public final String toString() {
                return "BADGE_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_POWERED_BY;", "Lcom/swiggy/just/v1/Badge$BadgeType;", "<init>", "()V", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BADGE_TYPE_POWERED_BY extends BadgeType {

            @NotNull
            public static final BADGE_TYPE_POWERED_BY INSTANCE = new BADGE_TYPE_POWERED_BY();

            private BADGE_TYPE_POWERED_BY() {
                super(7, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BADGE_TYPE_POWERED_BY);
            }

            public final int hashCode() {
                return -1878663743;
            }

            public final String toString() {
                return "BADGE_TYPE_POWERED_BY";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_PREVIOUSLY_BOUGHT;", "Lcom/swiggy/just/v1/Badge$BadgeType;", "<init>", "()V", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BADGE_TYPE_PREVIOUSLY_BOUGHT extends BadgeType {

            @NotNull
            public static final BADGE_TYPE_PREVIOUSLY_BOUGHT INSTANCE = new BADGE_TYPE_PREVIOUSLY_BOUGHT();

            private BADGE_TYPE_PREVIOUSLY_BOUGHT() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BADGE_TYPE_PREVIOUSLY_BOUGHT);
            }

            public final int hashCode() {
                return -1825715113;
            }

            public final String toString() {
                return "BADGE_TYPE_PREVIOUSLY_BOUGHT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_PRE_BOOK;", "Lcom/swiggy/just/v1/Badge$BadgeType;", "<init>", "()V", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BADGE_TYPE_PRE_BOOK extends BadgeType {

            @NotNull
            public static final BADGE_TYPE_PRE_BOOK INSTANCE = new BADGE_TYPE_PRE_BOOK();

            private BADGE_TYPE_PRE_BOOK() {
                super(12, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BADGE_TYPE_PRE_BOOK);
            }

            public final int hashCode() {
                return 752018036;
            }

            public final String toString() {
                return "BADGE_TYPE_PRE_BOOK";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_SOURCE;", "Lcom/swiggy/just/v1/Badge$BadgeType;", "<init>", "()V", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BADGE_TYPE_SOURCE extends BadgeType {

            @NotNull
            public static final BADGE_TYPE_SOURCE INSTANCE = new BADGE_TYPE_SOURCE();

            private BADGE_TYPE_SOURCE() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BADGE_TYPE_SOURCE);
            }

            public final int hashCode() {
                return -916752598;
            }

            public final String toString() {
                return "BADGE_TYPE_SOURCE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/just/v1/Badge$BadgeType$BADGE_TYPE_TRENDING;", "Lcom/swiggy/just/v1/Badge$BadgeType;", "<init>", "()V", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BADGE_TYPE_TRENDING extends BadgeType {

            @NotNull
            public static final BADGE_TYPE_TRENDING INSTANCE = new BADGE_TYPE_TRENDING();

            private BADGE_TYPE_TRENDING() {
                super(9, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BADGE_TYPE_TRENDING);
            }

            public final int hashCode() {
                return -882321292;
            }

            public final String toString() {
                return "BADGE_TYPE_TRENDING";
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/just/v1/Badge$BadgeType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/just/v1/Badge$BadgeType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static BadgeType a(int i2) {
                switch (i2) {
                    case 0:
                        return BADGE_TYPE_INVALID.INSTANCE;
                    case 1:
                        return BADGE_TYPE_AD.INSTANCE;
                    case 2:
                        return BADGE_TYPE_PREVIOUSLY_BOUGHT.INSTANCE;
                    case 3:
                        return BADGE_TYPE_SOURCE.INSTANCE;
                    case 4:
                        return BADGE_TYPE_HANDPICKED.INSTANCE;
                    case 5:
                        return BADGE_TYPE_GOURMET.INSTANCE;
                    case 6:
                        return BADGE_TYPE_GIFTING.INSTANCE;
                    case 7:
                        return BADGE_TYPE_POWERED_BY.INSTANCE;
                    case 8:
                        return BADGE_TYPE_BEST_SELLER.INSTANCE;
                    case 9:
                        return BADGE_TYPE_TRENDING.INSTANCE;
                    case 10:
                        return BADGE_TYPE_DEFAULT.INSTANCE;
                    case 11:
                        return BADGE_TYPE_INSTA_UPGRADE.INSTANCE;
                    case 12:
                        return BADGE_TYPE_PRE_BOOK.INSTANCE;
                    default:
                        return new Unrecognized(i2);
                }
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/just/v1/Badge$BadgeType$Unrecognized;", "Lcom/swiggy/just/v1/Badge$BadgeType;", "", "value", "<init>", "(I)V", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends BadgeType {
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

            @Override // com.swiggy.just.v1.Badge.BadgeType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27103a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private BadgeType(int i2) {
            this.f26899a = i2;
        }

        @NotNull
        public static final BadgeType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27103a() {
            return this.f26899a;
        }

        public /* synthetic */ BadgeType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/just/v1/Badge$Icon;", "Lcom/squareup/wire/Message;", "", "", "creative_id", "Lcom/swiggy/just/v1/Badge$ViewStyling;", ComposeSessionReplayConstants.CSS.STYLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/just/v1/Badge$ViewStyling;Lokio/ByteString;)V", "Ljava/lang/String;", "getCreative_id", "()Ljava/lang/String;", "Lcom/swiggy/just/v1/Badge$ViewStyling;", "getStyle", "()Lcom/swiggy/just/v1/Badge$ViewStyling;", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Icon extends Message {

        @NotNull
        public static final ProtoAdapter<Icon> ADAPTER = new f(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Icon.class), "type.googleapis.com/swiggy.just.v1.Badge.Icon", Syntax.PROTO_3, null, "swiggy/just/v1/item.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String creative_id;

        @WireField(adapter = "com.swiggy.just.v1.Badge$ViewStyling#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final ViewStyling style;

        public /* synthetic */ Icon(String str, ViewStyling viewStyling, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : viewStyling, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Icon a(Icon icon, ViewStyling viewStyling, ByteString byteString) {
            String str = icon.creative_id;
            icon.getClass();
            return new Icon(str, viewStyling, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) obj;
            return Intrinsics.e(unknownFields(), icon.unknownFields()) && Intrinsics.e(this.creative_id, icon.creative_id) && Intrinsics.e(this.style, icon.style);
        }

        @NotNull
        public final String getCreative_id() {
            return this.creative_id;
        }

        public final ViewStyling getStyle() {
            return this.style;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.creative_id);
            ViewStyling viewStyling = this.style;
            int iHashCode = iB + (viewStyling != null ? viewStyling.hashCode() : 0);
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
            ViewStyling viewStyling = this.style;
            if (viewStyling != null) {
                arrayList.add("style=" + viewStyling);
            }
            return CollectionsKt.b0(arrayList, ", ", "Icon{", "}", null, 56);
        }

        public Icon() {
            this(null, null, null, 7, null);
        }

        public Icon(@NotNull String str, ViewStyling viewStyling, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.creative_id = str;
            this.style = viewStyling;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/just/v1/Badge$ViewStyling;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "Lokio/ByteString;", "unknownFields", "<init>", "(FFLokio/ByteString;)V", "F", "getWidth", "()F", "getHeight", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ViewStyling extends Message {

        @NotNull
        public static final ProtoAdapter<ViewStyling> ADAPTER = new g(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ViewStyling.class), "type.googleapis.com/swiggy.just.v1.Badge.ViewStyling", Syntax.PROTO_3, null, "swiggy/just/v1/item.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final float height;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final float width;

        public /* synthetic */ ViewStyling(float f2, float f3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0.0f : f2, (i2 & 2) != 0 ? 0.0f : f3, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static ViewStyling a(ViewStyling viewStyling, ByteString byteString) {
            float f2 = viewStyling.width;
            float f3 = viewStyling.height;
            viewStyling.getClass();
            return new ViewStyling(f2, f3, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ViewStyling)) {
                return false;
            }
            ViewStyling viewStyling = (ViewStyling) obj;
            return Intrinsics.e(unknownFields(), viewStyling.unknownFields()) && this.width == viewStyling.width && this.height == viewStyling.height;
        }

        public final float getHeight() {
            return this.height;
        }

        public final float getWidth() {
            return this.width;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Float.hashCode(this.height) + androidx.appcompat.widget.a1.c(this.width, unknownFields().hashCode() * 37, 37);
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
            com.google.android.gms.internal.ads.a.p("width=", this.width, arrayList);
            com.google.android.gms.internal.ads.a.p("height=", this.height, arrayList);
            return CollectionsKt.b0(arrayList, ", ", "ViewStyling{", "}", null, 56);
        }

        public ViewStyling() {
            this(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7, null);
        }

        public ViewStyling(float f2, float f3, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.width = f2;
            this.height = f3;
        }
    }

    public Badge() {
        this(null, null, null, null, null, null, 63, null);
    }

    public Badge(@NotNull BadgeType badgeType, @NotNull String str, @NotNull String str2, @NotNull String str3, Icon icon, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = badgeType;
        this.text = str;
        this.background_color = str2;
        this.text_color = str3;
        this.icon = icon;
    }
}
