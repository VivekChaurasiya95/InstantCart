package in.swiggy.android.composer.common;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37646a;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f37647c;

    public /* synthetic */ c0(int i2, int i3, Function1 function1) {
        this.f37646a = i3;
        this.b = function1;
        this.f37647c = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f37646a;
        int i3 = this.f37647c;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                function1.invoke(Integer.valueOf(i3));
                break;
            case 1:
                function1.invoke(Integer.valueOf(i3));
                break;
            case 2:
                function1.invoke(Integer.valueOf(i3));
                break;
            case 3:
                function1.invoke(new in.swiggy.android.widget.animated.carousel.compose.kit.c(i3));
                break;
            case 4:
                function1.invoke(new in.swiggy.android.widget.animated.carousel.compose.kit.f(i3));
                break;
            case 5:
                function1.invoke(new in.swiggy.android.widget.animated.carousel.compose.kit.e(i3));
                break;
            case 6:
                function1.invoke(new in.swiggy.android.widget.animated.carousel.compose.kit.d(i3));
                break;
            case 7:
                function1.invoke(new in.swiggy.android.widget.animated.carousel.compose.kit.b(i3));
                break;
            case 8:
                function1.invoke(new in.swiggy.android.widget.animated.carousel.compose.kit.e(i3));
                break;
            case 9:
                function1.invoke(Integer.valueOf(i3));
                break;
            case 10:
                function1.invoke(Integer.valueOf(i3));
                break;
            default:
                function1.invoke(Integer.valueOf(i3));
                break;
        }
        return Unit.f87273a;
    }
}
