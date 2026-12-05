package in.swiggy.android.widget.animated.carousel.compose;

import android.view.View;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import in.swiggy.android.dls.haptics.Haptic;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68938a;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y2 f68939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f68940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f68941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f68942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ HashMap f68943g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h1 f68944h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h1 f68945i;

    public o(int i2, Function1 function1, y2 y2Var, View view, Function1 function2, HashMap map, HashMap map2, h1 h1Var, h1 h1Var2) {
        this.f68938a = i2;
        this.b = function1;
        this.f68939c = y2Var;
        this.f68940d = view;
        this.f68941e = function2;
        this.f68942f = map;
        this.f68943g = map2;
        this.f68944h = h1Var;
        this.f68945i = h1Var2;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        Pair pair = (Pair) obj;
        int iIntValue = ((Number) pair.f87263a).intValue();
        boolean zBooleanValue = ((Boolean) pair.b).booleanValue();
        int i2 = this.f68938a;
        int i3 = ((iIntValue % i2) + i2) % i2;
        h1 h1Var = this.f68944h;
        Integer num = (Integer) h1Var.getValue();
        if (num == null || i3 != num.intValue()) {
            this.b.invoke(new Integer(i3));
            h1Var.setValue(new Integer(i3));
        }
        if (zBooleanValue && ((Boolean) this.f68939c.getValue()).booleanValue()) {
            h1 h1Var2 = this.f68945i;
            Integer num2 = (Integer) h1Var2.getValue();
            if (num2 == null || i3 != num2.intValue()) {
                if (((Integer) h1Var2.getValue()) != null) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C(this.f68940d, Haptic.Strong);
                }
                Long l2 = (Long) this.f68942f.get(new Integer(i3));
                long jLongValue = l2 != null ? l2.longValue() : 0L;
                Long l3 = (Long) this.f68943g.get(new Integer(i3));
                this.f68941e.invoke(new in.swiggy.android.widget.animated.carousel.compose.kit.g(i3, jLongValue, l3 != null ? l3.longValue() : 0L));
                h1Var2.setValue(new Integer(i3));
            }
        }
        return Unit.f87273a;
    }
}
