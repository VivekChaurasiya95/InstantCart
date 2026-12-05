package in.swiggy.android.discovery.dynamicbottombar.mapper;

import android.os.Bundle;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.discovery.fragment.HomeDiscoveryFragment;
import in.swiggy.android.mndutils.interfaces.t;
import in.swiggy.android.mvvm.home.services.o;
import in.swiggy.android.perfmetrics.h;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41817a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f41818c;

    public /* synthetic */ d(String str, t tVar, in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.c cVar) {
        this.f41817a = 1;
        this.b = str;
        this.f41818c = tVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f41817a;
        String str = this.b;
        t tVar = this.f41818c;
        switch (i2) {
            case 0:
                in.swiggy.android.perfmetrics.b bVar = h.f62120a;
                com.swiggy.gandalf.widgets.v2.h.A("", "ux4-home-page");
                int i3 = HomeDiscoveryFragment.W1;
                boolean z = ((o) tVar).p1;
                HomeDiscoveryFragment homeDiscoveryFragment = new HomeDiscoveryFragment();
                Bundle bundle = new Bundle();
                bundle.putBoolean("launch_call_completed", z);
                bundle.putString("launchReferrer", str);
                homeDiscoveryFragment.setArguments(bundle);
                homeDiscoveryFragment.y1 = tVar;
                return homeDiscoveryFragment;
            case 1:
                String strB = in.swiggy.android.discovery.f.b(str);
                String strConcat = "discovery-fragment-".concat(strB);
                if (!strB.equals("store-menu-instamart") || tVar == null) {
                    in.swiggy.android.perfmetrics.b bVar2 = h.f62120a;
                    com.swiggy.gandalf.widgets.v2.h.A("", strConcat);
                }
                DiscoveryFragment discoveryFragment = new DiscoveryFragment();
                Bundle bundle2 = new Bundle();
                in.swiggy.android.discovery.b.K(str, bundle2, false);
                bundle2.putBoolean("is_launched_from_business_line_bottom_bar", true);
                discoveryFragment.setArguments(bundle2);
                return discoveryFragment;
            default:
                in.swiggy.android.perfmetrics.b bVar3 = h.f62120a;
                com.swiggy.gandalf.widgets.v2.h.A("", "food-page-v2");
                int i4 = DiscoveryWrapperFragment.g2;
                DiscoveryWrapperFragment discoveryWrapperFragmentX = in.swiggy.android.commonapp.navigator.d.x(((o) tVar).p1, str, true, null);
                discoveryWrapperFragmentX.C0 = tVar;
                return discoveryWrapperFragmentX;
        }
    }

    public /* synthetic */ d(t tVar, String str, int i2) {
        this.f41817a = i2;
        this.f41818c = tVar;
        this.b = str;
    }
}
