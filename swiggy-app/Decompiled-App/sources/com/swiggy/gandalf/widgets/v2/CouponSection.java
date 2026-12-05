package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001*Ba\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR \u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0015\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001b\u0010\u0017R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010$\u001a\u0004\b%\u0010&R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CouponSection;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType;", "type", "", "Lcom/swiggy/gandalf/widgets/v2/Coupon;", "coupons", "title_icon_lottie_id", "Lcom/swiggy/gandalf/widgets/v2/CouponSectionTitleFlashMessage;", "message", "", "new_section_indicator", "Lcom/swiggy/gandalf/widgets/v2/CouponMetaInfo;", "meta_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType;Ljava/util/List;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/CouponSectionTitleFlashMessage;ZLcom/swiggy/gandalf/widgets/v2/CouponMetaInfo;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType;", "getType", "()Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType;", "getTitle_icon_lottie_id", "getTitle_icon_lottie_id$annotations", "()V", "Lcom/swiggy/gandalf/widgets/v2/CouponSectionTitleFlashMessage;", "getMessage", "()Lcom/swiggy/gandalf/widgets/v2/CouponSectionTitleFlashMessage;", "Z", "getNew_section_indicator", "()Z", "Lcom/swiggy/gandalf/widgets/v2/CouponMetaInfo;", "getMeta_info", "()Lcom/swiggy/gandalf/widgets/v2/CouponMetaInfo;", "Ljava/util/List;", "getCoupons", "()Ljava/util/List;", "CouponSectionType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CouponSection extends Message {

    @NotNull
    public static final ProtoAdapter<CouponSection> ADAPTER = new s4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CouponSection.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CouponSection", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/coupons.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Coupon#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<Coupon> coupons;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CouponSectionTitleFlashMessage#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final CouponSectionTitleFlashMessage message;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CouponMetaInfo#ADAPTER", jsonName = "metaInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final CouponMetaInfo meta_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "newSectionIndicator", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean new_section_indicator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleIconLottieId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String title_icon_lottie_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CouponSection$CouponSectionType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final CouponSectionType type;

    public CouponSection(String str, CouponSectionType couponSectionType, List list, String str2, CouponSectionTitleFlashMessage couponSectionTitleFlashMessage, boolean z, CouponMetaInfo couponMetaInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? CouponSectionType.COUPON_SECTION_TYPE_INVALID.INSTANCE : couponSectionType, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? null : couponSectionTitleFlashMessage, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? null : couponMetaInfo, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static CouponSection a(CouponSection couponSection, List list, CouponSectionTitleFlashMessage couponSectionTitleFlashMessage, CouponMetaInfo couponMetaInfo, ByteString byteString) {
        String str = couponSection.title;
        CouponSectionType couponSectionType = couponSection.type;
        String str2 = couponSection.title_icon_lottie_id;
        boolean z = couponSection.new_section_indicator;
        couponSection.getClass();
        return new CouponSection(str, couponSectionType, list, str2, couponSectionTitleFlashMessage, z, couponMetaInfo, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getTitle_icon_lottie_id$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CouponSection)) {
            return false;
        }
        CouponSection couponSection = (CouponSection) obj;
        return Intrinsics.e(unknownFields(), couponSection.unknownFields()) && Intrinsics.e(this.title, couponSection.title) && Intrinsics.e(this.type, couponSection.type) && Intrinsics.e(this.coupons, couponSection.coupons) && Intrinsics.e(this.title_icon_lottie_id, couponSection.title_icon_lottie_id) && Intrinsics.e(this.message, couponSection.message) && this.new_section_indicator == couponSection.new_section_indicator && Intrinsics.e(this.meta_info, couponSection.meta_info);
    }

    @NotNull
    public final List<Coupon> getCoupons() {
        return this.coupons;
    }

    public final CouponSectionTitleFlashMessage getMessage() {
        return this.message;
    }

    public final CouponMetaInfo getMeta_info() {
        return this.meta_info;
    }

    public final boolean getNew_section_indicator() {
        return this.new_section_indicator;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTitle_icon_lottie_id() {
        return this.title_icon_lottie_id;
    }

    @NotNull
    public final CouponSectionType getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.d((this.type.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title)) * 37, 37, this.coupons), 37, this.title_icon_lottie_id);
        CouponSectionTitleFlashMessage couponSectionTitleFlashMessage = this.message;
        int iC = defpackage.w.c((iB + (couponSectionTitleFlashMessage != null ? couponSectionTitleFlashMessage.hashCode() : 0)) * 37, 37, this.new_section_indicator);
        CouponMetaInfo couponMetaInfo = this.meta_info;
        int iHashCode = iC + (couponMetaInfo != null ? couponMetaInfo.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        arrayList.add("type=" + this.type);
        if (!this.coupons.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("coupons=", arrayList, this.coupons);
        }
        com.google.android.gms.internal.ads.a.v("title_icon_lottie_id=", Internal.sanitize(this.title_icon_lottie_id), arrayList);
        CouponSectionTitleFlashMessage couponSectionTitleFlashMessage = this.message;
        if (couponSectionTitleFlashMessage != null) {
            arrayList.add("message=" + couponSectionTitleFlashMessage);
        }
        com.appsflyer.internal.k.y("new_section_indicator=", arrayList, this.new_section_indicator);
        CouponMetaInfo couponMetaInfo = this.meta_info;
        if (couponMetaInfo != null) {
            arrayList.add("meta_info=" + couponMetaInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "CouponSection{", "}", null, 56);
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\b\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "COUPON_SECTION_TYPE_INVALID", "COUPON_SECTION_TYPE_BEST_COUPONS", "COUPON_SECTION_TYPE_GREAT_DEALS", "COUPON_SECTION_TYPE_MORE_OFFERS", "COUPON_SECTION_TYPE_PAYMENT_OFFERS", "COUPON_SECTION_TYPE_APPLIED_OFFERS", "COUPON_SECTION_TYPE_RECOMMENDED_OFFERS", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType$COUPON_SECTION_TYPE_APPLIED_OFFERS;", "Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType$COUPON_SECTION_TYPE_BEST_COUPONS;", "Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType$COUPON_SECTION_TYPE_GREAT_DEALS;", "Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType$COUPON_SECTION_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType$COUPON_SECTION_TYPE_MORE_OFFERS;", "Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType$COUPON_SECTION_TYPE_PAYMENT_OFFERS;", "Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType$COUPON_SECTION_TYPE_RECOMMENDED_OFFERS;", "Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class CouponSectionType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<CouponSectionType> ADAPTER = new t4(kotlin.jvm.internal.q.a(CouponSectionType.class), Syntax.PROTO_3, COUPON_SECTION_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26703a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType$COUPON_SECTION_TYPE_APPLIED_OFFERS;", "Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class COUPON_SECTION_TYPE_APPLIED_OFFERS extends CouponSectionType {

            @NotNull
            public static final COUPON_SECTION_TYPE_APPLIED_OFFERS INSTANCE = new COUPON_SECTION_TYPE_APPLIED_OFFERS();

            private COUPON_SECTION_TYPE_APPLIED_OFFERS() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof COUPON_SECTION_TYPE_APPLIED_OFFERS);
            }

            public final int hashCode() {
                return 1914611954;
            }

            public final String toString() {
                return "COUPON_SECTION_TYPE_APPLIED_OFFERS";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType$COUPON_SECTION_TYPE_BEST_COUPONS;", "Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class COUPON_SECTION_TYPE_BEST_COUPONS extends CouponSectionType {

            @NotNull
            public static final COUPON_SECTION_TYPE_BEST_COUPONS INSTANCE = new COUPON_SECTION_TYPE_BEST_COUPONS();

            private COUPON_SECTION_TYPE_BEST_COUPONS() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof COUPON_SECTION_TYPE_BEST_COUPONS);
            }

            public final int hashCode() {
                return 9222411;
            }

            public final String toString() {
                return "COUPON_SECTION_TYPE_BEST_COUPONS";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType$COUPON_SECTION_TYPE_GREAT_DEALS;", "Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class COUPON_SECTION_TYPE_GREAT_DEALS extends CouponSectionType {

            @NotNull
            public static final COUPON_SECTION_TYPE_GREAT_DEALS INSTANCE = new COUPON_SECTION_TYPE_GREAT_DEALS();

            private COUPON_SECTION_TYPE_GREAT_DEALS() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof COUPON_SECTION_TYPE_GREAT_DEALS);
            }

            public final int hashCode() {
                return -887371140;
            }

            public final String toString() {
                return "COUPON_SECTION_TYPE_GREAT_DEALS";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType$COUPON_SECTION_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class COUPON_SECTION_TYPE_INVALID extends CouponSectionType {

            @NotNull
            public static final COUPON_SECTION_TYPE_INVALID INSTANCE = new COUPON_SECTION_TYPE_INVALID();

            private COUPON_SECTION_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof COUPON_SECTION_TYPE_INVALID);
            }

            public final int hashCode() {
                return -768899394;
            }

            public final String toString() {
                return "COUPON_SECTION_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType$COUPON_SECTION_TYPE_MORE_OFFERS;", "Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class COUPON_SECTION_TYPE_MORE_OFFERS extends CouponSectionType {

            @NotNull
            public static final COUPON_SECTION_TYPE_MORE_OFFERS INSTANCE = new COUPON_SECTION_TYPE_MORE_OFFERS();

            private COUPON_SECTION_TYPE_MORE_OFFERS() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof COUPON_SECTION_TYPE_MORE_OFFERS);
            }

            public final int hashCode() {
                return -1118981336;
            }

            public final String toString() {
                return "COUPON_SECTION_TYPE_MORE_OFFERS";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType$COUPON_SECTION_TYPE_PAYMENT_OFFERS;", "Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class COUPON_SECTION_TYPE_PAYMENT_OFFERS extends CouponSectionType {

            @NotNull
            public static final COUPON_SECTION_TYPE_PAYMENT_OFFERS INSTANCE = new COUPON_SECTION_TYPE_PAYMENT_OFFERS();

            private COUPON_SECTION_TYPE_PAYMENT_OFFERS() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof COUPON_SECTION_TYPE_PAYMENT_OFFERS);
            }

            public final int hashCode() {
                return 1911065417;
            }

            public final String toString() {
                return "COUPON_SECTION_TYPE_PAYMENT_OFFERS";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType$COUPON_SECTION_TYPE_RECOMMENDED_OFFERS;", "Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class COUPON_SECTION_TYPE_RECOMMENDED_OFFERS extends CouponSectionType {

            @NotNull
            public static final COUPON_SECTION_TYPE_RECOMMENDED_OFFERS INSTANCE = new COUPON_SECTION_TYPE_RECOMMENDED_OFFERS();

            private COUPON_SECTION_TYPE_RECOMMENDED_OFFERS() {
                super(6, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof COUPON_SECTION_TYPE_RECOMMENDED_OFFERS);
            }

            public final int hashCode() {
                return 1174010068;
            }

            public final String toString() {
                return "COUPON_SECTION_TYPE_RECOMMENDED_OFFERS";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/CouponSection$CouponSectionType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends CouponSectionType {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.gandalf.widgets.v2.CouponSection.CouponSectionType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27090a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private CouponSectionType(int i2) {
            this.f26703a = i2;
        }

        @NotNull
        public static final CouponSectionType fromValue(int i2) {
            switch (i2) {
                case 0:
                    return COUPON_SECTION_TYPE_INVALID.INSTANCE;
                case 1:
                    return COUPON_SECTION_TYPE_BEST_COUPONS.INSTANCE;
                case 2:
                    return COUPON_SECTION_TYPE_GREAT_DEALS.INSTANCE;
                case 3:
                    return COUPON_SECTION_TYPE_MORE_OFFERS.INSTANCE;
                case 4:
                    return COUPON_SECTION_TYPE_PAYMENT_OFFERS.INSTANCE;
                case 5:
                    return COUPON_SECTION_TYPE_APPLIED_OFFERS.INSTANCE;
                case 6:
                    return COUPON_SECTION_TYPE_RECOMMENDED_OFFERS.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27090a() {
            return this.f26703a;
        }

        public /* synthetic */ CouponSectionType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public CouponSection() {
        this(null, null, null, null, null, false, null, null, 255, null);
    }

    public CouponSection(@NotNull String str, @NotNull CouponSectionType couponSectionType, @NotNull List<Coupon> list, @NotNull String str2, CouponSectionTitleFlashMessage couponSectionTitleFlashMessage, boolean z, CouponMetaInfo couponMetaInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.type = couponSectionType;
        this.title_icon_lottie_id = str2;
        this.message = couponSectionTitleFlashMessage;
        this.new_section_indicator = z;
        this.meta_info = couponMetaInfo;
        this.coupons = Internal.immutableCopyOf("coupons", list);
    }
}
