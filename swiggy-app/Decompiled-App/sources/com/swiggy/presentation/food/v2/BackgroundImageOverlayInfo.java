package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/presentation/food/v2/BackgroundImageOverlayInfo;", "Lcom/squareup/wire/Message;", "", "", "add_overlay", "", "hex_colour", "", "translucent_percentage", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "gradient", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLjava/lang/String;FLcom/swiggy/gandalf/widgets/v2/LinearGradient;Lokio/ByteString;)V", "Z", "getAdd_overlay", "()Z", "Ljava/lang/String;", "getHex_colour", "()Ljava/lang/String;", "F", "getTranslucent_percentage", "()F", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getGradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BackgroundImageOverlayInfo extends Message {

    @NotNull
    public static final ProtoAdapter<BackgroundImageOverlayInfo> ADAPTER = new v(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BackgroundImageOverlayInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.BackgroundImageOverlayInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "addOverlay", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean add_overlay;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final LinearGradient gradient;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "hexColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String hex_colour;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "translucentPercentage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final float translucent_percentage;

    public /* synthetic */ BackgroundImageOverlayInfo(boolean z, String str, float f2, LinearGradient linearGradient, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 8) != 0 ? null : linearGradient, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static BackgroundImageOverlayInfo a(BackgroundImageOverlayInfo backgroundImageOverlayInfo, LinearGradient linearGradient, ByteString byteString) {
        boolean z = backgroundImageOverlayInfo.add_overlay;
        String str = backgroundImageOverlayInfo.hex_colour;
        float f2 = backgroundImageOverlayInfo.translucent_percentage;
        backgroundImageOverlayInfo.getClass();
        return new BackgroundImageOverlayInfo(z, str, f2, linearGradient, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BackgroundImageOverlayInfo)) {
            return false;
        }
        BackgroundImageOverlayInfo backgroundImageOverlayInfo = (BackgroundImageOverlayInfo) obj;
        return Intrinsics.e(unknownFields(), backgroundImageOverlayInfo.unknownFields()) && this.add_overlay == backgroundImageOverlayInfo.add_overlay && Intrinsics.e(this.hex_colour, backgroundImageOverlayInfo.hex_colour) && this.translucent_percentage == backgroundImageOverlayInfo.translucent_percentage && Intrinsics.e(this.gradient, backgroundImageOverlayInfo.gradient);
    }

    public final boolean getAdd_overlay() {
        return this.add_overlay;
    }

    public final LinearGradient getGradient() {
        return this.gradient;
    }

    @NotNull
    public final String getHex_colour() {
        return this.hex_colour;
    }

    public final float getTranslucent_percentage() {
        return this.translucent_percentage;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = androidx.appcompat.widget.a1.c(this.translucent_percentage, defpackage.w.b(defpackage.w.c(unknownFields().hashCode() * 37, 37, this.add_overlay), 37, this.hex_colour), 37);
        LinearGradient linearGradient = this.gradient;
        int iHashCode = iC + (linearGradient != null ? linearGradient.hashCode() : 0);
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
        com.appsflyer.internal.k.y("add_overlay=", arrayList, this.add_overlay);
        com.google.android.gms.internal.ads.a.v("hex_colour=", Internal.sanitize(this.hex_colour), arrayList);
        com.google.android.gms.internal.ads.a.p("translucent_percentage=", this.translucent_percentage, arrayList);
        LinearGradient linearGradient = this.gradient;
        if (linearGradient != null) {
            com.appsflyer.internal.k.w("gradient=", linearGradient, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "BackgroundImageOverlayInfo{", "}", null, 56);
    }

    public BackgroundImageOverlayInfo() {
        this(false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 31, null);
    }

    public BackgroundImageOverlayInfo(boolean z, @NotNull String str, float f2, LinearGradient linearGradient, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.add_overlay = z;
        this.hex_colour = str;
        this.translucent_percentage = f2;
        this.gradient = linearGradient;
    }
}
