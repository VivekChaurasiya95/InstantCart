package in.swiggy.android.nux.loginlimit;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.databinding.z;
import androidx.work.impl.model.j;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.view.SwiggyToolbar;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/nux/loginlimit/LoginLimitErrorActivity;", "Lin/swiggy/android/base/activities/MvvmSwiggyBaseActivity;", "<init>", "()V", "in/swiggy/android/feature/egregiouscart/d", "nux"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LoginLimitErrorActivity extends MvvmSwiggyBaseActivity {
    public static final /* synthetic */ int J = 0;
    public f A;
    public in.swiggy.android.nux.databinding.c B;
    public String C;
    public String D;
    public final io.reactivex.disposables.a E = new io.reactivex.disposables.a();
    public dagger.b F;
    public dagger.b G;
    public io.reactivex.processors.c H;
    public in.swiggy.android.commonapp.navigator.d I;

    /* JADX INFO: renamed from: in.swiggy.android.nux.loginlimit.LoginLimitErrorActivity$onBackPressed$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public AnonymousClass1(LoginLimitErrorActivity loginLimitErrorActivity) {
            super(1, loginLimitErrorActivity, LoginLimitErrorActivity.class, "postLogout", "postLogout(Z)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            LoginLimitErrorActivity.K0((LoginLimitErrorActivity) this.receiver, ((Boolean) obj).booleanValue());
            return Unit.f87273a;
        }
    }

    public static final void K0(LoginLimitErrorActivity loginLimitErrorActivity, boolean z) {
        if (x.q(loginLimitErrorActivity.C, "onBoarding", false)) {
            androidx.compose.ui.unit.a.s(loginLimitErrorActivity.p, "nuxLocationSetupInProgress");
        }
        f fVar = loginLimitErrorActivity.A;
        if (fVar != null) {
            fVar.r4(false);
        }
        if (x.q(loginLimitErrorActivity.C, "home", false)) {
            Intent intent = new Intent();
            if (z) {
                intent.putExtra("navigateToAccount", true);
            } else {
                intent.putExtra("navigateToAccount", false);
            }
            loginLimitErrorActivity.setResult(0, intent);
        } else {
            loginLimitErrorActivity.setResult(0);
        }
        loginLimitErrorActivity.finish();
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final in.swiggy.android.mvvm.base.a C0() {
        if (this.A == null) {
            if (this.w == null) {
                i iVar = new i(this);
                this.w = iVar;
                dagger.b bVar = this.G;
                if (bVar == null) {
                    Intrinsics.l("loginLimitErrorServiceMembersInjector");
                    throw null;
                }
                bVar.injectMembers(iVar);
            }
            j jVar = this.w;
            jVar.getClass();
            f fVar = new f((i) jVar);
            this.A = fVar;
            dagger.b bVar2 = this.F;
            if (bVar2 == null) {
                Intrinsics.l("loginLimitErrorActivityViewModelMembersInjector");
                throw null;
            }
            bVar2.injectMembers(fVar);
            z zVar = this.f57526l;
            in.swiggy.android.nux.databinding.c cVar = zVar instanceof in.swiggy.android.nux.databinding.c ? (in.swiggy.android.nux.databinding.c) zVar : null;
            this.B = cVar;
            if (cVar != null) {
                SwiggyToolbar swiggyToolbar = cVar.x;
                setSupportActionBar(swiggyToolbar);
                swiggyToolbar.setTitle(getString(in.swiggy.android.nux_kit.c.title_activity_login_limit_exceeded));
                swiggyToolbar.setTitleAllCaps(false);
                swiggyToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.nux.loginlimit.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        LoginLimitErrorActivity loginLimitErrorActivity = this.f60622a;
                        loginLimitErrorActivity.E.dispose();
                        io.reactivex.processors.c cVar2 = loginLimitErrorActivity.H;
                        if (cVar2 == null) {
                            Intrinsics.l("limitErrorProcessor");
                            throw null;
                        }
                        cVar2.t(2);
                        f fVar2 = loginLimitErrorActivity.A;
                        if (fVar2 != null) {
                            fVar2.p4(new LoginLimitErrorActivity$setUpToolBar$1$1$1(1, loginLimitErrorActivity, LoginLimitErrorActivity.class, "postLogout", "postLogout(Z)V", 0), true, false);
                        }
                    }
                });
            }
        }
        f fVar2 = this.A;
        fVar2.getClass();
        return fVar2;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final int D0() {
        return in.swiggy.android.nux.g.activity_login_limit_error;
    }

    @Override // in.swiggy.android.commoninterfaces.b
    public final String l() {
        return "login_limit-error_page";
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        f fVar;
        super.onActivityResult(i2, i3, intent);
        if (i2 == 9 && i3 == -1 && intent != null && intent.hasExtra("isBreachResolved") && intent.hasExtra("isCurrentDeviceLoggedOut")) {
            boolean zE = Intrinsics.e(intent.getStringExtra("isBreachResolved"), "true");
            boolean zE2 = Intrinsics.e(intent.getStringExtra("isCurrentDeviceLoggedOut"), "true");
            if (!zE) {
                if (!zE2 || (fVar = this.A) == null) {
                    return;
                }
                fVar.p4(new LoginLimitErrorActivity$onActivityResult$1$2(this), false, false);
                return;
            }
            if (zE2) {
                f fVar2 = this.A;
                if (fVar2 != null) {
                    fVar2.p4(new LoginLimitErrorActivity$onActivityResult$1$1(this), false, false);
                }
            } else {
                setResult(-1);
                finish();
            }
            f fVar3 = this.A;
            if (fVar3 != null) {
                fVar3.r4(false);
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        this.E.dispose();
        io.reactivex.processors.c cVar = this.H;
        if (cVar == null) {
            Intrinsics.l("limitErrorProcessor");
            throw null;
        }
        cVar.t(2);
        f fVar = this.A;
        if (fVar != null) {
            fVar.q4("click-back-physicalbutton-logout-devicelimit", "back button logout");
        }
        f fVar2 = this.A;
        if (fVar2 != null) {
            fVar2.p4(new AnonymousClass1(this), false, false);
        }
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ComposeView composeView;
        super.onCreate(bundle);
        if (this.I == null) {
            Intrinsics.l("chatBubbleHelper");
            throw null;
        }
        in.swiggy.android.commonapp.navigator.d.P(true);
        io.reactivex.processors.c cVar = this.H;
        if (cVar == null) {
            Intrinsics.l("limitErrorProcessor");
            throw null;
        }
        final a aVar = new a(this);
        this.E.b(cVar.k(new io.reactivex.functions.b() { // from class: in.swiggy.android.nux.loginlimit.b
            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                int i2 = LoginLimitErrorActivity.J;
                aVar.invoke(obj);
            }
        }));
        if (getIntent().hasExtra("source_screen")) {
            this.C = getIntent().getStringExtra("source_screen");
            this.D = getIntent().getStringExtra("swiggy_one_device_limit");
        }
        if (x.q(this.C, "onBoarding", false)) {
            this.p.edit().putBoolean("nuxLocationSetupInProgress", true).apply();
        }
        SharedPreferences sharedPreferences = in.swiggy.android.feature.logout.a.f49546d;
        String string = sharedPreferences != null ? sharedPreferences.getString("abuse_breach_strings_map", "{  \"title\": \"Uh oh, login limit exceeded!\",\n  \"subtitle\": \"Swiggy One can be used only on <b>%s device</b> at a time. To continue enjoying your benefits, logout from additional devices.\",\n  \"primary_cta_text\": \"Manage devices\",\n  \"secondary_cta_text\": \"Logout from this device\",\n  \"policy_link\": \"https://www.swiggy.com/terms-and-conditions\"\n}") : null;
        JSONObject jSONObject = string != null ? new JSONObject(string) : null;
        String strOptString = jSONObject != null ? jSONObject.optString(EntityTileTextContainer.TITLE) : null;
        String strOptString2 = jSONObject != null ? jSONObject.optString("subtitle") : null;
        String str = strOptString2 != null ? String.format(strOptString2, Arrays.copyOf(new Object[]{this.D}, 1)) : null;
        String strOptString3 = jSONObject != null ? jSONObject.optString("primary_cta_text") : null;
        String strOptString4 = jSONObject != null ? jSONObject.optString("secondary_cta_text") : null;
        in.swiggy.android.nux.databinding.c cVar2 = this.B;
        if (cVar2 == null || (composeView = cVar2.w) == null) {
            return;
        }
        composeView.setViewCompositionStrategy(n2.f8101a);
        composeView.setContent(new androidx.compose.runtime.internal.f(new c(this, strOptString, str, strOptString3, strOptString4, 0), true, 685050477));
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        if (this.I == null) {
            Intrinsics.l("chatBubbleHelper");
            throw null;
        }
        in.swiggy.android.commonapp.navigator.d.P(false);
        super.onDestroy();
        this.E.dispose();
    }
}
