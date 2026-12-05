package in.swiggy.android.atlas;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30453a;
    public final /* synthetic */ com.google.maps.android.compose.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2 f30454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f30455d;

    public /* synthetic */ c(com.google.maps.android.compose.c cVar, Function2 function2, int i2, int i3) {
        this.f30453a = i3;
        this.b = cVar;
        this.f30454c = function2;
        this.f30455d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f30453a;
        int i3 = this.f30455d;
        Function2 function2 = this.f30454c;
        com.google.maps.android.compose.c cVar = this.b;
        m mVar = (m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                g.e(cVar, function2, mVar, j.t(i3 | 1));
                break;
            default:
                g.d(cVar, function2, mVar, j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
