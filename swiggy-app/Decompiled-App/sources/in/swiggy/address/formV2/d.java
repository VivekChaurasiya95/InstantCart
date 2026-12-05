package in.swiggy.address.formV2;

import androidx.activity.result.ActivityResult;
import in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements androidx.activity.result.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27840a;

    @Override // androidx.activity.result.a
    public final void a(Object obj) {
        ActivityResult activityResult = (ActivityResult) obj;
        switch (this.f27840a) {
            case 0:
                int i2 = AddressFormActivityV2.G;
                activityResult.getClass();
                break;
            case 1:
                int i3 = AddressFormActivityV2.G;
                activityResult.getClass();
                break;
            default:
                int i4 = EditReceiverDetailsFragment.C1;
                activityResult.getClass();
                break;
        }
    }
}
