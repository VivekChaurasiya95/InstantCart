package in.swiggy.android.dosplitbill.ui;

import android.app.Activity;
import android.view.WindowManager;
import android.widget.Toast;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.work.impl.model.p;
import in.swiggy.android.dosplitbill.presentation.mvi.g;
import in.swiggy.android.dosplitbill.presentation.mvi.i;
import java.util.List;
import kotlin.Unit;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ContactPickerActivity f47353a;

    public d(ContactPickerActivity contactPickerActivity) {
        this.f47353a = contactPickerActivity;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        i iVar = (i) obj;
        boolean z = iVar instanceof g;
        ContactPickerActivity contactPickerActivity = this.f47353a;
        if (z) {
            List list = ((g) iVar).f47289a;
            int i2 = ContactPickerActivity.f47342m;
            n.w(LifecycleOwnerKt.getLifecycleScope(contactPickerActivity), null, null, new ContactPickerActivity$returnResult$1(contactPickerActivity, list, null), 3);
        } else {
            if (!(iVar instanceof in.swiggy.android.dosplitbill.presentation.mvi.h)) {
                p.j();
                return null;
            }
            int i3 = in.swiggy.android.dosplitbill.b.max_contacts_selection_reached;
            Activity activityQ = com.facebook.appevents.internal.e.q(contactPickerActivity);
            if (activityQ == null || (!activityQ.isFinishing() && !activityQ.isDestroyed())) {
                Toast toastMakeText = Toast.makeText(contactPickerActivity.getApplicationContext(), i3, 0);
                toastMakeText.getClass();
                try {
                    toastMakeText.show();
                } catch (WindowManager.BadTokenException | IllegalStateException unused) {
                }
            }
        }
        return Unit.f87273a;
    }
}
