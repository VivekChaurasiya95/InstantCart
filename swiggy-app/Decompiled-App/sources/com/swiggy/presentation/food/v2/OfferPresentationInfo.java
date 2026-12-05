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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/OfferPresentationInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/OfferIcon;", "icon", "", "short_description", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/OfferIcon;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/OfferIcon;", "getIcon", "()Lcom/swiggy/presentation/food/v2/OfferIcon;", "Ljava/lang/String;", "getShort_description", "()Ljava/lang/String;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferPresentationInfo extends Message {

    @NotNull
    public static final ProtoAdapter<OfferPresentationInfo> ADAPTER = new d8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OfferPresentationInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.OfferPresentationInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.OfferIcon#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final OfferIcon icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "shortDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String short_description;

    public /* synthetic */ OfferPresentationInfo(OfferIcon offerIcon, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : offerIcon, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static OfferPresentationInfo a(OfferPresentationInfo offerPresentationInfo, OfferIcon offerIcon, ByteString byteString) {
        String str = offerPresentationInfo.short_description;
        offerPresentationInfo.getClass();
        return new OfferPresentationInfo(offerIcon, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OfferPresentationInfo)) {
            return false;
        }
        OfferPresentationInfo offerPresentationInfo = (OfferPresentationInfo) obj;
        return Intrinsics.e(unknownFields(), offerPresentationInfo.unknownFields()) && Intrinsics.e(this.icon, offerPresentationInfo.icon) && Intrinsics.e(this.short_description, offerPresentationInfo.short_description);
    }

    public final OfferIcon getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getShort_description() {
        return this.short_description;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        OfferIcon offerIcon = this.icon;
        int iHashCode2 = this.short_description.hashCode() + ((iHashCode + (offerIcon != null ? offerIcon.hashCode() : 0)) * 37);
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
        OfferIcon offerIcon = this.icon;
        if (offerIcon != null) {
            arrayList.add("icon=" + offerIcon);
        }
        com.google.android.gms.internal.ads.a.v("short_description=", Internal.sanitize(this.short_description), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "OfferPresentationInfo{", "}", null, 56);
    }

    public OfferPresentationInfo() {
        this(null, null, null, 7, null);
    }

    public OfferPresentationInfo(OfferIcon offerIcon, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.icon = offerIcon;
        this.short_description = str;
    }
}
