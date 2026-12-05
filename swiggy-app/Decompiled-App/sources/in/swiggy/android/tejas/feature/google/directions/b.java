package in.swiggy.android.tejas.feature.google.directions;

import in.swiggy.android.tejas.feature.google.directions.model.e;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements io.reactivex.functions.d, io.reactivex.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66143a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ b(int i2, Function1 function1) {
        this.f66143a = i2;
        this.b = function1;
    }

    @Override // io.reactivex.functions.c
    public Object apply(Object obj) {
        int i2 = this.f66143a;
        in.swiggy.android.tejas.feature.dishfirst.b bVar = (in.swiggy.android.tejas.feature.dishfirst.b) this.b;
        switch (i2) {
            case 1:
                obj.getClass();
                return (in.swiggy.android.tejas.feature.google.directions.model.c) bVar.invoke(obj);
            default:
                obj.getClass();
                return (e) bVar.invoke(obj);
        }
    }

    @Override // io.reactivex.functions.d
    public boolean test(Object obj) {
        int i2 = this.f66143a;
        in.swiggy.android.tejas.feature.dishfirst.b bVar = (in.swiggy.android.tejas.feature.dishfirst.b) this.b;
        switch (i2) {
            case 0:
                obj.getClass();
                break;
            case 1:
            default:
                obj.getClass();
                break;
            case 2:
                obj.getClass();
                break;
            case 3:
                obj.getClass();
                break;
        }
        return ((Boolean) bVar.invoke(obj)).booleanValue();
    }
}
