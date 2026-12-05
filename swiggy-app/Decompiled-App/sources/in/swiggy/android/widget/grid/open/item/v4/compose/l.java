package in.swiggy.android.widget.grid.open.item.v4.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72733a = 0;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f72734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f72735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f72736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f72737f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f72738g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f72739h;

    public /* synthetic */ l(in.swiggy.android.widget.grid.open.item.v4.compose.kit.y yVar, boolean z, boolean z2, Integer num, float f2, boolean z3, int i2) {
        this.f72738g = yVar;
        this.f72734c = z;
        this.f72735d = z2;
        this.f72739h = num;
        this.b = f2;
        this.f72736e = z3;
        this.f72737f = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f72733a;
        int i3 = this.f72737f;
        Object obj3 = this.f72739h;
        Object obj4 = this.f72738g;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                y.u((in.swiggy.android.widget.grid.open.item.v4.compose.kit.y) obj4, this.f72734c, this.f72735d, (Integer) obj3, this.b, this.f72736e, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.primary.filters.compose.l.k((in.swiggy.android.widget.primary.filters.compose.kit.b) obj4, (Function0) obj3, this.b, this.f72734c, this.f72735d, this.f72736e, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ l(in.swiggy.android.widget.primary.filters.compose.kit.b bVar, Function0 function0, float f2, boolean z, boolean z2, boolean z3, int i2) {
        this.f72738g = bVar;
        this.f72739h = function0;
        this.b = f2;
        this.f72734c = z;
        this.f72735d = z2;
        this.f72736e = z3;
        this.f72737f = i2;
    }
}
