package com.swiggy.locationplatform.addresscorrectionservice.v1;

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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/swiggy/locationplatform/addresscorrectionservice/v1/AddressFieldAccuracy;", "Lcom/squareup/wire/Message;", "", "", "accuracy", "confidence", "", "field_", "Lcom/swiggy/locationplatform/addresscorrectionservice/v1/InaccuracyType;", "type", "Lokio/ByteString;", "unknownFields", "<init>", "(IILjava/lang/String;Lcom/swiggy/locationplatform/addresscorrectionservice/v1/InaccuracyType;Lokio/ByteString;)V", "I", "getAccuracy", "()I", "getConfidence", "Ljava/lang/String;", "getField_", "()Ljava/lang/String;", "Lcom/swiggy/locationplatform/addresscorrectionservice/v1/InaccuracyType;", "getType", "()Lcom/swiggy/locationplatform/addresscorrectionservice/v1/InaccuracyType;", "address-correction-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AddressFieldAccuracy extends Message {

    @NotNull
    public static final ProtoAdapter<AddressFieldAccuracy> ADAPTER = new b(FieldEncoding.LENGTH_DELIMITED, q.a(AddressFieldAccuracy.class), "type.googleapis.com/swiggy.locationplatform.addresscorrectionservice.v1.AddressFieldAccuracy", Syntax.PROTO_3, null, "swiggy/locationplatform/addresscorrectionservice/v1/address_correction_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int accuracy;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int confidence;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", declaredName = "field", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String field_;

    @WireField(adapter = "com.swiggy.locationplatform.addresscorrectionservice.v1.InaccuracyType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final InaccuracyType type;

    public /* synthetic */ AddressFieldAccuracy(int i2, int i3, String str, InaccuracyType inaccuracyType, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? "" : str, (i4 & 8) != 0 ? InaccuracyType.INACCURACY_TYPE_INVALID.INSTANCE : inaccuracyType, (i4 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static AddressFieldAccuracy a(AddressFieldAccuracy addressFieldAccuracy, ByteString byteString) {
        int i2 = addressFieldAccuracy.accuracy;
        int i3 = addressFieldAccuracy.confidence;
        String str = addressFieldAccuracy.field_;
        InaccuracyType inaccuracyType = addressFieldAccuracy.type;
        addressFieldAccuracy.getClass();
        return new AddressFieldAccuracy(i2, i3, str, inaccuracyType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AddressFieldAccuracy)) {
            return false;
        }
        AddressFieldAccuracy addressFieldAccuracy = (AddressFieldAccuracy) obj;
        return Intrinsics.e(unknownFields(), addressFieldAccuracy.unknownFields()) && this.accuracy == addressFieldAccuracy.accuracy && this.confidence == addressFieldAccuracy.confidence && Intrinsics.e(this.field_, addressFieldAccuracy.field_) && Intrinsics.e(this.type, addressFieldAccuracy.type);
    }

    public final int getAccuracy() {
        return this.accuracy;
    }

    public final int getConfidence() {
        return this.confidence;
    }

    @NotNull
    public final String getField_() {
        return this.field_;
    }

    @NotNull
    public final InaccuracyType getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.type.hashCode() + w.b(l.b(this.confidence, l.b(this.accuracy, unknownFields().hashCode() * 37, 37), 37), 37, this.field_);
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
        k.q(this.accuracy, "accuracy=", arrayList);
        k.q(this.confidence, "confidence=", arrayList);
        com.google.android.gms.internal.ads.a.v("field_=", Internal.sanitize(this.field_), arrayList);
        arrayList.add("type=" + this.type);
        return CollectionsKt.b0(arrayList, ", ", "AddressFieldAccuracy{", "}", null, 56);
    }

    public AddressFieldAccuracy() {
        this(0, 0, null, null, null, 31, null);
    }

    public AddressFieldAccuracy(int i2, int i3, @NotNull String str, @NotNull InaccuracyType inaccuracyType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.accuracy = i2;
        this.confidence = i3;
        this.field_ = str;
        this.type = inaccuracyType;
    }
}
