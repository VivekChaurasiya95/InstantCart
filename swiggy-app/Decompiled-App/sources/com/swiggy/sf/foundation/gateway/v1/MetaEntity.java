package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.swiggy.ugc.rnr.v1.Entity;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/MetaEntity;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/ugc/rnr/v1/Entity;", "entity_info", "Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo;", "review_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/ugc/rnr/v1/Entity;Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo;Lokio/ByteString;)V", "Lcom/swiggy/ugc/rnr/v1/Entity;", "getEntity_info", "()Lcom/swiggy/ugc/rnr/v1/Entity;", "Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo;", "getReview_info", "()Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MetaEntity extends Message {

    @NotNull
    public static final ProtoAdapter<MetaEntity> ADAPTER = new r(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MetaEntity.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.MetaEntity", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/ratings_context.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.ugc.rnr.v1.Entity#ADAPTER", jsonName = "entityInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Entity entity_info;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.ReviewInfo#ADAPTER", jsonName = "reviewInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final ReviewInfo review_info;

    public /* synthetic */ MetaEntity(Entity entity, ReviewInfo reviewInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : entity, (i2 & 2) != 0 ? null : reviewInfo, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MetaEntity)) {
            return false;
        }
        MetaEntity metaEntity = (MetaEntity) obj;
        return Intrinsics.e(unknownFields(), metaEntity.unknownFields()) && Intrinsics.e(this.entity_info, metaEntity.entity_info) && Intrinsics.e(this.review_info, metaEntity.review_info);
    }

    public final Entity getEntity_info() {
        return this.entity_info;
    }

    public final ReviewInfo getReview_info() {
        return this.review_info;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Entity entity = this.entity_info;
        int iHashCode2 = (iHashCode + (entity != null ? entity.hashCode() : 0)) * 37;
        ReviewInfo reviewInfo = this.review_info;
        int iHashCode3 = iHashCode2 + (reviewInfo != null ? reviewInfo.hashCode() : 0);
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
        Entity entity = this.entity_info;
        if (entity != null) {
            arrayList.add("entity_info=" + entity);
        }
        ReviewInfo reviewInfo = this.review_info;
        if (reviewInfo != null) {
            arrayList.add("review_info=" + reviewInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "MetaEntity{", "}", null, 56);
    }

    public MetaEntity() {
        this(null, null, null, 7, null);
    }

    public MetaEntity(Entity entity, ReviewInfo reviewInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.entity_info = entity;
        this.review_info = reviewInfo;
    }
}
