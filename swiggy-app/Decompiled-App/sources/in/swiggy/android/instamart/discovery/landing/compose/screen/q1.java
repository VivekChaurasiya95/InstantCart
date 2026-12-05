package in.swiggy.android.instamart.discovery.landing.compose.screen;

import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class q1 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53862a;
    public final /* synthetic */ androidx.compose.runtime.h1 b;

    public /* synthetic */ q1(int i2, androidx.compose.runtime.h1 h1Var) {
        this.f53862a = i2;
        this.b = h1Var;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f53862a;
        androidx.compose.runtime.h1 h1Var = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                Lazy lazy = t1.f53896a;
                ((Function1) h1Var.getValue()).invoke(bool);
                break;
            default:
                Lazy lazy2 = t1.f53896a;
                h1Var.setValue((in.swiggy.android.widget.compose.kit.m0) obj);
                break;
        }
        return Unit.f87273a;
    }
}
