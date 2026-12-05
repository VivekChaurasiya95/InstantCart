package in.swiggy.android.dagger;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.compose.screen.host.MenuGroupOrderToastStyle;
import in.swiggy.grouporder.GroupOrderInteractionFragment;
import in.swiggy.grouporder.states.InteractionType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class u8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.dls.componentkit.snackbar.helpers.e f40393a;
    public final /* synthetic */ AppCompatActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mvvm.services.k f40394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dagger.a f40395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j9 f40396e;

    public u8(AppCompatActivity appCompatActivity, in.swiggy.android.mvvm.services.k kVar, dagger.a aVar, j9 j9Var) {
        this.b = appCompatActivity;
        this.f40394c = kVar;
        this.f40395d = aVar;
        this.f40396e = j9Var;
    }

    public static void a(u8 u8Var, InteractionType interactionType, String str, String str2, String str3, String str4, Boolean bool, Function0 function0, int i2) {
        String str5 = (i2 & 2) != 0 ? null : str;
        String str6 = (i2 & 4) != 0 ? null : str2;
        String str7 = (i2 & 8) != 0 ? null : str3;
        String str8 = (i2 & 16) != 0 ? null : str4;
        Boolean bool2 = (i2 & 32) != 0 ? null : bool;
        Function0 function1 = (i2 & 64) != 0 ? null : function0;
        AppCompatActivity appCompatActivity = u8Var.b;
        j9 j9Var = u8Var.f40396e;
        if (!Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
            new Handler(Looper.getMainLooper()).post(new s8(appCompatActivity, j9Var, function1, interactionType, str5, str6, str7, str8, bool2));
            return;
        }
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        if (appCompatActivity.isFinishing() || supportFragmentManager.isDestroyed()) {
            return;
        }
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("GroupOrderInteractionFragment");
        GroupOrderInteractionFragment groupOrderInteractionFragment = fragmentFindFragmentByTag instanceof GroupOrderInteractionFragment ? (GroupOrderInteractionFragment) fragmentFindFragmentByTag : null;
        if (groupOrderInteractionFragment == null) {
            groupOrderInteractionFragment = new GroupOrderInteractionFragment();
            groupOrderInteractionFragment.N = j9Var;
            groupOrderInteractionFragment.x1(interactionType);
            groupOrderInteractionFragment.v1(str5);
            groupOrderInteractionFragment.w1(str6);
            groupOrderInteractionFragment.y1(str7);
            kotlin.reflect.k[] kVarArr = GroupOrderInteractionFragment.X;
            groupOrderInteractionFragment.T.C(groupOrderInteractionFragment, kVarArr[5], str8);
            groupOrderInteractionFragment.U.C(groupOrderInteractionFragment, kVarArr[6], bool2);
        }
        int i3 = 0;
        if (!groupOrderInteractionFragment.isAdded()) {
            in.swiggy.android.dodineoutwidgets.di.a.M(groupOrderInteractionFragment, supportFragmentManager, "GroupOrderInteractionFragment", false);
        }
        if (function1 != null) {
            in.swiggy.android.widget.multisizemxn.item.n.H(groupOrderInteractionFragment, "interaction_request", new t8(function1, i3));
        }
    }

    public final void b(String str, long j2, boolean z, MenuGroupOrderToastStyle menuGroupOrderToastStyle) {
        Integer numValueOf;
        menuGroupOrderToastStyle.getClass();
        int i2 = r8.f40245a[menuGroupOrderToastStyle.ordinal()];
        if (i2 == 1) {
            numValueOf = null;
        } else if (i2 == 2) {
            numValueOf = Integer.valueOf(in.swiggy.android.menu.d.cart_lock);
        } else {
            if (i2 != 3) {
                androidx.work.impl.model.p.j();
                return;
            }
            numValueOf = Integer.valueOf(in.swiggy.dls.componentkit.f.dls_ck_minus_12dp);
        }
        in.swiggy.dls.componentkit.snackbar.helpers.e eVar = this.f40393a;
        if (eVar != null) {
            eVar.b();
        }
        View decorView = this.b.getWindow().getDecorView();
        decorView.getClass();
        in.swiggy.android.mvvm.services.k kVar = this.f40394c;
        in.swiggy.dls.componentkit.snackbar.helpers.e eVarE = in.swiggy.dls.componentkit.snackbar.helpers.c.e(decorView, new in.swiggy.dls.componentkit.snackbar.datamodels.g(str, numValueOf != null ? new in.swiggy.dls.componentkit.snackbar.datamodels.b(kVar.f(numValueOf.intValue()), null) : null, (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, j2, z, new in.swiggy.android.dls.a(str, "close"), 68), null, kVar.s(in.swiggy.android.commonsui.ui.g.dimen_140dp), false, 4);
        eVarE.c();
        this.f40393a = eVarE;
    }
}
