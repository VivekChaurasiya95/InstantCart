package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.FontName;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u001b\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000e\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b \u0010\u001f¨\u0006!"}, d2 = {"Lcom/swiggy/im/v1/TabStyle;", "Lcom/squareup/wire/Message;", "", "", "selected_image", "unselected_image", "selected_bg_color", "unselected_bg_color", "selected_title_color", "unselected_title_color", "selected_border_color", "unselected_border_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "selected_title_font", "unselected_title_font", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;Lcom/swiggy/gandalf/widgets/v2/FontName;Lokio/ByteString;)V", "Ljava/lang/String;", "getSelected_image", "()Ljava/lang/String;", "getUnselected_image", "getSelected_bg_color", "getUnselected_bg_color", "getSelected_title_color", "getUnselected_title_color", "getSelected_border_color", "getUnselected_border_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getSelected_title_font", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "getUnselected_title_font", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TabStyle extends Message {

    @NotNull
    public static final ProtoAdapter<TabStyle> ADAPTER = new j5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TabStyle.class), "type.googleapis.com/swiggy.im.v1.TabStyle", Syntax.PROTO_3, null, "swiggy/im/v1/tab_style.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedBgColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String selected_bg_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedBorderColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String selected_border_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String selected_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedTitleColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String selected_title_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "selectedTitleFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final FontName selected_title_font;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedBgColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String unselected_bg_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedBorderColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String unselected_border_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String unselected_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedTitleColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String unselected_title_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "unselectedTitleFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final FontName unselected_title_font;

    public /* synthetic */ TabStyle(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, FontName fontName, FontName fontName2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? "" : str7, (i2 & 128) != 0 ? "" : str8, (i2 & 256) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 512) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName2, (i2 & 1024) != 0 ? ByteString.f88811d : byteString);
    }

    public static TabStyle a(TabStyle tabStyle, ByteString byteString) {
        String str = tabStyle.selected_image;
        String str2 = tabStyle.unselected_image;
        String str3 = tabStyle.selected_bg_color;
        String str4 = tabStyle.unselected_bg_color;
        String str5 = tabStyle.selected_title_color;
        String str6 = tabStyle.unselected_title_color;
        String str7 = tabStyle.selected_border_color;
        String str8 = tabStyle.unselected_border_color;
        FontName fontName = tabStyle.selected_title_font;
        FontName fontName2 = tabStyle.unselected_title_font;
        tabStyle.getClass();
        return new TabStyle(str, str2, str3, str4, str5, str6, str7, str8, fontName, fontName2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TabStyle)) {
            return false;
        }
        TabStyle tabStyle = (TabStyle) obj;
        return Intrinsics.e(unknownFields(), tabStyle.unknownFields()) && Intrinsics.e(this.selected_image, tabStyle.selected_image) && Intrinsics.e(this.unselected_image, tabStyle.unselected_image) && Intrinsics.e(this.selected_bg_color, tabStyle.selected_bg_color) && Intrinsics.e(this.unselected_bg_color, tabStyle.unselected_bg_color) && Intrinsics.e(this.selected_title_color, tabStyle.selected_title_color) && Intrinsics.e(this.unselected_title_color, tabStyle.unselected_title_color) && Intrinsics.e(this.selected_border_color, tabStyle.selected_border_color) && Intrinsics.e(this.unselected_border_color, tabStyle.unselected_border_color) && Intrinsics.e(this.selected_title_font, tabStyle.selected_title_font) && Intrinsics.e(this.unselected_title_font, tabStyle.unselected_title_font);
    }

    @NotNull
    public final String getSelected_bg_color() {
        return this.selected_bg_color;
    }

    @NotNull
    public final String getSelected_border_color() {
        return this.selected_border_color;
    }

    @NotNull
    public final String getSelected_image() {
        return this.selected_image;
    }

    @NotNull
    public final String getSelected_title_color() {
        return this.selected_title_color;
    }

    @NotNull
    public final FontName getSelected_title_font() {
        return this.selected_title_font;
    }

    @NotNull
    public final String getUnselected_bg_color() {
        return this.unselected_bg_color;
    }

    @NotNull
    public final String getUnselected_border_color() {
        return this.unselected_border_color;
    }

    @NotNull
    public final String getUnselected_image() {
        return this.unselected_image;
    }

    @NotNull
    public final String getUnselected_title_color() {
        return this.unselected_title_color;
    }

    @NotNull
    public final FontName getUnselected_title_font() {
        return this.unselected_title_font;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.unselected_title_font.hashCode() + com.swiggy.assure.v1.x0.a(this.selected_title_font, defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.selected_image), 37, this.unselected_image), 37, this.selected_bg_color), 37, this.unselected_bg_color), 37, this.selected_title_color), 37, this.unselected_title_color), 37, this.selected_border_color), 37, this.unselected_border_color), 37);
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
        com.google.android.gms.internal.ads.a.v("selected_image=", Internal.sanitize(this.selected_image), arrayList);
        com.google.android.gms.internal.ads.a.v("unselected_image=", Internal.sanitize(this.unselected_image), arrayList);
        com.google.android.gms.internal.ads.a.v("selected_bg_color=", Internal.sanitize(this.selected_bg_color), arrayList);
        com.google.android.gms.internal.ads.a.v("unselected_bg_color=", Internal.sanitize(this.unselected_bg_color), arrayList);
        com.google.android.gms.internal.ads.a.v("selected_title_color=", Internal.sanitize(this.selected_title_color), arrayList);
        com.google.android.gms.internal.ads.a.v("unselected_title_color=", Internal.sanitize(this.unselected_title_color), arrayList);
        com.google.android.gms.internal.ads.a.v("selected_border_color=", Internal.sanitize(this.selected_border_color), arrayList);
        com.google.android.gms.internal.ads.a.v("unselected_border_color=", Internal.sanitize(this.unselected_border_color), arrayList);
        com.google.android.gms.internal.ads.a.s("selected_title_font=", this.selected_title_font, arrayList);
        com.google.android.gms.internal.ads.a.s("unselected_title_font=", this.unselected_title_font, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "TabStyle{", "}", null, 56);
    }

    public TabStyle() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public TabStyle(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull FontName fontName, @NotNull FontName fontName2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.selected_image = str;
        this.unselected_image = str2;
        this.selected_bg_color = str3;
        this.unselected_bg_color = str4;
        this.selected_title_color = str5;
        this.unselected_title_color = str6;
        this.selected_border_color = str7;
        this.unselected_border_color = str8;
        this.selected_title_font = fontName;
        this.unselected_title_font = fontName2;
    }
}
