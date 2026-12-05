package in.swiggy.android.swiggylynx.ui.fragment.viewmodel;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.l;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f65991a;
    public final /* synthetic */ e b;

    public /* synthetic */ b(e eVar, int i2) {
        this.f65991a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f65991a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                if (!eVar.B.f1037a && !eVar.u) {
                    eVar.f66003l.setValue(new l(in.swiggy.android.swiggylynx.ui.fragment.eventhandler.e.f65967a));
                }
                break;
            case 1:
                in.swiggy.koordinates.core.e eVar2 = (in.swiggy.koordinates.core.e) obj;
                if (!eVar.B.f1037a) {
                    eVar.v = true;
                }
                MutableLiveData mutableLiveData = eVar.f66003l;
                eVar2.getClass();
                mutableLiveData.setValue(new l(new in.swiggy.android.swiggylynx.ui.fragment.eventhandler.d(eVar2)));
                break;
            default:
                if (!eVar.B.f1037a) {
                    eVar.x = true;
                }
                break;
        }
        return Unit.f87273a;
    }
}
