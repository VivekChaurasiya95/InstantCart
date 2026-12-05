package in.swiggy.android.mxn.grid.basevm;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.mndutils.interfaces.p;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59348a;
    public final /* synthetic */ d b;

    public /* synthetic */ a(d dVar, int i2) {
        this.f59348a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f59348a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ObservableBoolean observableBoolean = dVar.V1;
                observableBoolean.f(bool.booleanValue() && dVar.C1 > 60);
                observableBoolean.b();
                if (bool.booleanValue()) {
                    dVar.a1();
                } else {
                    dVar.a3 = false;
                    dVar.d1();
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.widget.instamart.item.kit.f fVar = (in.swiggy.android.widget.instamart.item.kit.f) obj;
                fVar.getClass();
                p pVar = dVar.f59362m;
                if (fVar instanceof in.swiggy.android.widget.instamart.item.kit.e) {
                    pVar.D(((in.swiggy.android.widget.instamart.item.kit.e) fVar).f74371a);
                } else {
                    if (!(fVar instanceof in.swiggy.android.widget.instamart.item.kit.d)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    pVar.w();
                }
                return Unit.f87273a;
        }
    }
}
