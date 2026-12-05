package in.swiggy.matchhours.ui.compose;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.v0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f85261a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f85262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f85263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f85264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v0 f85265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f85266g;

    public a(Function1 function1, Function1 function2, Function1 function3, Function0 function0, Function0 function4, v0 v0Var, Function0 function5) {
        this.f85261a = function1;
        this.b = function2;
        this.f85262c = function3;
        this.f85263d = function0;
        this.f85264e = function4;
        this.f85265f = v0Var;
        this.f85266g = function5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f85261a.equals(aVar.f85261a) && this.b.equals(aVar.b) && this.f85262c.equals(aVar.f85262c) && this.f85263d.equals(aVar.f85263d) && this.f85264e.equals(aVar.f85264e) && this.f85265f == aVar.f85265f && this.f85266g.equals(aVar.f85266g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f85266g.hashCode() + ((this.f85265f.hashCode() + androidx.activity.a.e(this.f85264e, androidx.activity.a.e(this.f85263d, androidx.activity.a.b(androidx.activity.a.b(this.f85261a.hashCode() * 31, 31, this.b), 31, this.f85262c), 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MatchHourFloatyCallbacks(onImpression=");
        sb.append(this.f85261a);
        sb.append(", onClick=");
        sb.append(this.b);
        sb.append(", onDismiss=");
        sb.append(this.f85262c);
        sb.append(", onCountdownFinished=");
        sb.append(this.f85263d);
        sb.append(", onTimesUpAnimationFinished=");
        sb.append(this.f85264e);
        sb.append(", onStaggeredWidgetRefresh=");
        sb.append(this.f85265f);
        sb.append(", onHidden=");
        return x0.o(sb, this.f85266g, ")");
    }
}
