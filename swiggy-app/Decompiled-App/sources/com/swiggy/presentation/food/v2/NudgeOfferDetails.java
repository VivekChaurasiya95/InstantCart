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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bo\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0003\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\t\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/swiggy/presentation/food/v2/NudgeOfferDetails;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/OfferNudgePresentationInfo;", "offer_nudge_presentation_info", "", "nudge_offers_meta", "", "is_forward_progress", "unlocked_offer_id", "locked_offer_id", "Lcom/swiggy/presentation/food/v2/OfferNudgeDetail;", "unlocked_offer_details", "locked_offer_details", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getNudge_offers_meta", "()Ljava/lang/String;", "Z", "()Z", "getLocked_offer_id", "Ljava/util/List;", "getOffer_nudge_presentation_info", "()Ljava/util/List;", "getUnlocked_offer_id", "getUnlocked_offer_details", "getLocked_offer_details", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NudgeOfferDetails extends Message {

    @NotNull
    public static final ProtoAdapter<NudgeOfferDetails> ADAPTER = new r7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(NudgeOfferDetails.class), "type.googleapis.com/swiggy.presentation.food.v2.NudgeOfferDetails", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/offers_menu_progressbar_nudge.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isForwardProgress", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean is_forward_progress;

    @WireField(adapter = "com.swiggy.presentation.food.v2.OfferNudgeDetail#ADAPTER", jsonName = "lockedOfferDetails", label = WireField.Label.REPEATED, schemaIndex = 6, tag = 7)
    @NotNull
    private final List<OfferNudgeDetail> locked_offer_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lockedOfferId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String locked_offer_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "nudgeOffersMeta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String nudge_offers_meta;

    @WireField(adapter = "com.swiggy.presentation.food.v2.OfferNudgePresentationInfo#ADAPTER", jsonName = "offerNudgePresentationInfo", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<OfferNudgePresentationInfo> offer_nudge_presentation_info;

    @WireField(adapter = "com.swiggy.presentation.food.v2.OfferNudgeDetail#ADAPTER", jsonName = "unlockedOfferDetails", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<OfferNudgeDetail> unlocked_offer_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unlockedOfferId", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<String> unlocked_offer_id;

    public NudgeOfferDetails(List list, String str, boolean z, List list2, String str2, List list3, List list4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? EmptyList.f87280a : list2, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? EmptyList.f87280a : list3, (i2 & 64) != 0 ? EmptyList.f87280a : list4, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static NudgeOfferDetails a(NudgeOfferDetails nudgeOfferDetails, List list, List list2, List list3, ByteString byteString) {
        String str = nudgeOfferDetails.nudge_offers_meta;
        boolean z = nudgeOfferDetails.is_forward_progress;
        List<String> list4 = nudgeOfferDetails.unlocked_offer_id;
        String str2 = nudgeOfferDetails.locked_offer_id;
        nudgeOfferDetails.getClass();
        return new NudgeOfferDetails(list, str, z, list4, str2, list2, list3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NudgeOfferDetails)) {
            return false;
        }
        NudgeOfferDetails nudgeOfferDetails = (NudgeOfferDetails) obj;
        return Intrinsics.e(unknownFields(), nudgeOfferDetails.unknownFields()) && Intrinsics.e(this.offer_nudge_presentation_info, nudgeOfferDetails.offer_nudge_presentation_info) && Intrinsics.e(this.nudge_offers_meta, nudgeOfferDetails.nudge_offers_meta) && this.is_forward_progress == nudgeOfferDetails.is_forward_progress && Intrinsics.e(this.unlocked_offer_id, nudgeOfferDetails.unlocked_offer_id) && Intrinsics.e(this.locked_offer_id, nudgeOfferDetails.locked_offer_id) && Intrinsics.e(this.unlocked_offer_details, nudgeOfferDetails.unlocked_offer_details) && Intrinsics.e(this.locked_offer_details, nudgeOfferDetails.locked_offer_details);
    }

    @NotNull
    public final List<OfferNudgeDetail> getLocked_offer_details() {
        return this.locked_offer_details;
    }

    @NotNull
    public final String getLocked_offer_id() {
        return this.locked_offer_id;
    }

    @NotNull
    public final String getNudge_offers_meta() {
        return this.nudge_offers_meta;
    }

    @NotNull
    public final List<OfferNudgePresentationInfo> getOffer_nudge_presentation_info() {
        return this.offer_nudge_presentation_info;
    }

    @NotNull
    public final List<OfferNudgeDetail> getUnlocked_offer_details() {
        return this.unlocked_offer_details;
    }

    @NotNull
    public final List<String> getUnlocked_offer_id() {
        return this.unlocked_offer_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.locked_offer_details.hashCode() + androidx.camera.camera2.internal.l.d(defpackage.w.b(androidx.camera.camera2.internal.l.d(defpackage.w.c(defpackage.w.b(androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.offer_nudge_presentation_info), 37, this.nudge_offers_meta), 37, this.is_forward_progress), 37, this.unlocked_offer_id), 37, this.locked_offer_id), 37, this.unlocked_offer_details);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_forward_progress, reason: from getter */
    public final boolean getIs_forward_progress() {
        return this.is_forward_progress;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.offer_nudge_presentation_info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("offer_nudge_presentation_info=", arrayList, this.offer_nudge_presentation_info);
        }
        com.google.android.gms.internal.ads.a.v("nudge_offers_meta=", Internal.sanitize(this.nudge_offers_meta), arrayList);
        com.appsflyer.internal.k.y("is_forward_progress=", arrayList, this.is_forward_progress);
        if (!this.unlocked_offer_id.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("unlocked_offer_id=", Internal.sanitize(this.unlocked_offer_id), arrayList);
        }
        com.google.android.gms.internal.ads.a.v("locked_offer_id=", Internal.sanitize(this.locked_offer_id), arrayList);
        if (!this.unlocked_offer_details.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("unlocked_offer_details=", arrayList, this.unlocked_offer_details);
        }
        if (!this.locked_offer_details.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("locked_offer_details=", arrayList, this.locked_offer_details);
        }
        return CollectionsKt.b0(arrayList, ", ", "NudgeOfferDetails{", "}", null, 56);
    }

    public NudgeOfferDetails(@NotNull List<OfferNudgePresentationInfo> list, @NotNull String str, boolean z, @NotNull List<String> list2, @NotNull String str2, @NotNull List<OfferNudgeDetail> list3, @NotNull List<OfferNudgeDetail> list4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.nudge_offers_meta = str;
        this.is_forward_progress = z;
        this.locked_offer_id = str2;
        this.offer_nudge_presentation_info = Internal.immutableCopyOf("offer_nudge_presentation_info", list);
        this.unlocked_offer_id = Internal.immutableCopyOf("unlocked_offer_id", list2);
        this.unlocked_offer_details = Internal.immutableCopyOf("unlocked_offer_details", list3);
        this.locked_offer_details = Internal.immutableCopyOf("locked_offer_details", list4);
    }

    public NudgeOfferDetails() {
        this(null, null, false, null, null, null, null, null, 255, null);
    }
}
