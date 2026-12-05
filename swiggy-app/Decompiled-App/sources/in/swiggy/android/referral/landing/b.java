package in.swiggy.android.referral.landing;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.composer.feature.referral.ui.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62632a;

    public /* synthetic */ b(int i2) {
        this.f62632a = i2;
    }

    public final void a(final y2 y2Var, final int i2, final h1 h1Var, final Function1 function1, final Function1 function2, final Function1 function3, final Function2 function4, final Function0 function0, final Function0 function5, final Function1 function6, final Function0 function7, final Function2 function8, final Function0 function9, final Function2 function10, final Function1 function11, final Function0 function12, final Function0 function13, m mVar, final int i3) {
        i0 i0Var;
        i0 i0Var2;
        int i4 = this.f62632a;
        int i5 = Barcode.FORMAT_PDF417;
        boolean z = true;
        y2Var.getClass();
        h1Var.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function0.getClass();
        function5.getClass();
        function6.getClass();
        function7.getClass();
        function8.getClass();
        function9.getClass();
        function10.getClass();
        function11.getClass();
        function12.getClass();
        function13.getClass();
        switch (i4) {
            case 0:
                i0 i0Var3 = (i0) mVar;
                i0Var3.l0(1888510637);
                int i6 = i3 | (i0Var3.g(y2Var) ? 4 : 2) | (i0Var3.e(i2) ? 32 : 16) | (i0Var3.g(h1Var) ? 256 : 128) | (i0Var3.i(function1) ? 2048 : 1024) | (i0Var3.i(function2) ? 16384 : 8192) | (i0Var3.i(function3) ? 131072 : 65536) | (i0Var3.i(function4) ? 1048576 : 524288) | (i0Var3.i(function0) ? 8388608 : 4194304) | (i0Var3.i(function5) ? 67108864 : 33554432);
                int i7 = (i0Var3.i(function7) ? 4 : 2) | (i0Var3.i(function8) ? 32 : 16) | (i0Var3.i(function9) ? 256 : 128);
                if (!i0Var3.i(function10)) {
                    i5 = 1024;
                }
                int i8 = i7 | i5;
                if ((i6 & 38347923) == 38347922 && (i8 & 1171) == 1170) {
                    z = false;
                }
                if (i0Var3.Z(i6 & 1, z)) {
                    int i9 = i6 >> 3;
                    int i10 = i6 >> 9;
                    int i11 = i8 << 15;
                    i0Var = i0Var3;
                    c.k(y2Var, i2, function1, function2, function0, function7, function8, function10, function4, function9, function5, h1Var, function3, i0Var, (i6 & 126) | (i9 & 896) | (i9 & 7168) | (i10 & 57344) | (i11 & 458752) | (i11 & 3670016) | ((i8 << 12) & 29360128) | ((i6 << 6) & 234881024) | ((i8 << 21) & 1879048192), (i10 & 896) | (i9 & 112) | ((i6 >> 24) & 14));
                } else {
                    i0Var = i0Var3;
                    i0Var.c0();
                }
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i12 = 0;
                    y1VarW.f6839d = new Function2(this, y2Var, i2, h1Var, function1, function2, function3, function4, function0, function5, function6, function7, function8, function9, function10, function11, function12, function13, i3, i12) { // from class: in.swiggy.android.referral.landing.a

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f62620a;
                        public final /* synthetic */ y2 b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ int f62621c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ h1 f62622d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ Function1 f62623e;

                        /* JADX INFO: renamed from: f, reason: collision with root package name */
                        public final /* synthetic */ Function1 f62624f;

                        /* JADX INFO: renamed from: g, reason: collision with root package name */
                        public final /* synthetic */ Function1 f62625g;

                        /* JADX INFO: renamed from: h, reason: collision with root package name */
                        public final /* synthetic */ Function2 f62626h;

                        /* JADX INFO: renamed from: i, reason: collision with root package name */
                        public final /* synthetic */ Function0 f62627i;

                        /* JADX INFO: renamed from: j, reason: collision with root package name */
                        public final /* synthetic */ Function0 f62628j;

                        /* JADX INFO: renamed from: k, reason: collision with root package name */
                        public final /* synthetic */ Function1 f62629k;

                        /* JADX INFO: renamed from: l, reason: collision with root package name */
                        public final /* synthetic */ Function0 f62630l;

                        /* JADX INFO: renamed from: m, reason: collision with root package name */
                        public final /* synthetic */ Function2 f62631m;
                        public final /* synthetic */ Function0 n;
                        public final /* synthetic */ Function2 o;
                        public final /* synthetic */ Function1 p;
                        public final /* synthetic */ Function0 q;
                        public final /* synthetic */ Function0 r;
                        public final /* synthetic */ b s;

                        {
                            this.f62620a = i12;
                            this.s = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i13 = this.f62620a;
                            b bVar = this.s;
                            m mVar2 = (m) obj;
                            switch (i13) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    bVar.a(this.b, this.f62621c, this.f62622d, this.f62623e, this.f62624f, this.f62625g, this.f62626h, this.f62627i, this.f62628j, this.f62629k, this.f62630l, this.f62631m, this.n, this.o, this.p, this.q, this.r, mVar2, j.t(1));
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    bVar.a(this.b, this.f62621c, this.f62622d, this.f62623e, this.f62624f, this.f62625g, this.f62626h, this.f62627i, this.f62628j, this.f62629k, this.f62630l, this.f62631m, this.n, this.o, this.p, this.q, this.r, mVar2, j.t(1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
                break;
            default:
                i0 i0Var4 = (i0) mVar;
                i0Var4.l0(-915087251);
                int i13 = i3 | (i0Var4.g(y2Var) ? 4 : 2) | (i0Var4.e(i2) ? 32 : 16) | (i0Var4.i(function1) ? 2048 : 1024) | (i0Var4.i(function2) ? 16384 : 8192) | (i0Var4.i(function3) ? 131072 : 65536) | (i0Var4.i(function4) ? 1048576 : 524288) | (i0Var4.i(function0) ? 8388608 : 4194304) | (i0Var4.i(function6) ? 536870912 : 268435456);
                int i14 = (i0Var4.i(function7) ? 4 : 2) | (i0Var4.i(function8) ? 32 : 16) | (i0Var4.i(function9) ? 256 : 128);
                if (!i0Var4.i(function10)) {
                    i5 = 1024;
                }
                int i15 = i14 | i5 | (i0Var4.i(function11) ? 16384 : 8192) | (i0Var4.i(function12) ? 131072 : 65536) | (i0Var4.i(function13) ? 1048576 : 524288);
                if ((i13 & 273228819) == 273228818 && (599187 & i15) == 599186) {
                    z = false;
                }
                if (i0Var4.Z(i13 & 1, z)) {
                    int i16 = i13 >> 3;
                    int i17 = (i13 & 126) | (i16 & 896) | (i16 & 7168) | ((i13 >> 9) & 57344);
                    int i18 = i15 << 15;
                    int i19 = i15 >> 6;
                    i0Var2 = i0Var4;
                    in.swiggy.android.composer.feature.referral.ui.toing.a.c(y2Var, i2, function1, function2, function0, function7, function8, function10, function4, function9, function6, function3, function11, function12, function13, i0Var2, i17 | (i18 & 458752) | (i18 & 3670016) | ((i15 << 12) & 29360128) | ((i13 << 6) & 234881024) | ((i15 << 21) & 1879048192), ((i13 >> 27) & 14) | ((i13 >> 12) & 112) | (i19 & 896) | (i19 & 7168) | (i19 & 57344));
                } else {
                    i0Var2 = i0Var4;
                    i0Var2.c0();
                }
                y1 y1VarW2 = i0Var2.w();
                if (y1VarW2 != null) {
                    final int i20 = 1;
                    y1VarW2.f6839d = new Function2(this, y2Var, i2, h1Var, function1, function2, function3, function4, function0, function5, function6, function7, function8, function9, function10, function11, function12, function13, i3, i20) { // from class: in.swiggy.android.referral.landing.a

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f62620a;
                        public final /* synthetic */ y2 b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ int f62621c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ h1 f62622d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ Function1 f62623e;

                        /* JADX INFO: renamed from: f, reason: collision with root package name */
                        public final /* synthetic */ Function1 f62624f;

                        /* JADX INFO: renamed from: g, reason: collision with root package name */
                        public final /* synthetic */ Function1 f62625g;

                        /* JADX INFO: renamed from: h, reason: collision with root package name */
                        public final /* synthetic */ Function2 f62626h;

                        /* JADX INFO: renamed from: i, reason: collision with root package name */
                        public final /* synthetic */ Function0 f62627i;

                        /* JADX INFO: renamed from: j, reason: collision with root package name */
                        public final /* synthetic */ Function0 f62628j;

                        /* JADX INFO: renamed from: k, reason: collision with root package name */
                        public final /* synthetic */ Function1 f62629k;

                        /* JADX INFO: renamed from: l, reason: collision with root package name */
                        public final /* synthetic */ Function0 f62630l;

                        /* JADX INFO: renamed from: m, reason: collision with root package name */
                        public final /* synthetic */ Function2 f62631m;
                        public final /* synthetic */ Function0 n;
                        public final /* synthetic */ Function2 o;
                        public final /* synthetic */ Function1 p;
                        public final /* synthetic */ Function0 q;
                        public final /* synthetic */ Function0 r;
                        public final /* synthetic */ b s;

                        {
                            this.f62620a = i20;
                            this.s = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i110 = this.f62620a;
                            b bVar = this.s;
                            m mVar2 = (m) obj;
                            switch (i110) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    bVar.a(this.b, this.f62621c, this.f62622d, this.f62623e, this.f62624f, this.f62625g, this.f62626h, this.f62627i, this.f62628j, this.f62629k, this.f62630l, this.f62631m, this.n, this.o, this.p, this.q, this.r, mVar2, j.t(1));
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    bVar.a(this.b, this.f62621c, this.f62622d, this.f62623e, this.f62624f, this.f62625g, this.f62626h, this.f62627i, this.f62628j, this.f62629k, this.f62630l, this.f62631m, this.n, this.o, this.p, this.q, this.r, mVar2, j.t(1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
                break;
        }
    }
}
