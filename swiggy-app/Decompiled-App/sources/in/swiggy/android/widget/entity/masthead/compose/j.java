package in.swiggy.android.widget.entity.masthead.compose;

import in.swiggy.android.widget.restaurant.card.compose.t1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class j implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71297a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f71298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f71299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f71300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f71301f;

    public /* synthetic */ j(in.swiggy.android.widget.entity.masthead.compose.kit.i iVar, boolean z, float f2, Function1 function1, int i2) {
        this.f71300e = iVar;
        this.b = z;
        this.f71298c = f2;
        this.f71301f = function1;
        this.f71299d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f71297a;
        int i3 = this.f71299d;
        Object obj3 = this.f71301f;
        Object obj4 = this.f71300e;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                m.p((in.swiggy.android.widget.entity.masthead.compose.kit.i) obj4, this.b, this.f71298c, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                ((t1) obj4).r((String) obj3, this.b, this.f71298c, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ j(t1 t1Var, String str, boolean z, float f2, int i2) {
        this.f71300e = t1Var;
        this.f71301f = str;
        this.b = z;
        this.f71298c = f2;
        this.f71299d = i2;
    }
}
