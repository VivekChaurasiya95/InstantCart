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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/OffersTab;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v1/SegmentInfo;", "tab_info", "Lcom/swiggy/presentation/dinersone/v1/OffersInfo;", "tab_offers", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v1/SegmentInfo;Lcom/swiggy/presentation/dinersone/v1/OffersInfo;Lokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v1/SegmentInfo;", "getTab_info", "()Lcom/swiggy/presentation/dinersone/v1/SegmentInfo;", "Lcom/swiggy/presentation/dinersone/v1/OffersInfo;", "getTab_offers", "()Lcom/swiggy/presentation/dinersone/v1/OffersInfo;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OffersTab extends Message {

    @NotNull
    public static final ProtoAdapter<OffersTab> ADAPTER = new e2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OffersTab.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.OffersTab", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/offers_section.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.SegmentInfo#ADAPTER", jsonName = "tabInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final SegmentInfo tab_info;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.OffersInfo#ADAPTER", jsonName = "tabOffers", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final OffersInfo tab_offers;

    public /* synthetic */ OffersTab(SegmentInfo segmentInfo, OffersInfo offersInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : segmentInfo, (i2 & 2) != 0 ? null : offersInfo, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OffersTab)) {
            return false;
        }
        OffersTab offersTab = (OffersTab) obj;
        return Intrinsics.e(unknownFields(), offersTab.unknownFields()) && Intrinsics.e(this.tab_info, offersTab.tab_info) && Intrinsics.e(this.tab_offers, offersTab.tab_offers);
    }

    public final SegmentInfo getTab_info() {
        return this.tab_info;
    }

    public final OffersInfo getTab_offers() {
        return this.tab_offers;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        SegmentInfo segmentInfo = this.tab_info;
        int iHashCode2 = (iHashCode + (segmentInfo != null ? segmentInfo.hashCode() : 0)) * 37;
        OffersInfo offersInfo = this.tab_offers;
        int iHashCode3 = iHashCode2 + (offersInfo != null ? offersInfo.hashCode() : 0);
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
        SegmentInfo segmentInfo = this.tab_info;
        if (segmentInfo != null) {
            arrayList.add("tab_info=" + segmentInfo);
        }
        OffersInfo offersInfo = this.tab_offers;
        if (offersInfo != null) {
            arrayList.add("tab_offers=" + offersInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "OffersTab{", "}", null, 56);
    }

    public OffersTab() {
        this(null, null, null, 7, null);
    }

    public OffersTab(SegmentInfo segmentInfo, OffersInfo offersInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.tab_info = segmentInfo;
        this.tab_offers = offersInfo;
    }
}
