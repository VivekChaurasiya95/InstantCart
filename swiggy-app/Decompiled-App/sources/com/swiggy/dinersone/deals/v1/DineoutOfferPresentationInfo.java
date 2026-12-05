package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u000b\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/DineoutOfferPresentationInfo;", "Lcom/squareup/wire/Message;", "", "", "type", EntityTileTextContainer.TITLE, "slot_str", "subtitle", "Lcom/swiggy/dinersone/deals/v1/DineoutOfferPresentationInfoMeta;", "dineout_offer_presentation_info_meta", "", "is_offer_applicable_now", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/dinersone/deals/v1/DineoutOfferPresentationInfoMeta;ZLokio/ByteString;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "getTitle", "getSlot_str", "getSubtitle", "Lcom/swiggy/dinersone/deals/v1/DineoutOfferPresentationInfoMeta;", "getDineout_offer_presentation_info_meta", "()Lcom/swiggy/dinersone/deals/v1/DineoutOfferPresentationInfoMeta;", "Z", "()Z", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutOfferPresentationInfo extends Message {

    @NotNull
    public static final ProtoAdapter<DineoutOfferPresentationInfo> ADAPTER = new f(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DineoutOfferPresentationInfo.class), "type.googleapis.com/swiggy.dinersone.deals.v1.DineoutOfferPresentationInfo", Syntax.PROTO_3, null, "swiggy/dinersone/deals/v1/offer_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.DineoutOfferPresentationInfoMeta#ADAPTER", jsonName = "dineoutOfferPresentationInfoMeta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final DineoutOfferPresentationInfoMeta dineout_offer_presentation_info_meta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isOfferApplicableNow", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean is_offer_applicable_now;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "slotStr", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String slot_str;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String type;

    public /* synthetic */ DineoutOfferPresentationInfo(String str, String str2, String str3, String str4, DineoutOfferPresentationInfoMeta dineoutOfferPresentationInfoMeta, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? null : dineoutOfferPresentationInfoMeta, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static DineoutOfferPresentationInfo a(DineoutOfferPresentationInfo dineoutOfferPresentationInfo, DineoutOfferPresentationInfoMeta dineoutOfferPresentationInfoMeta, ByteString byteString) {
        String str = dineoutOfferPresentationInfo.type;
        String str2 = dineoutOfferPresentationInfo.title;
        String str3 = dineoutOfferPresentationInfo.slot_str;
        String str4 = dineoutOfferPresentationInfo.subtitle;
        boolean z = dineoutOfferPresentationInfo.is_offer_applicable_now;
        dineoutOfferPresentationInfo.getClass();
        return new DineoutOfferPresentationInfo(str, str2, str3, str4, dineoutOfferPresentationInfoMeta, z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DineoutOfferPresentationInfo)) {
            return false;
        }
        DineoutOfferPresentationInfo dineoutOfferPresentationInfo = (DineoutOfferPresentationInfo) obj;
        return Intrinsics.e(unknownFields(), dineoutOfferPresentationInfo.unknownFields()) && Intrinsics.e(this.type, dineoutOfferPresentationInfo.type) && Intrinsics.e(this.title, dineoutOfferPresentationInfo.title) && Intrinsics.e(this.slot_str, dineoutOfferPresentationInfo.slot_str) && Intrinsics.e(this.subtitle, dineoutOfferPresentationInfo.subtitle) && Intrinsics.e(this.dineout_offer_presentation_info_meta, dineoutOfferPresentationInfo.dineout_offer_presentation_info_meta) && this.is_offer_applicable_now == dineoutOfferPresentationInfo.is_offer_applicable_now;
    }

    public final DineoutOfferPresentationInfoMeta getDineout_offer_presentation_info_meta() {
        return this.dineout_offer_presentation_info_meta;
    }

    @NotNull
    public final String getSlot_str() {
        return this.slot_str;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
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
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.type), 37, this.title), 37, this.slot_str), 37, this.subtitle);
        DineoutOfferPresentationInfoMeta dineoutOfferPresentationInfoMeta = this.dineout_offer_presentation_info_meta;
        int iHashCode = Boolean.hashCode(this.is_offer_applicable_now) + ((iB + (dineoutOfferPresentationInfoMeta != null ? dineoutOfferPresentationInfoMeta.hashCode() : 0)) * 37);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_offer_applicable_now, reason: from getter */
    public final boolean getIs_offer_applicable_now() {
        return this.is_offer_applicable_now;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("slot_str=", Internal.sanitize(this.slot_str), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        DineoutOfferPresentationInfoMeta dineoutOfferPresentationInfoMeta = this.dineout_offer_presentation_info_meta;
        if (dineoutOfferPresentationInfoMeta != null) {
            arrayList.add("dineout_offer_presentation_info_meta=" + dineoutOfferPresentationInfoMeta);
        }
        com.appsflyer.internal.k.y("is_offer_applicable_now=", arrayList, this.is_offer_applicable_now);
        return CollectionsKt.b0(arrayList, ", ", "DineoutOfferPresentationInfo{", "}", null, 56);
    }

    public DineoutOfferPresentationInfo() {
        this(null, null, null, null, null, false, null, 127, null);
    }

    public DineoutOfferPresentationInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, DineoutOfferPresentationInfoMeta dineoutOfferPresentationInfoMeta, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = str;
        this.title = str2;
        this.slot_str = str3;
        this.subtitle = str4;
        this.dineout_offer_presentation_info_meta = dineoutOfferPresentationInfoMeta;
        this.is_offer_applicable_now = z;
    }
}
