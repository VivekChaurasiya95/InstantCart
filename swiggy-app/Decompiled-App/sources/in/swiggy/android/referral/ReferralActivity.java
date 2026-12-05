package in.swiggy.android.referral;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwnerKt;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.commonsui.ui.utils.Transition;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/referral/ReferralActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "", "<init>", "()V", "in/swiggy/android/notificationkit/processors/b", CTAData.TYPE_REFERRAL}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ReferralActivity extends DaggerAppCompatActivity {
    public static final /* synthetic */ int I = 0;
    public final j E;
    public final h F;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.commoninterfaces.d f62520l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.apputils.e f62521m;
    public in.swiggy.android.commons.utils.contextservice.c n;
    public in.swiggy.android.analytics.interfaces.a o;
    public SharedPreferences p;
    public in.swiggy.android.repositories.interfaces.b q;
    public dagger.a r;
    public a0 s;
    public in.swiggy.android.referral.landing.b t;
    public boolean x;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ l f62519k = new l();
    public final Lazy u = LazyKt.lazy(new h(this, 0));
    public final Lazy v = LazyKt.lazy(new h(this, 6));
    public final in.swiggy.android.permission.b w = new in.swiggy.android.permission.b(this, kotlin.collections.z.c("android.permission.READ_CONTACTS"));
    public final j y = new j(this, 4);
    public final i z = new i(this, 2);
    public final h A = new h(this, 7);
    public final i B = new i(this, 3);
    public final i C = new i(this, 4);
    public final i D = new i(this, 5);
    public final h G = new h(this, 5);
    public final j H = new j(this, 0);

    static {
        kotlin.jvm.internal.q.a(ReferralActivity.class).f();
    }

    public ReferralActivity() {
        int i2 = 1;
        this.E = new j(this, i2);
        this.F = new h(this, i2);
    }

    public final a0 C0() {
        a0 a0Var = this.s;
        if (a0Var != null) {
            return a0Var;
        }
        Intrinsics.l("referralViewModel");
        throw null;
    }

    public final void D0(String str) {
        com.facebook.appevents.iap.t.s(LifecycleOwnerKt.getLifecycleScope(this), new ReferralActivity$openShareDialog$debounceScope$1(this)).invoke(str);
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C0().x4((String) this.v.getF87262a());
        C0().S3().observe(this, new in.swiggy.android.imOverlay.ui.c(7, new i(this, 0)));
        SharedPreferences sharedPreferences = this.p;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        j jVar = new j(this, 3);
        in.swiggy.android.permission.b bVar = this.w;
        bVar.getClass();
        this.f62519k.a(this, sharedPreferences, bVar, jVar);
        in.swiggy.android.accounts.utils.b.i(this, Transition.RIGHT_IN_RIGHT_OUT);
        in.swiggy.android.widget.grid.rxcards.view.di.b.i0(this, true);
        a0 a0VarC0 = C0();
        in.swiggy.android.analytics.interfaces.a aVar = this.o;
        if (aVar == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        a0VarC0.q4(aVar);
        this.y.invoke(Boolean.valueOf(C0().s4()), Boolean.FALSE);
        androidx.activity.compose.m.a(this, new androidx.compose.runtime.internal.f(new j(this, 2), true, 1206279317));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.f62519k.b();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (isFinishing()) {
            in.swiggy.android.accounts.utils.b.j(this, Transition.RIGHT_IN_RIGHT_OUT);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (C0().r4()) {
            C0().y4(false);
            a0.v4(C0(), false, 7);
        }
        C0().i4((String) this.v.getF87262a());
    }
}
