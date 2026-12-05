package in.swiggy.android.track.v4.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart.discovery.landing.compose.screen.g1;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.track.databinding.f0;
import in.swiggy.android.track.databinding.h0;
import in.swiggy.android.track.databinding.k0;
import in.swiggy.android.track.v4.data.mapwidget.model.TrackMapHeight;
import in.swiggy.android.track.v4.fragment.TrackOrderFragmentV4;
import in.swiggy.dls.componentkit.icon.DlsCkIcon;
import in.swiggy.dls.componentkit.tabs.TabsComponent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
public final class d0 implements in.swiggy.android.crosspollination.feature.bottommediasheet.b, in.swiggy.android.crosspollination.feature.bottommediasheet.a, in.swiggy.android.crosspollination.feature.productexpiryalert.a, in.swiggy.android.mxn.feature.floatingwidget.a {
    public in.swiggy.android.crosspollination.feature.bottommediasheet.g A;
    public in.swiggy.android.web.intentChooser.a B;
    public in.swiggy.android.mxn.feature.floatingwidget.d C;
    public u1 D;
    public u1 E;
    public final Lazy F;
    public boolean G;
    public final Lazy H;
    public final Lazy I;
    public final kotlinx.coroutines.sync.c J;
    public boolean K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.track.v4.repository.e f67150a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TrackOrderFragmentV4 f67151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f67152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f67153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f67154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SharedPreferences f67155g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.a f67156h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.a f67157i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.a f67158j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.a f67159k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.a f67160l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f67161m;
    public com.google.android.material.datepicker.c n;
    public BottomSheetBehavior o;
    public boolean p;
    public in.swiggy.android.mvvm.services.k q;
    public dagger.a r;
    public dagger.a s;
    public in.swiggy.android.cappingsdk.b t;
    public dagger.a u;
    public dagger.a v;
    public dagger.a w;
    public final Lazy x;
    public y y;
    public final ObservableBoolean z;

    public d0(in.swiggy.android.track.v4.repository.e eVar, String str, TrackOrderFragmentV4 trackOrderFragmentV4, in.swiggy.android.commons.utils.contextservice.c cVar, dagger.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, SharedPreferences sharedPreferences, dagger.a aVar3, dagger.a aVar4, dagger.a aVar5, dagger.a aVar6, dagger.a aVar7) {
        eVar.getClass();
        str.getClass();
        trackOrderFragmentV4.getClass();
        cVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        aVar3.getClass();
        aVar4.getClass();
        aVar5.getClass();
        aVar6.getClass();
        aVar7.getClass();
        this.f67150a = eVar;
        this.b = str;
        this.f67151c = trackOrderFragmentV4;
        this.f67152d = cVar;
        this.f67153e = aVar;
        this.f67154f = aVar2;
        this.f67155g = sharedPreferences;
        this.f67156h = aVar3;
        this.f67157i = aVar4;
        this.f67158j = aVar5;
        this.f67159k = aVar6;
        this.f67160l = aVar7;
        this.f67161m = LazyKt.lazy(new w(this, 0));
        this.x = LazyKt.lazy(new w(this, 1));
        this.z = new ObservableBoolean(false);
        this.F = LazyKt.lazy(new w(this, 2));
        this.H = LazyKt.lazy(new w(this, 3));
        this.I = LazyKt.lazy(new w(this, 4));
        this.J = kotlinx.coroutines.sync.d.a();
    }

    @Override // in.swiggy.android.crosspollination.feature.productexpiryalert.a
    public final void S() {
        in.swiggy.android.web.intentChooser.a aVar = this.B;
        if (aVar != null) {
            ((in.swiggy.android.track.v4.viewmodels.p) aVar.f68555c).Z2.f(null);
        }
    }

    @Override // in.swiggy.android.mxn.feature.floatingwidget.a
    public final void Y2() {
        in.swiggy.android.mxn.feature.floatingwidget.d dVar = this.C;
        if (dVar != null) {
            dVar.b.b3.f(null);
        }
        this.K = false;
    }

    @Override // in.swiggy.android.crosspollination.feature.bottommediasheet.a
    public final void a() {
        in.swiggy.android.crosspollination.feature.bottommediasheet.g gVar = this.A;
        if (gVar != null) {
            gVar.c();
        }
    }

