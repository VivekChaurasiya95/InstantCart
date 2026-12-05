package in.swiggy.android.rive;

import androidx.databinding.ObservableField;
import kotlin.Triple;
import kotlin.Unit;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62915a;
    public final /* synthetic */ e b;

    public /* synthetic */ d(e eVar, int i2) {
        this.f62915a = i2;
        this.b = eVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f62915a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                ObservableField observableField = eVar.N;
                observableField.f((p) obj);
                observableField.b();
                break;
            default:
                Triple triple = (Triple) obj;
                boolean zBooleanValue = ((Boolean) triple.f87271a).booleanValue();
                int iIntValue = ((Number) triple.b).intValue();
                boolean zBooleanValue2 = ((Boolean) triple.f87272c).booleanValue();
                eVar.C0.f(iIntValue > 0 && zBooleanValue2 && zBooleanValue);
                eVar.c1.f(zBooleanValue2 && iIntValue > 0 && zBooleanValue);
                if (zBooleanValue) {
                    eVar.P.f(false);
                    eVar.R.f(true);
                }
                break;
        }
        return Unit.f87273a;
    }
}
