package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/Dispositions;", "Lcom/squareup/wire/Message;", "", "", "id", "", "value_", "", "possible_ratings", "Lokio/ByteString;", "unknownFields", "<init>", "(ILjava/lang/String;Ljava/util/List;Lokio/ByteString;)V", "I", "getId", "()I", "Ljava/lang/String;", "getValue_", "()Ljava/lang/String;", "Ljava/util/List;", "getPossible_ratings", "()Ljava/util/List;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Dispositions extends Message {

    @NotNull
    public static final ProtoAdapter<Dispositions> ADAPTER = new f(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Dispositions.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.Dispositions", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/launch_response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "possibleRatings", label = WireField.Label.PACKED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<Integer> possible_ratings;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", declaredName = "value", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String value_;

    public Dispositions(int i2, String str, List list, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? EmptyList.f87280a : list, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static Dispositions a(Dispositions dispositions, ByteString byteString) {
        int i2 = dispositions.id;
        String str = dispositions.value_;
        List<Integer> list = dispositions.possible_ratings;
        dispositions.getClass();
        return new Dispositions(i2, str, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Dispositions)) {
            return false;
        }
        Dispositions dispositions = (Dispositions) obj;
        return Intrinsics.e(unknownFields(), dispositions.unknownFields()) && this.id == dispositions.id && Intrinsics.e(this.value_, dispositions.value_) && Intrinsics.e(this.possible_ratings, dispositions.possible_ratings);
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final List<Integer> getPossible_ratings() {
        return this.possible_ratings;
    }

    @NotNull
    public final String getValue_() {
        return this.value_;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.possible_ratings.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.b(this.id, unknownFields().hashCode() * 37, 37), 37, this.value_);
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
        com.appsflyer.internal.k.q(this.id, "id=", arrayList);
        com.google.android.gms.internal.ads.a.v("value_=", Internal.sanitize(this.value_), arrayList);
        if (!this.possible_ratings.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("possible_ratings=", arrayList, this.possible_ratings);
        }
        return CollectionsKt.b0(arrayList, ", ", "Dispositions{", "}", null, 56);
    }

    public Dispositions() {
        this(0, null, null, null, 15, null);
    }

    public Dispositions(int i2, @NotNull String str, @NotNull List<Integer> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = i2;
        this.value_ = str;
        this.possible_ratings = Internal.immutableCopyOf("possible_ratings", list);
    }
}
