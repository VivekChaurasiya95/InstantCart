package in.swiggy.android.accounts.servicelines.responsehandler;

import in.swiggy.android.accounts.fragmentservices.impl.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29661a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f29662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f29663d;

    public /* synthetic */ c(d dVar, String str, int i2, int i3) {
        this.f29661a = i3;
        this.b = dVar;
        this.f29662c = str;
        this.f29663d = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29661a;
        int i3 = this.f29663d;
        String str = this.f29662c;
        d dVar = this.b;
        switch (i2) {
            case 0:
                ((f) dVar.f29664a).e0(i3, str);
                break;
            case 1:
                in.swiggy.android.accounts.fragmentservices.interfaces.a aVar = dVar.f29664a;
                if (i3 == 4) {
                    ((f) aVar).V(str, true);
                } else if (i3 == 5) {
                    f fVar = (f) aVar;
                    if (str != null) {
                        fVar.P();
                        in.swiggy.android.feature.navigator.a.a(fVar.f29601l, new in.swiggy.android.accounts.fragmentservices.impl.b(fVar, str, 13));
                    } else {
                        fVar.getClass();
                    }
                } else if (i3 == 6) {
                    f fVar2 = (f) aVar;
                    if (str != null) {
                        fVar2.P();
                        in.swiggy.android.feature.navigator.a.a(fVar2.f29601l, new in.swiggy.android.accounts.fragmentservices.impl.b(fVar2, str, 1));
                    } else {
                        fVar2.getClass();
                    }
                } else if (i3 != 7) {
                    ((f) aVar).V(str, false);
                } else {
                    f fVar3 = (f) aVar;
                    if (str != null) {
                        fVar3.P();
                        in.swiggy.android.feature.navigator.a.a(fVar3.f29601l, new in.swiggy.android.accounts.fragmentservices.impl.b(fVar3, str, 2));
                    } else {
                        fVar3.getClass();
                    }
                }
                break;
            default:
                if (str != null) {
                    ((f) dVar.f29664a).X(i3, str);
                }
                break;
        }
        return Unit.f87273a;
    }
}
