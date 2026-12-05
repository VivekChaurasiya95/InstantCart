package in.swiggy.android.feature.kycDownloader;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.LifecycleOwnerKt;
import dagger.android.support.DaggerDialogFragment;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.track.o;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/feature/kycDownloader/KycDownloaderBottomSheetFragment;", "Ldagger/android/support/DaggerDialogFragment;", "<init>", "()V", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class KycDownloaderBottomSheetFragment extends DaggerDialogFragment {
    public javax.inject.a O;
    public final Lazy P;
    public final Lazy Q;
    public final Lazy R;

    public KycDownloaderBottomSheetFragment() {
        j jVar = new j(this, q.a(l.class), this);
        Lazy lazy = p.f32020a;
        this.P = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) jVar);
        this.Q = LazyKt.lazy(new h(this, 1));
        this.R = LazyKt.lazy(new h(this, 2));
    }

    public static Unit u1(KycDownloaderBottomSheetFragment kycDownloaderBottomSheetFragment) {
        super.onStart();
        return Unit.f87273a;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void dismissAllowingStateLoss() {
        ((com.google.android.play.core.splitinstall.a) this.R.getF87262a()).d(v1().J3());
        super.dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, o.BottomSheetDialogStyle);
        ((com.google.android.play.core.splitinstall.a) this.R.getF87262a()).a(v1().J3());
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        w1();
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new KycDownloaderBottomSheetFragment$observeFlows$1(this, null), 3);
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(new androidx.compose.runtime.internal.f(new i(this, 0), true, 1935638974));
        return composeView;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        in.swiggy.android.dodineoutwidgets.di.a.r(this, new h(this, 0));
    }

    public final l v1() {
        return (l) this.P.getF87262a();
    }

    public final void w1() {
        v1().K3("triggered");
        v1().L3();
        in.swiggy.android.widget.compact.item.compose.factory.j jVarD = in.swiggy.android.widget.compact.item.v2.compose.factory.j.D();
        jVarD.b();
        ((com.google.android.play.core.splitinstall.a) this.R.getF87262a()).b(jVarD.f()).g(new in.swiggy.android.feature.collection.compose.d(new in.swiggy.android.dodigitalmenu.navigator.b(this, 22), 12)).d(new in.swiggy.android.feature.collection.compose.d(this, 13));
    }
}
