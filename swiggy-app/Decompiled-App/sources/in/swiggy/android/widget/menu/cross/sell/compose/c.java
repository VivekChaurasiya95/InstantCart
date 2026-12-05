package in.swiggy.android.widget.menu.cross.sell.compose;

import in.swiggy.android.widget.menu.cross.sell.compose.kit.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75046a;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f75047c;

    public /* synthetic */ c(Function1 function1, m mVar, int i2) {
        this.f75046a = i2;
        this.b = function1;
        this.f75047c = mVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f75046a;
        m mVar = this.f75047c;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                function1.invoke(new in.swiggy.android.widget.menu.cross.sell.compose.kit.f(mVar.f75108a));
                break;
            case 1:
                function1.invoke(new in.swiggy.android.widget.menu.cross.sell.compose.kit.e(mVar.f75108a));
                break;
            case 2:
                int i3 = mVar.f75118l;
                String str = mVar.f75108a;
                function1.invoke(i3 > 0 ? new in.swiggy.android.widget.menu.cross.sell.compose.kit.g(str) : new in.swiggy.android.widget.menu.cross.sell.compose.kit.b(str));
                break;
            case 3:
                function1.invoke(new in.swiggy.android.widget.menu.cross.sell.compose.kit.d(mVar.f75108a));
                break;
            case 4:
                function1.invoke(new in.swiggy.android.widget.menu.cross.sell.compose.kit.e(mVar.f75108a));
                break;
            case 5:
                int i4 = mVar.f75118l;
                String str2 = mVar.f75108a;
                function1.invoke(i4 == 0 ? new in.swiggy.android.widget.menu.cross.sell.compose.kit.b(str2) : new in.swiggy.android.widget.menu.cross.sell.compose.kit.g(str2));
                break;
            case 6:
                function1.invoke(new in.swiggy.android.widget.menu.cross.sell.compose.kit.d(mVar.f75108a));
                break;
            default:
                function1.invoke(new in.swiggy.android.widget.menu.cross.sell.compose.kit.b(mVar.f75108a));
                break;
        }
        return Unit.f87273a;
    }
}
