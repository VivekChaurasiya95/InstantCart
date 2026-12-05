package in.swiggy.android.foodcartcommons.fragment;

import androidx.databinding.z;
import in.swiggy.android.base.fragments.arch.ComponentBaseFragment;
import in.swiggy.android.base.g;
import in.swiggy.android.cartkit.interfaces.a;
import in.swiggy.android.customisationsheets.cart.b;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/foodcartcommons/fragment/ComponentCartFragment;", "Lin/swiggy/android/base/g;", "VM", "Landroidx/databinding/z;", "VB", "Lin/swiggy/android/base/fragments/arch/ComponentBaseFragment;", "foodcartcommons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ComponentCartFragment<VM extends g, VB extends z> extends ComponentBaseFragment<VM, VB> {
    public b A0;
    public ICartServiceProvider C0;
    public in.swiggy.android.foodcartcommons.services.b c1;

    public final a C1() {
        if (this.c1 == null) {
            b bVar = this.A0;
            if (bVar == null) {
                Intrinsics.l("localCartService");
                throw null;
            }
            String strB1 = B1();
            ICartServiceProvider iCartServiceProvider = this.C0;
            if (iCartServiceProvider == null) {
                Intrinsics.l("cartServiceProvider");
                throw null;
            }
            this.c1 = new in.swiggy.android.foodcartcommons.services.b(this, bVar, strB1, iCartServiceProvider);
        }
        in.swiggy.android.foodcartcommons.services.b bVar2 = this.c1;
        bVar2.getClass();
        return bVar2;
    }
}
