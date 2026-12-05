package in.swiggy.android.compose.search.screen;

import in.swiggy.android.compose.search.core.e1;
import in.swiggy.android.widget.grid.open.item.v4.compose.i0;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37349a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f37350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f37351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f37352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f37353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f37354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f37355h;

    public /* synthetic */ i(Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, int i2, int i3) {
        this.f37349a = i3;
        this.f37352e = obj;
        this.f37353f = obj2;
        this.f37354g = obj3;
        this.f37355h = obj4;
        this.b = z;
        this.f37350c = z2;
        this.f37351d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f37349a;
        int i3 = this.f37351d;
        Object obj3 = this.f37355h;
        Object obj4 = this.f37354g;
        Object obj5 = this.f37353f;
        Object obj6 = this.f37352e;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3 | 1);
                a.b((Map) obj6, (Map) obj5, (androidx.compose.foundation.lazy.d0) obj4, (e1) obj3, this.b, this.f37350c, (androidx.compose.runtime.m) obj, iT);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(i3 | 1);
                i0.d((in.swiggy.android.widget.grid.open.item.v4.compose.kit.j) obj6, (Function1) obj5, (Function1) obj4, (Function1) obj3, this.b, this.f37350c, (androidx.compose.runtime.m) obj, iT2);
                break;
        }
        return Unit.f87273a;
    }
}
