package in.swiggy.android.compose.search.screen;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import kotlin.Unit;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f37313a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f37314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f37315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f37316e;

    public e(f fVar, boolean z, d dVar, float f2, float f3) {
        this.f37313a = fVar;
        this.b = z;
        this.f37314c = dVar;
        this.f37315d = f2;
        this.f37316e = f3;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        Float fA;
        float fFloatValue;
        float f2;
        c cVar = (c) obj;
        d dVar2 = this.f37314c;
        boolean z = dVar2.b;
        f fVar = this.f37313a;
        c cVar2 = fVar.f37323g;
        h1 h1Var = fVar.f37328l;
        h1 h1Var2 = fVar.b;
        h1 h1Var3 = fVar.f37318a;
        fVar.f37323g = cVar;
        float f3 = this.f37316e;
        float f4 = this.f37315d;
        if (cVar2 != null) {
            int i2 = cVar2.f37289a;
            if (this.b) {
                int i3 = cVar.f37289a;
                int i4 = cVar.b;
                if (i3 != i2 || i4 != cVar2.b) {
                    Float fA2 = cVar.a(cVar2);
                    if (fA2 != null) {
                        fFloatValue = fA2.floatValue();
                    } else {
                        fFloatValue = i3 > i2 ? f4 + 1.0f : (-f4) - 1.0f;
                    }
                    boolean z2 = dVar2.f37296a;
                    if (z) {
                        fVar.e(kotlin.ranges.r.c(fVar.a() + (fA2 != null ? fA2.floatValue() : fFloatValue), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((Number) ((w2) h1Var).getValue()).intValue()));
                    } else {
                        fVar.e(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    }
                    fVar.f37324h += fFloatValue;
                    fVar.f37325i += fFloatValue;
                    if (fA2 != null) {
                        f2 = fVar.f37327k + fFloatValue;
                    } else {
                        f2 = i3 == 0 ? i4 : f3 + 1.0f;
                    }
                    fVar.f37327k = f2;
                    if (i3 == 0 && !z2) {
                        fVar.f37327k = i4;
                    } else if (z2 && cVar.f37292e) {
                        fVar.f37327k = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        fVar.f37324h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    boolean z3 = i3 == 0 && fVar.f37327k < f3;
                    if (z2) {
                        ((w2) h1Var3).setValue(Boolean.TRUE);
                        ((w2) h1Var2).setValue(Boolean.valueOf(z3));
                    } else {
                        float f5 = fVar.f37324h;
                        if (f5 > f4 && !z3) {
                            Boolean bool = Boolean.FALSE;
                            ((w2) h1Var3).setValue(bool);
                            ((w2) h1Var2).setValue(bool);
                        } else if (f5 < (-f4) || z3) {
                            ((w2) h1Var3).setValue(Boolean.TRUE);
                            ((w2) h1Var2).setValue(Boolean.valueOf(z3));
                        }
                    }
                    float f6 = fVar.f37325i;
                    if (f6 > f4 && !z3) {
                        fVar.c(false);
                        fVar.f37325i = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    } else if (f6 < (-f4) || z3) {
                        fVar.c(true);
                        fVar.f37325i = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    float f7 = fVar.f37324h;
                    if ((f7 > f4 && !z3) || f7 < (-f4) || z3) {
                        fVar.f37324h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    return Unit.f87273a;
                }
            }
        }
        if (cVar2 != null && z) {
            Float fA3 = cVar.a(cVar2);
            fVar.e(kotlin.ranges.r.c(fVar.a() + (fA3 != null ? fA3.floatValue() : 0.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((Number) ((w2) h1Var).getValue()).intValue()));
        } else if (!z) {
            fVar.e(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        float fFloatValue2 = fVar.f37325i + ((cVar2 == null || (fA = cVar.a(cVar2)) == null) ? 0.0f : fA.floatValue());
        fVar.f37325i = fFloatValue2;
        if (fFloatValue2 > f4) {
            fVar.c(false);
            fVar.f37325i = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else if (fFloatValue2 < (-f4) || (cVar.f37289a == 0 && cVar.b < f3)) {
            fVar.c(true);
            fVar.f37325i = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        return Unit.f87273a;
    }
}
