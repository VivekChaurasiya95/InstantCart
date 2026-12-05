package in.swiggy.android.widget.background.layout.compose;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68955a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f68956c;

    public /* synthetic */ b(f fVar, String str, int i2, int i3) {
        this.f68955a = i3;
        this.b = fVar;
        this.f68956c = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f68955a;
        String str = this.f68956c;
        f fVar = this.b;
        m mVar = (m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                fVar.c(str, mVar, j.t(1));
                break;
            default:
                fVar.d(str, mVar, j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
