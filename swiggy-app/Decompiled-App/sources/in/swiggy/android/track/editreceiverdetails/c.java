package in.swiggy.android.track.editreceiverdetails;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.swiggylynx.ui.n;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.editreceiverdetails.data.EditReceiverState;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditReceiverDetailsFragment f66312a;

    public c(EditReceiverDetailsFragment editReceiverDetailsFragment) {
        this.f66312a = editReceiverDetailsFragment;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        EditReceiverState editReceiverState = (EditReceiverState) obj;
        boolean z = editReceiverState instanceof EditReceiverState.Dismiss;
        EditReceiverDetailsFragment editReceiverDetailsFragment = this.f66312a;
        if (z) {
            editReceiverDetailsFragment.dismissAllowingStateLoss();
        } else if (editReceiverState instanceof EditReceiverState.EditReceiverStateSuccess) {
            editReceiverDetailsFragment.g1 = true;
            if (editReceiverDetailsFragment.getActivity() != null && (editReceiverDetailsFragment.getActivity() instanceof TrackOrderActivity)) {
                FragmentActivity activity = editReceiverDetailsFragment.getActivity();
                activity.getClass();
                ((in.swiggy.android.track.viewmodels.b) ((TrackOrderActivity) activity).D0()).W3();
            }
        } else if (editReceiverState instanceof EditReceiverState.RedirectHelp) {
            String orderId = ((EditReceiverState.RedirectHelp) editReceiverState).getOrderId();
            editReceiverDetailsFragment.dismissAllowingStateLoss();
            FragmentActivity activity2 = editReceiverDetailsFragment.getActivity();
            if (activity2 != null) {
                l lVar = editReceiverDetailsFragment.p0;
                if (lVar == null) {
                    Intrinsics.l("webConstants");
                    throw null;
                }
                LynxData lynxData = new LynxData(androidx.camera.camera2.internal.l.o(((in.swiggy.android.feature.web.a) lVar).q, orderId), false, 0, null, null, null, false, null, 254, null);
                int requestCode = lynxData.getRequestCode();
                Intent intent = new Intent(activity2, (Class<?>) LynxActivity.class);
                intent.putExtras(new n(lynxData, false, null, null, null, null, null, 126).b());
                if (requestCode == -9) {
                    activity2.startActivity(intent, null);
                } else {
                    activity2.startActivityForResult(intent, requestCode, null);
                }
            }
        }
        return Unit.f87273a;
    }
}
