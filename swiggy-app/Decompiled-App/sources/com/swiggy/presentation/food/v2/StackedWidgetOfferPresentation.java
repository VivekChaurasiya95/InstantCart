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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bo\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018R\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0013\u001a\u0004\b\u001f\u0010\u0015R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0013\u001a\u0004\b \u0010\u0015R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b!\u0010\u0015¨\u0006\""}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidgetOfferPresentation;", "Lcom/squareup/wire/Message;", "", "", "header_", "Lcom/swiggy/presentation/food/v2/StackedWidgetLogoCtx;", "offer_logo", "type", "sub_type", "Lcom/swiggy/presentation/food/v2/StackedWidgetAvailability;", "availability", "other_offer_logo", "deal_category", "additional_offer", "availability_description", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/presentation/food/v2/StackedWidgetLogoCtx;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/StackedWidgetAvailability;Lcom/swiggy/presentation/food/v2/StackedWidgetLogoCtx;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getHeader_", "()Ljava/lang/String;", "Lcom/swiggy/presentation/food/v2/StackedWidgetLogoCtx;", "getOffer_logo", "()Lcom/swiggy/presentation/food/v2/StackedWidgetLogoCtx;", "getType", "getSub_type", "Lcom/swiggy/presentation/food/v2/StackedWidgetAvailability;", "getAvailability", "()Lcom/swiggy/presentation/food/v2/StackedWidgetAvailability;", "getOther_offer_logo", "getDeal_category", "getAdditional_offer", "getAvailability_description", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StackedWidgetOfferPresentation extends Message {

    @NotNull
    public static final ProtoAdapter<StackedWidgetOfferPresentation> ADAPTER = new hc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StackedWidgetOfferPresentation.class), "type.googleapis.com/swiggy.presentation.food.v2.StackedWidgetOfferPresentation", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/stacked_widget_dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "additionalOffer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String additional_offer;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidgetAvailability#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final StackedWidgetAvailability availability;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "availabilityDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String availability_description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "dealCategory", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String deal_category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String header_;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidgetLogoCtx#ADAPTER", jsonName = "offerLogo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final StackedWidgetLogoCtx offer_logo;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidgetLogoCtx#ADAPTER", jsonName = "otherOfferLogo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final StackedWidgetLogoCtx other_offer_logo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = in.swiggy.android.tejas.commons.oldapi.utils.d.POP_SUBTYPE, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String sub_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String type;

    public /* synthetic */ StackedWidgetOfferPresentation(String str, StackedWidgetLogoCtx stackedWidgetLogoCtx, String str2, String str3, StackedWidgetAvailability stackedWidgetAvailability, StackedWidgetLogoCtx stackedWidgetLogoCtx2, String str4, String str5, String str6, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : stackedWidgetLogoCtx, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? StackedWidgetAvailability.STACKED_WIDGET_AVAILABILITY_INVALID.INSTANCE : stackedWidgetAvailability, (i2 & 32) != 0 ? null : stackedWidgetLogoCtx2, (i2 & 64) != 0 ? "" : str4, (i2 & 128) != 0 ? "" : str5, (i2 & 256) != 0 ? "" : str6, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static StackedWidgetOfferPresentation a(StackedWidgetOfferPresentation stackedWidgetOfferPresentation, StackedWidgetLogoCtx stackedWidgetLogoCtx, StackedWidgetLogoCtx stackedWidgetLogoCtx2, ByteString byteString) {
        String str = stackedWidgetOfferPresentation.header_;
        String str2 = stackedWidgetOfferPresentation.type;
        String str3 = stackedWidgetOfferPresentation.sub_type;
        StackedWidgetAvailability stackedWidgetAvailability = stackedWidgetOfferPresentation.availability;
        String str4 = stackedWidgetOfferPresentation.deal_category;
        String str5 = stackedWidgetOfferPresentation.additional_offer;
        String str6 = stackedWidgetOfferPresentation.availability_description;
        stackedWidgetOfferPresentation.getClass();
        return new StackedWidgetOfferPresentation(str, stackedWidgetLogoCtx, str2, str3, stackedWidgetAvailability, stackedWidgetLogoCtx2, str4, str5, str6, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StackedWidgetOfferPresentation)) {
            return false;
        }
        StackedWidgetOfferPresentation stackedWidgetOfferPresentation = (StackedWidgetOfferPresentation) obj;
        return Intrinsics.e(unknownFields(), stackedWidgetOfferPresentation.unknownFields()) && Intrinsics.e(this.header_, stackedWidgetOfferPresentation.header_) && Intrinsics.e(this.offer_logo, stackedWidgetOfferPresentation.offer_logo) && Intrinsics.e(this.type, stackedWidgetOfferPresentation.type) && Intrinsics.e(this.sub_type, stackedWidgetOfferPresentation.sub_type) && Intrinsics.e(this.availability, stackedWidgetOfferPresentation.availability) && Intrinsics.e(this.other_offer_logo, stackedWidgetOfferPresentation.other_offer_logo) && Intrinsics.e(this.deal_category, stackedWidgetOfferPresentation.deal_category) && Intrinsics.e(this.additional_offer, stackedWidgetOfferPresentation.additional_offer) && Intrinsics.e(this.availability_description, stackedWidgetOfferPresentation.availability_description);
    }

    @NotNull
    public final String getAdditional_offer() {
        return this.additional_offer;
    }

    @NotNull
    public final StackedWidgetAvailability getAvailability() {
        return this.availability;
    }

    @NotNull
    public final String getAvailability_description() {
        return this.availability_description;
    }

    @NotNull
    public final String getDeal_category() {
        return this.deal_category;
    }

    @NotNull
    public final String getHeader_() {
        return this.header_;
    }

    public final StackedWidgetLogoCtx getOffer_logo() {
        return this.offer_logo;
    }

    public final StackedWidgetLogoCtx getOther_offer_logo() {
        return this.other_offer_logo;
    }

    @NotNull
    public final String getSub_type() {
        return this.sub_type;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.header_);
        StackedWidgetLogoCtx stackedWidgetLogoCtx = this.offer_logo;
        int iHashCode = (this.availability.hashCode() + defpackage.w.b(defpackage.w.b((iB + (stackedWidgetLogoCtx != null ? stackedWidgetLogoCtx.hashCode() : 0)) * 37, 37, this.type), 37, this.sub_type)) * 37;
        StackedWidgetLogoCtx stackedWidgetLogoCtx2 = this.other_offer_logo;
        int iHashCode2 = this.availability_description.hashCode() + defpackage.w.b(defpackage.w.b((iHashCode + (stackedWidgetLogoCtx2 != null ? stackedWidgetLogoCtx2.hashCode() : 0)) * 37, 37, this.deal_category), 37, this.additional_offer);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("header_=", Internal.sanitize(this.header_), arrayList);
        StackedWidgetLogoCtx stackedWidgetLogoCtx = this.offer_logo;
        if (stackedWidgetLogoCtx != null) {
            arrayList.add("offer_logo=" + stackedWidgetLogoCtx);
        }
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_type=", Internal.sanitize(this.sub_type), arrayList);
        arrayList.add("availability=" + this.availability);
        StackedWidgetLogoCtx stackedWidgetLogoCtx2 = this.other_offer_logo;
        if (stackedWidgetLogoCtx2 != null) {
            arrayList.add("other_offer_logo=" + stackedWidgetLogoCtx2);
        }
        com.google.android.gms.internal.ads.a.v("deal_category=", Internal.sanitize(this.deal_category), arrayList);
        com.google.android.gms.internal.ads.a.v("additional_offer=", Internal.sanitize(this.additional_offer), arrayList);
        com.google.android.gms.internal.ads.a.v("availability_description=", Internal.sanitize(this.availability_description), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "StackedWidgetOfferPresentation{", "}", null, 56);
    }

    public StackedWidgetOfferPresentation() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public StackedWidgetOfferPresentation(@NotNull String str, StackedWidgetLogoCtx stackedWidgetLogoCtx, @NotNull String str2, @NotNull String str3, @NotNull StackedWidgetAvailability stackedWidgetAvailability, StackedWidgetLogoCtx stackedWidgetLogoCtx2, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_ = str;
        this.offer_logo = stackedWidgetLogoCtx;
        this.type = str2;
        this.sub_type = str3;
        this.availability = stackedWidgetAvailability;
        this.other_offer_logo = stackedWidgetLogoCtx2;
        this.deal_category = str4;
        this.additional_offer = str5;
        this.availability_description = str6;
    }
}
