package androidx.compose.ui.graphics.layer;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;
import androidx.compose.ui.graphics.y;
import androidx.compose.ui.graphics.z;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends View {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final k f7180k = new k(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.graphics.layer.view.a f7181a;
    public final z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.graphics.drawscope.b f7182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Outline f7184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7185f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.compose.ui.unit.d f7186g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public LayoutDirection f7187h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function1 f7188i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f7189j;

    public l(androidx.compose.ui.graphics.layer.view.a aVar, z zVar, androidx.compose.ui.graphics.drawscope.b bVar) {
        super(aVar.getContext());
        this.f7181a = aVar;
        this.b = zVar;
        this.f7182c = bVar;
        setOutlineProvider(f7180k);
        this.f7185f = true;
        this.f7186g = androidx.compose.ui.graphics.drawscope.c.f7086a;
        this.f7187h = LayoutDirection.Ltr;
        d.f7145a.getClass();
        this.f7188i = GraphicsLayerImpl$Companion$DefaultDrawBlock$1.b;
        setWillNotDraw(false);
        setClipBounds(null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        z zVar = this.b;
        androidx.compose.ui.graphics.c cVar = zVar.f7448a;
        Canvas canvas2 = cVar.f7024a;
        cVar.f7024a = canvas;
        androidx.compose.ui.unit.d dVar = this.f7186g;
        LayoutDirection layoutDirection = this.f7187h;
        float width = getWidth();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(getHeight())) & 4294967295L) | (Float.floatToRawIntBits(width) << 32);
        b bVar = this.f7189j;
        Function1 function1 = this.f7188i;
        androidx.compose.ui.graphics.drawscope.b bVar2 = this.f7182c;
        androidx.compose.ui.unit.d dVarQ = bVar2.x0().q();
        LayoutDirection layoutDirectionW = bVar2.x0().w();
        y yVarK = bVar2.x0().k();
        long jY = bVar2.x0().y();
        b bVar3 = (b) bVar2.x0().f12685c;
        androidx.work.impl.model.z zVarX0 = bVar2.x0();
        zVarX0.P(dVar);
        zVarX0.R(layoutDirection);
        zVarX0.O(cVar);
        zVarX0.T(jFloatToRawIntBits);
        zVarX0.f12685c = bVar;
        cVar.save();
        try {
            function1.invoke(bVar2);
            cVar.a();
            androidx.work.impl.model.z zVarX1 = bVar2.x0();
            zVarX1.P(dVarQ);
            zVarX1.R(layoutDirectionW);
            zVarX1.O(yVarK);
            zVarX1.T(jY);
            zVarX1.f12685c = bVar3;
            zVar.f7448a.f7024a = canvas2;
            this.f7183d = false;
        } catch (Throwable th) {
            cVar.a();
            androidx.work.impl.model.z zVarX2 = bVar2.x0();
            zVarX2.P(dVarQ);
            zVarX2.R(layoutDirectionW);
            zVarX2.O(yVarK);
            zVarX2.T(jY);
            zVarX2.f12685c = bVar3;
            throw th;
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    public final boolean getCanUseCompositingLayer$ui_graphics() {
        return this.f7185f;
    }

    @NotNull
    public final z getCanvasHolder() {
        return this.b;
    }

    @NotNull
    public final View getOwnerView() {
        return this.f7181a;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f7185f;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.f7183d) {
            return;
        }
        this.f7183d = true;
        super.invalidate();
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
    }

    public final void setCanUseCompositingLayer$ui_graphics(boolean z) {
        if (this.f7185f != z) {
            this.f7185f = z;
            invalidate();
        }
    }

    public final void setInvalidated(boolean z) {
        this.f7183d = z;
    }
}
