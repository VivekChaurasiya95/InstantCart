package androidx.compose.foundation;

import com.google.mlkit.genai.common.GenAiException;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k2 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3519a;

    public /* synthetic */ k2(int i2) {
        this.f3519a = i2;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0349 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0344 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0346 A[LOOP:0: B:80:0x02ff->B:93:0x0346, LOOP_END] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3519a) {
            case 0:
                return Integer.valueOf(((l2) obj2).g());
            case 1:
                androidx.compose.foundation.lazy.d0 d0Var = (androidx.compose.foundation.lazy.d0) obj2;
                return kotlin.collections.a0.j(Integer.valueOf(d0Var.f3759e.a()), Integer.valueOf(d0Var.f3759e.b()));
            case 2:
                ((Integer) obj2).intValue();
                return new androidx.compose.foundation.lazy.grid.b(androidx.compose.foundation.lazy.grid.n.a(1));
            case 3:
                androidx.compose.foundation.lazy.grid.y yVar = (androidx.compose.foundation.lazy.grid.y) obj2;
                return kotlin.collections.a0.j(Integer.valueOf(yVar.f3882d.a()), Integer.valueOf(yVar.f3882d.b()));
            case 4:
                androidx.compose.foundation.lazy.grid.y yVar2 = (androidx.compose.foundation.lazy.grid.y) obj2;
                return kotlin.collections.a0.j(Integer.valueOf(yVar2.f3882d.a()), Integer.valueOf(yVar2.f3882d.b()));
            case 5:
                Map mapC = ((androidx.compose.foundation.lazy.layout.m1) obj2).c();
                if (mapC.isEmpty()) {
                    return null;
                }
                return mapC;
            case 6:
                androidx.compose.foundation.lazy.staggeredgrid.t tVar = ((androidx.compose.foundation.lazy.staggeredgrid.w) obj2).f4245c;
                return kotlin.collections.a0.j((int[]) tVar.f4234c, (int[]) tVar.f4235d);
            case 7:
                androidx.compose.foundation.pager.c cVar = (androidx.compose.foundation.pager.c) obj2;
                return kotlin.collections.a0.j(Integer.valueOf(cVar.f4370d.d()), Float.valueOf(kotlin.ranges.r.c(cVar.k(), -0.5f, 0.5f)), Integer.valueOf(cVar.n()));
            case 8:
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj2;
                if (!(h1Var instanceof androidx.compose.runtime.snapshots.o)) {
                    com.google.gson.internal.c.t("If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()");
                    return null;
                }
                androidx.compose.runtime.snapshots.o oVar = (androidx.compose.runtime.snapshots.o) h1Var;
                Object objInvoke = ((Function2) androidx.compose.ui.text.input.y.f8539d.b).invoke(lVar, oVar.getValue());
                if (objInvoke == null) {
                    return null;
                }
                androidx.compose.runtime.w0 w0VarE = oVar.e();
                w0VarE.getClass();
                return androidx.compose.runtime.t.o(objInvoke, w0VarE);
            case 9:
                androidx.compose.runtime.saveable.d dVar = (androidx.compose.runtime.saveable.d) obj2;
                Map map = dVar.f6677a;
                androidx.collection.p0 p0Var = dVar.b;
                Object[] objArr = p0Var.b;
                Object[] objArr2 = p0Var.f2183c;
                long[] jArr = p0Var.f2182a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j2 = jArr[i2];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((255 & j2) < 128) {
                                    int i5 = (i2 << 3) + i4;
                                    Object obj3 = objArr[i5];
                                    Map mapC2 = ((androidx.compose.runtime.saveable.f) objArr2[i5]).c();
                                    if (mapC2.isEmpty()) {
                                        map.remove(obj3);
                                    } else {
                                        map.put(obj3, mapC2);
                                    }
                                }
                                j2 >>= 8;
                            }
                            if (i3 == 8) {
                                if (i2 != length) {
                                    i2++;
                                }
                            }
                        } else if (i2 != length) {
                            i2++;
                        }
                    }
                }
                if (map.isEmpty()) {
                    return null;
                }
                return map;
            case 10:
                androidx.compose.ui.text.f0 f0Var = (androidx.compose.ui.text.f0) obj2;
                Boolean boolValueOf = Boolean.valueOf(f0Var.f8404a);
                androidx.work.impl.model.e eVar = androidx.compose.ui.text.q0.f8614a;
                return kotlin.collections.a0.e(boolValueOf, androidx.compose.ui.text.q0.a(new androidx.compose.ui.text.p(f0Var.b), androidx.compose.ui.text.s.f8629c, (androidx.compose.runtime.saveable.l) obj));
            case 11:
                return Integer.valueOf(((androidx.compose.ui.text.p) obj2).f8565a);
            case 12:
                return Integer.valueOf(((androidx.compose.ui.text.style.e) obj2).f8650a);
            case 13:
                androidx.compose.ui.text.style.r rVar = (androidx.compose.ui.text.style.r) obj2;
                return kotlin.collections.a0.e(androidx.compose.ui.text.q0.a(new androidx.compose.ui.text.style.q(rVar.f8672a), androidx.compose.ui.text.s.f8632f, (androidx.compose.runtime.saveable.l) obj), Boolean.valueOf(rVar.b));
            case 14:
                return Integer.valueOf(((androidx.compose.ui.text.style.q) obj2).f8669a);
            case 15:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                m1Var.getClass();
                aVar.getClass();
                com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var.b();
                if (aVar.e()) {
                    return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2031615));
                }
                aVar.b();
                throw null;
            case 16:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var2.getClass();
                aVar2.getClass();
                if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                    return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, aVar2.a(), null, null, null, 30719);
                }
                return null;
            case 17:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var3.getClass();
                aVar3.getClass();
                return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, aVar3.c(), null, 2093055));
            case 18:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var4.getClass();
                aVar4.getClass();
                if (m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                    return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var4, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, aVar4.a(), false, null, null, null, 31743);
                }
                return null;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var5.getClass();
                aVar5.getClass();
                if (m1Var5 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                    return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var5, null, null, null, null, 0, null, 0, null, null, null, aVar5.a(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 15359);
                }
                return null;
            case 20:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var6.getClass();
                aVar6.getClass();
                if (m1Var6 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                    return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var6, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, aVar6.a(), false, false, false, null, null, null, 32511);
                }
                return null;
            case 21:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var7.getClass();
                aVar7.getClass();
                if (m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                    return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var7, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, aVar7.a(), false, false, null, null, null, 32255);
                }
                return null;
            case 22:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var8.getClass();
                aVar8.getClass();
                return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var8, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var8.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar8.a(), null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097023));
            case 23:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var9.getClass();
                aVar9.getClass();
                if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.b0)) {
                    return null;
                }
                aVar9.b();
                throw null;
            case 24:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var10.getClass();
                aVar10.getClass();
                if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.b0)) {
                    return null;
                }
                aVar10.b();
                throw null;
            case 25:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var11.getClass();
                aVar11.getClass();
                if (!(m1Var11 instanceof com.swiggy.android.dw.schema.model.v2.b0)) {
                    return null;
                }
                aVar11.b();
                throw null;
            case 26:
                com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                aVar12.getClass();
                aVar12.b();
                throw null;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                aVar13.getClass();
                aVar13.b();
                throw null;
            case 28:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var12.getClass();
                aVar14.getClass();
                if (m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                    return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var12, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar14.e() ? null : Integer.valueOf(aVar14.d()), null, 0, false, false, false, false, null, null, null, 32735);
                }
                return null;
            default:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var13.getClass();
                aVar15.getClass();
                com.swiggy.android.dw.schema.model.v2.k1 k1VarB2 = m1Var13.b();
                if (aVar15.e()) {
                    return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var13, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 1835007));
                }
                aVar15.b();
                throw null;
        }
    }
}
