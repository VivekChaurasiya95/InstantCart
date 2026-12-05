package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B_\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001a\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/RatingDispositions;", "Lcom/squareup/wire/Message;", "", "", "type_id", "", "type", EntityTileTextContainer.TITLE, "", "disposition_title", "empty_action_title", "", "Lcom/swiggy/sf/foundation/gateway/v1/Dispositions;", "dispositions", "Lokio/ByteString;", "unknownFields", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;Lokio/ByteString;)V", "I", "getType_id", "()I", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "getTitle", "getEmpty_action_title", "Ljava/util/Map;", "getDisposition_title", "()Ljava/util/Map;", "Ljava/util/List;", "getDispositions", "()Ljava/util/List;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RatingDispositions extends Message {

    @NotNull
    public static final ProtoAdapter<RatingDispositions> ADAPTER = new k0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RatingDispositions.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "dispositionTitle", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 3, tag = 4)
    @NotNull
    private final Map<String, String> disposition_title;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.Dispositions#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<Dispositions> dispositions;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "emptyActionTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String empty_action_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "typeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int type_id;

    public RatingDispositions(int i2, String str, String str2, Map map, String str3, List list, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? kotlin.collections.p0.c() : map, (i3 & 16) != 0 ? "" : str3, (i3 & 32) != 0 ? EmptyList.f87280a : list, (i3 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static RatingDispositions a(RatingDispositions ratingDispositions, List list, ByteString byteString) {
        int i2 = ratingDispositions.type_id;
        String str = ratingDispositions.type;
        String str2 = ratingDispositions.title;
        Map<String, String> map = ratingDispositions.disposition_title;
        String str3 = ratingDispositions.empty_action_title;
        ratingDispositions.getClass();
        return new RatingDispositions(i2, str, str2, map, str3, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RatingDispositions)) {
            return false;
        }
        RatingDispositions ratingDispositions = (RatingDispositions) obj;
        return Intrinsics.e(unknownFields(), ratingDispositions.unknownFields()) && this.type_id == ratingDispositions.type_id && Intrinsics.e(this.type, ratingDispositions.type) && Intrinsics.e(this.title, ratingDispositions.title) && Intrinsics.e(this.disposition_title, ratingDispositions.disposition_title) && Intrinsics.e(this.empty_action_title, ratingDispositions.empty_action_title) && Intrinsics.e(this.dispositions, ratingDispositions.dispositions);
    }

    @NotNull
    public final Map<String, String> getDisposition_title() {
        return this.disposition_title;
    }

    @NotNull
    public final List<Dispositions> getDispositions() {
        return this.dispositions;
    }

    @NotNull
    public final String getEmpty_action_title() {
        return this.empty_action_title;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final int getType_id() {
        return this.type_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.dispositions.hashCode() + defpackage.w.b(androidx.activity.a.d(this.disposition_title, defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.type_id, unknownFields().hashCode() * 37, 37), 37, this.type), 37, this.title), 37), 37, this.empty_action_title);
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
        com.appsflyer.internal.k.q(this.type_id, "type_id=", arrayList);
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        if (!this.disposition_title.isEmpty()) {
            com.swiggy.assure.v1.x0.A("disposition_title=", this.disposition_title, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("empty_action_title=", Internal.sanitize(this.empty_action_title), arrayList);
        if (!this.dispositions.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("dispositions=", arrayList, this.dispositions);
        }
        return CollectionsKt.b0(arrayList, ", ", "RatingDispositions{", "}", null, 56);
    }

    public RatingDispositions() {
        this(0, null, null, null, null, null, null, 127, null);
    }

    public RatingDispositions(int i2, @NotNull String str, @NotNull String str2, @NotNull Map<String, String> map, @NotNull String str3, @NotNull List<Dispositions> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type_id = i2;
        this.type = str;
        this.title = str2;
        this.empty_action_title = str3;
        this.disposition_title = Internal.immutableCopyOf("disposition_title", map);
        this.dispositions = Internal.immutableCopyOf("dispositions", list);
    }
}
