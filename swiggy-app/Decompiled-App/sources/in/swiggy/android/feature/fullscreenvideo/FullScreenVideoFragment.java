package in.swiggy.android.feature.fullscreenvideo;

import android.os.Bundle;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.base.fragments.arch.ComponentBaseFragment;
import in.swiggy.android.t;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/feature/fullscreenvideo/FullScreenVideoFragment;", "Lin/swiggy/android/base/fragments/arch/ComponentBaseFragment;", "Lin/swiggy/android/feature/fullscreenvideo/e;", "Lin/swiggy/android/blpathways/databinding/e;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/e", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FullScreenVideoFragment extends ComponentBaseFragment<e, in.swiggy.android.blpathways.databinding.e> {
    public static final /* synthetic */ int A0 = 0;

    public FullScreenVideoFragment() {
        super(t.fragment_full_screen_video, q.a(e.class));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "FullScreenVideoFragment";
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((e) u1()).m4(getArguments());
    }
}
