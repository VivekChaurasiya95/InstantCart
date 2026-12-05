package in.swiggy.android.dagger;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40519a;
    public final /* synthetic */ in.swiggy.koordinates.compass.core.b b;

    public /* synthetic */ w9(in.swiggy.koordinates.compass.core.b bVar, int i2) {
        this.f40519a = i2;
        this.b = bVar;
    }

    public final in.swiggy.android.compose.search.contract.n a() {
        int i2 = this.f40519a;
        in.swiggy.koordinates.compass.core.b bVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a;
                return new in.swiggy.android.compose.search.contract.n(eVar.f85061a, eVar.b);
            case 1:
                in.swiggy.koordinates.core.e eVar2 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a;
                return new in.swiggy.android.compose.search.contract.n(eVar2.f85061a, eVar2.b);
            default:
                in.swiggy.koordinates.core.e eVar3 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a;
                return new in.swiggy.android.compose.search.contract.n(eVar3.f85061a, eVar3.b);
        }
    }
}
