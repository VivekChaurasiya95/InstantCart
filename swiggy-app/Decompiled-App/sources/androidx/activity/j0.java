package androidx.activity;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f173a;
    public final /* synthetic */ Function1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j0(int i2, Function1 function1) {
        super(true);
        this.f173a = i2;
        this.b = function1;
    }

    @Override // androidx.activity.d0
    public final void handleOnBackPressed() {
        int i2 = this.f173a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                function1.invoke(this);
                break;
            default:
                function1.invoke(this);
                break;
        }
    }
}
