package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bo\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b!\u0010\u0016R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CollectionMasthead;", "Lcom/squareup/wire/Message;", "", "", "collection_id", EntityTileTextContainer.TITLE, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "image_id", "aspect_ratio", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/CollectionMastheadType;", "type", "count", "Lcom/swiggy/gandalf/widgets/v2/NavBarConfig;", "nav_bar_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/CollectionMastheadType;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/NavBarConfig;Lokio/ByteString;)V", "Ljava/lang/String;", "getCollection_id", "()Ljava/lang/String;", "getTitle", "getDescription", "getImage_id", "getAspect_ratio", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/CollectionMastheadType;", "getType", "()Lcom/swiggy/gandalf/widgets/v2/CollectionMastheadType;", "getCount", "Lcom/swiggy/gandalf/widgets/v2/NavBarConfig;", "getNav_bar_config", "()Lcom/swiggy/gandalf/widgets/v2/NavBarConfig;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CollectionMasthead extends Message {

    @NotNull
    public static final ProtoAdapter<CollectionMasthead> ADAPTER = new s3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CollectionMasthead.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CollectionMasthead", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/collection_masthead.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "aspectRatio", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String aspect_ratio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "collectionId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String collection_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String count;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.NavBarConfig#ADAPTER", jsonName = "navBarConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final NavBarConfig nav_bar_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CollectionMastheadType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final CollectionMastheadType type;

    public /* synthetic */ CollectionMasthead(String str, String str2, String str3, String str4, String str5, Cta cta, CollectionMastheadType collectionMastheadType, String str6, NavBarConfig navBarConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? null : cta, (i2 & 64) != 0 ? CollectionMastheadType.COLLECTION_MASTHEAD_TYPE_INVALID.INSTANCE : collectionMastheadType, (i2 & 128) != 0 ? "" : str6, (i2 & 256) != 0 ? null : navBarConfig, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static CollectionMasthead a(CollectionMasthead collectionMasthead, Cta cta, NavBarConfig navBarConfig, ByteString byteString) {
        String str = collectionMasthead.collection_id;
        String str2 = collectionMasthead.title;
        String str3 = collectionMasthead.description;
        String str4 = collectionMasthead.image_id;
        String str5 = collectionMasthead.aspect_ratio;
        CollectionMastheadType collectionMastheadType = collectionMasthead.type;
        String str6 = collectionMasthead.count;
        collectionMasthead.getClass();
        return new CollectionMasthead(str, str2, str3, str4, str5, cta, collectionMastheadType, str6, navBarConfig, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CollectionMasthead)) {
            return false;
        }
        CollectionMasthead collectionMasthead = (CollectionMasthead) obj;
        return Intrinsics.e(unknownFields(), collectionMasthead.unknownFields()) && Intrinsics.e(this.collection_id, collectionMasthead.collection_id) && Intrinsics.e(this.title, collectionMasthead.title) && Intrinsics.e(this.description, collectionMasthead.description) && Intrinsics.e(this.image_id, collectionMasthead.image_id) && Intrinsics.e(this.aspect_ratio, collectionMasthead.aspect_ratio) && Intrinsics.e(this.cta, collectionMasthead.cta) && Intrinsics.e(this.type, collectionMasthead.type) && Intrinsics.e(this.count, collectionMasthead.count) && Intrinsics.e(this.nav_bar_config, collectionMasthead.nav_bar_config);
    }

    @NotNull
    public final String getAspect_ratio() {
        return this.aspect_ratio;
    }

    @NotNull
    public final String getCollection_id() {
        return this.collection_id;
    }

    @NotNull
    public final String getCount() {
        return this.count;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    public final NavBarConfig getNav_bar_config() {
        return this.nav_bar_config;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final CollectionMastheadType getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.collection_id), 37, this.title), 37, this.description), 37, this.image_id), 37, this.aspect_ratio);
        Cta cta = this.cta;
        int iB2 = defpackage.w.b((this.type.hashCode() + ((iB + (cta != null ? cta.hashCode() : 0)) * 37)) * 37, 37, this.count);
        NavBarConfig navBarConfig = this.nav_bar_config;
        int iHashCode = iB2 + (navBarConfig != null ? navBarConfig.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("collection_id=", Internal.sanitize(this.collection_id), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("aspect_ratio=", Internal.sanitize(this.aspect_ratio), arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        arrayList.add("type=" + this.type);
        com.google.android.gms.internal.ads.a.v("count=", Internal.sanitize(this.count), arrayList);
        NavBarConfig navBarConfig = this.nav_bar_config;
        if (navBarConfig != null) {
            arrayList.add("nav_bar_config=" + navBarConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "CollectionMasthead{", "}", null, 56);
    }

    public CollectionMasthead() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public CollectionMasthead(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, Cta cta, @NotNull CollectionMastheadType collectionMastheadType, @NotNull String str6, NavBarConfig navBarConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.collection_id = str;
        this.title = str2;
        this.description = str3;
        this.image_id = str4;
        this.aspect_ratio = str5;
        this.cta = cta;
        this.type = collectionMastheadType;
        this.count = str6;
        this.nav_bar_config = navBarConfig;
    }
}
