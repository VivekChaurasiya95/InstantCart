package in.swiggy.android.widget.grid.open.item.v4.compose;

import androidx.compose.runtime.y2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72579a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f72580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f72581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f72582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f72583f;

    public /* synthetic */ g(String str, in.swiggy.android.dls.imageloading.h hVar, int i2, float f2, int i3) {
        this.f72579a = 3;
        this.b = str;
        this.f72580c = hVar;
        this.f72582e = i2;
        this.f72581d = f2;
        this.f72583f = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f72579a) {
            case 0:
                ((Integer) obj2).getClass();
                y.l((List) this.b, (y2) this.f72580c, this.f72581d, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f72582e | 1), this.f72583f);
                break;
            case 1:
                ((Integer) obj2).getClass();
                y.l((List) this.b, (y2) this.f72580c, this.f72581d, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f72582e | 1), this.f72583f);
                break;
            case 2:
                ((Integer) obj2).getClass();
                y.l((List) this.b, (y2) this.f72580c, this.f72581d, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f72582e | 1), this.f72583f);
                break;
            default:
                ((Integer) obj2).getClass();
                com.payu.crashlogger.e.f((String) this.b, (in.swiggy.android.dls.imageloading.h) this.f72580c, this.f72582e, this.f72581d, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f72583f | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ g(List list, y2 y2Var, float f2, int i2, int i3, int i4) {
        this.f72579a = i4;
        this.b = list;
        this.f72580c = y2Var;
        this.f72581d = f2;
        this.f72582e = i2;
        this.f72583f = i3;
    }
}
