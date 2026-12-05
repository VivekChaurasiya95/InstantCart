package com.google.rpc;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.squareup.wire.AnyMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/google/rpc/Status;", "Lcom/squareup/wire/Message;", "", "", "code", "", "message", "", "Lcom/squareup/wire/AnyMessage;", "details", "Lokio/ByteString;", "unknownFields", "<init>", "(ILjava/lang/String;Ljava/util/List;Lokio/ByteString;)V", "I", "getCode", "()I", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "Ljava/util/List;", "getDetails", "()Ljava/util/List;", "google-types"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Status extends Message {

    @NotNull
    public static final ProtoAdapter<Status> ADAPTER = new a(FieldEncoding.LENGTH_DELIMITED, q.a(Status.class), "type.googleapis.com/google.rpc.Status", Syntax.PROTO_3, null, "google/rpc/status.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int code;

    @WireField(adapter = "com.squareup.wire.AnyMessage#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<AnyMessage> details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String message;

    public Status(int i2, String str, List list, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? EmptyList.f87280a : list, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static Status a(Status status, List list, ByteString byteString) {
        int i2 = status.code;
        String str = status.message;
        status.getClass();
        return new Status(i2, str, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return Intrinsics.e(unknownFields(), status.unknownFields()) && this.code == status.code && Intrinsics.e(this.message, status.message) && Intrinsics.e(this.details, status.details);
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final List<AnyMessage> getDetails() {
        return this.details;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.details.hashCode() + w.b(l.b(this.code, unknownFields().hashCode() * 37, 37), 37, this.message);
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
        k.q(this.code, "code=", arrayList);
        com.google.android.gms.internal.ads.a.v("message=", Internal.sanitize(this.message), arrayList);
        if (!this.details.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("details=", arrayList, this.details);
        }
        return CollectionsKt.b0(arrayList, ", ", "Status{", "}", null, 56);
    }

    public Status() {
        this(0, null, null, null, 15, null);
    }

    public Status(int i2, @NotNull String str, @NotNull List<AnyMessage> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.code = i2;
        this.message = str;
        this.details = Internal.immutableCopyOf("details", list);
    }
}
