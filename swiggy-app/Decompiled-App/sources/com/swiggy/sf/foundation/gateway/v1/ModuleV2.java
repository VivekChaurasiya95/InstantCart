package com.swiggy.sf.foundation.gateway.v1;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.ugc.rnr.v1.ModuleType;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BS\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/ModuleV2;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/ugc/rnr/v1/ModuleType;", "module_type", "", "heading", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "already_rated", "re_rating_allowed", "", "Lcom/swiggy/sf/foundation/gateway/v1/MetaEntity;", "entities", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/ugc/rnr/v1/ModuleType;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/ugc/rnr/v1/ModuleType;", "getModule_type", "()Lcom/swiggy/ugc/rnr/v1/ModuleType;", "Ljava/lang/String;", "getHeading", "()Ljava/lang/String;", "getDescription", "Z", "getAlready_rated", "()Z", "getRe_rating_allowed", "Ljava/util/List;", "getEntities", "()Ljava/util/List;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ModuleV2 extends Message {

    @NotNull
    public static final ProtoAdapter<ModuleV2> ADAPTER = new t(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ModuleV2.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.ModuleV2", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/ratings_context.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "alreadyRated", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean already_rated;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String description;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.MetaEntity#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<MetaEntity> entities;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String heading;

    @WireField(adapter = "com.swiggy.ugc.rnr.v1.ModuleType#ADAPTER", jsonName = "moduleType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final ModuleType module_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "reRatingAllowed", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final boolean re_rating_allowed;

    public ModuleV2(ModuleType moduleType, String str, String str2, boolean z, boolean z2, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ModuleType.MODULE_TYPE_INVALID.INSTANCE : moduleType, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? false : z2, (i2 & 32) != 0 ? EmptyList.f87280a : list, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static ModuleV2 a(ModuleV2 moduleV2, List list, ByteString byteString) {
        ModuleType moduleType = moduleV2.module_type;
        String str = moduleV2.heading;
        String str2 = moduleV2.description;
        boolean z = moduleV2.already_rated;
        boolean z2 = moduleV2.re_rating_allowed;
        moduleV2.getClass();
        return new ModuleV2(moduleType, str, str2, z, z2, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ModuleV2)) {
            return false;
        }
        ModuleV2 moduleV2 = (ModuleV2) obj;
        return Intrinsics.e(unknownFields(), moduleV2.unknownFields()) && Intrinsics.e(this.module_type, moduleV2.module_type) && Intrinsics.e(this.heading, moduleV2.heading) && Intrinsics.e(this.description, moduleV2.description) && this.already_rated == moduleV2.already_rated && this.re_rating_allowed == moduleV2.re_rating_allowed && Intrinsics.e(this.entities, moduleV2.entities);
    }

    public final boolean getAlready_rated() {
        return this.already_rated;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final List<MetaEntity> getEntities() {
        return this.entities;
    }

    @NotNull
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    public final ModuleType getModule_type() {
        return this.module_type;
    }

    public final boolean getRe_rating_allowed() {
        return this.re_rating_allowed;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.entities.hashCode() + defpackage.w.c(defpackage.w.c(defpackage.w.b(defpackage.w.b((this.module_type.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37, this.heading), 37, this.description), 37, this.already_rated), 37, this.re_rating_allowed);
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
        arrayList.add("module_type=" + this.module_type);
        com.google.android.gms.internal.ads.a.v("heading=", Internal.sanitize(this.heading), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        com.appsflyer.internal.k.y("already_rated=", arrayList, this.already_rated);
        com.appsflyer.internal.k.y("re_rating_allowed=", arrayList, this.re_rating_allowed);
        if (!this.entities.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("entities=", arrayList, this.entities);
        }
        return CollectionsKt.b0(arrayList, ", ", "ModuleV2{", "}", null, 56);
    }

    public ModuleV2() {
        this(null, null, null, false, false, null, null, 127, null);
    }

    public ModuleV2(@NotNull ModuleType moduleType, @NotNull String str, @NotNull String str2, boolean z, boolean z2, @NotNull List<MetaEntity> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.module_type = moduleType;
        this.heading = str;
        this.description = str2;
        this.already_rated = z;
        this.re_rating_allowed = z2;
        this.entities = Internal.immutableCopyOf("entities", list);
    }
}
