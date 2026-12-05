package in.swiggy.android.widget.search.error.compose;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import com.facebook.appevents.codeless.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78126a = 0;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f78127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f78128d;

    public /* synthetic */ f(d dVar, Function0 function0, q qVar) {
        this.b = dVar;
        this.f78127c = function0;
        this.f78128d = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f78126a;
        q qVar = this.f78128d;
        Function0 function0 = this.f78127c;
        d dVar = this.b;
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    i.j(dVar.f78124d, function0, qVar, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                num.getClass();
                i.i(dVar, function0, qVar, mVar, j.t(385));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ f(d dVar, Function0 function0, q qVar, int i2) {
        this.b = dVar;
        this.f78127c = function0;
        this.f78128d = qVar;
    }
}
