package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.Label;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u001d\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/swiggy/im/v1/ToolBar;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/ToolBar$Sla;", "sla", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/ToolBar$Sla;Lokio/ByteString;)V", "Lcom/swiggy/im/v1/ToolBar$Sla;", "getSla", "()Lcom/swiggy/im/v1/ToolBar$Sla;", "Sla", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ToolBar extends Message {

    @NotNull
    public static final ProtoAdapter<ToolBar> ADAPTER = new r5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ToolBar.class), "type.googleapis.com/swiggy.im.v1.ToolBar", Syntax.PROTO_3, null, "swiggy/im/v1/tool_bar.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.im.v1.ToolBar$Sla#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Sla sla;

    public /* synthetic */ ToolBar(Sla sla, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : sla, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ToolBar)) {
            return false;
        }
        ToolBar toolBar = (ToolBar) obj;
        return Intrinsics.e(unknownFields(), toolBar.unknownFields()) && Intrinsics.e(this.sla, toolBar.sla);
    }

    public final Sla getSla() {
        return this.sla;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Sla sla = this.sla;
        int iHashCode2 = iHashCode + (sla != null ? sla.hashCode() : 0);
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
        Sla sla = this.sla;
        if (sla != null) {
            arrayList.add("sla=" + sla);
        }
        return CollectionsKt.b0(arrayList, ", ", "ToolBar{", "}", null, 56);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ToolBar() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public ToolBar(Sla sla, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.sla = sla;
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u0018\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR \u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0018\u0012\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001d\u0010\u001aR\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\r\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b\"\u0010!¨\u0006#"}, d2 = {"Lcom/swiggy/im/v1/ToolBar$Sla;", "Lcom/squareup/wire/Message;", "", "", "value_", "unit", "background_color", "text_color", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "value_font_style", "unit_font_style", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "value_font_name", "unit_font_name", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Label$FontName;Lcom/swiggy/gandalf/widgets/v2/Label$FontName;Lcom/swiggy/gandalf/widgets/v2/FontName;Lcom/swiggy/gandalf/widgets/v2/FontName;Lokio/ByteString;)V", "Ljava/lang/String;", "getValue_", "()Ljava/lang/String;", "getUnit", "getBackground_color", "getText_color", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "getValue_font_style", "()Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "getValue_font_style$annotations", "()V", "getUnit_font_style", "getUnit_font_style$annotations", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getValue_font_name", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "getUnit_font_name", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Sla extends Message {

        @NotNull
        public static final ProtoAdapter<Sla> ADAPTER = new s5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Sla.class), "type.googleapis.com/swiggy.im.v1.ToolBar.Sla", Syntax.PROTO_3, null, "swiggy/im/v1/tool_bar.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String background_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String text_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String unit;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "unitFontName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        @NotNull
        private final FontName unit_font_name;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Label$FontName#ADAPTER", jsonName = "unitFontStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final Label.FontName unit_font_style;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", declaredName = "value", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String value_;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "valueFontName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        @NotNull
        private final FontName value_font_name;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Label$FontName#ADAPTER", jsonName = "valueFontStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final Label.FontName value_font_style;

        public /* synthetic */ Sla(String str, String str2, String str3, String str4, Label.FontName fontName, Label.FontName fontName2, FontName fontName3, FontName fontName4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? Label.FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 32) != 0 ? Label.FontName.FONT_NAME_INVALID.INSTANCE : fontName2, (i2 & 64) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName3, (i2 & 128) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName4, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
        }

        public static Sla a(Sla sla, ByteString byteString) {
            String str = sla.value_;
            String str2 = sla.unit;
            String str3 = sla.background_color;
            String str4 = sla.text_color;
            Label.FontName fontName = sla.value_font_style;
            Label.FontName fontName2 = sla.unit_font_style;
            FontName fontName3 = sla.value_font_name;
            FontName fontName4 = sla.unit_font_name;
            sla.getClass();
            return new Sla(str, str2, str3, str4, fontName, fontName2, fontName3, fontName4, byteString);
        }

        @kotlin.d
        public static /* synthetic */ void getUnit_font_style$annotations() {
        }

        @kotlin.d
        public static /* synthetic */ void getValue_font_style$annotations() {
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Sla)) {
                return false;
            }
            Sla sla = (Sla) obj;
            return Intrinsics.e(unknownFields(), sla.unknownFields()) && Intrinsics.e(this.value_, sla.value_) && Intrinsics.e(this.unit, sla.unit) && Intrinsics.e(this.background_color, sla.background_color) && Intrinsics.e(this.text_color, sla.text_color) && Intrinsics.e(this.value_font_style, sla.value_font_style) && Intrinsics.e(this.unit_font_style, sla.unit_font_style) && Intrinsics.e(this.value_font_name, sla.value_font_name) && Intrinsics.e(this.unit_font_name, sla.unit_font_name);
        }

        @NotNull
        public final String getBackground_color() {
            return this.background_color;
        }

        @NotNull
        public final String getText_color() {
            return this.text_color;
        }

        @NotNull
        public final String getUnit() {
            return this.unit;
        }

        @NotNull
        public final FontName getUnit_font_name() {
            return this.unit_font_name;
        }

        @NotNull
        public final Label.FontName getUnit_font_style() {
            return this.unit_font_style;
        }

        @NotNull
        public final String getValue_() {
            return this.value_;
        }

        @NotNull
        public final FontName getValue_font_name() {
            return this.value_font_name;
        }

        @NotNull
        public final Label.FontName getValue_font_style() {
            return this.value_font_style;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.unit_font_name.hashCode() + com.swiggy.assure.v1.x0.a(this.value_font_name, (this.unit_font_style.hashCode() + ((this.value_font_style.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.value_), 37, this.unit), 37, this.background_color), 37, this.text_color)) * 37)) * 37, 37);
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
            com.google.android.gms.internal.ads.a.v("value_=", Internal.sanitize(this.value_), arrayList);
            com.google.android.gms.internal.ads.a.v("unit=", Internal.sanitize(this.unit), arrayList);
            com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
            com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
            arrayList.add("value_font_style=" + this.value_font_style);
            arrayList.add("unit_font_style=" + this.unit_font_style);
            com.google.android.gms.internal.ads.a.s("value_font_name=", this.value_font_name, arrayList);
            com.google.android.gms.internal.ads.a.s("unit_font_name=", this.unit_font_name, arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Sla{", "}", null, 56);
        }

        public Sla() {
            this(null, null, null, null, null, null, null, null, null, 511, null);
        }

        public Sla(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Label.FontName fontName, @NotNull Label.FontName fontName2, @NotNull FontName fontName3, @NotNull FontName fontName4, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.value_ = str;
            this.unit = str2;
            this.background_color = str3;
            this.text_color = str4;
            this.value_font_style = fontName;
            this.unit_font_style = fontName2;
            this.value_font_name = fontName3;
            this.unit_font_name = fontName4;
        }
    }
}
