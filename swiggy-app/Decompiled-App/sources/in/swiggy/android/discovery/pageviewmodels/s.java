package in.swiggy.android.discovery.pageviewmodels;

import androidx.lifecycle.MutableLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class s implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42276a;
    public final /* synthetic */ in.swiggy.android.feature.home.c b;

    public /* synthetic */ s(in.swiggy.android.feature.home.c cVar, int i2) {
        this.f42276a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f42276a;
        in.swiggy.android.feature.home.c cVar = this.b;
        switch (i2) {
            case 0:
                MutableLiveData mutableLiveData = cVar.f49030f;
                if (mutableLiveData != null) {
                    mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.f0.f57263a));
                }
                break;
            default:
                MutableLiveData mutableLiveData2 = cVar.f49030f;
                if (mutableLiveData2 != null) {
                    mutableLiveData2.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.e0.f57254a));
                }
                break;
        }
        return Unit.f87273a;
    }
}
