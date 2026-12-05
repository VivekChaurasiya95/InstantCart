package in.swiggy.android.dosplitbill.ui;

import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import androidx.activity.compose.m;
import androidx.appcompat.app.v;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.lifecycle.LifecycleOwnerKt;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.customisationsheets.sheets.viewmodels.h;
import in.swiggy.android.dls.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lin/swiggy/android/dosplitbill/ui/ContactPickerActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "<init>", "()V", "Lin/swiggy/android/dosplitbill/presentation/mvi/j;", "state", "do-split-bill"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ContactPickerActivity extends DaggerAppCompatActivity {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f47342m = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.dosplitbill.presentation.viewmodel.a f47343k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d0 f47344l;

    public final in.swiggy.android.dosplitbill.presentation.viewmodel.a C0() {
        in.swiggy.android.dosplitbill.presentation.viewmodel.a aVar = this.f47343k;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("viewModel");
        throw null;
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        com.facebook.appevents.cloudbridge.c m2Var;
        super.onCreate(bundle);
        d0 d0Var = this.f47344l;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        setTheme(d0Var.b());
        d0 d0Var2 = this.f47344l;
        if (d0Var2 == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        boolean zI = d0Var2.i();
        int iG0 = in.swiggy.android.feature.logout.a.g0(this, f.colorBackgroundPrimary);
        in.swiggy.android.widget.grid.rxcards.view.di.b.A(iG0, this);
        in.swiggy.android.widget.grid.rxcards.view.di.b.d0(iG0, this);
        Window window = getWindow();
        v vVar = new v(getWindow().getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35) {
            m2Var = new o2(window, vVar);
        } else if (i2 >= 30) {
            m2Var = new n2(window, vVar);
        } else {
            m2Var = i2 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
        }
        m2Var.Y(!zI);
        String stringExtra = getIntent().getStringExtra("split_bill_title");
        String str = stringExtra == null ? "" : stringExtra;
        String stringExtra2 = getIntent().getStringExtra("split_bill_cta_text");
        C0().S3(str, stringExtra2 == null ? "" : stringExtra2, getIntent().getIntExtra("split_bill_max_selection", -1), getIntent().getStringExtra("split_bill_pre_selected"), getIntent().getBooleanExtra("split_bill_multi_select", true));
        C0().T3(in.swiggy.android.dosplitbill.presentation.mvi.b.f47285a);
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new ContactPickerActivity$observeSideEffects$1(this, null), 3);
        getOnBackPressedDispatcher().b(new e(this), this);
        d0 d0Var3 = this.f47344l;
        if (d0Var3 != null) {
            m.a(this, new androidx.compose.runtime.internal.f(new h(10, d0.a(d0Var3), this), true, 47238120));
        } else {
            Intrinsics.l("themeManager");
            throw null;
        }
    }
}
