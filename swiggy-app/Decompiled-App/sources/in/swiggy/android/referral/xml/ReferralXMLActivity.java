package in.swiggy.android.referral.xml;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.compose.ui.graphics.i0;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.commonsui.ui.utils.Transition;
import in.swiggy.android.composer.feature.referral.data.n0;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.feature.rating.sampling.ui.e;
import in.swiggy.android.referral.a0;
import in.swiggy.android.referral.l;
import in.swiggy.android.referral.xml.views.ReferralTopBarView;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/referral/xml/ReferralXMLActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "", "<init>", "()V", CTAData.TYPE_REFERRAL}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ReferralXMLActivity extends DaggerAppCompatActivity {
    public static final /* synthetic */ int F = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.commoninterfaces.d f62677l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f62678m;
    public in.swiggy.android.analytics.interfaces.a n;
    public SharedPreferences o;
    public in.swiggy.android.repositories.interfaces.b p;
    public dagger.a q;
    public a0 r;
    public in.swiggy.android.referral.databinding.a s;
    public boolean w;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ l f62676k = new l();
    public final Lazy t = LazyKt.lazy(new c(this, 3));
    public final Lazy u = LazyKt.lazy(new c(this, 4));
    public final in.swiggy.android.permission.b v = new in.swiggy.android.permission.b(this, z.c("android.permission.READ_CONTACTS"));
    public n0 x = new n0("", ThemeColorMode.TOING, in.swiggy.android.composer.theme.colors.a.a().e());
    public final in.swiggy.android.referral.xml.models.d y = new in.swiggy.android.referral.xml.models.d();
    public final Lazy z = LazyKt.lazy(new c(this, 0));
    public final b A = new b(this, 1);
    public final c B = new c(this, 5);
    public final c C = new c(this, 6);
    public final c D = new c(this, 7);
    public final a E = new a(this, 2);

    public final a0 C0() {
        a0 a0Var = this.r;
        if (a0Var != null) {
            return a0Var;
        }
        Intrinsics.l("referralViewModel");
        throw null;
    }

    public final void D0(boolean z) {
        in.swiggy.android.widget.grid.rxcards.view.di.b.A(z ? i0.o(in.swiggy.android.composer.theme.colors.a.a().e()) : 0, this);
        in.swiggy.android.widget.grid.rxcards.view.di.b.g0(this, z);
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        setTheme(q.Theme_Swiggy_Storefront_Toing);
        super.onCreate(bundle);
        in.swiggy.android.referral.databinding.a aVarZ = in.swiggy.android.referral.databinding.a.Z(getLayoutInflater());
        aVarZ.getClass();
        this.s = aVarZ;
        setContentView(aVarZ.f10142e);
        in.swiggy.android.referral.databinding.a aVar = this.s;
        if (aVar == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        aVar.J(this);
        C0().x4((String) this.u.getF87262a());
        int iIntValue = ((Integer) this.t.getF87262a()).intValue() + ((int) (20.0f * getResources().getDisplayMetrics().density));
        in.swiggy.android.referral.databinding.a aVar2 = this.s;
        if (aVar2 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        ReferralTopBarView referralTopBarView = aVar2.A;
        referralTopBarView.getClass();
        e eVar = new e(iIntValue, referralTopBarView, new c(this, 8), new a(this, 1));
        in.swiggy.android.referral.xml.models.d dVar = this.y;
        dVar.a(eVar);
        in.swiggy.android.referral.databinding.a aVar3 = this.s;
        if (aVar3 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        aVar3.a0(dVar);
        in.swiggy.android.accounts.utils.b.i(this, Transition.RIGHT_IN_RIGHT_OUT);
        in.swiggy.android.widget.grid.rxcards.view.di.b.i0(this, true);
        a0 a0VarC0 = C0();
        in.swiggy.android.analytics.interfaces.a aVar4 = this.n;
        if (aVar4 == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        a0VarC0.q4(aVar4);
        this.A.invoke(Boolean.valueOf(C0().s4()), Boolean.FALSE);
        SharedPreferences sharedPreferences = this.o;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        int i2 = 0;
        b bVar = new b(this, i2);
        in.swiggy.android.permission.b bVar2 = this.v;
        bVar2.getClass();
        this.f62676k.a(this, sharedPreferences, bVar2, bVar);
        C0().S3().observe(this, new in.swiggy.android.imOverlay.ui.c(9, new a(this, i2)));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        in.swiggy.android.referral.databinding.a aVar = this.s;
        if (aVar == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        aVar.x.p();
        in.swiggy.android.referral.databinding.a aVar2 = this.s;
        if (aVar2 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        aVar2.w.setDataModel(null);
        this.f62676k.b();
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
        C0().i4((String) this.u.getF87262a());
    }
}
