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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0014\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/food/v2/CategoryOrderValueConstraints;", "Lcom/squareup/wire/Message;", "", "", "min_order_icon", "", "min_order_value", "min_order_value_message", "min_order_value_crouton_message", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getMin_order_icon", "()Ljava/lang/String;", "J", "getMin_order_value", "()J", "getMin_order_value_message", "getMin_order_value_crouton_message", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CategoryOrderValueConstraints extends Message {

    @NotNull
    public static final ProtoAdapter<CategoryOrderValueConstraints> ADAPTER = new x0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CategoryOrderValueConstraints.class), "type.googleapis.com/swiggy.presentation.food.v2.CategoryOrderValueConstraints", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "minOrderIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String min_order_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "minOrderValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final long min_order_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "minOrderValueCroutonMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String min_order_value_crouton_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "minOrderValueMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String min_order_value_message;

    public /* synthetic */ CategoryOrderValueConstraints(String str, long j2, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0L : j2, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static CategoryOrderValueConstraints a(CategoryOrderValueConstraints categoryOrderValueConstraints, ByteString byteString) {
        String str = categoryOrderValueConstraints.min_order_icon;
        long j2 = categoryOrderValueConstraints.min_order_value;
        String str2 = categoryOrderValueConstraints.min_order_value_message;
        String str3 = categoryOrderValueConstraints.min_order_value_crouton_message;
        categoryOrderValueConstraints.getClass();
        return new CategoryOrderValueConstraints(str, j2, str2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CategoryOrderValueConstraints)) {
            return false;
        }
        CategoryOrderValueConstraints categoryOrderValueConstraints = (CategoryOrderValueConstraints) obj;
        return Intrinsics.e(unknownFields(), categoryOrderValueConstraints.unknownFields()) && Intrinsics.e(this.min_order_icon, categoryOrderValueConstraints.min_order_icon) && this.min_order_value == categoryOrderValueConstraints.min_order_value && Intrinsics.e(this.min_order_value_message, categoryOrderValueConstraints.min_order_value_message) && Intrinsics.e(this.min_order_value_crouton_message, categoryOrderValueConstraints.min_order_value_crouton_message);
    }

    @NotNull
    public final String getMin_order_icon() {
        return this.min_order_icon;
    }

    public final long getMin_order_value() {
        return this.min_order_value;
    }

    @NotNull
    public final String getMin_order_value_crouton_message() {
        return this.min_order_value_crouton_message;
    }

    @NotNull
    public final String getMin_order_value_message() {
        return this.min_order_value_message;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.min_order_value_crouton_message.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.c(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.min_order_icon), 37, this.min_order_value), 37, this.min_order_value_message);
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
        com.google.android.gms.internal.ads.a.v("min_order_icon=", Internal.sanitize(this.min_order_icon), arrayList);
        com.google.android.gms.internal.ads.a.o(this.min_order_value, "min_order_value=", arrayList);
        com.google.android.gms.internal.ads.a.v("min_order_value_message=", Internal.sanitize(this.min_order_value_message), arrayList);
        com.google.android.gms.internal.ads.a.v("min_order_value_crouton_message=", Internal.sanitize(this.min_order_value_crouton_message), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "CategoryOrderValueConstraints{", "}", null, 56);
    }

    public CategoryOrderValueConstraints() {
        this(null, 0L, null, null, null, 31, null);
    }

    public CategoryOrderValueConstraints(@NotNull String str, long j2, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.min_order_icon = str;
        this.min_order_value = j2;
        this.min_order_value_message = str2;
        this.min_order_value_crouton_message = str3;
    }
}
