package in.swiggy.android.commonsui.ui.arch.navigation;

import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData f32398a = new MutableLiveData();
    public final MutableLiveData b = new MutableLiveData();

    public final void a(Function1 function1) {
        l lVar = new l(function1);
        boolean zE = Intrinsics.e(Looper.myLooper(), Looper.getMainLooper());
        MutableLiveData mutableLiveData = this.f32398a;
        if (zE) {
            if (mutableLiveData != null) {
                mutableLiveData.setValue(lVar);
            }
        } else if (mutableLiveData != null) {
            mutableLiveData.postValue(lVar);
        }
    }
}
