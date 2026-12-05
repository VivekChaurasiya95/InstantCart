package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0089\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u001e\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u001f\u0010\u0017R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b\r\u0010!R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\"\u0010\u0017R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b#\u0010\u0017R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b$\u0010\u0017¨\u0006%"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "Lcom/squareup/wire/Message;", "", "", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "color", "lottie", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "linear_gradient", "rive", "background_color", "text_color", "", "is_full_screen", "scrolled_selected_pathway_color", "icon_color", "unselected_background_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getImage", "()Ljava/lang/String;", "getColor", "getLottie", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getLinear_gradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getRive", "getBackground_color", "getText_color", "Z", "()Z", "getScrolled_selected_pathway_color", "getIcon_color", "getUnselected_background_color", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BackgroundDetails extends Message {

    @NotNull
    public static final ProtoAdapter<BackgroundDetails> ADAPTER = new j0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BackgroundDetails.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.BackgroundDetails", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/background_details.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 5)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", oneofName = "background_info", schemaIndex = 1, tag = 2)
    private final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 9)
    @NotNull
    private final String icon_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", oneofName = "background_info", schemaIndex = 0, tag = 1)
    private final String image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isFullScreen", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 7)
    private final boolean is_full_screen;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "linearGradient", oneofName = "background_info", schemaIndex = 3, tag = 4)
    private final LinearGradient linear_gradient;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", oneofName = "background_info", schemaIndex = 2, tag = 3)
    private final String lottie;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", oneofName = "background_info", schemaIndex = 4, tag = 11)
    private final String rive;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "scrolledSelectedPathwayColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 8)
    @NotNull
    private final String scrolled_selected_pathway_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 6)
    @NotNull
    private final String text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedBackgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 10)
    @NotNull
    private final String unselected_background_color;

    public /* synthetic */ BackgroundDetails(String str, String str2, String str3, LinearGradient linearGradient, String str4, String str5, String str6, boolean z, String str7, String str8, String str9, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : linearGradient, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? "" : str6, (i2 & 128) != 0 ? false : z, (i2 & 256) != 0 ? "" : str7, (i2 & 512) != 0 ? "" : str8, (i2 & 1024) != 0 ? "" : str9, (i2 & Barcode.FORMAT_PDF417) != 0 ? ByteString.f88811d : byteString);
    }

    public static BackgroundDetails a(BackgroundDetails backgroundDetails, LinearGradient linearGradient, ByteString byteString) {
        String str = backgroundDetails.image;
        String str2 = backgroundDetails.color;
        String str3 = backgroundDetails.lottie;
        String str4 = backgroundDetails.rive;
        String str5 = backgroundDetails.background_color;
        String str6 = backgroundDetails.text_color;
        boolean z = backgroundDetails.is_full_screen;
        String str7 = backgroundDetails.scrolled_selected_pathway_color;
        String str8 = backgroundDetails.icon_color;
        String str9 = backgroundDetails.unselected_background_color;
        backgroundDetails.getClass();
        return new BackgroundDetails(str, str2, str3, linearGradient, str4, str5, str6, z, str7, str8, str9, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BackgroundDetails)) {
            return false;
        }
        BackgroundDetails backgroundDetails = (BackgroundDetails) obj;
        return Intrinsics.e(unknownFields(), backgroundDetails.unknownFields()) && Intrinsics.e(this.image, backgroundDetails.image) && Intrinsics.e(this.color, backgroundDetails.color) && Intrinsics.e(this.lottie, backgroundDetails.lottie) && Intrinsics.e(this.linear_gradient, backgroundDetails.linear_gradient) && Intrinsics.e(this.rive, backgroundDetails.rive) && Intrinsics.e(this.background_color, backgroundDetails.background_color) && Intrinsics.e(this.text_color, backgroundDetails.text_color) && this.is_full_screen == backgroundDetails.is_full_screen && Intrinsics.e(this.scrolled_selected_pathway_color, backgroundDetails.scrolled_selected_pathway_color) && Intrinsics.e(this.icon_color, backgroundDetails.icon_color) && Intrinsics.e(this.unselected_background_color, backgroundDetails.unselected_background_color);
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    public final String getColor() {
        return this.color;
    }

    @NotNull
    public final String getIcon_color() {
        return this.icon_color;
    }

    public final String getImage() {
        return this.image;
    }

    public final LinearGradient getLinear_gradient() {
        return this.linear_gradient;
    }

    public final String getLottie() {
        return this.lottie;
    }

    public final String getRive() {
        return this.rive;
    }

    @NotNull
    public final String getScrolled_selected_pathway_color() {
        return this.scrolled_selected_pathway_color;
    }

    @NotNull
    public final String getText_color() {
        return this.text_color;
    }

    @NotNull
    public final String getUnselected_background_color() {
        return this.unselected_background_color;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        String str = this.image;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        String str2 = this.color;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 37;
        String str3 = this.lottie;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 37;
        LinearGradient linearGradient = this.linear_gradient;
        int iHashCode5 = (iHashCode4 + (linearGradient != null ? linearGradient.hashCode() : 0)) * 37;
        String str4 = this.rive;
        int iHashCode6 = this.unselected_background_color.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.c(defpackage.w.b(defpackage.w.b((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 37, 37, this.background_color), 37, this.text_color), 37, this.is_full_screen), 37, this.scrolled_selected_pathway_color), 37, this.icon_color);
        this.hashCode = iHashCode6;
        return iHashCode6;
    }

    /* JADX INFO: renamed from: is_full_screen, reason: from getter */
    public final boolean getIs_full_screen() {
        return this.is_full_screen;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        String str = this.image;
        if (str != null) {
            com.google.android.gms.internal.ads.a.v("image=", Internal.sanitize(str), arrayList);
        }
        String str2 = this.color;
        if (str2 != null) {
            com.google.android.gms.internal.ads.a.v("color=", Internal.sanitize(str2), arrayList);
        }
        String str3 = this.lottie;
        if (str3 != null) {
            com.google.android.gms.internal.ads.a.v("lottie=", Internal.sanitize(str3), arrayList);
        }
        LinearGradient linearGradient = this.linear_gradient;
        if (linearGradient != null) {
            com.appsflyer.internal.k.w("linear_gradient=", linearGradient, arrayList);
        }
        String str4 = this.rive;
        if (str4 != null) {
            com.google.android.gms.internal.ads.a.v("rive=", Internal.sanitize(str4), arrayList);
        }
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        com.appsflyer.internal.k.y("is_full_screen=", arrayList, this.is_full_screen);
        com.google.android.gms.internal.ads.a.v("scrolled_selected_pathway_color=", Internal.sanitize(this.scrolled_selected_pathway_color), arrayList);
        com.google.android.gms.internal.ads.a.v("icon_color=", Internal.sanitize(this.icon_color), arrayList);
        com.google.android.gms.internal.ads.a.v("unselected_background_color=", Internal.sanitize(this.unselected_background_color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "BackgroundDetails{", "}", null, 56);
    }

    public BackgroundDetails() {
        this(null, null, null, null, null, null, null, false, null, null, null, null, 4095, null);
    }

    public BackgroundDetails(String str, String str2, String str3, LinearGradient linearGradient, String str4, @NotNull String str5, @NotNull String str6, boolean z, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.image = str;
        this.color = str2;
        this.lottie = str3;
        this.linear_gradient = linearGradient;
        this.rive = str4;
        this.background_color = str5;
        this.text_color = str6;
        this.is_full_screen = z;
        this.scrolled_selected_pathway_color = str7;
        this.icon_color = str8;
        this.unselected_background_color = str9;
        if (Internal.countNonNull(str, str2, str3, linearGradient, str4) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of image, color, lottie, linear_gradient, rive may be non-null");
        throw null;
    }
}
