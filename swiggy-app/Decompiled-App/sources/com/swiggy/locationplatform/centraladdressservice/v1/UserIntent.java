package com.swiggy.locationplatform.centraladdressservice.v1;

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
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/UserIntent;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory;", "address_category", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory;Lokio/ByteString;)V", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory;", "getAddress_category", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class UserIntent extends Message {

    @NotNull
    public static final ProtoAdapter<UserIntent> ADAPTER = new h1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(UserIntent.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.UserIntent", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.AddressCategory#ADAPTER", jsonName = "addressCategory", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final AddressCategory address_category;

    public /* synthetic */ UserIntent(AddressCategory addressCategory, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? AddressCategory.ADDRESS_CATEGORY_INVALID.INSTANCE : addressCategory, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public static UserIntent a(UserIntent userIntent, ByteString byteString) {
        AddressCategory addressCategory = userIntent.address_category;
        userIntent.getClass();
        return new UserIntent(addressCategory, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UserIntent)) {
            return false;
        }
        UserIntent userIntent = (UserIntent) obj;
        return Intrinsics.e(unknownFields(), userIntent.unknownFields()) && Intrinsics.e(this.address_category, userIntent.address_category);
    }

    @NotNull
    public final AddressCategory getAddress_category() {
        return this.address_category;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.address_category.hashCode() + (unknownFields().hashCode() * 37);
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
        arrayList.add("address_category=" + this.address_category);
        return CollectionsKt.b0(arrayList, ", ", "UserIntent{", "}", null, 56);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UserIntent() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public UserIntent(@NotNull AddressCategory addressCategory, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.address_category = addressCategory;
    }
}
