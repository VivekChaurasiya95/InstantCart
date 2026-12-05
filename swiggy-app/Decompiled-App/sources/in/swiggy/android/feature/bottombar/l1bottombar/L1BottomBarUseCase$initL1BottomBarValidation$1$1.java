package in.swiggy.android.feature.bottombar.l1bottombar;

import android.net.Uri;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.h;
import androidx.databinding.z;
import in.swiggy.android.accounts.components.ui.screen.i;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.bottombar.j;
import in.swiggy.android.bottombar.l;
import in.swiggy.android.commonapp.databinding.n5;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.discovery.services.y;
import in.swiggy.android.discovery.views.EdgeFadedRevealLayout;
import in.swiggy.android.mndutils.interfaces.t;
import in.swiggy.android.mvvm.home.services.o;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class L1BottomBarUseCase$initL1BottomBarValidation$1$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String title;
        String name;
        boolean z;
        Map<String, String> mapC;
        ArrayList arrayListX;
        List list;
        j jVar;
        String name2;
        String str = (String) obj;
        Integer num = (Integer) obj2;
        BottomBarInfo bottomBarInfo = (BottomBarInfo) obj3;
        str.getClass();
        e eVar = (e) this.receiver;
        b bVar = eVar.f47795f;
        int iD = bVar.d(str);
        if (num == null || iD != num.intValue()) {
            BottomBarInfo bottomBarInfo2 = (BottomBarInfo) CollectionsKt.W(bVar.d(str), bVar.f47788h);
            if (bottomBarInfo2 == null || (title = bottomBarInfo2.getTitle()) == null) {
                title = "";
            }
            if (title.length() == 0) {
                if (e.class.isAnonymousClass()) {
                    name2 = e.class.getName();
                    if (name2.length() > 23) {
                        name2 = name2.substring(name2.length() - 23, name2.length());
                    }
                } else {
                    name2 = e.class.getSimpleName();
                    if (name2.length() > 23) {
                        name2 = name2.substring(0, 23);
                    }
                }
                w.l(name2, new Throwable("Failed to attribute for:".concat(str)));
            } else {
                Lazy lazy = l.f30816a;
                eVar.f47791a.k(l.a(title, eVar.s, false));
            }
            try {
                z = !Intrinsics.e(Uri.parse(str).getQueryParameter("without_transition"), "true");
            } catch (Exception e2) {
                if (e.class.isAnonymousClass()) {
                    name = e.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = e.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                w.l(name, e2);
                z = true;
            }
            if ((bottomBarInfo != null ? bottomBarInfo.getType() : null) == BottomBarType.TYPE_FLICKER && z) {
                y yVar = eVar.f47792c;
                bottomBarInfo.getClass();
                BottomBarType type = bottomBarInfo.getType();
                AnalyticsData analytics = bottomBarInfo.getAnalytics();
                if (analytics == null || (mapC = analytics.getExtraData()) == null) {
                    mapC = p0.c();
                }
                HashMap mapD = eVar.d(type, mapC);
                String str2 = (num == null || (list = eVar.r) == null || (jVar = (j) list.get(num.intValue())) == null) ? null : jVar.f30804a;
                BusinessLine businessLine = eVar.n;
                businessLine.getClass();
                if (businessLine == BusinessLine.Instamart) {
                    HashMap map = new HashMap();
                    map.putAll(mapD);
                    if (str2 != null) {
                        map.put("screenName", str2);
                    }
                    arrayListX = n0.x(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", map);
                    map.remove("storeId");
                    arrayListX.add(map);
                } else {
                    arrayListX = null;
                }
                if (num != null) {
                    yVar.t(num.intValue());
                }
                yVar.f();
                i iVar = new i(5, eVar, str, arrayListX);
                t tVar = yVar.f42432a.C0;
                if (tVar != null) {
                    AppCompatActivity appCompatActivity = ((o) tVar).f57674a;
                    HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
                    if (homeActivity != null) {
                        in.swiggy.android.mvvm.home.services.j jVar2 = (in.swiggy.android.mvvm.home.services.j) homeActivity.t1().get();
                        HomeActivity homeActivity2 = jVar2.f57658a;
                        if (!jVar2.q.a()) {
                            n5 n5Var = jVar2.o;
                            if (n5Var != null) {
                                jVar2.n(n5Var, iVar);
                            } else {
                                FrameLayout frameLayout = jVar2.f().y;
                                frameLayout.getClass();
                                LayoutInflater layoutInflaterFrom = LayoutInflater.from(homeActivity2);
                                int i2 = n5.y;
                                DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
                                n5 n5Var2 = (n5) z.s(layoutInflaterFrom, in.swiggy.android.commonapp.i.onboarding_botd, frameLayout, true, null);
                                n5Var2.getClass();
                                n5Var2.J(homeActivity2);
                                AppCompatImageView appCompatImageView = n5Var2.x;
                                EdgeFadedRevealLayout edgeFadedRevealLayout = n5Var2.w;
                                edgeFadedRevealLayout.setClickable(false);
                                edgeFadedRevealLayout.setFocusable(false);
                                appCompatImageView.setClickable(false);
                                appCompatImageView.setFocusable(false);
                                edgeFadedRevealLayout.setOnTouchListener(new in.swiggy.android.a(9));
                                jVar2.o = n5Var2;
                                jVar2.n(n5Var2, iVar);
                            }
                        }
                    }
                }
            } else {
                eVar.f(str, num, null);
            }
        }
        return Unit.f87273a;
    }
}
