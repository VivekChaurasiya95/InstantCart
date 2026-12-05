package in.swiggy.android.widget.compact.item.v2.compose;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69739a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f69740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f69741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f69742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f69743f;

    public /* synthetic */ d(String str, boolean z, String str2, String str3, q qVar, int i2) {
        this.f69739a = 0;
        this.b = str;
        this.f69742e = z;
        this.f69740c = str2;
        this.f69741d = str3;
        this.f69743f = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f69739a) {
            case 0:
                ((Integer) obj2).getClass();
                g.e(j.t(24577), (m) obj, this.f69743f, this.b, this.f69740c, this.f69741d, this.f69742e);
                break;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.dish.first.compose.j.f(j.t(1), (m) obj, this.f69743f, this.b, this.f69740c, this.f69741d, this.f69742e);
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.dish.first.compose.j.f(j.t(1), (m) obj, this.f69743f, this.b, this.f69740c, this.f69741d, this.f69742e);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ d(String str, String str2, String str3, boolean z, q qVar, int i2, int i3) {
        this.f69739a = i3;
        this.b = str;
        this.f69740c = str2;
        this.f69741d = str3;
        this.f69742e = z;
        this.f69743f = qVar;
    }
}
