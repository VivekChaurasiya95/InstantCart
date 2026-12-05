package com.swiggy.sand.badges.v1;

import com.newrelic.agent.android.util.Constants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/sand/badges/v1/BadgeObject;", "Lcom/squareup/wire/Message;", "", "", "id", "", Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/Map;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Ljava/util/Map;", "getAttributes", "()Ljava/util/Map;", "badges"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BadgeObject extends Message {

    @NotNull
    public static final ProtoAdapter<BadgeObject> ADAPTER = new b(FieldEncoding.LENGTH_DELIMITED, q.a(BadgeObject.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 1, tag = 2)
    @NotNull
    private final Map<String, String> attributes;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    public /* synthetic */ BadgeObject(String str, Map map, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? p0.c() : map, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static BadgeObject a(BadgeObject badgeObject, ByteString byteString) {
        String str = badgeObject.id;
        Map<String, String> map = badgeObject.attributes;
        badgeObject.getClass();
        return new BadgeObject(str, map, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BadgeObject)) {
            return false;
        }
        BadgeObject badgeObject = (BadgeObject) obj;
        return Intrinsics.e(unknownFields(), badgeObject.unknownFields()) && Intrinsics.e(this.id, badgeObject.id) && Intrinsics.e(this.attributes, badgeObject.attributes);
    }

    @NotNull
    public final Map<String, String> getAttributes() {
        return this.attributes;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.attributes.hashCode() + w.b(unknownFields().hashCode() * 37, 37, this.id);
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
        if (!this.attributes.isEmpty()) {
            x0.A(Constants.SessionReplay.URL_ATTRIBUTES_PARAM, this.attributes, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "BadgeObject{", "}", null, 56);
    }

    public BadgeObject() {
        this(null, null, null, 7, null);
    }

    public BadgeObject(@NotNull String str, @NotNull Map<String, String> map, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.attributes = Internal.immutableCopyOf(Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES, map);
    }
}
