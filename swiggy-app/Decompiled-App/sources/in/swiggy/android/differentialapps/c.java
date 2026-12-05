package in.swiggy.android.differentialapps;

import android.content.SharedPreferences;
import in.swiggy.android.AbstractC0233r;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.nux.g;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f41486a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f41487c;

    public c(IFeatureFlags iFeatureFlags, k kVar) {
        kVar.getClass();
        iFeatureFlags.getClass();
        this.f41486a = kVar;
        this.b = iFeatureFlags;
    }

    public final in.swiggy.android.differentialapps.models.a a() {
        return new in.swiggy.android.differentialapps.models.a(AbstractC0233r.new_loc_screen_bg_2, AbstractC0233r.big_masthead, AbstractC0233r.small_masthead, AbstractC0233r.onboarding_notification_permission, AbstractC0233r.signup_icon, AbstractC0233r.forgot_password_illustration, AbstractC0233r.logged_out_graphics, AbstractC0233r.pop_account_masthead, g.frag_shimmer_gift_reveal_loading, g.gift_reveal_error_screen, AbstractC0233r.no_order_state);
    }

    public final String b() {
        String value = this.b.getValue("splash_config");
        return value == null ? "" : value;
    }
}
