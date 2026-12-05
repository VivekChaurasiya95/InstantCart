package androidx.compose.ui.draganddrop;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import androidx.compose.ui.graphics.y;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends View.DragShadowBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.unit.e f6917a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f6918c;

    public c(androidx.compose.ui.unit.e eVar, long j2, Function1 function1) {
        this.f6917a = eVar;
        this.b = j2;
        this.f6918c = function1;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onDrawShadow(Canvas canvas) {
        androidx.compose.ui.graphics.drawscope.b bVar = new androidx.compose.ui.graphics.drawscope.b();
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        Canvas canvas2 = androidx.compose.ui.graphics.d.f7078a;
        androidx.compose.ui.graphics.c cVar = new androidx.compose.ui.graphics.c();
        cVar.f7024a = canvas;
        androidx.compose.ui.graphics.drawscope.a aVar = bVar.f7083a;
        androidx.compose.ui.unit.d dVar = aVar.f7080a;
        LayoutDirection layoutDirection2 = aVar.b;
        y yVar = aVar.f7081c;
        long j2 = aVar.f7082d;
        aVar.f7080a = this.f6917a;
        aVar.b = layoutDirection;
        aVar.f7081c = cVar;
        aVar.f7082d = this.b;
        cVar.save();
        this.f6918c.invoke(bVar);
        cVar.a();
        aVar.f7080a = dVar;
        aVar.b = layoutDirection2;
        aVar.f7081c = yVar;
        aVar.f7082d = j2;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onProvideShadowMetrics(Point point, Point point2) {
        long j2 = this.b;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
        androidx.compose.ui.unit.e eVar = this.f6917a;
        point.set(eVar.S(fIntBitsToFloat / eVar.l0()), eVar.S(Float.intBitsToFloat((int) (j2 & 4294967295L)) / eVar.l0()));
        point2.set(point.x / 2, point.y / 2);
    }
}
