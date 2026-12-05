package in.swiggy.android.widget.primary.filters.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76303a;
    public final /* synthetic */ in.swiggy.android.widget.primary.filters.compose.kit.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f76304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f76305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f76306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f76307f;

    public /* synthetic */ f(in.swiggy.android.widget.primary.filters.compose.kit.b bVar, Function0 function0, float f2, boolean z, int i2, int i3) {
        this.f76303a = i3;
        this.b = bVar;
        this.f76304c = function0;
        this.f76305d = f2;
        this.f76306e = z;
        this.f76307f = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f76303a;
        int i3 = this.f76307f;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                l.b(this.b, this.f76304c, this.f76305d, this.f76306e, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                l.m(this.b, this.f76304c, this.f76305d, this.f76306e, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
