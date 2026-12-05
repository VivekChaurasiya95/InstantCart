package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bw\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b \u0010\u001fR\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b!\u0010\u001cR\u001a\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\"\u0010\u001cR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b&\u0010\u0017¨\u0006'"}, d2 = {"Lcom/swiggy/presentation/food/v2/ExpectationNotifierPopup;", "Lcom/squareup/wire/Message;", "", "", "popup_type", "id", "image_url", "", "max_count", "", "aspect_ratio", "width_ratio", "horizontal_margin", "vertical_margin", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "bg_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IFFIILcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getPopup_type", "()Ljava/lang/String;", "getId", "getImage_url", "I", "getMax_count", "()I", "F", "getAspect_ratio", "()F", "getWidth_ratio", "getHorizontal_margin", "getVertical_margin", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getBg_color", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ExpectationNotifierPopup extends Message {

    @NotNull
    public static final ProtoAdapter<ExpectationNotifierPopup> ADAPTER = new b4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ExpectationNotifierPopup.class), "type.googleapis.com/swiggy.presentation.food.v2.ExpectationNotifierPopup", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "aspectRatio", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final float aspect_ratio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bgColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String bg_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "horizontalMargin", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final int horizontal_margin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String image_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int max_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "popupType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String popup_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "verticalMargin", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final int vertical_margin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "widthRatio", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final float width_ratio;

    public /* synthetic */ ExpectationNotifierPopup(String str, String str2, String str3, int i2, float f2, float f3, int i3, int i4, Cta cta, String str4, ByteString byteString, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "" : str, (i5 & 2) != 0 ? "" : str2, (i5 & 4) != 0 ? "" : str3, (i5 & 8) != 0 ? 0 : i2, (i5 & 16) != 0 ? 0.0f : f2, (i5 & 32) == 0 ? f3 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (i5 & 64) != 0 ? 0 : i3, (i5 & 128) == 0 ? i4 : 0, (i5 & 256) != 0 ? null : cta, (i5 & 512) == 0 ? str4 : "", (i5 & 1024) != 0 ? ByteString.f88811d : byteString);
    }

    public static ExpectationNotifierPopup a(ExpectationNotifierPopup expectationNotifierPopup, Cta cta, ByteString byteString) {
        String str = expectationNotifierPopup.popup_type;
        String str2 = expectationNotifierPopup.id;
        String str3 = expectationNotifierPopup.image_url;
        int i2 = expectationNotifierPopup.max_count;
        float f2 = expectationNotifierPopup.aspect_ratio;
        float f3 = expectationNotifierPopup.width_ratio;
        int i3 = expectationNotifierPopup.horizontal_margin;
        int i4 = expectationNotifierPopup.vertical_margin;
        String str4 = expectationNotifierPopup.bg_color;
        expectationNotifierPopup.getClass();
        return new ExpectationNotifierPopup(str, str2, str3, i2, f2, f3, i3, i4, cta, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ExpectationNotifierPopup)) {
            return false;
        }
        ExpectationNotifierPopup expectationNotifierPopup = (ExpectationNotifierPopup) obj;
        return Intrinsics.e(unknownFields(), expectationNotifierPopup.unknownFields()) && Intrinsics.e(this.popup_type, expectationNotifierPopup.popup_type) && Intrinsics.e(this.id, expectationNotifierPopup.id) && Intrinsics.e(this.image_url, expectationNotifierPopup.image_url) && this.max_count == expectationNotifierPopup.max_count && this.aspect_ratio == expectationNotifierPopup.aspect_ratio && this.width_ratio == expectationNotifierPopup.width_ratio && this.horizontal_margin == expectationNotifierPopup.horizontal_margin && this.vertical_margin == expectationNotifierPopup.vertical_margin && Intrinsics.e(this.cta, expectationNotifierPopup.cta) && Intrinsics.e(this.bg_color, expectationNotifierPopup.bg_color);
    }

    public final float getAspect_ratio() {
        return this.aspect_ratio;
    }

    @NotNull
    public final String getBg_color() {
        return this.bg_color;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final int getHorizontal_margin() {
        return this.horizontal_margin;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImage_url() {
        return this.image_url;
    }

    public final int getMax_count() {
        return this.max_count;
    }

    @NotNull
    public final String getPopup_type() {
        return this.popup_type;
    }

    public final int getVertical_margin() {
        return this.vertical_margin;
    }

    public final float getWidth_ratio() {
        return this.width_ratio;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.vertical_margin, androidx.camera.camera2.internal.l.b(this.horizontal_margin, androidx.appcompat.widget.a1.c(this.width_ratio, androidx.appcompat.widget.a1.c(this.aspect_ratio, androidx.camera.camera2.internal.l.b(this.max_count, defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.popup_type), 37, this.id), 37, this.image_url), 37), 37), 37), 37), 37);
        Cta cta = this.cta;
        int iHashCode = this.bg_color.hashCode() + ((iB + (cta != null ? cta.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.v("popup_type=", Internal.sanitize(this.popup_type), arrayList);
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("image_url=", Internal.sanitize(this.image_url), arrayList);
        com.appsflyer.internal.k.q(this.max_count, "max_count=", arrayList);
        com.google.android.gms.internal.ads.a.p("aspect_ratio=", this.aspect_ratio, arrayList);
        com.google.android.gms.internal.ads.a.p("width_ratio=", this.width_ratio, arrayList);
        com.appsflyer.internal.k.q(this.horizontal_margin, "horizontal_margin=", arrayList);
        com.appsflyer.internal.k.q(this.vertical_margin, "vertical_margin=", arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("bg_color=", Internal.sanitize(this.bg_color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ExpectationNotifierPopup{", "}", null, 56);
    }

    public ExpectationNotifierPopup() {
        this(null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, null, null, 2047, null);
    }

    public ExpectationNotifierPopup(@NotNull String str, @NotNull String str2, @NotNull String str3, int i2, float f2, float f3, int i3, int i4, Cta cta, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.popup_type = str;
        this.id = str2;
        this.image_url = str3;
        this.max_count = i2;
        this.aspect_ratio = f2;
        this.width_ratio = f3;
        this.horizontal_margin = i3;
        this.vertical_margin = i4;
        this.cta = cta;
        this.bg_color = str4;
    }
}
