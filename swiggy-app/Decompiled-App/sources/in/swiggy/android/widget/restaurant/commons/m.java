package in.swiggy.android.widget.restaurant.commons;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableInt;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneLogo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SwiggyOneBadgeType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f77220a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f77221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f77222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f77223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f77224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f77225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f77226h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Drawable f77227i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f77228j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f77229k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f77230l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f77231m;
    public final ObservableInt n;
    public final ObservableInt o;
    public final ObservableInt p;
    public final ObservableInt q;
    public final Lazy r;

    /* JADX WARN: Code duplicated, block: B:108:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:116:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:82:0x0123  */
    /* JADX WARN: Multi-variable type inference failed */
    public m(Restaurant restaurant, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar) {
        Drawable drawableF;
        int iN;
        int iN2;
        SwiggyOneLogo logoCtx;
        SwiggyOneLogo logoCtx2;
        String text;
        String freeDelMessage;
        String exclusiveOfferMessage;
        restaurant.getClass();
        cVar.getClass();
        kVar.getClass();
        this.f77220a = restaurant;
        this.b = kVar;
        boolean z = restaurant.isPromoted;
        final int i2 = 0;
        this.f77221c = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.restaurant.commons.l
            public final /* synthetic */ m b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:35:0x00c3  */
            /* JADX WARN: Code duplicated, block: B:47:0x00f4  */
            /* JADX WARN: Code duplicated, block: B:55:0x0117  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN3;
                int iN4;
                int i3;
                int i4 = i2;
                m mVar = this.b;
                switch (i4) {
                    case 0:
                        Restaurant restaurant2 = mVar.f77220a;
                        in.swiggy.android.mvvm.services.k kVar2 = mVar.b;
                        boolean z2 = restaurant2.isPromoted;
                        SwiggyOneInfo swiggyOneInfo = restaurant2.swiggyOneInfo;
                        if (z2) {
                            if (swiggyOneInfo != null) {
                                Integer badgeType = swiggyOneInfo.getBadgeType();
                                int badgeType2 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                                if (badgeType != null && badgeType.intValue() == badgeType2) {
                                    iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
                                } else {
                                    iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
                                }
                            } else {
                                iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
                            }
                        } else if (swiggyOneInfo != null) {
                            Integer badgeType3 = swiggyOneInfo.getBadgeType();
                            int badgeType4 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                            if (badgeType3 != null && badgeType3.intValue() == badgeType4) {
                                iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                            } else {
                                iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                            }
                        } else {
                            iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                        }
                        return Integer.valueOf(iN3);
                    case 1:
                        Restaurant restaurant3 = mVar.f77220a;
                        in.swiggy.android.mvvm.services.k kVar3 = mVar.b;
                        SwiggyOneInfo swiggyOneInfo2 = restaurant3.swiggyOneInfo;
                        if (swiggyOneInfo2 != null) {
                            Integer badgeType5 = swiggyOneInfo2.getBadgeType();
                            int badgeType6 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                            if (badgeType5 != null && badgeType5.intValue() == badgeType6) {
                                iN4 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                            } else {
                                iN4 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                            }
                        } else {
                            iN4 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                        }
                        return Integer.valueOf(iN4);
                    case 2:
                        SwiggyOneInfo swiggyOneInfo3 = mVar.f77220a.swiggyOneInfo;
                        boolean z3 = false;
                        if (swiggyOneInfo3 != null) {
                            Integer badgeType7 = swiggyOneInfo3.getBadgeType();
                            int badgeType8 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                            if (badgeType7 != null && badgeType7.intValue() == badgeType8) {
                                z3 = true;
                            }
                        }
                        return Boolean.valueOf(!z3);
                    default:
                        Restaurant restaurant4 = mVar.f77220a;
                        ObservableInt observableInt = mVar.q;
                        ObservableInt observableInt2 = mVar.p;
                        ObservableInt observableInt3 = mVar.o;
                        ObservableInt observableInt4 = mVar.f77231m;
                        in.swiggy.android.mvvm.services.k kVar4 = mVar.b;
                        SwiggyOneInfo swiggyOneInfo4 = restaurant4.swiggyOneInfo;
                        Integer badgeType9 = swiggyOneInfo4 != null ? swiggyOneInfo4.getBadgeType() : null;
                        int badgeType10 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                        if (badgeType9 != null && badgeType9.intValue() == badgeType10) {
                            observableInt4.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_14dp));
                            observableInt3.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_14dp));
                            observableInt2.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_1dp));
                            observableInt.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_5dp));
                            i3 = in.swiggy.android.dls.i.dls_ck_one_blck_star;
                        } else {
                            observableInt4.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_14dp));
                            observableInt3.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                            observableInt2.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                            observableInt.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_4dp));
                            i3 = d.ic_one_round_logo;
                        }
                        return Integer.valueOf(i3);
                }
            }
        });
        boolean z2 = true;
        z2 = true;
        final int i3 = z2 ? 1 : 0;
        this.f77222d = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.restaurant.commons.l
            public final /* synthetic */ m b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:35:0x00c3  */
            /* JADX WARN: Code duplicated, block: B:47:0x00f4  */
            /* JADX WARN: Code duplicated, block: B:55:0x0117  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN3;
                int iN4;
                int i4;
                int i5 = i3;
                m mVar = this.b;
                switch (i5) {
                    case 0:
                        Restaurant restaurant2 = mVar.f77220a;
                        in.swiggy.android.mvvm.services.k kVar2 = mVar.b;
                        boolean z3 = restaurant2.isPromoted;
                        SwiggyOneInfo swiggyOneInfo = restaurant2.swiggyOneInfo;
                        if (z3) {
                            if (swiggyOneInfo != null) {
                                Integer badgeType = swiggyOneInfo.getBadgeType();
                                int badgeType2 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                                if (badgeType != null && badgeType.intValue() == badgeType2) {
                                    iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
                                } else {
                                    iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
                                }
                            } else {
                                iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
                            }
                        } else if (swiggyOneInfo != null) {
                            Integer badgeType3 = swiggyOneInfo.getBadgeType();
                            int badgeType4 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                            if (badgeType3 != null && badgeType3.intValue() == badgeType4) {
                                iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                            } else {
                                iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                            }
                        } else {
                            iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                        }
                        return Integer.valueOf(iN3);
                    case 1:
                        Restaurant restaurant3 = mVar.f77220a;
                        in.swiggy.android.mvvm.services.k kVar3 = mVar.b;
                        SwiggyOneInfo swiggyOneInfo2 = restaurant3.swiggyOneInfo;
                        if (swiggyOneInfo2 != null) {
                            Integer badgeType5 = swiggyOneInfo2.getBadgeType();
                            int badgeType6 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                            if (badgeType5 != null && badgeType5.intValue() == badgeType6) {
                                iN4 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                            } else {
                                iN4 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                            }
                        } else {
                            iN4 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                        }
                        return Integer.valueOf(iN4);
                    case 2:
                        SwiggyOneInfo swiggyOneInfo3 = mVar.f77220a.swiggyOneInfo;
                        boolean z4 = false;
                        if (swiggyOneInfo3 != null) {
                            Integer badgeType7 = swiggyOneInfo3.getBadgeType();
                            int badgeType8 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                            if (badgeType7 != null && badgeType7.intValue() == badgeType8) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(!z4);
                    default:
                        Restaurant restaurant4 = mVar.f77220a;
                        ObservableInt observableInt = mVar.q;
                        ObservableInt observableInt2 = mVar.p;
                        ObservableInt observableInt3 = mVar.o;
                        ObservableInt observableInt4 = mVar.f77231m;
                        in.swiggy.android.mvvm.services.k kVar4 = mVar.b;
                        SwiggyOneInfo swiggyOneInfo4 = restaurant4.swiggyOneInfo;
                        Integer badgeType9 = swiggyOneInfo4 != null ? swiggyOneInfo4.getBadgeType() : null;
                        int badgeType10 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                        if (badgeType9 != null && badgeType9.intValue() == badgeType10) {
                            observableInt4.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_14dp));
                            observableInt3.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_14dp));
                            observableInt2.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_1dp));
                            observableInt.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_5dp));
                            i4 = in.swiggy.android.dls.i.dls_ck_one_blck_star;
                        } else {
                            observableInt4.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_14dp));
                            observableInt3.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                            observableInt2.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                            observableInt.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_4dp));
                            i4 = d.ic_one_round_logo;
                        }
                        return Integer.valueOf(i4);
                }
            }
        });
        SwiggyOneInfo swiggyOneInfo = restaurant.swiggyOneInfo;
        String strK = (swiggyOneInfo == null || (exclusiveOfferMessage = swiggyOneInfo.getExclusiveOfferMessage()) == null) ? "" : com.google.android.play.core.appupdate.b.K(exclusiveOfferMessage);
        SwiggyOneInfo swiggyOneInfo2 = restaurant.swiggyOneInfo;
        String strK2 = (swiggyOneInfo2 == null || (freeDelMessage = swiggyOneInfo2.getFreeDelMessage()) == null) ? "" : com.google.android.play.core.appupdate.b.K(freeDelMessage);
        if (strK.length() > 0 && strK2.length() > 0) {
            strK = w.m(strK, " + ", strK2);
        } else if (strK.length() <= 0 || strK2.length() != 0) {
            strK = (strK.length() != 0 || strK2.length() <= 0) ? "" : strK2;
        }
        this.f77223e = strK;
        boolean z3 = strK.length() > 0;
        this.f77224f = z3;
        SwiggyOneInfo swiggyOneInfo3 = restaurant.swiggyOneInfo;
        String strK3 = (swiggyOneInfo3 == null || (logoCtx2 = swiggyOneInfo3.getLogoCtx()) == null || (text = logoCtx2.getText()) == null) ? "" : x0.k(text);
        this.f77225g = strK3;
        this.f77226h = strK3.length() > 0;
        SwiggyOneInfo swiggyOneInfo4 = restaurant.swiggyOneInfo;
        if (swiggyOneInfo4 != null) {
            Integer badgeType = swiggyOneInfo4.getBadgeType();
            int badgeType2 = SwiggyOneBadgeType.ONE_LITE_BADGE.getBadgeType();
            if (badgeType != null && badgeType.intValue() == badgeType2) {
                this.f77226h = false;
                drawableF = kVar.f(in.swiggy.dls.componentkit.f.icon_one_lite_horizontal_logo);
            } else {
                drawableF = kVar.f(in.swiggy.android.commonsui.ui.h.ic_one_on_both_b_and_w);
            }
        } else {
            drawableF = kVar.f(in.swiggy.android.commonsui.ui.h.ic_one_on_both_b_and_w);
        }
        this.f77227i = drawableF;
        SwiggyOneInfo swiggyOneInfo5 = restaurant.swiggyOneInfo;
        String logo = (swiggyOneInfo5 == null || (logoCtx = swiggyOneInfo5.getLogoCtx()) == null) ? null : logoCtx.getLogo();
        Object[] objArr = (logo != null ? logo : "").length() > 0;
        String strB = kVar.b(b.swiggy_one_bg_color);
        if (!restaurant.q() || (!z3 && objArr == false)) {
            z2 = false;
        }
        this.f77228j = z2;
        SwiggyOneInfo swiggyOneInfo6 = restaurant.swiggyOneInfo;
        if (swiggyOneInfo6 != null) {
            Integer badgeType3 = swiggyOneInfo6.getBadgeType();
            int badgeType4 = SwiggyOneBadgeType.ONE_LITE_BADGE.getBadgeType();
            if (badgeType3 != null && badgeType3.intValue() == badgeType4) {
                iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_13dp);
            } else {
                iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_10dp);
            }
        } else {
            iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_10dp);
        }
        this.f77229k = iN;
        ObservableInt observableInt = new ObservableInt(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
        SwiggyOneInfo swiggyOneInfo7 = restaurant.swiggyOneInfo;
        Integer badgeType5 = swiggyOneInfo7 != null ? swiggyOneInfo7.getBadgeType() : null;
        int badgeType6 = SwiggyOneBadgeType.ONE_LITE_BADGE.getBadgeType();
        if (badgeType5 != null && badgeType5.intValue() == badgeType6) {
            observableInt.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
        } else {
            int badgeType7 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
            if (badgeType5 != null && badgeType5.intValue() == badgeType7) {
                observableInt.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp));
            } else {
                observableInt.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
            }
        }
        final int i4 = 2;
        this.f77230l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.restaurant.commons.l
            public final /* synthetic */ m b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:35:0x00c3  */
            /* JADX WARN: Code duplicated, block: B:47:0x00f4  */
            /* JADX WARN: Code duplicated, block: B:55:0x0117  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN3;
                int iN4;
                int i5;
                int i6 = i4;
                m mVar = this.b;
                switch (i6) {
                    case 0:
                        Restaurant restaurant2 = mVar.f77220a;
                        in.swiggy.android.mvvm.services.k kVar2 = mVar.b;
                        boolean z4 = restaurant2.isPromoted;
                        SwiggyOneInfo swiggyOneInfo8 = restaurant2.swiggyOneInfo;
                        if (z4) {
                            if (swiggyOneInfo8 != null) {
                                Integer badgeType8 = swiggyOneInfo8.getBadgeType();
                                int badgeType9 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                                if (badgeType8 != null && badgeType8.intValue() == badgeType9) {
                                    iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
                                } else {
                                    iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
                                }
                            } else {
                                iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
                            }
                        } else if (swiggyOneInfo8 != null) {
                            Integer badgeType10 = swiggyOneInfo8.getBadgeType();
                            int badgeType11 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                            if (badgeType10 != null && badgeType10.intValue() == badgeType11) {
                                iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                            } else {
                                iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                            }
                        } else {
                            iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                        }
                        return Integer.valueOf(iN3);
                    case 1:
                        Restaurant restaurant3 = mVar.f77220a;
                        in.swiggy.android.mvvm.services.k kVar3 = mVar.b;
                        SwiggyOneInfo swiggyOneInfo9 = restaurant3.swiggyOneInfo;
                        if (swiggyOneInfo9 != null) {
                            Integer badgeType12 = swiggyOneInfo9.getBadgeType();
                            int badgeType13 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                            if (badgeType12 != null && badgeType12.intValue() == badgeType13) {
                                iN4 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                            } else {
                                iN4 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                            }
                        } else {
                            iN4 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                        }
                        return Integer.valueOf(iN4);
                    case 2:
                        SwiggyOneInfo swiggyOneInfo10 = mVar.f77220a.swiggyOneInfo;
                        boolean z5 = false;
                        if (swiggyOneInfo10 != null) {
                            Integer badgeType14 = swiggyOneInfo10.getBadgeType();
                            int badgeType15 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                            if (badgeType14 != null && badgeType14.intValue() == badgeType15) {
                                z5 = true;
                            }
                        }
                        return Boolean.valueOf(!z5);
                    default:
                        Restaurant restaurant4 = mVar.f77220a;
                        ObservableInt observableInt2 = mVar.q;
                        ObservableInt observableInt3 = mVar.p;
                        ObservableInt observableInt4 = mVar.o;
                        ObservableInt observableInt5 = mVar.f77231m;
                        in.swiggy.android.mvvm.services.k kVar4 = mVar.b;
                        SwiggyOneInfo swiggyOneInfo11 = restaurant4.swiggyOneInfo;
                        Integer badgeType16 = swiggyOneInfo11 != null ? swiggyOneInfo11.getBadgeType() : null;
                        int badgeType17 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                        if (badgeType16 != null && badgeType16.intValue() == badgeType17) {
                            observableInt5.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_14dp));
                            observableInt4.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_14dp));
                            observableInt3.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_1dp));
                            observableInt2.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_5dp));
                            i5 = in.swiggy.android.dls.i.dls_ck_one_blck_star;
                        } else {
                            observableInt5.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_14dp));
                            observableInt4.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                            observableInt3.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                            observableInt2.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_4dp));
                            i5 = d.ic_one_round_logo;
                        }
                        return Integer.valueOf(i5);
                }
            }
        });
        this.f77231m = new ObservableInt(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_14dp));
        SwiggyOneInfo swiggyOneInfo8 = restaurant.swiggyOneInfo;
        if (z) {
            if (swiggyOneInfo8 != null) {
                Integer badgeType8 = swiggyOneInfo8.getBadgeType();
                int badgeType9 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                if (badgeType8 != null && badgeType8.intValue() == badgeType9) {
                    iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_6dp);
                } else {
                    iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_6dp);
                }
            } else {
                iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_6dp);
            }
        } else if (swiggyOneInfo8 != null) {
            Integer badgeType10 = swiggyOneInfo8.getBadgeType();
            int badgeType11 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
            if (badgeType10 != null && badgeType10.intValue() == badgeType11) {
                iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
            } else {
                iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
            }
        } else {
            iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
        }
        this.n = new ObservableInt(iN2);
        this.o = new ObservableInt(0);
        this.p = new ObservableInt(0);
        this.q = new ObservableInt(0);
        final int i5 = 3;
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.restaurant.commons.l
            public final /* synthetic */ m b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:35:0x00c3  */
            /* JADX WARN: Code duplicated, block: B:47:0x00f4  */
            /* JADX WARN: Code duplicated, block: B:55:0x0117  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN3;
                int iN4;
                int i6;
                int i7 = i5;
                m mVar = this.b;
                switch (i7) {
                    case 0:
                        Restaurant restaurant2 = mVar.f77220a;
                        in.swiggy.android.mvvm.services.k kVar2 = mVar.b;
                        boolean z4 = restaurant2.isPromoted;
                        SwiggyOneInfo swiggyOneInfo9 = restaurant2.swiggyOneInfo;
                        if (z4) {
                            if (swiggyOneInfo9 != null) {
                                Integer badgeType12 = swiggyOneInfo9.getBadgeType();
                                int badgeType13 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                                if (badgeType12 != null && badgeType12.intValue() == badgeType13) {
                                    iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
                                } else {
                                    iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
                                }
                            } else {
                                iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
                            }
                        } else if (swiggyOneInfo9 != null) {
                            Integer badgeType14 = swiggyOneInfo9.getBadgeType();
                            int badgeType15 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                            if (badgeType14 != null && badgeType14.intValue() == badgeType15) {
                                iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                            } else {
                                iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                            }
                        } else {
                            iN3 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                        }
                        return Integer.valueOf(iN3);
                    case 1:
                        Restaurant restaurant3 = mVar.f77220a;
                        in.swiggy.android.mvvm.services.k kVar3 = mVar.b;
                        SwiggyOneInfo swiggyOneInfo10 = restaurant3.swiggyOneInfo;
                        if (swiggyOneInfo10 != null) {
                            Integer badgeType16 = swiggyOneInfo10.getBadgeType();
                            int badgeType17 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                            if (badgeType16 != null && badgeType16.intValue() == badgeType17) {
                                iN4 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                            } else {
                                iN4 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                            }
                        } else {
                            iN4 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                        }
                        return Integer.valueOf(iN4);
                    case 2:
                        SwiggyOneInfo swiggyOneInfo11 = mVar.f77220a.swiggyOneInfo;
                        boolean z5 = false;
                        if (swiggyOneInfo11 != null) {
                            Integer badgeType18 = swiggyOneInfo11.getBadgeType();
                            int badgeType19 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                            if (badgeType18 != null && badgeType18.intValue() == badgeType19) {
                                z5 = true;
                            }
                        }
                        return Boolean.valueOf(!z5);
                    default:
                        Restaurant restaurant4 = mVar.f77220a;
                        ObservableInt observableInt2 = mVar.q;
                        ObservableInt observableInt3 = mVar.p;
                        ObservableInt observableInt4 = mVar.o;
                        ObservableInt observableInt5 = mVar.f77231m;
                        in.swiggy.android.mvvm.services.k kVar4 = mVar.b;
                        SwiggyOneInfo swiggyOneInfo12 = restaurant4.swiggyOneInfo;
                        Integer badgeType110 = swiggyOneInfo12 != null ? swiggyOneInfo12.getBadgeType() : null;
                        int badgeType111 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                        if (badgeType110 != null && badgeType110.intValue() == badgeType111) {
                            observableInt5.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_14dp));
                            observableInt4.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_14dp));
                            observableInt3.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_1dp));
                            observableInt2.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_5dp));
                            i6 = in.swiggy.android.dls.i.dls_ck_one_blck_star;
                        } else {
                            observableInt5.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_14dp));
                            observableInt4.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                            observableInt3.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                            observableInt2.f(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_4dp));
                            i6 = d.ic_one_round_logo;
                        }
                        return Integer.valueOf(i6);
                }
            }
        });
        Drawable drawableF2 = kVar.f(in.swiggy.android.commonsui.ui.h.ic_listing_gradient);
        drawableF2.getClass();
        drawableF2.mutate().setTint(Color.parseColor(strB));
    }
}
