package com.swiggy.assure.v1;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0005!\"#$%BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006&"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType;", "view", "", "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity;", "entities", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lcom/swiggy/assure/v1/InfoBanner;", "info_banner", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lcom/swiggy/assure/v1/InfoBanner;Lokio/ByteString;)V", "Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType;", "getView", "()Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lcom/swiggy/assure/v1/InfoBanner;", "getInfo_banner", "()Lcom/swiggy/assure/v1/InfoBanner;", "Ljava/util/List;", "getEntities", "()Ljava/util/List;", "Entity", "CategoryInfo", "ViewType", "Background", "WalletBanner", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MultiCategoryCard extends Message {

    @NotNull
    public static final ProtoAdapter<MultiCategoryCard> ADAPTER = new q(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MultiCategoryCard.class), "type.googleapis.com/swiggy.assure.v1.MultiCategoryCard", Syntax.PROTO_3, null, "swiggy/assure/v1/multi_category_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.assure.v1.MultiCategoryCard$Entity#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<Entity> entities;

    @WireField(adapter = "com.swiggy.assure.v1.InfoBanner#ADAPTER", jsonName = "infoBanner", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final InfoBanner info_banner;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final ImageInfoLayoutCard.ItemStyle style;

    @WireField(adapter = "com.swiggy.assure.v1.MultiCategoryCard$ViewType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final ViewType view;

    public MultiCategoryCard(ViewType viewType, List list, Analytics analytics, ImageInfoLayoutCard.ItemStyle itemStyle, InfoBanner infoBanner, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ViewType.VIEW_TYPE_INVALID.INSTANCE : viewType, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? null : analytics, (i2 & 8) != 0 ? null : itemStyle, (i2 & 16) != 0 ? null : infoBanner, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static MultiCategoryCard a(MultiCategoryCard multiCategoryCard, List list, Analytics analytics, ImageInfoLayoutCard.ItemStyle itemStyle, InfoBanner infoBanner, ByteString byteString) {
        ViewType viewType = multiCategoryCard.view;
        multiCategoryCard.getClass();
        return new MultiCategoryCard(viewType, list, analytics, itemStyle, infoBanner, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MultiCategoryCard)) {
            return false;
        }
        MultiCategoryCard multiCategoryCard = (MultiCategoryCard) obj;
        return Intrinsics.e(unknownFields(), multiCategoryCard.unknownFields()) && Intrinsics.e(this.view, multiCategoryCard.view) && Intrinsics.e(this.entities, multiCategoryCard.entities) && Intrinsics.e(this.analytics, multiCategoryCard.analytics) && Intrinsics.e(this.style, multiCategoryCard.style) && Intrinsics.e(this.info_banner, multiCategoryCard.info_banner);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final List<Entity> getEntities() {
        return this.entities;
    }

    public final InfoBanner getInfo_banner() {
        return this.info_banner;
    }

    public final ImageInfoLayoutCard.ItemStyle getStyle() {
        return this.style;
    }

    @NotNull
    public final ViewType getView() {
        return this.view;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d((this.view.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37, this.entities);
        Analytics analytics = this.analytics;
        int iHashCode = (iD + (analytics != null ? analytics.hashCode() : 0)) * 37;
        ImageInfoLayoutCard.ItemStyle itemStyle = this.style;
        int iHashCode2 = (iHashCode + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37;
        InfoBanner infoBanner = this.info_banner;
        int iHashCode3 = iHashCode2 + (infoBanner != null ? infoBanner.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("view=" + this.view);
        if (!this.entities.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("entities=", arrayList, this.entities);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        ImageInfoLayoutCard.ItemStyle itemStyle = this.style;
        if (itemStyle != null) {
            com.google.android.gms.internal.ads.a.t("style=", itemStyle, arrayList);
        }
        InfoBanner infoBanner = this.info_banner;
        if (infoBanner != null) {
            arrayList.add("info_banner=" + infoBanner);
        }
        return CollectionsKt.b0(arrayList, ", ", "MultiCategoryCard{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002CDB§\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\"R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010*\u001a\u0004\b+\u0010,R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010-\u001a\u0004\b.\u0010/R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00100\u001a\u0004\b1\u00102R\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010 \u001a\u0004\b3\u0010\"R\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00104\u001a\u0004\b5\u00106R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00107\u001a\u0004\b8\u00109R\u001a\u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010:\u001a\u0004\b;\u0010<R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010=\u001a\u0004\b>\u0010?R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010@\u001a\u0004\bA\u0010B¨\u0006E"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$Entity;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "subtitle", "", "Lcom/swiggy/assure/v1/MultiCategoryCard$CategoryInfo;", in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.CATEGORIES_XP_KEY, "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/assure/v1/ActionMenu;", "action_menu", "Lcom/swiggy/assure/v1/MultiCategoryCard$Background;", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "border_style", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "image_id", "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType;", "view_type", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$AnimationType;", "animation_type", "Lcom/swiggy/assure/v1/MultiCategoryCard$WalletBanner;", "wallet_banner", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/assure/v1/ActionMenu;Lcom/swiggy/assure/v1/MultiCategoryCard$Background;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$AnimationType;Lcom/swiggy/assure/v1/MultiCategoryCard$WalletBanner;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/assure/v1/ActionMenu;", "getAction_menu", "()Lcom/swiggy/assure/v1/ActionMenu;", "Lcom/swiggy/assure/v1/MultiCategoryCard$Background;", "getBackground", "()Lcom/swiggy/assure/v1/MultiCategoryCard$Background;", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getBorder_style", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getImage_id", "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType;", "getView_type", "()Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$AnimationType;", "getAnimation_type", "()Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$AnimationType;", "Lcom/swiggy/assure/v1/MultiCategoryCard$WalletBanner;", "getWallet_banner", "()Lcom/swiggy/assure/v1/MultiCategoryCard$WalletBanner;", "Ljava/util/List;", "getCategories", "()Ljava/util/List;", "ViewType", "AnimationType", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Entity extends Message {

        @NotNull
        public static final ProtoAdapter<Entity> ADAPTER = new s(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Entity.class), "type.googleapis.com/swiggy.assure.v1.MultiCategoryCard.Entity", Syntax.PROTO_3, null, "swiggy/assure/v1/multi_category_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.assure.v1.ActionMenu#ADAPTER", jsonName = "actionMenu", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final ActionMenu action_menu;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final Analytics analytics;

        @WireField(adapter = "com.swiggy.assure.v1.MultiCategoryCard$Entity$AnimationType#ADAPTER", jsonName = "animationType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
        @NotNull
        private final AnimationType animation_type;

        @WireField(adapter = "com.swiggy.assure.v1.MultiCategoryCard$Background#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final Background background;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "borderStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        private final LinearGradient border_style;

        @WireField(adapter = "com.swiggy.assure.v1.MultiCategoryCard$CategoryInfo#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
        @NotNull
        private final List<CategoryInfo> categories;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final Cta cta;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        @NotNull
        private final String image_id;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
        private final ImageInfoLayoutCard.ItemStyle style;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String subtitle;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String title;

        @WireField(adapter = "com.swiggy.assure.v1.MultiCategoryCard$Entity$ViewType#ADAPTER", jsonName = "viewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
        @NotNull
        private final ViewType view_type;

        @WireField(adapter = "com.swiggy.assure.v1.MultiCategoryCard$WalletBanner#ADAPTER", jsonName = "walletBanner", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
        private final WalletBanner wallet_banner;

        public Entity(String str, String str2, List list, Cta cta, ActionMenu actionMenu, Background background, LinearGradient linearGradient, Analytics analytics, String str3, ViewType viewType, ImageInfoLayoutCard.ItemStyle itemStyle, AnimationType animationType, WalletBanner walletBanner, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? null : actionMenu, (i2 & 32) != 0 ? null : background, (i2 & 64) != 0 ? null : linearGradient, (i2 & 128) != 0 ? null : analytics, (i2 & 256) == 0 ? str3 : "", (i2 & 512) != 0 ? ViewType.VIEW_TYPE_INVALID.INSTANCE : viewType, (i2 & 1024) != 0 ? null : itemStyle, (i2 & Barcode.FORMAT_PDF417) != 0 ? AnimationType.ANIMATION_TYPE_INVALID.INSTANCE : animationType, (i2 & 4096) == 0 ? walletBanner : null, (i2 & 8192) != 0 ? ByteString.f88811d : byteString);
        }

        public static Entity a(Entity entity, List list, Cta cta, ActionMenu actionMenu, Background background, LinearGradient linearGradient, Analytics analytics, ImageInfoLayoutCard.ItemStyle itemStyle, WalletBanner walletBanner, ByteString byteString) {
            String str = entity.title;
            String str2 = entity.subtitle;
            String str3 = entity.image_id;
            ViewType viewType = entity.view_type;
            AnimationType animationType = entity.animation_type;
            entity.getClass();
            return new Entity(str, str2, list, cta, actionMenu, background, linearGradient, analytics, str3, viewType, itemStyle, animationType, walletBanner, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Entity)) {
                return false;
            }
            Entity entity = (Entity) obj;
            return Intrinsics.e(unknownFields(), entity.unknownFields()) && Intrinsics.e(this.title, entity.title) && Intrinsics.e(this.subtitle, entity.subtitle) && Intrinsics.e(this.categories, entity.categories) && Intrinsics.e(this.cta, entity.cta) && Intrinsics.e(this.action_menu, entity.action_menu) && Intrinsics.e(this.background, entity.background) && Intrinsics.e(this.border_style, entity.border_style) && Intrinsics.e(this.analytics, entity.analytics) && Intrinsics.e(this.image_id, entity.image_id) && Intrinsics.e(this.view_type, entity.view_type) && Intrinsics.e(this.style, entity.style) && Intrinsics.e(this.animation_type, entity.animation_type) && Intrinsics.e(this.wallet_banner, entity.wallet_banner);
        }

        public final ActionMenu getAction_menu() {
            return this.action_menu;
        }

        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        public final AnimationType getAnimation_type() {
            return this.animation_type;
        }

        public final Background getBackground() {
            return this.background;
        }

        public final LinearGradient getBorder_style() {
            return this.border_style;
        }

        @NotNull
        public final List<CategoryInfo> getCategories() {
            return this.categories;
        }

        public final Cta getCta() {
            return this.cta;
        }

        @NotNull
        public final String getImage_id() {
            return this.image_id;
        }

        public final ImageInfoLayoutCard.ItemStyle getStyle() {
            return this.style;
        }

        @NotNull
        public final String getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final ViewType getView_type() {
            return this.view_type;
        }

        public final WalletBanner getWallet_banner() {
            return this.wallet_banner;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.subtitle), 37, this.categories);
            Cta cta = this.cta;
            int iHashCode = (iD + (cta != null ? cta.hashCode() : 0)) * 37;
            ActionMenu actionMenu = this.action_menu;
            int iHashCode2 = (iHashCode + (actionMenu != null ? actionMenu.hashCode() : 0)) * 37;
            Background background = this.background;
            int iHashCode3 = (iHashCode2 + (background != null ? background.hashCode() : 0)) * 37;
            LinearGradient linearGradient = this.border_style;
            int iHashCode4 = (iHashCode3 + (linearGradient != null ? linearGradient.hashCode() : 0)) * 37;
            Analytics analytics = this.analytics;
            int iHashCode5 = (this.view_type.hashCode() + defpackage.w.b((iHashCode4 + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.image_id)) * 37;
            ImageInfoLayoutCard.ItemStyle itemStyle = this.style;
            int iHashCode6 = (this.animation_type.hashCode() + ((iHashCode5 + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37)) * 37;
            WalletBanner walletBanner = this.wallet_banner;
            int iHashCode7 = iHashCode6 + (walletBanner != null ? walletBanner.hashCode() : 0);
            this.hashCode = iHashCode7;
            return iHashCode7;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
            com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
            if (!this.categories.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("categories=", arrayList, this.categories);
            }
            Cta cta = this.cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta=", cta, arrayList);
            }
            ActionMenu actionMenu = this.action_menu;
            if (actionMenu != null) {
                arrayList.add("action_menu=" + actionMenu);
            }
            Background background = this.background;
            if (background != null) {
                arrayList.add("background=" + background);
            }
            LinearGradient linearGradient = this.border_style;
            if (linearGradient != null) {
                com.appsflyer.internal.k.w("border_style=", linearGradient, arrayList);
            }
            Analytics analytics = this.analytics;
            if (analytics != null) {
                com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
            arrayList.add("view_type=" + this.view_type);
            ImageInfoLayoutCard.ItemStyle itemStyle = this.style;
            if (itemStyle != null) {
                com.google.android.gms.internal.ads.a.t("style=", itemStyle, arrayList);
            }
            arrayList.add("animation_type=" + this.animation_type);
            WalletBanner walletBanner = this.wallet_banner;
            if (walletBanner != null) {
                arrayList.add("wallet_banner=" + walletBanner);
            }
            return CollectionsKt.b0(arrayList, ", ", "Entity{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$AnimationType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ANIMATION_TYPE_INVALID", "ANIMATION_TYPE_CONTEXTUAL_BASKET", "Unrecognized", "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$AnimationType$ANIMATION_TYPE_CONTEXTUAL_BASKET;", "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$AnimationType$ANIMATION_TYPE_INVALID;", "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$AnimationType$Unrecognized;", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class AnimationType implements WireEnum {

            @NotNull
            public static final ProtoAdapter<AnimationType> ADAPTER = new r(kotlin.jvm.internal.q.a(AnimationType.class), Syntax.PROTO_3, ANIMATION_TYPE_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f26644a;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$AnimationType$ANIMATION_TYPE_CONTEXTUAL_BASKET;", "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$AnimationType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class ANIMATION_TYPE_CONTEXTUAL_BASKET extends AnimationType {

                @NotNull
                public static final ANIMATION_TYPE_CONTEXTUAL_BASKET INSTANCE = new ANIMATION_TYPE_CONTEXTUAL_BASKET();

                private ANIMATION_TYPE_CONTEXTUAL_BASKET() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof ANIMATION_TYPE_CONTEXTUAL_BASKET);
                }

                public final int hashCode() {
                    return 1430112901;
                }

                public final String toString() {
                    return "ANIMATION_TYPE_CONTEXTUAL_BASKET";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$AnimationType$ANIMATION_TYPE_INVALID;", "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$AnimationType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class ANIMATION_TYPE_INVALID extends AnimationType {

                @NotNull
                public static final ANIMATION_TYPE_INVALID INSTANCE = new ANIMATION_TYPE_INVALID();

                private ANIMATION_TYPE_INVALID() {
                    super(0, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof ANIMATION_TYPE_INVALID);
                }

                public final int hashCode() {
                    return -557128920;
                }

                public final String toString() {
                    return "ANIMATION_TYPE_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$AnimationType$Unrecognized;", "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$AnimationType;", "", "value", "<init>", "(I)V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class Unrecognized extends AnimationType {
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

                @Override // com.swiggy.assure.v1.MultiCategoryCard.Entity.AnimationType, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF26646a() {
                    return this.b;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.b);
                }

                public final String toString() {
                    return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                }
            }

            private AnimationType(int i2) {
                this.f26644a = i2;
            }

            @NotNull
            public static final AnimationType fromValue(int i2) {
                if (i2 != 0) {
                    return i2 != 1 ? new Unrecognized(i2) : ANIMATION_TYPE_CONTEXTUAL_BASKET.INSTANCE;
                }
                return ANIMATION_TYPE_INVALID.INSTANCE;
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF26646a() {
                return this.f26644a;
            }

            public /* synthetic */ AnimationType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "VIEW_TYPE_INVALID", "VIEW_TYPE_RECENTLY_BROWSED", "VIEW_TYPE_YMAL", "VIEW_TYPE_SHOPPING_LIST", "VIEW_TYPE_YGTI", "Unrecognized", "Companion", "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType$Unrecognized;", "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType$VIEW_TYPE_RECENTLY_BROWSED;", "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType$VIEW_TYPE_SHOPPING_LIST;", "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType$VIEW_TYPE_YGTI;", "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType$VIEW_TYPE_YMAL;", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class ViewType implements WireEnum {

            @NotNull
            public static final ProtoAdapter<ViewType> ADAPTER = new t(kotlin.jvm.internal.q.a(ViewType.class), Syntax.PROTO_3, VIEW_TYPE_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f26645a;

            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final class Companion {
                public static ViewType a(int i2) {
                    if (i2 == 0) {
                        return VIEW_TYPE_INVALID.INSTANCE;
                    }
                    if (i2 == 1) {
                        return VIEW_TYPE_RECENTLY_BROWSED.INSTANCE;
                    }
                    if (i2 == 2) {
                        return VIEW_TYPE_YMAL.INSTANCE;
                    }
                    if (i2 != 3) {
                        return i2 != 4 ? new Unrecognized(i2) : VIEW_TYPE_YGTI.INSTANCE;
                    }
                    return VIEW_TYPE_SHOPPING_LIST.INSTANCE;
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType$Unrecognized;", "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType;", "", "value", "<init>", "(I)V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class Unrecognized extends ViewType {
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

                @Override // com.swiggy.assure.v1.MultiCategoryCard.Entity.ViewType, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF26646a() {
                    return this.b;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.b);
                }

                public final String toString() {
                    return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class VIEW_TYPE_INVALID extends ViewType {

                @NotNull
                public static final VIEW_TYPE_INVALID INSTANCE = new VIEW_TYPE_INVALID();

                private VIEW_TYPE_INVALID() {
                    super(0, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof VIEW_TYPE_INVALID);
                }

                public final int hashCode() {
                    return 1386221448;
                }

                public final String toString() {
                    return "VIEW_TYPE_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType$VIEW_TYPE_RECENTLY_BROWSED;", "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class VIEW_TYPE_RECENTLY_BROWSED extends ViewType {

                @NotNull
                public static final VIEW_TYPE_RECENTLY_BROWSED INSTANCE = new VIEW_TYPE_RECENTLY_BROWSED();

                private VIEW_TYPE_RECENTLY_BROWSED() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof VIEW_TYPE_RECENTLY_BROWSED);
                }

                public final int hashCode() {
                    return -710110126;
                }

                public final String toString() {
                    return "VIEW_TYPE_RECENTLY_BROWSED";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType$VIEW_TYPE_SHOPPING_LIST;", "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class VIEW_TYPE_SHOPPING_LIST extends ViewType {

                @NotNull
                public static final VIEW_TYPE_SHOPPING_LIST INSTANCE = new VIEW_TYPE_SHOPPING_LIST();

                private VIEW_TYPE_SHOPPING_LIST() {
                    super(3, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof VIEW_TYPE_SHOPPING_LIST);
                }

                public final int hashCode() {
                    return -1275074042;
                }

                public final String toString() {
                    return "VIEW_TYPE_SHOPPING_LIST";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType$VIEW_TYPE_YGTI;", "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class VIEW_TYPE_YGTI extends ViewType {

                @NotNull
                public static final VIEW_TYPE_YGTI INSTANCE = new VIEW_TYPE_YGTI();

                private VIEW_TYPE_YGTI() {
                    super(4, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof VIEW_TYPE_YGTI);
                }

                public final int hashCode() {
                    return 1163967986;
                }

                public final String toString() {
                    return "VIEW_TYPE_YGTI";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType$VIEW_TYPE_YMAL;", "Lcom/swiggy/assure/v1/MultiCategoryCard$Entity$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class VIEW_TYPE_YMAL extends ViewType {

                @NotNull
                public static final VIEW_TYPE_YMAL INSTANCE = new VIEW_TYPE_YMAL();

                private VIEW_TYPE_YMAL() {
                    super(2, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof VIEW_TYPE_YMAL);
                }

                public final int hashCode() {
                    return 1163973166;
                }

                public final String toString() {
                    return "VIEW_TYPE_YMAL";
                }
            }

            private ViewType(int i2) {
                this.f26645a = i2;
            }

            @NotNull
            public static final ViewType fromValue(int i2) {
                return Companion.a(i2);
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF26646a() {
                return this.f26645a;
            }

            public /* synthetic */ ViewType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        public Entity() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
        }

        public Entity(@NotNull String str, @NotNull String str2, @NotNull List<CategoryInfo> list, Cta cta, ActionMenu actionMenu, Background background, LinearGradient linearGradient, Analytics analytics, @NotNull String str3, @NotNull ViewType viewType, ImageInfoLayoutCard.ItemStyle itemStyle, @NotNull AnimationType animationType, WalletBanner walletBanner, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.title = str;
            this.subtitle = str2;
            this.cta = cta;
            this.action_menu = actionMenu;
            this.background = background;
            this.border_style = linearGradient;
            this.analytics = analytics;
            this.image_id = str3;
            this.view_type = viewType;
            this.style = itemStyle;
            this.animation_type = animationType;
            this.wallet_banner = walletBanner;
            this.categories = Internal.immutableCopyOf(in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.CATEGORIES_XP_KEY, list);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "VIEW_TYPE_INVALID", "VIEW_TYPE_RECENTLY_BROWSED", "VIEW_TYPE_YMAL", "VIEW_TYPE_YGTI", "VIEW_TYPE_DYNAMIC", "Unrecognized", "Companion", "Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType$Unrecognized;", "Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType$VIEW_TYPE_DYNAMIC;", "Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType$VIEW_TYPE_RECENTLY_BROWSED;", "Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType$VIEW_TYPE_YGTI;", "Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType$VIEW_TYPE_YMAL;", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class ViewType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<ViewType> ADAPTER = new u(kotlin.jvm.internal.q.a(ViewType.class), Syntax.PROTO_3, VIEW_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26646a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static ViewType a(int i2) {
                if (i2 == 0) {
                    return VIEW_TYPE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return VIEW_TYPE_RECENTLY_BROWSED.INSTANCE;
                }
                if (i2 == 2) {
                    return VIEW_TYPE_YMAL.INSTANCE;
                }
                if (i2 != 3) {
                    return i2 != 4 ? new Unrecognized(i2) : VIEW_TYPE_DYNAMIC.INSTANCE;
                }
                return VIEW_TYPE_YGTI.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType$Unrecognized;", "Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType;", "", "value", "<init>", "(I)V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends ViewType {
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

            @Override // com.swiggy.assure.v1.MultiCategoryCard.ViewType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26646a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType$VIEW_TYPE_DYNAMIC;", "Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_DYNAMIC extends ViewType {

            @NotNull
            public static final VIEW_TYPE_DYNAMIC INSTANCE = new VIEW_TYPE_DYNAMIC();

            private VIEW_TYPE_DYNAMIC() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_DYNAMIC);
            }

            public final int hashCode() {
                return -597621563;
            }

            public final String toString() {
                return "VIEW_TYPE_DYNAMIC";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_INVALID extends ViewType {

            @NotNull
            public static final VIEW_TYPE_INVALID INSTANCE = new VIEW_TYPE_INVALID();

            private VIEW_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_INVALID);
            }

            public final int hashCode() {
                return -762603907;
            }

            public final String toString() {
                return "VIEW_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType$VIEW_TYPE_RECENTLY_BROWSED;", "Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_RECENTLY_BROWSED extends ViewType {

            @NotNull
            public static final VIEW_TYPE_RECENTLY_BROWSED INSTANCE = new VIEW_TYPE_RECENTLY_BROWSED();

            private VIEW_TYPE_RECENTLY_BROWSED() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_RECENTLY_BROWSED);
            }

            public final int hashCode() {
                return 1235292413;
            }

            public final String toString() {
                return "VIEW_TYPE_RECENTLY_BROWSED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType$VIEW_TYPE_YGTI;", "Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_YGTI extends ViewType {

            @NotNull
            public static final VIEW_TYPE_YGTI INSTANCE = new VIEW_TYPE_YGTI();

            private VIEW_TYPE_YGTI() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_YGTI);
            }

            public final int hashCode() {
                return 1577231133;
            }

            public final String toString() {
                return "VIEW_TYPE_YGTI";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType$VIEW_TYPE_YMAL;", "Lcom/swiggy/assure/v1/MultiCategoryCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_YMAL extends ViewType {

            @NotNull
            public static final VIEW_TYPE_YMAL INSTANCE = new VIEW_TYPE_YMAL();

            private VIEW_TYPE_YMAL() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_YMAL);
            }

            public final int hashCode() {
                return 1577236313;
            }

            public final String toString() {
                return "VIEW_TYPE_YMAL";
            }
        }

        private ViewType(int i2) {
            this.f26646a = i2;
        }

        @NotNull
        public static final ViewType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26646a() {
            return this.f26646a;
        }

        public /* synthetic */ ViewType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$Background;", "Lcom/squareup/wire/Message;", "", "", "image_id", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "gradient", "color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getImage_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getGradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getColor", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Background extends Message {

        @NotNull
        public static final ProtoAdapter<Background> ADAPTER = new o(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Background.class), "type.googleapis.com/swiggy.assure.v1.MultiCategoryCard.Background", Syntax.PROTO_3, null, "swiggy/assure/v1/multi_category_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 5)
        @NotNull
        private final String color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 4)
        private final LinearGradient gradient;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String image_id;

        public /* synthetic */ Background(String str, LinearGradient linearGradient, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : linearGradient, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static Background a(Background background, LinearGradient linearGradient, ByteString byteString) {
            String str = background.image_id;
            String str2 = background.color;
            background.getClass();
            return new Background(str, linearGradient, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Background)) {
                return false;
            }
            Background background = (Background) obj;
            return Intrinsics.e(unknownFields(), background.unknownFields()) && Intrinsics.e(this.image_id, background.image_id) && Intrinsics.e(this.gradient, background.gradient) && Intrinsics.e(this.color, background.color);
        }

        @NotNull
        public final String getColor() {
            return this.color;
        }

        public final LinearGradient getGradient() {
            return this.gradient;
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
            int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.image_id);
            LinearGradient linearGradient = this.gradient;
            int iHashCode = this.color.hashCode() + ((iB + (linearGradient != null ? linearGradient.hashCode() : 0)) * 37);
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
            LinearGradient linearGradient = this.gradient;
            if (linearGradient != null) {
                com.appsflyer.internal.k.w("gradient=", linearGradient, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("color=", Internal.sanitize(this.color), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Background{", "}", null, 56);
        }

        public Background() {
            this(null, null, null, null, 15, null);
        }

        public Background(@NotNull String str, LinearGradient linearGradient, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.image_id = str;
            this.gradient = linearGradient;
            this.color = str2;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$WalletBanner;", "Lcom/squareup/wire/Message;", "", "", "balance_text", "balance_value", "expiry_text", "expiry_value", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lcom/swiggy/assure/v1/MultiCategoryCard$Background;", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/assure/v1/MultiCategoryCard$Background;Lokio/ByteString;)V", "Ljava/lang/String;", "getBalance_text", "()Ljava/lang/String;", "getBalance_value", "getExpiry_text", "getExpiry_value", "getDescription", "Lcom/swiggy/assure/v1/MultiCategoryCard$Background;", "getBackground", "()Lcom/swiggy/assure/v1/MultiCategoryCard$Background;", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class WalletBanner extends Message {

        @NotNull
        public static final ProtoAdapter<WalletBanner> ADAPTER = new v(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(WalletBanner.class), "type.googleapis.com/swiggy.assure.v1.MultiCategoryCard.WalletBanner", Syntax.PROTO_3, null, "swiggy/assure/v1/multi_category_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.assure.v1.MultiCategoryCard$Background#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final Background background;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "balanceText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String balance_text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "balanceValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String balance_value;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String description;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "expiryText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String expiry_text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "expiryValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String expiry_value;

        public /* synthetic */ WalletBanner(String str, String str2, String str3, String str4, String str5, Background background, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? null : background, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
        }

        public static WalletBanner a(WalletBanner walletBanner, Background background, ByteString byteString) {
            String str = walletBanner.balance_text;
            String str2 = walletBanner.balance_value;
            String str3 = walletBanner.expiry_text;
            String str4 = walletBanner.expiry_value;
            String str5 = walletBanner.description;
            walletBanner.getClass();
            return new WalletBanner(str, str2, str3, str4, str5, background, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof WalletBanner)) {
                return false;
            }
            WalletBanner walletBanner = (WalletBanner) obj;
            return Intrinsics.e(unknownFields(), walletBanner.unknownFields()) && Intrinsics.e(this.balance_text, walletBanner.balance_text) && Intrinsics.e(this.balance_value, walletBanner.balance_value) && Intrinsics.e(this.expiry_text, walletBanner.expiry_text) && Intrinsics.e(this.expiry_value, walletBanner.expiry_value) && Intrinsics.e(this.description, walletBanner.description) && Intrinsics.e(this.background, walletBanner.background);
        }

        public final Background getBackground() {
            return this.background;
        }

        @NotNull
        public final String getBalance_text() {
            return this.balance_text;
        }

        @NotNull
        public final String getBalance_value() {
            return this.balance_value;
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final String getExpiry_text() {
            return this.expiry_text;
        }

        @NotNull
        public final String getExpiry_value() {
            return this.expiry_value;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.balance_text), 37, this.balance_value), 37, this.expiry_text), 37, this.expiry_value), 37, this.description);
            Background background = this.background;
            int iHashCode = iB + (background != null ? background.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("balance_text=", Internal.sanitize(this.balance_text), arrayList);
            com.google.android.gms.internal.ads.a.v("balance_value=", Internal.sanitize(this.balance_value), arrayList);
            com.google.android.gms.internal.ads.a.v("expiry_text=", Internal.sanitize(this.expiry_text), arrayList);
            com.google.android.gms.internal.ads.a.v("expiry_value=", Internal.sanitize(this.expiry_value), arrayList);
            com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
            Background background = this.background;
            if (background != null) {
                arrayList.add("background=" + background);
            }
            return CollectionsKt.b0(arrayList, ", ", "WalletBanner{", "}", null, 56);
        }

        public WalletBanner() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        public WalletBanner(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, Background background, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.balance_text = str;
            this.balance_value = str2;
            this.expiry_text = str3;
            this.expiry_value = str4;
            this.description = str5;
            this.background = background;
        }
    }

    public MultiCategoryCard() {
        this(null, null, null, null, null, null, 63, null);
    }

    public MultiCategoryCard(@NotNull ViewType viewType, @NotNull List<Entity> list, Analytics analytics, ImageInfoLayoutCard.ItemStyle itemStyle, InfoBanner infoBanner, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.view = viewType;
        this.analytics = analytics;
        this.style = itemStyle;
        this.info_banner = infoBanner;
        this.entities = Internal.immutableCopyOf("entities", list);
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010#\u001a\u0004\b$\u0010%R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/swiggy/assure/v1/MultiCategoryCard$CategoryInfo;", "Lcom/squareup/wire/Message;", "", "", "name", EntityTileTextContainer.TITLE, "subtitle", "image_id", "secondary_image_id", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "image_style", "", "image_overlap_percentage", "", "Lcom/swiggy/assure/v1/Item;", FirebaseAnalytics.Param.ITEMS, "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;FLjava/util/List;Lcom/swiggy/gandalf/widgets/v2/Cta;Lokio/ByteString;)V", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getImage_id", "getSecondary_image_id", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getImage_style", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "F", "getImage_overlap_percentage", "()F", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class CategoryInfo extends Message {

        @NotNull
        public static final ProtoAdapter<CategoryInfo> ADAPTER = new p(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CategoryInfo.class), "type.googleapis.com/swiggy.assure.v1.MultiCategoryCard.CategoryInfo", Syntax.PROTO_3, null, "swiggy/assure/v1/multi_category_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        private final Cta cta;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "imageOverlapPercentage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        private final float image_overlap_percentage;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "imageStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final ImageInfoLayoutCard.ItemStyle image_style;

        @WireField(adapter = "com.swiggy.assure.v1.Item#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 7, tag = 8)
        @NotNull
        private final List<Item> items;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String name;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "secondaryImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String secondary_image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String subtitle;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String title;

        public CategoryInfo(String str, String str2, String str3, String str4, String str5, ImageInfoLayoutCard.ItemStyle itemStyle, float f2, List list, Cta cta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? null : itemStyle, (i2 & 64) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 128) != 0 ? EmptyList.f87280a : list, (i2 & 256) != 0 ? null : cta, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
        }

        public static CategoryInfo a(CategoryInfo categoryInfo, ImageInfoLayoutCard.ItemStyle itemStyle, List list, Cta cta, ByteString byteString) {
            String str = categoryInfo.name;
            String str2 = categoryInfo.title;
            String str3 = categoryInfo.subtitle;
            String str4 = categoryInfo.image_id;
            String str5 = categoryInfo.secondary_image_id;
            float f2 = categoryInfo.image_overlap_percentage;
            categoryInfo.getClass();
            return new CategoryInfo(str, str2, str3, str4, str5, itemStyle, f2, list, cta, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CategoryInfo)) {
                return false;
            }
            CategoryInfo categoryInfo = (CategoryInfo) obj;
            return Intrinsics.e(unknownFields(), categoryInfo.unknownFields()) && Intrinsics.e(this.name, categoryInfo.name) && Intrinsics.e(this.title, categoryInfo.title) && Intrinsics.e(this.subtitle, categoryInfo.subtitle) && Intrinsics.e(this.image_id, categoryInfo.image_id) && Intrinsics.e(this.secondary_image_id, categoryInfo.secondary_image_id) && Intrinsics.e(this.image_style, categoryInfo.image_style) && this.image_overlap_percentage == categoryInfo.image_overlap_percentage && Intrinsics.e(this.items, categoryInfo.items) && Intrinsics.e(this.cta, categoryInfo.cta);
        }

        public final Cta getCta() {
            return this.cta;
        }

        @NotNull
        public final String getImage_id() {
            return this.image_id;
        }

        public final float getImage_overlap_percentage() {
            return this.image_overlap_percentage;
        }

        public final ImageInfoLayoutCard.ItemStyle getImage_style() {
            return this.image_style;
        }

        @NotNull
        public final List<Item> getItems() {
            return this.items;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final String getSecondary_image_id() {
            return this.secondary_image_id;
        }

        @NotNull
        public final String getSubtitle() {
            return this.subtitle;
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
            int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.name), 37, this.title), 37, this.subtitle), 37, this.image_id), 37, this.secondary_image_id);
            ImageInfoLayoutCard.ItemStyle itemStyle = this.image_style;
            int iD = androidx.camera.camera2.internal.l.d(androidx.appcompat.widget.a1.c(this.image_overlap_percentage, (iB + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37, 37), 37, this.items);
            Cta cta = this.cta;
            int iHashCode = iD + (cta != null ? cta.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
            com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
            com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
            com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
            com.google.android.gms.internal.ads.a.v("secondary_image_id=", Internal.sanitize(this.secondary_image_id), arrayList);
            ImageInfoLayoutCard.ItemStyle itemStyle = this.image_style;
            if (itemStyle != null) {
                com.google.android.gms.internal.ads.a.t("image_style=", itemStyle, arrayList);
            }
            com.google.android.gms.internal.ads.a.p("image_overlap_percentage=", this.image_overlap_percentage, arrayList);
            if (!this.items.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("items=", arrayList, this.items);
            }
            Cta cta = this.cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta=", cta, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "CategoryInfo{", "}", null, 56);
        }

        public CategoryInfo() {
            this(null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, 1023, null);
        }

        public CategoryInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, ImageInfoLayoutCard.ItemStyle itemStyle, float f2, @NotNull List<Item> list, Cta cta, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.name = str;
            this.title = str2;
            this.subtitle = str3;
            this.image_id = str4;
            this.secondary_image_id = str5;
            this.image_style = itemStyle;
            this.image_overlap_percentage = f2;
            this.cta = cta;
            this.items = Internal.immutableCopyOf(FirebaseAnalytics.Param.ITEMS, list);
        }
    }
}
