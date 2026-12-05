package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.HttpHeaders;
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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/swiggy/presentation/food/v2/DiscountMeta;", "Lcom/squareup/wire/Message;", "", "", "meta", "discount_type", "operation_type", "icon_id", "animation_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getMeta", "()Ljava/lang/String;", "getDiscount_type", "getOperation_type", "getIcon_id", "getAnimation_id", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DiscountMeta extends Message {

    @NotNull
    public static final ProtoAdapter<DiscountMeta> ADAPTER = new s2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DiscountMeta.class), "type.googleapis.com/swiggy.presentation.food.v2.DiscountMeta", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "animationId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String animation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "discountType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String discount_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String icon_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String meta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = HttpHeaders.OPERATION_TYPE, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String operation_type;

    public /* synthetic */ DiscountMeta(String str, String str2, String str3, String str4, String str5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static DiscountMeta a(DiscountMeta discountMeta, ByteString byteString) {
        String str = discountMeta.meta;
        String str2 = discountMeta.discount_type;
        String str3 = discountMeta.operation_type;
        String str4 = discountMeta.icon_id;
        String str5 = discountMeta.animation_id;
        discountMeta.getClass();
        return new DiscountMeta(str, str2, str3, str4, str5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DiscountMeta)) {
            return false;
        }
        DiscountMeta discountMeta = (DiscountMeta) obj;
        return Intrinsics.e(unknownFields(), discountMeta.unknownFields()) && Intrinsics.e(this.meta, discountMeta.meta) && Intrinsics.e(this.discount_type, discountMeta.discount_type) && Intrinsics.e(this.operation_type, discountMeta.operation_type) && Intrinsics.e(this.icon_id, discountMeta.icon_id) && Intrinsics.e(this.animation_id, discountMeta.animation_id);
    }

    @NotNull
    public final String getAnimation_id() {
        return this.animation_id;
    }

    @NotNull
    public final String getDiscount_type() {
        return this.discount_type;
    }

    @NotNull
    public final String getIcon_id() {
        return this.icon_id;
    }

    @NotNull
    public final String getMeta() {
        return this.meta;
    }

    @NotNull
    public final String getOperation_type() {
        return this.operation_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.animation_id.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.meta), 37, this.discount_type), 37, this.operation_type), 37, this.icon_id);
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
        com.google.android.gms.internal.ads.a.v("meta=", Internal.sanitize(this.meta), arrayList);
        com.google.android.gms.internal.ads.a.v("discount_type=", Internal.sanitize(this.discount_type), arrayList);
        com.google.android.gms.internal.ads.a.v("operation_type=", Internal.sanitize(this.operation_type), arrayList);
        com.google.android.gms.internal.ads.a.v("icon_id=", Internal.sanitize(this.icon_id), arrayList);
        com.google.android.gms.internal.ads.a.v("animation_id=", Internal.sanitize(this.animation_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "DiscountMeta{", "}", null, 56);
    }

    public DiscountMeta() {
        this(null, null, null, null, null, null, 63, null);
    }

    public DiscountMeta(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.meta = str;
        this.discount_type = str2;
        this.operation_type = str3;
        this.icon_id = str4;
        this.animation_id = str5;
    }
}
