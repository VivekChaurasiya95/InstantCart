package in.swiggy.android.accounts.viewmodel;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends in.swiggy.android.base.h {
    public int A;
    public final Function1 B;
    public final List v;
    public final List w;
    public final List x;
    public final List y;
    public final List z;

    public /* synthetic */ o(int i2) {
        this(new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), 3, new in.swiggy.android.accounts.components.ui.header.e(17));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    public o(List list, List list2, List list3, List list4, List list5, int i2, Function1 function1) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        list5.getClass();
        function1.getClass();
        this.v = list;
        this.w = list2;
        this.x = list3;
        this.y = list4;
        this.z = list5;
        this.A = i2;
        this.B = function1;
    }

    public o() {
        this(0);
    }
}
