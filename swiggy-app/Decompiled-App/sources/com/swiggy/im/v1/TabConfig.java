package com.swiggy.im.v1;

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
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/swiggy/im/v1/TabConfig;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/TabConfig$TabStyle;", "tab_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/TabConfig$TabStyle;Lokio/ByteString;)V", "Lcom/swiggy/im/v1/TabConfig$TabStyle;", "getTab_style", "()Lcom/swiggy/im/v1/TabConfig$TabStyle;", "TabStyle", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TabConfig extends Message {

    @NotNull
    public static final ProtoAdapter<TabConfig> ADAPTER = new h5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TabConfig.class), "type.googleapis.com/swiggy.im.v1.TabConfig", Syntax.PROTO_3, null, "swiggy/im/v1/stacked_discovery_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.im.v1.TabConfig$TabStyle#ADAPTER", jsonName = "tabStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final TabStyle tab_style;

    public /* synthetic */ TabConfig(TabStyle tabStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? TabStyle.TAB_STYLE_INVALID.INSTANCE : tabStyle, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public static TabConfig a(TabConfig tabConfig, ByteString byteString) {
        TabStyle tabStyle = tabConfig.tab_style;
        tabConfig.getClass();
        return new TabConfig(tabStyle, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TabConfig)) {
            return false;
        }
        TabConfig tabConfig = (TabConfig) obj;
        return Intrinsics.e(unknownFields(), tabConfig.unknownFields()) && Intrinsics.e(this.tab_style, tabConfig.tab_style);
    }

    @NotNull
    public final TabStyle getTab_style() {
        return this.tab_style;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.tab_style.hashCode() + (unknownFields().hashCode() * 37);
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
        arrayList.add("tab_style=" + this.tab_style);
        return CollectionsKt.b0(arrayList, ", ", "TabConfig{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/im/v1/TabConfig$TabStyle;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "TAB_STYLE_INVALID", "TAB_STYLE_IMAGE_ABOVE_TEXT_LEGACY", "TAB_STYLE_IMAGE_LEADING_TEXT", "TAB_STYLE_IMAGE_ABOVE_TEXT", "Unrecognized", "Companion", "Lcom/swiggy/im/v1/TabConfig$TabStyle$TAB_STYLE_IMAGE_ABOVE_TEXT;", "Lcom/swiggy/im/v1/TabConfig$TabStyle$TAB_STYLE_IMAGE_ABOVE_TEXT_LEGACY;", "Lcom/swiggy/im/v1/TabConfig$TabStyle$TAB_STYLE_IMAGE_LEADING_TEXT;", "Lcom/swiggy/im/v1/TabConfig$TabStyle$TAB_STYLE_INVALID;", "Lcom/swiggy/im/v1/TabConfig$TabStyle$Unrecognized;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class TabStyle implements WireEnum {

        @NotNull
        public static final ProtoAdapter<TabStyle> ADAPTER = new i5(kotlin.jvm.internal.q.a(TabStyle.class), Syntax.PROTO_3, TAB_STYLE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26875a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/TabConfig$TabStyle$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/im/v1/TabConfig$TabStyle;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static TabStyle a(int i2) {
                if (i2 == 0) {
                    return TAB_STYLE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return TAB_STYLE_IMAGE_ABOVE_TEXT_LEGACY.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : TAB_STYLE_IMAGE_ABOVE_TEXT.INSTANCE;
                }
                return TAB_STYLE_IMAGE_LEADING_TEXT.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/TabConfig$TabStyle$TAB_STYLE_IMAGE_ABOVE_TEXT;", "Lcom/swiggy/im/v1/TabConfig$TabStyle;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TAB_STYLE_IMAGE_ABOVE_TEXT extends TabStyle {

            @NotNull
            public static final TAB_STYLE_IMAGE_ABOVE_TEXT INSTANCE = new TAB_STYLE_IMAGE_ABOVE_TEXT();

            private TAB_STYLE_IMAGE_ABOVE_TEXT() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TAB_STYLE_IMAGE_ABOVE_TEXT);
            }

            public final int hashCode() {
                return 115532208;
            }

            public final String toString() {
                return "TAB_STYLE_IMAGE_ABOVE_TEXT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/TabConfig$TabStyle$TAB_STYLE_IMAGE_ABOVE_TEXT_LEGACY;", "Lcom/swiggy/im/v1/TabConfig$TabStyle;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TAB_STYLE_IMAGE_ABOVE_TEXT_LEGACY extends TabStyle {

            @NotNull
            public static final TAB_STYLE_IMAGE_ABOVE_TEXT_LEGACY INSTANCE = new TAB_STYLE_IMAGE_ABOVE_TEXT_LEGACY();

            private TAB_STYLE_IMAGE_ABOVE_TEXT_LEGACY() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TAB_STYLE_IMAGE_ABOVE_TEXT_LEGACY);
            }

            public final int hashCode() {
                return 1361755448;
            }

            public final String toString() {
                return "TAB_STYLE_IMAGE_ABOVE_TEXT_LEGACY";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/TabConfig$TabStyle$TAB_STYLE_IMAGE_LEADING_TEXT;", "Lcom/swiggy/im/v1/TabConfig$TabStyle;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TAB_STYLE_IMAGE_LEADING_TEXT extends TabStyle {

            @NotNull
            public static final TAB_STYLE_IMAGE_LEADING_TEXT INSTANCE = new TAB_STYLE_IMAGE_LEADING_TEXT();

            private TAB_STYLE_IMAGE_LEADING_TEXT() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TAB_STYLE_IMAGE_LEADING_TEXT);
            }

            public final int hashCode() {
                return 732271527;
            }

            public final String toString() {
                return "TAB_STYLE_IMAGE_LEADING_TEXT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/TabConfig$TabStyle$TAB_STYLE_INVALID;", "Lcom/swiggy/im/v1/TabConfig$TabStyle;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TAB_STYLE_INVALID extends TabStyle {

            @NotNull
            public static final TAB_STYLE_INVALID INSTANCE = new TAB_STYLE_INVALID();

            private TAB_STYLE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TAB_STYLE_INVALID);
            }

            public final int hashCode() {
                return 1075862970;
            }

            public final String toString() {
                return "TAB_STYLE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/TabConfig$TabStyle$Unrecognized;", "Lcom/swiggy/im/v1/TabConfig$TabStyle;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends TabStyle {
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

            @Override // com.swiggy.im.v1.TabConfig.TabStyle, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26788a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private TabStyle(int i2) {
            this.f26875a = i2;
        }

        @NotNull
        public static final TabStyle fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26788a() {
            return this.f26875a;
        }

        public /* synthetic */ TabStyle(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TabConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public TabConfig(@NotNull TabStyle tabStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.tab_style = tabStyle;
    }
}
