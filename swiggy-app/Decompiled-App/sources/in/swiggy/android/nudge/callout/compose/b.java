package in.swiggy.android.nudge.callout.compose;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.dls.compose.theme.j;
import in.swiggy.dls.common_component_kit.model.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60478a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f60479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NudgeCallOutStyle f60480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f60481e;

    public /* synthetic */ b(k kVar, q qVar, NudgeCallOutStyle nudgeCallOutStyle, boolean z, int i2) {
        this.f60478a = i2;
        this.b = kVar;
        this.f60479c = qVar;
        this.f60480d = nudgeCallOutStyle;
        this.f60481e = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f60478a) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    j.a(null, g.d(1328126192, new b(this.b, this.f60479c, this.f60480d, this.f60481e, 1), i0Var), i0Var, 48, 1);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    c.b(this.b, this.f60479c, this.f60480d, this.f60481e, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                c.b(this.b, this.f60479c, this.f60480d, this.f60481e, (m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                ((Integer) obj2).getClass();
                c.b(this.b, this.f60479c, this.f60480d, this.f60481e, (m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(k kVar, q qVar, NudgeCallOutStyle nudgeCallOutStyle, boolean z, int i2, int i3) {
        this.f60478a = i3;
        this.b = kVar;
        this.f60479c = qVar;
        this.f60480d = nudgeCallOutStyle;
        this.f60481e = z;
    }
}
