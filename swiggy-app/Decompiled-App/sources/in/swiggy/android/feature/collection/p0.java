package in.swiggy.android.feature.collection;

import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commonapp.databinding.a2;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.imCart.view.LocationChangeFragment;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class p0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48146a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p0(Object obj, int i2) {
        this.f48146a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String title;
        String id;
        String link;
        String strT;
        List<String> listPathSegments;
        String host;
        BottomBarEntity bottomBarEntity;
        BottomBarInfo data;
        CTA cta;
        ViewStub viewStub;
        ViewStub viewStub2;
        int i2 = this.f48146a;
        String strSubstring = "";
        int i3 = 3;
        Integer numValueOf = null;
        viewInflate = null;
        viewInflate = null;
        View viewInflate = null;
        viewInflate = null;
        viewInflate = null;
        View viewInflate2 = null;
        numValueOf = null;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                CollectionViewPagerFragment collectionViewPagerFragment = (CollectionViewPagerFragment) obj2;
                int iIntValue = ((Integer) obj).intValue();
                int i4 = CollectionViewPagerFragment.U1;
                Tab tab = ((s0) collectionViewPagerFragment.u1()).S3().p;
                if (tab != null && (id = tab.getId()) != null) {
                    numValueOf = Integer.valueOf(com.facebook.appevents.j.S(0, id));
                }
                if (numValueOf != null && numValueOf.intValue() != iIntValue) {
                    in.swiggy.android.analytics.interfaces.a aVarC1 = collectionViewPagerFragment.C1();
                    String strJ = ((s0) collectionViewPagerFragment.u1()).j();
                    String string = JSONObjectInstrumentation.toString(new JSONObject(androidx.compose.ui.unit.a.q("page_tab", ((s0) collectionViewPagerFragment.u1()).S3().R3())));
                    Tab tab2 = ((s0) collectionViewPagerFragment.u1()).S3().p;
                    if (tab2 != null && (title = tab2.getTitle()) != null) {
                        strSubstring = title;
                    }
                    in.swiggy.android.analytics.gtm.c cVarS = aVarC1.s(strJ, "click-page-tab", "-", 9999, string, kotlin.collections.p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CURRENT_PAGE_TAB, strSubstring), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, String.valueOf(((s0) collectionViewPagerFragment.u1()).o)), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "null")));
                    if (cVarS != null) {
                        collectionViewPagerFragment.C1().d(cVarS);
                    }
                }
                return Unit.f87273a;
            case 1:
                CollectionViewPagerFragment collectionViewPagerFragment2 = (CollectionViewPagerFragment) obj2;
                in.swiggy.android.discovery.pager.a aVar = (in.swiggy.android.discovery.pager.a) obj;
                int i5 = CollectionViewPagerFragment.U1;
                aVar.getClass();
                if (aVar instanceof in.swiggy.android.discovery.pager.a) {
                    n0 n0VarS3 = ((s0) collectionViewPagerFragment2.u1()).S3();
                    int i6 = aVar.f42025a;
                    List list = n0VarS3.n;
                    if (list == null || (bottomBarEntity = (BottomBarEntity) CollectionsKt.W(i6, list)) == null || (data = bottomBarEntity.getData()) == null || (cta = data.getCta()) == null || (link = cta.getLink()) == null) {
                        link = "";
                    }
                    androidx.camera.view.c cVar = collectionViewPagerFragment2.y1;
                    if (cVar == null) {
                        Intrinsics.l("swapper");
                        throw null;
                    }
                    Bundle arguments = collectionViewPagerFragment2.getArguments();
                    in.swiggy.android.discovery.tabs.a aVar2 = collectionViewPagerFragment2.c0;
                    if (aVar2 == null) {
                        Intrinsics.l("tabsFragmentMapper");
                        throw null;
                    }
                    cVar.h(link, arguments, aVar2.a(link));
                    ((s0) collectionViewPagerFragment2.u1()).f48155f.b(link);
                    s0 s0Var = (s0) collectionViewPagerFragment2.u1();
                    s0Var.getClass();
                    if (kotlin.text.x.x(link, "swiggy://", false)) {
                        strT = kotlin.text.x.t(link, "swiggy://", "https://www.swiggy.com/", false);
                    } else if (kotlin.text.x.x(link, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                        strT = kotlin.text.x.t(link, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                    } else if (kotlin.text.x.x(link, "toing://", false)) {
                        strT = kotlin.text.x.t(link, "toing://", "https://www.swiggy.com/", false);
                    } else {
                        strT = kotlin.text.x.x(link, "instamart://", false) ? kotlin.text.x.t(link, "instamart://", "https://www.swiggy.com/", false) : link;
                    }
                    HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
                    if (kotlin.text.x.x(link, "swiggy://", false) || kotlin.text.x.x(link, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(link, "instamart://", false) || kotlin.text.x.x(link, "swiggydiners://", false) || kotlin.text.x.x(link, "toing://", false)) {
                        try {
                            int length = link.length();
                            int iQ = StringsKt.Q(link, ':', 0, 6);
                            int i7 = iQ + 2;
                            if (length > i7 && link.charAt(iQ + 1) == '/' && link.charAt(i7) == '/') {
                                int i8 = iQ + 3;
                                for (int i9 = i8; i9 < length; i9++) {
                                    char cCharAt = link.charAt(i9);
                                    if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                        strSubstring = link.substring(i8, i9);
                                    }
                                    break;
                                }
                                strSubstring = link.substring(i8, i9);
                            }
                            break;
                        } catch (Exception unused) {
                        }
                    } else if (httpUrlV != null && (host = httpUrlV.getHost()) != null) {
                        strSubstring = host;
                    }
                    if (httpUrlV != null) {
                        httpUrlV.query();
                    }
                    if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
                        kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                    } else {
                        new ArrayList(listPathSegments);
                    }
                    if (httpUrlV != null) {
                        httpUrlV.encodedPath();
                    }
                    s0Var.q.f(strSubstring.equals("discovery") || strSubstring.equals("collectionV2"));
                    s0Var.r.f(StringsKt.K(link, "stores/instamart/reorder", false));
                    collectionViewPagerFragment2.E1(link);
                }
                return Unit.f87273a;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i10 = CollectionViewPagerFragment.U1;
                androidx.compose.runtime.internal.b bVar = ((a2) ((CollectionViewPagerFragment) obj2).t1()).A.w;
                bVar.getClass();
                try {
                    if (bVar.m()) {
                        viewInflate2 = (View) bVar.f6553c;
                    } else if (zBooleanValue && (viewStub = (ViewStub) bVar.f6552a) != null) {
                        viewInflate2 = viewStub.inflate();
                    }
                    break;
                } catch (Exception unused2) {
                }
                return viewInflate2;
            case 3:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                int i11 = CollectionViewPagerFragment.U1;
                androidx.compose.runtime.internal.b bVar2 = ((a2) ((CollectionViewPagerFragment) obj2).t1()).A.y;
                bVar2.getClass();
                try {
                    if (bVar2.m()) {
                        viewInflate = (View) bVar2.f6553c;
                    } else if (zBooleanValue2 && (viewStub2 = (ViewStub) bVar2.f6552a) != null) {
                        viewInflate = viewStub2.inflate();
                    }
                    break;
                } catch (Exception unused3) {
                }
                return viewInflate;
            case 4:
                CollectionViewPagerFragment collectionViewPagerFragment3 = (CollectionViewPagerFragment) obj2;
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                int i12 = CollectionViewPagerFragment.U1;
                Fragment fragmentFindFragmentByTag = collectionViewPagerFragment3.getChildFragmentManager().findFragmentByTag("LocationChangeFragment");
                if (fragmentFindFragmentByTag == null && zBooleanValue3) {
                    dagger.a aVar3 = collectionViewPagerFragment3.g1;
                    if (aVar3 == null) {
                        Intrinsics.l("newRelic");
                        throw null;
                    }
                    Object obj3 = aVar3.get();
                    obj3.getClass();
                    in.swiggy.android.analytics.newrelic.b bVar3 = (in.swiggy.android.analytics.newrelic.b) obj3;
                    dagger.a aVar4 = collectionViewPagerFragment3.p1;
                    if (aVar4 == null) {
                        Intrinsics.l("swiggyEventHandler");
                        throw null;
                    }
                    Object obj4 = aVar4.get();
                    obj4.getClass();
                    in.swiggy.android.analytics.interfaces.a aVar5 = (in.swiggy.android.analytics.interfaces.a) obj4;
                    AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) collectionViewPagerFragment3.v1()).a();
                    String strJ2 = ((s0) collectionViewPagerFragment3.u1()).j();
                    in.swiggy.android.discovery.pageskeleton.datamanager.b bVar4 = collectionViewPagerFragment3.x1;
                    if (bVar4 == null) {
                        Intrinsics.l("pageSkeletonDataManager");
                        throw null;
                    }
                    LocationChangeFragment locationChangeFragmentS = in.swiggy.android.commonapp.navigator.d.s(bVar3, aVar5, appTypeA, null, strJ2, ((in.swiggy.android.discovery.datamanager.c) bVar4).u(), false, 136);
                    locationChangeFragmentS.W = new h(collectionViewPagerFragment3, 2);
                    locationChangeFragmentS.V = new h(locationChangeFragmentS, i3);
                    in.swiggy.android.dodineoutwidgets.di.a.M(locationChangeFragmentS, collectionViewPagerFragment3.getChildFragmentManager(), "LocationChangeFragment", false);
                } else if (fragmentFindFragmentByTag != null && !zBooleanValue3) {
                    LocationChangeFragment locationChangeFragment = fragmentFindFragmentByTag instanceof LocationChangeFragment ? (LocationChangeFragment) fragmentFindFragmentByTag : null;
                    if (locationChangeFragment != null) {
                        locationChangeFragment.dismissAllowingStateLoss();
                    }
                }
                return Unit.f87273a;
            default:
                return CollectionActivity.K0((CollectionActivity) obj2, (androidx.activity.d0) obj);
        }
    }
}
