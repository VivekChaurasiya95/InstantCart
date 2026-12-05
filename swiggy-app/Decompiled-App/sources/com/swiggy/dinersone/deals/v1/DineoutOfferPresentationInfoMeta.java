package com.swiggy.dinersone.deals.v1;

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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/DineoutOfferPresentationInfoMeta;", "Lcom/squareup/wire/Message;", "", "", "subtitle", "detail", "slot_detail", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getSubtitle", "()Ljava/lang/String;", "getDetail", "getSlot_detail", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutOfferPresentationInfoMeta extends Message {

    @NotNull
    public static final ProtoAdapter<DineoutOfferPresentationInfoMeta> ADAPTER = new g(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DineoutOfferPresentationInfoMeta.class), "type.googleapis.com/swiggy.dinersone.deals.v1.DineoutOfferPresentationInfoMeta", Syntax.PROTO_3, null, "swiggy/dinersone/deals/v1/offer_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String detail;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "slotDetail", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String slot_detail;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String subtitle;

    public /* synthetic */ DineoutOfferPresentationInfoMeta(String str, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static DineoutOfferPresentationInfoMeta a(DineoutOfferPresentationInfoMeta dineoutOfferPresentationInfoMeta, ByteString byteString) {
        String str = dineoutOfferPresentationInfoMeta.subtitle;
        String str2 = dineoutOfferPresentationInfoMeta.detail;
        String str3 = dineoutOfferPresentationInfoMeta.slot_detail;
        dineoutOfferPresentationInfoMeta.getClass();
        return new DineoutOfferPresentationInfoMeta(str, str2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DineoutOfferPresentationInfoMeta)) {
            return false;
        }
        DineoutOfferPresentationInfoMeta dineoutOfferPresentationInfoMeta = (DineoutOfferPresentationInfoMeta) obj;
        return Intrinsics.e(unknownFields(), dineoutOfferPresentationInfoMeta.unknownFields()) && Intrinsics.e(this.subtitle, dineoutOfferPresentationInfoMeta.subtitle) && Intrinsics.e(this.detail, dineoutOfferPresentationInfoMeta.detail) && Intrinsics.e(this.slot_detail, dineoutOfferPresentationInfoMeta.slot_detail);
    }

    @NotNull
    public final String getDetail() {
        return this.detail;
    }

    @NotNull
    public final String getSlot_detail() {
        return this.slot_detail;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.slot_detail.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.subtitle), 37, this.detail);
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
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        com.google.android.gms.internal.ads.a.v("detail=", Internal.sanitize(this.detail), arrayList);
        com.google.android.gms.internal.ads.a.v("slot_detail=", Internal.sanitize(this.slot_detail), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "DineoutOfferPresentationInfoMeta{", "}", null, 56);
    }

    public DineoutOfferPresentationInfoMeta() {
        this(null, null, null, null, 15, null);
    }

    public DineoutOfferPresentationInfoMeta(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.subtitle = str;
        this.detail = str2;
        this.slot_detail = str3;
    }
}
