package in.swiggy.android.header_widget.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51885a;
    public final /* synthetic */ in.swiggy.android.header_widget.data.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f51886c;

    public /* synthetic */ f(in.swiggy.android.header_widget.data.a aVar, int i2, int i3) {
        this.f51885a = i3;
        this.b = aVar;
        this.f51886c = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f51885a;
        int i3 = this.f51886c;
        in.swiggy.android.header_widget.data.a aVar = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                q.d(aVar, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                w.b(aVar, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
