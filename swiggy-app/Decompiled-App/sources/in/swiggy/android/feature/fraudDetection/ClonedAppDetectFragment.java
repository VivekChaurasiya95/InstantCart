package in.swiggy.android.feature.fraudDetection;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.f;
import androidx.compose.ui.platform.ComposeView;
import dagger.android.support.DaggerFragment;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.p;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/feature/fraudDetection/ClonedAppDetectFragment;", "Ldagger/android/support/DaggerFragment;", "<init>", "()V", "in/swiggy/android/nux/loginlimit/h", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ClonedAppDetectFragment extends DaggerFragment {
    public com.bureau.backendconfig.di.c O;
    public in.swiggy.android.commons.utils.a P;
    public dagger.a Q;
    public IFeatureFlags R;
    public final Lazy S;

    public ClonedAppDetectFragment() {
        d dVar = new d(this, q.a(e.class), this);
        Lazy lazy = p.f32020a;
        this.S = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) dVar);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        e eVar = (e) this.S.getF87262a();
        Bundle arguments = getArguments();
        int i2 = arguments != null ? arguments.getInt("cloned_app_status_code") : 10;
        Bundle arguments2 = getArguments();
        Double dValueOf = arguments2 != null ? Double.valueOf(arguments2.getDouble(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE)) : null;
        Bundle arguments3 = getArguments();
        eVar.J3(i2, dValueOf, arguments3 != null ? Double.valueOf(arguments3.getDouble(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE)) : null);
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(new f(new a(this, composeView, 0), true, -172698839));
        return composeView;
    }
}
