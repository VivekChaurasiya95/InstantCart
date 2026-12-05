package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001c\u001dBO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SurgeWidget;", "Lcom/squareup/wire/Message;", "", "", "icon_url", "header_text", "sub_text", "surge_type", "Lcom/swiggy/gandalf/widgets/v2/SurgeWidget$BackgroundLottie;", "lottie", "Lcom/swiggy/gandalf/widgets/v2/SurgeWidget$SurgeVariant;", "variant", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/SurgeWidget$BackgroundLottie;Lcom/swiggy/gandalf/widgets/v2/SurgeWidget$SurgeVariant;Lokio/ByteString;)V", "Ljava/lang/String;", "getIcon_url", "()Ljava/lang/String;", "getHeader_text", "getSub_text", "getSurge_type", "Lcom/swiggy/gandalf/widgets/v2/SurgeWidget$BackgroundLottie;", "getLottie", "()Lcom/swiggy/gandalf/widgets/v2/SurgeWidget$BackgroundLottie;", "Lcom/swiggy/gandalf/widgets/v2/SurgeWidget$SurgeVariant;", "getVariant", "()Lcom/swiggy/gandalf/widgets/v2/SurgeWidget$SurgeVariant;", "SurgeVariant", "BackgroundLottie", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SurgeWidget extends Message {

    @NotNull
    public static final ProtoAdapter<SurgeWidget> ADAPTER = new un(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SurgeWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SurgeWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/surge_banner.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "headerText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String header_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String icon_url;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SurgeWidget$BackgroundLottie#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final BackgroundLottie lottie;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String sub_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "surgeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String surge_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SurgeWidget$SurgeVariant#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final SurgeVariant variant;

    public /* synthetic */ SurgeWidget(String str, String str2, String str3, String str4, BackgroundLottie backgroundLottie, SurgeVariant surgeVariant, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? null : backgroundLottie, (i2 & 32) != 0 ? SurgeVariant.SURGE_VARIANT_INVALID.INSTANCE : surgeVariant, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static SurgeWidget a(SurgeWidget surgeWidget, BackgroundLottie backgroundLottie, ByteString byteString) {
        String str = surgeWidget.icon_url;
        String str2 = surgeWidget.header_text;
        String str3 = surgeWidget.sub_text;
        String str4 = surgeWidget.surge_type;
        SurgeVariant surgeVariant = surgeWidget.variant;
        surgeWidget.getClass();
        return new SurgeWidget(str, str2, str3, str4, backgroundLottie, surgeVariant, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SurgeWidget)) {
            return false;
        }
        SurgeWidget surgeWidget = (SurgeWidget) obj;
        return Intrinsics.e(unknownFields(), surgeWidget.unknownFields()) && Intrinsics.e(this.icon_url, surgeWidget.icon_url) && Intrinsics.e(this.header_text, surgeWidget.header_text) && Intrinsics.e(this.sub_text, surgeWidget.sub_text) && Intrinsics.e(this.surge_type, surgeWidget.surge_type) && Intrinsics.e(this.lottie, surgeWidget.lottie) && Intrinsics.e(this.variant, surgeWidget.variant);
    }

    @NotNull
    public final String getHeader_text() {
        return this.header_text;
    }

    @NotNull
    public final String getIcon_url() {
        return this.icon_url;
    }

    public final BackgroundLottie getLottie() {
        return this.lottie;
    }

    @NotNull
    public final String getSub_text() {
        return this.sub_text;
    }

    @NotNull
    public final String getSurge_type() {
        return this.surge_type;
    }

    @NotNull
    public final SurgeVariant getVariant() {
        return this.variant;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.icon_url), 37, this.header_text), 37, this.sub_text), 37, this.surge_type);
        BackgroundLottie backgroundLottie = this.lottie;
        int iHashCode = this.variant.hashCode() + ((iB + (backgroundLottie != null ? backgroundLottie.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.v("icon_url=", Internal.sanitize(this.icon_url), arrayList);
        com.google.android.gms.internal.ads.a.v("header_text=", Internal.sanitize(this.header_text), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_text=", Internal.sanitize(this.sub_text), arrayList);
        com.google.android.gms.internal.ads.a.v("surge_type=", Internal.sanitize(this.surge_type), arrayList);
        BackgroundLottie backgroundLottie = this.lottie;
        if (backgroundLottie != null) {
            arrayList.add("lottie=" + backgroundLottie);
        }
        arrayList.add("variant=" + this.variant);
        return CollectionsKt.b0(arrayList, ", ", "SurgeWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SurgeWidget$SurgeVariant;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "SURGE_VARIANT_INVALID", "SURGE_VARIANT_DEFAULT", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/SurgeWidget$SurgeVariant$SURGE_VARIANT_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/SurgeWidget$SurgeVariant$SURGE_VARIANT_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/SurgeWidget$SurgeVariant$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class SurgeVariant implements WireEnum {

        @NotNull
        public static final ProtoAdapter<SurgeVariant> ADAPTER = new vn(kotlin.jvm.internal.q.a(SurgeVariant.class), Syntax.PROTO_3, SURGE_VARIANT_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26804a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SurgeWidget$SurgeVariant$SURGE_VARIANT_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/SurgeWidget$SurgeVariant;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class SURGE_VARIANT_DEFAULT extends SurgeVariant {

            @NotNull
            public static final SURGE_VARIANT_DEFAULT INSTANCE = new SURGE_VARIANT_DEFAULT();

            private SURGE_VARIANT_DEFAULT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof SURGE_VARIANT_DEFAULT);
            }

            public final int hashCode() {
                return 1730656606;
            }

            public final String toString() {
                return "SURGE_VARIANT_DEFAULT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SurgeWidget$SurgeVariant$SURGE_VARIANT_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/SurgeWidget$SurgeVariant;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class SURGE_VARIANT_INVALID extends SurgeVariant {

            @NotNull
            public static final SURGE_VARIANT_INVALID INSTANCE = new SURGE_VARIANT_INVALID();

            private SURGE_VARIANT_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof SURGE_VARIANT_INVALID);
            }

            public final int hashCode() {
                return 2145637652;
            }

            public final String toString() {
                return "SURGE_VARIANT_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SurgeWidget$SurgeVariant$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/SurgeWidget$SurgeVariant;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends SurgeVariant {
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

            @Override // com.swiggy.gandalf.widgets.v2.SurgeWidget.SurgeVariant, com.squareup.wire.WireEnum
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

        private SurgeVariant(int i2) {
            this.f26804a = i2;
        }

        @NotNull
        public static final SurgeVariant fromValue(int i2) {
            if (i2 != 0) {
                return i2 != 1 ? new Unrecognized(i2) : SURGE_VARIANT_DEFAULT.INSTANCE;
            }
            return SURGE_VARIANT_INVALID.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26804a() {
            return this.f26804a;
        }

        public /* synthetic */ SurgeVariant(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SurgeWidget$BackgroundLottie;", "Lcom/squareup/wire/Message;", "", "", "dark", "light", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getDark", "()Ljava/lang/String;", "getLight", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class BackgroundLottie extends Message {

        @NotNull
        public static final ProtoAdapter<BackgroundLottie> ADAPTER = new tn(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BackgroundLottie.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SurgeWidget.BackgroundLottie", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/surge_banner.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String dark;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String light;

        public /* synthetic */ BackgroundLottie(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static BackgroundLottie a(BackgroundLottie backgroundLottie, ByteString byteString) {
            String str = backgroundLottie.dark;
            String str2 = backgroundLottie.light;
            backgroundLottie.getClass();
            return new BackgroundLottie(str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BackgroundLottie)) {
                return false;
            }
            BackgroundLottie backgroundLottie = (BackgroundLottie) obj;
            return Intrinsics.e(unknownFields(), backgroundLottie.unknownFields()) && Intrinsics.e(this.dark, backgroundLottie.dark) && Intrinsics.e(this.light, backgroundLottie.light);
        }

        @NotNull
        public final String getDark() {
            return this.dark;
        }

        @NotNull
        public final String getLight() {
            return this.light;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.light.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.dark);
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
            com.google.android.gms.internal.ads.a.v("dark=", Internal.sanitize(this.dark), arrayList);
            com.google.android.gms.internal.ads.a.v("light=", Internal.sanitize(this.light), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "BackgroundLottie{", "}", null, 56);
        }

        public BackgroundLottie() {
            this(null, null, null, 7, null);
        }

        public BackgroundLottie(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.dark = str;
            this.light = str2;
        }
    }

    public SurgeWidget() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public SurgeWidget(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, BackgroundLottie backgroundLottie, @NotNull SurgeVariant surgeVariant, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.icon_url = str;
        this.header_text = str2;
        this.sub_text = str3;
        this.surge_type = str4;
        this.lottie = backgroundLottie;
        this.variant = surgeVariant;
    }
}
