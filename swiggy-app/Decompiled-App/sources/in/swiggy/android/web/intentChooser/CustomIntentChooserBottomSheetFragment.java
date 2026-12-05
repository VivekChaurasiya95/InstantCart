package in.swiggy.android.web.intentChooser;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.h;
import in.swiggy.android.mvvm.view.bottomsheet.CustomBottomSheetDialogFragment;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/web/intentChooser/CustomIntentChooserBottomSheetFragment;", "Lin/swiggy/android/mvvm/view/bottomsheet/CustomBottomSheetDialogFragment;", "<init>", "()V", "com/facebook/appevents/ml/g", "web"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CustomIntentChooserBottomSheetFragment extends CustomBottomSheetDialogFragment {
    public static final /* synthetic */ int Y = 0;
    public in.swiggy.android.web.databinding.a W;
    public c X;

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        in.swiggy.android.web.databinding.a aVar = (in.swiggy.android.web.databinding.a) h.d(layoutInflater, in.swiggy.android.web.f.custom_intent_chooser_bottomsheet, viewGroup, false, null);
        this.W = aVar;
        c cVar = this.X;
        if (cVar == null) {
            dismissAllowingStateLoss();
        } else if (aVar != null) {
            aVar.Z(cVar);
        }
        in.swiggy.android.web.databinding.a aVar2 = this.W;
        if (aVar2 != null) {
            return aVar2.f10142e;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        c cVar = this.X;
        if (cVar != null) {
            cVar.init();
        }
    }

    public final void x1(c cVar) {
        if (this.X == null) {
            this.X = cVar;
        }
    }
}
