package in.swiggy.android.customisationsheets.databinding;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.customisationsheets.utils.f;
import in.swiggy.android.customisationsheets.utils.j;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39213a;
    public in.swiggy.android.customisationsheets.sheets.viewmodels.c b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f39213a;
        j jVar = j.f39273a;
        switch (i2) {
            case 0:
                in.swiggy.android.customisationsheets.sheets.viewmodels.c cVar = this.b;
                in.swiggy.android.composer.feature.customisationsheets.data.a aVar = cVar.f39227a;
                MutableLiveData mutableLiveData = cVar.f39230e;
                if (cVar.f39233h) {
                    mutableLiveData.setValue(new l(jVar));
                }
                mutableLiveData.setValue(new l(new f(aVar.f37850d)));
                aVar.f37854h.invoke();
                break;
            default:
                in.swiggy.android.customisationsheets.sheets.viewmodels.c cVar2 = this.b;
                MutableLiveData mutableLiveData2 = cVar2.f39230e;
                if (cVar2.f39233h) {
                    mutableLiveData2.setValue(new l(jVar));
                }
                mutableLiveData2.setValue(new l(in.swiggy.android.customisationsheets.utils.c.f39266a));
                break;
        }
        return null;
    }
}
