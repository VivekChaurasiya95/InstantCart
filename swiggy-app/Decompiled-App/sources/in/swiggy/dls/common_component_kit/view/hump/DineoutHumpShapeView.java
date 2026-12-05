package in.swiggy.dls.common_component_kit.view.hump;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.shape.e;
import com.google.android.material.shape.i;
import com.google.android.material.shape.l;
import com.google.android.material.shape.o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.math.c;
import kotlin.ranges.r;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class DineoutHumpShapeView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f79897a;
    public a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutHumpShapeView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f79897a = new i();
        this.b = new a(36.0f, 7.0f, 36.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -16484290);
        setWillNotDraw(false);
        b();
    }

    public final float a(float f2) {
        return f2 * getResources().getDisplayMetrics().density;
    }

    public final void b() {
        float fA = a(this.b.f79898a);
        float fA2 = a(this.b.b);
        float fA3 = a(this.b.f79899c);
        float fA4 = a(this.b.f79900d);
        float fA5 = a(this.b.f79901e);
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(this.b.f79902f);
        i iVar = this.f79897a;
        iVar.l(colorStateListValueOf);
        l lVar = new l();
        l lVar2 = new l();
        l lVar3 = new l();
        l lVar4 = new l();
        com.google.android.material.shape.a aVar = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.a aVar2 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        e eVar = new e(0);
        e eVar2 = new e(0);
        e eVar3 = new e(0);
        b bVar = new b(fA, fA2, fA3);
        com.google.android.material.shape.a aVar3 = new com.google.android.material.shape.a(fA4);
        com.google.android.material.shape.a aVar4 = new com.google.android.material.shape.a(fA5);
        o oVar = new o();
        oVar.f22339a = lVar;
        oVar.b = lVar2;
        oVar.f22340c = lVar3;
        oVar.f22341d = lVar4;
        oVar.f22342e = aVar;
        oVar.f22343f = aVar2;
        oVar.f22344g = aVar4;
        oVar.f22345h = aVar3;
        oVar.f22346i = bVar;
        oVar.f22347j = eVar;
        oVar.f22348k = eVar2;
        oVar.f22349l = eVar3;
        iVar.setShapeAppearanceModel(oVar);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        int iD = r.d(c.b(a(this.b.f79899c)), 0, getHeight());
        int width = getWidth();
        int height = getHeight();
        i iVar = this.f79897a;
        iVar.setBounds(0, iD, width, height);
        iVar.draw(canvas);
    }

    public final void setDataModel(@NotNull a aVar) {
        aVar.getClass();
        this.b = aVar;
        b();
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DineoutHumpShapeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DineoutHumpShapeView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ DineoutHumpShapeView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
