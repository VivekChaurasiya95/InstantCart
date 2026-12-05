package androidx.compose.foundation.text.selection;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5154a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f5155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f5156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5157e;

    public /* synthetic */ g(int i2, androidx.compose.ui.q qVar, Function0 function0, boolean z) {
        this.f5154a = 0;
        this.f5156d = qVar;
        this.f5155c = function0;
        this.b = z;
        this.f5157e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f5154a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                k.a.o(androidx.compose.runtime.j.t(this.f5157e | 1), mVar, this.f5156d, this.f5155c, this.b);
                break;
            case 1:
                in.swiggy.android.rating.compose.screen.i.e(androidx.compose.runtime.j.t(this.f5157e | 1), mVar, this.f5156d, this.f5155c, this.b);
                break;
            case 2:
                in.swiggy.android.widget.grid.restaurant.collection.item.compose.c.a(androidx.compose.runtime.j.t(this.f5157e | 1), mVar, this.f5156d, this.f5155c, this.b);
                break;
            default:
                in.swiggy.android.widget.quick.item.compose.e.e(androidx.compose.runtime.j.t(this.f5157e | 1), mVar, this.f5156d, this.f5155c, this.b);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ g(boolean z, Function0 function0, androidx.compose.ui.q qVar, int i2, int i3) {
        this.f5154a = i3;
        this.b = z;
        this.f5155c = function0;
        this.f5156d = qVar;
        this.f5157e = i2;
    }
}
