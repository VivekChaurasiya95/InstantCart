package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/Quantity;", "Lcom/squareup/wire/Message;", "", "", "value_", "", "unit", "Lokio/ByteString;", "unknownFields", "<init>", "(ILjava/lang/String;Lokio/ByteString;)V", "I", "getValue_", "()I", "Ljava/lang/String;", "getUnit", "()Ljava/lang/String;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Quantity extends Message {

    @NotNull
    public static final ProtoAdapter<Quantity> ADAPTER = new d9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Quantity.class), "type.googleapis.com/swiggy.presentation.food.v2.Quantity", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String unit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", declaredName = "value", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int value_;

    public /* synthetic */ Quantity(int i2, String str, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static Quantity a(Quantity quantity, ByteString byteString) {
        int i2 = quantity.value_;
        String str = quantity.unit;
        quantity.getClass();
        return new Quantity(i2, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Quantity)) {
            return false;
        }
        Quantity quantity = (Quantity) obj;
        return Intrinsics.e(unknownFields(), quantity.unknownFields()) && this.value_ == quantity.value_ && Intrinsics.e(this.unit, quantity.unit);
    }

    @NotNull
    public final String getUnit() {
        return this.unit;
    }

    public final int getValue_() {
        return this.value_;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.unit.hashCode() + androidx.camera.camera2.internal.l.b(this.value_, unknownFields().hashCode() * 37, 37);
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
        com.appsflyer.internal.k.q(this.value_, "value_=", arrayList);
        com.google.android.gms.internal.ads.a.v("unit=", Internal.sanitize(this.unit), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Quantity{", "}", null, 56);
    }

    public Quantity() {
        this(0, null, null, 7, null);
    }

    public Quantity(int i2, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.value_ = i2;
        this.unit = str;
    }
}
