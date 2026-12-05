package in.swiggy.android.docombinedinventory.ui;

import android.content.Intent;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import androidx.camera.core.c;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.dls.f;
import in.swiggy.android.dls.q;
import in.swiggy.android.docombinedinventory.b;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.utils.f0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/docombinedinventory/ui/CombinedInventoryActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "<init>", "()V", "do-combined-inventory"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CombinedInventoryActivity extends DaggerAppCompatActivity {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.docombinedinventory.databinding.a f45722k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d0 f45723l;

    public final void C0() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        in.swiggy.android.docombinedinventory.databinding.a aVar = this.f45722k;
        if (aVar == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        if (supportFragmentManager.findFragmentById(aVar.w.getId()) != null) {
            return;
        }
        int i2 = CombinedInventoryFragment.e1;
        CombinedInventoryFragment combinedInventoryFragmentP = c.p();
        combinedInventoryFragmentP.setArguments(getIntent().getExtras());
        q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        q1VarBeginTransaction.j(b.fragment_holder, combinedInventoryFragmentP, null);
        ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        d0 d0Var = this.f45723l;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        boolean zW = s.w(d0Var.c());
        d0 d0Var2 = this.f45723l;
        if (d0Var2 == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        setTheme(d0Var2.b());
        f0.b(this, zW);
        getWindow().setNavigationBarColor(0);
        z zVarE = h.e(this, in.swiggy.android.docombinedinventory.c.activity_combined_inventory);
        zVarE.getClass();
        in.swiggy.android.docombinedinventory.databinding.a aVar = (in.swiggy.android.docombinedinventory.databinding.a) zVarE;
        this.f45722k = aVar;
        View view = aVar.f10142e;
        view.getClass();
        in.swiggy.android.docombinedinventory.databinding.a aVar2 = this.f45722k;
        if (aVar2 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        View view2 = aVar2.x;
        view2.getClass();
        TypedArray typedArrayObtainStyledAttributes = getTheme().obtainStyledAttributes(new int[]{f.colorBackgroundPrimary});
        typedArrayObtainStyledAttributes.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = new ContextThemeWrapper(this, q.Theme_Swiggy_Dineout_Light).getTheme().obtainStyledAttributes(new int[]{f.colorBackgroundPrimary});
        typedArrayObtainStyledAttributes2.getClass();
        int color = typedArrayObtainStyledAttributes2.getColor(0, -1);
        typedArrayObtainStyledAttributes2.recycle();
        int color2 = typedArrayObtainStyledAttributes.getColor(0, color);
        typedArrayObtainStyledAttributes.recycle();
        f0.a(view, view2, color2);
        C0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (isFinishing()) {
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.c();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        in.swiggy.android.docombinedinventory.databinding.a aVar = this.f45722k;
        if (aVar == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        Fragment fragmentFindFragmentById = supportFragmentManager.findFragmentById(aVar.w.getId());
        if (fragmentFindFragmentById != null) {
            q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
            q1VarBeginTransaction.i(fragmentFindFragmentById);
            q1VarBeginTransaction.f();
        }
        C0();
    }
}
