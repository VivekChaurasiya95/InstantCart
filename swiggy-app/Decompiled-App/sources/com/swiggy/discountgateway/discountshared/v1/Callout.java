package com.swiggy.discountgateway.discountshared.v1;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\u001a\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016R\u001a\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0014\u001a\u0004\b\u001c\u0010\u0016¨\u0006\u001d"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/Callout;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/discountgateway/discountshared/v1/Image;", "header_image", "", "header_text", "logo_image", "logo_text", "background_image", EntityTileTextContainer.TITLE, "sub_title", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/discountgateway/discountshared/v1/Image;Ljava/lang/String;Lcom/swiggy/discountgateway/discountshared/v1/Image;Ljava/lang/String;Lcom/swiggy/discountgateway/discountshared/v1/Image;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/discountgateway/discountshared/v1/Image;", "getHeader_image", "()Lcom/swiggy/discountgateway/discountshared/v1/Image;", "Ljava/lang/String;", "getHeader_text", "()Ljava/lang/String;", "getLogo_image", "getLogo_text", "getBackground_image", "getTitle", "getSub_title", "getDescription", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Callout extends Message {

    @NotNull
    public static final ProtoAdapter<Callout> ADAPTER = new b(FieldEncoding.LENGTH_DELIMITED, q.a(Callout.class), "type.googleapis.com/com.swiggy.discountgateway.discountshared.v1.Callout", Syntax.PROTO_3, null, "com/swiggy/discountgateway/discountshared/v1/presentation.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.discountgateway.discountshared.v1.Image#ADAPTER", jsonName = "backgroundImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Image background_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String description;

    @WireField(adapter = "com.swiggy.discountgateway.discountshared.v1.Image#ADAPTER", jsonName = "headerImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Image header_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "headerText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String header_text;

    @WireField(adapter = "com.swiggy.discountgateway.discountshared.v1.Image#ADAPTER", jsonName = "logoImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Image logo_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "logoText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String logo_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String sub_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String title;

    public /* synthetic */ Callout(Image image, String str, Image image2, String str2, Image image3, String str3, String str4, String str5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : image, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : image2, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? null : image3, (i2 & 32) != 0 ? "" : str3, (i2 & 64) != 0 ? "" : str4, (i2 & 128) != 0 ? "" : str5, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static Callout a(Callout callout, Image image, Image image2, Image image3, ByteString byteString) {
        String str = callout.header_text;
        String str2 = callout.logo_text;
        String str3 = callout.title;
        String str4 = callout.sub_title;
        String str5 = callout.description;
        callout.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        byteString.getClass();
        return new Callout(image, str, image2, str2, image3, str3, str4, str5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Callout)) {
            return false;
        }
        Callout callout = (Callout) obj;
        return Intrinsics.e(unknownFields(), callout.unknownFields()) && Intrinsics.e(this.header_image, callout.header_image) && Intrinsics.e(this.header_text, callout.header_text) && Intrinsics.e(this.logo_image, callout.logo_image) && Intrinsics.e(this.logo_text, callout.logo_text) && Intrinsics.e(this.background_image, callout.background_image) && Intrinsics.e(this.title, callout.title) && Intrinsics.e(this.sub_title, callout.sub_title) && Intrinsics.e(this.description, callout.description);
    }

    public final Image getBackground_image() {
        return this.background_image;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final Image getHeader_image() {
        return this.header_image;
    }

    @NotNull
    public final String getHeader_text() {
        return this.header_text;
    }

    public final Image getLogo_image() {
        return this.logo_image;
    }

    @NotNull
    public final String getLogo_text() {
        return this.logo_text;
    }

    @NotNull
    public final String getSub_title() {
        return this.sub_title;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Image image = this.header_image;
        int iB = w.b((iHashCode + (image != null ? image.hashCode() : 0)) * 37, 37, this.header_text);
        Image image2 = this.logo_image;
        int iB2 = w.b((iB + (image2 != null ? image2.hashCode() : 0)) * 37, 37, this.logo_text);
        Image image3 = this.background_image;
        int iHashCode2 = this.description.hashCode() + w.b(w.b((iB2 + (image3 != null ? image3.hashCode() : 0)) * 37, 37, this.title), 37, this.sub_title);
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
        Image image = this.header_image;
        if (image != null) {
            arrayList.add("header_image=" + image);
        }
        com.google.android.gms.internal.ads.a.v("header_text=", Internal.sanitize(this.header_text), arrayList);
        Image image2 = this.logo_image;
        if (image2 != null) {
            arrayList.add("logo_image=" + image2);
        }
        com.google.android.gms.internal.ads.a.v("logo_text=", Internal.sanitize(this.logo_text), arrayList);
        Image image3 = this.background_image;
        if (image3 != null) {
            arrayList.add("background_image=" + image3);
        }
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_title=", Internal.sanitize(this.sub_title), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Callout{", "}", null, 56);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Callout(Image image, @NotNull String str, Image image2, @NotNull String str2, Image image3, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        byteString.getClass();
        this.header_image = image;
        this.header_text = str;
        this.logo_image = image2;
        this.logo_text = str2;
        this.background_image = image3;
        this.title = str3;
        this.sub_title = str4;
        this.description = str5;
    }

    public Callout() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }
}
