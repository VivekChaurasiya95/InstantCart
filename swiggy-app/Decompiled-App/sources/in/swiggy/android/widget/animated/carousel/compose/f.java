package in.swiggy.android.widget.animated.carousel.compose;

import android.graphics.drawable.Drawable;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.y;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68822a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i2) {
        this.f68822a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f68822a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                y.h(b0Var, ((in.swiggy.android.widget.animated.carousel.compose.kit.k) obj2).b);
                break;
            case 1:
                b0 b0Var2 = (b0) obj;
                b0Var2.getClass();
                y.h(b0Var2, ((in.swiggy.android.widget.animated.carousel.compose.kit.a) obj2).n);
                break;
            case 2:
                Drawable drawable = (Drawable) obj2;
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar.getClass();
                drawable.setBounds(0, 0, kotlin.math.c.b(Float.intBitsToFloat((int) (dVar.h() >> 32))), kotlin.math.c.b(Float.intBitsToFloat((int) (dVar.h() & 4294967295L))));
                drawable.draw(androidx.compose.ui.graphics.d.a(dVar.x0().k()));
                break;
            case 3:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((h1) obj2).setValue(bool);
                break;
            default:
                ((s2) ((g1) obj2)).j(((Integer) obj).intValue());
                break;
        }
        return Unit.f87273a;
    }
}
