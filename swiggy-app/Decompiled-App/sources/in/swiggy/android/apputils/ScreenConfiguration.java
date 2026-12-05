package in.swiggy.android.apputils;

import android.os.Parcelable;
import in.swiggy.android.addresskit.models.AddressFormConfiguration;
import in.swiggy.android.addresskit.models.AddressFormFocusField;
import in.swiggy.android.addresskit.models.SearchedLocationUiDataConfiguration;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001\u0082\u0001\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/apputils/ScreenConfiguration;", "Landroid/os/Parcelable;", "Lin/swiggy/android/apputils/AddressSingleStepConfiguration;", "Lin/swiggy/android/apputils/AddressTwoStepScreen1Configuration;", "Lin/swiggy/android/apputils/AddressTwoStepScreen2Configuration;", "Lin/swiggy/android/apputils/DummyMapAddressConfiguration;", "Lin/swiggy/android/apputils/EditAddressFormFieldsConfig;", "Lin/swiggy/android/apputils/OFOAddressFormFieldsConfig;", "Lin/swiggy/android/apputils/PickLocationConfiguration;", "apputils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ScreenConfiguration implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AddressFormConfiguration f30257a = new AddressFormConfiguration(false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 16383, null);

    /* JADX INFO: renamed from: a, reason: from getter */
    public AddressFormConfiguration getF30257a() {
        return this.f30257a;
    }

    /* JADX INFO: renamed from: b */
    public abstract String getF30221f();

    public abstract boolean c();

    public AddressFormFocusField e() {
        return null;
    }

    /* JADX INFO: renamed from: f */
    public abstract SearchedLocationUiDataConfiguration getF30222g();

    /* JADX INFO: renamed from: g */
    public abstract boolean getF30228m();

    /* JADX INFO: renamed from: h */
    public abstract boolean getF30227l();

    /* JADX INFO: renamed from: i */
    public abstract String getF30220e();

    /* JADX INFO: renamed from: j */
    public abstract boolean getF30218c();

    public abstract boolean l();
}
