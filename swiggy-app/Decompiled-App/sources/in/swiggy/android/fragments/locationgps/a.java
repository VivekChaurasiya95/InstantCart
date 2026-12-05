package in.swiggy.android.fragments.locationgps;

import com.facebook.appevents.cloudbridge.c;
import in.swiggy.android.commonapp.navigator.e;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51431a;
    public final /* synthetic */ LocationGPSHalfcardFragment b;

    public /* synthetic */ a(LocationGPSHalfcardFragment locationGPSHalfcardFragment, int i2) {
        this.f51431a = i2;
        this.b = locationGPSHalfcardFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f51431a;
        LocationGPSHalfcardFragment locationGPSHalfcardFragment = this.b;
        switch (i2) {
            case 0:
                e eVar = LocationGPSHalfcardFragment.c2;
                locationGPSHalfcardFragment.getParentFragmentManager().setFragmentResult("LocationGPSHalfcardFragment", c.g(new Pair("ACTION_TYPE", locationGPSHalfcardFragment.M1().f57178d)));
                break;
            default:
                e eVar2 = LocationGPSHalfcardFragment.c2;
                locationGPSHalfcardFragment.getParentFragmentManager().setFragmentResult("LocationGPSHalfcardFragment", c.g(new Pair("ACTION_TYPE", locationGPSHalfcardFragment.M1().f57179e)));
                break;
        }
        return Unit.f87273a;
    }
}
