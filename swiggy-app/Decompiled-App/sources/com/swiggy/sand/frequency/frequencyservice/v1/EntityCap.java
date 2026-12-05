package com.swiggy.sand.frequency.frequencyservice.v1;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0019\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/swiggy/sand/frequency/frequencyservice/v1/EntityCap;", "Lcom/squareup/wire/Message;", "", "", "entity_id", "entity_type", "", "threshold_reached", "", "count", "last_seen_timestamp", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getEntity_id", "()Ljava/lang/String;", "getEntity_type", "Z", "getThreshold_reached", "()Z", "I", "getCount", "()I", "getLast_seen_timestamp", "frequency-service-api"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EntityCap extends Message {

    @NotNull
    public static final ProtoAdapter<EntityCap> ADAPTER = new a(FieldEncoding.LENGTH_DELIMITED, q.a(EntityCap.class), "type.googleapis.com/swiggy.sand.frequency.frequencyservice.v1.EntityCap", Syntax.PROTO_3, null, "swiggy/sand/frequency/frequencyservice/v1/frequency_service.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String entity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String entity_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lastSeenTimestamp", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String last_seen_timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "thresholdReached", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean threshold_reached;

    public /* synthetic */ EntityCap(String str, String str2, boolean z, int i2, String str3, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? false : z, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? "" : str3, (i3 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static EntityCap a(EntityCap entityCap, ByteString byteString) {
        String str = entityCap.entity_id;
        String str2 = entityCap.entity_type;
        boolean z = entityCap.threshold_reached;
        int i2 = entityCap.count;
        String str3 = entityCap.last_seen_timestamp;
        entityCap.getClass();
        return new EntityCap(str, str2, z, i2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntityCap)) {
            return false;
        }
        EntityCap entityCap = (EntityCap) obj;
        return Intrinsics.e(unknownFields(), entityCap.unknownFields()) && Intrinsics.e(this.entity_id, entityCap.entity_id) && Intrinsics.e(this.entity_type, entityCap.entity_type) && this.threshold_reached == entityCap.threshold_reached && this.count == entityCap.count && Intrinsics.e(this.last_seen_timestamp, entityCap.last_seen_timestamp);
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final String getEntity_id() {
        return this.entity_id;
    }

    @NotNull
    public final String getEntity_type() {
        return this.entity_type;
    }

    @NotNull
    public final String getLast_seen_timestamp() {
        return this.last_seen_timestamp;
    }

    public final boolean getThreshold_reached() {
        return this.threshold_reached;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.last_seen_timestamp.hashCode() + l.b(this.count, w.c(w.b(w.b(unknownFields().hashCode() * 37, 37, this.entity_id), 37, this.entity_type), 37, this.threshold_reached), 37);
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
        com.google.android.gms.internal.ads.a.v("entity_id=", Internal.sanitize(this.entity_id), arrayList);
        com.google.android.gms.internal.ads.a.v("entity_type=", Internal.sanitize(this.entity_type), arrayList);
        k.y("threshold_reached=", arrayList, this.threshold_reached);
        k.q(this.count, "count=", arrayList);
        com.google.android.gms.internal.ads.a.v("last_seen_timestamp=", Internal.sanitize(this.last_seen_timestamp), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "EntityCap{", "}", null, 56);
    }

    public EntityCap() {
        this(null, null, false, 0, null, null, 63, null);
    }

    public EntityCap(@NotNull String str, @NotNull String str2, boolean z, int i2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.entity_id = str;
        this.entity_type = str2;
        this.threshold_reached = z;
        this.count = i2;
        this.last_seen_timestamp = str3;
    }
}
