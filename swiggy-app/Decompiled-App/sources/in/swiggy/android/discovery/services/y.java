package in.swiggy.android.discovery.services;

import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.view.ViewStub;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.impl.i0;
import androidx.collection.d1;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.swiggy.gandalf.widgets.v2.Layout;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp.databinding.h2;
import in.swiggy.android.commonapp.databinding.n5;
import in.swiggy.android.commonapp.databinding.s1;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.discovery.usecases.b1;
import in.swiggy.android.discovery.usecases.h1;
import in.swiggy.android.discovery.usecases.i1;
import in.swiggy.android.discovery.views.EdgeFadedRevealLayout;
import in.swiggy.android.dls.utils.AsyncViewStub;
import in.swiggy.android.feature.collection.CollectionFragment;
import in.swiggy.android.feature.collection.k0;
import in.swiggy.android.food.fragment.FoodDiscoveryFragment;
import in.swiggy.android.mndutils.enums.L1BottomBarState;
import in.swiggy.android.reels.fragment.ReelsFragment;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.matchhours.ui.MatchHourFloatyView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes6.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DiscoveryWrapperFragment f42432a;
    public final in.swiggy.android.utils.s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f42433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.deeplink.interfaces.b f42434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.deeplink.interfaces.a f42435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFeatureFlags f42436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f42437g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.commonapp_kit.databinding.b f42438h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f42439i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f42440j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.composer.common.m f42441k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public i1 f42442l;

    public y(DiscoveryWrapperFragment discoveryWrapperFragment, in.swiggy.android.utils.s sVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.deeplink.interfaces.b bVar, in.swiggy.android.deeplink.interfaces.a aVar2, IFeatureFlags iFeatureFlags) {
        discoveryWrapperFragment.getClass();
        sVar.getClass();
        aVar.getClass();
        bVar.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        this.f42432a = discoveryWrapperFragment;
        this.b = sVar;
        this.f42433c = aVar;
        this.f42434d = bVar;
        this.f42435e = aVar2;
        this.f42436f = iFeatureFlags;
        final int i2 = 0;
        this.f42437g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.services.w
            public final /* synthetic */ y b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                y yVar = this.b;
                switch (i3) {
                    case 0:
                        return ((in.swiggy.android.discovery.pageviewmodels.m) yVar.f42432a.u1()).V3();
                    default:
                        return com.airbnb.lottie.compose.a.h(yVar.f42436f, "android_disable_tab_change_fix", false);
                }
            }
        });
        final int i3 = 1;
        this.f42439i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.services.w
            public final /* synthetic */ y b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                y yVar = this.b;
                switch (i4) {
                    case 0:
                        return ((in.swiggy.android.discovery.pageviewmodels.m) yVar.f42432a.u1()).V3();
                    default:
                        return com.airbnb.lottie.compose.a.h(yVar.f42436f, "android_disable_tab_change_fix", false);
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007e  */
    /* JADX WARN: Code duplicated, block: B:35:0x00eb  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void A(boolean z) {
        h1 h1Var;
        DiscoveryWrapperFragment discoveryWrapperFragment = this.f42432a;
        dagger.a aVar = ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).f42256f;
        if (aVar == null || (h1Var = (h1) aVar.get()) == null) {
            return;
        }
        in.swiggy.android.tejas.feature.launch.model.consumable.a aVar2 = ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).X3().A;
        Boolean bool = (Boolean) h1Var.I.getValue();
        int i2 = 1;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        in.swiggy.android.repositories.interfaces.a aVar3 = ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).p;
        if (aVar3 == null) {
            Intrinsics.l(LogSubCategory.Action.USER);
            throw null;
        }
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) aVar3).T();
        in.swiggy.android.tejas.feature.launch.model.consumable.a aVar4 = ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).X3().A;
        boolean zC = aVar4 != null ? k.a.C(aVar4) : false;
        if (!zBooleanValue) {
            j();
        } else if (((s1) discoveryWrapperFragment.t1()).F.m()) {
            View view = (View) ((s1) discoveryWrapperFragment.t1()).F.f6553c;
            view.getClass();
            if (view.getVisibility() == 0) {
                j();
            } else if (aVar2 == null && z && zT && zC) {
                if (!((s1) discoveryWrapperFragment.t1()).H.m()) {
                    ((s1) discoveryWrapperFragment.t1()).H.o(new v(this, i2));
                    ViewStub viewStub = (ViewStub) ((s1) discoveryWrapperFragment.t1()).H.f6552a;
                    if (viewStub != null) {
                        viewStub.inflate();
                    }
                }
                if (((View) ((s1) discoveryWrapperFragment.t1()).H.f6553c).getVisibility() != 0) {
                    ((View) ((s1) discoveryWrapperFragment.t1()).H.f6553c).setVisibility(0);
                    ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).X3().j();
                    in.swiggy.android.overlays.imRatingCrouton.util.a.i(this.f42433c, "store-menu-instamart");
                }
            } else {
                j();
            }
        } else if (aVar2 == null) {
            j();
        } else {
            j();
        }
        v();
    }

    /* JADX WARN: Code duplicated, block: B:132:0x0204  */
    /* JADX WARN: Code duplicated, block: B:174:0x029f  */
    /* JADX WARN: Code duplicated, block: B:90:0x015a A[PHI: r23
  0x015a: PHI (r23v3 java.lang.String) = (r23v2 java.lang.String), (r23v5 java.lang.String) binds: [B:103:0x01a5, B:87:0x0154] A[DONT_GENERATE, DONT_INLINE]] */
    public final boolean B(String str) {
        DiscoveryWrapperFragment discoveryWrapperFragment;
        in.swiggy.android.feature.bottombar.l1bottombar.b bVarC1;
        String strT;
        HttpUrl httpUrl;
        dagger.a aVar;
        ArrayList arrayList;
        String strSubstring;
        String host;
        String str2;
        Object next;
        int i2;
        String strT2;
        String strSubstring2;
        Object next2;
        CTA cta;
        String link;
        Object obj;
        String str3;
        Object next3;
        CTA cta2;
        List<String> listPathSegments;
        Object next4;
        List<String> listPathSegments2;
        if (str != null && (bVarC1 = (discoveryWrapperFragment = this.f42432a).C1()) != null) {
            in.swiggy.android.discovery.fragment.r rVar = bVarC1.f47785e;
            in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = bVarC1.f47784d;
            dagger.a aVar2 = bVarC1.f47783c;
            ArrayList arrayList2 = bVarC1.f47788h;
            String str4 = bVarC1.f47787g;
            if (str4 != null) {
                if (kotlin.text.x.x(str, "swiggy://", false)) {
                    strT = kotlin.text.x.t(str, "swiggy://", "https://www.swiggy.com/", false);
                } else if (kotlin.text.x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                    strT = kotlin.text.x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                } else if (kotlin.text.x.x(str, "toing://", false)) {
                    strT = kotlin.text.x.t(str, "toing://", "https://www.swiggy.com/", false);
                } else {
                    strT = kotlin.text.x.x(str, "instamart://", false) ? kotlin.text.x.t(str, "instamart://", "https://www.swiggy.com/", false) : str;
                }
                HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
                String link2 = "";
                if (kotlin.text.x.x(str, "swiggy://", false) || kotlin.text.x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(str, "instamart://", false) || kotlin.text.x.x(str, "swiggydiners://", false) || kotlin.text.x.x(str, "toing://", false)) {
                    try {
                        int length = str.length();
                        httpUrl = httpUrlV;
                        aVar = aVar2;
                        arrayList = arrayList2;
                        try {
                            int iQ = StringsKt.Q(str, ':', 0, 6);
                            int i3 = iQ + 2;
                            if (length > i3 && str.charAt(iQ + 1) == '/' && str.charAt(i3) == '/') {
                                int i4 = iQ + 3;
                                int i5 = i4;
                                while (i5 < length) {
                                    char cCharAt = str.charAt(i5);
                                    int i6 = length;
                                    if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                        break;
                                    }
                                    i5++;
                                    length = i6;
                                }
                                strSubstring = str.substring(i4, i5);
                            } else {
                                strSubstring = "";
                            }
                            host = strSubstring;
                        } catch (Exception unused) {
                            host = "";
                        }
                    } catch (Exception unused2) {
                        httpUrl = httpUrlV;
                        aVar = aVar2;
                        arrayList = arrayList2;
                    }
                } else if (httpUrlV == null || (host = httpUrlV.getHost()) == null) {
                    httpUrl = httpUrlV;
                    aVar = aVar2;
                    arrayList = arrayList2;
                    host = "";
                } else {
                    httpUrl = httpUrlV;
                    aVar = aVar2;
                    arrayList = arrayList2;
                }
                if (httpUrl != null) {
                    httpUrl.query();
                }
                String str5 = RemoteSettings.FORWARD_SLASH_STRING;
                if (httpUrl == null || (listPathSegments2 = httpUrl.pathSegments()) == null) {
                    kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                } else {
                    new ArrayList(listPathSegments2);
                }
                if (httpUrl != null) {
                    httpUrl.encodedPath();
                }
                if (host.equals("restaurantList")) {
                    Iterator it = CollectionsKt.L0(arrayList).iterator();
                    while (true) {
                        d1 d1Var = (d1) it;
                        str2 = str5;
                        if (!((Iterator) d1Var.f2116c).hasNext()) {
                            next4 = null;
                            break;
                        }
                        next4 = d1Var.next();
                        if (com.facebook.appevents.cloudbridge.c.C(((BottomBarInfo) ((IndexedValue) next4).b).getCta().getLink())) {
                            break;
                        }
                        str5 = str2;
                    }
                    IndexedValue indexedValue = (IndexedValue) next4;
                    if (indexedValue != null) {
                        i2 = indexedValue.f87283a;
                    } else {
                        i2 = 1;
                    }
                } else {
                    str2 = RemoteSettings.FORWARD_SLASH_STRING;
                    Iterator it2 = CollectionsKt.L0(arrayList).iterator();
                    while (true) {
                        d1 d1Var2 = (d1) it2;
                        if (!((Iterator) d1Var2.f2116c).hasNext()) {
                            next = null;
                            break;
                        }
                        next = d1Var2.next();
                        String link3 = ((BottomBarInfo) ((IndexedValue) next).b).getCta().getLink();
                        if (link3 == null) {
                            link3 = "";
                        }
                        Object obj2 = aVar.get();
                        obj2.getClass();
                        Iterator it3 = it2;
                        if (in.swiggy.android.widget.grid.meals.view.di.a.r(str, link3, (IFeatureFlags) obj2, bVar, rVar)) {
                            break;
                        }
                        it2 = it3;
                    }
                    IndexedValue indexedValue2 = (IndexedValue) next;
                    if (indexedValue2 != null) {
                        i2 = indexedValue2.f87283a;
                    } else {
                        i2 = 1;
                    }
                }
                if (kotlin.text.x.x(str, "swiggy://", false)) {
                    strT2 = kotlin.text.x.t(str, "swiggy://", "https://www.swiggy.com/", false);
                } else if (kotlin.text.x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                    strT2 = kotlin.text.x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                } else if (kotlin.text.x.x(str, "toing://", false)) {
                    strT2 = kotlin.text.x.t(str, "toing://", "https://www.swiggy.com/", false);
                } else {
                    strT2 = kotlin.text.x.x(str, "instamart://", false) ? kotlin.text.x.t(str, "instamart://", "https://www.swiggy.com/", false) : str;
                }
                HttpUrl httpUrlV2 = com.airbnb.lottie.compose.a.v(strT2, HttpUrl.INSTANCE);
                if (kotlin.text.x.x(str, "swiggy://", false) || kotlin.text.x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(str, "instamart://", false) || kotlin.text.x.x(str, "swiggydiners://", false) || kotlin.text.x.x(str, "toing://", false)) {
                    try {
                        int length2 = str.length();
                        int iQ2 = StringsKt.Q(str, ':', 0, 6);
                        int i7 = iQ2 + 2;
                        if (length2 > i7 && str.charAt(iQ2 + 1) == '/' && str.charAt(i7) == '/') {
                            int i8 = iQ2 + 3;
                            int i9 = i8;
                            while (i9 < length2) {
                                char cCharAt2 = str.charAt(i9);
                                if (cCharAt2 == '#' || cCharAt2 == '/' || cCharAt2 == '?' || cCharAt2 == '\\') {
                                    break;
                                }
                                i9++;
                            }
                            strSubstring2 = str.substring(i8, i9);
                        } else {
                            strSubstring2 = "";
                        }
                    } catch (Exception unused3) {
                    }
                } else if (httpUrlV2 == null || (strSubstring2 = httpUrlV2.getHost()) == null) {
                    strSubstring2 = "";
                }
                if (httpUrlV2 != null) {
                    httpUrlV2.query();
                }
                if (httpUrlV2 == null || (listPathSegments = httpUrlV2.pathSegments()) == null) {
                    kotlin.collections.a0.l(str2);
                } else {
                    new ArrayList(listPathSegments);
                }
                if (httpUrlV2 != null) {
                    httpUrlV2.encodedPath();
                }
                if (strSubstring2.equals("restaurantList")) {
                    Iterator it4 = arrayList.iterator();
                    do {
                        if (!it4.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it4.next();
                    } while (!com.facebook.appevents.cloudbridge.c.C(((BottomBarInfo) next3).getCta().getLink()));
                    BottomBarInfo bottomBarInfo = (BottomBarInfo) next3;
                    if (bottomBarInfo == null || (cta2 = bottomBarInfo.getCta()) == null) {
                        str3 = null;
                    } else {
                        link2 = cta2.getLink();
                        str3 = link2;
                    }
                } else {
                    if (strSubstring2.equals("discovery")) {
                        Iterator it5 = arrayList.iterator();
                        do {
                            if (!it5.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it5.next();
                            link = ((BottomBarInfo) next2).getCta().getLink();
                            if (link == null) {
                                link = "";
                            }
                            obj = aVar.get();
                            obj.getClass();
                        } while (!in.swiggy.android.widget.grid.meals.view.di.a.r(link, str, (IFeatureFlags) obj, bVar, rVar));
                        BottomBarInfo bottomBarInfo2 = (BottomBarInfo) next2;
                        if (bottomBarInfo2 == null || (cta = bottomBarInfo2.getCta()) == null) {
                            str3 = null;
                        } else {
                            link2 = cta.getLink();
                        }
                    }
                    str3 = link2;
                }
                in.swiggy.android.mndutils.interfaces.x xVarD = d();
                L1BottomBarState l1BottomBarStateD = xVarD != null ? xVarD.D(b()) : null;
                in.swiggy.android.feature.bottombar.l1bottombar.a aVarE1 = discoveryWrapperFragment.E1();
                if (l1BottomBarStateD != L1BottomBarState.Activated) {
                    return true;
                }
                boolean z = i2 == bVarC1.d(str4) || str3 == null || StringsKt.T(str3);
                if (!z) {
                    str3.getClass();
                    ((in.swiggy.android.feature.bottombar.l1bottombar.e) aVarE1).g(str3, null);
                }
                return z;
            }
        }
        return true;
    }

    public final void a() {
        String name;
        ArrayList arrayList;
        DiscoveryWrapperFragment discoveryWrapperFragment = this.f42432a;
        try {
            if (discoveryWrapperFragment.getView() == null) {
                return;
            }
            in.swiggy.android.feature.bottombar.l1bottombar.b bVarC1 = discoveryWrapperFragment.C1();
            if ((bVarC1 == null || (arrayList = bVarC1.f47788h) == null || arrayList.size() != 0) && discoveryWrapperFragment.C1() != null) {
                ArrayList arrayListF = in.swiggy.android.feature.bottombar.l1bottombar.b.f(discoveryWrapperFragment);
                if (arrayListF.isEmpty()) {
                    return;
                }
                q1 q1VarBeginTransaction = discoveryWrapperFragment.getChildFragmentManager().beginTransaction();
                q1VarBeginTransaction.getClass();
                Iterator it = arrayListF.iterator();
                while (it.hasNext()) {
                    q1VarBeginTransaction.i((Fragment) it.next());
                }
                ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
            }
        } catch (Exception e2) {
            if (y.class.isAnonymousClass()) {
                name = y.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = y.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.l(name, new Throwable(e2.getMessage()));
        }
    }

    public final BusinessLine b() {
        return (BusinessLine) this.f42437g.getF87262a();
    }

    public final Fragment c() {
        in.swiggy.android.feature.bottombar.l1bottombar.b bVarC1;
        String str;
        DiscoveryWrapperFragment discoveryWrapperFragment = this.f42432a;
        if (discoveryWrapperFragment.getView() == null || !discoveryWrapperFragment.isAdded() || (bVarC1 = discoveryWrapperFragment.C1()) == null || (str = bVarC1.f47787g) == null) {
            return null;
        }
        return discoveryWrapperFragment.getChildFragmentManager().findFragmentByTag(bVarC1.e(str));
    }

    public final in.swiggy.android.mndutils.interfaces.x d() {
        DiscoveryWrapperFragment discoveryWrapperFragment = this.f42432a;
        Bundle arguments = discoveryWrapperFragment.getArguments();
        return arguments != null ? arguments.getBoolean("activity_controlled_bottom_bar") : false ? discoveryWrapperFragment.C0 : discoveryWrapperFragment;
    }

    public final L1BottomBarState e() {
        L1BottomBarState l1BottomBarStateD;
        in.swiggy.android.mndutils.interfaces.x xVarD = d();
        return (xVarD == null || (l1BottomBarStateD = xVarD.D(b())) == null) ? L1BottomBarState.Deactivated : l1BottomBarStateD;
    }

    public final void f() {
        in.swiggy.android.mvvm.home.services.j jVar;
        in.swiggy.android.mndutils.interfaces.t tVar = this.f42432a.C0;
        if (tVar == null || (jVar = ((in.swiggy.android.mvvm.home.services.o) tVar).b) == null) {
            return;
        }
        jVar.g();
    }

    public final boolean g() {
        return this.f42442l != null;
    }

    public final void h() {
        n5 n5Var;
        EdgeFadedRevealLayout edgeFadedRevealLayout;
        in.swiggy.android.mndutils.interfaces.t tVar = this.f42432a.C0;
        if (tVar != null) {
            AppCompatActivity appCompatActivity = ((in.swiggy.android.mvvm.home.services.o) tVar).f57674a;
            HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
            if (homeActivity == null || (n5Var = ((in.swiggy.android.mvvm.home.services.j) homeActivity.t1().get()).o) == null || (edgeFadedRevealLayout = n5Var.w) == null) {
                return;
            }
            edgeFadedRevealLayout.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean i() {
        in.swiggy.android.instamart.databinding.b bVar;
        in.swiggy.android.instamart.imapplauncher.d dVar;
        MutableLiveData mutableLiveData;
        in.swiggy.android.instamart.imapplauncher.a aVar;
        MutableLiveData mutableLiveData2;
        androidx.databinding.z zVar = (androidx.databinding.z) ((s1) this.f42432a.t1()).E.b;
        if (zVar == null || !(zVar instanceof in.swiggy.android.instamart.databinding.b) || (dVar = (bVar = (in.swiggy.android.instamart.databinding.b) zVar).E) == null || (mutableLiveData = dVar.f53962f) == null || (aVar = (in.swiggy.android.instamart.imapplauncher.a) mutableLiveData.getValue()) == null || !aVar.f53949a) {
            return false;
        }
        in.swiggy.android.instamart.imapplauncher.d dVar2 = bVar.E;
        if (dVar2 != null && (mutableLiveData2 = dVar2.f53962f) != null) {
            in.swiggy.android.instamart.imapplauncher.a aVar2 = new in.swiggy.android.instamart.imapplauncher.a(false, "backpress");
            if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                mutableLiveData2.setValue(aVar2);
                return true;
            }
            mutableLiveData2.postValue(aVar2);
        }
        return true;
    }

    public final void j() {
        DiscoveryWrapperFragment discoveryWrapperFragment = this.f42432a;
        if (((s1) discoveryWrapperFragment.t1()).H.m()) {
            ((View) ((s1) discoveryWrapperFragment.t1()).H.f6553c).setVisibility(8);
        }
        v();
    }

    public final void k(i1 i1Var) {
        if (this.f42440j) {
            return;
        }
        DiscoveryWrapperFragment discoveryWrapperFragment = this.f42432a;
        if (discoveryWrapperFragment.getView() == null) {
            return;
        }
        ((s1) discoveryWrapperFragment.t1()).A.o(new u(this, i1Var, 1));
        ViewStub viewStub = (ViewStub) ((s1) discoveryWrapperFragment.t1()).A.f6552a;
        if (viewStub != null) {
            viewStub.inflate();
        }
        this.f42440j = true;
    }

    public final void l() {
        final in.swiggy.android.discovery.gifting.f fVar;
        DiscoveryWrapperFragment discoveryWrapperFragment = this.f42432a;
        dagger.a aVar = ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).f42257g;
        if (aVar == null || (fVar = (in.swiggy.android.discovery.gifting.f) aVar.get()) == null) {
            return;
        }
        final int i2 = 0;
        ((s1) discoveryWrapperFragment.t1()).B.o(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.android.discovery.services.p
            public final /* synthetic */ y b;

            {
                this.b = this;
            }

            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                int i3 = i2;
                in.swiggy.android.discovery.gifting.f fVar2 = fVar;
                y yVar = this.b;
                switch (i3) {
                    case 0:
                        DiscoveryWrapperFragment discoveryWrapperFragment2 = yVar.f42432a;
                        androidx.databinding.z zVar = (androidx.databinding.z) ((s1) discoveryWrapperFragment2.t1()).B.b;
                        if (zVar instanceof h2) {
                            h2 h2Var = (h2) zVar;
                            h2Var.J(discoveryWrapperFragment2);
                            h2Var.N(225, fVar2.a());
                        }
                        break;
                    default:
                        DiscoveryWrapperFragment discoveryWrapperFragment3 = yVar.f42432a;
                        androidx.databinding.z zVar2 = (androidx.databinding.z) ((s1) discoveryWrapperFragment3.t1()).F.b;
                        if (zVar2 instanceof in.swiggy.android.overlays.databinding.b) {
                            in.swiggy.android.overlays.databinding.b bVar = (in.swiggy.android.overlays.databinding.b) zVar2;
                            bVar.N(36, fVar2.c().b());
                            bVar.J(discoveryWrapperFragment3);
                        }
                        break;
                }
            }
        });
        ViewStub viewStub = (ViewStub) ((s1) discoveryWrapperFragment.t1()).B.f6552a;
        if (viewStub != null) {
            viewStub.setVisibility(0);
        }
        final int i3 = 1;
        ((s1) discoveryWrapperFragment.t1()).F.o(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.android.discovery.services.p
            public final /* synthetic */ y b;

            {
                this.b = this;
            }

            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub2, View view) {
                int i4 = i3;
                in.swiggy.android.discovery.gifting.f fVar2 = fVar;
                y yVar = this.b;
                switch (i4) {
                    case 0:
                        DiscoveryWrapperFragment discoveryWrapperFragment2 = yVar.f42432a;
                        androidx.databinding.z zVar = (androidx.databinding.z) ((s1) discoveryWrapperFragment2.t1()).B.b;
                        if (zVar instanceof h2) {
                            h2 h2Var = (h2) zVar;
                            h2Var.J(discoveryWrapperFragment2);
                            h2Var.N(225, fVar2.a());
                        }
                        break;
                    default:
                        DiscoveryWrapperFragment discoveryWrapperFragment3 = yVar.f42432a;
                        androidx.databinding.z zVar2 = (androidx.databinding.z) ((s1) discoveryWrapperFragment3.t1()).F.b;
                        if (zVar2 instanceof in.swiggy.android.overlays.databinding.b) {
                            in.swiggy.android.overlays.databinding.b bVar = (in.swiggy.android.overlays.databinding.b) zVar2;
                            bVar.N(36, fVar2.c().b());
                            bVar.J(discoveryWrapperFragment3);
                        }
                        break;
                }
            }
        });
        new in.swiggy.android.overlays.b(fVar.c().f61478j, LifecycleOwnerKt.getLifecycleScope(discoveryWrapperFragment), new s(this, i2));
        in.swiggy.android.discovery.gifting.f.g(fVar);
    }

    public final void m() {
        h1 h1Var;
        DiscoveryWrapperFragment discoveryWrapperFragment = this.f42432a;
        dagger.a aVar = ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).f42256f;
        if (aVar == null || (h1Var = (h1) aVar.get()) == null) {
            return;
        }
        h1Var.I.observe(discoveryWrapperFragment.getViewLifecycleOwner(), new in.swiggy.android.activities.l(11, new s(this, 2)));
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(discoveryWrapperFragment), null, null, new DiscoveryWrapperBindingService$initImRatingCrouton$2(h1Var, this, null), 3);
    }

    public final void n() {
        DiscoveryWrapperFragment discoveryWrapperFragment = this.f42432a;
        try {
            ((s1) discoveryWrapperFragment.t1()).C.o(new v(this, 0));
            ViewStub viewStub = (ViewStub) ((s1) discoveryWrapperFragment.t1()).C.f6552a;
            if (viewStub != null) {
                viewStub.inflate();
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.g(e2.getMessage());
        }
    }

    public final void o() {
        h1 h1Var;
        Object failure;
        View view;
        in.swiggy.android.commonapp_kit.databinding.b bVar;
        View view2;
        DiscoveryWrapperFragment discoveryWrapperFragment = this.f42432a;
        dagger.a aVar = ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).f42256f;
        if (aVar == null || (h1Var = (h1) aVar.get()) == null) {
            return;
        }
        in.swiggy.android.feature.bottombar.l1bottombar.b bVarC1 = discoveryWrapperFragment.C1();
        String str = bVarC1 != null ? bVarC1.f47787g : null;
        if (str == null) {
            str = "";
        }
        try {
            kotlin.k kVar = Result.b;
            failure = Boolean.valueOf(Intrinsics.e(Uri.parse(str).getQueryParameter("viewType"), "ITEM_PASS"));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = Boolean.FALSE;
        if (failure instanceof Result.Failure) {
            failure = obj;
        }
        int i2 = 0;
        if (((Boolean) failure).booleanValue()) {
            in.swiggy.android.commonapp_kit.databinding.b bVar2 = this.f42438h;
            if (bVar2 != null && (view = bVar2.f10142e) != null && view.getVisibility() == 0 && (bVar = this.f42438h) != null && (view2 = bVar.f10142e) != null) {
                view2.setVisibility(8);
            }
            h1Var.k(false);
            return;
        }
        AsyncViewStub asyncViewStub = ((s1) discoveryWrapperFragment.t1()).D;
        asyncViewStub.getClass();
        asyncViewStub.a(new i0(9, this, asyncViewStub.getLayoutParams(), h1Var));
        String queryParameter = Uri.parse(str).getQueryParameter("subPage");
        String str2 = queryParameter != null ? queryParameter : "";
        if (!((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).g4() || in.swiggy.android.dish.dishviewmodels.s.Q(str2)) {
            return;
        }
        ((s1) discoveryWrapperFragment.t1()).F.o(new u(this, h1Var, i2));
        new in.swiggy.android.overlays.b(h1Var.d().f61478j, LifecycleOwnerKt.getLifecycleScope(discoveryWrapperFragment), new s(this, i2));
        h1Var.k(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p(boolean z, boolean z2) {
        in.swiggy.android.instamart.databinding.b bVar;
        in.swiggy.android.instamart.imapplauncher.d dVar;
        MutableLiveData mutableLiveData;
        in.swiggy.android.instamart.imapplauncher.a aVar;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveData3;
        MutableLiveData mutableLiveData4;
        DiscoveryWrapperFragment discoveryWrapperFragment = this.f42432a;
        ((s1) discoveryWrapperFragment.t1()).E.o(new u((b1) ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).f42254d.b, this));
        if (z) {
            in.swiggy.android.utils.s sVar = this.b;
            if (com.facebook.appevents.j.C(Boolean.valueOf(sVar.k()))) {
                return;
            }
            androidx.compose.runtime.internal.b bVar2 = ((s1) discoveryWrapperFragment.t1()).E;
            bVar2.getClass();
            if (com.facebook.appevents.j.C(Boolean.valueOf(bVar2.m()))) {
                ViewStub viewStub = (ViewStub) ((s1) discoveryWrapperFragment.t1()).E.f6552a;
                if (viewStub != null) {
                    viewStub.inflate();
                }
                androidx.databinding.z zVar = (androidx.databinding.z) ((s1) discoveryWrapperFragment.t1()).E.b;
                if (zVar instanceof in.swiggy.android.instamart.databinding.b) {
                    in.swiggy.android.instamart.imapplauncher.d dVar2 = ((in.swiggy.android.instamart.databinding.b) zVar).E;
                    if (dVar2 != null && (mutableLiveData4 = dVar2.f53962f) != null) {
                        in.swiggy.android.instamart.imapplauncher.a aVar2 = new in.swiggy.android.instamart.imapplauncher.a(true, "launchHalfCard");
                        if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                            mutableLiveData4.setValue(aVar2);
                        } else {
                            mutableLiveData4.postValue(aVar2);
                        }
                    }
                    SharedPreferences sharedPreferences = sVar.f68088a;
                    com.facebook.appevents.internal.e.P(sharedPreferences, "im_app_launcher_half_card_local_frequency_v2", Integer.valueOf(sharedPreferences.getInt("im_app_launcher_half_card_local_frequency_v2", 0) + 1));
                    return;
                }
                return;
            }
            return;
        }
        androidx.databinding.z zVar2 = (androidx.databinding.z) ((s1) discoveryWrapperFragment.t1()).E.b;
        if (!(zVar2 instanceof in.swiggy.android.instamart.databinding.b) || (dVar = (bVar = (in.swiggy.android.instamart.databinding.b) zVar2).E) == null || (mutableLiveData = dVar.f53962f) == null || (aVar = (in.swiggy.android.instamart.imapplauncher.a) mutableLiveData.getValue()) == null || !aVar.f53949a) {
            return;
        }
        in.swiggy.android.instamart.imapplauncher.d dVar3 = bVar.E;
        if (z2) {
            if (dVar3 == null || (mutableLiveData3 = dVar3.f53962f) == null) {
                return;
            }
            in.swiggy.android.instamart.imapplauncher.a aVar3 = new in.swiggy.android.instamart.imapplauncher.a(false, "back_press_from_clear_cart_popup");
            if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                mutableLiveData3.setValue(aVar3);
                return;
            } else {
                mutableLiveData3.postValue(aVar3);
                return;
            }
        }
        if (dVar3 == null || (mutableLiveData2 = dVar3.f53962f) == null) {
            return;
        }
        in.swiggy.android.instamart.imapplauncher.a aVar4 = new in.swiggy.android.instamart.imapplauncher.a(false, "other_bottombar_tab");
        if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
            mutableLiveData2.setValue(aVar4);
        } else {
            mutableLiveData2.postValue(aVar4);
        }
    }

    public final void q(boolean z) {
        LifecycleOwner lifecycleOwnerC = this.f42432a.H1().c();
        if (lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.d) {
            ((FoodDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.d) lifecycleOwnerC)).K1(z);
        } else if (lifecycleOwnerC instanceof CollectionFragment) {
            ((k0) ((CollectionFragment) lifecycleOwnerC).u1()).K1(z);
        }
    }

    public final void r() {
        in.swiggy.android.commonapp_kit.databinding.b bVar = this.f42438h;
        if (bVar != null) {
            bVar.J(null);
        }
        this.f42438h = null;
    }

    public final void s() {
        DiscoveryWrapperFragment discoveryWrapperFragment = this.f42432a;
        String strB4 = ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).b4();
        in.swiggy.android.feature.bottombar.l1bottombar.b bVarC1 = discoveryWrapperFragment.C1();
        if (bVarC1 != null && bVarC1.f47788h.size() >= 2) {
            ((in.swiggy.android.feature.bottombar.l1bottombar.e) discoveryWrapperFragment.E1()).g(strB4, null);
            a();
        }
    }

    public final void t(int i2) {
        in.swiggy.android.mndutils.interfaces.x xVarD;
        if (i2 == -1 || (xVarD = d()) == null) {
            return;
        }
        xVarD.O0(i2, b(), false);
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0208  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void u(String str, ArrayList arrayList) {
        Fragment fragment;
        boolean z;
        BottomBarInfo bottomBarInfo;
        CTA cta;
        in.swiggy.android.feature.bottombar.l1bottombar.b bVarC1;
        List list;
        Layout.Theme.ThemeInfo bottomBarTheme;
        dagger.a aVar;
        h1 h1Var;
        String name;
        str.getClass();
        DiscoveryWrapperFragment discoveryWrapperFragment = this.f42432a;
        if (discoveryWrapperFragment.getView() == null || !discoveryWrapperFragment.isAdded()) {
            return;
        }
        FragmentManager childFragmentManager = discoveryWrapperFragment.getChildFragmentManager();
        childFragmentManager.getClass();
        q1 q1VarBeginTransaction = childFragmentManager.beginTransaction();
        q1VarBeginTransaction.getClass();
        in.swiggy.android.feature.bottombar.l1bottombar.b bVarC2 = discoveryWrapperFragment.C1();
        if (bVarC2 == null) {
            return;
        }
        String strE = bVarC2.e(str);
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(strE);
        if (fragmentFindFragmentByTag != 0) {
            q1VarBeginTransaction.n(fragmentFindFragmentByTag);
            if (fragmentFindFragmentByTag instanceof DiscoveryFragment) {
                ((in.swiggy.android.discovery.pageviewmodels.k) ((DiscoveryFragment) fragmentFindFragmentByTag).u1()).f42242d.n = arrayList;
            } else if (fragmentFindFragmentByTag instanceof in.swiggy.android.reels.interfaces.d) {
                in.swiggy.android.reels.fragment.e eVar = (in.swiggy.android.reels.fragment.e) ((ReelsFragment) ((in.swiggy.android.reels.interfaces.d) fragmentFindFragmentByTag)).u1();
                eVar.getClass();
                try {
                    Uri uri = Uri.parse(str);
                    Bundle bundle = eVar.f57508a;
                    String string = bundle != null ? bundle.getString("business_line") : null;
                    String queryParameter = uri.getQueryParameter("source");
                    if (queryParameter != null && queryParameter.length() != 0 && Intrinsics.e(string, "BUSINESS_LINE_REGULAR")) {
                        String queryParameter2 = uri.getQueryParameter("source");
                        if (queryParameter2 == null) {
                            queryParameter2 = "";
                        }
                        in.swiggy.android.mxn.feature.reels.usecase.a aVar2 = eVar.f62461i;
                        aVar2.getClass();
                        aVar2.f59134a = queryParameter2;
                    }
                } catch (Exception e2) {
                    if (in.swiggy.android.reels.fragment.e.class.isAnonymousClass()) {
                        name = in.swiggy.android.reels.fragment.e.class.getName();
                        if (name.length() > 23) {
                            name = name.substring(name.length() - 23, name.length());
                        }
                    } else {
                        name = in.swiggy.android.reels.fragment.e.class.getSimpleName();
                        if (name.length() > 23) {
                            name = name.substring(0, 23);
                        }
                    }
                    in.swiggy.android.commons.utils.w.l(name, e2);
                }
            }
            bVarC2.f47787g = str;
            boolean z2 = fragmentFindFragmentByTag instanceof in.swiggy.android.bottombar.interfaces.c;
            in.swiggy.android.bottombar.interfaces.c cVar = z2 ? (in.swiggy.android.bottombar.interfaces.c) fragmentFindFragmentByTag : null;
            if (cVar != null) {
                cVar.v(false);
            }
            if (fragmentFindFragmentByTag.getView() != null) {
                in.swiggy.android.bottombar.interfaces.c cVar2 = z2 ? (in.swiggy.android.bottombar.interfaces.c) fragmentFindFragmentByTag : null;
                if (cVar2 != null) {
                    cVar2.A();
                }
            }
        } else {
            in.swiggy.android.mndutils.interfaces.t tVar = discoveryWrapperFragment.C0;
            Lazy lazy = in.swiggy.android.bottombar.l.f30816a;
            String strZ = StringsKt.Z(str, RemoteSettings.FORWARD_SLASH_STRING);
            Iterator it = bVarC2.b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    fragment = null;
                    break;
                }
                in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.b bVar = (in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.b) it.next();
                if (bVar.a(strZ)) {
                    bVarC2.f47787g = str;
                    fragment = (Fragment) bVar.c(strZ, tVar).invoke();
                    break;
                }
            }
            if (fragment != null) {
                Bundle arguments = fragment.getArguments();
                if (arguments == null) {
                    arguments = new Bundle();
                }
                arguments.putSerializable("parentData", arrayList);
            }
            if (fragment == null) {
                return;
            }
            q1VarBeginTransaction.g(((s1) discoveryWrapperFragment.t1()).y.getId(), fragment, strE, 1);
            bVarC2.f47787g = str;
        }
        List<Fragment> fragments = childFragmentManager.getFragments();
        fragments.getClass();
        for (Fragment fragment2 : fragments) {
            if (Intrinsics.e(fragment2.getTag(), strE)) {
                in.swiggy.android.bottombar.interfaces.c cVar3 = fragment2 instanceof in.swiggy.android.bottombar.interfaces.c ? (in.swiggy.android.bottombar.interfaces.c) fragment2 : null;
                if (cVar3 != null) {
                    cVar3.v(false);
                }
                q1VarBeginTransaction.n(fragment2);
            } else {
                boolean z3 = fragment2 instanceof in.swiggy.android.bottombar.interfaces.c;
                in.swiggy.android.bottombar.interfaces.c cVar4 = z3 ? (in.swiggy.android.bottombar.interfaces.c) fragment2 : null;
                if (cVar4 != null) {
                    cVar4.v(true);
                }
                if (fragment2.getView() != null) {
                    in.swiggy.android.bottombar.interfaces.c cVar5 = z3 ? (in.swiggy.android.bottombar.interfaces.c) fragment2 : null;
                    if (cVar5 != null) {
                        cVar5.s();
                    }
                }
                q1VarBeginTransaction.h(fragment2);
            }
        }
        ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        String str2 = bVarC2.f47787g;
        if (((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).g4() && (aVar = ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).f42256f) != null && (h1Var = (h1) aVar.get()) != null) {
            boolean zF = com.bumptech.glide.e.F(str2 == null ? "" : str2);
            if (h1Var.C != zF) {
                h1Var.C = zF;
                h1Var.k(!h1Var.B);
            }
        }
        String str3 = ((in.swiggy.android.discovery.dynamicbottombar.b) this.f42435e).b;
        if (str3 == null) {
            str3 = "";
        }
        if (!com.bumptech.glide.e.A(((in.swiggy.android.deeplinks.a) this.f42434d).e(str3))) {
            z = false;
        } else if (com.bumptech.glide.e.A(str2 == null ? "" : str2)) {
            z = true;
        } else {
            z = false;
        }
        in.swiggy.android.mndutils.interfaces.t tVar2 = discoveryWrapperFragment.C0;
        if (tVar2 != null) {
            ((in.swiggy.android.mvvm.home.services.o) tVar2).B0(z, false);
        }
        in.swiggy.android.mndutils.interfaces.t tVar3 = discoveryWrapperFragment.C0;
        if (tVar3 != null) {
            int iD = bVarC2.d(str2 != null ? str2 : "");
            in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) tVar3;
            AppCompatActivity appCompatActivity = oVar.f57674a;
            HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
            if (homeActivity != null) {
                in.swiggy.android.mvvm.home.viewmodel.w wVarV1 = homeActivity.v1();
                if (wVarV1 != null) {
                    String strH4 = wVarV1.h4();
                    boolean z4 = in.swiggy.android.nux.loginlimit.h.I(strH4) || (com.facebook.appevents.cloudbridge.c.C(strH4) && wVarV1.E5);
                    in.swiggy.android.activities.o oVar2 = wVarV1.v;
                    if (oVar2 == null || (list = (List) oVar2.invoke()) == null) {
                        list = EmptyList.f87280a;
                    }
                    BottomBarInfo bottomBarInfo2 = (BottomBarInfo) CollectionsKt.W(iD, list);
                    boolean z5 = Intrinsics.e((bottomBarInfo2 == null || (bottomBarTheme = bottomBarInfo2.getBottomBarTheme()) == null) ? null : bottomBarTheme.getTheme(), Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_DARK.INSTANCE) || z4;
                    wVarV1.p4.setValue(Boolean.valueOf(z5));
                    wVarV1.b4(z5);
                    wVarV1.r4.f(z5);
                    wVarV1.u5().l(z5);
                    wVarV1.i5().o.f(z5);
                }
                LifecycleOwner lifecycleOwnerV = oVar.v();
                in.swiggy.android.discovery.interfaces.j jVar = lifecycleOwnerV instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) lifecycleOwnerV : null;
                ArrayList arrayListB = (jVar == null || (bVarC1 = ((DiscoveryWrapperFragment) jVar).C1()) == null) ? null : bVarC1.b();
                String link = (arrayListB == null || (bottomBarInfo = (BottomBarInfo) CollectionsKt.W(iD, arrayListB)) == null || (cta = bottomBarInfo.getCta()) == null) ? null : cta.getLink();
                TypedArray typedArrayObtainStyledAttributes = new androidx.appcompat.view.d(homeActivity, (link == null || !com.bumptech.glide.e.A(link)) ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light).getTheme().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.colorBackgroundPrimary});
                typedArrayObtainStyledAttributes.getClass();
                int color = typedArrayObtainStyledAttributes.getColor(0, -1);
                typedArrayObtainStyledAttributes.recycle();
                ((in.swiggy.android.commonapp.databinding.f) homeActivity.C0()).U1.setBackgroundColor(color);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a  */
    public final void v() {
        h1 h1Var;
        boolean z;
        DiscoveryWrapperFragment discoveryWrapperFragment = this.f42432a;
        dagger.a aVar = ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).f42256f;
        if (aVar == null || (h1Var = (h1) aVar.get()) == null) {
            return;
        }
        if (((s1) discoveryWrapperFragment.t1()).H.m()) {
            View view = (View) ((s1) discoveryWrapperFragment.t1()).H.f6553c;
            view.getClass();
            if (view.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        h1Var.r = z;
        h1Var.l();
    }

    public final void w() {
        i1 i1Var = this.f42442l;
        if (i1Var == null) {
            return;
        }
        in.swiggy.android.composer.common.m mVar = this.f42441k;
        if (mVar != null) {
            i1Var.f42853i.y3(mVar);
        }
        this.f42441k = null;
        i1Var.c();
        this.f42442l = null;
        this.f42440j = false;
    }

    public final void x(String str, boolean z) {
        str.getClass();
        if (((in.swiggy.android.discovery.pageviewmodels.m) this.f42432a.u1()).f42259i) {
            in.swiggy.android.mndutils.interfaces.x xVarD = d();
            if (xVarD != null) {
                xVarD.R(str, z);
            }
            q(z);
        }
    }

    public final void y(boolean z) {
        MatchHourFloatyView matchHourFloatyViewF1;
        in.swiggy.android.discovery.pageviewmodels.k kVar;
        in.swiggy.matchhours.viewmodel.b bVarM4;
        ((s1) this.f42432a.t1()).w.setVisibility(z ? 0 : 8);
        Fragment fragmentC = c();
        DiscoveryFragment discoveryFragment = fragmentC instanceof DiscoveryFragment ? (DiscoveryFragment) fragmentC : null;
        if (discoveryFragment != null && (kVar = (in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()) != null && (bVarM4 = kVar.M4()) != null) {
            bVarM4.p(z);
        }
        Fragment fragmentC2 = c();
        DiscoveryFragment discoveryFragment2 = fragmentC2 instanceof DiscoveryFragment ? (DiscoveryFragment) fragmentC2 : null;
        if (discoveryFragment2 == null || (matchHourFloatyViewF1 = discoveryFragment2.F1()) == null) {
            return;
        }
        androidx.work.impl.utils.a.n(matchHourFloatyViewF1, z);
    }

    public final void z(boolean z) {
        LifecycleOwner lifecycleOwnerC = this.f42432a.H1().c();
        in.swiggy.android.bottombar.interfaces.d dVar = lifecycleOwnerC instanceof in.swiggy.android.bottombar.interfaces.d ? (in.swiggy.android.bottombar.interfaces.d) lifecycleOwnerC : null;
        if (dVar != null) {
            dVar.J0(z);
        }
    }
}
