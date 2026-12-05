package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class q4 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35447a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f35448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f35449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f35450e;

    public /* synthetic */ q4(long j2, float f2, androidx.compose.ui.q qVar, int i2) {
        this.f35447a = 0;
        this.f35448c = j2;
        this.f35449d = f2;
        this.b = qVar;
        this.f35450e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f35447a) {
            case 0:
                androidx.compose.ui.q qVar = (androidx.compose.ui.q) this.b;
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(this.f35450e | 1);
                s0.e(this.f35449d, iT, this.f35448c, (androidx.compose.runtime.m) obj, qVar);
                break;
            case 1:
                androidx.compose.ui.q qVar2 = (androidx.compose.ui.q) this.b;
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(this.f35450e | 1);
                in.swiggy.android.dls.compose.utils.c.b(this.f35449d, iT2, this.f35448c, (androidx.compose.runtime.m) obj, qVar2);
                break;
            case 2:
                androidx.compose.ui.q qVar3 = (androidx.compose.ui.q) this.b;
                ((Integer) obj2).getClass();
                int iT3 = androidx.compose.runtime.j.t(this.f35450e | 1);
                in.swiggy.android.commons.utils.c.m(this.f35449d, iT3, this.f35448c, (androidx.compose.runtime.m) obj, qVar3);
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.filter.badge.compose.p.c((in.swiggy.android.widget.menu.filter.badge.compose.kit.l) this.b, this.f35449d, this.f35448c, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f35450e | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ q4(androidx.compose.ui.q qVar, long j2, float f2, int i2) {
        this.f35447a = 1;
        this.b = qVar;
        this.f35448c = j2;
        this.f35449d = f2;
        this.f35450e = i2;
    }

    public /* synthetic */ q4(Object obj, float f2, long j2, int i2, int i3) {
        this.f35447a = i3;
        this.b = obj;
        this.f35449d = f2;
        this.f35448c = j2;
        this.f35450e = i2;
    }
}
