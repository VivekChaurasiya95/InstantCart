package in.swiggy.android.menupage.subpages.couponcard.fragment;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.menupage.k;
import in.swiggy.android.orderdetails.viewmodel.m;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.commons.feature.listing.base.BaseCard;
import in.swiggy.android.tejas.commons.oldapi.models.offers.CouponMenuCard;
import in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.e;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.feature.offers.PostableOfferRequest;
import in.swiggy.android.tejas.h;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.menupage.subpages.couponcard.fragment.MenuCouponCardBottomSheetViewModel$fetchCouponOffer$1", f = "MenuCouponCardBottomSheetViewModel.kt", l = {117}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuCouponCardBottomSheetViewModel$fetchCouponOffer$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56556a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: in.swiggy.android.menupage.subpages.couponcard.fragment.MenuCouponCardBottomSheetViewModel$fetchCouponOffer$1$1, reason: invalid class name */
    @c(c = "in.swiggy.android.menupage.subpages.couponcard.fragment.MenuCouponCardBottomSheetViewModel$fetchCouponOffer$1$1", f = "MenuCouponCardBottomSheetViewModel.kt", l = {119, 125}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f56557a;
        public final /* synthetic */ b b;

        /* JADX INFO: renamed from: in.swiggy.android.menupage.subpages.couponcard.fragment.MenuCouponCardBottomSheetViewModel$fetchCouponOffer$1$1$1, reason: invalid class name and collision with other inner class name */
        @c(c = "in.swiggy.android.menupage.subpages.couponcard.fragment.MenuCouponCardBottomSheetViewModel$fetchCouponOffer$1$1$1", f = "MenuCouponCardBottomSheetViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class C00941 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ b f56558a;
            public final /* synthetic */ f b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00941(b bVar, f fVar, d dVar) {
                super(2, dVar);
                this.f56558a = bVar;
                this.b = fVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object obj, d dVar) {
                return new C00941(this.f56558a, this.b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00941) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
            }

            /* JADX WARN: Code duplicated, block: B:134:0x01d2  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String title;
                String description;
                String offerTag;
                String couponCode;
                e tnc;
                List bulletTexts;
                e tnc2;
                List<String> bulletTexts2;
                in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.d dVar;
                e tnc3;
                String title2;
                boolean z;
                in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.c benefitsInfo;
                in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.c benefitsInfo2;
                List benefits;
                in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.c benefitsInfo3;
                List benefits2;
                in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.c benefitsInfo4;
                String header;
                in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.c benefitsInfo5;
                List benefits3;
                String validTill;
                List widgetList;
                List widgetList2;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                l.b(obj);
                f fVar = this.b;
                boolean z2 = fVar instanceof h;
                b bVar = this.f56558a;
                if (z2) {
                    in.swiggy.android.tejas.commons.oldapi.models.offers.a aVar = (in.swiggy.android.tejas.commons.oldapi.models.offers.a) ((in.swiggy.android.tejas.commons.api.models.a) ((h) fVar).c()).getData();
                    in.swiggy.android.tejas.commons.oldapi.models.listing.cards.a aVar2 = (((aVar == null || (widgetList2 = aVar.getWidgetList()) == null) ? 0 : widgetList2.size()) <= 0 || aVar == null || (widgetList = aVar.getWidgetList()) == null) ? null : (in.swiggy.android.tejas.commons.oldapi.models.listing.cards.a) widgetList.get(0);
                    if (aVar2 != null && (aVar2 instanceof in.swiggy.android.tejas.commons.oldapi.models.listing.b)) {
                        BaseCard baseCard = ((in.swiggy.android.tejas.commons.oldapi.models.listing.b) aVar2).mBaseCardData;
                        if (baseCard instanceof CouponMenuCard) {
                            in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.d dataCode = ((CouponMenuCard) baseCard).getDataCode();
                            bVar.t = dataCode;
                            ObservableField observableField = bVar.f56565i;
                            if (dataCode == null || (title = dataCode.getTitle()) == null) {
                                title = "";
                            }
                            observableField.f(title);
                            ObservableField observableField2 = bVar.f56566j;
                            if (dataCode == null || (description = dataCode.getDescription()) == null) {
                                description = "";
                            }
                            observableField2.f(description);
                            bVar.o.f(com.facebook.appevents.internal.e.Q(dataCode != null ? dataCode.getOfferTagColor() : null, in.swiggy.android.foodcommons.b.dark_peach));
                            ObservableField observableField3 = bVar.n;
                            ObservableField observableField4 = bVar.f56569m;
                            in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.d dVar2 = bVar.t;
                            if (dVar2 == null || (offerTag = dVar2.getOfferTag()) == null) {
                                offerTag = "";
                            }
                            observableField4.f(offerTag);
                            ObservableField observableField5 = bVar.f56567k;
                            in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.d dVar3 = bVar.t;
                            if (dVar3 == null || (couponCode = dVar3.getCouponCode()) == null) {
                                couponCode = "";
                            }
                            observableField5.f(couponCode);
                            in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.d dVar4 = bVar.t;
                            boolean zE0 = com.bumptech.glide.d.e0(dVar4 != null ? dVar4.getLogo() : null);
                            ObservableField observableField6 = bVar.f56568l;
                            if (zE0) {
                                in.swiggy.android.commons.utils.contextservice.c cVar = bVar.f56562f;
                                if (cVar == null) {
                                    Intrinsics.l("contextService");
                                    throw null;
                                }
                                int iN = bVar.T3().n(g.dimen_22dp);
                                int iN2 = bVar.T3().n(g.dimen_22dp);
                                in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.d dVar5 = bVar.t;
                                observableField6.f(in.swiggy.android.commons.utils.contextservice.c.l(cVar, iN, iN2, dVar5 != null ? dVar5.getLogo() : null, null, 56));
                            } else {
                                observableField6.f("");
                            }
                            in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.d dVar6 = bVar.t;
                            String couponCode2 = dVar6 != null ? dVar6.getCouponCode() : null;
                            if (couponCode2 == null || couponCode2.length() == 0) {
                                observableField3.f("NO CODE REQUIRED");
                            } else {
                                in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.d dVar7 = bVar.t;
                                if (dVar7 == null || (validTill = dVar7.getValidTill()) == null) {
                                    validTill = "";
                                }
                                observableField3.f(validTill);
                            }
                            ObservableArrayList observableArrayList = bVar.p;
                            observableArrayList.clear();
                            in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.d dVar8 = bVar.t;
                            if (((dVar8 == null || (benefitsInfo5 = dVar8.getBenefitsInfo()) == null || (benefits3 = benefitsInfo5.getBenefits()) == null) ? 0 : benefits3.size()) > 0) {
                                in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.d dVar9 = bVar.t;
                                if (dVar9 != null && (benefitsInfo4 = dVar9.getBenefitsInfo()) != null && (header = benefitsInfo4.getHeader()) != null) {
                                    observableArrayList.add(new in.swiggy.android.menupage.subpages.couponcard.viewmodels.b(header, TextStyle.HEADER5, false));
                                }
                                in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.d dVar10 = bVar.t;
                                if (dVar10 != null && (benefitsInfo3 = dVar10.getBenefitsInfo()) != null && (benefits2 = benefitsInfo3.getBenefits()) != null) {
                                    Iterator it = benefits2.iterator();
                                    while (it.hasNext()) {
                                        observableArrayList.add(new in.swiggy.android.menupage.subpages.couponcard.viewmodels.a((in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.b) it.next()));
                                    }
                                }
                            }
                            in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.d dVar11 = bVar.t;
                            if (dVar11 != null && (tnc2 = dVar11.getTnc()) != null && (bulletTexts2 = tnc2.getBulletTexts()) != null) {
                                List list = bulletTexts2;
                                if (!list.isEmpty() && (dVar = bVar.t) != null && (tnc3 = dVar.getTnc()) != null && (title2 = tnc3.getTitle()) != null) {
                                    TextStyle textStyle = TextStyle.BODY1_MEDIUM;
                                    in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.d dVar12 = bVar.t;
                                    if (((dVar12 == null || (benefitsInfo2 = dVar12.getBenefitsInfo()) == null || (benefits = benefitsInfo2.getBenefits()) == null) ? 0 : benefits.size()) <= 0) {
                                        z = false;
                                    } else {
                                        in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.d dVar13 = bVar.t;
                                        if (((dVar13 == null || (benefitsInfo = dVar13.getBenefitsInfo()) == null) ? null : benefitsInfo.getHeader()) != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                    }
                                    observableArrayList.add(new in.swiggy.android.menupage.subpages.couponcard.viewmodels.b(title2, textStyle, z));
                                }
                                bVar.y.f(Boolean.valueOf(!list.isEmpty()));
                                for (String str : bulletTexts2) {
                                    if (str.length() > 0) {
                                        observableArrayList.add(new in.swiggy.android.menupage.subpages.couponcard.viewmodels.c(str));
                                    }
                                }
                            }
                            observableArrayList.add(new m());
                            in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.d dVar14 = bVar.t;
                            if (((dVar14 == null || (tnc = dVar14.getTnc()) == null || (bulletTexts = tnc.getBulletTexts()) == null) ? 0 : bulletTexts.size()) == 0) {
                                bVar.q.f(false);
                            }
                            ObservableField observableField7 = bVar.u;
                            in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.d dVar15 = bVar.t;
                            String validTill2 = dVar15 != null ? dVar15.getValidTill() : null;
                            if (validTill2 == null) {
                                validTill2 = "";
                            }
                            in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.d dVar16 = bVar.t;
                            String description2 = dVar16 != null ? dVar16.getDescription() : null;
                            String str2 = description2 != null ? description2 : "";
                            if (validTill2.length() > 0 && str2.length() > 0) {
                                SpannableString spannableString = new SpannableString(bVar.T3().d(k.dot_separated_strings, validTill2, str2));
                                spannableString.setSpan(new ForegroundColorSpan(bVar.T3().a(in.swiggy.android.dls.g.errorRed1)), 0, validTill2.length(), 34);
                                observableField7.f(spannableString);
                            } else if (validTill2.length() != 0 || str2.length() <= 0) {
                                SpannableString spannableString2 = new SpannableString(validTill2);
                                spannableString2.setSpan(new ForegroundColorSpan(bVar.T3().a(in.swiggy.android.dls.g.errorRed1)), 0, validTill2.length(), 34);
                                observableField7.f(spannableString2);
                            } else {
                                observableField7.f(new SpannableString(str2));
                            }
                        }
                    }
                } else if (fVar instanceof in.swiggy.android.tejas.g) {
                    s sVarA = ((in.swiggy.android.tejas.g) fVar).a();
                    in.swiggy.android.viewmodelfactoryutils.f fVar2 = bVar.v;
                    a aVar3 = bVar.E;
                    bVar.s.f(true);
                    if (sVarA instanceof q) {
                        fVar2.W3(2, new in.swiggy.android.feature.web.viewmodel.b(aVar3), in.swiggy.android.constants.h.a("MenuCouponCardBottomSheetViewModel"));
                    } else if (sVarA instanceof in.swiggy.android.tejas.commons.error.g) {
                        fVar2.W3(1, new in.swiggy.android.feature.web.viewmodel.b(aVar3), in.swiggy.android.constants.h.a("MenuCouponCardBottomSheetViewModel"));
                    } else {
                        fVar2.W3(0, new in.swiggy.android.feature.web.viewmodel.b(aVar3), in.swiggy.android.constants.h.a("MenuCouponCardBottomSheetViewModel"));
                    }
                }
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(b bVar, d dVar) {
            super(2, dVar);
            this.b = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x005c, code lost:
        
            if (kotlinx.coroutines.n.D(r13, r1, r12) == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            AnonymousClass1 anonymousClass1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f56557a;
            b bVar = this.b;
            if (i2 != 0) {
                if (i2 == 1) {
                    l.b(obj);
                    anonymousClass1 = this;
                } else {
                    if (i2 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                return Unit.f87273a;
            }
            l.b(obj);
            in.swiggy.koordinates.compass.core.b bVar2 = bVar.f56563g;
            if (bVar2 == null) {
                Intrinsics.l("locationContext");
                throw null;
            }
            in.swiggy.koordinates.core.e eVar = ((j) ((in.swiggy.koordinates.compass.impl.c) bVar2).f85010f.getValue()).f84864a;
            in.swiggy.android.tejas.feature.offers.a aVar = bVar.f56560d;
            if (aVar == null) {
                Intrinsics.l("manager");
                throw null;
            }
            PostableOfferRequest postableOfferRequest = bVar.w;
            double d2 = eVar.f85061a;
            double d3 = eVar.b;
            this.f56557a = 1;
            anonymousClass1 = this;
            obj = aVar.a(postableOfferRequest, d2, d3, anonymousClass1);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
            bVar.r.f(false);
            kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
            kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
            C00941 c00941 = new C00941(bVar, (f) obj, null);
            anonymousClass1.f56557a = 2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuCouponCardBottomSheetViewModel$fetchCouponOffer$1(b bVar, d dVar) {
        super(2, dVar);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new MenuCouponCardBottomSheetViewModel$fetchCouponOffer$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuCouponCardBottomSheetViewModel$fetchCouponOffer$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f56556a;
        if (i2 == 0) {
            l.b(obj);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, null);
            this.f56556a = 1;
            if (n.D(dVar, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
