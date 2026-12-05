package in.swiggy.android.composer.common;

import androidx.compose.ui.text.b1;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37704a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f37705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f37706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f37707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f37708f;

    public /* synthetic */ h0(long j2, b1 b1Var, Function2 function2, int i2, int i3) {
        this.f37704a = 2;
        this.f37707e = j2;
        this.b = b1Var;
        this.f37706d = function2;
        this.f37705c = i2;
        this.f37708f = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f37704a) {
            case 0:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.rxcards.view.di.b.g((androidx.compose.ui.q) this.b, this.f37705c, (List) this.f37706d, this.f37707e, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f37708f | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.rxcards.view.di.b.g((androidx.compose.ui.q) this.b, this.f37705c, (List) this.f37706d, this.f37707e, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f37708f | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                androidx.compose.material.l.c(this.f37707e, (b1) this.b, (Function2) this.f37706d, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f37705c | 1), this.f37708f);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ h0(androidx.compose.ui.q qVar, int i2, List list, long j2, int i3, int i4) {
        this.f37704a = i4;
        this.b = qVar;
        this.f37705c = i2;
        this.f37706d = list;
        this.f37707e = j2;
        this.f37708f = i3;
    }
}
