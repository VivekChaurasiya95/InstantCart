package in.swiggy.android.feature.explicitSignals.helpers;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48661a;
    public final /* synthetic */ in.swiggy.android.feature.explicitSignals.viewmodels.d b;

    public /* synthetic */ a(in.swiggy.android.feature.explicitSignals.viewmodels.d dVar, int i2) {
        this.f48661a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f48661a;
        in.swiggy.android.feature.explicitSignals.viewmodels.d dVar = this.b;
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
        switch (i2) {
            case 0:
                aVar.getClass();
                return Boolean.valueOf(aVar == dVar);
            case 1:
                aVar.getClass();
                return Boolean.valueOf(aVar == dVar);
            case 2:
                aVar.getClass();
                return Boolean.valueOf(aVar == dVar);
            case 3:
                aVar.getClass();
                return Boolean.valueOf(aVar == dVar);
            default:
                aVar.getClass();
                return Boolean.valueOf(aVar == dVar);
        }
    }
}
