package com.swiggy.presentation.food.v2;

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

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B-\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/HalfCardPopUpInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/SectionInfo;", "half_card_popup_header", "", "half_card_popup_description", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/SectionInfo;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/SectionInfo;", "getHalf_card_popup_header", "()Lcom/swiggy/presentation/food/v2/SectionInfo;", "Ljava/util/List;", "getHalf_card_popup_description", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HalfCardPopUpInfo extends Message {

    @NotNull
    public static final ProtoAdapter<HalfCardPopUpInfo> ADAPTER = new z4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(HalfCardPopUpInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.HalfCardPopUpInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.SectionInfo#ADAPTER", jsonName = "halfCardPopupDescription", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<SectionInfo> half_card_popup_description;

    @WireField(adapter = "com.swiggy.presentation.food.v2.SectionInfo#ADAPTER", jsonName = "halfCardPopupHeader", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final SectionInfo half_card_popup_header;

    public HalfCardPopUpInfo(SectionInfo sectionInfo, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : sectionInfo, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HalfCardPopUpInfo)) {
            return false;
        }
        HalfCardPopUpInfo halfCardPopUpInfo = (HalfCardPopUpInfo) obj;
        return Intrinsics.e(unknownFields(), halfCardPopUpInfo.unknownFields()) && Intrinsics.e(this.half_card_popup_header, halfCardPopUpInfo.half_card_popup_header) && Intrinsics.e(this.half_card_popup_description, halfCardPopUpInfo.half_card_popup_description);
    }

    @NotNull
    public final List<SectionInfo> getHalf_card_popup_description() {
        return this.half_card_popup_description;
    }

    public final SectionInfo getHalf_card_popup_header() {
        return this.half_card_popup_header;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        SectionInfo sectionInfo = this.half_card_popup_header;
        int iHashCode2 = this.half_card_popup_description.hashCode() + ((iHashCode + (sectionInfo != null ? sectionInfo.hashCode() : 0)) * 37);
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
        SectionInfo sectionInfo = this.half_card_popup_header;
        if (sectionInfo != null) {
            arrayList.add("half_card_popup_header=" + sectionInfo);
        }
        if (!this.half_card_popup_description.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("half_card_popup_description=", arrayList, this.half_card_popup_description);
        }
        return CollectionsKt.b0(arrayList, ", ", "HalfCardPopUpInfo{", "}", null, 56);
    }

    public HalfCardPopUpInfo(SectionInfo sectionInfo, @NotNull List<SectionInfo> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.half_card_popup_header = sectionInfo;
        this.half_card_popup_description = Internal.immutableCopyOf("half_card_popup_description", list);
    }

    public HalfCardPopUpInfo() {
        this(null, null, null, 7, null);
    }
}
