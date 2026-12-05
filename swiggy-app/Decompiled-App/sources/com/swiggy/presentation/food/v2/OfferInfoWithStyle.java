package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.rng.growth.offersfoodbusiness.v1.LoyaltyDiscoverPresentationInfo;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BE\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/swiggy/presentation/food/v2/OfferInfoWithStyle;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/Offer;", "offers", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/presentation/food/v2/HabitMilestoneInfo;", "habit_milestone_info", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LoyaltyDiscoverPresentationInfo;", "loyalty_discover_presentation_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/presentation/food/v2/HabitMilestoneInfo;Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LoyaltyDiscoverPresentationInfo;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/presentation/food/v2/HabitMilestoneInfo;", "getHabit_milestone_info", "()Lcom/swiggy/presentation/food/v2/HabitMilestoneInfo;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LoyaltyDiscoverPresentationInfo;", "getLoyalty_discover_presentation_info", "()Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LoyaltyDiscoverPresentationInfo;", "Ljava/util/List;", "getOffers", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferInfoWithStyle extends Message {

    @NotNull
    public static final ProtoAdapter<OfferInfoWithStyle> ADAPTER = new a8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OfferInfoWithStyle.class), "type.googleapis.com/swiggy.presentation.food.v2.OfferInfoWithStyle", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/offer.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.presentation.food.v2.HabitMilestoneInfo#ADAPTER", jsonName = "habitMilestoneInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final HabitMilestoneInfo habit_milestone_info;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.LoyaltyDiscoverPresentationInfo#ADAPTER", jsonName = "loyaltyDiscoverPresentationInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final LoyaltyDiscoverPresentationInfo loyalty_discover_presentation_info;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Offer#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<Offer> offers;

    public OfferInfoWithStyle(List list, Cta cta, HabitMilestoneInfo habitMilestoneInfo, LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : cta, (i2 & 4) != 0 ? null : habitMilestoneInfo, (i2 & 8) != 0 ? null : loyaltyDiscoverPresentationInfo, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OfferInfoWithStyle)) {
            return false;
        }
        OfferInfoWithStyle offerInfoWithStyle = (OfferInfoWithStyle) obj;
        return Intrinsics.e(unknownFields(), offerInfoWithStyle.unknownFields()) && Intrinsics.e(this.offers, offerInfoWithStyle.offers) && Intrinsics.e(this.cta, offerInfoWithStyle.cta) && Intrinsics.e(this.habit_milestone_info, offerInfoWithStyle.habit_milestone_info) && Intrinsics.e(this.loyalty_discover_presentation_info, offerInfoWithStyle.loyalty_discover_presentation_info);
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final HabitMilestoneInfo getHabit_milestone_info() {
        return this.habit_milestone_info;
    }

    public final LoyaltyDiscoverPresentationInfo getLoyalty_discover_presentation_info() {
        return this.loyalty_discover_presentation_info;
    }

    @NotNull
    public final List<Offer> getOffers() {
        return this.offers;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.offers);
        Cta cta = this.cta;
        int iHashCode = (iD + (cta != null ? cta.hashCode() : 0)) * 37;
        HabitMilestoneInfo habitMilestoneInfo = this.habit_milestone_info;
        int iHashCode2 = (iHashCode + (habitMilestoneInfo != null ? habitMilestoneInfo.hashCode() : 0)) * 37;
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo = this.loyalty_discover_presentation_info;
        int iHashCode3 = iHashCode2 + (loyaltyDiscoverPresentationInfo != null ? loyaltyDiscoverPresentationInfo.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.offers.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("offers=", arrayList, this.offers);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        HabitMilestoneInfo habitMilestoneInfo = this.habit_milestone_info;
        if (habitMilestoneInfo != null) {
            arrayList.add("habit_milestone_info=" + habitMilestoneInfo);
        }
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo = this.loyalty_discover_presentation_info;
        if (loyaltyDiscoverPresentationInfo != null) {
            arrayList.add("loyalty_discover_presentation_info=" + loyaltyDiscoverPresentationInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "OfferInfoWithStyle{", "}", null, 56);
    }

    public OfferInfoWithStyle(@NotNull List<Offer> list, Cta cta, HabitMilestoneInfo habitMilestoneInfo, LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.cta = cta;
        this.habit_milestone_info = habitMilestoneInfo;
        this.loyalty_discover_presentation_info = loyaltyDiscoverPresentationInfo;
        this.offers = Internal.immutableCopyOf("offers", list);
    }

    public OfferInfoWithStyle() {
        this(null, null, null, null, null, 31, null);
    }
}
