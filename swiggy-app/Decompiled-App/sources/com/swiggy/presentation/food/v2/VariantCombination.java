package com.swiggy.presentation.food.v2;

import com.google.firebase.analytics.FirebaseAnalytics;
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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swiggy/presentation/food/v2/VariantCombination;", "Lcom/squareup/wire/Message;", "", "", FirebaseAnalytics.Param.GROUP_ID, "variant_id", "", "is_available", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLokio/ByteString;)V", "Ljava/lang/String;", "getGroup_id", "()Ljava/lang/String;", "getVariant_id", "Z", "()Z", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VariantCombination extends Message {

    @NotNull
    public static final ProtoAdapter<VariantCombination> ADAPTER = new pd(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(VariantCombination.class), "type.googleapis.com/swiggy.presentation.food.v2.VariantCombination", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "groupId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String group_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isAvailable", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean is_available;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "variantId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String variant_id;

    public /* synthetic */ VariantCombination(String str, String str2, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static VariantCombination a(VariantCombination variantCombination, ByteString byteString) {
        String str = variantCombination.group_id;
        String str2 = variantCombination.variant_id;
        boolean z = variantCombination.is_available;
        variantCombination.getClass();
        return new VariantCombination(str, str2, z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VariantCombination)) {
            return false;
        }
        VariantCombination variantCombination = (VariantCombination) obj;
        return Intrinsics.e(unknownFields(), variantCombination.unknownFields()) && Intrinsics.e(this.group_id, variantCombination.group_id) && Intrinsics.e(this.variant_id, variantCombination.variant_id) && this.is_available == variantCombination.is_available;
    }

    @NotNull
    public final String getGroup_id() {
        return this.group_id;
    }

    @NotNull
    public final String getVariant_id() {
        return this.variant_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Boolean.hashCode(this.is_available) + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.group_id), 37, this.variant_id);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_available, reason: from getter */
    public final boolean getIs_available() {
        return this.is_available;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("group_id=", Internal.sanitize(this.group_id), arrayList);
        com.google.android.gms.internal.ads.a.v("variant_id=", Internal.sanitize(this.variant_id), arrayList);
        com.appsflyer.internal.k.y("is_available=", arrayList, this.is_available);
        return CollectionsKt.b0(arrayList, ", ", "VariantCombination{", "}", null, 56);
    }

    public VariantCombination() {
        this(null, null, false, null, 15, null);
    }

    public VariantCombination(@NotNull String str, @NotNull String str2, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.group_id = str;
        this.variant_id = str2;
        this.is_available = z;
    }
}
