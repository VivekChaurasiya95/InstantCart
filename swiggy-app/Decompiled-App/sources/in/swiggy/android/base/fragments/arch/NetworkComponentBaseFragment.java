package in.swiggy.android.base.fragments.arch;

import androidx.databinding.z;
import in.swiggy.android.accounts.fragment.d;
import in.swiggy.android.base.g;
import in.swiggy.android.commonsFeature.b;
import in.swiggy.android.tejas.network.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00052\u00020\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/base/fragments/arch/NetworkComponentBaseFragment;", "Lin/swiggy/android/base/g;", "VM", "Landroidx/databinding/z;", "VB", "Lin/swiggy/android/base/fragments/arch/ComponentBaseFragment;", "Lin/swiggy/android/commonsFeature/b;", "base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class NetworkComponentBaseFragment<VM extends g, VB extends z> extends ComponentBaseFragment<VM, VB> implements b {
    public final d A0;

    public NetworkComponentBaseFragment(int i2, f fVar) {
        super(i2, fVar);
        this.A0 = new d(this, 1);
    }

    public c j0() {
        return this.A0;
    }
}
