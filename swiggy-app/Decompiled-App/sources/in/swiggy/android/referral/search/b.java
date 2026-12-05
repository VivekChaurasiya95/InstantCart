package in.swiggy.android.referral.search;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.composer.feature.referral.data.w;
import in.swiggy.android.composer.feature.referral.data.y0;
import in.swiggy.android.composer.feature.referral.data.z0;
import in.swiggy.android.composer.feature.referral.ui.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.c;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    public final void a(final z0 z0Var, final w wVar, final y0 y0Var, final int i2, final boolean z, final Function1 function1, final c cVar, final Function2 function2, final Function2 function3, final Function1 function4, final Function0 function0, final c cVar2, final Function0 function5, final Function0 function6, m mVar, final int i3) {
        function1.getClass();
        cVar.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function0.getClass();
        cVar2.getClass();
        function5.getClass();
        function6.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-147877238);
        int i4 = i3 | (i0Var.i(z0Var) ? 4 : 2) | (i0Var.i(wVar) ? 32 : 16) | (i0Var.g(y0Var) ? 256 : 128) | (i0Var.e(i2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(cVar) ? 1048576 : 524288) | (i0Var.i(function2) ? 8388608 : 4194304) | (i0Var.i(function3) ? 67108864 : 33554432) | (i0Var.i(function4) ? 536870912 : 268435456);
        int i5 = (i0Var.i(function0) ? 4 : 2) | (i0Var.i(cVar2) ? 32 : 16);
        if (i0Var.Z(i4 & 1, ((306775187 & i4) == 306775186 && (i5 & 19) == 18) ? false : true)) {
            int i6 = i4 >> 6;
            e.s(z0Var, wVar, i2, function1, cVar, function2, function3, function4, y0Var, function0, cVar2, i0Var, ((i4 << 18) & 234881024) | (i4 & 14) | 72 | (i4 & 112) | ((i4 >> 3) & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | (3670016 & i6) | (i6 & 29360128) | ((i5 << 27) & 1879048192), (i5 >> 3) & 14);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(z0Var, wVar, y0Var, i2, z, function1, cVar, function2, function3, function4, function0, cVar2, function5, function6, i3) { // from class: in.swiggy.android.referral.search.a
                public final /* synthetic */ z0 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ w f62648c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ y0 f62649d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f62650e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f62651f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ Function1 f62652g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ c f62653h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ Function2 f62654i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ Function2 f62655j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ Function1 f62656k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ Function0 f62657l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                public final /* synthetic */ c f62658m;
                public final /* synthetic */ Function0 n;
                public final /* synthetic */ Function0 o;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = j.t(73);
                    this.f62647a.a(this.b, this.f62648c, this.f62649d, this.f62650e, this.f62651f, this.f62652g, this.f62653h, this.f62654i, this.f62655j, this.f62656k, this.f62657l, this.f62658m, this.n, this.o, (m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }
}
