package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsUI;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/AdsUIDisplayTypeEnum;", "display_type", "Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails;", "differentiated_ui_media_details", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/AdsUIDisplayTypeEnum;Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/AdsUIDisplayTypeEnum;", "getDisplay_type", "()Lcom/swiggy/presentation/food/v2/AdsUIDisplayTypeEnum;", "Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails;", "getDifferentiated_ui_media_details", "()Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AdsUI extends Message {

    @NotNull
    public static final ProtoAdapter<AdsUI> ADAPTER = new n(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AdsUI.class), "type.googleapis.com/swiggy.presentation.food.v2.AdsUI", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AdsDifferentiatedMediaDetails#ADAPTER", jsonName = "differentiatedUiMediaDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final AdsDifferentiatedMediaDetails differentiated_ui_media_details;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AdsUIDisplayTypeEnum#ADAPTER", jsonName = "displayType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final AdsUIDisplayTypeEnum display_type;

    public /* synthetic */ AdsUI(AdsUIDisplayTypeEnum adsUIDisplayTypeEnum, AdsDifferentiatedMediaDetails adsDifferentiatedMediaDetails, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? AdsUIDisplayTypeEnum.ADS_UI_DISPLAY_TYPE_ENUM_INVALID.INSTANCE : adsUIDisplayTypeEnum, (i2 & 2) != 0 ? null : adsDifferentiatedMediaDetails, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static AdsUI a(AdsUI adsUI, AdsDifferentiatedMediaDetails adsDifferentiatedMediaDetails, ByteString byteString) {
        AdsUIDisplayTypeEnum adsUIDisplayTypeEnum = adsUI.display_type;
        adsUI.getClass();
        return new AdsUI(adsUIDisplayTypeEnum, adsDifferentiatedMediaDetails, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdsUI)) {
            return false;
        }
        AdsUI adsUI = (AdsUI) obj;
        return Intrinsics.e(unknownFields(), adsUI.unknownFields()) && Intrinsics.e(this.display_type, adsUI.display_type) && Intrinsics.e(this.differentiated_ui_media_details, adsUI.differentiated_ui_media_details);
    }

    public final AdsDifferentiatedMediaDetails getDifferentiated_ui_media_details() {
        return this.differentiated_ui_media_details;
    }

    @NotNull
    public final AdsUIDisplayTypeEnum getDisplay_type() {
        return this.display_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.display_type.hashCode() + (unknownFields().hashCode() * 37)) * 37;
        AdsDifferentiatedMediaDetails adsDifferentiatedMediaDetails = this.differentiated_ui_media_details;
        int iHashCode2 = iHashCode + (adsDifferentiatedMediaDetails != null ? adsDifferentiatedMediaDetails.hashCode() : 0);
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
        arrayList.add("display_type=" + this.display_type);
        AdsDifferentiatedMediaDetails adsDifferentiatedMediaDetails = this.differentiated_ui_media_details;
        if (adsDifferentiatedMediaDetails != null) {
            arrayList.add("differentiated_ui_media_details=" + adsDifferentiatedMediaDetails);
        }
        return CollectionsKt.b0(arrayList, ", ", "AdsUI{", "}", null, 56);
    }

    public AdsUI() {
        this(null, null, null, 7, null);
    }

    public AdsUI(@NotNull AdsUIDisplayTypeEnum adsUIDisplayTypeEnum, AdsDifferentiatedMediaDetails adsDifferentiatedMediaDetails, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.display_type = adsUIDisplayTypeEnum;
        this.differentiated_ui_media_details = adsDifferentiatedMediaDetails;
    }
}
