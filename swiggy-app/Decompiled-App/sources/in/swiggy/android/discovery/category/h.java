package in.swiggy.android.discovery.category;

import android.animation.AnimatorSet;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.categoryTab.CategoryTabTheme;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.discovery.pmm.FoodPmmOrchestrator$PmmType;
import in.swiggy.android.mvvm.home.viewmodel.a0;
import in.swiggy.android.mvvm.home.viewmodel.z;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarBackgroundDetails;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.IconOpacity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.StrokeDetails;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
public final class h extends c {
    public boolean A0;
    public final ArrayList C0;
    public final in.swiggy.android.deeplink.interfaces.b J;
    public final z K;
    public final ObservableInt L;
    public final z M;
    public final in.swiggy.android.feature.featureFlags.v2.constants.d N;
    public final a0 O;
    public final in.swiggy.android.mvvm.home.viewmodel.j P;
    public final in.swiggy.android.deeplink.interfaces.a Q;
    public AnimatorSet R;
    public final ObservableBoolean S;
    public final ObservableBoolean T;
    public p U;
    public final MutableLiveData V;
    public final MutableLiveData W;
    public final MutableLiveData X;
    public final MutableLiveData Y;
    public final ObservableInt Z;
    public final ObservableField c0;
    public boolean c1;
    public final MutableLiveData e1;
    public final in.swiggy.android.commonsui.bindingadapters.i g1;
    public final ObservableField p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(dagger.a aVar, dagger.a aVar2, IFeatureFlags iFeatureFlags, SharedPreferences sharedPreferences, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, z zVar, in.swiggy.android.deeplink.interfaces.b bVar, MutableLiveData mutableLiveData, z zVar2, ObservableInt observableInt, z zVar3, in.swiggy.android.feature.featureFlags.v2.constants.d dVar, in.swiggy.android.feature.featureFlags.v2.constants.d dVar2, a0 a0Var, in.swiggy.android.mvvm.home.viewmodel.j jVar, in.swiggy.android.deeplink.interfaces.a aVar3) {
        super(aVar, aVar2, iFeatureFlags, sharedPreferences, kVar, cVar, zVar, bVar, mutableLiveData);
        aVar.getClass();
        bVar.getClass();
        mutableLiveData.getClass();
        observableInt.getClass();
        aVar3.getClass();
        this.J = bVar;
        this.K = zVar2;
        this.L = observableInt;
        this.M = zVar3;
        this.N = dVar;
        this.O = a0Var;
        this.P = jVar;
        this.Q = aVar3;
        this.S = new ObservableBoolean(false);
        this.T = new ObservableBoolean(false);
        this.V = new MutableLiveData();
        this.W = new MutableLiveData();
        this.X = new MutableLiveData();
        this.Y = new MutableLiveData();
        this.Z = new ObservableInt(0);
        this.c0 = new ObservableField(new ColorDrawable(Color.parseColor("#E6000000")));
        this.p0 = new ObservableField();
        BusinessLine businessLine = BusinessLine.HOME;
        this.C0 = new ArrayList();
        this.e1 = new MutableLiveData(Boolean.FALSE);
        this.g1 = new in.swiggy.android.commonsui.bindingadapters.i(this, 1);
    }

    @Override // in.swiggy.android.discovery.category.c
    public final void Y3(List list, CategoryTabTheme categoryTabTheme) {
        list.getClass();
        categoryTabTheme.getClass();
        ArrayList arrayList = this.C0;
        arrayList.clear();
        arrayList.addAll(list);
        MutableLiveData mutableLiveData = this.Y;
        MutableLiveData mutableLiveData2 = this.W;
        MutableLiveData mutableLiveData3 = this.V;
        MutableLiveData mutableLiveData4 = this.X;
        String value = this.f41665g.getValue("android_home_revamp_v2_ftue_config");
        if (value == null) {
            value = "{\"is_enabled\":\"true\",\"frequency_count\":\"1\",\"greeting_text\":\"\",\"ftue_text\":\"Explore all categories!\\nOr pickup where you've left off\",\"cta_text\":\"Tap to continue\"}";
        }
        try {
            p pVar = (p) in.swiggy.android.tejas.commons.utils.a.a().a(value, p.class);
            this.U = pVar;
            mutableLiveData3.setValue(pVar.getGreetingText());
            List listSplit$default = StringsKt__StringsKt.split$default(pVar.getFtueText(), new String[]{"\n"}, false, 2, 2, null);
            if (listSplit$default.size() > 1) {
                mutableLiveData2.setValue(listSplit$default.get(0));
                mutableLiveData4.setValue(listSplit$default.get(1));
            } else {
                mutableLiveData2.setValue(pVar.getFtueText());
                mutableLiveData4.setValue(null);
            }
            mutableLiveData.setValue(pVar.getCtaText());
        } catch (Exception e2) {
            this.U = null;
            mutableLiveData3.setValue(null);
            mutableLiveData2.setValue(null);
            mutableLiveData4.setValue(null);
            mutableLiveData.setValue(null);
            w.l("HP REVAMP FTUE", e2);
        }
        this.Z.f(this.f41667i.n(in.swiggy.android.foodcommons.c.dimen_72dp) + this.L.b);
    }

