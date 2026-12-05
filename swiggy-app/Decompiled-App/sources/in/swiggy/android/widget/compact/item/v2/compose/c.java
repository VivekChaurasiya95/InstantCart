package in.swiggy.android.widget.compact.item.v2.compose;

import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.widget.compact.item.v2.compose.kit.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69736a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f69737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f69738d;

    public /* synthetic */ c(j jVar, q qVar, int i2, int i3) {
        this.f69736a = i3;
        this.b = jVar;
        this.f69737c = qVar;
        this.f69738d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f69736a;
        m mVar = (m) obj;
        ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                g.l(this.b, this.f69737c, mVar, androidx.compose.runtime.j.t(this.f69738d | 1));
                break;
            case 1:
                g.j(this.b, this.f69737c, mVar, androidx.compose.runtime.j.t(this.f69738d | 1));
                break;
            case 2:
                g.j(this.b, this.f69737c, mVar, androidx.compose.runtime.j.t(this.f69738d | 1));
                break;
            case 3:
                g.i(this.b, this.f69737c, mVar, androidx.compose.runtime.j.t(this.f69738d | 1));
                break;
            default:
                g.i(this.b, this.f69737c, mVar, androidx.compose.runtime.j.t(this.f69738d | 1));
                break;
        }
        return Unit.f87273a;
    }
}
