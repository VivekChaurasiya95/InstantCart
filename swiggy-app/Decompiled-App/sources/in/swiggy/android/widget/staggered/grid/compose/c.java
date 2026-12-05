package in.swiggy.android.widget.staggered.grid.compose;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import androidx.transition.h;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78677a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BusinessLine f78678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f78679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f78680e;

    public /* synthetic */ c(String str, BusinessLine businessLine, q qVar, int i2, int i3) {
        this.f78677a = i3;
        this.b = str;
        this.f78678c = businessLine;
        this.f78679d = qVar;
        this.f78680e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f78677a;
        int i3 = this.f78680e;
        q qVar = this.f78679d;
        BusinessLine businessLine = this.f78678c;
        String str = this.b;
        m mVar = (m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                h.c(str, businessLine, qVar, mVar, j.t(i3 | 1));
                break;
            default:
                h.a(str, businessLine, qVar, mVar, j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
