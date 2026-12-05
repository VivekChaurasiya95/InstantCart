package in.swiggy.android.widget.rig.compose;

import androidx.compose.runtime.y2;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.rig.compose.kit.r1;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77866a;
    public final /* synthetic */ Ref$BooleanRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y2 f77867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f77868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c2 f77869e;

    public /* synthetic */ l(Ref$BooleanRef ref$BooleanRef, y2 y2Var, int i2, c2 c2Var, int i3) {
        this.f77866a = i3;
        this.b = ref$BooleanRef;
        this.f77867c = y2Var;
        this.f77868d = i2;
        this.f77869e = c2Var;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f77866a;
        c2 c2Var = this.f77869e;
        int i3 = this.f77868d;
        y2 y2Var = this.f77867c;
        Ref$BooleanRef ref$BooleanRef = this.b;
        switch (i2) {
            case 0:
                Pair pair = (Pair) obj;
                boolean zBooleanValue = ((Boolean) pair.f87263a).booleanValue();
                boolean zBooleanValue2 = ((Boolean) pair.b).booleanValue();
                if (!zBooleanValue) {
                    ref$BooleanRef.f87424a = false;
                } else if (zBooleanValue2 && ((Boolean) y2Var.getValue()).booleanValue() && !ref$BooleanRef.f87424a && i3 > 1) {
                    ref$BooleanRef.f87424a = true;
                    ((in.swiggy.android.widget.rig.compose.kit.m) c2Var).f77755h.invoke(in.swiggy.android.widget.rig.compose.kit.d.f77670a);
                }
                break;
            case 1:
                Pair pair2 = (Pair) obj;
                boolean zBooleanValue3 = ((Boolean) pair2.f87263a).booleanValue();
                boolean zBooleanValue4 = ((Boolean) pair2.b).booleanValue();
                if (!zBooleanValue3) {
                    ref$BooleanRef.f87424a = false;
                } else if (zBooleanValue4 && ((Boolean) y2Var.getValue()).booleanValue() && !ref$BooleanRef.f87424a && i3 > 1) {
                    ref$BooleanRef.f87424a = true;
                    ((in.swiggy.android.widget.rig.compose.kit.w) c2Var).f77839l.invoke(in.swiggy.android.widget.rig.compose.kit.r.f77786a);
                }
                break;
            default:
                Pair pair3 = (Pair) obj;
                boolean zBooleanValue5 = ((Boolean) pair3.f87263a).booleanValue();
                boolean zBooleanValue6 = ((Boolean) pair3.b).booleanValue();
                if (!zBooleanValue5) {
                    ref$BooleanRef.f87424a = false;
                } else if (zBooleanValue6 && ((Boolean) y2Var.getValue()).booleanValue() && !ref$BooleanRef.f87424a && i3 > 1) {
                    ref$BooleanRef.f87424a = true;
                    ((r1) c2Var).f77797l.invoke(in.swiggy.android.widget.rig.compose.kit.j1.f77732a);
                }
                break;
        }
        return Unit.f87273a;
    }
}
