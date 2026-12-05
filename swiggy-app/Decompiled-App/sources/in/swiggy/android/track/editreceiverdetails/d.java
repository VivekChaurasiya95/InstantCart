package in.swiggy.android.track.editreceiverdetails;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.provider.ContactsContract;
import android.view.View;
import androidx.work.impl.model.p;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.dls.g;
import in.swiggy.android.track.editreceiverdetails.data.EditReceiverActionEvent;
import in.swiggy.dls.componentkit.f;
import in.swiggy.dls.componentkit.snackbar.datamodels.e;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditReceiverDetailsFragment f66313a;

    public d(EditReceiverDetailsFragment editReceiverDetailsFragment) {
        this.f66313a = editReceiverDetailsFragment;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        EditReceiverActionEvent editReceiverActionEvent = (EditReceiverActionEvent) obj;
        boolean zE = Intrinsics.e(editReceiverActionEvent, EditReceiverActionEvent.PickPhoneContact.INSTANCE);
        EditReceiverDetailsFragment editReceiverDetailsFragment = this.f66313a;
        if (zE) {
            editReceiverDetailsFragment.y1.a(new Intent("android.intent.action.PICK", ContactsContract.CommonDataKinds.Phone.CONTENT_URI));
        } else {
            if (!(editReceiverActionEvent instanceof EditReceiverActionEvent.ShowSnackBar)) {
                p.j();
                return null;
            }
            String message = ((EditReceiverActionEvent.ShowSnackBar) editReceiverActionEvent).getMessage();
            int i2 = EditReceiverDetailsFragment.C1;
            Context f30397e = editReceiverDetailsFragment.getF30397e();
            if (f30397e != null) {
                Drawable drawable = f30397e.getDrawable(f.ic_warning_triangle_filled);
                if (drawable != null) {
                    drawable.setTint(f30397e.getColor(g.red1));
                } else {
                    drawable = null;
                }
                in.swiggy.dls.componentkit.snackbar.datamodels.g gVar = new in.swiggy.dls.componentkit.snackbar.datamodels.g(message, (e) (drawable != null ? new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawable, new in.swiggy.android.tejas.im.feature.model.localinstamartitem.a(25)) : null), (e) null, UIConstant.DOUBLE_CLICK_TIME_INTERVAL, false, (in.swiggy.android.dls.a) null, 84);
                in.swiggy.dls.componentkit.snackbar.helpers.e eVar = editReceiverDetailsFragment.c1;
                if (eVar != null) {
                    eVar.b();
                }
                View viewRequireView = editReceiverDetailsFragment.requireView();
                viewRequireView.getClass();
                in.swiggy.dls.componentkit.snackbar.helpers.e eVarE = in.swiggy.dls.componentkit.snackbar.helpers.c.e(viewRequireView, gVar, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 28);
                editReceiverDetailsFragment.c1 = eVarE;
                eVarE.c();
            }
        }
        return Unit.f87273a;
    }
}
