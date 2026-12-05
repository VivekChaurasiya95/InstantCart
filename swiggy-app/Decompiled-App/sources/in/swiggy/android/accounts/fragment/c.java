package in.swiggy.android.accounts.fragment;

import com.facebook.appevents.j;
import in.swiggy.android.accounts.fragmentservices.impl.f;
import in.swiggy.android.accounts.servicelines.o;
import in.swiggy.android.accounts.viewmodel.m;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29584a;
    public final /* synthetic */ AccountFragment b;

    public /* synthetic */ c(AccountFragment accountFragment, int i2) {
        this.f29584a = i2;
        this.b = accountFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String value;
        int i2 = this.f29584a;
        AccountFragment accountFragment = this.b;
        switch (i2) {
            case 0:
                int i3 = AccountFragment.U1;
                return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(((in.swiggy.android.dependencyconfig.d) accountFragment.v1()).a());
            case 1:
                int i4 = AccountFragment.U1;
                m mVar = (m) accountFragment.u1();
                ((in.swiggy.android.analytics_sdk.d) mVar.M.a().b).a(new o(24));
                IFeatureFlags iFeatureFlags = mVar.N;
                if (j.O(iFeatureFlags.getValue("accounts_fab_cta_xp"), false) && (value = iFeatureFlags.getValue("quicks_deeplink")) != null) {
                    ((f) mVar.D).Y(value);
                }
                return Unit.f87273a;
            default:
                int i5 = AccountFragment.U1;
                ((in.swiggy.android.analytics_sdk.d) ((m) accountFragment.u1()).M.a().b).a(new o(22));
                return Unit.f87273a;
        }
    }
}
