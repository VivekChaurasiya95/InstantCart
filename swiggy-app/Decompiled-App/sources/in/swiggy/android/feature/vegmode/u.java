package in.swiggy.android.feature.vegmode;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.ViewModel;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.home.model.VegModeSelectType;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.Options;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.VegModePopupInfo;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.VegModeUserPrefOption;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;
import okhttp3.HttpUrl;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f50618a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f50619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c0 f50620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IFeatureFlags f50621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.w f50622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f50623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e0 f50624h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q0 f50625i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e0 f50626j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f50627k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f50628l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q0 f50629m;
    public final e0 n;
    public String o;
    public VegModeSelectType p;
    public boolean q;

    public u(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, c0 c0Var, IFeatureFlags iFeatureFlags, in.swiggy.android.commonsui.utils.w wVar) {
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        c0Var.getClass();
        iFeatureFlags.getClass();
        this.f50618a = cVar;
        this.b = kVar;
        this.f50619c = aVar;
        this.f50620d = c0Var;
        this.f50621e = iFeatureFlags;
        this.f50622f = wVar;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(null);
        this.f50623g = q0VarA;
        this.f50624h = kotlinx.coroutines.flow.i.d(q0VarA);
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(null);
        this.f50625i = q0VarA2;
        this.f50626j = kotlinx.coroutines.flow.i.d(q0VarA2);
        this.f50627k = LazyKt.lazy(new t(this, 2));
        this.f50628l = LazyKt.lazy(new t(this, 3));
        q0 q0VarA3 = kotlinx.coroutines.flow.i.a(i.f50585a);
        this.f50629m = q0VarA3;
        this.n = kotlinx.coroutines.flow.i.d(q0VarA3);
        this.o = "";
        this.p = VegModeSelectType.VEG_MODE_TYPE_NONE;
    }

    public static final void J3(u uVar) {
        q0 q0Var = uVar.f50629m;
        q0Var.getClass();
        q0Var.l(null, e.f50583a);
    }

    public static final void K3(u uVar) {
        String strM;
        String strT;
        List<String> listPathSegments;
        VegModeUserPrefOption vegModeUserPrefOption;
        VegModeUserPrefOption vegModeUserPrefOption2;
        q0 q0Var = uVar.f50623g;
        q0 q0Var2 = uVar.f50629m;
        e0 e0Var = uVar.f50624h;
        p0 p0Var = e0Var.f87960a;
        p0 p0Var2 = e0Var.f87960a;
        Object value = p0Var.getValue();
        l lVar = value instanceof l ? (l) value : null;
        if (lVar != null) {
            for (j jVar : lVar.f50596c) {
                boolean z = jVar.f50587c;
                String str = jVar.f50588d;
                String str2 = jVar.b;
                if (z) {
                    uVar.Q3();
                    Object value2 = p0Var2.getValue();
                    l lVar2 = value2 instanceof l ? (l) value2 : null;
                    if (Intrinsics.e((lVar2 == null || (vegModeUserPrefOption2 = lVar2.f50597d) == null) ? null : vegModeUserPrefOption2.getIsChecked(), Boolean.TRUE)) {
                        Object value3 = p0Var2.getValue();
                        l lVar3 = value3 instanceof l ? (l) value3 : null;
                        strM = defpackage.w.m(str2, "&", (lVar3 == null || (vegModeUserPrefOption = lVar3.f50597d) == null) ? null : vegModeUserPrefOption.getField());
                    } else {
                        strM = str2;
                    }
                    if (!uVar.N3(str)) {
                        d dVar = new d(strM);
                        q0Var2.getClass();
                        q0Var2.l(null, dVar);
                        break;
                    }
                    h hVar = new h(strM);
                    q0Var2.getClass();
                    q0Var2.l(null, hVar);
                    m mVar = new m(str, new t(uVar, 0));
                    q0Var.getClass();
                    q0Var.l(null, mVar);
                    str2.getClass();
                    if (x.x(str2, "swiggy://", false)) {
                        strT = x.t(str2, "swiggy://", "https://www.swiggy.com/", false);
                    } else if (x.x(str2, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                        strT = x.t(str2, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                    } else if (x.x(str2, "toing://", false)) {
                        strT = x.t(str2, "toing://", "https://www.swiggy.com/", false);
                    } else {
                        strT = x.x(str2, "instamart://", false) ? x.t(str2, "instamart://", "https://www.swiggy.com/", false) : str2;
                    }
                    HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
                    if (x.x(str2, "swiggy://", false) || x.x(str2, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str2, "instamart://", false) || x.x(str2, "swiggydiners://", false) || x.x(str2, "toing://", false)) {
                        try {
                            int length = str2.length();
                            int iQ = StringsKt.Q(str2, ':', 0, 6);
                            int i2 = iQ + 2;
                            if (length > i2 && str2.charAt(iQ + 1) == '/' && str2.charAt(i2) == '/') {
                                int i3 = iQ + 3;
                                int i4 = i3;
                                while (i4 < length) {
                                    char cCharAt = str2.charAt(i4);
                                    if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                        break;
                                    } else {
                                        i4++;
                                    }
                                }
                                str2.substring(i3, i4);
                            }
                        } catch (Exception unused) {
                        }
                    } else if (httpUrlV != null) {
                        httpUrlV.getHost();
                    }
                    if (httpUrlV != null) {
                        httpUrlV.query();
                    }
                    if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
                        a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                    } else {
                        new ArrayList(listPathSegments);
                    }
                    if (httpUrlV != null) {
                        httpUrlV.encodedPath();
                    }
                    String strQueryParameter = httpUrlV != null ? httpUrlV.queryParameter("userSignalValue") : null;
                    if (strQueryParameter == null) {
                        strQueryParameter = "-";
                    }
                    String str3 = strQueryParameter;
                    in.swiggy.android.analytics.interfaces.a aVar = uVar.f50619c;
                    aVar.a(aVar.f(9999, com.facebook.appevents.f.b ? "irctc_food_screen" : "food-page", "impression-veg-mode-splash-screen", str3, "-"));
                    break;
                }
            }
        }
        Object value4 = p0Var2.getValue();
        k kVar = value4 instanceof k ? (k) value4 : null;
        if (kVar != null) {
            for (j jVar2 : kVar.f50591d) {
                boolean z2 = jVar2.f50587c;
                String str4 = jVar2.f50588d;
                String str5 = jVar2.b;
                if (z2) {
                    uVar.Q3();
                    if (uVar.N3(str4)) {
                        h hVar2 = new h(str5);
                        q0Var2.getClass();
                        q0Var2.l(null, hVar2);
                        m mVar2 = new m(str4, new t(uVar, 1));
                        q0Var.getClass();
                        q0Var.l(null, mVar2);
                        return;
                    }
                    if (str5.length() == 0) {
                        q0Var2.getClass();
                        q0Var2.l(null, b.f50581a);
                        return;
                    } else {
                        d dVar2 = new d(str5);
                        q0Var2.getClass();
                        q0Var2.l(null, dVar2);
                        return;
                    }
                }
            }
        }
    }

    public static final void L3(u uVar) {
        Object value;
        l lVar;
        q0 q0Var = uVar.f50623g;
        do {
            value = q0Var.getValue();
            n nVar = (n) value;
            lVar = null;
            l lVar2 = nVar instanceof l ? (l) nVar : null;
            if (lVar2 != null) {
                VegModeUserPrefOption vegModeUserPrefOption = ((l) nVar).f50597d;
                VegModeUserPrefOption vegModeUserPrefOptionA = VegModeUserPrefOption.a(vegModeUserPrefOption, Boolean.valueOf(!Intrinsics.e(vegModeUserPrefOption.getIsChecked(), Boolean.TRUE)));
                String str = lVar2.f50595a;
                String str2 = lVar2.b;
                List list = lVar2.f50596c;
                String str3 = lVar2.f50598e;
                String str4 = lVar2.f50599f;
                Function0 function0 = lVar2.f50600g;
                Function0 function1 = lVar2.f50601h;
                Function1 function2 = lVar2.f50602i;
                Function0 function3 = lVar2.f50603j;
                str.getClass();
                lVar = new l(str, str2, list, vegModeUserPrefOptionA, str3, str4, function0, function1, function2, function3);
            }
        } while (!q0Var.j(value, lVar));
    }

    public static final void M3(u uVar, j jVar) {
        q0 q0Var = uVar.f50623g;
        Object value = q0Var.getValue();
        l lVar = value instanceof l ? (l) value : null;
        if (lVar != null) {
            String str = lVar.f50595a;
            String str2 = lVar.b;
            String str3 = lVar.f50598e;
            String str4 = lVar.f50599f;
            VegModeSelectionPopupViewModel$optionSelected$1$1 vegModeSelectionPopupViewModel$optionSelected$1$1 = new VegModeSelectionPopupViewModel$optionSelected$1$1(0, uVar, u.class, "handleCtaClick", "handleCtaClick()V", 0);
            VegModeSelectionPopupViewModel$optionSelected$1$2 vegModeSelectionPopupViewModel$optionSelected$1$2 = new VegModeSelectionPopupViewModel$optionSelected$1$2(0, uVar, u.class, "dismiss", "dismiss()V", 0);
            VegModeSelectionPopupViewModel$optionSelected$1$3 vegModeSelectionPopupViewModel$optionSelected$1$3 = new VegModeSelectionPopupViewModel$optionSelected$1$3(1, uVar, u.class, "optionSelected", "optionSelected(Lin/swiggy/android/feature/vegmode/VegModeOption;)V", 0);
            List<j> list = lVar.f50596c;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            for (j jVar2 : list) {
                String str5 = jVar2.f50586a;
                String str6 = jVar2.b;
                arrayList.add(new j(str5, str6, jVar2.f50588d, Intrinsics.e(jVar.b, str6)));
            }
            q0Var.l(null, new l(str, str2, arrayList, lVar.f50597d, str3, str4, vegModeSelectionPopupViewModel$optionSelected$1$1, vegModeSelectionPopupViewModel$optionSelected$1$2, vegModeSelectionPopupViewModel$optionSelected$1$3, new VegModeSelectionPopupViewModel$optionSelected$1$5(0, uVar, u.class, "handleVegModePreferenceChanged", "handleVegModePreferenceChanged()V", 0)));
        }
        Object value2 = q0Var.getValue();
        k kVar = value2 instanceof k ? (k) value2 : null;
        if (kVar != null) {
            String str7 = kVar.f50589a;
            String str8 = kVar.f50590c;
            String str9 = kVar.b;
            VegModeSelectionPopupViewModel$optionSelected$2$1 vegModeSelectionPopupViewModel$optionSelected$2$1 = new VegModeSelectionPopupViewModel$optionSelected$2$1(0, uVar, u.class, "handleCtaClick", "handleCtaClick()V", 0);
            VegModeSelectionPopupViewModel$optionSelected$2$2 vegModeSelectionPopupViewModel$optionSelected$2$2 = new VegModeSelectionPopupViewModel$optionSelected$2$2(0, uVar, u.class, "dismiss", "dismiss()V", 0);
            VegModeSelectionPopupViewModel$optionSelected$2$3 vegModeSelectionPopupViewModel$optionSelected$2$3 = new VegModeSelectionPopupViewModel$optionSelected$2$3(1, uVar, u.class, "optionSelected", "optionSelected(Lin/swiggy/android/feature/vegmode/VegModeOption;)V", 0);
            ArrayList<j> arrayList2 = kVar.f50591d;
            ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
            for (j jVar3 : arrayList2) {
                String str10 = jVar3.f50586a;
                String str11 = jVar3.b;
                arrayList3.add(new j(str10, str11, jVar3.f50588d, Intrinsics.e(jVar.b, str11)));
            }
            q0Var.l(null, new k(str7, str9, str8, arrayList3, vegModeSelectionPopupViewModel$optionSelected$2$2, vegModeSelectionPopupViewModel$optionSelected$2$3, vegModeSelectionPopupViewModel$optionSelected$2$1));
        }
    }

    public final boolean N3(String str) {
        return str.length() > 0 && this.f50620d.c() && !((Boolean) this.f50627k.getF87262a()).booleanValue() && P3(str);
    }

    /* JADX WARN: Code duplicated, block: B:152:0x0343  */
    public final void O3(Bundle bundle) {
        u uVar;
        Object kVar;
        String str;
        Iterable iterable;
        Object next;
        Boolean boolValueOf;
        VegModeUserPrefOption vegModeUserPrefOption;
        Boolean isChecked;
        VegModeUserPrefOption vegModeUserPrefOption2;
        String str2;
        String subText;
        String text;
        b bVar = b.f50581a;
        q0 q0Var = this.f50629m;
        if (bundle == null) {
            q0Var.getClass();
            q0Var.l(null, bVar);
            return;
        }
        if (!bundle.containsKey("popup_data")) {
            q0Var.getClass();
            q0Var.l(null, bVar);
            return;
        }
        int i2 = 0;
        this.q = bundle.getBoolean("is_gourmet_dark", false);
        Parcelable parcelable = bundle.getParcelable("popup_data");
        VegModePopupInfo vegModePopupInfo = parcelable instanceof VegModePopupInfo ? (VegModePopupInfo) parcelable : null;
        if (vegModePopupInfo == null) {
            return;
        }
        List<Options> options = vegModePopupInfo.getOptions();
        ArrayList arrayList = new ArrayList(b0.q(options, 10));
        for (Options options2 : options) {
            arrayList.add(this.q ? options2.getDarkThemeTransitionAssetId() : options2.getTransitionAssetId());
        }
        q0 q0Var2 = this.f50625i;
        q0Var2.getClass();
        q0Var2.l(null, arrayList);
        this.o = vegModePopupInfo.getTitle();
        this.p = vegModePopupInfo.getVegModeSelectType();
        boolean zContains = a0.j(VegModeSelectType.VEG_MODE_TYPE_NONE, VegModeSelectType.VEG_MODE_TYPE_INVALID).contains(vegModePopupInfo.getVegModeSelectType());
        in.swiggy.android.mvvm.services.k kVar2 = this.b;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f50618a;
        if (zContains) {
            String title = vegModePopupInfo.getTitle();
            String strB = in.swiggy.android.commons.utils.contextservice.c.b(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_100dp), kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_100dp), 224, cVar, null, vegModePopupInfo.getImage(), false, true);
            CTA cta = vegModePopupInfo.getCta();
            String str3 = (cta == null || (text = cta.getText()) == null) ? "" : text;
            CTA cta2 = vegModePopupInfo.getCta();
            String str4 = (cta2 == null || (subText = cta2.getSubText()) == null) ? "" : subText;
            VegModeSelectionPopupViewModel$setArguments$2$1 vegModeSelectionPopupViewModel$setArguments$2$1 = new VegModeSelectionPopupViewModel$setArguments$2$1(0, this, u.class, "handleCtaClick", "handleCtaClick()V", 0);
            VegModeSelectionPopupViewModel$setArguments$2$2 vegModeSelectionPopupViewModel$setArguments$2$2 = new VegModeSelectionPopupViewModel$setArguments$2$2(0, this, u.class, "dismiss", "dismiss()V", 0);
            VegModeSelectionPopupViewModel$setArguments$2$3 vegModeSelectionPopupViewModel$setArguments$2$3 = new VegModeSelectionPopupViewModel$setArguments$2$3(1, this, u.class, "optionSelected", "optionSelected(Lin/swiggy/android/feature/vegmode/VegModeOption;)V", 0);
            List options3 = vegModePopupInfo.getOptions();
            ArrayList arrayList2 = new ArrayList(b0.q(options3, 10));
            int i3 = 0;
            for (Object obj : options3) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    a0.p();
                    throw null;
                }
                Options options4 = (Options) obj;
                arrayList2.add(new j(options4.getText(), options4.getActionDeeplink(), this.q ? options4.getDarkThemeTransitionAssetId() : options4.getTransitionAssetId(), i3 == 0));
                i3 = i4;
            }
            kVar = new l(title, strB, arrayList2, vegModePopupInfo.getVegModeUserPrefOption(), str3, str4, vegModeSelectionPopupViewModel$setArguments$2$1, vegModeSelectionPopupViewModel$setArguments$2$2, vegModeSelectionPopupViewModel$setArguments$2$3, new VegModeSelectionPopupViewModel$setArguments$2$5(0, this, u.class, "handleVegModePreferenceChanged", "handleVegModePreferenceChanged()V", 0));
            uVar = this;
        } else {
            String title2 = vegModePopupInfo.getTitle();
            String subtitle = vegModePopupInfo.getSubtitle();
            String strB2 = in.swiggy.android.commons.utils.contextservice.c.b(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_100dp), kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_100dp), 224, cVar, null, vegModePopupInfo.getImage(), false, true);
            uVar = this;
            VegModeSelectionPopupViewModel$setArguments$2$6 vegModeSelectionPopupViewModel$setArguments$2$6 = new VegModeSelectionPopupViewModel$setArguments$2$6(0, uVar, u.class, "handleCtaClick", "handleCtaClick()V", 0);
            VegModeSelectionPopupViewModel$setArguments$2$7 vegModeSelectionPopupViewModel$setArguments$2$7 = new VegModeSelectionPopupViewModel$setArguments$2$7(0, uVar, u.class, "dismiss", "dismiss()V", 0);
            VegModeSelectionPopupViewModel$setArguments$2$8 vegModeSelectionPopupViewModel$setArguments$2$8 = new VegModeSelectionPopupViewModel$setArguments$2$8(1, uVar, u.class, "optionSelected", "optionSelected(Lin/swiggy/android/feature/vegmode/VegModeOption;)V", 0);
            List options5 = vegModePopupInfo.getOptions();
            ArrayList arrayList3 = new ArrayList(b0.q(options5, 10));
            int i5 = 0;
            for (Object obj2 : options5) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    a0.p();
                    throw null;
                }
                Options options6 = (Options) obj2;
                arrayList3.add(new j(options6.getText(), options6.getActionDeeplink(), uVar.q ? options6.getDarkThemeTransitionAssetId() : options6.getTransitionAssetId(), false));
                i5 = i6;
            }
            kVar = new k(title2, subtitle, strB2, arrayList3, vegModeSelectionPopupViewModel$setArguments$2$7, vegModeSelectionPopupViewModel$setArguments$2$8, vegModeSelectionPopupViewModel$setArguments$2$6);
        }
        Object obj3 = kVar;
        boolean z = obj3 instanceof l;
        l lVar = z ? (l) obj3 : null;
        if (lVar == null || (str = lVar.f50595a) == null) {
            k kVar3 = obj3 instanceof k ? (k) obj3 : null;
            str = kVar3 != null ? kVar3.f50589a : "-";
        }
        String str5 = str;
        q0 q0Var3 = uVar.f50623g;
        String str6 = com.facebook.appevents.f.b ? "irctc_food_screen" : "food-page";
        l lVar2 = z ? (l) obj3 : null;
        if (lVar2 != null) {
            iterable = lVar2.f50596c;
        } else {
            k kVar4 = obj3 instanceof k ? (k) obj3 : null;
            iterable = kVar4 != null ? kVar4.f50591d : EmptyList.f87280a;
        }
        GsonBuilder gsonBuilder = new GsonBuilder();
        in.swiggy.android.commons.shared.a aVar = new in.swiggy.android.commons.shared.a();
        Class cls = Boolean.TYPE;
        gsonBuilder.registerTypeAdapter(cls, aVar);
        gsonBuilder.registerTypeAdapter(cls, aVar);
        gsonBuilder.serializeNulls().setLenient();
        Gson gsonCreate = gsonBuilder.create();
        Iterable iterable2 = iterable;
        ArrayList arrayList4 = new ArrayList(b0.q(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList4.add(((j) it.next()).f50586a);
        }
        ArrayList arrayList5 = new ArrayList(b0.q(iterable2, 10));
        for (Object obj4 : iterable2) {
            int i7 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            arrayList5.add(Integer.valueOf(i2));
            i2 = i7;
        }
        Iterator it2 = iterable2.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((j) next).f50587c);
        j jVar = (j) next;
        String str7 = (jVar == null || (str2 = jVar.f50586a) == null) ? "" : str2;
        Object value = uVar.f50624h.f87960a.getValue();
        l lVar3 = value instanceof l ? (l) value : null;
        String text2 = (lVar3 == null || (vegModeUserPrefOption2 = lVar3.f50597d) == null) ? null : vegModeUserPrefOption2.getText();
        if (text2 == null || text2.length() == 0) {
            boolValueOf = null;
        } else {
            l lVar4 = z ? (l) obj3 : null;
            if (lVar4 == null || (vegModeUserPrefOption = lVar4.f50597d) == null || (isChecked = vegModeUserPrefOption.getIsChecked()) == null) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(isChecked.equals(Boolean.TRUE));
            }
        }
        p pVar = new p(arrayList4, arrayList5, str7, boolValueOf, uVar.p.name());
        String json = gsonCreate == null ? gsonCreate.toJson(pVar) : GsonInstrumentation.toJson(gsonCreate, pVar);
        json.getClass();
        in.swiggy.android.analytics.interfaces.a aVar2 = uVar.f50619c;
        aVar2.a(aVar2.f(9999, str6, "impression-popup-card", str5, json));
        q0Var3.l(null, obj3);
    }

    public final boolean P3(String str) {
        str.getClass();
        return in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.k((File) this.f50628l.getF87262a(), str);
    }

    public final void Q3() {
        List list;
        Boolean boolValueOf;
        VegModeUserPrefOption vegModeUserPrefOption;
        VegModeUserPrefOption vegModeUserPrefOption2;
        String str = com.facebook.appevents.f.b ? "irctc_food_screen" : "food-page";
        String str2 = this.o;
        e0 e0Var = this.f50624h;
        p0 p0Var = e0Var.f87960a;
        p0 p0Var2 = e0Var.f87960a;
        Object value = p0Var.getValue();
        l lVar = value instanceof l ? (l) value : null;
        if (lVar != null) {
            list = lVar.f50596c;
        } else {
            Object value2 = p0Var2.getValue();
            k kVar = value2 instanceof k ? (k) value2 : null;
            list = kVar != null ? kVar.f50591d : EmptyList.f87280a;
        }
        int size = list.size();
        String json = null;
        for (int i2 = 0; i2 < size; i2++) {
            if (((j) list.get(i2)).f50587c) {
                GsonBuilder gsonBuilder = new GsonBuilder();
                in.swiggy.android.commons.shared.a aVar = new in.swiggy.android.commons.shared.a();
                Class cls = Boolean.TYPE;
                gsonBuilder.registerTypeAdapter(cls, aVar);
                gsonBuilder.registerTypeAdapter(cls, aVar);
                gsonBuilder.serializeNulls().setLenient();
                Gson gsonCreate = gsonBuilder.create();
                Integer numValueOf = Integer.valueOf(i2);
                String str3 = ((j) list.get(i2)).f50586a;
                Object value3 = p0Var2.getValue();
                l lVar2 = value3 instanceof l ? (l) value3 : null;
                String text = (lVar2 == null || (vegModeUserPrefOption2 = lVar2.f50597d) == null) ? null : vegModeUserPrefOption2.getText();
                if (text == null || text.length() == 0) {
                    boolValueOf = null;
                } else {
                    Object value4 = p0Var2.getValue();
                    l lVar3 = value4 instanceof l ? (l) value4 : null;
                    boolValueOf = Boolean.valueOf(Intrinsics.e((lVar3 == null || (vegModeUserPrefOption = lVar3.f50597d) == null) ? null : vegModeUserPrefOption.getIsChecked(), Boolean.TRUE));
                }
                o oVar = new o(numValueOf, str3, this.p.name(), boolValueOf);
                json = gsonCreate == null ? gsonCreate.toJson(oVar) : GsonInstrumentation.toJson(gsonCreate, oVar);
            }
        }
        if (json == null) {
            json = "";
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f50619c;
        aVar2.d(aVar2.f(9999, str, "click-pop-up-card", str2, json));
    }

    public final void R3() {
        String str = com.facebook.appevents.f.b ? "irctc_food_screen" : "food-page";
        String str2 = this.o;
        String string = JSONObjectInstrumentation.toString(new JSONObject(kotlin.collections.p0.g(new Pair("option_selected", "close"), new Pair("veg_mode_type", this.p.name()))));
        in.swiggy.android.analytics.interfaces.a aVar = this.f50619c;
        aVar.d(aVar.f(9999, str, "click-pop-up-card", str2, string));
    }
}
