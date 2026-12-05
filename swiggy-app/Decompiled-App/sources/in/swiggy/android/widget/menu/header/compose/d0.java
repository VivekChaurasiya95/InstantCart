package in.swiggy.android.widget.menu.header.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75393a;
    public final /* synthetic */ androidx.compose.ui.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f75394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f75395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f75396e;

    public /* synthetic */ d0(androidx.compose.ui.q qVar, float f2, int i2, int i3, int i4) {
        this.f75393a = i4;
        this.b = qVar;
        this.f75394c = f2;
        this.f75395d = i2;
        this.f75396e = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f75393a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                h0.e(this.f75394c, androidx.compose.runtime.j.t(this.f75395d | 1), this.f75396e, mVar, this.b);
                break;
            default:
                androidx.camera.core.impl.utils.executor.i.f(this.f75394c, androidx.compose.runtime.j.t(this.f75395d | 1), this.f75396e, mVar, this.b);
                break;
        }
        return Unit.f87273a;
    }
}
