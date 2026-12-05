package in.swiggy.android.tejas.feature.offers.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010%\u001a\u0004\u0018\u00010$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010)\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u0004\u001a\u0004\b*\u0010\u0006R\u0017\u0010+\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b+\u0010\t\u001a\u0004\b+\u0010\u000b¨\u0006,"}, d2 = {"Lin/swiggy/android/tejas/feature/offers/model/CouponEntity;", "Landroid/os/Parcelable;", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "", "applicable", "Z", "getApplicable", "()Z", EntityTileTextContainer.TITLE, "getTitle", "subtitle", "getSubtitle", "emphasisedSubtitle", "getEmphasisedSubtitle", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "getDescription", "logo", "getLogo", "ribbonText", "getRibbonText", "validityText", "getValidityText", "Lin/swiggy/android/tejas/feature/offers/model/OfferTagInfoEntity;", "offerTag", "Lin/swiggy/android/tejas/feature/offers/model/OfferTagInfoEntity;", "getOfferTag", "()Lin/swiggy/android/tejas/feature/offers/model/OfferTagInfoEntity;", "Lin/swiggy/android/tejas/feature/offers/model/CouponTncEntity;", "tnc", "Lin/swiggy/android/tejas/feature/offers/model/CouponTncEntity;", "getTnc", "()Lin/swiggy/android/tejas/feature/offers/model/CouponTncEntity;", "Lin/swiggy/android/tejas/feature/offers/model/BenefitsInfoEntity;", "benefitsInfo", "Lin/swiggy/android/tejas/feature/offers/model/BenefitsInfoEntity;", "getBenefitsInfo", "()Lin/swiggy/android/tejas/feature/offers/model/BenefitsInfoEntity;", "ctaText", "getCtaText", "isDoubleOffer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CouponEntity implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CouponEntity> CREATOR = new a();
    private final boolean applicable;
    private final BenefitsInfoEntity benefitsInfo;
    private final String ctaText;
    private final String description;
    private final String emphasisedSubtitle;
    private final String id;
    private final boolean isDoubleOffer;
    private final String logo;
    private final OfferTagInfoEntity offerTag;
    private final String ribbonText;
    private final String subtitle;
    private final String title;
    private final CouponTncEntity tnc;
    private final String validityText;

    public static final class a implements Parcelable.Creator {
        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v0 ??, still in use, count: 1, list:
              (r1v0 ?? I:??[OBJECT, ARRAY]) from 0x0086: RETURN (r1v0 ?? I:??[OBJECT, ARRAY]) (LINE:56)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
            */
        @Override // android.os.Parcelable.Creator
        public final java.lang.Object createFromParcel(
        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v0 ??, still in use, count: 1, list:
              (r1v0 ?? I:??[OBJECT, ARRAY]) from 0x0086: RETURN (r1v0 ?? I:??[OBJECT, ARRAY]) (LINE:56)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            */
        /*  JADX ERROR: Method generation error
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r18v0 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
            	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
            */

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new CouponEntity[i2];
        }
    }

    public CouponEntity(String str, boolean z, String str2, String str3, String str4, String str5, String str6, String str7, String str8, OfferTagInfoEntity offerTagInfoEntity, CouponTncEntity couponTncEntity, BenefitsInfoEntity benefitsInfoEntity, String str9, boolean z2) {
        this.id = str;
        this.applicable = z;
        this.title = str2;
        this.subtitle = str3;
        this.emphasisedSubtitle = str4;
        this.description = str5;
        this.logo = str6;
        this.ribbonText = str7;
        this.validityText = str8;
        this.offerTag = offerTagInfoEntity;
        this.tnc = couponTncEntity;
        this.benefitsInfo = benefitsInfoEntity;
        this.ctaText = str9;
        this.isDoubleOffer = z2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponEntity)) {
            return false;
        }
        CouponEntity couponEntity = (CouponEntity) obj;
        return Intrinsics.e(this.id, couponEntity.id) && this.applicable == couponEntity.applicable && Intrinsics.e(this.title, couponEntity.title) && Intrinsics.e(this.subtitle, couponEntity.subtitle) && Intrinsics.e(this.emphasisedSubtitle, couponEntity.emphasisedSubtitle) && Intrinsics.e(this.description, couponEntity.description) && Intrinsics.e(this.logo, couponEntity.logo) && Intrinsics.e(this.ribbonText, couponEntity.ribbonText) && Intrinsics.e(this.validityText, couponEntity.validityText) && Intrinsics.e(this.offerTag, couponEntity.offerTag) && Intrinsics.e(this.tnc, couponEntity.tnc) && Intrinsics.e(this.benefitsInfo, couponEntity.benefitsInfo) && Intrinsics.e(this.ctaText, couponEntity.ctaText) && this.isDoubleOffer == couponEntity.isDoubleOffer;
    }

    public final int hashCode() {
        String str = this.id;
        int iC = w.c((str == null ? 0 : str.hashCode()) * 31, 31, this.applicable);
        String str2 = this.title;
        int iHashCode = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.emphasisedSubtitle;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.description;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.logo;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.ribbonText;
        int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.validityText;
        int iHashCode7 = (iHashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31;
        OfferTagInfoEntity offerTagInfoEntity = this.offerTag;
        int iHashCode8 = (iHashCode7 + (offerTagInfoEntity == null ? 0 : offerTagInfoEntity.hashCode())) * 31;
        CouponTncEntity couponTncEntity = this.tnc;
        int iHashCode9 = (iHashCode8 + (couponTncEntity == null ? 0 : couponTncEntity.hashCode())) * 31;
        BenefitsInfoEntity benefitsInfoEntity = this.benefitsInfo;
        int iHashCode10 = (iHashCode9 + (benefitsInfoEntity == null ? 0 : benefitsInfoEntity.hashCode())) * 31;
        String str9 = this.ctaText;
        return Boolean.hashCode(this.isDoubleOffer) + ((iHashCode10 + (str9 != null ? str9.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.id;
        boolean z = this.applicable;
        String str2 = this.title;
        String str3 = this.subtitle;
        String str4 = this.emphasisedSubtitle;
        String str5 = this.description;
        String str6 = this.logo;
        String str7 = this.ribbonText;
        String str8 = this.validityText;
        OfferTagInfoEntity offerTagInfoEntity = this.offerTag;
        CouponTncEntity couponTncEntity = this.tnc;
        BenefitsInfoEntity benefitsInfoEntity = this.benefitsInfo;
        String str9 = this.ctaText;
        boolean z2 = this.isDoubleOffer;
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("CouponEntity(id=", str, ", applicable=", z, ", title=");
        androidx.compose.ui.unit.a.z(sbR, str2, ", subtitle=", str3, ", emphasisedSubtitle=");
        androidx.compose.ui.unit.a.z(sbR, str4, ", description=", str5, ", logo=");
        androidx.compose.ui.unit.a.z(sbR, str6, ", ribbonText=", str7, ", validityText=");
        sbR.append(str8);
        sbR.append(", offerTag=");
        sbR.append(offerTagInfoEntity);
        sbR.append(", tnc=");
        sbR.append(couponTncEntity);
        sbR.append(", benefitsInfo=");
        sbR.append(benefitsInfoEntity);
        sbR.append(", ctaText=");
        return x0.n(sbR, str9, ", isDoubleOffer=", z2, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.id);
        parcel.writeInt(this.applicable ? 1 : 0);
        parcel.writeString(this.title);
        parcel.writeString(this.subtitle);
        parcel.writeString(this.emphasisedSubtitle);
        parcel.writeString(this.description);
        parcel.writeString(this.logo);
        parcel.writeString(this.ribbonText);
        parcel.writeString(this.validityText);
        OfferTagInfoEntity offerTagInfoEntity = this.offerTag;
        if (offerTagInfoEntity == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            offerTagInfoEntity.writeToParcel(parcel, i2);
        }
        CouponTncEntity couponTncEntity = this.tnc;
        if (couponTncEntity == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            couponTncEntity.writeToParcel(parcel, i2);
        }
        BenefitsInfoEntity benefitsInfoEntity = this.benefitsInfo;
        if (benefitsInfoEntity == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            benefitsInfoEntity.writeToParcel(parcel, i2);
        }
        parcel.writeString(this.ctaText);
        parcel.writeInt(this.isDoubleOffer ? 1 : 0);
    }

    public CouponEntity() {
        this(null, false, null, null, null, null, null, null, null, null, null, null, null, false);
    }
}
