package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.platform.shared.marketplace.v1.BusinessLine;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b.\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0005HIJKLBÅ\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\r\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0016\u0012\b\b\u0002\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b,\u0010+R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b-\u0010+R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b/\u00100R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00101\u001a\u0004\b2\u00103R\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00104\u001a\u0004\b5\u00106R\u001a\u0010\u0017\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00107\u001a\u0004\b8\u00109R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010:\u001a\u0004\b;\u0010<R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010=\u001a\u0004\b>\u0010?R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010\u001e\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u00107\u001a\u0004\bC\u00109R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010D\u001a\u0004\bE\u0010FR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010D\u001a\u0004\bG\u0010F¨\u0006M"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Bytes;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Bytes$BytesDisplayType;", "display_type", "Lcom/swiggy/gandalf/widgets/v2/Bytes$LogoCtx;", "logo", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", EntityTileTextContainer.TITLE, "subtitle", "subheading", "Lcom/swiggy/gandalf/widgets/v2/Rating;", "ratings_info", "", "Lcom/swiggy/gandalf/widgets/v2/Media;", "media_files", "Lcom/swiggy/gandalf/widgets/v2/Bytes$Offer;", "offers", "Lcom/swiggy/gandalf/widgets/v2/Bytes$FavouriteEntity;", "favourite", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "business_line", "", "entity_id", "Lcom/swiggy/gandalf/widgets/v2/Bytes$ShareEntity;", FirebaseAnalytics.Event.SHARE, "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "thumbnail", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Bytes$BytesDisplayType;Lcom/swiggy/gandalf/widgets/v2/Bytes$LogoCtx;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/Rating;Ljava/util/List;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Bytes$FavouriteEntity;Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Bytes$ShareEntity;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Bytes$BytesDisplayType;", "getDisplay_type", "()Lcom/swiggy/gandalf/widgets/v2/Bytes$BytesDisplayType;", "Lcom/swiggy/gandalf/widgets/v2/Bytes$LogoCtx;", "getLogo", "()Lcom/swiggy/gandalf/widgets/v2/Bytes$LogoCtx;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getSubtitle", "getSubheading", "Lcom/swiggy/gandalf/widgets/v2/Rating;", "getRatings_info", "()Lcom/swiggy/gandalf/widgets/v2/Rating;", "Lcom/swiggy/gandalf/widgets/v2/Bytes$FavouriteEntity;", "getFavourite", "()Lcom/swiggy/gandalf/widgets/v2/Bytes$FavouriteEntity;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "getBusiness_line", "()Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "Ljava/lang/String;", "getEntity_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Bytes$ShareEntity;", "getShare", "()Lcom/swiggy/gandalf/widgets/v2/Bytes$ShareEntity;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getThumbnail", "Ljava/util/List;", "getMedia_files", "()Ljava/util/List;", "getOffers", "BytesDisplayType", "Offer", "ShareEntity", "FavouriteEntity", "LogoCtx", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Bytes extends Message {

    @NotNull
    public static final ProtoAdapter<Bytes> ADAPTER = new c2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Bytes.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Bytes", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/bytes.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.platform.shared.marketplace.v1.BusinessLine#ADAPTER", jsonName = "businessLine", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final BusinessLine business_line;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Bytes$BytesDisplayType#ADAPTER", jsonName = "displayType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final BytesDisplayType display_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String entity_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Bytes$FavouriteEntity#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final FavouriteEntity favourite;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Bytes$LogoCtx#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final LogoCtx logo;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Media#ADAPTER", jsonName = "mediaFiles", label = WireField.Label.REPEATED, schemaIndex = 6, tag = 7)
    @NotNull
    private final List<Media> media_files;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Bytes$Offer#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 7, tag = 8)
    @NotNull
    private final List<Offer> offers;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Rating#ADAPTER", jsonName = "ratingsInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Rating ratings_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Bytes$ShareEntity#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final ShareEntity share;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final TextInfo subheading;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final TextInfo subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final String thumbnail;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final TextInfo title;

    public Bytes(BytesDisplayType bytesDisplayType, LogoCtx logoCtx, TextInfo textInfo, TextInfo textInfo2, TextInfo textInfo3, Rating rating, List list, List list2, FavouriteEntity favouriteEntity, BusinessLine businessLine, String str, ShareEntity shareEntity, Cta cta, Analytics analytics, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? BytesDisplayType.BYTES_DISPLAY_TYPE_INVALID.INSTANCE : bytesDisplayType, (i2 & 2) != 0 ? null : logoCtx, (i2 & 4) != 0 ? null : textInfo, (i2 & 8) != 0 ? null : textInfo2, (i2 & 16) != 0 ? null : textInfo3, (i2 & 32) != 0 ? null : rating, (i2 & 64) != 0 ? EmptyList.f87280a : list, (i2 & 128) != 0 ? EmptyList.f87280a : list2, (i2 & 256) != 0 ? null : favouriteEntity, (i2 & 512) != 0 ? BusinessLine.BUSINESS_LINE_INVALID.INSTANCE : businessLine, (i2 & 1024) != 0 ? "" : str, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : shareEntity, (i2 & 4096) != 0 ? null : cta, (i2 & 8192) != 0 ? null : analytics, (i2 & 16384) == 0 ? str2 : "", (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? ByteString.f88811d : byteString);
    }

    public static Bytes a(Bytes bytes, LogoCtx logoCtx, TextInfo textInfo, TextInfo textInfo2, TextInfo textInfo3, Rating rating, List list, List list2, FavouriteEntity favouriteEntity, ShareEntity shareEntity, Cta cta, Analytics analytics, ByteString byteString) {
        BytesDisplayType bytesDisplayType = bytes.display_type;
        BusinessLine businessLine = bytes.business_line;
        String str = bytes.entity_id;
        String str2 = bytes.thumbnail;
        bytes.getClass();
        return new Bytes(bytesDisplayType, logoCtx, textInfo, textInfo2, textInfo3, rating, list, list2, favouriteEntity, businessLine, str, shareEntity, cta, analytics, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Bytes)) {
            return false;
        }
        Bytes bytes = (Bytes) obj;
        return Intrinsics.e(unknownFields(), bytes.unknownFields()) && Intrinsics.e(this.display_type, bytes.display_type) && Intrinsics.e(this.logo, bytes.logo) && Intrinsics.e(this.title, bytes.title) && Intrinsics.e(this.subtitle, bytes.subtitle) && Intrinsics.e(this.subheading, bytes.subheading) && Intrinsics.e(this.ratings_info, bytes.ratings_info) && Intrinsics.e(this.media_files, bytes.media_files) && Intrinsics.e(this.offers, bytes.offers) && Intrinsics.e(this.favourite, bytes.favourite) && Intrinsics.e(this.business_line, bytes.business_line) && Intrinsics.e(this.entity_id, bytes.entity_id) && Intrinsics.e(this.share, bytes.share) && Intrinsics.e(this.cta, bytes.cta) && Intrinsics.e(this.analytics, bytes.analytics) && Intrinsics.e(this.thumbnail, bytes.thumbnail);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final BusinessLine getBusiness_line() {
        return this.business_line;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final BytesDisplayType getDisplay_type() {
        return this.display_type;
    }

    @NotNull
    public final String getEntity_id() {
        return this.entity_id;
    }

    public final FavouriteEntity getFavourite() {
        return this.favourite;
    }

    public final LogoCtx getLogo() {
        return this.logo;
    }

    @NotNull
    public final List<Media> getMedia_files() {
        return this.media_files;
    }

    @NotNull
    public final List<Offer> getOffers() {
        return this.offers;
    }

    public final Rating getRatings_info() {
        return this.ratings_info;
    }

    public final ShareEntity getShare() {
        return this.share;
    }

    public final TextInfo getSubheading() {
        return this.subheading;
    }

    public final TextInfo getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final TextInfo getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.display_type.hashCode() + (unknownFields().hashCode() * 37)) * 37;
        LogoCtx logoCtx = this.logo;
        int iHashCode2 = (iHashCode + (logoCtx != null ? logoCtx.hashCode() : 0)) * 37;
        TextInfo textInfo = this.title;
        int iHashCode3 = (iHashCode2 + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        TextInfo textInfo2 = this.subtitle;
        int iHashCode4 = (iHashCode3 + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37;
        TextInfo textInfo3 = this.subheading;
        int iHashCode5 = (iHashCode4 + (textInfo3 != null ? textInfo3.hashCode() : 0)) * 37;
        Rating rating = this.ratings_info;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iHashCode5 + (rating != null ? rating.hashCode() : 0)) * 37, 37, this.media_files), 37, this.offers);
        FavouriteEntity favouriteEntity = this.favourite;
        int iB = defpackage.w.b((this.business_line.hashCode() + ((iD + (favouriteEntity != null ? favouriteEntity.hashCode() : 0)) * 37)) * 37, 37, this.entity_id);
        ShareEntity shareEntity = this.share;
        int iHashCode6 = (iB + (shareEntity != null ? shareEntity.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode7 = (iHashCode6 + (cta != null ? cta.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode8 = this.thumbnail.hashCode() + ((iHashCode7 + (analytics != null ? analytics.hashCode() : 0)) * 37);
        this.hashCode = iHashCode8;
        return iHashCode8;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("display_type=" + this.display_type);
        LogoCtx logoCtx = this.logo;
        if (logoCtx != null) {
            arrayList.add("logo=" + logoCtx);
        }
        TextInfo textInfo = this.title;
        if (textInfo != null) {
            h.z("title=", textInfo, arrayList);
        }
        TextInfo textInfo2 = this.subtitle;
        if (textInfo2 != null) {
            h.z("subtitle=", textInfo2, arrayList);
        }
        TextInfo textInfo3 = this.subheading;
        if (textInfo3 != null) {
            h.z("subheading=", textInfo3, arrayList);
        }
        Rating rating = this.ratings_info;
        if (rating != null) {
            arrayList.add("ratings_info=" + rating);
        }
        if (!this.media_files.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("media_files=", arrayList, this.media_files);
        }
        if (!this.offers.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("offers=", arrayList, this.offers);
        }
        FavouriteEntity favouriteEntity = this.favourite;
        if (favouriteEntity != null) {
            arrayList.add("favourite=" + favouriteEntity);
        }
        arrayList.add("business_line=" + this.business_line);
        com.google.android.gms.internal.ads.a.v("entity_id=", Internal.sanitize(this.entity_id), arrayList);
        ShareEntity shareEntity = this.share;
        if (shareEntity != null) {
            arrayList.add("share=" + shareEntity);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("thumbnail=", Internal.sanitize(this.thumbnail), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Bytes{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Bytes$BytesDisplayType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "BYTES_DISPLAY_TYPE_INVALID", "BYTES_DISPLAY_TYPE_REELS", "BYTES_DISPLAY_TYPE_STORIES", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/Bytes$BytesDisplayType$BYTES_DISPLAY_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Bytes$BytesDisplayType$BYTES_DISPLAY_TYPE_REELS;", "Lcom/swiggy/gandalf/widgets/v2/Bytes$BytesDisplayType$BYTES_DISPLAY_TYPE_STORIES;", "Lcom/swiggy/gandalf/widgets/v2/Bytes$BytesDisplayType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class BytesDisplayType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<BytesDisplayType> ADAPTER = new b2(kotlin.jvm.internal.q.a(BytesDisplayType.class), Syntax.PROTO_3, BYTES_DISPLAY_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26693a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Bytes$BytesDisplayType$BYTES_DISPLAY_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Bytes$BytesDisplayType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BYTES_DISPLAY_TYPE_INVALID extends BytesDisplayType {

            @NotNull
            public static final BYTES_DISPLAY_TYPE_INVALID INSTANCE = new BYTES_DISPLAY_TYPE_INVALID();

            private BYTES_DISPLAY_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BYTES_DISPLAY_TYPE_INVALID);
            }

            public final int hashCode() {
                return 166236954;
            }

            public final String toString() {
                return "BYTES_DISPLAY_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Bytes$BytesDisplayType$BYTES_DISPLAY_TYPE_REELS;", "Lcom/swiggy/gandalf/widgets/v2/Bytes$BytesDisplayType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BYTES_DISPLAY_TYPE_REELS extends BytesDisplayType {

            @NotNull
            public static final BYTES_DISPLAY_TYPE_REELS INSTANCE = new BYTES_DISPLAY_TYPE_REELS();

            private BYTES_DISPLAY_TYPE_REELS() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BYTES_DISPLAY_TYPE_REELS);
            }

            public final int hashCode() {
                return -760513668;
            }

            public final String toString() {
                return "BYTES_DISPLAY_TYPE_REELS";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Bytes$BytesDisplayType$BYTES_DISPLAY_TYPE_STORIES;", "Lcom/swiggy/gandalf/widgets/v2/Bytes$BytesDisplayType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BYTES_DISPLAY_TYPE_STORIES extends BytesDisplayType {

            @NotNull
            public static final BYTES_DISPLAY_TYPE_STORIES INSTANCE = new BYTES_DISPLAY_TYPE_STORIES();

            private BYTES_DISPLAY_TYPE_STORIES() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BYTES_DISPLAY_TYPE_STORIES);
            }

            public final int hashCode() {
                return 617152886;
            }

            public final String toString() {
                return "BYTES_DISPLAY_TYPE_STORIES";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Bytes$BytesDisplayType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/Bytes$BytesDisplayType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends BytesDisplayType {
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

            @Override // com.swiggy.gandalf.widgets.v2.Bytes.BytesDisplayType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26693a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private BytesDisplayType(int i2) {
            this.f26693a = i2;
        }

        @NotNull
        public static final BytesDisplayType fromValue(int i2) {
            if (i2 == 0) {
                return BYTES_DISPLAY_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : BYTES_DISPLAY_TYPE_STORIES.INSTANCE;
            }
            return BYTES_DISPLAY_TYPE_REELS.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26693a() {
            return this.f26693a;
        }

        public /* synthetic */ BytesDisplayType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\u0004\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Bytes$FavouriteEntity;", "Lcom/squareup/wire/Message;", "", "", "is_favourite", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLokio/ByteString;)V", "Z", "()Z", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class FavouriteEntity extends Message {

        @NotNull
        public static final ProtoAdapter<FavouriteEntity> ADAPTER = new d2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FavouriteEntity.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Bytes.FavouriteEntity", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/bytes.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isFavourite", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final boolean is_favourite;

        public /* synthetic */ FavouriteEntity(boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public static FavouriteEntity a(FavouriteEntity favouriteEntity, ByteString byteString) {
            boolean z = favouriteEntity.is_favourite;
            favouriteEntity.getClass();
            return new FavouriteEntity(z, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FavouriteEntity)) {
                return false;
            }
            FavouriteEntity favouriteEntity = (FavouriteEntity) obj;
            return Intrinsics.e(unknownFields(), favouriteEntity.unknownFields()) && this.is_favourite == favouriteEntity.is_favourite;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Boolean.hashCode(this.is_favourite) + (unknownFields().hashCode() * 37);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        /* JADX INFO: renamed from: is_favourite, reason: from getter */
        public final boolean getIs_favourite() {
            return this.is_favourite;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.appsflyer.internal.k.y("is_favourite=", arrayList, this.is_favourite);
            return CollectionsKt.b0(arrayList, ", ", "FavouriteEntity{", "}", null, 56);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public FavouriteEntity() {
            this(false, null, 3, 0 == true ? 1 : 0);
        }

        public FavouriteEntity(boolean z, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.is_favourite = z;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Bytes$LogoCtx;", "Lcom/squareup/wire/Message;", "", "", "image_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getImage_id", "()Ljava/lang/String;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class LogoCtx extends Message {

        @NotNull
        public static final ProtoAdapter<LogoCtx> ADAPTER = new e2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LogoCtx.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Bytes.LogoCtx", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/bytes.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String image_id;

        public /* synthetic */ LogoCtx(String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public static LogoCtx a(LogoCtx logoCtx, ByteString byteString) {
            String str = logoCtx.image_id;
            logoCtx.getClass();
            return new LogoCtx(str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof LogoCtx)) {
                return false;
            }
            LogoCtx logoCtx = (LogoCtx) obj;
            return Intrinsics.e(unknownFields(), logoCtx.unknownFields()) && Intrinsics.e(this.image_id, logoCtx.image_id);
        }

        @NotNull
        public final String getImage_id() {
            return this.image_id;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.image_id.hashCode() + (unknownFields().hashCode() * 37);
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
            com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "LogoCtx{", "}", null, 56);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public LogoCtx() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public LogoCtx(@NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.image_id = str;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Bytes$ShareEntity;", "Lcom/squareup/wire/Message;", "", "", PaymentConstants.URL, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ShareEntity extends Message {

        @NotNull
        public static final ProtoAdapter<ShareEntity> ADAPTER = new g2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ShareEntity.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Bytes.ShareEntity", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/bytes.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String url;

        public /* synthetic */ ShareEntity(String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public static ShareEntity a(ShareEntity shareEntity, ByteString byteString) {
            String str = shareEntity.url;
            shareEntity.getClass();
            return new ShareEntity(str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ShareEntity)) {
                return false;
            }
            ShareEntity shareEntity = (ShareEntity) obj;
            return Intrinsics.e(unknownFields(), shareEntity.unknownFields()) && Intrinsics.e(this.url, shareEntity.url);
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.url.hashCode() + (unknownFields().hashCode() * 37);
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
            com.google.android.gms.internal.ads.a.v("url=", Internal.sanitize(this.url), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "ShareEntity{", "}", null, 56);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ShareEntity() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public ShareEntity(@NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.url = str;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BE\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Bytes$Offer;", "Lcom/squareup/wire/Message;", "", "", "id", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "image_id", "deal_category", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getText", "getImage_id", "getDeal_category", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Offer extends Message {

        @NotNull
        public static final ProtoAdapter<Offer> ADAPTER = new f2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Offer.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Bytes.Offer", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/bytes.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final Cta cta;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "dealCategory", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String deal_category;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String text;

        public /* synthetic */ Offer(String str, String str2, String str3, String str4, Cta cta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static Offer a(Offer offer, Cta cta, ByteString byteString) {
            String str = offer.id;
            String str2 = offer.text;
            String str3 = offer.image_id;
            String str4 = offer.deal_category;
            offer.getClass();
            return new Offer(str, str2, str3, str4, cta, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Offer)) {
                return false;
            }
            Offer offer = (Offer) obj;
            return Intrinsics.e(unknownFields(), offer.unknownFields()) && Intrinsics.e(this.id, offer.id) && Intrinsics.e(this.text, offer.text) && Intrinsics.e(this.image_id, offer.image_id) && Intrinsics.e(this.deal_category, offer.deal_category) && Intrinsics.e(this.cta, offer.cta);
        }

        public final Cta getCta() {
            return this.cta;
        }

        @NotNull
        public final String getDeal_category() {
            return this.deal_category;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getImage_id() {
            return this.image_id;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.text), 37, this.image_id), 37, this.deal_category);
            Cta cta = this.cta;
            int iHashCode = iB + (cta != null ? cta.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
            com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
            com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
            com.google.android.gms.internal.ads.a.v("deal_category=", Internal.sanitize(this.deal_category), arrayList);
            Cta cta = this.cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta=", cta, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "Offer{", "}", null, 56);
        }

        public Offer() {
            this(null, null, null, null, null, null, 63, null);
        }

        public Offer(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, Cta cta, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.id = str;
            this.text = str2;
            this.image_id = str3;
            this.deal_category = str4;
            this.cta = cta;
        }
    }

    public Bytes() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null);
    }

    public Bytes(@NotNull BytesDisplayType bytesDisplayType, LogoCtx logoCtx, TextInfo textInfo, TextInfo textInfo2, TextInfo textInfo3, Rating rating, @NotNull List<Media> list, @NotNull List<Offer> list2, FavouriteEntity favouriteEntity, @NotNull BusinessLine businessLine, @NotNull String str, ShareEntity shareEntity, Cta cta, Analytics analytics, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.display_type = bytesDisplayType;
        this.logo = logoCtx;
        this.title = textInfo;
        this.subtitle = textInfo2;
        this.subheading = textInfo3;
        this.ratings_info = rating;
        this.favourite = favouriteEntity;
        this.business_line = businessLine;
        this.entity_id = str;
        this.share = shareEntity;
        this.cta = cta;
        this.analytics = analytics;
        this.thumbnail = str2;
        this.media_files = Internal.immutableCopyOf("media_files", list);
        this.offers = Internal.immutableCopyOf("offers", list2);
    }
}
