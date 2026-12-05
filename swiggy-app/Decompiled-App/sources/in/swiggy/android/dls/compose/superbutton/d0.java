package in.swiggy.android.dls.compose.superbutton;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44488a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f44489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f44490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.internal.f f44491e;

    public /* synthetic */ d0(y yVar, androidx.compose.ui.q qVar, boolean z, androidx.compose.runtime.internal.f fVar, int i2, int i3) {
        this.f44488a = i3;
        this.b = yVar;
        this.f44489c = qVar;
        this.f44490d = z;
        this.f44491e = fVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f44488a) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(3073);
                coil3.network.g.a(this.b, this.f44489c, this.f44490d, this.f44491e, (androidx.compose.runtime.m) obj, iT);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(3073);
                coil3.network.g.e(this.b, this.f44489c, this.f44490d, this.f44491e, (androidx.compose.runtime.m) obj, iT2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT3 = androidx.compose.runtime.j.t(3073);
                coil3.network.g.h(this.b, this.f44489c, this.f44490d, this.f44491e, (androidx.compose.runtime.m) obj, iT3);
                break;
        }
        return Unit.f87273a;
    }
}
