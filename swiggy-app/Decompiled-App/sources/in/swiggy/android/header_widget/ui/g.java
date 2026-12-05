package in.swiggy.android.header_widget.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51887a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f51888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f51889d;

    public /* synthetic */ g(Object obj, float f2, int i2, int i3) {
        this.f51887a = i3;
        this.f51889d = obj;
        this.b = f2;
        this.f51888c = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f51887a;
        int i3 = this.f51888c;
        float f2 = this.b;
        Object obj3 = this.f51889d;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                q.c((in.swiggy.android.header_widget.data.a) obj3, f2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.open.item.v4.compose.y.w((in.swiggy.android.widget.grid.open.item.v4.compose.kit.l) obj3, f2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
