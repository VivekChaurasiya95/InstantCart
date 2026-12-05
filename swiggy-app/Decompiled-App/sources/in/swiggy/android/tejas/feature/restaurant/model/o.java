package in.swiggy.android.tejas.feature.restaurant.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class o {
    private final CtaBehaviourType behaviour;

    @NotNull
    private final String cityId;
    private final CTA cta;

    @NotNull
    private final String ctaSubtitle;

    @NotNull
    private final String ctaTitle;
    private final Integer ctaVisibilityOnScrollPercentage;

    @NotNull
    private final String cta_title_half_card;
    private final boolean hasTrialPlan;

    @NotNull
    private final String offerCallout;

    @NotNull
    private final String offerCalloutTextColor;

    @NotNull
    private final ArrayList<in.swiggy.android.tejas.superV2.collection.g> planV2;

    @NotNull
    private final ArrayList<in.swiggy.android.tejas.superV2.collection.g> plans;

    @NotNull
    private final String plansTitle;

    @NotNull
    private final String secondaryOfferCallout;

    @NotNull
    private final String secondaryOfferCalloutTextColor;
    private final in.swiggy.android.tejas.superV2.collection.g trial_plan;

    public o(String str, String str2, String str3, String str4, String str5, String str6, ArrayList arrayList, ArrayList arrayList2, in.swiggy.android.tejas.superV2.collection.g gVar, boolean z, String str7, String str8, String str9, CtaBehaviourType ctaBehaviourType, Integer num, CTA cta) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        androidx.compose.ui.unit.a.D(str6, str7, str8, str9);
        this.ctaTitle = str;
        this.ctaSubtitle = str2;
        this.offerCallout = str3;
        this.secondaryOfferCallout = str4;
        this.plansTitle = str5;
        this.cityId = str6;
        this.plans = arrayList;
        this.planV2 = arrayList2;
        this.trial_plan = gVar;
        this.hasTrialPlan = z;
        this.cta_title_half_card = str7;
        this.offerCalloutTextColor = str8;
        this.secondaryOfferCalloutTextColor = str9;
        this.behaviour = ctaBehaviourType;
        this.ctaVisibilityOnScrollPercentage = num;
        this.cta = cta;
    }

    public final CtaBehaviourType a() {
        return this.behaviour;
    }

    public final String b() {
        return this.cityId;
    }

    public final CTA c() {
        return this.cta;
    }

    public final String d() {
        return this.ctaSubtitle;
    }

    public final String e() {
        return this.ctaTitle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.ctaTitle, oVar.ctaTitle) && Intrinsics.e(this.ctaSubtitle, oVar.ctaSubtitle) && Intrinsics.e(this.offerCallout, oVar.offerCallout) && Intrinsics.e(this.secondaryOfferCallout, oVar.secondaryOfferCallout) && Intrinsics.e(this.plansTitle, oVar.plansTitle) && Intrinsics.e(this.cityId, oVar.cityId) && Intrinsics.e(this.plans, oVar.plans) && Intrinsics.e(this.planV2, oVar.planV2) && Intrinsics.e(this.trial_plan, oVar.trial_plan) && this.hasTrialPlan == oVar.hasTrialPlan && Intrinsics.e(this.cta_title_half_card, oVar.cta_title_half_card) && Intrinsics.e(this.offerCalloutTextColor, oVar.offerCalloutTextColor) && Intrinsics.e(this.secondaryOfferCalloutTextColor, oVar.secondaryOfferCalloutTextColor) && this.behaviour == oVar.behaviour && Intrinsics.e(this.ctaVisibilityOnScrollPercentage, oVar.ctaVisibilityOnScrollPercentage) && Intrinsics.e(this.cta, oVar.cta);
    }

    public final String f() {
        return this.cta_title_half_card;
    }

    public final String g() {
        return this.offerCallout;
    }

    public final String h() {
        return this.offerCalloutTextColor;
    }

    public final int hashCode() {
        int iHashCode = (this.planV2.hashCode() + ((this.plans.hashCode() + w.b(w.b(w.b(w.b(w.b(this.ctaTitle.hashCode() * 31, 31, this.ctaSubtitle), 31, this.offerCallout), 31, this.secondaryOfferCallout), 31, this.plansTitle), 31, this.cityId)) * 31)) * 31;
        in.swiggy.android.tejas.superV2.collection.g gVar = this.trial_plan;
        int iB = w.b(w.b(w.b(w.c((iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31, 31, this.hasTrialPlan), 31, this.cta_title_half_card), 31, this.offerCalloutTextColor), 31, this.secondaryOfferCalloutTextColor);
        CtaBehaviourType ctaBehaviourType = this.behaviour;
        int iHashCode2 = (iB + (ctaBehaviourType == null ? 0 : ctaBehaviourType.hashCode())) * 31;
        Integer num = this.ctaVisibilityOnScrollPercentage;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        CTA cta = this.cta;
        return iHashCode3 + (cta != null ? cta.hashCode() : 0);
    }

    public final ArrayList i() {
        return this.planV2;
    }

    public final String j() {
        return this.plansTitle;
    }

    public final String k() {
        return this.secondaryOfferCallout;
    }

    public final String l() {
        return this.secondaryOfferCalloutTextColor;
    }

    public final String toString() {
        String str = this.ctaTitle;
        String str2 = this.ctaSubtitle;
        String str3 = this.offerCallout;
        String str4 = this.secondaryOfferCallout;
        String str5 = this.plansTitle;
        String str6 = this.cityId;
        ArrayList<in.swiggy.android.tejas.superV2.collection.g> arrayList = this.plans;
        ArrayList<in.swiggy.android.tejas.superV2.collection.g> arrayList2 = this.planV2;
        in.swiggy.android.tejas.superV2.collection.g gVar = this.trial_plan;
        boolean z = this.hasTrialPlan;
        String str7 = this.cta_title_half_card;
        String str8 = this.offerCalloutTextColor;
        String str9 = this.secondaryOfferCalloutTextColor;
        CtaBehaviourType ctaBehaviourType = this.behaviour;
        Integer num = this.ctaVisibilityOnScrollPercentage;
        CTA cta = this.cta;
        StringBuilder sbW = w.w("SuperPlanWidget(ctaTitle=", str, ", ctaSubtitle=", str2, ", offerCallout=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", secondaryOfferCallout=", str4, ", plansTitle=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", cityId=", str6, ", plans=");
        sbW.append(arrayList);
        sbW.append(", planV2=");
        sbW.append(arrayList2);
        sbW.append(", trial_plan=");
        sbW.append(gVar);
        sbW.append(", hasTrialPlan=");
        sbW.append(z);
        sbW.append(", cta_title_half_card=");
        androidx.compose.ui.unit.a.z(sbW, str7, ", offerCalloutTextColor=", str8, ", secondaryOfferCalloutTextColor=");
        sbW.append(str9);
        sbW.append(", behaviour=");
        sbW.append(ctaBehaviourType);
        sbW.append(", ctaVisibilityOnScrollPercentage=");
        sbW.append(num);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(")");
        return sbW.toString();
    }
}
