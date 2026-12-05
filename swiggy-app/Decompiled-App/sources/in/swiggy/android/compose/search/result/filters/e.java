package in.swiggy.android.compose.search.result.filters;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.widget.compose.kit.c2;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements in.swiggy.android.widget.compose.kit.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f36701a;

    public e(a aVar) {
        this.f36701a = aVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.e0
    public final void a(c2 c2Var, in.swiggy.android.widget.compose.kit.k0 k0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(245372199);
        int i4 = 2;
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? i0Var.g(this) : i0Var.i(this) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i5 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 1027) != 1026)) {
            f fVar = (f) c2Var;
            h1 h1VarW = androidx.compose.runtime.t.w(fVar, i0Var);
            i0 i0Var2 = fVar.f36705d;
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(i0Var2.f36747i, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(i0Var2.f36749k, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            y2 y2Var = (y2) i0Var.k(in.swiggy.android.widget.compose.kit.d0.f69864a);
            boolean zG = i0Var.g(y2Var) | i0Var.g(h1VarW);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = new in.swiggy.android.compose.search.navigation.h0(1, h1VarW, y2Var);
                i0Var.t0(objU);
            }
            Function0 function0 = (Function0) objU;
            h0 h0Var = (h0) y2VarCollectAsStateWithLifecycle.getValue();
            boolean zG2 = i0Var.g(function0) | i0Var.g(h1VarW);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = new in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.e(function0, h1VarW, i5);
                i0Var.t0(objU2);
            }
            Function1 function1 = (Function1) objU2;
            boolean zG3 = i0Var.g(function0) | i0Var.g(h1VarW);
            Object objU3 = i0Var.U();
            if (zG3 || objU3 == w0Var) {
                objU3 = new in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.e(function0, h1VarW, i4);
                i0Var.t0(objU3);
            }
            Function1 function2 = (Function1) objU3;
            i0 i0Var3 = fVar.f36705d;
            boolean zI = i0Var.i(i0Var3);
            Object objU4 = i0Var.U();
            if (zI || objU4 == w0Var) {
                SearchInlineFiltersRenderer$Render$3$1 searchInlineFiltersRenderer$Render$3$1 = new SearchInlineFiltersRenderer$Render$3$1(1, i0Var3, i0.class, "onHorizontalScroll", "onHorizontalScroll(Lin/swiggy/android/widget/discovery/facets/compose/kit/DiscoveryFacetsHorizontalScrollState;)V", 0);
                i0Var.t0(searchInlineFiltersRenderer$Render$3$1);
                objU4 = searchInlineFiltersRenderer$Render$3$1;
            }
            n0.a(h0Var, function1, function2, (Function1) ((kotlin.reflect.f) objU4), function0, this.f36701a, i0Var2.b, i0Var2.f36741c, (c) y2VarCollectAsStateWithLifecycle2.getValue(), false, null, null, i0Var, 805568512, 0, 7168);
            i0Var = i0Var;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.internal.d(i2, 13, this, c2Var, k0Var, yVar);
        }
    }
}
