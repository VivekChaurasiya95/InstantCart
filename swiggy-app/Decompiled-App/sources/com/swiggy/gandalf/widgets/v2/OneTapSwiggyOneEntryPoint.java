package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cBQ\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OneTapSwiggyOneEntryPoint;", "Lcom/squareup/wire/Message;", "", "", "icon_image", "bg_image", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "text_color", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/OneTapSwiggyOneEntryPoint$DarkMode;", "dark_mode", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/OneTapSwiggyOneEntryPoint$DarkMode;Lokio/ByteString;)V", "Ljava/lang/String;", "getIcon_image", "()Ljava/lang/String;", "getBg_image", "getText", "getText_color", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/OneTapSwiggyOneEntryPoint$DarkMode;", "getDark_mode", "()Lcom/swiggy/gandalf/widgets/v2/OneTapSwiggyOneEntryPoint$DarkMode;", "DarkMode", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OneTapSwiggyOneEntryPoint extends Message {

    @NotNull
    public static final ProtoAdapter<OneTapSwiggyOneEntryPoint> ADAPTER = new lg(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OneTapSwiggyOneEntryPoint.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.OneTapSwiggyOneEntryPoint", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/super_v3.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bgImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String bg_image;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.OneTapSwiggyOneEntryPoint$DarkMode#ADAPTER", jsonName = "darkMode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final DarkMode dark_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String icon_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String text_color;

    public /* synthetic */ OneTapSwiggyOneEntryPoint(String str, String str2, String str3, String str4, Cta cta, DarkMode darkMode, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? null : darkMode, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static OneTapSwiggyOneEntryPoint a(OneTapSwiggyOneEntryPoint oneTapSwiggyOneEntryPoint, Cta cta, DarkMode darkMode, ByteString byteString) {
        String str = oneTapSwiggyOneEntryPoint.icon_image;
        String str2 = oneTapSwiggyOneEntryPoint.bg_image;
        String str3 = oneTapSwiggyOneEntryPoint.text;
        String str4 = oneTapSwiggyOneEntryPoint.text_color;
        oneTapSwiggyOneEntryPoint.getClass();
        return new OneTapSwiggyOneEntryPoint(str, str2, str3, str4, cta, darkMode, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OneTapSwiggyOneEntryPoint)) {
            return false;
        }
        OneTapSwiggyOneEntryPoint oneTapSwiggyOneEntryPoint = (OneTapSwiggyOneEntryPoint) obj;
        return Intrinsics.e(unknownFields(), oneTapSwiggyOneEntryPoint.unknownFields()) && Intrinsics.e(this.icon_image, oneTapSwiggyOneEntryPoint.icon_image) && Intrinsics.e(this.bg_image, oneTapSwiggyOneEntryPoint.bg_image) && Intrinsics.e(this.text, oneTapSwiggyOneEntryPoint.text) && Intrinsics.e(this.text_color, oneTapSwiggyOneEntryPoint.text_color) && Intrinsics.e(this.cta, oneTapSwiggyOneEntryPoint.cta) && Intrinsics.e(this.dark_mode, oneTapSwiggyOneEntryPoint.dark_mode);
    }

    @NotNull
    public final String getBg_image() {
        return this.bg_image;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final DarkMode getDark_mode() {
        return this.dark_mode;
    }

    @NotNull
    public final String getIcon_image() {
        return this.icon_image;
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
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.icon_image), 37, this.bg_image), 37, this.text), 37, this.text_color);
        Cta cta = this.cta;
        int iHashCode = (iB + (cta != null ? cta.hashCode() : 0)) * 37;
        DarkMode darkMode = this.dark_mode;
        int iHashCode2 = iHashCode + (darkMode != null ? darkMode.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("icon_image=", Internal.sanitize(this.icon_image), arrayList);
        com.google.android.gms.internal.ads.a.v("bg_image=", Internal.sanitize(this.bg_image), arrayList);
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        DarkMode darkMode = this.dark_mode;
        if (darkMode != null) {
            arrayList.add("dark_mode=" + darkMode);
        }
        return CollectionsKt.b0(arrayList, ", ", "OneTapSwiggyOneEntryPoint{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OneTapSwiggyOneEntryPoint$DarkMode;", "Lcom/squareup/wire/Message;", "", "", "icon_image", "bg_image", "text_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getIcon_image", "()Ljava/lang/String;", "getBg_image", "getText_color", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class DarkMode extends Message {

        @NotNull
        public static final ProtoAdapter<DarkMode> ADAPTER = new mg(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DarkMode.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.OneTapSwiggyOneEntryPoint.DarkMode", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/super_v3.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bgImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String bg_image;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String icon_image;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String text_color;

        public /* synthetic */ DarkMode(String str, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static DarkMode a(DarkMode darkMode, ByteString byteString) {
            String str = darkMode.icon_image;
            String str2 = darkMode.bg_image;
            String str3 = darkMode.text_color;
            darkMode.getClass();
            return new DarkMode(str, str2, str3, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DarkMode)) {
                return false;
            }
            DarkMode darkMode = (DarkMode) obj;
            return Intrinsics.e(unknownFields(), darkMode.unknownFields()) && Intrinsics.e(this.icon_image, darkMode.icon_image) && Intrinsics.e(this.bg_image, darkMode.bg_image) && Intrinsics.e(this.text_color, darkMode.text_color);
        }

        @NotNull
        public final String getBg_image() {
            return this.bg_image;
        }

        @NotNull
        public final String getIcon_image() {
            return this.icon_image;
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
            int iHashCode = this.text_color.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.icon_image), 37, this.bg_image);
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
            com.google.android.gms.internal.ads.a.v("icon_image=", Internal.sanitize(this.icon_image), arrayList);
            com.google.android.gms.internal.ads.a.v("bg_image=", Internal.sanitize(this.bg_image), arrayList);
            com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "DarkMode{", "}", null, 56);
        }

        public DarkMode() {
            this(null, null, null, null, 15, null);
        }

        public DarkMode(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.icon_image = str;
            this.bg_image = str2;
            this.text_color = str3;
        }
    }

    public OneTapSwiggyOneEntryPoint() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public OneTapSwiggyOneEntryPoint(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, Cta cta, DarkMode darkMode, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.icon_image = str;
        this.bg_image = str2;
        this.text = str3;
        this.text_color = str4;
        this.cta = cta;
        this.dark_mode = darkMode;
    }
}
