package com.swiggy.ugc.rnr.v1;

import androidx.camera.camera2.internal.l;
import com.google.type.Money;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import defpackage.w;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001f BQ\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/Entity;", "Lcom/squareup/wire/Message;", "", "", "entity_id", "Lcom/swiggy/ugc/rnr/v1/Entity$EntityType;", "entity_type", "entity_name", "entity_icon", "Lcom/swiggy/ugc/rnr/v1/Entity$InstamartInfo;", "instamart_info", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition;", "rating_disposition", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/ugc/rnr/v1/Entity$EntityType;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/ugc/rnr/v1/Entity$InstamartInfo;Lcom/swiggy/ugc/rnr/v1/RatingDisposition;Lokio/ByteString;)V", "Ljava/lang/String;", "getEntity_id", "()Ljava/lang/String;", "Lcom/swiggy/ugc/rnr/v1/Entity$EntityType;", "getEntity_type", "()Lcom/swiggy/ugc/rnr/v1/Entity$EntityType;", "getEntity_name", "getEntity_icon", "Lcom/swiggy/ugc/rnr/v1/Entity$InstamartInfo;", "getInstamart_info", "()Lcom/swiggy/ugc/rnr/v1/Entity$InstamartInfo;", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition;", "getRating_disposition", "()Lcom/swiggy/ugc/rnr/v1/RatingDisposition;", "EntityType", "InstamartInfo", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Entity extends Message {

    @NotNull
    public static final ProtoAdapter<Entity> ADAPTER = new a(FieldEncoding.LENGTH_DELIMITED, q.a(Entity.class), "type.googleapis.com/swiggy.ugc.rnr.v1.Entity", Syntax.PROTO_3, null, "swiggy/ugc/rnr/v1/rnr_context.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String entity_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String entity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String entity_name;

    @WireField(adapter = "com.swiggy.ugc.rnr.v1.Entity$EntityType#ADAPTER", jsonName = "entityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final EntityType entity_type;

    @WireField(adapter = "com.swiggy.ugc.rnr.v1.Entity$InstamartInfo#ADAPTER", jsonName = "instamartInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final InstamartInfo instamart_info;

    @WireField(adapter = "com.swiggy.ugc.rnr.v1.RatingDisposition#ADAPTER", jsonName = "ratingDisposition", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final RatingDisposition rating_disposition;

    public /* synthetic */ Entity(String str, EntityType entityType, String str2, String str3, InstamartInfo instamartInfo, RatingDisposition ratingDisposition, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EntityType.ENTITY_TYPE_INVALID.INSTANCE : entityType, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? null : instamartInfo, (i2 & 32) != 0 ? null : ratingDisposition, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static Entity a(Entity entity, InstamartInfo instamartInfo, RatingDisposition ratingDisposition, ByteString byteString) {
        String str = entity.entity_id;
        EntityType entityType = entity.entity_type;
        String str2 = entity.entity_name;
        String str3 = entity.entity_icon;
        entity.getClass();
        return new Entity(str, entityType, str2, str3, instamartInfo, ratingDisposition, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Entity)) {
            return false;
        }
        Entity entity = (Entity) obj;
        return Intrinsics.e(unknownFields(), entity.unknownFields()) && Intrinsics.e(this.entity_id, entity.entity_id) && Intrinsics.e(this.entity_type, entity.entity_type) && Intrinsics.e(this.entity_name, entity.entity_name) && Intrinsics.e(this.entity_icon, entity.entity_icon) && Intrinsics.e(this.instamart_info, entity.instamart_info) && Intrinsics.e(this.rating_disposition, entity.rating_disposition);
    }

    @NotNull
    public final String getEntity_icon() {
        return this.entity_icon;
    }

    @NotNull
    public final String getEntity_id() {
        return this.entity_id;
    }

    @NotNull
    public final String getEntity_name() {
        return this.entity_name;
    }

    @NotNull
    public final EntityType getEntity_type() {
        return this.entity_type;
    }

    public final InstamartInfo getInstamart_info() {
        return this.instamart_info;
    }

    public final RatingDisposition getRating_disposition() {
        return this.rating_disposition;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = w.b(w.b((this.entity_type.hashCode() + w.b(unknownFields().hashCode() * 37, 37, this.entity_id)) * 37, 37, this.entity_name), 37, this.entity_icon);
        InstamartInfo instamartInfo = this.instamart_info;
        int iHashCode = (iB + (instamartInfo != null ? instamartInfo.hashCode() : 0)) * 37;
        RatingDisposition ratingDisposition = this.rating_disposition;
        int iHashCode2 = iHashCode + (ratingDisposition != null ? ratingDisposition.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("entity_id=", Internal.sanitize(this.entity_id), arrayList);
        arrayList.add("entity_type=" + this.entity_type);
        com.google.android.gms.internal.ads.a.v("entity_name=", Internal.sanitize(this.entity_name), arrayList);
        com.google.android.gms.internal.ads.a.v("entity_icon=", Internal.sanitize(this.entity_icon), arrayList);
        InstamartInfo instamartInfo = this.instamart_info;
        if (instamartInfo != null) {
            arrayList.add("instamart_info=" + instamartInfo);
        }
        RatingDisposition ratingDisposition = this.rating_disposition;
        if (ratingDisposition != null) {
            arrayList.add("rating_disposition=" + ratingDisposition);
        }
        return CollectionsKt.b0(arrayList, ", ", "Entity{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000b\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\n\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/Entity$EntityType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ENTITY_TYPE_INVALID", "ENTITY_TYPE_RESTAURANT", "ENTITY_TYPE_ITEM", "ENTITY_TYPE_DE", "ENTITY_TYPE_SKU", "ENTITY_TYPE_SPIN", "ENTITY_TYPE_PRODUCT", "ENTITY_TYPE_PARENT_PRODUCT", "ENTITY_TYPE_ITEM_PARENT", "Unrecognized", "Companion", "Lcom/swiggy/ugc/rnr/v1/Entity$EntityType$ENTITY_TYPE_DE;", "Lcom/swiggy/ugc/rnr/v1/Entity$EntityType$ENTITY_TYPE_INVALID;", "Lcom/swiggy/ugc/rnr/v1/Entity$EntityType$ENTITY_TYPE_ITEM;", "Lcom/swiggy/ugc/rnr/v1/Entity$EntityType$ENTITY_TYPE_ITEM_PARENT;", "Lcom/swiggy/ugc/rnr/v1/Entity$EntityType$ENTITY_TYPE_PARENT_PRODUCT;", "Lcom/swiggy/ugc/rnr/v1/Entity$EntityType$ENTITY_TYPE_PRODUCT;", "Lcom/swiggy/ugc/rnr/v1/Entity$EntityType$ENTITY_TYPE_RESTAURANT;", "Lcom/swiggy/ugc/rnr/v1/Entity$EntityType$ENTITY_TYPE_SKU;", "Lcom/swiggy/ugc/rnr/v1/Entity$EntityType$ENTITY_TYPE_SPIN;", "Lcom/swiggy/ugc/rnr/v1/Entity$EntityType$Unrecognized;", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class EntityType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<EntityType> ADAPTER = new b(q.a(EntityType.class), Syntax.PROTO_3, ENTITY_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27166a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/Entity$EntityType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/ugc/rnr/v1/Entity$EntityType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static EntityType a(int i2) {
                switch (i2) {
                    case 0:
                        return ENTITY_TYPE_INVALID.INSTANCE;
                    case 1:
                        return ENTITY_TYPE_RESTAURANT.INSTANCE;
                    case 2:
                        return ENTITY_TYPE_ITEM.INSTANCE;
                    case 3:
                        return ENTITY_TYPE_DE.INSTANCE;
                    case 4:
                        return ENTITY_TYPE_SKU.INSTANCE;
                    case 5:
                        return ENTITY_TYPE_SPIN.INSTANCE;
                    case 6:
                        return ENTITY_TYPE_PRODUCT.INSTANCE;
                    case 7:
                        return ENTITY_TYPE_PARENT_PRODUCT.INSTANCE;
                    case 8:
                        return ENTITY_TYPE_ITEM_PARENT.INSTANCE;
                    default:
                        return new Unrecognized(i2);
                }
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/Entity$EntityType$ENTITY_TYPE_DE;", "Lcom/swiggy/ugc/rnr/v1/Entity$EntityType;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ENTITY_TYPE_DE extends EntityType {

            @NotNull
            public static final ENTITY_TYPE_DE INSTANCE = new ENTITY_TYPE_DE();

            private ENTITY_TYPE_DE() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ENTITY_TYPE_DE);
            }

            public final int hashCode() {
                return 2025215713;
            }

            public final String toString() {
                return "ENTITY_TYPE_DE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/Entity$EntityType$ENTITY_TYPE_INVALID;", "Lcom/swiggy/ugc/rnr/v1/Entity$EntityType;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ENTITY_TYPE_INVALID extends EntityType {

            @NotNull
            public static final ENTITY_TYPE_INVALID INSTANCE = new ENTITY_TYPE_INVALID();

            private ENTITY_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ENTITY_TYPE_INVALID);
            }

            public final int hashCode() {
                return -428397705;
            }

            public final String toString() {
                return "ENTITY_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/Entity$EntityType$ENTITY_TYPE_ITEM;", "Lcom/swiggy/ugc/rnr/v1/Entity$EntityType;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ENTITY_TYPE_ITEM extends EntityType {

            @NotNull
            public static final ENTITY_TYPE_ITEM INSTANCE = new ENTITY_TYPE_ITEM();

            private ENTITY_TYPE_ITEM() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ENTITY_TYPE_ITEM);
            }

            public final int hashCode() {
                return 612280691;
            }

            public final String toString() {
                return "ENTITY_TYPE_ITEM";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/Entity$EntityType$ENTITY_TYPE_ITEM_PARENT;", "Lcom/swiggy/ugc/rnr/v1/Entity$EntityType;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ENTITY_TYPE_ITEM_PARENT extends EntityType {

            @NotNull
            public static final ENTITY_TYPE_ITEM_PARENT INSTANCE = new ENTITY_TYPE_ITEM_PARENT();

            private ENTITY_TYPE_ITEM_PARENT() {
                super(8, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ENTITY_TYPE_ITEM_PARENT);
            }

            public final int hashCode() {
                return -264873738;
            }

            public final String toString() {
                return "ENTITY_TYPE_ITEM_PARENT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/Entity$EntityType$ENTITY_TYPE_PARENT_PRODUCT;", "Lcom/swiggy/ugc/rnr/v1/Entity$EntityType;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ENTITY_TYPE_PARENT_PRODUCT extends EntityType {

            @NotNull
            public static final ENTITY_TYPE_PARENT_PRODUCT INSTANCE = new ENTITY_TYPE_PARENT_PRODUCT();

            private ENTITY_TYPE_PARENT_PRODUCT() {
                super(7, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ENTITY_TYPE_PARENT_PRODUCT);
            }

            public final int hashCode() {
                return -340758374;
            }

            public final String toString() {
                return "ENTITY_TYPE_PARENT_PRODUCT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/Entity$EntityType$ENTITY_TYPE_PRODUCT;", "Lcom/swiggy/ugc/rnr/v1/Entity$EntityType;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ENTITY_TYPE_PRODUCT extends EntityType {

            @NotNull
            public static final ENTITY_TYPE_PRODUCT INSTANCE = new ENTITY_TYPE_PRODUCT();

            private ENTITY_TYPE_PRODUCT() {
                super(6, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ENTITY_TYPE_PRODUCT);
            }

            public final int hashCode() {
                return 1597310575;
            }

            public final String toString() {
                return "ENTITY_TYPE_PRODUCT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/Entity$EntityType$ENTITY_TYPE_RESTAURANT;", "Lcom/swiggy/ugc/rnr/v1/Entity$EntityType;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ENTITY_TYPE_RESTAURANT extends EntityType {

            @NotNull
            public static final ENTITY_TYPE_RESTAURANT INSTANCE = new ENTITY_TYPE_RESTAURANT();

            private ENTITY_TYPE_RESTAURANT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ENTITY_TYPE_RESTAURANT);
            }

            public final int hashCode() {
                return -1988745827;
            }

            public final String toString() {
                return "ENTITY_TYPE_RESTAURANT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/Entity$EntityType$ENTITY_TYPE_SKU;", "Lcom/swiggy/ugc/rnr/v1/Entity$EntityType;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ENTITY_TYPE_SKU extends EntityType {

            @NotNull
            public static final ENTITY_TYPE_SKU INSTANCE = new ENTITY_TYPE_SKU();

            private ENTITY_TYPE_SKU() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ENTITY_TYPE_SKU);
            }

            public final int hashCode() {
                return -1642807651;
            }

            public final String toString() {
                return "ENTITY_TYPE_SKU";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/Entity$EntityType$ENTITY_TYPE_SPIN;", "Lcom/swiggy/ugc/rnr/v1/Entity$EntityType;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ENTITY_TYPE_SPIN extends EntityType {

            @NotNull
            public static final ENTITY_TYPE_SPIN INSTANCE = new ENTITY_TYPE_SPIN();

            private ENTITY_TYPE_SPIN() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ENTITY_TYPE_SPIN);
            }

            public final int hashCode() {
                return 612574882;
            }

            public final String toString() {
                return "ENTITY_TYPE_SPIN";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/Entity$EntityType$Unrecognized;", "Lcom/swiggy/ugc/rnr/v1/Entity$EntityType;", "", "value", "<init>", "(I)V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends EntityType {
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

            @Override // com.swiggy.ugc.rnr.v1.Entity.EntityType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27166a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private EntityType(int i2) {
            this.f27166a = i2;
        }

        @NotNull
        public static final EntityType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27166a() {
            return this.f27166a;
        }

        public /* synthetic */ EntityType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/Entity$InstamartInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/google/type/Money;", "amount", "", "quantity", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "product_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/google/type/Money;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/google/type/Money;", "getAmount", "()Lcom/google/type/Money;", "Ljava/lang/String;", "getQuantity", "()Ljava/lang/String;", "getText", "getProduct_id", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class InstamartInfo extends Message {

        @NotNull
        public static final ProtoAdapter<InstamartInfo> ADAPTER = new c(FieldEncoding.LENGTH_DELIMITED, q.a(InstamartInfo.class), "type.googleapis.com/swiggy.ugc.rnr.v1.Entity.InstamartInfo", Syntax.PROTO_3, null, "swiggy/ugc/rnr/v1/rnr_context.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.google.type.Money#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Money amount;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "productId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String product_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String quantity;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String text;

        public /* synthetic */ InstamartInfo(Money money, String str, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : money, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static InstamartInfo a(InstamartInfo instamartInfo, Money money, ByteString byteString) {
            String str = instamartInfo.quantity;
            String str2 = instamartInfo.text;
            String str3 = instamartInfo.product_id;
            instamartInfo.getClass();
            return new InstamartInfo(money, str, str2, str3, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof InstamartInfo)) {
                return false;
            }
            InstamartInfo instamartInfo = (InstamartInfo) obj;
            return Intrinsics.e(unknownFields(), instamartInfo.unknownFields()) && Intrinsics.e(this.amount, instamartInfo.amount) && Intrinsics.e(this.quantity, instamartInfo.quantity) && Intrinsics.e(this.text, instamartInfo.text) && Intrinsics.e(this.product_id, instamartInfo.product_id);
        }

        public final Money getAmount() {
            return this.amount;
        }

        @NotNull
        public final String getProduct_id() {
            return this.product_id;
        }

        @NotNull
        public final String getQuantity() {
            return this.quantity;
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
            int iHashCode = unknownFields().hashCode() * 37;
            Money money = this.amount;
            int iHashCode2 = this.product_id.hashCode() + w.b(w.b((iHashCode + (money != null ? money.hashCode() : 0)) * 37, 37, this.quantity), 37, this.text);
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
            Money money = this.amount;
            if (money != null) {
                com.google.android.gms.internal.ads.a.q("amount=", money, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("quantity=", Internal.sanitize(this.quantity), arrayList);
            com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
            com.google.android.gms.internal.ads.a.v("product_id=", Internal.sanitize(this.product_id), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "InstamartInfo{", "}", null, 56);
        }

        public InstamartInfo() {
            this(null, null, null, null, null, 31, null);
        }

        public InstamartInfo(Money money, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.amount = money;
            this.quantity = str;
            this.text = str2;
            this.product_id = str3;
        }
    }

    public Entity() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public Entity(@NotNull String str, @NotNull EntityType entityType, @NotNull String str2, @NotNull String str3, InstamartInfo instamartInfo, RatingDisposition ratingDisposition, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.entity_id = str;
        this.entity_type = entityType;
        this.entity_name = str2;
        this.entity_icon = str3;
        this.instamart_info = instamartInfo;
        this.rating_disposition = ratingDisposition;
    }
}
