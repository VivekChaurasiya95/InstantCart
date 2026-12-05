package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bg\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\n\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u001a\u0010\r\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u001a\u0010\u000e\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u001a\u0010\u000f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b \u0010\u001cR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/swiggy/presentation/food/v2/FeeDetails;", "Lcom/squareup/wire/Message;", "", "", CollectionLinkProcessor.QUERY_PARAM_REST_ID, "", "Lcom/swiggy/presentation/food/v2/Fee;", "fees", "", "total_fee", "", EntityTileTextContainer.TITLE, "amount", "icon", "message", "strike_off_text", "Lokio/ByteString;", "unknownFields", "<init>", "(JLjava/util/List;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "J", "getRestaurant_id", "()J", "F", "getTotal_fee", "()F", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getAmount", "getIcon", "getMessage", "getStrike_off_text", "Ljava/util/List;", "getFees", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FeeDetails extends Message {

    @NotNull
    public static final ProtoAdapter<FeeDetails> ADAPTER = new j4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FeeDetails.class), "type.googleapis.com/swiggy.presentation.food.v2.FeeDetails", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String amount;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Fee#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<Fee> fees;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final long restaurant_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "strikeOffText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String strike_off_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "totalFee", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final float total_fee;

    public FeeDetails(long j2, List list, float f2, String str, String str2, String str3, String str4, String str5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 8) != 0 ? "" : str, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? "" : str3, (i2 & 64) != 0 ? "" : str4, (i2 & 128) != 0 ? "" : str5, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static FeeDetails a(FeeDetails feeDetails, List list, ByteString byteString) {
        long j2 = feeDetails.restaurant_id;
        float f2 = feeDetails.total_fee;
        String str = feeDetails.title;
        String str2 = feeDetails.amount;
        String str3 = feeDetails.icon;
        String str4 = feeDetails.message;
        String str5 = feeDetails.strike_off_text;
        feeDetails.getClass();
        return new FeeDetails(j2, list, f2, str, str2, str3, str4, str5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeeDetails)) {
            return false;
        }
        FeeDetails feeDetails = (FeeDetails) obj;
        return Intrinsics.e(unknownFields(), feeDetails.unknownFields()) && this.restaurant_id == feeDetails.restaurant_id && Intrinsics.e(this.fees, feeDetails.fees) && this.total_fee == feeDetails.total_fee && Intrinsics.e(this.title, feeDetails.title) && Intrinsics.e(this.amount, feeDetails.amount) && Intrinsics.e(this.icon, feeDetails.icon) && Intrinsics.e(this.message, feeDetails.message) && Intrinsics.e(this.strike_off_text, feeDetails.strike_off_text);
    }

    @NotNull
    public final String getAmount() {
        return this.amount;
    }

    @NotNull
    public final List<Fee> getFees() {
        return this.fees;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final long getRestaurant_id() {
        return this.restaurant_id;
    }

    @NotNull
    public final String getStrike_off_text() {
        return this.strike_off_text;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final float getTotal_fee() {
        return this.total_fee;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.strike_off_text.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.appcompat.widget.a1.c(this.total_fee, androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.c(unknownFields().hashCode() * 37, 37, this.restaurant_id), 37, this.fees), 37), 37, this.title), 37, this.amount), 37, this.icon), 37, this.message);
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
        com.google.android.gms.internal.ads.a.o(this.restaurant_id, "restaurant_id=", arrayList);
        if (!this.fees.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("fees=", arrayList, this.fees);
        }
        com.google.android.gms.internal.ads.a.p("total_fee=", this.total_fee, arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("amount=", Internal.sanitize(this.amount), arrayList);
        com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
        com.google.android.gms.internal.ads.a.v("message=", Internal.sanitize(this.message), arrayList);
        com.google.android.gms.internal.ads.a.v("strike_off_text=", Internal.sanitize(this.strike_off_text), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "FeeDetails{", "}", null, 56);
    }

    public FeeDetails() {
        this(0L, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, 511, null);
    }

    public FeeDetails(long j2, @NotNull List<Fee> list, float f2, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.restaurant_id = j2;
        this.total_fee = f2;
        this.title = str;
        this.amount = str2;
        this.icon = str3;
        this.message = str4;
        this.strike_off_text = str5;
        this.fees = Internal.immutableCopyOf("fees", list);
    }
}
