package in.swiggy.android.commonsui.bindingadapters;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class g0 extends androidx.viewpager2.widget.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32179a;
    public final Function1 b;

    public /* synthetic */ g0(int i2, Function1 function1) {
        this.f32179a = i2;
        this.b = function1;
    }

    @Override // androidx.viewpager2.widget.j
    public final void c(int i2) {
        int i3 = this.f32179a;
        Function1 function1 = this.b;
        switch (i3) {
            case 0:
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(i2));
                }
                break;
            case 1:
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(i2));
                }
                break;
            default:
                function1.invoke(Integer.valueOf(i2));
                break;
        }
    }
}
