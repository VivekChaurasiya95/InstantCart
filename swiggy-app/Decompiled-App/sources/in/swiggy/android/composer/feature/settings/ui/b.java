package in.swiggy.android.composer.feature.settings.ui;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38868a = 0;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f38869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f38870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f38871e;

    public /* synthetic */ b(q qVar, String str, boolean z, Function1 function1, int i2) {
        this.f38871e = qVar;
        this.b = str;
        this.f38869c = z;
        this.f38870d = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f38868a) {
            case 0:
                ((Integer) obj2).getClass();
                f.m(j.t(1), (m) obj, this.f38871e, this.b, this.f38870d, this.f38869c);
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.instamart.grid.di.a.c(j.t(1), (m) obj, this.f38871e, this.b, this.f38870d, this.f38869c);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(String str, boolean z, Function1 function1, q qVar, int i2) {
        this.b = str;
        this.f38869c = z;
        this.f38870d = function1;
        this.f38871e = qVar;
    }
}