    public final void b(in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b bVar) {
        bVar.getClass();
        in.swiggy.android.track.v4.viewmodels.p pVar = (in.swiggy.android.track.v4.viewmodels.p) this.f67151c.u1();
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(pVar), null, null, new TrackV4BindingService$addFloatyView$1(this, bVar, pVar, null), 3);
    }

    public final void c() {
        y yVar = this.y;
        if (yVar != null) {
            ViewTreeObserver viewTreeObserver = d().y.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(yVar);
            }
            this.y = null;
        }
    }

    public final in.swiggy.android.track.databinding.h d() {
        return (in.swiggy.android.track.databinding.h) this.f67161m.getF87262a();
    }

    public final dagger.a e() {
        dagger.a aVar = this.w;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final in.swiggy.android.mvvm.services.k f() {
        in.swiggy.android.mvvm.services.k kVar = this.q;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesServices");
        throw null;
    }

    public final k0 g() {
        ViewStub viewStub;
        androidx.compose.runtime.internal.b bVar = d().U.B;
        bVar.getClass();
        if (!bVar.m() && (viewStub = (ViewStub) bVar.f6552a) != null) {
            viewStub.inflate();
        }
        androidx.databinding.z zVar = (androidx.databinding.z) bVar.b;
        k0 k0Var = zVar instanceof k0 ? (k0) zVar : null;
        if (k0Var == null) {
            return null;
        }
        k0Var.Z((in.swiggy.android.track.v4.viewmodels.p) this.f67151c.u1());
        return k0Var;
    }

    public final f0 h() {
        Object f87262a = this.H.getF87262a();
        f87262a.getClass();
        return (f0) f87262a;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x011e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v78, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r36v0, types: [in.swiggy.android.track.v4.service.d0, java.lang.Object] */
    public final void i(in.swiggy.android.track.v4.data.toolbarwidget.model.d dVar, Function1 function1, String str) {
        ?? arrayList;
        ConstraintLayout constraintLayout;
        Drawable drawable;
        Object next;
        View view;
        in.swiggy.android.track.v4.repository.e eVar = this.f67150a;
        dVar.getClass();
        function1.getClass();
        ArrayList arrayList2 = dVar.f66690j;
        if (arrayList2.isEmpty()) {
            arrayList = dVar.f66687g;
        } else {
            arrayList = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                String str2 = ((in.swiggy.android.track.v4.data.toolbarwidget.model.c) it.next()).f66678a;
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
        }
        ?? r10 = arrayList;
        int i2 = 0;
        if (r10.isEmpty()) {
            d().U.D.setVisibility(0);
            return;
        }
        if (r10.size() == 1) {
            return;
        }
        androidx.compose.runtime.internal.b bVar = d().U.B;
        bVar.getClass();
        if (bVar.m()) {
            return;
        }
        d().U.f10142e.setElevation(f().m(in.swiggy.android.commonsui.ui.g.dimen_4dp));
        d().V.f10142e.setElevation(f().m(in.swiggy.android.commonsui.ui.g.dimen_5dp));
        androidx.databinding.z zVar = (androidx.databinding.z) d().A.b;
        h0 h0Var = zVar instanceof h0 ? (h0) zVar : null;
        if (h0Var != null && (view = h0Var.f10142e) != null) {
            view.setElevation(f().m(in.swiggy.android.commonsui.ui.g.dimen_6dp));
        }
        k0 k0VarG = g();
        if (k0VarG != null) {
            k0VarG.y.setVisibility(0);
            k0VarG.z.setVisibility(8);
        }
        ArrayList arrayList3 = new ArrayList();
        int i3 = 0;
        for (Object obj : (Iterable) r10) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            String str3 = (String) obj;
            Iterator it2 = arrayList2.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.e(((in.swiggy.android.track.v4.data.toolbarwidget.model.c) next).f66678a, str3));
            in.swiggy.android.track.v4.data.toolbarwidget.model.c cVar = (in.swiggy.android.track.v4.data.toolbarwidget.model.c) next;
            String strU = in.swiggy.android.menupage.fragment.g.u(10, cVar != null ? cVar.f66680d : null);
            if (strU == null) {
                strU = f().d(in.swiggy.android.track.n.delivery_number, Integer.valueOf(i4));
            } else {
                if (StringsKt.T(strU)) {
                    strU = null;
                }
                if (strU == null) {
                    strU = f().d(in.swiggy.android.track.n.delivery_number, Integer.valueOf(i4));
                }
            }
            arrayList3.add(new in.swiggy.dls.componentkit.tabs.i(new in.swiggy.dls.componentkit.tabs.o(strU, new com.google.net.cronet.okhttptransport.b(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, TextColor.TEXT_COLOR_LOW_EMPHASIS), new com.google.net.cronet.okhttptransport.b(TextStyleV2.BODY3_NEUTRAL_BOLD, TextStyleV2.BODY3_NEUTRAL_MEDIUM)), new in.swiggy.dls.componentkit.tabs.l(TextColor.COLOR_BACKGROUND_PRIMARY_INVERSE, null, TextColor.COLOR_BACKGROUND_PRIMARY, null, null, null, null, ModuleDescriptor.MODULE_VERSION), Intrinsics.e(str3, String.valueOf(dVar.f66688h)), new g1(str3, this, function1, str, 10), new a0(i2), Integer.valueOf(f().m(in.swiggy.android.commonsui.ui.g.dimen_26dp)), 64));
            i3 = i4;
        }
        final String str4 = str;
        k0 k0VarG2 = g();
        if (k0VarG2 == null) {
            return;
        }
        TabsComponent tabsComponent = k0VarG2.w;
        tabsComponent.setDataModel(new in.swiggy.dls.componentkit.tabs.h(arrayList3, TextColor.COLOR_BACKGROUND_PRIMARY, Integer.valueOf(f().m(in.swiggy.android.commonsui.ui.g.dimen_3dp)), null, 24));
        Iterator it3 = arrayList3.iterator();
        int i5 = 0;
        while (true) {
            if (!it3.hasNext()) {
                i5 = -1;
                break;
            } else if (((in.swiggy.dls.componentkit.tabs.k) it3.next()).d()) {
                break;
            } else {
                i5++;
            }
        }
        if (i5 > 0) {
            RecyclerView recyclerView = tabsComponent.getRecyclerView();
            recyclerView.post(new in.swiggy.android.dochatbot.viewmodels.m(recyclerView, i5, 4));
        }
        in.swiggy.android.track.v4.data.toolbarwidget.model.a aVar = dVar.f66689i;
        String str5 = aVar.b;
        try {
            String str6 = aVar.f66673a;
            boolean zN = n(r10);
            Lazy lazy = this.I;
            if (!zN || str5 == null || str5.length() == 0) {
                ((PopupWindow) lazy.getF87262a()).dismiss();
            } else {
                h().y.setText(str5);
                if (str6 == null || str6.length() == 0) {
                    h().x.setVisibility(8);
                } else {
                    DlsCkIcon dlsCkIcon = h().x;
                    in.swiggy.android.track.utils.b bVar2 = in.swiggy.android.track.utils.b.f66413a;
                    Context context = d().f10142e.getContext();
                    context.getClass();
                    Integer numT = in.swiggy.android.dish.dishviewmodels.s.t(str6);
                    if (numT == null) {
                        numT = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.v(str6);
                    }
                    if (numT != null) {
                        Resources resources = context.getResources();
                        int iIntValue = numT.intValue();
                        Resources.Theme theme = context.getTheme();
                        ThreadLocal threadLocal = androidx.core.content.res.m.f9736a;
                        drawable = resources.getDrawable(iIntValue, theme);
                    } else {
                        drawable = null;
                    }
                    dlsCkIcon.setImageDrawable(drawable);
                }
                h().w.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.track.v4.service.x
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        String str7 = str4;
                        d0 d0Var = this.f67304a;
                        d0Var.l(str7);
                        ((PopupWindow) d0Var.I.getF87262a()).dismiss();
                    }
                });
                int i6 = r10.size() > 2 ? 0 : -f().n(in.swiggy.android.commonsui.ui.g.dimen_80dp);
                PopupWindow popupWindow = (PopupWindow) lazy.getF87262a();
                k0 k0VarG3 = g();
                if (k0VarG3 != null && (constraintLayout = k0VarG3.y) != null) {
                    popupWindow.getClass();
                    if (constraintLayout.isAttachedToWindow() && constraintLayout.getWindowToken() != null) {
                        try {
                            try {
                                popupWindow.showAsDropDown(constraintLayout, i6, 0, 1);
                            } catch (IllegalStateException unused) {
                                if (popupWindow.isShowing()) {
                                    popupWindow.dismiss();
                                }
                            }
                        } catch (WindowManager.BadTokenException unused2) {
                            if (popupWindow.isShowing()) {
                                popupWindow.dismiss();
                            }
                        }
                    }
                    k(r10);
                    kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this.f67151c), null, null, new TrackV4BindingService$showFTUEPopupForTabs$2(this, str4, null), 3);
                    in.swiggy.android.analytics.interfaces.a aVar2 = this.f67154f;
                    aVar2.a(aVar2.s(this.b, "impression-toggle-tooltip", eVar.f66964a, 9999, in.swiggy.android.feature.egregiouscart.d.f("{}", "subtext", str5), in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, str4 == null ? "-" : str4, null, 2)));
                }
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("TrackV4BindingService", e2);
        }
        String str7 = eVar.f66964a;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        if (str4 == null) {
            str4 = "-";
        }
        HashMap mapF = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(aVar3, str4, null, 2);
        in.swiggy.android.analytics.interfaces.a aVar4 = this.f67154f;
        aVar4.a(aVar4.v(9999, this.b, "impression-toggle-button", str7, mapF));
    }

    public final void j(List list, GradientDrawable.Orientation orientation, boolean z) {
        list.getClass();
        orientation.getClass();
        if (z) {
            d().U.E.setTextColor(TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE);
            d().U.A.setTextColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE);
        }
        ArrayList arrayListL = kotlin.collections.a0.l(0, 0);
        if (!list.isEmpty()) {
            arrayListL.clear();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListL.add(Integer.valueOf(in.swiggy.android.instamart_widgets.di.b.V((String) it.next(), 0)));
            }
        }
        try {
            d().U.y.setBackground(new GradientDrawable(orientation, CollectionsKt.D0(arrayListL)));
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("TrackV4BindingService", e2);
        }
    }

    public final void k(List list) {
        SharedPreferences sharedPreferences = this.f67155g;
        String string = sharedPreferences.getString("tooltip_shown_orders", "");
        com.facebook.appevents.internal.e.P(sharedPreferences, "tooltip_shown_orders", (string == null || string.length() == 0) ? CollectionsKt.b0(CollectionsKt.r0(list), ",", null, null, null, 62) : defpackage.w.m(string, ";", CollectionsKt.b0(CollectionsKt.r0(list), ",", null, null, null, 62)));
        in.swiggy.android.feature.home.bookinghud.f.b = true;
        this.G = true;
    }

    public final void l(String str) {
        if (this.p) {
            return;
        }
        String str2 = this.f67150a.f66964a;
        String strF = in.swiggy.android.feature.egregiouscart.d.f("{}", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ACTION_TYPE, "close");
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        if (str == null) {
            str = "-";
        }
        HashMap mapF = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(aVar, str, null, 2);
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f67154f;
        aVar2.d(aVar2.s(this.b, "click-toggle-tooltip", str2, 9999, strF, mapF));
        this.p = true;
    }

    public final void m(String str) {
        d().U.x.setBackgroundColor(in.swiggy.android.instamart_widgets.di.b.V(str, 0));
    }

    public final boolean n(List list) {
        if (!in.swiggy.android.feature.home.bookinghud.f.b && !this.G && list.size() >= 2) {
            String string = this.f67155g.getString("tooltip_shown_orders", "");
            if (string == null || string.length() == 0) {
                return true;
            }
            if (!StringsKt.K(string, CollectionsKt.b0(CollectionsKt.r0(list), ",", null, null, null, 62), false)) {
                int i2 = 0;
                for (int i3 = 0; i3 < string.length(); i3++) {
                    if (string.charAt(i3) == ';') {
                        i2++;
                    }
                }
                if (i2 < 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void o(in.swiggy.android.tejas.feature.tracking.remindNudge.model.b bVar, Function1 function1) {
        bVar.getClass();
        function1.getClass();
        if (bVar.d() == null) {
            return;
        }
        FrequencyCappingInfo frequencyCappingInfoD = bVar.d();
        in.swiggy.android.cappingsdk.a aVar = frequencyCappingInfoD != null ? new in.swiggy.android.cappingsdk.a(frequencyCappingInfoD.getEntityId(), frequencyCappingInfoD.getEntityType(), frequencyCappingInfoD.getFrequencyCapping(), true) : null;
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this.f67151c);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.n.w(lifecycleScope, kotlinx.coroutines.internal.m.f88127a, null, new TrackV4BindingService$showCBCCReminderNudge$1(this, aVar, bVar, function1, null), 2);
    }

    public final void p(WeakReference weakReference) {
        weakReference.getClass();
        u1 u1Var = this.D;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.D = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this.f67151c), null, null, new TrackV4BindingService$showDeCxFTUETooltip$1(this, weakReference, null), 3);
    }

    public final void q(WeakReference weakReference, boolean z) {
        weakReference.getClass();
        u1 u1Var = this.E;
        if (u1Var != null) {
            u1Var.e(null);
        }
        TrackOrderFragmentV4 trackOrderFragmentV4 = this.f67151c;
        in.swiggy.android.track.v4.viewmodels.p pVar = (in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1();
        this.E = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(trackOrderFragmentV4), null, null, new TrackV4BindingService$showOrderInfoTooltip$1(com.facebook.appevents.j.O(((IFeatureFlags) e().get()).getValue("order_info_tooltip_lock_ui"), true), this, weakReference, pVar, z, null), 3);
    }

    public final void r(TrackMapHeight trackMapHeight) {
        trackMapHeight.getClass();
        BottomSheetBehavior bottomSheetBehavior = this.o;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.F(false);
        }
        if (((in.swiggy.android.track.v4.viewmodels.p) this.f67151c.u1()).K2.c()) {
            int iD = ((l) ((in.swiggy.android.track.v4.service.interfaces.a) this.f67160l.get())).d();
            int height = d().T.getHeight();
            BottomSheetBehavior bottomSheetBehavior2 = this.o;
            if (bottomSheetBehavior2 != null) {
                bottomSheetBehavior2.G(height > 0 ? kotlin.ranges.r.c(iD / height, 0.4f, 0.65f) : 0.65f);
            }
            BottomSheetBehavior bottomSheetBehavior3 = this.o;
            if (bottomSheetBehavior3 != null) {
                bottomSheetBehavior3.L(6);
            }
        } else {
            int i2 = b0.f67137a[trackMapHeight.ordinal()];
            if (i2 == 1) {
                BottomSheetBehavior bottomSheetBehavior4 = this.o;
                if (bottomSheetBehavior4 != null) {
                    bottomSheetBehavior4.G(com.google.android.play.core.splitinstall.o.f22831e);
                }
                BottomSheetBehavior bottomSheetBehavior5 = this.o;
                if (bottomSheetBehavior5 != null) {
                    bottomSheetBehavior5.L(6);
                }
            } else if (i2 == 2 || i2 == 3) {
                BottomSheetBehavior bottomSheetBehavior6 = this.o;
                if (bottomSheetBehavior6 != null) {
                    bottomSheetBehavior6.G(com.google.android.play.core.splitinstall.o.f22832f);
                }
                BottomSheetBehavior bottomSheetBehavior7 = this.o;
                if (bottomSheetBehavior7 != null) {
                    bottomSheetBehavior7.L(6);
                }
            } else {
                if (i2 != 4) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                BottomSheetBehavior bottomSheetBehavior8 = this.o;
                if (bottomSheetBehavior8 != null) {
                    bottomSheetBehavior8.G(0.3f);
                }
                BottomSheetBehavior bottomSheetBehavior9 = this.o;
                if (bottomSheetBehavior9 != null) {
                    bottomSheetBehavior9.L(4);
                }
            }
        }
        CoordinatorLayout coordinatorLayout = d().T;
        coordinatorLayout.getClass();
        coordinatorLayout.postDelayed(new com.google.android.material.snackbar.g(this, 12), 200L);
    }

    public final void s(boolean z) {
        int iN = z ? f().n(in.swiggy.android.track.h.cart_crouton_padding) : 0;
        RelativeLayout relativeLayout = d().y;
        relativeLayout.setPadding(relativeLayout.getPaddingLeft(), relativeLayout.getPaddingTop(), relativeLayout.getPaddingRight(), iN);
    }

    @Override // in.swiggy.android.crosspollination.b
    public final void y1() {
        this.f67151c.X0();
    }

    @Override // in.swiggy.android.crosspollination.feature.bottommediasheet.b
    public final void z3() {
        in.swiggy.android.crosspollination.feature.bottommediasheet.g gVar = this.A;
        if (gVar != null) {
            gVar.b();
        }
    }
}
