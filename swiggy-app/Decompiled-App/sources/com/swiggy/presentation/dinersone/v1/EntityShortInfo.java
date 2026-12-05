package com.swiggy.presentation.dinersone.v1;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.AnimationConfig;
import com.swiggy.gandalf.widgets.v2.Badge;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Rating;
import com.swiggy.gandalf.widgets.v2.Style;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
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
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b.\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0006CDEFGHB\u009f\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010.\u001a\u0004\b/\u00100R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00101\u001a\u0004\b2\u00103R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00104\u001a\u0004\b5\u00106R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00107\u001a\u0004\b8\u00109R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010:\u001a\u0004\b;\u0010<R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010=\u001a\u0004\b>\u0010?R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010@\u001a\u0004\bA\u0010B¨\u0006I"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo;", "Lcom/squareup/wire/Message;", "", "", "name", "Lcom/swiggy/presentation/dinersone/v1/LocationInfo;", "location_info", "Lcom/swiggy/presentation/dinersone/v1/TimingsInfo;", "timings_info", "Lcom/swiggy/presentation/dinersone/v1/ActionButton;", "call_detail", "Lcom/swiggy/gandalf/widgets/v2/Rating;", "ratings_info", "Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$EntityTypeInfo;", "type_info", "Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$EntityInfoStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lcom/swiggy/presentation/dinersone/v1/FavouriteEntity;", "favourite", "Lcom/swiggy/presentation/dinersone/v1/ShareEntity;", FirebaseAnalytics.Event.SHARE, "Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$EntityAttributes;", "entity_attributes", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", EntityTileTextContainer.TITLE, "Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$Callout;", "callout", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/presentation/dinersone/v1/LocationInfo;Lcom/swiggy/presentation/dinersone/v1/TimingsInfo;Lcom/swiggy/presentation/dinersone/v1/ActionButton;Lcom/swiggy/gandalf/widgets/v2/Rating;Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$EntityTypeInfo;Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$EntityInfoStyle;Lcom/swiggy/presentation/dinersone/v1/FavouriteEntity;Lcom/swiggy/presentation/dinersone/v1/ShareEntity;Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$EntityAttributes;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$Callout;Lokio/ByteString;)V", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "Lcom/swiggy/presentation/dinersone/v1/LocationInfo;", "getLocation_info", "()Lcom/swiggy/presentation/dinersone/v1/LocationInfo;", "Lcom/swiggy/presentation/dinersone/v1/TimingsInfo;", "getTimings_info", "()Lcom/swiggy/presentation/dinersone/v1/TimingsInfo;", "Lcom/swiggy/presentation/dinersone/v1/ActionButton;", "getCall_detail", "()Lcom/swiggy/presentation/dinersone/v1/ActionButton;", "Lcom/swiggy/gandalf/widgets/v2/Rating;", "getRatings_info", "()Lcom/swiggy/gandalf/widgets/v2/Rating;", "Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$EntityTypeInfo;", "getType_info", "()Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$EntityTypeInfo;", "Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$EntityInfoStyle;", "getStyle", "()Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$EntityInfoStyle;", "Lcom/swiggy/presentation/dinersone/v1/FavouriteEntity;", "getFavourite", "()Lcom/swiggy/presentation/dinersone/v1/FavouriteEntity;", "Lcom/swiggy/presentation/dinersone/v1/ShareEntity;", "getShare", "()Lcom/swiggy/presentation/dinersone/v1/ShareEntity;", "Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$EntityAttributes;", "getEntity_attributes", "()Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$EntityAttributes;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$Callout;", "getCallout", "()Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$Callout;", "Callout", "EntityInfoStyle", "EntityTypeInfo", "EntityAttributes", "RestaurantEntityAttributes", "EventEntityAttributes", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EntityShortInfo extends Message {

    @NotNull
    public static final ProtoAdapter<EntityShortInfo> ADAPTER = new v0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(EntityShortInfo.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.EntityShortInfo", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.ActionButton#ADAPTER", jsonName = "callDetail", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final ActionButton call_detail;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.EntityShortInfo$Callout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final Callout callout;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.EntityShortInfo$EntityAttributes#ADAPTER", jsonName = "entityAttributes", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final EntityAttributes entity_attributes;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.FavouriteEntity#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final FavouriteEntity favourite;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.LocationInfo#ADAPTER", jsonName = "locationInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final LocationInfo location_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String name;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Rating#ADAPTER", jsonName = "ratingsInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Rating ratings_info;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.ShareEntity#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final ShareEntity share;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.EntityShortInfo$EntityInfoStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final EntityInfoStyle style;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.TimingsInfo#ADAPTER", jsonName = "timingsInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final TimingsInfo timings_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final TextInfo title;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.EntityShortInfo$EntityTypeInfo#ADAPTER", jsonName = "typeInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final EntityTypeInfo type_info;

    public /* synthetic */ EntityShortInfo(String str, LocationInfo locationInfo, TimingsInfo timingsInfo, ActionButton actionButton, Rating rating, EntityTypeInfo entityTypeInfo, EntityInfoStyle entityInfoStyle, FavouriteEntity favouriteEntity, ShareEntity shareEntity, EntityAttributes entityAttributes, TextInfo textInfo, Callout callout, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : locationInfo, (i2 & 4) != 0 ? null : timingsInfo, (i2 & 8) != 0 ? null : actionButton, (i2 & 16) != 0 ? null : rating, (i2 & 32) != 0 ? null : entityTypeInfo, (i2 & 64) != 0 ? null : entityInfoStyle, (i2 & 128) != 0 ? null : favouriteEntity, (i2 & 256) != 0 ? null : shareEntity, (i2 & 512) != 0 ? null : entityAttributes, (i2 & 1024) != 0 ? null : textInfo, (i2 & Barcode.FORMAT_PDF417) == 0 ? callout : null, (i2 & 4096) != 0 ? ByteString.f88811d : byteString);
    }

    public static EntityShortInfo a(EntityShortInfo entityShortInfo, LocationInfo locationInfo, TimingsInfo timingsInfo, ActionButton actionButton, Rating rating, EntityTypeInfo entityTypeInfo, EntityInfoStyle entityInfoStyle, FavouriteEntity favouriteEntity, ShareEntity shareEntity, EntityAttributes entityAttributes, TextInfo textInfo, Callout callout, ByteString byteString) {
        String str = entityShortInfo.name;
        entityShortInfo.getClass();
        return new EntityShortInfo(str, locationInfo, timingsInfo, actionButton, rating, entityTypeInfo, entityInfoStyle, favouriteEntity, shareEntity, entityAttributes, textInfo, callout, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntityShortInfo)) {
            return false;
        }
        EntityShortInfo entityShortInfo = (EntityShortInfo) obj;
        return Intrinsics.e(unknownFields(), entityShortInfo.unknownFields()) && Intrinsics.e(this.name, entityShortInfo.name) && Intrinsics.e(this.location_info, entityShortInfo.location_info) && Intrinsics.e(this.timings_info, entityShortInfo.timings_info) && Intrinsics.e(this.call_detail, entityShortInfo.call_detail) && Intrinsics.e(this.ratings_info, entityShortInfo.ratings_info) && Intrinsics.e(this.type_info, entityShortInfo.type_info) && Intrinsics.e(this.style, entityShortInfo.style) && Intrinsics.e(this.favourite, entityShortInfo.favourite) && Intrinsics.e(this.share, entityShortInfo.share) && Intrinsics.e(this.entity_attributes, entityShortInfo.entity_attributes) && Intrinsics.e(this.title, entityShortInfo.title) && Intrinsics.e(this.callout, entityShortInfo.callout);
    }

    public final ActionButton getCall_detail() {
        return this.call_detail;
    }

    public final Callout getCallout() {
        return this.callout;
    }

    public final EntityAttributes getEntity_attributes() {
        return this.entity_attributes;
    }

    public final FavouriteEntity getFavourite() {
        return this.favourite;
    }

    public final LocationInfo getLocation_info() {
        return this.location_info;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final Rating getRatings_info() {
        return this.ratings_info;
    }

    public final ShareEntity getShare() {
        return this.share;
    }

    public final EntityInfoStyle getStyle() {
        return this.style;
    }

    public final TimingsInfo getTimings_info() {
        return this.timings_info;
    }

    public final TextInfo getTitle() {
        return this.title;
    }

    public final EntityTypeInfo getType_info() {
        return this.type_info;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.name);
        LocationInfo locationInfo = this.location_info;
        int iHashCode = (iB + (locationInfo != null ? locationInfo.hashCode() : 0)) * 37;
        TimingsInfo timingsInfo = this.timings_info;
        int iHashCode2 = (iHashCode + (timingsInfo != null ? timingsInfo.hashCode() : 0)) * 37;
        ActionButton actionButton = this.call_detail;
        int iHashCode3 = (iHashCode2 + (actionButton != null ? actionButton.hashCode() : 0)) * 37;
        Rating rating = this.ratings_info;
        int iHashCode4 = (iHashCode3 + (rating != null ? rating.hashCode() : 0)) * 37;
        EntityTypeInfo entityTypeInfo = this.type_info;
        int iHashCode5 = (iHashCode4 + (entityTypeInfo != null ? entityTypeInfo.hashCode() : 0)) * 37;
        EntityInfoStyle entityInfoStyle = this.style;
        int iHashCode6 = (iHashCode5 + (entityInfoStyle != null ? entityInfoStyle.hashCode() : 0)) * 37;
        FavouriteEntity favouriteEntity = this.favourite;
        int iHashCode7 = (iHashCode6 + (favouriteEntity != null ? favouriteEntity.hashCode() : 0)) * 37;
        ShareEntity shareEntity = this.share;
        int iHashCode8 = (iHashCode7 + (shareEntity != null ? shareEntity.hashCode() : 0)) * 37;
        EntityAttributes entityAttributes = this.entity_attributes;
        int iHashCode9 = (iHashCode8 + (entityAttributes != null ? entityAttributes.hashCode() : 0)) * 37;
        TextInfo textInfo = this.title;
        int iHashCode10 = (iHashCode9 + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        Callout callout = this.callout;
        int iHashCode11 = iHashCode10 + (callout != null ? callout.hashCode() : 0);
        this.hashCode = iHashCode11;
        return iHashCode11;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        LocationInfo locationInfo = this.location_info;
        if (locationInfo != null) {
            arrayList.add("location_info=" + locationInfo);
        }
        TimingsInfo timingsInfo = this.timings_info;
        if (timingsInfo != null) {
            arrayList.add("timings_info=" + timingsInfo);
        }
        ActionButton actionButton = this.call_detail;
        if (actionButton != null) {
            arrayList.add("call_detail=" + actionButton);
        }
        Rating rating = this.ratings_info;
        if (rating != null) {
            arrayList.add("ratings_info=" + rating);
        }
        EntityTypeInfo entityTypeInfo = this.type_info;
        if (entityTypeInfo != null) {
            arrayList.add("type_info=" + entityTypeInfo);
        }
        EntityInfoStyle entityInfoStyle = this.style;
        if (entityInfoStyle != null) {
            arrayList.add("style=" + entityInfoStyle);
        }
        FavouriteEntity favouriteEntity = this.favourite;
        if (favouriteEntity != null) {
            arrayList.add("favourite=" + favouriteEntity);
        }
        ShareEntity shareEntity = this.share;
        if (shareEntity != null) {
            arrayList.add("share=" + shareEntity);
        }
        EntityAttributes entityAttributes = this.entity_attributes;
        if (entityAttributes != null) {
            arrayList.add("entity_attributes=" + entityAttributes);
        }
        TextInfo textInfo = this.title;
        if (textInfo != null) {
            com.swiggy.gandalf.widgets.v2.h.z("title=", textInfo, arrayList);
        }
        Callout callout = this.callout;
        if (callout != null) {
            arrayList.add("callout=" + callout);
        }
        return CollectionsKt.b0(arrayList, ", ", "EntityShortInfo{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$EventEntityAttributes;", "Lcom/squareup/wire/Message;", "", "", "restaurant_name", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getRestaurant_name", "()Ljava/lang/String;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class EventEntityAttributes extends Message {

        @NotNull
        public static final ProtoAdapter<EventEntityAttributes> ADAPTER = new z0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(EventEntityAttributes.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.EntityShortInfo.EventEntityAttributes", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = EntityTileTextContainer.RX_NAME, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String restaurant_name;

        public /* synthetic */ EventEntityAttributes(String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public static EventEntityAttributes a(EventEntityAttributes eventEntityAttributes, ByteString byteString) {
            String str = eventEntityAttributes.restaurant_name;
            eventEntityAttributes.getClass();
            return new EventEntityAttributes(str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EventEntityAttributes)) {
                return false;
            }
            EventEntityAttributes eventEntityAttributes = (EventEntityAttributes) obj;
            return Intrinsics.e(unknownFields(), eventEntityAttributes.unknownFields()) && Intrinsics.e(this.restaurant_name, eventEntityAttributes.restaurant_name);
        }

        @NotNull
        public final String getRestaurant_name() {
            return this.restaurant_name;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.restaurant_name.hashCode() + (unknownFields().hashCode() * 37);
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
            com.google.android.gms.internal.ads.a.v("restaurant_name=", Internal.sanitize(this.restaurant_name), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "EventEntityAttributes{", "}", null, 56);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public EventEntityAttributes() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public EventEntityAttributes(@NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.restaurant_name = str;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$EntityTypeInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v1/EntityType;", "type", "Lcom/swiggy/presentation/dinersone/v1/RestaurantType;", "restaurant_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v1/EntityType;Lcom/swiggy/presentation/dinersone/v1/RestaurantType;Lokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v1/EntityType;", "getType", "()Lcom/swiggy/presentation/dinersone/v1/EntityType;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantType;", "getRestaurant_type", "()Lcom/swiggy/presentation/dinersone/v1/RestaurantType;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class EntityTypeInfo extends Message {

        @NotNull
        public static final ProtoAdapter<EntityTypeInfo> ADAPTER = new y0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(EntityTypeInfo.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.EntityShortInfo.EntityTypeInfo", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.presentation.dinersone.v1.RestaurantType#ADAPTER", jsonName = "restaurantType", oneofName = "sub_type", schemaIndex = 1, tag = 2)
        private final RestaurantType restaurant_type;

        @WireField(adapter = "com.swiggy.presentation.dinersone.v1.EntityType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final EntityType type;

        public /* synthetic */ EntityTypeInfo(EntityType entityType, RestaurantType restaurantType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? EntityType.ENTITY_TYPE_INVALID.INSTANCE : entityType, (i2 & 2) != 0 ? null : restaurantType, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static EntityTypeInfo a(EntityTypeInfo entityTypeInfo, ByteString byteString) {
            EntityType entityType = entityTypeInfo.type;
            RestaurantType restaurantType = entityTypeInfo.restaurant_type;
            entityTypeInfo.getClass();
            return new EntityTypeInfo(entityType, restaurantType, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EntityTypeInfo)) {
                return false;
            }
            EntityTypeInfo entityTypeInfo = (EntityTypeInfo) obj;
            return Intrinsics.e(unknownFields(), entityTypeInfo.unknownFields()) && Intrinsics.e(this.type, entityTypeInfo.type) && Intrinsics.e(this.restaurant_type, entityTypeInfo.restaurant_type);
        }

        public final RestaurantType getRestaurant_type() {
            return this.restaurant_type;
        }

        @NotNull
        public final EntityType getType() {
            return this.type;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = (this.type.hashCode() + (unknownFields().hashCode() * 37)) * 37;
            RestaurantType restaurantType = this.restaurant_type;
            int iHashCode2 = iHashCode + (restaurantType != null ? restaurantType.hashCode() : 0);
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
            arrayList.add("type=" + this.type);
            RestaurantType restaurantType = this.restaurant_type;
            if (restaurantType != null) {
                arrayList.add("restaurant_type=" + restaurantType);
            }
            return CollectionsKt.b0(arrayList, ", ", "EntityTypeInfo{", "}", null, 56);
        }

        public EntityTypeInfo() {
            this(null, null, null, 7, null);
        }

        public EntityTypeInfo(@NotNull EntityType entityType, RestaurantType restaurantType, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.type = entityType;
            this.restaurant_type = restaurantType;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$EntityAttributes;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$RestaurantEntityAttributes;", "restaurant_entity_attributes", "Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$EventEntityAttributes;", "event_entity_attributes", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$RestaurantEntityAttributes;Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$EventEntityAttributes;Lokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$RestaurantEntityAttributes;", "getRestaurant_entity_attributes", "()Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$RestaurantEntityAttributes;", "Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$EventEntityAttributes;", "getEvent_entity_attributes", "()Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$EventEntityAttributes;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class EntityAttributes extends Message {

        @NotNull
        public static final ProtoAdapter<EntityAttributes> ADAPTER = new w0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(EntityAttributes.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.EntityShortInfo.EntityAttributes", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.presentation.dinersone.v1.EntityShortInfo$EventEntityAttributes#ADAPTER", jsonName = "eventEntityAttributes", oneofName = Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES, schemaIndex = 1, tag = 2)
        private final EventEntityAttributes event_entity_attributes;

        @WireField(adapter = "com.swiggy.presentation.dinersone.v1.EntityShortInfo$RestaurantEntityAttributes#ADAPTER", jsonName = "restaurantEntityAttributes", oneofName = Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES, schemaIndex = 0, tag = 1)
        private final RestaurantEntityAttributes restaurant_entity_attributes;

        public EntityAttributes(RestaurantEntityAttributes restaurantEntityAttributes, EventEntityAttributes eventEntityAttributes, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.restaurant_entity_attributes = restaurantEntityAttributes;
            this.event_entity_attributes = eventEntityAttributes;
            if (Internal.countNonNull(restaurantEntityAttributes, eventEntityAttributes) <= 1) {
                return;
            }
            com.google.gson.internal.c.t("At most one of restaurant_entity_attributes, event_entity_attributes may be non-null");
            throw null;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EntityAttributes)) {
                return false;
            }
            EntityAttributes entityAttributes = (EntityAttributes) obj;
            return Intrinsics.e(unknownFields(), entityAttributes.unknownFields()) && Intrinsics.e(this.restaurant_entity_attributes, entityAttributes.restaurant_entity_attributes) && Intrinsics.e(this.event_entity_attributes, entityAttributes.event_entity_attributes);
        }

        public final EventEntityAttributes getEvent_entity_attributes() {
            return this.event_entity_attributes;
        }

        public final RestaurantEntityAttributes getRestaurant_entity_attributes() {
            return this.restaurant_entity_attributes;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            RestaurantEntityAttributes restaurantEntityAttributes = this.restaurant_entity_attributes;
            int iHashCode2 = (iHashCode + (restaurantEntityAttributes != null ? restaurantEntityAttributes.hashCode() : 0)) * 37;
            EventEntityAttributes eventEntityAttributes = this.event_entity_attributes;
            int iHashCode3 = iHashCode2 + (eventEntityAttributes != null ? eventEntityAttributes.hashCode() : 0);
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
            RestaurantEntityAttributes restaurantEntityAttributes = this.restaurant_entity_attributes;
            if (restaurantEntityAttributes != null) {
                arrayList.add("restaurant_entity_attributes=" + restaurantEntityAttributes);
            }
            EventEntityAttributes eventEntityAttributes = this.event_entity_attributes;
            if (eventEntityAttributes != null) {
                arrayList.add("event_entity_attributes=" + eventEntityAttributes);
            }
            return CollectionsKt.b0(arrayList, ", ", "EntityAttributes{", "}", null, 56);
        }

        public /* synthetic */ EntityAttributes(RestaurantEntityAttributes restaurantEntityAttributes, EventEntityAttributes eventEntityAttributes, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : restaurantEntityAttributes, (i2 & 2) != 0 ? null : eventEntityAttributes, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public EntityAttributes() {
            this(null, null, null, 7, null);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$Callout;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Badge;", "badge", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "info", "", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "animation_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Badge;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Badge;", "getBadge", "()Lcom/swiggy/gandalf/widgets/v2/Badge;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getInfo", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Ljava/lang/String;", "getBackground", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "getAnimation_config", "()Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Callout extends Message {

        @NotNull
        public static final ProtoAdapter<Callout> ADAPTER = new u0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Callout.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.EntityShortInfo.Callout", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AnimationConfig#ADAPTER", jsonName = "animationConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final AnimationConfig animation_config;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String background;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Badge#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Badge badge;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final TextInfo info;

        public /* synthetic */ Callout(Badge badge, TextInfo textInfo, String str, AnimationConfig animationConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : badge, (i2 & 2) != 0 ? null : textInfo, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? null : animationConfig, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static Callout a(Callout callout, Badge badge, TextInfo textInfo, AnimationConfig animationConfig, ByteString byteString) {
            String str = callout.background;
            callout.getClass();
            return new Callout(badge, textInfo, str, animationConfig, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Callout)) {
                return false;
            }
            Callout callout = (Callout) obj;
            return Intrinsics.e(unknownFields(), callout.unknownFields()) && Intrinsics.e(this.badge, callout.badge) && Intrinsics.e(this.info, callout.info) && Intrinsics.e(this.background, callout.background) && Intrinsics.e(this.animation_config, callout.animation_config);
        }

        public final AnimationConfig getAnimation_config() {
            return this.animation_config;
        }

        @NotNull
        public final String getBackground() {
            return this.background;
        }

        public final Badge getBadge() {
            return this.badge;
        }

        public final TextInfo getInfo() {
            return this.info;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            Badge badge = this.badge;
            int iHashCode2 = (iHashCode + (badge != null ? badge.hashCode() : 0)) * 37;
            TextInfo textInfo = this.info;
            int iB = defpackage.w.b((iHashCode2 + (textInfo != null ? textInfo.hashCode() : 0)) * 37, 37, this.background);
            AnimationConfig animationConfig = this.animation_config;
            int iHashCode3 = iB + (animationConfig != null ? animationConfig.hashCode() : 0);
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
            Badge badge = this.badge;
            if (badge != null) {
                arrayList.add("badge=" + badge);
            }
            TextInfo textInfo = this.info;
            if (textInfo != null) {
                com.swiggy.gandalf.widgets.v2.h.z("info=", textInfo, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("background=", Internal.sanitize(this.background), arrayList);
            AnimationConfig animationConfig = this.animation_config;
            if (animationConfig != null) {
                arrayList.add("animation_config=" + animationConfig);
            }
            return CollectionsKt.b0(arrayList, ", ", "Callout{", "}", null, 56);
        }

        public Callout() {
            this(null, null, null, null, null, 31, null);
        }

        public Callout(Badge badge, TextInfo textInfo, @NotNull String str, AnimationConfig animationConfig, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.badge = badge;
            this.info = textInfo;
            this.background = str;
            this.animation_config = animationConfig;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$EntityInfoStyle;", "Lcom/squareup/wire/Message;", "", "", "background_colour", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "corner_radius", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "animation_config", "Lcom/swiggy/gandalf/widgets/v2/Style;", "dimension", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;Lcom/swiggy/gandalf/widgets/v2/Style;Lokio/ByteString;)V", "Ljava/lang/String;", "getBackground_colour", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "getCorner_radius", "()Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "getAnimation_config", "()Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "Lcom/swiggy/gandalf/widgets/v2/Style;", "getDimension", "()Lcom/swiggy/gandalf/widgets/v2/Style;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class EntityInfoStyle extends Message {

        @NotNull
        public static final ProtoAdapter<EntityInfoStyle> ADAPTER = new x0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(EntityInfoStyle.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.EntityShortInfo.EntityInfoStyle", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AnimationConfig#ADAPTER", jsonName = "animationConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final AnimationConfig animation_config;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String background_colour;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$CornerRadius#ADAPTER", jsonName = "cornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final Layout.CornerRadius corner_radius;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Style#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final Style dimension;

        public /* synthetic */ EntityInfoStyle(String str, Layout.CornerRadius cornerRadius, AnimationConfig animationConfig, Style style, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : cornerRadius, (i2 & 4) != 0 ? null : animationConfig, (i2 & 8) != 0 ? null : style, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static EntityInfoStyle a(EntityInfoStyle entityInfoStyle, Layout.CornerRadius cornerRadius, AnimationConfig animationConfig, Style style, ByteString byteString) {
            String str = entityInfoStyle.background_colour;
            entityInfoStyle.getClass();
            return new EntityInfoStyle(str, cornerRadius, animationConfig, style, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EntityInfoStyle)) {
                return false;
            }
            EntityInfoStyle entityInfoStyle = (EntityInfoStyle) obj;
            return Intrinsics.e(unknownFields(), entityInfoStyle.unknownFields()) && Intrinsics.e(this.background_colour, entityInfoStyle.background_colour) && Intrinsics.e(this.corner_radius, entityInfoStyle.corner_radius) && Intrinsics.e(this.animation_config, entityInfoStyle.animation_config) && Intrinsics.e(this.dimension, entityInfoStyle.dimension);
        }

        public final AnimationConfig getAnimation_config() {
            return this.animation_config;
        }

        @NotNull
        public final String getBackground_colour() {
            return this.background_colour;
        }

        public final Layout.CornerRadius getCorner_radius() {
            return this.corner_radius;
        }

        public final Style getDimension() {
            return this.dimension;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.background_colour);
            Layout.CornerRadius cornerRadius = this.corner_radius;
            int iHashCode = (iB + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 37;
            AnimationConfig animationConfig = this.animation_config;
            int iHashCode2 = (iHashCode + (animationConfig != null ? animationConfig.hashCode() : 0)) * 37;
            Style style = this.dimension;
            int iHashCode3 = iHashCode2 + (style != null ? style.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("background_colour=", Internal.sanitize(this.background_colour), arrayList);
            Layout.CornerRadius cornerRadius = this.corner_radius;
            if (cornerRadius != null) {
                arrayList.add("corner_radius=" + cornerRadius);
            }
            AnimationConfig animationConfig = this.animation_config;
            if (animationConfig != null) {
                arrayList.add("animation_config=" + animationConfig);
            }
            Style style = this.dimension;
            if (style != null) {
                arrayList.add("dimension=" + style);
            }
            return CollectionsKt.b0(arrayList, ", ", "EntityInfoStyle{", "}", null, 56);
        }

        public EntityInfoStyle() {
            this(null, null, null, null, null, 31, null);
        }

        public EntityInfoStyle(@NotNull String str, Layout.CornerRadius cornerRadius, AnimationConfig animationConfig, Style style, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.background_colour = str;
            this.corner_radius = cornerRadius;
            this.animation_config = animationConfig;
            this.dimension = style;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bk\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0006\u0010\u0018R\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u001a\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u001a\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u001e\u0010\u0018R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b \u0010!R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$RestaurantEntityAttributes;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v1/Outlets;", "outlets", "", "is_pure_veg", "", "", "cuisines", "cost_for_two", "about", "type", "digital_menu_enabled", "Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "logo", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v1/Outlets;ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/swiggy/presentation/dinersone/v1/LogoCtx;Lokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v1/Outlets;", "getOutlets", "()Lcom/swiggy/presentation/dinersone/v1/Outlets;", "Z", "()Z", "Ljava/lang/String;", "getCost_for_two", "()Ljava/lang/String;", "getAbout", "getType", "getDigital_menu_enabled", "Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "getLogo", "()Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "Ljava/util/List;", "getCuisines", "()Ljava/util/List;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class RestaurantEntityAttributes extends Message {

        @NotNull
        public static final ProtoAdapter<RestaurantEntityAttributes> ADAPTER = new a1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RestaurantEntityAttributes.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.EntityShortInfo.RestaurantEntityAttributes", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String about;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "costForTwo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String cost_for_two;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
        @NotNull
        private final List<String> cuisines;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "digitalMenuEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        private final boolean digital_menu_enabled;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isPureVeg", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final boolean is_pure_veg;

        @WireField(adapter = "com.swiggy.presentation.dinersone.v1.LogoCtx#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final LogoCtx logo;

        @WireField(adapter = "com.swiggy.presentation.dinersone.v1.Outlets#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Outlets outlets;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final String type;

        public RestaurantEntityAttributes(Outlets outlets, boolean z, List list, String str, String str2, String str3, boolean z2, LogoCtx logoCtx, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : outlets, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? "" : str, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? "" : str3, (i2 & 64) != 0 ? false : z2, (i2 & 128) != 0 ? null : logoCtx, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
        }

        public static RestaurantEntityAttributes a(RestaurantEntityAttributes restaurantEntityAttributes, Outlets outlets, LogoCtx logoCtx, ByteString byteString) {
            boolean z = restaurantEntityAttributes.is_pure_veg;
            List<String> list = restaurantEntityAttributes.cuisines;
            String str = restaurantEntityAttributes.cost_for_two;
            String str2 = restaurantEntityAttributes.about;
            String str3 = restaurantEntityAttributes.type;
            boolean z2 = restaurantEntityAttributes.digital_menu_enabled;
            restaurantEntityAttributes.getClass();
            return new RestaurantEntityAttributes(outlets, z, list, str, str2, str3, z2, logoCtx, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RestaurantEntityAttributes)) {
                return false;
            }
            RestaurantEntityAttributes restaurantEntityAttributes = (RestaurantEntityAttributes) obj;
            return Intrinsics.e(unknownFields(), restaurantEntityAttributes.unknownFields()) && Intrinsics.e(this.outlets, restaurantEntityAttributes.outlets) && this.is_pure_veg == restaurantEntityAttributes.is_pure_veg && Intrinsics.e(this.cuisines, restaurantEntityAttributes.cuisines) && Intrinsics.e(this.cost_for_two, restaurantEntityAttributes.cost_for_two) && Intrinsics.e(this.about, restaurantEntityAttributes.about) && Intrinsics.e(this.type, restaurantEntityAttributes.type) && this.digital_menu_enabled == restaurantEntityAttributes.digital_menu_enabled && Intrinsics.e(this.logo, restaurantEntityAttributes.logo);
        }

        @NotNull
        public final String getAbout() {
            return this.about;
        }

        @NotNull
        public final String getCost_for_two() {
            return this.cost_for_two;
        }

        @NotNull
        public final List<String> getCuisines() {
            return this.cuisines;
        }

        public final boolean getDigital_menu_enabled() {
            return this.digital_menu_enabled;
        }

        public final LogoCtx getLogo() {
            return this.logo;
        }

        public final Outlets getOutlets() {
            return this.outlets;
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
            int iHashCode = unknownFields().hashCode() * 37;
            Outlets outlets = this.outlets;
            int iC = defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.d(defpackage.w.c((iHashCode + (outlets != null ? outlets.hashCode() : 0)) * 37, 37, this.is_pure_veg), 37, this.cuisines), 37, this.cost_for_two), 37, this.about), 37, this.type), 37, this.digital_menu_enabled);
            LogoCtx logoCtx = this.logo;
            int iHashCode2 = iC + (logoCtx != null ? logoCtx.hashCode() : 0);
            this.hashCode = iHashCode2;
            return iHashCode2;
        }

        /* JADX INFO: renamed from: is_pure_veg, reason: from getter */
        public final boolean getIs_pure_veg() {
            return this.is_pure_veg;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            Outlets outlets = this.outlets;
            if (outlets != null) {
                arrayList.add("outlets=" + outlets);
            }
            com.appsflyer.internal.k.y("is_pure_veg=", arrayList, this.is_pure_veg);
            if (!this.cuisines.isEmpty()) {
                com.google.android.gms.internal.ads.a.v("cuisines=", Internal.sanitize(this.cuisines), arrayList);
            }
            com.google.android.gms.internal.ads.a.v("cost_for_two=", Internal.sanitize(this.cost_for_two), arrayList);
            com.google.android.gms.internal.ads.a.v("about=", Internal.sanitize(this.about), arrayList);
            com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
            com.appsflyer.internal.k.y("digital_menu_enabled=", arrayList, this.digital_menu_enabled);
            LogoCtx logoCtx = this.logo;
            if (logoCtx != null) {
                arrayList.add("logo=" + logoCtx);
            }
            return CollectionsKt.b0(arrayList, ", ", "RestaurantEntityAttributes{", "}", null, 56);
        }

        public RestaurantEntityAttributes() {
            this(null, false, null, null, null, null, false, null, null, 511, null);
        }

        public RestaurantEntityAttributes(Outlets outlets, boolean z, @NotNull List<String> list, @NotNull String str, @NotNull String str2, @NotNull String str3, boolean z2, LogoCtx logoCtx, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.outlets = outlets;
            this.is_pure_veg = z;
            this.cost_for_two = str;
            this.about = str2;
            this.type = str3;
            this.digital_menu_enabled = z2;
            this.logo = logoCtx;
            this.cuisines = Internal.immutableCopyOf("cuisines", list);
        }
    }

    public EntityShortInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH, null);
    }

    public EntityShortInfo(@NotNull String str, LocationInfo locationInfo, TimingsInfo timingsInfo, ActionButton actionButton, Rating rating, EntityTypeInfo entityTypeInfo, EntityInfoStyle entityInfoStyle, FavouriteEntity favouriteEntity, ShareEntity shareEntity, EntityAttributes entityAttributes, TextInfo textInfo, Callout callout, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = str;
        this.location_info = locationInfo;
        this.timings_info = timingsInfo;
        this.call_detail = actionButton;
        this.ratings_info = rating;
        this.type_info = entityTypeInfo;
        this.style = entityInfoStyle;
        this.favourite = favouriteEntity;
        this.share = shareEntity;
        this.entity_attributes = entityAttributes;
        this.title = textInfo;
        this.callout = callout;
    }
}
