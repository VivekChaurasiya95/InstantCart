package in.swiggy.android.commons.utils;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends androidx.databinding.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32019a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ o(int i2, Function1 function1) {
        this.f32019a = i2;
        this.b = function1;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, androidx.databinding.n nVar) {
        int i3 = this.f32019a;
        Function1 function1 = this.b;
        switch (i3) {
            case 0:
                nVar.getClass();
                function1.invoke(nVar);
                break;
            case 1:
                nVar.getClass();
                function1.invoke(nVar);
                break;
            default:
                nVar.getClass();
                function1.invoke(nVar);
                break;
        }
    }
}
