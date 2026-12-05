package in.swiggy.android.imshoppinglist;

import android.os.Bundle;
import android.view.View;
import androidx.activity.u;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q1;
import androidx.lifecycle.LifecycleOwner;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.imshoppinglist.fragments.ShoppingListFragment;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/imshoppinglist/ShoppingListActivity;", "Lin/swiggy/android/base/activities/MvvmSwiggyBaseActivity;", "Ldagger/android/d;", "Lin/swiggy/android/deeplink/interfaces/f;", "Lin/swiggy/android/commoninterfaces/c;", "<init>", "()V", "im-shopping-list"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ShoppingListActivity extends MvvmSwiggyBaseActivity implements in.swiggy.android.deeplink.interfaces.f, in.swiggy.android.commoninterfaces.c {
    public static final /* synthetic */ int C = 0;
    public in.swiggy.dls.componentkit.snackbar.helpers.e A;
    public final Lazy B = LazyKt.lazy(new in.swiggy.android.fragments.scenesOnboarding.c(this, 14));

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final in.swiggy.android.mvvm.base.a C0() {
        return (in.swiggy.android.imshoppinglist.viewmodels.b) this.B.getF87262a();
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final int D0() {
        return e.activity_shopping_list;
    }

    public final void K0(in.swiggy.dls.componentkit.snackbar.datamodels.g gVar) {
        gVar.getClass();
        in.swiggy.dls.componentkit.snackbar.helpers.e eVar = this.A;
        if (eVar != null) {
            eVar.b();
        }
        View view = this.f57526l.f10142e;
        view.getClass();
        in.swiggy.dls.componentkit.snackbar.helpers.e eVarE = in.swiggy.dls.componentkit.snackbar.helpers.c.e(view, gVar, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 28);
        this.A = eVarE;
        eVarE.c();
    }

    @Override // in.swiggy.android.deeplink.interfaces.f
    public final String h0() {
        return "instamart";
    }

    @Override // in.swiggy.android.commoninterfaces.b
    public final String l() {
        return "ShoppingListActivity";
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        u.b(this);
        g0(PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE);
        f(101);
        in.swiggy.android.commonapp.navigator.d dVar = ShoppingListFragment.C0;
        String dataString = getIntent().getDataString();
        dVar.getClass();
        ShoppingListFragment shoppingListFragmentW = in.swiggy.android.commonapp.navigator.d.w(dataString);
        q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        q1VarBeginTransaction.j(d.shopping_list_frame, shoppingListFragmentW, "ShoppingListFragment");
        q1VarBeginTransaction.d("ShoppingListFragment");
        ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
    }

    @Override // in.swiggy.android.commoninterfaces.c
    public final String s() {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        fragments.getClass();
        LifecycleOwner lifecycleOwner = (Fragment) CollectionsKt.firstOrNull(fragments);
        return lifecycleOwner instanceof in.swiggy.android.apputils.interfaces.b ? ((in.swiggy.android.apputils.interfaces.b) lifecycleOwner).a1() : "-";
    }
}
