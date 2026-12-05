package androidx.lifecycle.viewmodel.compose;

import android.view.View;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/lifecycle/ViewModelStoreOwner;", "findDefaultViewModelStoreOwner", "(Landroidx/compose/runtime/m;I)Landroidx/lifecycle/ViewModelStoreOwner;", "lifecycle-viewmodel-compose"}, k = 2, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LocalViewModelStoreOwner_androidKt {
    public static final ViewModelStoreOwner findDefaultViewModelStoreOwner(m mVar, int i2) {
        return ViewTreeViewModelStoreOwner.get((View) ((i0) mVar).k(AndroidCompositionLocals_androidKt.f7936f));
    }
}
