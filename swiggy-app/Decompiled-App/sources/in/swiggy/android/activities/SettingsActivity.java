package in.swiggy.android.activities;

import android.os.Bundle;
import androidx.compose.ui.platform.ComposeView;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.view.SwiggyToolbar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/activities/SettingsActivity;", "Lin/swiggy/android/base/activities/MvvmSwiggyBaseActivity;", "<init>", "()V", "androidx/camera/core/c", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SettingsActivity extends MvvmSwiggyBaseActivity {
    public static final /* synthetic */ int G = 0;
    public in.swiggy.android.mvvm.viewmodels.settings.d A;
    public in.swiggy.android.commonapp.databinding.j B;
    public dagger.b C;
    public in.swiggy.android.commons.utils.a D;
    public in.swiggy.android.dochatbot.databinding.b E;
    public in.swiggy.android.apputils.e F;

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final in.swiggy.android.mvvm.base.a C0() {
        if (this.A == null) {
            if (this.w == null) {
                in.swiggy.android.apputils.e eVar = this.F;
                if (eVar == null) {
                    eVar = null;
                }
                this.w = new in.swiggy.android.mvvm.services.l(this, eVar);
            }
            androidx.work.impl.model.j jVar = this.w;
            jVar.getClass();
            in.swiggy.android.mvvm.viewmodels.settings.d dVar = new in.swiggy.android.mvvm.viewmodels.settings.d((in.swiggy.android.mvvm.services.l) jVar);
            this.A = dVar;
            dagger.b bVar = this.C;
            if (bVar == null) {
                Intrinsics.l("settingsActivityViewModelMembersInjector");
                throw null;
            }
            bVar.injectMembers(dVar);
            androidx.databinding.z zVar = this.f57526l;
            in.swiggy.android.commonapp.databinding.j jVar2 = zVar instanceof in.swiggy.android.commonapp.databinding.j ? (in.swiggy.android.commonapp.databinding.j) zVar : null;
            this.B = jVar2;
            if (jVar2 != null) {
                SwiggyToolbar swiggyToolbar = jVar2.y;
                in.swiggy.android.dochatbot.databinding.b bVar2 = this.E;
                if (bVar2 == null) {
                    Intrinsics.l("titleBarFeatureFlagProvider");
                    throw null;
                }
                boolean zF = bVar2.f();
                jVar2.N(PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, Boolean.valueOf(zF));
                in.swiggy.android.mvvm.viewmodels.settings.d dVar2 = this.A;
                String strS4 = dVar2 != null ? dVar2.s4() : null;
                if (strS4 == null) {
                    strS4 = "";
                }
                androidx.appcompat.app.a supportActionBar = getSupportActionBar();
                if (supportActionBar != null) {
                    supportActionBar.o(strS4);
                }
                if (zF) {
                    jVar2.x.setTitleBarState(in.swiggy.android.utils.m.a(strS4, new t0(this, 0)));
                } else {
                    setSupportActionBar(swiggyToolbar);
                    swiggyToolbar.setNavigationOnClickListener(new h0(this, 1));
                    swiggyToolbar.setTitle(strS4);
                }
            }
        }
        in.swiggy.android.mvvm.viewmodels.settings.d dVar3 = this.A;
        dVar3.getClass();
        return dVar3;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final int D0() {
        return in.swiggy.android.commonapp.i.activity_settings;
    }

    @Override // in.swiggy.android.commoninterfaces.b
    public final String l() {
        return "settings";
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ComposeView composeView;
        super.onCreate(bundle);
        androidx.activity.u.b(this);
        in.swiggy.android.commonapp.databinding.j jVar = this.B;
        if (jVar == null || (composeView = jVar.w) == null) {
            return;
        }
        composeView.setContent(new androidx.compose.runtime.internal.f(new u0(this, 0), true, 1494615735));
    }
}
