package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SwiggyNotPresent;", "Lcom/squareup/wire/Message;", "", "", "swiggy_not_present", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLokio/ByteString;)V", "Z", "getSwiggy_not_present", "()Z", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SwiggyNotPresent extends Message {

    @NotNull
    public static final ProtoAdapter<SwiggyNotPresent> ADAPTER = new xn(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SwiggyNotPresent.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SwiggyNotPresent", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/communication.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "swiggyNotPresent", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean swiggy_not_present;

    public /* synthetic */ SwiggyNotPresent(boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public static SwiggyNotPresent a(SwiggyNotPresent swiggyNotPresent, ByteString byteString) {
        boolean z = swiggyNotPresent.swiggy_not_present;
        swiggyNotPresent.getClass();
        return new SwiggyNotPresent(z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SwiggyNotPresent)) {
            return false;
        }
        SwiggyNotPresent swiggyNotPresent = (SwiggyNotPresent) obj;
        return Intrinsics.e(unknownFields(), swiggyNotPresent.unknownFields()) && this.swiggy_not_present == swiggyNotPresent.swiggy_not_present;
    }

    public final boolean getSwiggy_not_present() {
        return this.swiggy_not_present;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Boolean.hashCode(this.swiggy_not_present) + (unknownFields().hashCode() * 37);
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
        com.appsflyer.internal.k.y("swiggy_not_present=", arrayList, this.swiggy_not_present);
        return CollectionsKt.b0(arrayList, ", ", "SwiggyNotPresent{", "}", null, 56);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SwiggyNotPresent() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public SwiggyNotPresent(boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.swiggy_not_present = z;
    }
}
