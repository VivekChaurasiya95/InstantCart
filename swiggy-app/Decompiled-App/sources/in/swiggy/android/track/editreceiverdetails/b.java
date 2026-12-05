package in.swiggy.android.track.editreceiverdetails;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66311a;
    public final /* synthetic */ EditReceiverDetailsFragment b;

    public /* synthetic */ b(EditReceiverDetailsFragment editReceiverDetailsFragment, int i2) {
        this.f66311a = i2;
        this.b = editReceiverDetailsFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Intent intent;
        int i2 = this.f66311a;
        EditReceiverDetailsFragment editReceiverDetailsFragment = this.b;
        switch (i2) {
            case 0:
                int i3 = EditReceiverDetailsFragment.C1;
                return new in.swiggy.android.track.editreceiverdetails.handlers.a((in.swiggy.android.track.editreceiverdetails.viewmodel.b) editReceiverDetailsFragment.v1());
            case 1:
                int i4 = EditReceiverDetailsFragment.C1;
                ((in.swiggy.android.track.editreceiverdetails.viewmodel.b) editReceiverDetailsFragment.v1()).S3();
                return Unit.f87273a;
            default:
                int i5 = EditReceiverDetailsFragment.C1;
                try {
                    intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    FragmentActivity activity = editReceiverDetailsFragment.getActivity();
                    intent.setData(Uri.parse("package:" + (activity != null ? activity.getPackageName() : null)));
                    break;
                } catch (ActivityNotFoundException unused) {
                    intent = new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS");
                }
                editReceiverDetailsFragment.A1.a(intent);
                ((in.swiggy.android.track.editreceiverdetails.viewmodel.b) editReceiverDetailsFragment.v1()).S3();
                return Unit.f87273a;
        }
    }
}
