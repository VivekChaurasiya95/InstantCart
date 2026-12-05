package androidx.compose.ui.graphics.vector;

import android.graphics.Bitmap;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends b0 {
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f7286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f7288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function0 f7289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h1 f7290g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.compose.ui.graphics.q f7291h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h1 f7292i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f7293j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f7294k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f7295l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function1 f7296m;

    public d0(c cVar) {
        this.b = cVar;
        cVar.f7266i = new Function1<b0, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComponent$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                d0 d0Var = this.b;
                d0Var.f7287d = true;
                d0Var.f7289f.invoke();
                return Unit.f87273a;
            }
        };
        this.f7286c = "";
        this.f7287d = true;
        this.f7288e = new a();
        this.f7289f = VectorComponent$invalidateCallback$1.b;
        this.f7290g = androidx.compose.runtime.t.p(null);
        this.f7292i = androidx.compose.runtime.t.p(new androidx.compose.ui.geometry.e(0L));
        this.f7293j = 9205357640488583168L;
        this.f7294k = 1.0f;
        this.f7295l = 1.0f;
        this.f7296m = new VectorComponent$drawVectorBlock$1(this);
    }

    @Override // androidx.compose.ui.graphics.vector.b0
    public final void a(androidx.compose.ui.graphics.drawscope.d dVar) {
        e(dVar, 1.0f, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0071  */
    /* JADX WARN: Code duplicated, block: B:38:0x0080  */
    /* JADX WARN: Code duplicated, block: B:40:0x008c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0123  */
    public final void e(androidx.compose.ui.graphics.drawscope.d dVar, float f2, androidx.compose.ui.graphics.b0 b0Var) {
        int i2;
        androidx.compose.ui.graphics.q qVar;
        androidx.compose.ui.graphics.i iVarF;
        char c2;
        long j2;
        long jC;
        androidx.compose.ui.graphics.b0 b0Var2;
        int iF;
        int i3;
        int i4;
        c cVar = this.b;
        boolean z = cVar.f7261d;
        h1 h1Var = this.f7290g;
        if (!z || cVar.f7262e == 16) {
            i2 = 0;
        } else {
            androidx.compose.ui.graphics.b0 b0Var3 = (androidx.compose.ui.graphics.b0) ((w2) h1Var).getValue();
            EmptyList emptyList = i0.f7348a;
            if (!(b0Var3 instanceof androidx.compose.ui.graphics.q) ? b0Var3 == null : (i4 = ((androidx.compose.ui.graphics.q) b0Var3).f7215c) == 5 || i4 == 3) {
                i2 = 0;
            } else if (!(b0Var instanceof androidx.compose.ui.graphics.q) ? b0Var == null : (i3 = ((androidx.compose.ui.graphics.q) b0Var).f7215c) == 5 || i3 == 3) {
                i2 = 0;
            } else {
                i2 = 1;
            }
        }
        boolean z2 = this.f7287d;
        a aVar = this.f7288e;
        if (z2 || !androidx.compose.ui.geometry.e.a(this.f7293j, dVar.h())) {
            if (i2 == 1) {
                jC = cVar.f7262e;
                EmptyList emptyList2 = i0.f7348a;
                if (androidx.compose.ui.graphics.a0.e(jC) != 1.0f) {
                    jC = androidx.compose.ui.graphics.a0.c(1.0f, jC, 14);
                }
                qVar = new androidx.compose.ui.graphics.q(jC, 5);
            } else {
                qVar = null;
            }
            this.f7291h = qVar;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.h() >> 32));
            h1 h1Var2 = this.f7292i;
            this.f7294k = fIntBitsToFloat / Float.intBitsToFloat((int) (((androidx.compose.ui.geometry.e) ((w2) h1Var2).getValue()).f7003a >> 32));
            this.f7295l = Float.intBitsToFloat((int) (dVar.h() & 4294967295L)) / Float.intBitsToFloat((int) (((androidx.compose.ui.geometry.e) ((w2) h1Var2).getValue()).f7003a & 4294967295L));
            long jCeil = (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (dVar.h() >> 32))))) << 32) | (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (dVar.h() & 4294967295L))))) & 4294967295L);
            LayoutDirection layoutDirection = dVar.getLayoutDirection();
            iVarF = aVar.f7251a;
            androidx.compose.ui.graphics.c cVarA = aVar.b;
            if (iVarF != null || cVarA == null) {
                c2 = ' ';
                j2 = 4294967295L;
            } else {
                int i5 = (int) (jCeil >> 32);
                Bitmap bitmap = iVarF.f7116a;
                c2 = ' ';
                j2 = 4294967295L;
                if (i5 > bitmap.getWidth() || ((int) (jCeil & 4294967295L)) > bitmap.getHeight() || aVar.f7253d != i2) {
                }
                aVar.f7252c = jCeil;
                androidx.compose.ui.graphics.drawscope.b bVar = aVar.f7254e;
                long jG0 = com.facebook.appevents.cloudbridge.c.g0(jCeil);
                androidx.compose.ui.graphics.drawscope.a aVar2 = bVar.f7083a;
                androidx.compose.ui.unit.d dVar2 = aVar2.f7080a;
                LayoutDirection layoutDirection2 = aVar2.b;
                androidx.compose.ui.graphics.y yVar = aVar2.f7081c;
                androidx.compose.ui.graphics.c cVar2 = cVarA;
                long j3 = aVar2.f7082d;
                aVar2.f7080a = dVar;
                aVar2.b = layoutDirection;
                aVar2.f7081c = cVar2;
                aVar2.f7082d = jG0;
                cVar2.save();
                androidx.compose.ui.graphics.drawscope.d.j(bVar, androidx.compose.ui.graphics.a0.b, 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 62);
                ((VectorComponent$drawVectorBlock$1) this.f7296m).invoke(bVar);
                cVar2.a();
                androidx.compose.ui.graphics.drawscope.a aVar3 = bVar.f7083a;
                aVar3.f7080a = dVar2;
                aVar3.b = layoutDirection2;
                aVar3.f7081c = yVar;
                aVar3.f7082d = j3;
                iVarF.f7116a.prepareToDraw();
                this.f7287d = false;
                this.f7293j = dVar.h();
            }
            iVarF = com.google.android.play.core.appupdate.b.F((int) (jCeil >> c2), (int) (jCeil & j2), i2, 24);
            cVarA = com.facebook.appevents.internal.e.a(iVarF);
            aVar.f7251a = iVarF;
            aVar.b = cVarA;
            aVar.f7253d = i2;
            aVar.f7252c = jCeil;
            androidx.compose.ui.graphics.drawscope.b bVar2 = aVar.f7254e;
            long jG1 = com.facebook.appevents.cloudbridge.c.g0(jCeil);
            androidx.compose.ui.graphics.drawscope.a aVar4 = bVar2.f7083a;
            androidx.compose.ui.unit.d dVar3 = aVar4.f7080a;
            LayoutDirection layoutDirection3 = aVar4.b;
            androidx.compose.ui.graphics.y yVar2 = aVar4.f7081c;
            androidx.compose.ui.graphics.c cVar3 = cVarA;
            long j4 = aVar4.f7082d;
            aVar4.f7080a = dVar;
            aVar4.b = layoutDirection;
            aVar4.f7081c = cVar3;
            aVar4.f7082d = jG1;
            cVar3.save();
            androidx.compose.ui.graphics.drawscope.d.j(bVar2, androidx.compose.ui.graphics.a0.b, 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 62);
            ((VectorComponent$drawVectorBlock$1) this.f7296m).invoke(bVar2);
            cVar3.a();
            androidx.compose.ui.graphics.drawscope.a aVar5 = bVar2.f7083a;
            aVar5.f7080a = dVar3;
            aVar5.b = layoutDirection3;
            aVar5.f7081c = yVar2;
            aVar5.f7082d = j4;
            iVarF.f7116a.prepareToDraw();
            this.f7287d = false;
            this.f7293j = dVar.h();
        } else {
            androidx.compose.ui.graphics.i iVar = aVar.f7251a;
            if (iVar != null) {
                Bitmap.Config config = iVar.f7116a.getConfig();
                config.getClass();
                iF = androidx.compose.ui.autofill.s.f(config);
            } else {
                iF = 0;
            }
            if (i2 != iF) {
                if (i2 == 1) {
                    jC = cVar.f7262e;
                    EmptyList emptyList3 = i0.f7348a;
                    if (androidx.compose.ui.graphics.a0.e(jC) != 1.0f) {
                        jC = androidx.compose.ui.graphics.a0.c(1.0f, jC, 14);
                    }
                    qVar = new androidx.compose.ui.graphics.q(jC, 5);
                } else {
                    qVar = null;
                }
                this.f7291h = qVar;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (dVar.h() >> 32));
                h1 h1Var3 = this.f7292i;
                this.f7294k = fIntBitsToFloat2 / Float.intBitsToFloat((int) (((androidx.compose.ui.geometry.e) ((w2) h1Var3).getValue()).f7003a >> 32));
                this.f7295l = Float.intBitsToFloat((int) (dVar.h() & 4294967295L)) / Float.intBitsToFloat((int) (((androidx.compose.ui.geometry.e) ((w2) h1Var3).getValue()).f7003a & 4294967295L));
                long jCeil2 = (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (dVar.h() >> 32))))) << 32) | (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (dVar.h() & 4294967295L))))) & 4294967295L);
                LayoutDirection layoutDirection4 = dVar.getLayoutDirection();
                iVarF = aVar.f7251a;
                androidx.compose.ui.graphics.c cVarA2 = aVar.b;
                if (iVarF != null) {
                    c2 = ' ';
                    j2 = 4294967295L;
                    iVarF = com.google.android.play.core.appupdate.b.F((int) (jCeil2 >> c2), (int) (jCeil2 & j2), i2, 24);
                    cVarA2 = com.facebook.appevents.internal.e.a(iVarF);
                    aVar.f7251a = iVarF;
                    aVar.b = cVarA2;
                    aVar.f7253d = i2;
                } else {
                    c2 = ' ';
                    j2 = 4294967295L;
                    iVarF = com.google.android.play.core.appupdate.b.F((int) (jCeil2 >> c2), (int) (jCeil2 & j2), i2, 24);
                    cVarA2 = com.facebook.appevents.internal.e.a(iVarF);
                    aVar.f7251a = iVarF;
                    aVar.b = cVarA2;
                    aVar.f7253d = i2;
                }
                aVar.f7252c = jCeil2;
                androidx.compose.ui.graphics.drawscope.b bVar3 = aVar.f7254e;
                long jG2 = com.facebook.appevents.cloudbridge.c.g0(jCeil2);
                androidx.compose.ui.graphics.drawscope.a aVar6 = bVar3.f7083a;
                androidx.compose.ui.unit.d dVar4 = aVar6.f7080a;
                LayoutDirection layoutDirection5 = aVar6.b;
                androidx.compose.ui.graphics.y yVar3 = aVar6.f7081c;
                androidx.compose.ui.graphics.c cVar4 = cVarA2;
                long j5 = aVar6.f7082d;
                aVar6.f7080a = dVar;
                aVar6.b = layoutDirection4;
                aVar6.f7081c = cVar4;
                aVar6.f7082d = jG2;
                cVar4.save();
                androidx.compose.ui.graphics.drawscope.d.j(bVar3, androidx.compose.ui.graphics.a0.b, 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 62);
                ((VectorComponent$drawVectorBlock$1) this.f7296m).invoke(bVar3);
                cVar4.a();
                androidx.compose.ui.graphics.drawscope.a aVar7 = bVar3.f7083a;
                aVar7.f7080a = dVar4;
                aVar7.b = layoutDirection5;
                aVar7.f7081c = yVar3;
                aVar7.f7082d = j5;
                iVarF.f7116a.prepareToDraw();
                this.f7287d = false;
                this.f7293j = dVar.h();
            }
        }
        if (b0Var != null) {
            b0Var2 = b0Var;
        } else {
            b0Var2 = ((androidx.compose.ui.graphics.b0) ((w2) h1Var).getValue()) != null ? (androidx.compose.ui.graphics.b0) ((w2) h1Var).getValue() : this.f7291h;
        }
        androidx.compose.ui.graphics.i iVar2 = aVar.f7251a;
        if (iVar2 == null) {
            androidx.compose.ui.internal.a.c("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
        androidx.compose.ui.graphics.drawscope.d.E(dVar, iVar2, aVar.f7252c, 0L, f2, b0Var2, 0, 858);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Params: \tname: ");
        sb.append(this.f7286c);
        sb.append("\n\tviewportWidth: ");
        h1 h1Var = this.f7292i;
        sb.append(Float.intBitsToFloat((int) (((androidx.compose.ui.geometry.e) ((w2) h1Var).getValue()).f7003a >> 32)));
        sb.append("\n\tviewportHeight: ");
        sb.append(Float.intBitsToFloat((int) (((androidx.compose.ui.geometry.e) ((w2) h1Var).getValue()).f7003a & 4294967295L)));
        sb.append("\n");
        return sb.toString();
    }
}
