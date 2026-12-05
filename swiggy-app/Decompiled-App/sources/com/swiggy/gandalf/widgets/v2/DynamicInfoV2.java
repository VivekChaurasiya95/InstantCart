package com.swiggy.gandalf.widgets.v2;

import com.payu.threeDS2.constants.PayU3DS2Constants;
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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/DynamicInfoV2;", "Lcom/squareup/wire/Message;", "", "", PayU3DS2Constants.KEY, "Lcom/swiggy/gandalf/widgets/v2/DynamicValue;", "dynamic_value", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/DynamicValue;Lokio/ByteString;)V", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/DynamicValue;", "getDynamic_value", "()Lcom/swiggy/gandalf/widgets/v2/DynamicValue;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DynamicInfoV2 extends Message {

    @NotNull
    public static final ProtoAdapter<DynamicInfoV2> ADAPTER = new a6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DynamicInfoV2.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.DynamicInfoV2", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/dynamic_data.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicValue#ADAPTER", jsonName = "dynamicValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final DynamicValue dynamic_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String key;

    public /* synthetic */ DynamicInfoV2(String str, DynamicValue dynamicValue, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : dynamicValue, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static DynamicInfoV2 a(DynamicInfoV2 dynamicInfoV2, DynamicValue dynamicValue, ByteString byteString) {
        String str = dynamicInfoV2.key;
        dynamicInfoV2.getClass();
        return new DynamicInfoV2(str, dynamicValue, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DynamicInfoV2)) {
            return false;
        }
        DynamicInfoV2 dynamicInfoV2 = (DynamicInfoV2) obj;
        return Intrinsics.e(unknownFields(), dynamicInfoV2.unknownFields()) && Intrinsics.e(this.key, dynamicInfoV2.key) && Intrinsics.e(this.dynamic_value, dynamicInfoV2.dynamic_value);
    }

    public final DynamicValue getDynamic_value() {
        return this.dynamic_value;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.key);
        DynamicValue dynamicValue = this.dynamic_value;
        int iHashCode = iB + (dynamicValue != null ? dynamicValue.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("key=", Internal.sanitize(this.key), arrayList);
        DynamicValue dynamicValue = this.dynamic_value;
        if (dynamicValue != null) {
            arrayList.add("dynamic_value=" + dynamicValue);
        }
        return CollectionsKt.b0(arrayList, ", ", "DynamicInfoV2{", "}", null, 56);
    }

    public DynamicInfoV2() {
        this(null, null, null, 7, null);
    }

    public DynamicInfoV2(@NotNull String str, DynamicValue dynamicValue, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.key = str;
        this.dynamic_value = dynamicValue;
    }
}
