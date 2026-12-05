package androidx.compose.ui.autofill;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import androidx.collection.c0;
import androidx.collection.p0;
import androidx.compose.ui.focus.z;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.semantics.v;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class c extends m implements androidx.compose.ui.semantics.p, androidx.compose.ui.focus.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f6861a;
    public final v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.platform.u f6862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.spatial.b f6863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f6864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f6865f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AutofillId f6866g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c0 f6867h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6868i;

    public c(t tVar, v vVar, androidx.compose.ui.platform.u uVar, androidx.compose.ui.spatial.b bVar, String str) {
        this.f6861a = tVar;
        this.b = vVar;
        this.f6862c = uVar;
        this.f6863d = bVar;
        this.f6864e = str;
        uVar.setImportantForAutofill(1);
        t tVarR = com.facebook.appevents.internal.e.r(uVar);
        AutofillId autofillId = tVarR != null ? (AutofillId) tVarR.f6878a : null;
        if (autofillId == null) {
            throw androidx.camera.camera2.internal.l.A("Required value was null.");
        }
        this.f6866g = autofillId;
        this.f6867h = new c0();
    }

    @Override // androidx.compose.ui.focus.i
    public final void a(z zVar, z zVar2) {
        f0 f0VarJ;
        androidx.compose.ui.semantics.n nVarX;
        f0 f0VarJ2;
        androidx.compose.ui.semantics.n nVarX2;
        if (zVar != null && (f0VarJ2 = androidx.compose.ui.node.k.j(zVar)) != null && (nVarX2 = f0VarJ2.x()) != null) {
            p0 p0Var = nVarX2.f8241a;
            if (p0Var.b(androidx.compose.ui.semantics.m.f8234g) || p0Var.b(androidx.compose.ui.semantics.m.f8235h)) {
                this.f6861a.g(this.f6862c, f0VarJ2.b);
            }
        }
        if (zVar2 == null || (f0VarJ = androidx.compose.ui.node.k.j(zVar2)) == null || (nVarX = f0VarJ.x()) == null) {
            return;
        }
        p0 p0Var2 = nVarX.f8241a;
        if (p0Var2.b(androidx.compose.ui.semantics.m.f8234g) || p0Var2.b(androidx.compose.ui.semantics.m.f8235h)) {
            final int i2 = f0VarJ.b;
            this.f6863d.b.k(i2, new kotlin.jvm.functions.d() { // from class: androidx.compose.ui.autofill.AndroidAutofillManager$onFocusChanged$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.d
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    int iIntValue = ((Number) obj).intValue();
                    int iIntValue2 = ((Number) obj2).intValue();
                    int iIntValue3 = ((Number) obj3).intValue();
                    int iIntValue4 = ((Number) obj4).intValue();
                    c cVar = this.b;
                    cVar.f6861a.f(cVar.f6862c, i2, new Rect(iIntValue, iIntValue2, iIntValue3, iIntValue4));
                    return Unit.f87273a;
                }
            });
        }
    }

    public final void b(SparseArray sparseArray) {
        androidx.compose.ui.semantics.n nVarX;
        Function1 function1;
        Function1 function2;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            int iKeyAt = sparseArray.keyAt(i2);
            AutofillValue autofillValueC = androidx.compose.runtime.f.c(sparseArray.get(iKeyAt));
            f0 f0Var = (f0) this.b.f8253c.b(iKeyAt);
            if (f0Var != null && (nVarX = f0Var.x()) != null) {
                androidx.compose.ui.semantics.a aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVarX, androidx.compose.ui.semantics.m.f8234g);
                if (aVar != null && (function2 = (Function1) aVar.b) != null) {
                }
                androidx.compose.ui.semantics.a aVar2 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVarX, androidx.compose.ui.semantics.m.f8235h);
                if (aVar2 != null && (function1 = (Function1) aVar2.b) != null) {
                }
            }
        }
    }

    public final void c(final f0 f0Var) {
        this.f6863d.b.k(f0Var.b, new kotlin.jvm.functions.d() { // from class: androidx.compose.ui.autofill.AndroidAutofillManager$requestAutofill$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.d
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                int iIntValue = ((Number) obj).intValue();
                int iIntValue2 = ((Number) obj2).intValue();
                int iIntValue3 = ((Number) obj3).intValue();
                int iIntValue4 = ((Number) obj4).intValue();
                c cVar = this.b;
                Rect rect = cVar.f6865f;
                rect.set(iIntValue, iIntValue2, iIntValue3, iIntValue4);
                cVar.f6861a.i(cVar.f6862c, f0Var.b, rect);
                return Unit.f87273a;
            }
        });
    }
}
