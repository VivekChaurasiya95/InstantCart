package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BU\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/EntityTile;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v1/TileType;", "tile_type", "Lcom/swiggy/presentation/dinersone/v1/TileMediaSection;", "media_section", "Lcom/swiggy/presentation/dinersone/v1/TileCaptionSection;", "caption_section", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics_info", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "", "entity_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v1/TileType;Lcom/swiggy/presentation/dinersone/v1/TileMediaSection;Lcom/swiggy/presentation/dinersone/v1/TileCaptionSection;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v1/TileType;", "getTile_type", "()Lcom/swiggy/presentation/dinersone/v1/TileType;", "Lcom/swiggy/presentation/dinersone/v1/TileMediaSection;", "getMedia_section", "()Lcom/swiggy/presentation/dinersone/v1/TileMediaSection;", "Lcom/swiggy/presentation/dinersone/v1/TileCaptionSection;", "getCaption_section", "()Lcom/swiggy/presentation/dinersone/v1/TileCaptionSection;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics_info", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Ljava/lang/String;", "getEntity_id", "()Ljava/lang/String;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EntityTile extends Message {

    @NotNull
    public static final ProtoAdapter<EntityTile> ADAPTER = new b1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(EntityTile.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.EntityTile", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/entity_tile.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", jsonName = "analyticsInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Analytics analytics_info;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.TileCaptionSection#ADAPTER", jsonName = "captionSection", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final TileCaptionSection caption_section;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String entity_id;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.TileMediaSection#ADAPTER", jsonName = "mediaSection", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TileMediaSection media_section;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.TileType#ADAPTER", jsonName = "tileType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final TileType tile_type;

    public /* synthetic */ EntityTile(TileType tileType, TileMediaSection tileMediaSection, TileCaptionSection tileCaptionSection, Analytics analytics, Cta cta, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? TileType.TILE_TYPE_INVALID.INSTANCE : tileType, (i2 & 2) != 0 ? null : tileMediaSection, (i2 & 4) != 0 ? null : tileCaptionSection, (i2 & 8) != 0 ? null : analytics, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? "" : str, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static EntityTile a(EntityTile entityTile, TileMediaSection tileMediaSection, TileCaptionSection tileCaptionSection, Analytics analytics, Cta cta, ByteString byteString) {
        TileType tileType = entityTile.tile_type;
        String str = entityTile.entity_id;
        entityTile.getClass();
        return new EntityTile(tileType, tileMediaSection, tileCaptionSection, analytics, cta, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntityTile)) {
            return false;
        }
        EntityTile entityTile = (EntityTile) obj;
        return Intrinsics.e(unknownFields(), entityTile.unknownFields()) && Intrinsics.e(this.tile_type, entityTile.tile_type) && Intrinsics.e(this.media_section, entityTile.media_section) && Intrinsics.e(this.caption_section, entityTile.caption_section) && Intrinsics.e(this.analytics_info, entityTile.analytics_info) && Intrinsics.e(this.cta, entityTile.cta) && Intrinsics.e(this.entity_id, entityTile.entity_id);
    }

    public final Analytics getAnalytics_info() {
        return this.analytics_info;
    }

    public final TileCaptionSection getCaption_section() {
        return this.caption_section;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final String getEntity_id() {
        return this.entity_id;
    }

    public final TileMediaSection getMedia_section() {
        return this.media_section;
    }

    @NotNull
    public final TileType getTile_type() {
        return this.tile_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.tile_type.hashCode() + (unknownFields().hashCode() * 37)) * 37;
        TileMediaSection tileMediaSection = this.media_section;
        int iHashCode2 = (iHashCode + (tileMediaSection != null ? tileMediaSection.hashCode() : 0)) * 37;
        TileCaptionSection tileCaptionSection = this.caption_section;
        int iHashCode3 = (iHashCode2 + (tileCaptionSection != null ? tileCaptionSection.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics_info;
        int iHashCode4 = (iHashCode3 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode5 = this.entity_id.hashCode() + ((iHashCode4 + (cta != null ? cta.hashCode() : 0)) * 37);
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
        arrayList.add("tile_type=" + this.tile_type);
        TileMediaSection tileMediaSection = this.media_section;
        if (tileMediaSection != null) {
            arrayList.add("media_section=" + tileMediaSection);
        }
        TileCaptionSection tileCaptionSection = this.caption_section;
        if (tileCaptionSection != null) {
            arrayList.add("caption_section=" + tileCaptionSection);
        }
        Analytics analytics = this.analytics_info;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics_info=", analytics, arrayList);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("entity_id=", Internal.sanitize(this.entity_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "EntityTile{", "}", null, 56);
    }

    public EntityTile() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public EntityTile(@NotNull TileType tileType, TileMediaSection tileMediaSection, TileCaptionSection tileCaptionSection, Analytics analytics, Cta cta, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.tile_type = tileType;
        this.media_section = tileMediaSection;
        this.caption_section = tileCaptionSection;
        this.analytics_info = analytics;
        this.cta = cta;
        this.entity_id = str;
    }
}
