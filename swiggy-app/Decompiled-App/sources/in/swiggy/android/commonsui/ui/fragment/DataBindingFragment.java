package in.swiggy.android.commonsui.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.databinding.z;
import dagger.android.support.DaggerFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u0004\b\u0001\u0010\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/commonsui/ui/fragment/DataBindingFragment;", "Landroidx/databinding/z;", "VB", "VM", "Ldagger/android/support/DaggerFragment;", "<init>", "()V", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class DataBindingFragment<VB extends z, VM> extends DaggerFragment {
    public z O;

    @Override // androidx.fragment.app.Fragment
    public final Animation onCreateAnimation(int i2, boolean z, int i3) {
        Animation animationOnCreateAnimation = super.onCreateAnimation(i2, z, i3);
        if (animationOnCreateAnimation == null && i3 != 0) {
            animationOnCreateAnimation = AnimationUtils.loadAnimation(getContext(), i3);
        }
        if (animationOnCreateAnimation != null) {
            View view = getView();
            if (view != null) {
                view.setLayerType(2, null);
            }
            animationOnCreateAnimation.setAnimationListener(new androidx.swiperefreshlayout.widget.i(this, 4));
        }
        return animationOnCreateAnimation;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        z zVarD = androidx.databinding.h.d(layoutInflater, u1(), viewGroup, false, null);
        zVarD.getClass();
        this.O = zVarD;
        t1().N(225, v1());
        return t1().f10142e;
    }

    public final z t1() {
        z zVar = this.O;
        if (zVar != null) {
            return zVar;
        }
        Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
        throw null;
    }

    public abstract int u1();

    public abstract Object v1();
}
