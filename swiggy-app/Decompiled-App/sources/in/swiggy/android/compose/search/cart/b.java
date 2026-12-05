package in.swiggy.android.compose.search.cart;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36022a;
    public final /* synthetic */ com.airbnb.lottie.compose.f b;

    public /* synthetic */ b(com.airbnb.lottie.compose.f fVar, int i2) {
        this.f36022a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float fI;
        int i2 = this.f36022a;
        com.airbnb.lottie.compose.f fVar = this.b;
        switch (i2) {
            case 0:
                fI = fVar.i();
                break;
            case 1:
                fI = fVar.i();
                break;
            case 2:
                fI = ((Number) fVar.getValue()).floatValue();
                break;
            case 3:
                fI = fVar.i();
                break;
            case 4:
                fI = fVar.i();
                break;
            case 5:
                return Float.valueOf(fVar.f() == null ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : fVar.i());
            case 6:
                fI = fVar.i();
                break;
            case 7:
                fI = fVar.i();
                break;
            case 8:
                fI = fVar.i();
                break;
            case 9:
                fI = fVar.i();
                break;
            default:
                fI = ((Number) fVar.getValue()).floatValue();
                break;
        }
        return Float.valueOf(fI);
    }
}
