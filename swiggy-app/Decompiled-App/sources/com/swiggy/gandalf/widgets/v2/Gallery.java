package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BU\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Gallery;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "restaurant_name", "", "Lcom/swiggy/gandalf/widgets/v2/MediaCard;", "media_cards", CollectionLinkProcessor.THEME, "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "corner_radius", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getDescription", "getRestaurant_name", "getTheme", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "getCorner_radius", "()Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "Ljava/util/List;", "getMedia_cards", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Gallery extends Message {

    @NotNull
    public static final ProtoAdapter<Gallery> ADAPTER = new p8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Gallery.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Gallery", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/media.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$CornerRadius#ADAPTER", jsonName = "cornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Layout.CornerRadius corner_radius;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String description;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaCard#ADAPTER", jsonName = "mediaCards", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<MediaCard> media_cards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = EntityTileTextContainer.RX_NAME, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String restaurant_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String theme;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    public Gallery(String str, String str2, String str3, List list, String str4, Layout.CornerRadius cornerRadius, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? EmptyList.f87280a : list, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? null : cornerRadius, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static Gallery a(Gallery gallery, List list, Layout.CornerRadius cornerRadius, ByteString byteString) {
        String str = gallery.title;
        String str2 = gallery.description;
        String str3 = gallery.restaurant_name;
        String str4 = gallery.theme;
        gallery.getClass();
        return new Gallery(str, str2, str3, list, str4, cornerRadius, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Gallery)) {
            return false;
        }
        Gallery gallery = (Gallery) obj;
        return Intrinsics.e(unknownFields(), gallery.unknownFields()) && Intrinsics.e(this.title, gallery.title) && Intrinsics.e(this.description, gallery.description) && Intrinsics.e(this.restaurant_name, gallery.restaurant_name) && Intrinsics.e(this.media_cards, gallery.media_cards) && Intrinsics.e(this.theme, gallery.theme) && Intrinsics.e(this.corner_radius, gallery.corner_radius);
    }

    public final Layout.CornerRadius getCorner_radius() {
        return this.corner_radius;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final List<MediaCard> getMedia_cards() {
        return this.media_cards;
    }

    @NotNull
    public final String getRestaurant_name() {
        return this.restaurant_name;
    }

    @NotNull
    public final String getTheme() {
        return this.theme;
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
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.description), 37, this.restaurant_name), 37, this.media_cards), 37, this.theme);
        Layout.CornerRadius cornerRadius = this.corner_radius;
        int iHashCode = iB + (cornerRadius != null ? cornerRadius.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        com.google.android.gms.internal.ads.a.v("restaurant_name=", Internal.sanitize(this.restaurant_name), arrayList);
        if (!this.media_cards.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("media_cards=", arrayList, this.media_cards);
        }
        com.google.android.gms.internal.ads.a.v("theme=", Internal.sanitize(this.theme), arrayList);
        Layout.CornerRadius cornerRadius = this.corner_radius;
        if (cornerRadius != null) {
            arrayList.add("corner_radius=" + cornerRadius);
        }
        return CollectionsKt.b0(arrayList, ", ", "Gallery{", "}", null, 56);
    }

    public Gallery() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public Gallery(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<MediaCard> list, @NotNull String str4, Layout.CornerRadius cornerRadius, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.description = str2;
        this.restaurant_name = str3;
        this.theme = str4;
        this.corner_radius = cornerRadius;
        this.media_cards = Internal.immutableCopyOf("media_cards", list);
    }
}
