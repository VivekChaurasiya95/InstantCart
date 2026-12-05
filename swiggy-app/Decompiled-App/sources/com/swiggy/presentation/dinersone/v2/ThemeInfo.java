package com.swiggy.presentation.dinersone.v2;

import androidx.camera.camera2.internal.l;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/ThemeInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme;", CollectionLinkProcessor.THEME, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme;Lokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme;", "getTheme", "()Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme;", "Theme", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ThemeInfo extends Message {

    @NotNull
    public static final ProtoAdapter<ThemeInfo> ADAPTER = new h(FieldEncoding.LENGTH_DELIMITED, q.a(ThemeInfo.class), "type.googleapis.com/swiggy.presentation.dinersone.v2.ThemeInfo", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v2/digital_menu_config.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v2.ThemeInfo$Theme#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final Theme theme;

    public /* synthetic */ ThemeInfo(Theme theme, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? Theme.THEME_INVALID.INSTANCE : theme, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public static ThemeInfo a(ThemeInfo themeInfo, ByteString byteString) {
        Theme theme = themeInfo.theme;
        themeInfo.getClass();
        return new ThemeInfo(theme, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ThemeInfo)) {
            return false;
        }
        ThemeInfo themeInfo = (ThemeInfo) obj;
        return Intrinsics.e(unknownFields(), themeInfo.unknownFields()) && Intrinsics.e(this.theme, themeInfo.theme);
    }

    @NotNull
    public final Theme getTheme() {
        return this.theme;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.theme.hashCode() + (unknownFields().hashCode() * 37);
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
        arrayList.add("theme=" + this.theme);
        return CollectionsKt.b0(arrayList, ", ", "ThemeInfo{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "THEME_INVALID", "THEME_DIGITAL_MENU_BRAND_ORANGE", "THEME_DIGITAL_MENU_BRAND_BLUE", "THEME_DIGITAL_MENU_BRAND_GREEN", "THEME_DIGITAL_MENU_BRAND_BLACK", "Unrecognized", "Companion", "Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme$THEME_DIGITAL_MENU_BRAND_BLACK;", "Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme$THEME_DIGITAL_MENU_BRAND_BLUE;", "Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme$THEME_DIGITAL_MENU_BRAND_GREEN;", "Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme$THEME_DIGITAL_MENU_BRAND_ORANGE;", "Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme$THEME_INVALID;", "Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme$Unrecognized;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class Theme implements WireEnum {

        @NotNull
        public static final ProtoAdapter<Theme> ADAPTER = new i(q.a(Theme.class), Syntax.PROTO_3, THEME_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27070a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static Theme a(int i2) {
                if (i2 == 0) {
                    return THEME_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return THEME_DIGITAL_MENU_BRAND_ORANGE.INSTANCE;
                }
                if (i2 == 2) {
                    return THEME_DIGITAL_MENU_BRAND_BLUE.INSTANCE;
                }
                if (i2 != 3) {
                    return i2 != 4 ? new Unrecognized(i2) : THEME_DIGITAL_MENU_BRAND_BLACK.INSTANCE;
                }
                return THEME_DIGITAL_MENU_BRAND_GREEN.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme$THEME_DIGITAL_MENU_BRAND_BLACK;", "Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class THEME_DIGITAL_MENU_BRAND_BLACK extends Theme {

            @NotNull
            public static final THEME_DIGITAL_MENU_BRAND_BLACK INSTANCE = new THEME_DIGITAL_MENU_BRAND_BLACK();

            private THEME_DIGITAL_MENU_BRAND_BLACK() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof THEME_DIGITAL_MENU_BRAND_BLACK);
            }

            public final int hashCode() {
                return 525413478;
            }

            public final String toString() {
                return "THEME_DIGITAL_MENU_BRAND_BLACK";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme$THEME_DIGITAL_MENU_BRAND_BLUE;", "Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class THEME_DIGITAL_MENU_BRAND_BLUE extends Theme {

            @NotNull
            public static final THEME_DIGITAL_MENU_BRAND_BLUE INSTANCE = new THEME_DIGITAL_MENU_BRAND_BLUE();

            private THEME_DIGITAL_MENU_BRAND_BLUE() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof THEME_DIGITAL_MENU_BRAND_BLUE);
            }

            public final int hashCode() {
                return 1679517427;
            }

            public final String toString() {
                return "THEME_DIGITAL_MENU_BRAND_BLUE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme$THEME_DIGITAL_MENU_BRAND_GREEN;", "Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class THEME_DIGITAL_MENU_BRAND_GREEN extends Theme {

            @NotNull
            public static final THEME_DIGITAL_MENU_BRAND_GREEN INSTANCE = new THEME_DIGITAL_MENU_BRAND_GREEN();

            private THEME_DIGITAL_MENU_BRAND_GREEN() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof THEME_DIGITAL_MENU_BRAND_GREEN);
            }

            public final int hashCode() {
                return 530213738;
            }

            public final String toString() {
                return "THEME_DIGITAL_MENU_BRAND_GREEN";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme$THEME_DIGITAL_MENU_BRAND_ORANGE;", "Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class THEME_DIGITAL_MENU_BRAND_ORANGE extends Theme {

            @NotNull
            public static final THEME_DIGITAL_MENU_BRAND_ORANGE INSTANCE = new THEME_DIGITAL_MENU_BRAND_ORANGE();

            private THEME_DIGITAL_MENU_BRAND_ORANGE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof THEME_DIGITAL_MENU_BRAND_ORANGE);
            }

            public final int hashCode() {
                return -514320761;
            }

            public final String toString() {
                return "THEME_DIGITAL_MENU_BRAND_ORANGE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme$THEME_INVALID;", "Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class THEME_INVALID extends Theme {

            @NotNull
            public static final THEME_INVALID INSTANCE = new THEME_INVALID();

            private THEME_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof THEME_INVALID);
            }

            public final int hashCode() {
                return -1990182913;
            }

            public final String toString() {
                return "THEME_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme$Unrecognized;", "Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme;", "", "value", "<init>", "(I)V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends Theme {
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

            @Override // com.swiggy.presentation.dinersone.v2.ThemeInfo.Theme, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26875a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private Theme(int i2) {
            this.f27070a = i2;
        }

        @NotNull
        public static final Theme fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26875a() {
            return this.f27070a;
        }

        public /* synthetic */ Theme(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ThemeInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public ThemeInfo(@NotNull Theme theme, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.theme = theme;
    }
}
