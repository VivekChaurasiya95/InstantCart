package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FlipTextCommunication;", "Lcom/squareup/wire/Message;", "", "", "creative_id", "", "Lcom/swiggy/gandalf/widgets/v2/CompositeMessage;", "message", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getCreative_id", "()Ljava/lang/String;", "Ljava/util/List;", "getMessage", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FlipTextCommunication extends Message {

    @NotNull
    public static final ProtoAdapter<FlipTextCommunication> ADAPTER = new o7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FlipTextCommunication.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FlipTextCommunication", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/flip_text_communication.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String creative_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CompositeMessage#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<CompositeMessage> message;

    public FlipTextCommunication(String str, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static FlipTextCommunication a(FlipTextCommunication flipTextCommunication, List list, ByteString byteString) {
        String str = flipTextCommunication.creative_id;
        flipTextCommunication.getClass();
        return new FlipTextCommunication(str, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FlipTextCommunication)) {
            return false;
        }
        FlipTextCommunication flipTextCommunication = (FlipTextCommunication) obj;
        return Intrinsics.e(unknownFields(), flipTextCommunication.unknownFields()) && Intrinsics.e(this.creative_id, flipTextCommunication.creative_id) && Intrinsics.e(this.message, flipTextCommunication.message);
    }

    @NotNull
    public final String getCreative_id() {
        return this.creative_id;
    }

    @NotNull
    public final List<CompositeMessage> getMessage() {
        return this.message;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.message.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.creative_id);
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
        com.google.android.gms.internal.ads.a.v("creative_id=", Internal.sanitize(this.creative_id), arrayList);
        if (!this.message.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("message=", arrayList, this.message);
        }
        return CollectionsKt.b0(arrayList, ", ", "FlipTextCommunication{", "}", null, 56);
    }

    public FlipTextCommunication() {
        this(null, null, null, 7, null);
    }

    public FlipTextCommunication(@NotNull String str, @NotNull List<CompositeMessage> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.creative_id = str;
        this.message = Internal.immutableCopyOf("message", list);
    }
}
