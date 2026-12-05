package in.swiggy.android.dorestaurantdetail.ui;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.i0;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.appevents.j;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import in.swiggy.android.activities.l;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.compose.screen.host.w7;
import in.swiggy.android.composer.feature.referral.ui.t;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dinersone.navigation.d;
import in.swiggy.android.doeventdetail.ui.f;
import in.swiggy.android.doutils.i;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.view.DineoutToolbar;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/dorestaurantdetail/ui/DineoutRestaurantDetailFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/dorestaurantdetail/viewmodels/c;", "Lin/swiggy/android/dorestaurantdetail/databinding/c;", "<init>", "()V", "com/google/android/play/core/splitinstall/o", "do-restaurant-detail"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutRestaurantDetailFragment extends BaseFragment {
    public static final /* synthetic */ int C0 = 0;
    public w7 A0;
    public d c0;
    public final androidx.activity.compose.internal.b p0;

    public DineoutRestaurantDetailFragment() {
        super(in.swiggy.android.dorestaurantdetail.c.fragment_dineout_restaurant_detail, q.a(in.swiggy.android.dorestaurantdetail.viewmodels.c.class));
        this.p0 = new androidx.activity.compose.internal.b(this, 8);
    }

    public final void A1() {
        i0 onBackPressedDispatcher;
        in.swiggy.android.dorestaurantdetail.viewmodels.c cVar = (in.swiggy.android.dorestaurantdetail.viewmodels.c) u1();
        in.swiggy.android.analytics.interfaces.a aVarE4 = cVar.e4();
        in.swiggy.android.commons.utils.gson.c cVar2 = cVar.O;
        if (cVar2 == null) {
            Intrinsics.l("gson");
            throw null;
        }
        aVarE4.d(aVarE4.s(cVar.z, "go-back", "back-click", 9999, cVar2.c(p0.e(new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, cVar.c0))), cVar.B));
        FragmentActivity activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.c();
    }

    public final void B1(String str) {
        ((in.swiggy.android.dorestaurantdetail.viewmodels.c) u1()).h4(str);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        i0 onBackPressedDispatcher;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.b(this.p0, this);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        layoutInflater.getClass();
        in.swiggy.android.dorestaurantdetail.viewmodels.c cVar = (in.swiggy.android.dorestaurantdetail.viewmodels.c) u1();
        Bundle arguments = getArguments();
        if (arguments != null) {
            cVar.getClass();
            String strValueOf = String.valueOf(arguments.getString("deeplink"));
            try {
                Uri uri = Uri.parse(strValueOf);
                String str = uri.getPathSegments().get(0);
                str.getClass();
                cVar.c0 = str;
                String queryParameter = uri.getQueryParameter("subPage");
                if (queryParameter == null) {
                    queryParameter = "";
                }
                cVar.p0 = queryParameter;
                cVar.C0 = uri.getQueryParameter("brandId");
                if (cVar.p0.length() > 0) {
                    cVar.X.put("subPage", cVar.p0);
                }
                cVar.F = j.U(0L, uri.getQueryParameter("retryTimeout"));
                cVar.G = j.O(uri.getQueryParameter("isPolling"), false);
                String queryParameter2 = uri.getQueryParameter("source");
                if (queryParameter2 == null) {
                    queryParameter2 = "";
                }
                cVar.c2 = queryParameter2;
                if (j.O(uri.getQueryParameter("isLoginEnforced"), false)) {
                    cVar.d4();
                }
                if (Boolean.parseBoolean(uri.getQueryParameter("force_update"))) {
                    cVar.a4(cVar.z);
                    cVar.f46727m.f(false);
                    cVar.f4(cVar.c2);
                }
                cVar.h4(strValueOf);
            } catch (Exception e2) {
                w.l("c", e2);
                in.swiggy.android.analytics.newrelic.b bVar = cVar.f46724j;
                if (bVar == null) {
                    Intrinsics.l("newrelicUtils");
                    throw null;
                }
                bVar.a("dineout_restaurant_arg_exception", p0.i(new Pair("dineout_restaurant_arg_exception", e2), new Pair("deeplink", strValueOf)));
            }
        }
        cVar.V3().n(g.dimen_3dp);
        if (arguments == null || (string = arguments.getString("deeplink")) == null) {
            string = "";
        }
        in.swiggy.android.apputils.usecase.a aVar = cVar.P;
        if (aVar == null) {
            Intrinsics.l("deeplinkAnalyticsUsecase");
            throw null;
        }
        String str2 = cVar.c0;
        String str3 = cVar.z;
        str3.getClass();
        Uri uri2 = Uri.parse(string);
        String queryParameter3 = uri2.getQueryParameterNames().contains(CollectionLinkProcessor.QUERY_PARAM_REST_ID) ? uri2.getQueryParameter(CollectionLinkProcessor.QUERY_PARAM_REST_ID) : str2;
        in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f30405a;
        String str4 = queryParameter3 == null ? "" : queryParameter3;
        if (str2 == null) {
            str2 = "";
        }
        Uri uri3 = Uri.parse(string);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<String> queryParameterNames = uri3.getQueryParameterNames();
        queryParameterNames.getClass();
        for (String str5 : queryParameterNames) {
            String queryParameter4 = uri3.getQueryParameter(str5);
            if (queryParameter4 == null) {
                queryParameter4 = "";
            }
            linkedHashMap.put(str5, queryParameter4);
        }
        if (!linkedHashMap.containsKey(CollectionLinkProcessor.QUERY_PARAM_REST_ID) && str2.length() > 0) {
            linkedHashMap.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str2);
        }
        if (!linkedHashMap.containsKey("is_external_link")) {
            linkedHashMap.put("is_external_link", String.valueOf(g0.e(string)));
        }
        String json = GsonInstrumentation.toJson(new Gson(), linkedHashMap);
        json.getClass();
        aVar.f30405a.a(aVar2.q(str3, "deeplink_analytics", str4, "", json));
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        FragmentActivity activity;
        FragmentManager supportFragmentManager;
        in.swiggy.android.discovery.services.d dVar = ((in.swiggy.android.dorestaurantdetail.viewmodels.c) u1()).I;
        if (dVar == null) {
            Intrinsics.l("dineoutRestaurantNavigationService");
            throw null;
        }
        dVar.f42390d = null;
        w7 w7Var = this.A0;
        if (w7Var != null && (activity = getActivity()) != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            supportFragmentManager.unregisterFragmentLifecycleCallbacks(w7Var);
        }
        this.A0 = null;
        super.onDestroyView();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        FragmentManager supportFragmentManager;
        view.getClass();
        super.onViewCreated(view, bundle);
        ((in.swiggy.android.dorestaurantdetail.databinding.c) t1()).Z(((in.swiggy.android.dorestaurantdetail.viewmodels.c) u1()).S3());
        final int i2 = 0;
        ((in.swiggy.android.dorestaurantdetail.viewmodels.c) u1()).S3().f47370e.observe(getViewLifecycleOwner(), new l(19, new a(this, i2)));
        d dVar = this.c0;
        if (dVar == null) {
            Intrinsics.l("dineoutNavigator");
            throw null;
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        FragmentActivity activity = getActivity();
        in.swiggy.android.discovery.services.d dVar2 = ((in.swiggy.android.dorestaurantdetail.viewmodels.c) u1()).I;
        if (dVar2 == null) {
            Intrinsics.l("dineoutRestaurantNavigationService");
            throw null;
        }
        final int i3 = 1;
        a aVar = new a(this, i3);
        dVar.f41567c = viewLifecycleOwner;
        dVar.f41568d = activity;
        dVar.f41569e = dVar2;
        dVar.f41570f = aVar;
        d dVar3 = this.c0;
        if (dVar3 == null) {
            Intrinsics.l("dineoutNavigator");
            throw null;
        }
        dVar3.b();
        d dVar4 = this.c0;
        if (dVar4 == null) {
            Intrinsics.l("dineoutNavigator");
            throw null;
        }
        p pVar = ((in.swiggy.android.dorestaurantdetail.viewmodels.c) u1()).S;
        if (pVar == null) {
            Intrinsics.l("clickActionNavigationService");
            throw null;
        }
        dVar4.a(pVar.f());
        d dVar5 = this.c0;
        if (dVar5 == null) {
            Intrinsics.l("dineoutNavigator");
            throw null;
        }
        t tVar = new t(dVar5, new b(this, 0), new b(this, 1), 13);
        DineoutToolbar dineoutToolbar = ((in.swiggy.android.dorestaurantdetail.databinding.c) t1()).H;
        dineoutToolbar.getClass();
        in.swiggy.android.doeventdetail.ui.a aVar2 = new in.swiggy.android.doeventdetail.ui.a(5);
        aVar2.b = dineoutToolbar;
        aVar2.m(new View.OnClickListener(this) { // from class: in.swiggy.android.dorestaurantdetail.ui.c
            public final /* synthetic */ DineoutRestaurantDetailFragment b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i4 = i2;
                DineoutRestaurantDetailFragment dineoutRestaurantDetailFragment = this.b;
                switch (i4) {
                    case 0:
                        int i5 = DineoutRestaurantDetailFragment.C0;
                        dineoutRestaurantDetailFragment.A1();
                        break;
                    default:
                        int i6 = DineoutRestaurantDetailFragment.C0;
                        dineoutRestaurantDetailFragment.A1();
                        break;
                }
            }
        });
        int i4 = 2;
        aVar2.p(new f(tVar, 2));
        aVar2.w();
        int i5 = i.bg_round_dineout_v2_toolbar_icon;
        if (!(dineoutToolbar instanceof DineoutToolbar)) {
            dineoutToolbar = null;
        }
        if (dineoutToolbar != null) {
            dineoutToolbar.setNavigationUpImageBg(i5);
        }
        aVar2.o(true);
        DineoutToolbar dineoutToolbar2 = ((in.swiggy.android.dorestaurantdetail.databinding.c) t1()).C;
        dineoutToolbar2.getClass();
        in.swiggy.android.doeventdetail.ui.a aVar3 = new in.swiggy.android.doeventdetail.ui.a(5);
        aVar3.b = dineoutToolbar2;
        aVar3.m(new View.OnClickListener(this) { // from class: in.swiggy.android.dorestaurantdetail.ui.c
            public final /* synthetic */ DineoutRestaurantDetailFragment b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i6 = i3;
                DineoutRestaurantDetailFragment dineoutRestaurantDetailFragment = this.b;
                switch (i6) {
                    case 0:
                        int i7 = DineoutRestaurantDetailFragment.C0;
                        dineoutRestaurantDetailFragment.A1();
                        break;
                    default:
                        int i8 = DineoutRestaurantDetailFragment.C0;
                        dineoutRestaurantDetailFragment.A1();
                        break;
                }
            }
        });
        aVar3.p(new f(tVar, 3));
        aVar3.w();
        int i6 = i.bg_round_dineout_v2_toolbar_icon;
        if (!(dineoutToolbar2 instanceof DineoutToolbar)) {
            dineoutToolbar2 = null;
        }
        if (dineoutToolbar2 != null) {
            dineoutToolbar2.setNavigationUpImageBg(i6);
        }
        aVar3.w();
        aVar3.o(true);
        in.swiggy.android.dodineoutwidgets.viewmodels.footer.b bVar = ((in.swiggy.android.dorestaurantdetail.viewmodels.c) u1()).U;
        if (bVar == null) {
            Intrinsics.l("dineoutRdpFooterViewModel");
            throw null;
        }
        bVar.f46773l.observe(getViewLifecycleOwner(), new l(20, new a(this, i4)));
        in.swiggy.android.discovery.services.d dVar6 = ((in.swiggy.android.dorestaurantdetail.viewmodels.c) u1()).I;
        if (dVar6 == null) {
            Intrinsics.l("dineoutRestaurantNavigationService");
            throw null;
        }
        dVar6.f42390d = new b(this, 2);
        w7 w7Var = new w7(dVar6, i3);
        this.A0 = w7Var;
        FragmentActivity activity2 = getActivity();
        if (activity2 == null || (supportFragmentManager = activity2.getSupportFragmentManager()) == null) {
            return;
        }
        supportFragmentManager.registerFragmentLifecycleCallbacks(w7Var, false);
    }
}
