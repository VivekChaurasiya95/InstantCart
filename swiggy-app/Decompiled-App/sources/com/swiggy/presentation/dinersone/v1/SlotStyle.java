package com.swiggy.presentation.dinersone.v1;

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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/SlotStyle;", "Lcom/squareup/wire/Message;", "", "", "border_color", "background_color", "text_color", "secondary_text_color", "subtext_color", "subtext_background_color", "radio_button_color", "", "background_color_opacity", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLokio/ByteString;)V", "Ljava/lang/String;", "getBorder_color", "()Ljava/lang/String;", "getBackground_color", "getText_color", "getSecondary_text_color", "getSubtext_color", "getSubtext_background_color", "getRadio_button_color", "F", "getBackground_color_opacity", "()F", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SlotStyle extends Message {

    @NotNull
    public static final ProtoAdapter<SlotStyle> ADAPTER = new l3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SlotStyle.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.SlotStyle", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "backgroundColorOpacity", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final float background_color_opacity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "borderColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String border_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "radioButtonColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String radio_button_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "secondaryTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String secondary_text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subtextBackgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String subtext_background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subtextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String subtext_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String text_color;

    public /* synthetic */ SlotStyle(String str, String str2, String str3, String str4, String str5, String str6, String str7, float f2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? "" : str7, (i2 & 128) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static SlotStyle a(SlotStyle slotStyle, ByteString byteString) {
        String str = slotStyle.border_color;
        String str2 = slotStyle.background_color;
        String str3 = slotStyle.text_color;
        String str4 = slotStyle.secondary_text_color;
        String str5 = slotStyle.subtext_color;
        String str6 = slotStyle.subtext_background_color;
        String str7 = slotStyle.radio_button_color;
        float f2 = slotStyle.background_color_opacity;
        slotStyle.getClass();
        return new SlotStyle(str, str2, str3, str4, str5, str6, str7, f2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SlotStyle)) {
            return false;
        }
        SlotStyle slotStyle = (SlotStyle) obj;
        return Intrinsics.e(unknownFields(), slotStyle.unknownFields()) && Intrinsics.e(this.border_color, slotStyle.border_color) && Intrinsics.e(this.background_color, slotStyle.background_color) && Intrinsics.e(this.text_color, slotStyle.text_color) && Intrinsics.e(this.secondary_text_color, slotStyle.secondary_text_color) && Intrinsics.e(this.subtext_color, slotStyle.subtext_color) && Intrinsics.e(this.subtext_background_color, slotStyle.subtext_background_color) && Intrinsics.e(this.radio_button_color, slotStyle.radio_button_color) && this.background_color_opacity == slotStyle.background_color_opacity;
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    public final float getBackground_color_opacity() {
        return this.background_color_opacity;
    }

    @NotNull
    public final String getBorder_color() {
        return this.border_color;
    }

    @NotNull
    public final String getRadio_button_color() {
        return this.radio_button_color;
    }

    @NotNull
    public final String getSecondary_text_color() {
        return this.secondary_text_color;
    }

    @NotNull
    public final String getSubtext_background_color() {
        return this.subtext_background_color;
    }

    @NotNull
    public final String getSubtext_color() {
        return this.subtext_color;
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
        int iHashCode = Float.hashCode(this.background_color_opacity) + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.border_color), 37, this.background_color), 37, this.text_color), 37, this.secondary_text_color), 37, this.subtext_color), 37, this.subtext_background_color), 37, this.radio_button_color);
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
        com.google.android.gms.internal.ads.a.v("border_color=", Internal.sanitize(this.border_color), arrayList);
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("secondary_text_color=", Internal.sanitize(this.secondary_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("subtext_color=", Internal.sanitize(this.subtext_color), arrayList);
        com.google.android.gms.internal.ads.a.v("subtext_background_color=", Internal.sanitize(this.subtext_background_color), arrayList);
        com.google.android.gms.internal.ads.a.v("radio_button_color=", Internal.sanitize(this.radio_button_color), arrayList);
        com.google.android.gms.internal.ads.a.p("background_color_opacity=", this.background_color_opacity, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "SlotStyle{", "}", null, 56);
    }

    public SlotStyle() {
        this(null, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 511, null);
    }

    public SlotStyle(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, float f2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.border_color = str;
        this.background_color = str2;
        this.text_color = str3;
        this.secondary_text_color = str4;
        this.subtext_color = str5;
        this.subtext_background_color = str6;
        this.radio_button_color = str7;
        this.background_color_opacity = f2;
    }
}
