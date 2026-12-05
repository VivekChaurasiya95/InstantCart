package in.swiggy.android.clusterwidget.themedrop;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.appevents.j;
import com.google.android.material.appbar.AppBarLayout;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.blpathways.d;
import in.swiggy.android.clusterwidget.masthead.i;
import in.swiggy.android.commons.utils.b0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.g;
import in.swiggy.android.mndutils.navigation.v;
import in.swiggy.android.mndutils.navigation.w2;
import in.swiggy.android.mndutils.theming.e;
import in.swiggy.android.mndutils.theming.f;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.PopupInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.feature.home.model.pageconfig.l;
import in.swiggy.android.tejas.feature.home.model.pageconfig.m;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public int A;
    public final Lazy B;
    public final int C;
    public m D;
    public boolean E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData f31279a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f31280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f31281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.apputils.relevance.a f31282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f31283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f31284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BusinessLine f31285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i f31286i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.b f31287j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f f31288k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b f31289l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f31290m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final ObservableInt s;
    public final ObservableInt t;
    public final Lazy u;
    public boolean v;
    public final Lazy w;
    public final Lazy x;
    public int y;
    public int z;

    public c(MutableLiveData mutableLiveData, SharedPreferences sharedPreferences, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.apputils.relevance.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, String str, BusinessLine businessLine, i iVar, in.swiggy.android.cappingsdk.b bVar, Integer num, f fVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar2) {
        int iA;
        sharedPreferences.getClass();
        kVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        str.getClass();
        businessLine.getClass();
        iVar.getClass();
        bVar.getClass();
        this.f31279a = mutableLiveData;
        this.b = sharedPreferences;
        this.f31280c = kVar;
        this.f31281d = cVar;
        this.f31282e = aVar;
        this.f31283f = aVar2;
        this.f31284g = str;
        this.f31285h = businessLine;
        this.f31286i = iVar;
        this.f31287j = bVar;
        this.f31288k = fVar;
        this.f31289l = bVar2;
        if (num != null) {
            iA = num.intValue();
        } else {
            iA = kVar.a(businessLine == BusinessLine.Dineout ? g.dineout_primary : in.swiggy.android.commonsui.ui.f.white);
        }
        this.f31290m = iA;
        this.n = LazyKt.lazy(new d(27));
        this.o = LazyKt.lazy(new d(28));
        this.p = LazyKt.lazy(new d(29));
        int i2 = 0;
        this.q = LazyKt.lazy(new a(i2));
        int i3 = 1;
        this.r = LazyKt.lazy(new a(i3));
        this.s = new ObservableInt(iA);
        this.t = new ObservableInt(iA);
        int i4 = 2;
        this.u = LazyKt.lazy(new a(i4));
        this.v = true;
        this.w = LazyKt.lazy(new b(this, i2));
        this.x = LazyKt.lazy(new b(this, i3));
        Lazy lazy = LazyKt.lazy(new b(this, i4));
        this.B = lazy;
        this.C = ((Boolean) lazy.getF87262a()).booleanValue() ? 425 : 500;
    }

    public static void l(c cVar, List list, boolean z, int i2) {
        Object next;
        if ((i2 & 2) != 0) {
            z = false;
        }
        boolean z2 = (i2 & 4) == 0;
        cVar.getClass();
        list.getClass();
        if (!cVar.f31286i.w.b || z2) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((HomeConfig) next) instanceof l));
            l lVar = next instanceof l ? (l) next : null;
            if (!cVar.t(lVar)) {
                cVar.D = null;
                cVar.b(true);
                return;
            }
            if (cVar.D == null) {
                cVar.D = new m(lVar, 1);
                cVar.a(true);
            }
            if (z && cVar.n()) {
                cVar.a(true);
            }
        }
    }

    public final void a(boolean z) {
        l lVarA;
        l lVarA2;
        l lVarA3;
        l lVarA4;
        l lVarA5;
        PopupInfo popupInfoI;
        l lVarA6;
        l lVarA7;
        l lVarA8;
        l lVarA9;
        WidgetTheme widgetThemeL;
        ThemeInfo defaultMode;
        f fVar;
        WidgetTheme widgetThemeL2;
        ThemeInfo defaultMode2;
        BottomBarItemThemeConfig bottomBarItemThemeConfigJ;
        l lVarA10;
        m mVar = this.D;
        if (mVar != null) {
            SharedPreferences sharedPreferences = this.b;
            String string = sharedPreferences.getString("THEME_DROP_ID", null);
            if (string == null || StringsKt.T(string)) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                m mVar2 = this.D;
                editorEdit.putString("THEME_DROP_ID", (mVar2 == null || (lVarA10 = mVar2.a()) == null) ? null : lVarA10.k()).apply();
            }
            MutableLiveData mutableLiveData = this.f31279a;
            if (mutableLiveData != null) {
                mVar.c(o());
                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.a(mVar)));
            }
            l lVarA11 = mVar.a();
            String selectedTextColor = (lVarA11 == null || (bottomBarItemThemeConfigJ = lVarA11.j()) == null) ? null : bottomBarItemThemeConfigJ.getSelectedTextColor();
            if (((selectedTextColor != null && selectedTextColor.length() != 0) || z) && (fVar = this.f31288k) != null) {
                l lVarA12 = mVar.a();
                BottomBarItemThemeConfig bottomBarItemThemeConfigJ2 = lVarA12 != null ? lVarA12.j() : null;
                l lVarA13 = mVar.a();
                fVar.f57454c[0] = new e(bottomBarItemThemeConfigJ2, (lVarA13 == null || (widgetThemeL2 = lVarA13.l()) == null || (defaultMode2 = widgetThemeL2.getDefaultMode()) == null) ? null : defaultMode2.getThemeType());
                fVar.g(fVar.b(), false, true);
            }
            if (mutableLiveData != null) {
                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new v(true)));
            }
            ObservableInt observableInt = (ObservableInt) this.p.getF87262a();
            l lVarA14 = mVar.a();
            observableInt.f(com.facebook.appevents.internal.e.Q((lVarA14 == null || (widgetThemeL = lVarA14.l()) == null || (defaultMode = widgetThemeL.getDefaultMode()) == null) ? null : defaultMode.getBackgroundColor(), 0));
            this.D = mVar;
            Boolean boolValueOf = Boolean.valueOf(mVar.b());
            Boolean bool = Boolean.TRUE;
            boolean zEquals = boolValueOf.equals(bool);
            Lazy lazy = this.r;
            if (zEquals && j.C(Boolean.valueOf(c().b))) {
                ObservableField observableFieldH = h();
                m mVar3 = this.D;
                observableFieldH.f(d((mVar3 == null || (lVarA9 = mVar3.a()) == null) ? null : lVarA9.d()));
                ObservableField observableFieldE = e();
                m mVar4 = this.D;
                observableFieldE.f((mVar4 == null || (lVarA8 = mVar4.a()) == null) ? null : lVarA8.e());
                ObservableField observableField = (ObservableField) lazy.getF87262a();
                m mVar5 = this.D;
                observableField.f((mVar5 == null || (lVarA7 = mVar5.a()) == null) ? null : lVarA7.g());
                m mVar6 = this.D;
                String strD = d((mVar6 == null || (lVarA6 = mVar6.a()) == null) ? null : lVarA6.g());
                in.swiggy.android.apputils.relevance.a aVar = this.f31282e;
                in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(aVar.f30387a);
                eVar.getClass();
                in.swiggy.android.commonsui.glide.d dVarB = eVar.B(strD);
                dVarB.getClass();
                dVarB.b0();
                m mVar7 = this.D;
                String strD2 = d((mVar7 == null || (lVarA5 = mVar7.a()) == null || (popupInfoI = lVarA5.i()) == null) ? null : popupInfoI.getImage());
                in.swiggy.android.commonsui.glide.e eVar2 = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(aVar.f30387a);
                eVar2.getClass();
                in.swiggy.android.commonsui.glide.d dVarB2 = eVar2.B(strD2);
                dVarB2.getClass();
                dVarB2.b0();
                m mVar8 = this.D;
                if (mVar8 != null && (lVarA4 = mVar8.a()) != null) {
                    String strF = lVarA4.f();
                    if (strF == null) {
                        strF = "";
                    }
                    String entityType = lVarA4.getEntityType();
                    in.swiggy.android.cappingsdk.a aVar2 = new in.swiggy.android.cappingsdk.a(strF, entityType != null ? entityType : "", lVarA4.getFrequencyCapping(), false);
                    if (lVarA4.f() != null && lVarA4.getEntityType() != null && lVarA4.getFrequencyCapping() != null) {
                        this.f31287j.c(CappingMode.VIEW, aVar2);
                    }
                }
                m mVar9 = this.D;
                String strK = (mVar9 == null || (lVarA3 = mVar9.a()) == null) ? null : lVarA3.k();
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                m mVar10 = this.D;
                String requestId = (mVar10 == null || (lVarA2 = mVar10.a()) == null) ? null : lVarA2.getRequestId();
                m mVar11 = this.D;
                String strK2 = (mVar11 == null || (lVarA = mVar11.a()) == null) ? null : lVarA.k();
                aVar3.getClass();
                HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, strK2);
                in.swiggy.android.analytics.interfaces.a aVar4 = this.f31283f;
                aVar4.a(aVar4.i(this.f31284g, "impression-theme-drop-background", "", "", strK, mapC));
            } else {
                m mVar12 = this.D;
                if (j.C(mVar12 != null ? Boolean.valueOf(mVar12.b()) : null)) {
                    h().f(null);
                    e().f(null);
                    ((ObservableField) lazy.getF87262a()).f(null);
                }
            }
            ObservableBoolean observableBooleanC = c();
            m mVar13 = this.D;
            observableBooleanC.f(Intrinsics.e(mVar13 != null ? Boolean.valueOf(mVar13.b()) : null, bool));
            m mVar14 = this.D;
            p(Intrinsics.e(mVar14 != null ? Boolean.valueOf(mVar14.b()) : null, bool));
        }
    }

    public final void b(boolean z) {
        androidx.compose.ui.unit.a.s(this.b, "THEME_DROP_ID");
        this.y = 0;
        this.z = 0;
        ((ObservableInt) this.p.getF87262a()).f(0);
        this.A = 0;
        MutableLiveData mutableLiveData = this.f31279a;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.a(new m(null, 2))));
        }
        f fVar = this.f31288k;
        if (fVar != null) {
            fVar.f57454c[0] = null;
            fVar.g(fVar.b(), false, true);
        }
        if (z && mutableLiveData != null) {
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new v(false)));
        }
        ((ObservableField) this.r.getF87262a()).f(null);
        h().f(null);
        e().f(null);
        c().f(false);
        ObservableInt observableInt = this.s;
        int i2 = this.f31290m;
        observableInt.f(i2);
        this.t.f(i2);
        this.D = null;
    }

    public final ObservableBoolean c() {
        return (ObservableBoolean) this.n.getF87262a();
    }

    public final String d(String str) {
        if (str == null) {
            str = "";
        }
        String str2 = str;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f31281d;
        return in.swiggy.android.commons.utils.contextservice.c.i(((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d(), -1, 192, cVar, this.f31285h, str2, false, false);
    }

    public final ObservableField e() {
        return (ObservableField) this.u.getF87262a();
    }

    public final ObservableInt f() {
        return (ObservableInt) this.o.getF87262a();
    }

    public final ObservableInt g() {
        return this.t;
    }

    public final ObservableField h() {
        return (ObservableField) this.q.getF87262a();
    }

    public final void i(AppBarLayout appBarLayout, int i2, boolean z) {
        if (this.D != null) {
            this.y = Math.abs(i2);
            this.z = appBarLayout.getTotalScrollRange();
            int i3 = z ? -1 : 0;
            int i4 = this.y;
            if (i4 > i3 && i4 < appBarLayout.getTotalScrollRange()) {
                f().f(this.A - this.y);
            }
            q(n());
        }
    }

    public final void j(int i2) {
        m mVar = this.D;
        Lazy lazy = this.B;
        if (mVar == null || Math.abs(i2) >= this.C) {
            if (((Boolean) lazy.getF87262a()).booleanValue()) {
                r(true);
                return;
            }
            return;
        }
        this.A = -i2;
        int i3 = this.y;
        if (i3 == 0 || i3 >= this.z) {
            f().f(this.A - this.y);
        }
        if (((Boolean) lazy.getF87262a()).booleanValue()) {
            r(false);
        } else {
            q(n());
        }
    }

    public final void k() {
        if (((Boolean) this.B.getF87262a()).booleanValue()) {
            boolean z = (n() && o() && m()) ? false : true;
            MutableLiveData mutableLiveData = this.f31279a;
            if (mutableLiveData != null) {
                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new w2(z)));
            }
        }
    }

    public final boolean m() {
        l lVarA;
        WidgetTheme widgetThemeL;
        ThemeInfo defaultMode;
        m mVar = this.D;
        return ((mVar == null || (lVarA = mVar.a()) == null || (widgetThemeL = lVarA.l()) == null || (defaultMode = widgetThemeL.getDefaultMode()) == null) ? null : defaultMode.getThemeType()) == ThemeType.THEME_TYPE_DARK;
    }

    public final boolean n() {
        return this.A >= 0 && this.y == 0;
    }

    public final boolean o() {
        l lVarA;
        l lVarA2;
        m mVar = this.D;
        if (!Intrinsics.e((mVar == null || (lVarA2 = mVar.a()) == null) ? null : Boolean.valueOf(lVarA2.c()), Boolean.TRUE)) {
            m mVar2 = this.D;
            if (j.C((mVar2 == null || (lVarA = mVar2.a()) == null) ? null : Boolean.valueOf(lVarA.c()))) {
                String string = this.b.getString("THEME_DROP_ID", null);
                if (!(string == null || StringsKt.T(string))) {
                }
            }
            return false;
        }
        return true;
    }

    public final void p(boolean z) {
        l lVarA;
        PopupInfo popupInfoI;
        Lazy lazy = this.w;
        if (z) {
            m mVar = this.D;
            String image = (mVar == null || (lVarA = mVar.a()) == null || (popupInfoI = lVarA.i()) == null) ? null : popupInfoI.getImage();
            if (j.C(Boolean.valueOf(image == null || image.length() == 0)) && c().b) {
                if (j.C(Boolean.valueOf(((b0) lazy.getF87262a()).a()))) {
                    ((b0) lazy.getF87262a()).b();
                    return;
                }
                return;
            }
        }
        ((b0) lazy.getF87262a()).b();
    }

    public final void q(boolean z) {
        boolean z2 = this.v;
        ObservableInt observableInt = this.t;
        ObservableInt observableInt2 = this.s;
        int iA = this.f31290m;
        if (z2 || z) {
            float fAbs = Math.abs(this.A - this.y) / ((Number) this.x.getF87262a()).intValue();
            int i2 = (int) (255.0f * fAbs);
            if (i2 <= 0) {
                i2 = 0;
            }
            if (255 <= i2) {
                i2 = 255;
            }
            observableInt2.f((i2 << 24) + (16777215 & iA));
            if (fAbs < 1.0f) {
                iA = this.f31280c.a(in.swiggy.android.commonsui.ui.f.transparent);
            }
            observableInt.f(iA);
        } else {
            observableInt2.f(iA);
            observableInt.f(iA);
        }
        if (z) {
            if (m() && Boolean.valueOf(this.E).equals(Boolean.TRUE)) {
                s(ThemeType.THEME_TYPE_DARK);
                this.E = false;
                return;
            }
            return;
        }
        if (m() && j.C(Boolean.valueOf(this.E))) {
            s(ThemeType.THEME_TYPE_LIGHT);
            this.E = true;
        }
    }

    public final void r(boolean z) {
        ObservableInt observableInt = this.t;
        ObservableInt observableInt2 = this.s;
        if (!z) {
            observableInt2.f(0);
            observableInt.f(0);
            if (m() && this.E) {
                s(ThemeType.THEME_TYPE_DARK);
                this.E = false;
                return;
            }
            return;
        }
        if (z) {
            int i2 = this.f31290m;
            observableInt2.f(i2);
            observableInt.f(i2);
            if (!m() || this.E) {
                return;
            }
            s(ThemeType.THEME_TYPE_LIGHT);
            this.E = true;
        }
    }

    public final void s(ThemeType themeType) {
        l lVarA;
        themeType.getClass();
        f fVar = this.f31288k;
        if (fVar != null) {
            m mVar = this.D;
            fVar.f57454c[0] = new e((mVar == null || (lVarA = mVar.a()) == null) ? null : lVarA.j(), themeType);
            fVar.g(fVar.b(), false, true);
        }
    }

    public final boolean t(l lVar) {
        String strE;
        if (lVar == null) {
            return false;
        }
        String strD = lVar.d();
        return !((strD == null || strD.length() == 0) && ((strE = lVar.e()) == null || strE.length() == 0)) && in.swiggy.android.network.interceptors.v.t(this.b, "enable_theme_drop_flag", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
    }

    public /* synthetic */ c(MediatorLiveData mediatorLiveData, SharedPreferences sharedPreferences, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.apputils.relevance.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, String str, BusinessLine businessLine, i iVar, in.swiggy.android.cappingsdk.b bVar, f fVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar2, int i2) {
        this(mediatorLiveData, sharedPreferences, kVar, cVar, aVar, aVar2, str, businessLine, iVar, bVar, (Integer) null, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : fVar, (i2 & 4096) != 0 ? null : bVar2);
    }
}
