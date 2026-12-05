package in.swiggy.android.dagger;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import in.swiggy.grouporder.GroupOrderInteractionFragment;
import in.swiggy.grouporder.states.InteractionType;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class s8 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f40290a;
    public final /* synthetic */ j9 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f40291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InteractionType f40292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f40293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f40294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f40295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f40296h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Boolean f40297i;

    public s8(AppCompatActivity appCompatActivity, j9 j9Var, Function0 function0, InteractionType interactionType, String str, String str2, String str3, String str4, Boolean bool) {
        this.f40290a = appCompatActivity;
        this.b = j9Var;
        this.f40291c = function0;
        this.f40292d = interactionType;
        this.f40293e = str;
        this.f40294f = str2;
        this.f40295g = str3;
        this.f40296h = str4;
        this.f40297i = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppCompatActivity appCompatActivity = this.f40290a;
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        if (appCompatActivity.isFinishing() || supportFragmentManager.isDestroyed()) {
            return;
        }
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("GroupOrderInteractionFragment");
        GroupOrderInteractionFragment groupOrderInteractionFragment = fragmentFindFragmentByTag instanceof GroupOrderInteractionFragment ? (GroupOrderInteractionFragment) fragmentFindFragmentByTag : null;
        if (groupOrderInteractionFragment == null) {
            groupOrderInteractionFragment = new GroupOrderInteractionFragment();
            groupOrderInteractionFragment.N = this.b;
            groupOrderInteractionFragment.x1(this.f40292d);
            groupOrderInteractionFragment.v1(this.f40293e);
            groupOrderInteractionFragment.w1(this.f40294f);
            groupOrderInteractionFragment.y1(this.f40295g);
            kotlin.reflect.k[] kVarArr = GroupOrderInteractionFragment.X;
            groupOrderInteractionFragment.T.C(groupOrderInteractionFragment, kVarArr[5], this.f40296h);
            groupOrderInteractionFragment.U.C(groupOrderInteractionFragment, kVarArr[6], this.f40297i);
        }
        if (!groupOrderInteractionFragment.isAdded()) {
            in.swiggy.android.dodineoutwidgets.di.a.M(groupOrderInteractionFragment, supportFragmentManager, "GroupOrderInteractionFragment", false);
        }
        Function0 function0 = this.f40291c;
        if (function0 != null) {
            in.swiggy.android.widget.multisizemxn.item.n.H(groupOrderInteractionFragment, "interaction_request", new t8(function0, 0));
        }
    }
}
