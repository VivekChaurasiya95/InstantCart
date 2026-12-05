package in.swiggy.android.instamart.databinding;

import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.instamart.imapplauncher.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53522a;
    public d b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f53522a) {
            case 0:
                this.b.b();
                break;
            case 1:
                MutableLiveData mutableLiveData = this.b.f53962f;
                in.swiggy.android.instamart.imapplauncher.a aVar = new in.swiggy.android.instamart.imapplauncher.a(false, "dimiss_cta");
                if (!Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                    if (mutableLiveData != null) {
                        mutableLiveData.postValue(aVar);
                    }
                } else if (mutableLiveData != null) {
                    mutableLiveData.setValue(aVar);
                }
                break;
            case 2:
                this.b.getClass();
                break;
            default:
                MutableLiveData mutableLiveData2 = this.b.f53962f;
                in.swiggy.android.instamart.imapplauncher.a aVar2 = new in.swiggy.android.instamart.imapplauncher.a(false, "outside_half_card");
                if (!Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                    if (mutableLiveData2 != null) {
                        mutableLiveData2.postValue(aVar2);
                    }
                } else if (mutableLiveData2 != null) {
                    mutableLiveData2.setValue(aVar2);
                }
                break;
        }
        return null;
    }
}
