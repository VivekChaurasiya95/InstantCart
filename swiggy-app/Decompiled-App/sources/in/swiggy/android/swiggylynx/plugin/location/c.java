package in.swiggy.android.swiggylynx.plugin.location;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Fragment f65390k;

    /* JADX WARN: Illegal instructions before constructor call */
    public c(Fragment fragment, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.navigation.a aVar, in.swiggy.android.swiggylocation.reverseGeocode.a aVar2, in.swiggy.android.repositories.interfaces.a aVar3, in.swiggy.android.swiggylocation.base.a aVar4) {
        aVar2.getClass();
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        fragmentActivityRequireActivity.getClass();
        super(aVar3, fragmentActivityRequireActivity, bVar, aVar, aVar2, aVar4);
        this.f65390k = fragment;
    }

    @Override // in.swiggy.android.swiggylynx.plugin.location.g, in.swiggy.android.swiggylynx.plugin.location.b
    public final void y(com.swiggy.lynx.model.request.f fVar, String str, SwiggyLynxWebView swiggyLynxWebView) {
        fVar.getClass();
        str.getClass();
        this.f65399i = str;
        this.f65398h = swiggyLynxWebView;
        if (this.f65395e != null) {
            Fragment fragment = this.f65390k;
            fragment.getClass();
            if (fragment.getF30397e() != null) {
                in.swiggy.android.utils.c.s(fragment, 145, false, false, BusinessLine.Food, 92);
            }
        }
    }
}
