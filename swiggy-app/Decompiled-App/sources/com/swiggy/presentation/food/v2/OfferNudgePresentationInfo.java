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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bo\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\n\u0010\u001dR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b!\u0010 R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\"\u0010\u0016R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b#\u0010\u0016¨\u0006$"}, d2 = {"Lcom/swiggy/presentation/food/v2/OfferNudgePresentationInfo;", "Lcom/squareup/wire/Message;", "", "", "header_", "subheader", "", "progress", "", "show_unlock_animation", "is_coupon_unlocked", "Lcom/swiggy/presentation/food/v2/InlineImage;", "header_image", "subheader_image", "unlock_lottie", "unlock_image", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZZLcom/swiggy/presentation/food/v2/InlineImage;Lcom/swiggy/presentation/food/v2/InlineImage;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getHeader_", "()Ljava/lang/String;", "getSubheader", "I", "getProgress", "()I", "Z", "getShow_unlock_animation", "()Z", "Lcom/swiggy/presentation/food/v2/InlineImage;", "getHeader_image", "()Lcom/swiggy/presentation/food/v2/InlineImage;", "getSubheader_image", "getUnlock_lottie", "getUnlock_image", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferNudgePresentationInfo extends Message {

    @NotNull
    public static final ProtoAdapter<OfferNudgePresentationInfo> ADAPTER = new c8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OfferNudgePresentationInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.OfferNudgePresentationInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/offers_menu_progressbar_nudge.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String header_;

    @WireField(adapter = "com.swiggy.presentation.food.v2.InlineImage#ADAPTER", jsonName = "headerImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final InlineImage header_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isCouponUnlocked", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final boolean is_coupon_unlocked;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int progress;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showUnlockAnimation", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean show_unlock_animation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String subheader;

    @WireField(adapter = "com.swiggy.presentation.food.v2.InlineImage#ADAPTER", jsonName = "subheaderImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final InlineImage subheader_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unlockImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String unlock_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unlockLottie", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String unlock_lottie;

    public /* synthetic */ OfferNudgePresentationInfo(String str, String str2, int i2, boolean z, boolean z2, InlineImage inlineImage, InlineImage inlineImage2, String str3, String str4, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? false : z, (i3 & 16) != 0 ? false : z2, (i3 & 32) != 0 ? null : inlineImage, (i3 & 64) != 0 ? null : inlineImage2, (i3 & 128) != 0 ? "" : str3, (i3 & 256) != 0 ? "" : str4, (i3 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static OfferNudgePresentationInfo a(OfferNudgePresentationInfo offerNudgePresentationInfo, InlineImage inlineImage, InlineImage inlineImage2, ByteString byteString) {
        String str = offerNudgePresentationInfo.header_;
        String str2 = offerNudgePresentationInfo.subheader;
        int i2 = offerNudgePresentationInfo.progress;
        boolean z = offerNudgePresentationInfo.show_unlock_animation;
        boolean z2 = offerNudgePresentationInfo.is_coupon_unlocked;
        String str3 = offerNudgePresentationInfo.unlock_lottie;
        String str4 = offerNudgePresentationInfo.unlock_image;
        offerNudgePresentationInfo.getClass();
        return new OfferNudgePresentationInfo(str, str2, i2, z, z2, inlineImage, inlineImage2, str3, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OfferNudgePresentationInfo)) {
            return false;
        }
        OfferNudgePresentationInfo offerNudgePresentationInfo = (OfferNudgePresentationInfo) obj;
        return Intrinsics.e(unknownFields(), offerNudgePresentationInfo.unknownFields()) && Intrinsics.e(this.header_, offerNudgePresentationInfo.header_) && Intrinsics.e(this.subheader, offerNudgePresentationInfo.subheader) && this.progress == offerNudgePresentationInfo.progress && this.show_unlock_animation == offerNudgePresentationInfo.show_unlock_animation && this.is_coupon_unlocked == offerNudgePresentationInfo.is_coupon_unlocked && Intrinsics.e(this.header_image, offerNudgePresentationInfo.header_image) && Intrinsics.e(this.subheader_image, offerNudgePresentationInfo.subheader_image) && Intrinsics.e(this.unlock_lottie, offerNudgePresentationInfo.unlock_lottie) && Intrinsics.e(this.unlock_image, offerNudgePresentationInfo.unlock_image);
    }

    @NotNull
    public final String getHeader_() {
        return this.header_;
    }

    public final InlineImage getHeader_image() {
        return this.header_image;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final boolean getShow_unlock_animation() {
        return this.show_unlock_animation;
    }

    @NotNull
    public final String getSubheader() {
        return this.subheader;
    }

    public final InlineImage getSubheader_image() {
        return this.subheader_image;
    }

    @NotNull
    public final String getUnlock_image() {
        return this.unlock_image;
    }

    @NotNull
    public final String getUnlock_lottie() {
        return this.unlock_lottie;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.b(this.progress, defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.header_), 37, this.subheader), 37), 37, this.show_unlock_animation), 37, this.is_coupon_unlocked);
        InlineImage inlineImage = this.header_image;
        int iHashCode = (iC + (inlineImage != null ? inlineImage.hashCode() : 0)) * 37;
        InlineImage inlineImage2 = this.subheader_image;
        int iHashCode2 = this.unlock_image.hashCode() + defpackage.w.b((iHashCode + (inlineImage2 != null ? inlineImage2.hashCode() : 0)) * 37, 37, this.unlock_lottie);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    /* JADX INFO: renamed from: is_coupon_unlocked, reason: from getter */
    public final boolean getIs_coupon_unlocked() {
        return this.is_coupon_unlocked;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("header_=", Internal.sanitize(this.header_), arrayList);
        com.google.android.gms.internal.ads.a.v("subheader=", Internal.sanitize(this.subheader), arrayList);
        com.appsflyer.internal.k.q(this.progress, "progress=", arrayList);
        com.appsflyer.internal.k.y("show_unlock_animation=", arrayList, this.show_unlock_animation);
        com.appsflyer.internal.k.y("is_coupon_unlocked=", arrayList, this.is_coupon_unlocked);
        InlineImage inlineImage = this.header_image;
        if (inlineImage != null) {
            arrayList.add("header_image=" + inlineImage);
        }
        InlineImage inlineImage2 = this.subheader_image;
        if (inlineImage2 != null) {
            arrayList.add("subheader_image=" + inlineImage2);
        }
        com.google.android.gms.internal.ads.a.v("unlock_lottie=", Internal.sanitize(this.unlock_lottie), arrayList);
        com.google.android.gms.internal.ads.a.v("unlock_image=", Internal.sanitize(this.unlock_image), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "OfferNudgePresentationInfo{", "}", null, 56);
    }

    public OfferNudgePresentationInfo() {
        this(null, null, 0, false, false, null, null, null, null, null, 1023, null);
    }

    public OfferNudgePresentationInfo(@NotNull String str, @NotNull String str2, int i2, boolean z, boolean z2, InlineImage inlineImage, InlineImage inlineImage2, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_ = str;
        this.subheader = str2;
        this.progress = i2;
        this.show_unlock_animation = z;
        this.is_coupon_unlocked = z2;
        this.header_image = inlineImage;
        this.subheader_image = inlineImage2;
        this.unlock_lottie = str3;
        this.unlock_image = str4;
    }
}
