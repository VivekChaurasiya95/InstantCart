package in.swiggy.android.dash.photosdetailbottomsheet;

import in.swiggy.android.commonsui.ui.fragment.BottomsheetFragment;
import in.swiggy.android.dash.databinding.e;
import in.swiggy.android.dash.i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/dash/photosdetailbottomsheet/PhotosDetailFragment;", "Lin/swiggy/android/commonsui/ui/fragment/BottomsheetFragment;", "Lin/swiggy/android/dash/databinding/e;", "Lin/swiggy/android/dash/photosdetailbottomsheet/b;", "<init>", "()V", "dash"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PhotosDetailFragment extends BottomsheetFragment<e, b> {
    public b T;

    @Override // in.swiggy.android.commonsui.ui.fragment.DataBindingFragment
    public final int u1() {
        return i.fragment_photos_detail;
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.DataBindingFragment
    public final Object v1() {
        b bVar = this.T;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("photosDetailFragmentViewModel");
        throw null;
    }
}
