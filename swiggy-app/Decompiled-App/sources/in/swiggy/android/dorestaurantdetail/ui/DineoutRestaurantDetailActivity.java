package in.swiggy.android.dorestaurantdetail.ui;

import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q1;
import com.google.android.play.core.splitinstall.o;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.dls.f;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.utils.f0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/dorestaurantdetail/ui/DineoutRestaurantDetailActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "<init>", "()V", "do-restaurant-detail"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutRestaurantDetailActivity extends DaggerAppCompatActivity {
    public static final /* synthetic */ int n = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f47234k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.dorestaurantdetail.databinding.a f47235l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d0 f47236m;

    public final in.swiggy.android.dorestaurantdetail.databinding.a C0() {
        in.swiggy.android.dorestaurantdetail.databinding.a aVar = this.f47235l;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
        throw null;
    }

    public final void D0(Intent intent) {
        String str;
        Bundle extras = intent.getExtras();
        try {
            String str2 = Uri.parse(String.valueOf(extras != null ? extras.getString("deeplink") : null)).getPathSegments().get(0);
            str2.getClass();
            str = str2;
        } catch (Exception unused) {
            str = "";
        }
        if (getIntent().hasExtra("theme_change_extra") ? getIntent().getBooleanExtra("theme_change_extra", false) : false) {
            this.f47234k = str;
            getIntent().putExtra("theme_change_extra", false);
        }
        if (str.equals(this.f47234k)) {
            FrameLayout frameLayout = C0().w;
            Integer numValueOf = frameLayout != null ? Integer.valueOf(frameLayout.getId()) : null;
            if (numValueOf != null) {
                Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(numValueOf.intValue());
                DineoutRestaurantDetailFragment dineoutRestaurantDetailFragment = fragmentFindFragmentById instanceof DineoutRestaurantDetailFragment ? (DineoutRestaurantDetailFragment) fragmentFindFragmentById : null;
                String strValueOf = String.valueOf(extras != null ? extras.getString("deeplink") : null);
                if (dineoutRestaurantDetailFragment != null) {
                    dineoutRestaurantDetailFragment.B1(strValueOf);
                    return;
                }
                return;
            }
            return;
        }
        this.f47234k = str;
        int i2 = DineoutRestaurantDetailFragment.C0;
        DineoutRestaurantDetailFragment dineoutRestaurantDetailFragmentC = o.C();
        dineoutRestaurantDetailFragmentC.setArguments(extras);
        FrameLayout frameLayout2 = C0().w;
        Integer numValueOf2 = frameLayout2 != null ? Integer.valueOf(frameLayout2.getId()) : null;
        if (numValueOf2 != null) {
            q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
            q1VarBeginTransaction.g(numValueOf2.intValue(), dineoutRestaurantDetailFragmentC, "DineoutRestaurantDetailFragment", 1);
            q1VarBeginTransaction.d("DineoutRestaurantDetailFragment");
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(false);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        int i2 = configuration.uiMode;
        if ((i2 & 48) == 32) {
            getIntent().putExtra("theme_change_extra", true);
        } else if ((i2 & 48) == 16) {
            getIntent().putExtra("theme_change_extra", true);
        }
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        String queryParameter;
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null && (string = extras.getString("deeplink")) != null) {
            try {
                queryParameter = Uri.parse(string).getQueryParameter("subPage");
            } catch (Exception unused) {
                queryParameter = null;
            }
            Intrinsics.e(queryParameter, "VOUCHER");
        }
        d0 d0Var = this.f47236m;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        boolean zW = s.w(d0Var.c());
        d0 d0Var2 = this.f47236m;
        if (d0Var2 == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        setTheme(d0Var2.b());
        f0.b(this, zW);
        getWindow().setNavigationBarColor(0);
        z zVarE = h.e(this, in.swiggy.android.dorestaurantdetail.c.activity_dineout_restaurant_detail);
        zVarE.getClass();
        this.f47235l = (in.swiggy.android.dorestaurantdetail.databinding.a) zVarE;
        View view = C0().f10142e;
        view.getClass();
        View view2 = C0().x;
        view2.getClass();
        TypedArray typedArrayObtainStyledAttributes = getTheme().obtainStyledAttributes(new int[]{f.colorBackgroundPrimary});
        typedArrayObtainStyledAttributes.getClass();
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        f0.a(view, view2, color);
        int i2 = 1;
        in.swiggy.android.widget.grid.rxcards.view.di.b.i0(this, true);
        in.swiggy.android.widget.grid.rxcards.view.di.b.g0(this, !zW);
        if (bundle != null) {
            String string2 = bundle.getString("key_current_rest_id", "");
            string2.getClass();
            this.f47234k = string2;
        }
        Intent intent = getIntent();
        intent.getClass();
        D0(intent);
        getSupportFragmentManager().addOnBackStackChangedListener(new in.swiggy.android.doeventdetail.ui.b(this, i2));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        D0(intent);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putString("key_current_rest_id", this.f47234k);
    }
}
