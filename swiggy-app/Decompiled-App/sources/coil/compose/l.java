package coil.compose;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.platform.u1;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f13098a = new k();

    public static final void a(final Object obj, final String str, androidx.compose.ui.q qVar, Function1 function1, androidx.compose.ui.c cVar, androidx.compose.ui.layout.p pVar, b0 b0Var, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1423044094);
        androidx.compose.ui.q qVar2 = (i3 & 4) != 0 ? androidx.compose.ui.n.b : qVar;
        Function1 function2 = j.u;
        Function1 function3 = (i3 & 16) != 0 ? null : function1;
        androidx.compose.ui.c cVar2 = (i3 & 32) != 0 ? androidx.compose.ui.b.f6882e : cVar;
        final androidx.compose.ui.layout.p pVar2 = (i3 & 64) != 0 ? androidx.compose.ui.layout.o.b : pVar;
        final b0 b0Var2 = (i3 & 256) != 0 ? null : b0Var;
        int i4 = (i2 & (-1879055361)) << 3;
        b.a(obj, str, b.g(q.f13111a, i0Var), qVar2, AsyncImagePainter$Companion$DefaultTransform$1.b, function3, cVar2, pVar2, b0Var2, i0Var, (i2 & 112) | 520 | (i4 & 7168) | (458752 & i4) | (3670016 & i4) | (29360128 & i4) | (234881024 & i4) | (i4 & 1879048192), 0);
        y1 y1VarW = i0Var.w();
        if (y1VarW == null) {
            return;
        }
        final androidx.compose.ui.q qVar3 = qVar2;
        final Function1 function4 = function3;
        final androidx.compose.ui.c cVar3 = cVar2;
        y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: coil.compose.SingletonAsyncImageKt$AsyncImage$2

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ Function1 f13035e = AsyncImagePainter$Companion$DefaultTransform$1.b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                ((Number) obj3).intValue();
                l.a(obj, str, qVar3, function4, cVar3, pVar2, b0Var2, (androidx.compose.runtime.m) obj2, i2 | 1, i3);
                return Unit.f87273a;
            }
        };
    }

    public static final void b(final Object obj, final String str, final androidx.compose.ui.q qVar, androidx.compose.ui.graphics.painter.c cVar, androidx.compose.ui.graphics.painter.c cVar2, androidx.compose.ui.graphics.painter.c cVar3, Function1 function1, Function1 function2, androidx.compose.ui.c cVar4, androidx.compose.ui.layout.p pVar, b0 b0Var, androidx.compose.runtime.m mVar, final int i2, final int i3, final int i4) {
        androidx.compose.ui.graphics.painter.c cVar5;
        int i5;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1423046553);
        androidx.compose.ui.graphics.painter.c cVar6 = (i4 & 8) != 0 ? null : cVar;
        androidx.compose.ui.graphics.painter.c cVar7 = (i4 & 16) != 0 ? null : cVar2;
        if ((i4 & 32) != 0) {
            i5 = i2 & (-458753);
            cVar5 = cVar7;
        } else {
            cVar5 = cVar3;
            i5 = i2;
        }
        Function1 function3 = (i4 & 128) != 0 ? null : function1;
        Function1 function4 = (i4 & 256) != 0 ? null : function2;
        androidx.compose.ui.c cVar8 = (i4 & 512) != 0 ? androidx.compose.ui.b.f6882e : cVar4;
        androidx.compose.ui.layout.p pVar2 = (i4 & 1024) != 0 ? androidx.compose.ui.layout.o.b : pVar;
        b0 b0Var2 = (i4 & 4096) != 0 ? null : b0Var;
        int i6 = i5 << 3;
        int i7 = (i3 & (-7169)) << 3;
        b.b(obj, str, b.g(q.f13111a, i0Var), qVar, cVar6, cVar7, cVar5, function3, function4, cVar8, pVar2, b0Var2, i0Var, (i5 & 112) | 2392584 | (i6 & 7168) | (29360128 & i6) | (234881024 & i6) | (i6 & 1879048192), ((i5 >> 27) & 14) | (i7 & 112) | (i7 & 896) | (i7 & 7168));
        y1 y1VarW = i0Var.w();
        if (y1VarW == null) {
            return;
        }
        final androidx.compose.ui.graphics.painter.c cVar9 = cVar6;
        final androidx.compose.ui.graphics.painter.c cVar10 = cVar7;
        final androidx.compose.ui.graphics.painter.c cVar11 = cVar5;
        final Function1 function5 = function3;
        final Function1 function6 = function4;
        final androidx.compose.ui.c cVar12 = cVar8;
        final androidx.compose.ui.layout.p pVar3 = pVar2;
        final b0 b0Var3 = b0Var2;
        y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: coil.compose.SingletonAsyncImageKt$AsyncImage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                ((Number) obj3).intValue();
                int i8 = i2 | 1;
                int i9 = i3;
                int i10 = i4;
                l.b(obj, str, qVar, cVar9, cVar10, cVar11, function5, function6, cVar12, pVar3, b0Var3, (androidx.compose.runtime.m) obj2, i8, i9, i10);
                return Unit.f87273a;
            }
        };
    }

    public static final void c(final Object obj, final String str, final androidx.compose.ui.q qVar, kotlin.jvm.functions.d dVar, kotlin.jvm.functions.d dVar2, Function1 function1, final androidx.compose.ui.layout.p pVar, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-247983214);
        kotlin.jvm.functions.d dVar3 = (i3 & 8) != 0 ? null : dVar;
        kotlin.jvm.functions.d dVar4 = (i3 & 32) != 0 ? null : dVar2;
        final Function1 function2 = (i3 & 128) != 0 ? null : function1;
        int i4 = i2 << 3;
        b.d(obj, str, b.g(q.f13111a, i0Var), qVar, dVar3, dVar4, function2, pVar, i0Var, 568 | (57344 & i4) | (i4 & 3670016), 48);
        y1 y1VarW = i0Var.w();
        if (y1VarW == null) {
            return;
        }
        final kotlin.jvm.functions.d dVar5 = dVar3;
        final kotlin.jvm.functions.d dVar6 = dVar4;
        y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: coil.compose.SingletonSubcomposeAsyncImageKt$SubcomposeAsyncImage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                ((Number) obj3).intValue();
                l.c(obj, str, qVar, dVar5, dVar6, function2, pVar, (androidx.compose.runtime.m) obj2, i2 | 1, i3);
                return Unit.f87273a;
            }
        };
    }

    public static final j d(Object obj, coil.g gVar, Function1 function1, Function1 function2, androidx.compose.ui.layout.p pVar, androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.k0(294036008);
        coil.request.k kVarA = s.a(obj, i0Var);
        Object obj2 = kVarA.b;
        if (obj2 instanceof coil.request.i) {
            com.google.gson.internal.c.t("Unsupported type: ImageRequest.Builder. Did you forget to call ImageRequest.Builder.build()?");
            return null;
        }
        if (obj2 instanceof androidx.compose.ui.graphics.i) {
            e("ImageBitmap");
            throw null;
        }
        if (obj2 instanceof androidx.compose.ui.graphics.vector.f) {
            e("ImageVector");
            throw null;
        }
        if (obj2 instanceof androidx.compose.ui.graphics.painter.c) {
            e(ComposeSessionReplayConstants.PainterClassNames.PAINTER);
            throw null;
        }
        if (kVarA.f13352c != null) {
            com.google.gson.internal.c.t("request.target must be null.");
            return null;
        }
        i0Var.k0(-3687241);
        Object objU = i0Var.U();
        if (objU == androidx.compose.runtime.l.f6605a) {
            objU = new j(kVarA, gVar);
            i0Var.t0(objU);
        }
        i0Var.s(false);
        j jVar = (j) objU;
        jVar.f13097m = function1;
        jVar.n = function2;
        jVar.o = pVar;
        jVar.p = 1;
        jVar.q = ((Boolean) i0Var.k(u1.f8147a)).booleanValue();
        ((w2) jVar.t).setValue(gVar);
        ((w2) jVar.s).setValue(kVarA);
        jVar.b();
        i0Var.s(false);
        return jVar;
    }

    public static void e(String str) {
        throw new IllegalArgumentException(w.n("Unsupported type: ", str, ". ", w.D("If you wish to display this ", str, ", use androidx.compose.foundation.Image.")));
    }
}
