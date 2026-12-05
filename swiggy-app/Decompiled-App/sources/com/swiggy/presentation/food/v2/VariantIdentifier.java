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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/VariantIdentifier;", "Lcom/squareup/wire/Message;", "", "", FirebaseAnalytics.Param.GROUP_ID, "variation_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getGroup_id", "()Ljava/lang/String;", "getVariation_id", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VariantIdentifier extends Message {

    @NotNull
    public static final ProtoAdapter<VariantIdentifier> ADAPTER = new rd(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(VariantIdentifier.class), "type.googleapis.com/swiggy.presentation.food.v2.VariantIdentifier", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "groupId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String group_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "variationId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String variation_id;

    public /* synthetic */ VariantIdentifier(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static VariantIdentifier a(VariantIdentifier variantIdentifier, ByteString byteString) {
        String str = variantIdentifier.group_id;
        String str2 = variantIdentifier.variation_id;
        variantIdentifier.getClass();
        return new VariantIdentifier(str, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VariantIdentifier)) {
            return false;
        }
        VariantIdentifier variantIdentifier = (VariantIdentifier) obj;
        return Intrinsics.e(unknownFields(), variantIdentifier.unknownFields()) && Intrinsics.e(this.group_id, variantIdentifier.group_id) && Intrinsics.e(this.variation_id, variantIdentifier.variation_id);
    }

    @NotNull
    public final String getGroup_id() {
        return this.group_id;
    }

    @NotNull
    public final String getVariation_id() {
        return this.variation_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.variation_id.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.group_id);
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
        com.google.android.gms.internal.ads.a.v("group_id=", Internal.sanitize(this.group_id), arrayList);
        com.google.android.gms.internal.ads.a.v("variation_id=", Internal.sanitize(this.variation_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "VariantIdentifier{", "}", null, 56);
    }

    public VariantIdentifier() {
        this(null, null, null, 7, null);
    }

    public VariantIdentifier(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.group_id = str;
        this.variation_id = str2;
    }
}
