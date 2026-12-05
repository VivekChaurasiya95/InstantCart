package in.swiggy.android.dosplitbill.ui;

import androidx.activity.d0;
import androidx.lifecycle.LifecycleOwnerKt;
import java.util.List;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ContactPickerActivity f47354a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ContactPickerActivity contactPickerActivity) {
        super(true);
        this.f47354a = contactPickerActivity;
    }

    @Override // androidx.activity.d0
    public final void handleOnBackPressed() {
        int i2 = ContactPickerActivity.f47342m;
        ContactPickerActivity contactPickerActivity = this.f47354a;
        List listR3 = contactPickerActivity.C0().R3();
        if (listR3.isEmpty()) {
            contactPickerActivity.finish();
        } else {
            n.w(LifecycleOwnerKt.getLifecycleScope(contactPickerActivity), null, null, new ContactPickerActivity$returnResult$1(contactPickerActivity, listR3, null), 3);
        }
    }
}