    public final void a4(BusinessLine businessLine) {
        BusinessLine businessLine2 = businessLine;
        businessLine2.getClass();
        if (in.swiggy.android.discovery.pageviewmodels.n.f42264a) {
            return;
        }
        BusinessLine businessLine3 = BusinessLine.Food;
        in.swiggy.android.discovery.pmm.a aVar = in.swiggy.android.discovery.pmm.a.f42307a;
        if (businessLine2 != businessLine3 || aVar.a(FoodPmmOrchestrator$PmmType.BL_FTUE)) {
            ArrayList arrayList = this.C0;
            if (arrayList.isEmpty() || arrayList.size() == 1) {
                if (businessLine2 == businessLine3) {
                    aVar.e(FoodPmmOrchestrator$PmmType.BL_FTUE);
                }
                this.K.invoke();
                return;
            }
            Iterator it = arrayList.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if (((in.swiggy.android.bottombar.j) it.next()).e()) {
                    break;
                } else {
                    i2++;
                }
            }
            int iMax = Math.max(0, i2);
            if (in.swiggy.android.discovery.pageviewmodels.n.e(businessLine2)) {
                in.swiggy.android.bottombar.j jVar = (in.swiggy.android.bottombar.j) CollectionsKt.W(iMax, arrayList);
                BusinessLine businessLineO = com.bumptech.glide.e.O(this.J, jVar != null ? jVar.c() : null);
                if (businessLineO != null) {
                    businessLine2 = businessLineO;
                }
                com.moengage.pushbase.model.b bVarR = in.swiggy.android.foodcartcommons.services.c.r(businessLine2);
                this.F.f(CollectionsKt.E0(arrayList));
                this.w.f(iMax);
                int color = Color.parseColor(bVarR.c());
                int color2 = Color.parseColor(bVarR.d());
                int iArgb = Color.argb(230, 0, 0, 0);
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{color, color2, iArgb, 0});
                if (Build.VERSION.SDK_INT >= 29) {
                    gradientDrawable.setGradientType(0);
                    gradientDrawable.setColors(new int[]{color, color2, iArgb, 0}, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.35f, 0.5f, 1.0f});
                } else {
                    gradientDrawable.setColors(new int[]{color, color2, iArgb, Color.argb(115, 0, 0, 0), 0});
                }
                this.c0.f(gradientDrawable);
                int color3 = Color.parseColor(bVarR.b());
                int i3 = in.swiggy.android.commonsui.ui.g.dimen_20dp;
                in.swiggy.android.mvvm.services.k kVar = this.f41667i;
                float fN = kVar.n(i3);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setShape(0);
                gradientDrawable2.setColor(color3);
                gradientDrawable2.setCornerRadius(fN);
                this.p0.f(gradientDrawable2);
                this.z.f(new BottomBarItemThemeConfig(new BottomBarBackgroundDetails("#00000000", null, null, null, null, 30, null), new BottomBarBackgroundDetails("#1AFFFFFF", "#1AFFFFFF", "#0DFFFFFF", "#00000000", "TOP_BOTTOM"), new StrokeDetails(20, 1, "#CCFFFFFF"), new StrokeDetails(20, 1, "#9EFFFFFF"), "#CCFFFFFF", "#A6FFFFFF", kVar.b(in.swiggy.android.commonsui.ui.f.transparent), new IconOpacity(Float.valueOf(0.2f), Float.valueOf(1.0f))));
                in.swiggy.android.bottombar.j jVar2 = (in.swiggy.android.bottombar.j) CollectionsKt.W(iMax, arrayList);
                String strF = jVar2 != null ? jVar2.f() : null;
                if (strF == null) {
                    strF = "";
                }
                if (strF.length() > 0) {
                    this.Y.setValue("Continue to ".concat(strF));
                }
                this.T.f(true);
                in.swiggy.android.mvvm.home.viewmodel.j jVar3 = this.P;
                Boolean bool = Boolean.FALSE;
                jVar3.invoke(bool, bool);
                this.N.getClass();
                this.O.invoke(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                dagger.a aVar2 = this.f41663e;
                in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) aVar2.get();
                String str = (String) this.M.invoke();
                p pVar = this.U;
                String strC = pVar != null ? pVar.getGreetingText() : null;
                p pVar2 = this.U;
                String strO = androidx.camera.camera2.internal.l.o(strC, pVar2 != null ? pVar2.getFtueText() : null);
                HashMap map = new HashMap();
                if (((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) this.f41664f.get())).D()) {
                    map.put("ui_version", "v2");
                }
                in.swiggy.android.analytics.gtm.c cVarS = aVar3.s(str, "impression-ftue-popup", strO, 0, "", map);
                cVarS.getClass();
                ((in.swiggy.android.analytics.interfaces.a) aVar2.get()).a(cVarS);
                kotlinx.coroutines.n.w((d0) this.s.getF87262a(), null, null, new FtueCategoryTabViewModel$handleFTUEForHPRevamp$1(this, null), 3);
            }
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        AnimatorSet animatorSet = this.R;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.R = null;
        super.onCleared();
    }
}
