package in.swiggy.android.instamartcommons.imReels.activity;

import android.os.Build;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.fragment.app.q1;
import in.swiggy.android.commoninterfaces.c;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.commonsui.ui.utils.Transition;
import in.swiggy.android.instamartcommons.databinding.b;
import in.swiggy.android.instamartcommons.e;
import in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment;
import in.swiggy.android.instamartcommons.imReels.fragment.f;
import in.swiggy.android.instamartcommons.imReels.model.ImReelsFragmentBundle;
import in.swiggy.android.mvvm.g;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamartcommons/imReels/activity/ImReelsActivity;", "Lin/swiggy/android/commonsui/ui/arch/BaseMvvmActivity;", "Lin/swiggy/android/instamartcommons/imReels/activity/a;", "Lin/swiggy/android/instamartcommons/databinding/b;", "Lin/swiggy/android/commoninterfaces/c;", "<init>", "()V", "instamart-commons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ImReelsActivity extends BaseMvvmActivity<a, b> implements c {
    public dagger.a v;
    public dagger.a w;

    public ImReelsActivity() {
        super(e.activity_im_reels, q.a(a.class));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.commonsui.interfaces.a
    public final in.swiggy.android.commonsui.rv.c D() {
        dagger.a aVar = this.v;
        if (aVar == null) {
            Intrinsics.l("customRecyclerViewPoolHandler");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        return (in.swiggy.android.commonsui.rv.c) obj;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity
    public final /* bridge */ /* synthetic */ Transition O0() {
        return null;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, android.app.Activity, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            in.swiggy.android.accounts.utils.b.w(this, ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) K0().get())).u());
        } catch (Exception unused) {
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        Bundle arguments;
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras == null || (string = extras.getString("reels.landing_reel_id")) == null) {
            string = "";
        }
        Bundle extras2 = getIntent().getExtras();
        Serializable serializable = extras2 != null ? extras2.getSerializable("parentData") : null;
        ImReelsFragmentBundle imReelsFragmentBundle = new ImReelsFragmentBundle(string, serializable instanceof ArrayList ? (ArrayList) serializable : null);
        FrameLayout frameLayout = ((b) C0()).w;
        q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        int id = frameLayout.getId();
        ImReelsFragment.b2.getClass();
        ImReelsFragment imReelsFragmentA = f.a(imReelsFragmentBundle);
        Bundle extras3 = getIntent().getExtras();
        if (extras3 != null && (arguments = imReelsFragmentA.getArguments()) != null) {
            arguments.putAll(extras3);
        }
        q1VarBeginTransaction.j(id, imReelsFragmentA, null);
        ((androidx.fragment.app.a) q1VarBeginTransaction).p(false);
        com.facebook.appevents.c.b0(getWindow(), false);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        if (Build.VERSION.SDK_INT >= 29) {
            getWindow().setNavigationBarContrastEnforced(false);
            getWindow().setStatusBarContrastEnforced(false);
        }
        dagger.a aVar = this.v;
        if (aVar == null) {
            Intrinsics.l("customRecyclerViewPoolHandler");
            throw null;
        }
        in.swiggy.android.commonsui.rv.c cVar = (in.swiggy.android.commonsui.rv.c) aVar.get();
        dagger.a aVar2 = this.w;
        if (aVar2 != null) {
            cVar.e((HashMap) ((g) aVar2.get()).f57543g.getF87262a());
        } else {
            Intrinsics.l("swiggyPreFetchViewProvidersV2");
            throw null;
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        dagger.a aVar = this.v;
        if (aVar != null) {
            ((in.swiggy.android.commonsui.rv.c) aVar.get()).a();
        } else {
            Intrinsics.l("customRecyclerViewPoolHandler");
            throw null;
        }
    }

    @Override // in.swiggy.android.commoninterfaces.c
    public final String s() {
        return "instamart-reels";
    }
}
