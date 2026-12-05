package in.swiggy.android.feature.collection;

import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.dagger.j9;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lin/swiggy/android/feature/collection/CollectionExitCaptiveDialog;", "Lin/swiggy/android/commonsui/ui/fragment/CustomDialogV4;", "Lin/swiggy/android/mvvm/injection/a;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CollectionExitCaptiveDialog extends CustomDialogV4 implements in.swiggy.android.mvvm.injection.a {
    public j9 V;

    @Override // in.swiggy.android.mvvm.injection.a
    /* JADX INFO: renamed from: c0, reason: from getter */
    public final j9 getV() {
        return this.V;
    }

    @Override // in.swiggy.android.mvvm.injection.a
    public final void f1(j9 j9Var) {
        this.V = j9Var;
    }
}
