package com.swiggy.dinersone.deals.v1;

import com.google.type.Money;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b!\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u0013\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010+\u001a\u0004\b\u0013\u0010,R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010-\u001a\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/DineoutAggregatedOfferInfo;", "Lcom/squareup/wire/Message;", "", "", "aggregated_offer_name", "", "aggregated_offer_value", "Lcom/google/type/Money;", "aggregated_offer_amount", "aggregated_offer_description", "Lcom/swiggy/dinersone/deals/v1/DurationOfTheWeek;", "aggregated_offer_duration_of_the_week", "", "aggregated_offer_terms_and_conditions", "Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType;", "aggregated_offer_type", "Lcom/swiggy/dinersone/deals/v1/DineoutOfferPresentationInfo;", "dineout_offer_presentation_info", "", "is_super", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ILcom/google/type/Money;Ljava/lang/String;Lcom/swiggy/dinersone/deals/v1/DurationOfTheWeek;Ljava/util/List;Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType;Lcom/swiggy/dinersone/deals/v1/DineoutOfferPresentationInfo;ZLokio/ByteString;)V", "Ljava/lang/String;", "getAggregated_offer_name", "()Ljava/lang/String;", "I", "getAggregated_offer_value", "()I", "Lcom/google/type/Money;", "getAggregated_offer_amount", "()Lcom/google/type/Money;", "getAggregated_offer_description", "Lcom/swiggy/dinersone/deals/v1/DurationOfTheWeek;", "getAggregated_offer_duration_of_the_week", "()Lcom/swiggy/dinersone/deals/v1/DurationOfTheWeek;", "Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType;", "getAggregated_offer_type", "()Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType;", "Lcom/swiggy/dinersone/deals/v1/DineoutOfferPresentationInfo;", "getDineout_offer_presentation_info", "()Lcom/swiggy/dinersone/deals/v1/DineoutOfferPresentationInfo;", "Z", "()Z", "Ljava/util/List;", "getAggregated_offer_terms_and_conditions", "()Ljava/util/List;", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutAggregatedOfferInfo extends Message {

    @NotNull
    public static final ProtoAdapter<DineoutAggregatedOfferInfo> ADAPTER = new e(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DineoutAggregatedOfferInfo.class), "type.googleapis.com/swiggy.dinersone.deals.v1.DineoutAggregatedOfferInfo", Syntax.PROTO_3, null, "swiggy/dinersone/deals/v1/offer_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.google.type.Money#ADAPTER", jsonName = "aggregatedOfferAmount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Money aggregated_offer_amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "aggregatedOfferDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String aggregated_offer_description;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.DurationOfTheWeek#ADAPTER", jsonName = "aggregatedOfferDurationOfTheWeek", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final DurationOfTheWeek aggregated_offer_duration_of_the_week;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "aggregatedOfferName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String aggregated_offer_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "aggregatedOfferTermsAndConditions", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<String> aggregated_offer_terms_and_conditions;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.AggregatedOfferType#ADAPTER", jsonName = "aggregatedOfferType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final AggregatedOfferType aggregated_offer_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "aggregatedOfferValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int aggregated_offer_value;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.DineoutOfferPresentationInfo#ADAPTER", jsonName = "dineoutOfferPresentationInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final DineoutOfferPresentationInfo dineout_offer_presentation_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isSuper", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final boolean is_super;

    public DineoutAggregatedOfferInfo(String str, int i2, Money money, String str2, DurationOfTheWeek durationOfTheWeek, List list, AggregatedOfferType aggregatedOfferType, DineoutOfferPresentationInfo dineoutOfferPresentationInfo, boolean z, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? null : money, (i3 & 8) != 0 ? "" : str2, (i3 & 16) != 0 ? DurationOfTheWeek.DURATION_OF_THE_WEEK_INVALID.INSTANCE : durationOfTheWeek, (i3 & 32) != 0 ? EmptyList.f87280a : list, (i3 & 64) != 0 ? AggregatedOfferType.AGGREGATED_OFFER_TYPE_INVALID.INSTANCE : aggregatedOfferType, (i3 & 128) != 0 ? null : dineoutOfferPresentationInfo, (i3 & 256) != 0 ? false : z, (i3 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static DineoutAggregatedOfferInfo a(DineoutAggregatedOfferInfo dineoutAggregatedOfferInfo, Money money, DineoutOfferPresentationInfo dineoutOfferPresentationInfo, ByteString byteString) {
        String str = dineoutAggregatedOfferInfo.aggregated_offer_name;
        int i2 = dineoutAggregatedOfferInfo.aggregated_offer_value;
        String str2 = dineoutAggregatedOfferInfo.aggregated_offer_description;
        DurationOfTheWeek durationOfTheWeek = dineoutAggregatedOfferInfo.aggregated_offer_duration_of_the_week;
        List<String> list = dineoutAggregatedOfferInfo.aggregated_offer_terms_and_conditions;
        AggregatedOfferType aggregatedOfferType = dineoutAggregatedOfferInfo.aggregated_offer_type;
        boolean z = dineoutAggregatedOfferInfo.is_super;
        dineoutAggregatedOfferInfo.getClass();
        return new DineoutAggregatedOfferInfo(str, i2, money, str2, durationOfTheWeek, list, aggregatedOfferType, dineoutOfferPresentationInfo, z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DineoutAggregatedOfferInfo)) {
            return false;
        }
        DineoutAggregatedOfferInfo dineoutAggregatedOfferInfo = (DineoutAggregatedOfferInfo) obj;
        return Intrinsics.e(unknownFields(), dineoutAggregatedOfferInfo.unknownFields()) && Intrinsics.e(this.aggregated_offer_name, dineoutAggregatedOfferInfo.aggregated_offer_name) && this.aggregated_offer_value == dineoutAggregatedOfferInfo.aggregated_offer_value && Intrinsics.e(this.aggregated_offer_amount, dineoutAggregatedOfferInfo.aggregated_offer_amount) && Intrinsics.e(this.aggregated_offer_description, dineoutAggregatedOfferInfo.aggregated_offer_description) && Intrinsics.e(this.aggregated_offer_duration_of_the_week, dineoutAggregatedOfferInfo.aggregated_offer_duration_of_the_week) && Intrinsics.e(this.aggregated_offer_terms_and_conditions, dineoutAggregatedOfferInfo.aggregated_offer_terms_and_conditions) && Intrinsics.e(this.aggregated_offer_type, dineoutAggregatedOfferInfo.aggregated_offer_type) && Intrinsics.e(this.dineout_offer_presentation_info, dineoutAggregatedOfferInfo.dineout_offer_presentation_info) && this.is_super == dineoutAggregatedOfferInfo.is_super;
    }

    public final Money getAggregated_offer_amount() {
        return this.aggregated_offer_amount;
    }

    @NotNull
    public final String getAggregated_offer_description() {
        return this.aggregated_offer_description;
    }

    @NotNull
    public final DurationOfTheWeek getAggregated_offer_duration_of_the_week() {
        return this.aggregated_offer_duration_of_the_week;
    }

    @NotNull
    public final String getAggregated_offer_name() {
        return this.aggregated_offer_name;
    }

    @NotNull
    public final List<String> getAggregated_offer_terms_and_conditions() {
        return this.aggregated_offer_terms_and_conditions;
    }

    @NotNull
    public final AggregatedOfferType getAggregated_offer_type() {
        return this.aggregated_offer_type;
    }

    public final int getAggregated_offer_value() {
        return this.aggregated_offer_value;
    }

    public final DineoutOfferPresentationInfo getDineout_offer_presentation_info() {
        return this.dineout_offer_presentation_info;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.aggregated_offer_value, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.aggregated_offer_name), 37);
        Money money = this.aggregated_offer_amount;
        int iHashCode = (this.aggregated_offer_type.hashCode() + androidx.camera.camera2.internal.l.d((this.aggregated_offer_duration_of_the_week.hashCode() + defpackage.w.b((iB + (money != null ? money.hashCode() : 0)) * 37, 37, this.aggregated_offer_description)) * 37, 37, this.aggregated_offer_terms_and_conditions)) * 37;
        DineoutOfferPresentationInfo dineoutOfferPresentationInfo = this.dineout_offer_presentation_info;
        int iHashCode2 = Boolean.hashCode(this.is_super) + ((iHashCode + (dineoutOfferPresentationInfo != null ? dineoutOfferPresentationInfo.hashCode() : 0)) * 37);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    /* JADX INFO: renamed from: is_super, reason: from getter */
    public final boolean getIs_super() {
        return this.is_super;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("aggregated_offer_name=", Internal.sanitize(this.aggregated_offer_name), arrayList);
        com.appsflyer.internal.k.q(this.aggregated_offer_value, "aggregated_offer_value=", arrayList);
        Money money = this.aggregated_offer_amount;
        if (money != null) {
            com.google.android.gms.internal.ads.a.q("aggregated_offer_amount=", money, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("aggregated_offer_description=", Internal.sanitize(this.aggregated_offer_description), arrayList);
        arrayList.add("aggregated_offer_duration_of_the_week=" + this.aggregated_offer_duration_of_the_week);
        if (!this.aggregated_offer_terms_and_conditions.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("aggregated_offer_terms_and_conditions=", Internal.sanitize(this.aggregated_offer_terms_and_conditions), arrayList);
        }
        arrayList.add("aggregated_offer_type=" + this.aggregated_offer_type);
        DineoutOfferPresentationInfo dineoutOfferPresentationInfo = this.dineout_offer_presentation_info;
        if (dineoutOfferPresentationInfo != null) {
            arrayList.add("dineout_offer_presentation_info=" + dineoutOfferPresentationInfo);
        }
        com.appsflyer.internal.k.y("is_super=", arrayList, this.is_super);
        return CollectionsKt.b0(arrayList, ", ", "DineoutAggregatedOfferInfo{", "}", null, 56);
    }

    public DineoutAggregatedOfferInfo() {
        this(null, 0, null, null, null, null, null, null, false, null, 1023, null);
    }

    public DineoutAggregatedOfferInfo(@NotNull String str, int i2, Money money, @NotNull String str2, @NotNull DurationOfTheWeek durationOfTheWeek, @NotNull List<String> list, @NotNull AggregatedOfferType aggregatedOfferType, DineoutOfferPresentationInfo dineoutOfferPresentationInfo, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.aggregated_offer_name = str;
        this.aggregated_offer_value = i2;
        this.aggregated_offer_amount = money;
        this.aggregated_offer_description = str2;
        this.aggregated_offer_duration_of_the_week = durationOfTheWeek;
        this.aggregated_offer_type = aggregatedOfferType;
        this.dineout_offer_presentation_info = dineoutOfferPresentationInfo;
        this.is_super = z;
        this.aggregated_offer_terms_and_conditions = Internal.immutableCopyOf("aggregated_offer_terms_and_conditions", list);
    }
}
