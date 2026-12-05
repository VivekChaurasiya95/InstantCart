package com.swiggy.presentation.food.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u008b\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b&\u0010\u001aR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b-\u0010\u001aR\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b.\u0010\u001a¨\u0006/"}, d2 = {"Lcom/swiggy/presentation/food/v2/ContentBanner;", "Lcom/squareup/wire/Message;", "", "", "id", "type", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", EntityTileTextContainer.TITLE, "secondary_info", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/Media;", "media", "background_color", "Lcom/swiggy/gandalf/widgets/v2/Icon;", "brand_logo", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "entity_id", "brand_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Media;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Icon;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getType", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getSecondary_info", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/Media;", "getMedia", "()Lcom/swiggy/gandalf/widgets/v2/Media;", "getBackground_color", "Lcom/swiggy/gandalf/widgets/v2/Icon;", "getBrand_logo", "()Lcom/swiggy/gandalf/widgets/v2/Icon;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getEntity_id", "getBrand_id", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ContentBanner extends Message {

    @NotNull
    public static final ProtoAdapter<ContentBanner> ADAPTER = new m1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ContentBanner.class), "type.googleapis.com/swiggy.presentation.food.v2.ContentBanner", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dineout.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "brandId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String brand_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Icon#ADAPTER", jsonName = "brandLogo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final com.swiggy.gandalf.widgets.v2.Icon brand_logo;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String entity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Media#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Media media;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "secondaryInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final TextInfo secondary_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final TextInfo title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String type;

    public /* synthetic */ ContentBanner(String str, String str2, TextInfo textInfo, TextInfo textInfo2, Cta cta, Media media, String str3, com.swiggy.gandalf.widgets.v2.Icon icon, Analytics analytics, String str4, String str5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : textInfo, (i2 & 8) != 0 ? null : textInfo2, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? null : media, (i2 & 64) != 0 ? "" : str3, (i2 & 128) != 0 ? null : icon, (i2 & 256) == 0 ? analytics : null, (i2 & 512) != 0 ? "" : str4, (i2 & 1024) == 0 ? str5 : "", (i2 & Barcode.FORMAT_PDF417) != 0 ? ByteString.f88811d : byteString);
    }

    public static ContentBanner a(ContentBanner contentBanner, TextInfo textInfo, TextInfo textInfo2, Cta cta, Media media, com.swiggy.gandalf.widgets.v2.Icon icon, Analytics analytics, ByteString byteString) {
        String str = contentBanner.id;
        String str2 = contentBanner.type;
        String str3 = contentBanner.background_color;
        String str4 = contentBanner.entity_id;
        String str5 = contentBanner.brand_id;
        contentBanner.getClass();
        return new ContentBanner(str, str2, textInfo, textInfo2, cta, media, str3, icon, analytics, str4, str5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContentBanner)) {
            return false;
        }
        ContentBanner contentBanner = (ContentBanner) obj;
        return Intrinsics.e(unknownFields(), contentBanner.unknownFields()) && Intrinsics.e(this.id, contentBanner.id) && Intrinsics.e(this.type, contentBanner.type) && Intrinsics.e(this.title, contentBanner.title) && Intrinsics.e(this.secondary_info, contentBanner.secondary_info) && Intrinsics.e(this.cta, contentBanner.cta) && Intrinsics.e(this.media, contentBanner.media) && Intrinsics.e(this.background_color, contentBanner.background_color) && Intrinsics.e(this.brand_logo, contentBanner.brand_logo) && Intrinsics.e(this.analytics, contentBanner.analytics) && Intrinsics.e(this.entity_id, contentBanner.entity_id) && Intrinsics.e(this.brand_id, contentBanner.brand_id);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    @NotNull
    public final String getBrand_id() {
        return this.brand_id;
    }

    public final com.swiggy.gandalf.widgets.v2.Icon getBrand_logo() {
        return this.brand_logo;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final String getEntity_id() {
        return this.entity_id;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final Media getMedia() {
        return this.media;
    }

    public final TextInfo getSecondary_info() {
        return this.secondary_info;
    }

    public final TextInfo getTitle() {
        return this.title;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.type);
        TextInfo textInfo = this.title;
        int iHashCode = (iB + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        TextInfo textInfo2 = this.secondary_info;
        int iHashCode2 = (iHashCode + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode3 = (iHashCode2 + (cta != null ? cta.hashCode() : 0)) * 37;
        Media media = this.media;
        int iB2 = defpackage.w.b((iHashCode3 + (media != null ? media.hashCode() : 0)) * 37, 37, this.background_color);
        com.swiggy.gandalf.widgets.v2.Icon icon = this.brand_logo;
        int iHashCode4 = (iB2 + (icon != null ? icon.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode5 = this.brand_id.hashCode() + defpackage.w.b((iHashCode4 + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.entity_id);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        TextInfo textInfo = this.title;
        if (textInfo != null) {
            com.swiggy.gandalf.widgets.v2.h.z("title=", textInfo, arrayList);
        }
        TextInfo textInfo2 = this.secondary_info;
        if (textInfo2 != null) {
            com.swiggy.gandalf.widgets.v2.h.z("secondary_info=", textInfo2, arrayList);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        Media media = this.media;
        if (media != null) {
            arrayList.add("media=" + media);
        }
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        com.swiggy.gandalf.widgets.v2.Icon icon = this.brand_logo;
        if (icon != null) {
            arrayList.add("brand_logo=" + icon);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("entity_id=", Internal.sanitize(this.entity_id), arrayList);
        com.google.android.gms.internal.ads.a.v("brand_id=", Internal.sanitize(this.brand_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ContentBanner{", "}", null, 56);
    }

    public ContentBanner() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public ContentBanner(@NotNull String str, @NotNull String str2, TextInfo textInfo, TextInfo textInfo2, Cta cta, Media media, @NotNull String str3, com.swiggy.gandalf.widgets.v2.Icon icon, Analytics analytics, @NotNull String str4, @NotNull String str5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.type = str2;
        this.title = textInfo;
        this.secondary_info = textInfo2;
        this.cta = cta;
        this.media = media;
        this.background_color = str3;
        this.brand_logo = icon;
        this.analytics = analytics;
        this.entity_id = str4;
        this.brand_id = str5;
    }
}
