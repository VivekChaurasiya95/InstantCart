package com.swiggy.presentation.dinersone.v1;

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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DayWiseOfferInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v1/SegmentInfo;", "segment", "Lcom/swiggy/presentation/dinersone/v1/TabsOfferInfo;", "tabs_offer_info", "Lcom/swiggy/presentation/dinersone/v1/OffersInfo;", "add_on_offer", "dine_cash_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v1/SegmentInfo;Lcom/swiggy/presentation/dinersone/v1/TabsOfferInfo;Lcom/swiggy/presentation/dinersone/v1/OffersInfo;Lcom/swiggy/presentation/dinersone/v1/OffersInfo;Lokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v1/SegmentInfo;", "getSegment", "()Lcom/swiggy/presentation/dinersone/v1/SegmentInfo;", "Lcom/swiggy/presentation/dinersone/v1/TabsOfferInfo;", "getTabs_offer_info", "()Lcom/swiggy/presentation/dinersone/v1/TabsOfferInfo;", "Lcom/swiggy/presentation/dinersone/v1/OffersInfo;", "getAdd_on_offer", "()Lcom/swiggy/presentation/dinersone/v1/OffersInfo;", "getDine_cash_info", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DayWiseOfferInfo extends Message {

    @NotNull
    public static final ProtoAdapter<DayWiseOfferInfo> ADAPTER = new s(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DayWiseOfferInfo.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.DayWiseOfferInfo", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/offers_section.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.OffersInfo#ADAPTER", jsonName = "addOnOffer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final OffersInfo add_on_offer;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.OffersInfo#ADAPTER", jsonName = "dineCashInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final OffersInfo dine_cash_info;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.SegmentInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final SegmentInfo segment;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.TabsOfferInfo#ADAPTER", jsonName = "tabsOfferInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TabsOfferInfo tabs_offer_info;

    public /* synthetic */ DayWiseOfferInfo(SegmentInfo segmentInfo, TabsOfferInfo tabsOfferInfo, OffersInfo offersInfo, OffersInfo offersInfo2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : segmentInfo, (i2 & 2) != 0 ? null : tabsOfferInfo, (i2 & 4) != 0 ? null : offersInfo, (i2 & 8) != 0 ? null : offersInfo2, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DayWiseOfferInfo)) {
            return false;
        }
        DayWiseOfferInfo dayWiseOfferInfo = (DayWiseOfferInfo) obj;
        return Intrinsics.e(unknownFields(), dayWiseOfferInfo.unknownFields()) && Intrinsics.e(this.segment, dayWiseOfferInfo.segment) && Intrinsics.e(this.tabs_offer_info, dayWiseOfferInfo.tabs_offer_info) && Intrinsics.e(this.add_on_offer, dayWiseOfferInfo.add_on_offer) && Intrinsics.e(this.dine_cash_info, dayWiseOfferInfo.dine_cash_info);
    }

    public final OffersInfo getAdd_on_offer() {
        return this.add_on_offer;
    }

    public final OffersInfo getDine_cash_info() {
        return this.dine_cash_info;
    }

    public final SegmentInfo getSegment() {
        return this.segment;
    }

    public final TabsOfferInfo getTabs_offer_info() {
        return this.tabs_offer_info;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        SegmentInfo segmentInfo = this.segment;
        int iHashCode2 = (iHashCode + (segmentInfo != null ? segmentInfo.hashCode() : 0)) * 37;
        TabsOfferInfo tabsOfferInfo = this.tabs_offer_info;
        int iHashCode3 = (iHashCode2 + (tabsOfferInfo != null ? tabsOfferInfo.hashCode() : 0)) * 37;
        OffersInfo offersInfo = this.add_on_offer;
        int iHashCode4 = (iHashCode3 + (offersInfo != null ? offersInfo.hashCode() : 0)) * 37;
        OffersInfo offersInfo2 = this.dine_cash_info;
        int iHashCode5 = iHashCode4 + (offersInfo2 != null ? offersInfo2.hashCode() : 0);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        SegmentInfo segmentInfo = this.segment;
        if (segmentInfo != null) {
            arrayList.add("segment=" + segmentInfo);
        }
        TabsOfferInfo tabsOfferInfo = this.tabs_offer_info;
        if (tabsOfferInfo != null) {
            arrayList.add("tabs_offer_info=" + tabsOfferInfo);
        }
        OffersInfo offersInfo = this.add_on_offer;
        if (offersInfo != null) {
            arrayList.add("add_on_offer=" + offersInfo);
        }
        OffersInfo offersInfo2 = this.dine_cash_info;
        if (offersInfo2 != null) {
            arrayList.add("dine_cash_info=" + offersInfo2);
        }
        return CollectionsKt.b0(arrayList, ", ", "DayWiseOfferInfo{", "}", null, 56);
    }

    public DayWiseOfferInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public DayWiseOfferInfo(SegmentInfo segmentInfo, TabsOfferInfo tabsOfferInfo, OffersInfo offersInfo, OffersInfo offersInfo2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.segment = segmentInfo;
        this.tabs_offer_info = tabsOfferInfo;
        this.add_on_offer = offersInfo;
        this.dine_cash_info = offersInfo2;
    }
}
