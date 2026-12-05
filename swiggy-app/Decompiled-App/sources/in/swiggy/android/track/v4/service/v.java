package in.swiggy.android.track.v4.service;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.dls.componentkit.icon.Icon;
import in.swiggy.dls.componentkit.overflow.datamodels.OverflowSize;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class v implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67301a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f67302c;

    public /* synthetic */ v(HashMap map, d0 d0Var) {
        this.f67301a = 1;
        this.f67302c = map;
        this.b = d0Var;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x02b3  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Drawable drawable;
        Drawable drawable2;
        boolean z;
        String link;
        String screenName;
        String clickObjectName;
        String value;
        String context;
        int i2 = this.f67301a;
        TextColor textColorC = null;
        Object obj2 = this.f67302c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                d0 d0Var = (d0) obj3;
                in.swiggy.android.track.v4.data.toolbarwidget.model.b bVar = (in.swiggy.android.track.v4.data.toolbarwidget.model.b) obj2;
                Context context2 = (Context) obj;
                context2.getClass();
                in.swiggy.android.analytics.interfaces.a aVar = d0Var.f67154f;
                aVar.d(aVar.t(d0Var.b, "click-more-options", d0Var.f67150a.f66964a, 9999));
                HashMap map = new HashMap();
                ArrayList arrayList = new ArrayList();
                for (in.swiggy.android.track.v4.data.actionableinfo.model.a aVar2 : bVar.f66674a) {
                    in.swiggy.android.track.utils.b bVar2 = in.swiggy.android.track.utils.b.f66413a;
                    aVar2.getClass();
                    String str = aVar2.f66416a;
                    String str2 = aVar2.f66419e;
                    Integer numV = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.v(str);
                    if (numV == null) {
                        numV = in.swiggy.android.dish.dishviewmodels.s.t(str);
                    }
                    Integer numV2 = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.v(str2);
                    if (numV2 == null) {
                        numV2 = in.swiggy.android.dish.dishviewmodels.s.t(str2);
                    }
                    if (numV != null) {
                        Resources resources = context2.getResources();
                        int iIntValue = numV.intValue();
                        Resources.Theme theme = context2.getTheme();
                        ThreadLocal threadLocal = androidx.core.content.res.m.f9736a;
                        drawable = resources.getDrawable(iIntValue, theme);
                    } else {
                        drawable = null;
                    }
                    if (numV2 != null) {
                        Resources resources2 = context2.getResources();
                        int iIntValue2 = numV2.intValue();
                        Resources.Theme theme2 = context2.getTheme();
                        ThreadLocal threadLocal2 = androidx.core.content.res.m.f9736a;
                        drawable2 = resources2.getDrawable(iIntValue2, theme2);
                    } else {
                        drawable2 = null;
                    }
                    in.swiggy.dls.componentkit.overflow.datamodels.b bVar3 = drawable2 != null ? ("new_badge_icon".equals(str2) || "new_badge_blck_icon".equals(str2)) ? new in.swiggy.dls.componentkit.overflow.datamodels.b(drawable2, true) : new in.swiggy.dls.componentkit.overflow.datamodels.b(drawable2, false) : null;
                    String str3 = aVar2.f66422h;
                    TextColor textColorC2 = (str3 == null || StringsKt.T(str3)) ? null : in.swiggy.android.dlsutils.e.c(str3, "text_color_high_emphasis");
                    String str4 = aVar2.b;
                    int resId = Icon.DLS_CK_INFO_ONE_BLCK_12_DP.getResId();
                    if (numV != null && numV.intValue() == resId) {
                        z = false;
                    } else {
                        int resId2 = Icon.DLS_CK_INFO_ONE_BLCK_16_DP.getResId();
                        if (numV != null && numV.intValue() == resId2) {
                            z = false;
                        } else {
                            int resId3 = Icon.DLS_CK_INFO_ONE_BLCK_20_DP.getResId();
                            if (numV != null && numV.intValue() == resId3) {
                                z = false;
                            } else {
                                int resId4 = Icon.DLS_CK_INFO_ONE_BLCK_24_DP.getResId();
                                if (numV != null && numV.intValue() == resId4) {
                                    z = false;
                                } else {
                                    int resId5 = Icon.DLS_CK_SUPPORT_ONE_BLCK_12_DP.getResId();
                                    if (numV != null && numV.intValue() == resId5) {
                                        z = false;
                                    } else {
                                        int resId6 = Icon.DLS_CK_SUPPORT_ONE_BLCK_16_DP.getResId();
                                        if (numV != null && numV.intValue() == resId6) {
                                            z = false;
                                        } else {
                                            int resId7 = Icon.DLS_CK_SUPPORT_ONE_BLCK_20_DP.getResId();
                                            if (numV != null && numV.intValue() == resId7) {
                                                z = false;
                                            } else {
                                                int resId8 = Icon.DLS_CK_SUPPORT_ONE_BLCK_24_DP.getResId();
                                                if (numV != null && numV.intValue() == resId8) {
                                                    z = false;
                                                } else {
                                                    int resId9 = Icon.DLS_CK_SHARE_ONE_BLCK_16_DP.getResId();
                                                    if (numV != null && numV.intValue() == resId9) {
                                                        z = false;
                                                    } else {
                                                        int resId10 = Icon.DLS_CK_EDIT_ONE_BLCK_16_DP.getResId();
                                                        if (numV != null && numV.intValue() == resId10) {
                                                            z = false;
                                                        } else {
                                                            z = true;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    in.swiggy.dls.componentkit.overflow.datamodels.a aVar3 = new in.swiggy.dls.componentkit.overflow.datamodels.a(str4, drawable, bVar3, null, textColorC2, z);
                    map.put(aVar3, aVar2);
                    arrayList.add(aVar3);
                }
                v vVar = new v(map, d0Var);
                String str5 = bVar.b;
                TextColor textColorC3 = (str5 == null || StringsKt.T(str5)) ? null : in.swiggy.android.dlsutils.e.c(str5, "text_color_high_emphasis");
                String str6 = bVar.f66675c;
                if (str6 != null && !StringsKt.T(str6)) {
                    textColorC = in.swiggy.android.dlsutils.e.c(str6, "text_color_high_emphasis");
                }
                com.google.android.material.datepicker.c cVarD = in.swiggy.android.accounts.utils.b.d(new in.swiggy.dls.componentkit.overflow.datamodels.e(arrayList, OverflowSize.SMALL, null, vVar, null, textColorC3, textColorC, 40), context2);
                d0Var.n = cVarD;
                LinearLayout linearLayout = d0Var.d().U.w;
                linearLayout.getClass();
                cVarD.c(d0Var.d().U.w.getWidth(), -d0Var.d().U.w.getHeight(), linearLayout, true);
                break;
            case 1:
                d0 d0Var2 = (d0) obj3;
                in.swiggy.dls.componentkit.overflow.datamodels.a aVar4 = (in.swiggy.dls.componentkit.overflow.datamodels.a) obj;
                aVar4.getClass();
                in.swiggy.android.track.v4.data.actionableinfo.model.a aVar5 = (in.swiggy.android.track.v4.data.actionableinfo.model.a) ((HashMap) obj2).get(aVar4);
                if (aVar5 != null) {
                    AnalyticsData analyticsData = aVar5.f66421g;
                    CTA cta = aVar5.f66418d;
                    if (cta != null && (link = cta.getLink()) != null) {
                        in.swiggy.android.analytics.interfaces.a aVar6 = d0Var2.f67154f;
                        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                            screenName = d0Var2.b;
                        }
                        String str7 = screenName;
                        if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                            clickObjectName = "click-hamburger-menu-item";
                        }
                        String str8 = clickObjectName;
                        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
                            value = d0Var2.f67150a.f66964a;
                        }
                        String str9 = value;
                        if (analyticsData == null || (context = analyticsData.getContext()) == null) {
                            context = "-";
                        }
                        aVar6.d(aVar6.f(9999, str7, str8, str9, context));
                        d0Var2.f67151c.C1().a(link, null, null);
                    }
                }
                com.google.android.material.datepicker.c cVar = d0Var2.n;
                if (cVar != null) {
                    PopupWindow popupWindow = (PopupWindow) cVar.f22073d;
                    if (popupWindow != null) {
                        popupWindow.dismiss();
                    }
                    cVar.f22073d = null;
                }
                break;
            case 2:
                d0 d0Var3 = (d0) obj3;
                ((Context) obj).getClass();
                in.swiggy.android.track.databinding.h hVarD = d0Var3.d();
                in.swiggy.android.mvvm.services.k kVarF = d0Var3.f();
                hVarD.getClass();
                CoordinatorLayout coordinatorLayout = hVarD.T;
                coordinatorLayout.getClass();
                float height = coordinatorLayout.getHeight();
                int iN = kVarF.n(in.swiggy.android.track.h.track_margin_top_collapsed);
                int iN2 = kVarF.n(in.swiggy.android.track.h.track_margin_top_normal);
                com.google.android.play.core.splitinstall.o.f22831e = kotlin.ranges.r.c((height - iN) / height, 0.6f, 0.8f);
                com.google.android.play.core.splitinstall.o.f22832f = kotlin.ranges.r.c((height - iN2) / height, 0.4f, 0.65f);
                BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y(d0Var3.d().y);
                d0Var3.o = bottomSheetBehaviorY;
                bottomSheetBehaviorY.s((com.google.android.material.bottomsheet.e) obj2);
                break;
            default:
                String str10 = (String) obj2;
                FragmentActivity fragmentActivity = (FragmentActivity) obj;
                fragmentActivity.getClass();
                in.swiggy.android.navigation.a aVar7 = ((e0) obj3).b;
                aVar7.getClass();
                str10.getClass();
                HashMap map2 = new HashMap();
                map2.put("showInAppRating", "true");
                LynxData lynxData = new LynxData(androidx.camera.camera2.internal.l.o(aVar7.f60181a.y, str10), false, 0, null, null, null, false, map2, 126, null);
                int requestCode = lynxData.getRequestCode();
                Intent intent = new Intent(fragmentActivity, (Class<?>) LynxActivity.class);
                intent.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
                if (requestCode == -9) {
                    fragmentActivity.startActivity(intent, null);
                } else {
                    fragmentActivity.startActivityForResult(intent, requestCode, null);
                }
                fragmentActivity.finishAfterTransition();
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ v(int i2, Object obj, Object obj2) {
        this.f67301a = i2;
        this.b = obj;
        this.f67302c = obj2;
    }
}
