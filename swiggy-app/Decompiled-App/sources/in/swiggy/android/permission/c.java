package in.swiggy.android.permission;

import androidx.lifecycle.MutableLiveData;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62151a;
    public final /* synthetic */ d b;

    public /* synthetic */ c(d dVar, int i2) {
        this.f62151a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f62151a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                MutableLiveData mutableLiveData = dVar.f62155e;
                if (dVar.a()) {
                    mutableLiveData.setValue(g.f62162a);
                } else {
                    ArrayList arrayListB = dVar.b();
                    if (arrayListB.isEmpty()) {
                        dVar.g();
                    } else {
                        mutableLiveData.setValue(new i(arrayListB));
                    }
                }
                break;
            default:
                dVar.g();
                break;
        }
        return Unit.f87273a;
    }
}
