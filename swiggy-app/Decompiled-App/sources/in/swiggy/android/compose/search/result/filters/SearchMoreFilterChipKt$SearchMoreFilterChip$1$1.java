package in.swiggy.android.compose.search.result.filters;

import androidx.compose.animation.core.w1;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.v0;
import androidx.compose.runtime.h1;
import androidx.compose.ui.platform.f2;
import androidx.compose.ui.platform.j1;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.z0;
import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.filters.SearchMoreFilterChipKt$SearchMoreFilterChip$1$1", f = "SearchMoreFilterChip.kt", l = {168, MlKitException.CODE_SCANNER_TASK_IN_PROGRESS}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchMoreFilterChipKt$SearchMoreFilterChip$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {
    public final /* synthetic */ h1 A;
    public final /* synthetic */ h1 B;
    public final /* synthetic */ h1 C;
    public final /* synthetic */ h1 D;
    public final /* synthetic */ h1 E;
    public final /* synthetic */ h1 F;
    public final /* synthetic */ h1 G;
    public final /* synthetic */ androidx.compose.ui.focus.r H;
    public final /* synthetic */ h1 I;
    public final /* synthetic */ h1 J;
    public final /* synthetic */ h1 K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36610a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f36613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f36614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f36615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f36616h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f36617i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f36618j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f36619k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f36620l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f36621m;
    public final /* synthetic */ int n;
    public final /* synthetic */ int o;
    public final /* synthetic */ f2 p;
    public final /* synthetic */ androidx.compose.ui.focus.j q;
    public final /* synthetic */ h1 r;
    public final /* synthetic */ h1 s;
    public final /* synthetic */ h1 t;
    public final /* synthetic */ in.swiggy.android.widget.discovery.facets.compose.kit.b u;
    public final /* synthetic */ h1 v;
    public final /* synthetic */ z0 w;
    public final /* synthetic */ b1 x;
    public final /* synthetic */ androidx.compose.ui.unit.d y;
    public final /* synthetic */ h1 z;

    /* JADX INFO: renamed from: in.swiggy.android.compose.search.result.filters.SearchMoreFilterChipKt$SearchMoreFilterChip$1$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.filters.SearchMoreFilterChipKt$SearchMoreFilterChip$1$1$1", f = "SearchMoreFilterChip.kt", l = {MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/v0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/v0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<v0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f36622a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f36623c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Ref$IntRef f36624d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f36625e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f36626f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ int f36627g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ int f36628h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ h1 f36629i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ h1 f36630j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ h1 f36631k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i2, Ref$IntRef ref$IntRef, int i3, int i4, int i5, int i6, h1 h1Var, h1 h1Var2, h1 h1Var3, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f36623c = i2;
            this.f36624d = ref$IntRef;
            this.f36625e = i3;
            this.f36626f = i4;
            this.f36627g = i5;
            this.f36628h = i6;
            this.f36629i = h1Var;
            this.f36630j = h1Var2;
            this.f36631k = h1Var3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f36623c, this.f36624d, this.f36625e, this.f36626f, this.f36627g, this.f36628h, this.f36629i, this.f36630j, this.f36631k, dVar);
            anonymousClass1.b = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((v0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            v0 v0Var = (v0) this.b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f36622a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                w1 w1VarI = androidx.compose.animation.core.c.i(280, 0, new androidx.compose.animation.core.x(12), 2);
                k kVar = new k(this.f36623c, v0Var, this.f36624d, this.f36625e, this.f36626f, this.f36627g, this.f36628h, this.f36629i, this.f36630j, this.f36631k);
                this.b = null;
                this.f36622a = 1;
                if (androidx.compose.animation.core.r.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, w1VarI, kVar, this, 4) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMoreFilterChipKt$SearchMoreFilterChip$1$1(boolean z, b bVar, int i2, androidx.compose.foundation.lazy.d0 d0Var, int i3, int i4, int i5, int i6, int i7, int i8, int i9, f2 f2Var, androidx.compose.ui.focus.j jVar, h1 h1Var, h1 h1Var2, h1 h1Var3, in.swiggy.android.widget.discovery.facets.compose.kit.b bVar2, h1 h1Var4, z0 z0Var, b1 b1Var, androidx.compose.ui.unit.d dVar, h1 h1Var5, h1 h1Var6, h1 h1Var7, h1 h1Var8, h1 h1Var9, h1 h1Var10, h1 h1Var11, h1 h1Var12, androidx.compose.ui.focus.r rVar, h1 h1Var13, h1 h1Var14, h1 h1Var15, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f36613e = z;
        this.f36614f = bVar;
        this.f36615g = i2;
        this.f36616h = d0Var;
        this.f36617i = i3;
        this.f36618j = i4;
        this.f36619k = i5;
        this.f36620l = i6;
        this.f36621m = i7;
        this.n = i8;
        this.o = i9;
        this.p = f2Var;
        this.q = jVar;
        this.r = h1Var;
        this.s = h1Var2;
        this.t = h1Var3;
        this.u = bVar2;
        this.v = h1Var4;
        this.w = z0Var;
        this.x = b1Var;
        this.y = dVar;
        this.z = h1Var5;
        this.A = h1Var6;
        this.B = h1Var7;
        this.C = h1Var8;
        this.D = h1Var9;
        this.E = h1Var10;
        this.F = h1Var11;
        this.G = h1Var12;
        this.H = rVar;
        this.I = h1Var13;
        this.J = h1Var14;
        this.K = h1Var15;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchMoreFilterChipKt$SearchMoreFilterChip$1$1(this.f36613e, this.f36614f, this.f36615g, this.f36616h, this.f36617i, this.f36618j, this.f36619k, this.f36620l, this.f36621m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchMoreFilterChipKt$SearchMoreFilterChip$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0247  */
    /* JADX WARN: Code duplicated, block: B:101:0x024a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0251 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0253  */
    /* JADX WARN: Code duplicated, block: B:106:0x0259  */
    /* JADX WARN: Code duplicated, block: B:109:0x025f  */
    /* JADX WARN: Code duplicated, block: B:112:0x026c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0281  */
    /* JADX WARN: Code duplicated, block: B:116:0x0285  */
    /* JADX WARN: Code duplicated, block: B:117:0x028e  */
    /* JADX WARN: Code duplicated, block: B:131:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:135:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:136:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:139:0x02ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:141:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:144:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:147:0x0303 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x0305  */
    /* JADX WARN: Code duplicated, block: B:149:0x030c  */
    /* JADX WARN: Code duplicated, block: B:150:0x030e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i2;
        Object objK;
        Integer num;
        h1 h1Var;
        int i3;
        int iIntValue;
        int iB;
        int i4;
        int i5;
        int i6;
        int i7;
        int iIntValue2;
        int i8;
        int i9;
        h1 h1Var2;
        boolean z;
        int i10;
        int i11;
        h1 h1Var3;
        h1 h1Var4;
        boolean z2;
        h1 h1Var5;
        int i12;
        androidx.compose.foundation.lazy.d0 d0Var;
        int i13;
        int i14;
        String str;
        String str2;
        Integer num2;
        Function0 jVar;
        String str3;
        String str4;
        Integer num3;
        h1 h1Var6;
        Function0 jVar2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i15 = this.f36612d;
        h1 h1Var7 = this.I;
        h1 h1Var8 = this.s;
        final h1 h1Var9 = this.D;
        h1 h1Var10 = this.K;
        h1 h1Var11 = this.J;
        final h1 h1Var12 = this.F;
        h1 h1Var13 = this.E;
        androidx.compose.foundation.lazy.d0 d0Var2 = this.f36616h;
        h1 h1Var14 = this.A;
        h1 h1Var15 = this.z;
        int i16 = this.f36615g;
        boolean z3 = this.f36613e;
        h1 h1Var16 = h1Var11;
        h1 h1Var17 = this.G;
        h1 h1Var18 = this.t;
        h1 h1Var19 = this.r;
        b bVar = this.f36614f;
        try {
            try {
                try {
                    if (i15 == 0) {
                        kotlin.l.b(obj);
                        i2 = (z3 && bVar == null) ? 1 : 0;
                        if (i2 == 0 && bVar == null && ((Integer) h1Var19.getValue()) == null) {
                            return Unit.f87273a;
                        }
                        if (!((Boolean) ((Function0) h1Var8.getValue()).invoke()).booleanValue()) {
                            return Unit.f87273a;
                        }
                        if (i2 != 0 && (num = (Integer) h1Var19.getValue()) != null && num.intValue() == i16) {
                            return Unit.f87273a;
                        }
                        if (bVar != null && ((Function0) h1Var18.getValue()) != null) {
                            return Unit.f87273a;
                        }
                        h1Var18.setValue(null);
                        kotlinx.coroutines.flow.s sVar = new kotlinx.coroutines.flow.s(androidx.compose.runtime.t.y(new in.swiggy.android.commonapp.search.compose.result.r(16, d0Var2, this.u)), 1);
                        this.f36610a = i2;
                        this.f36612d = 1;
                        objK = kotlinx.coroutines.flow.i.k(sVar, this);
                        if (objK != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    if (i15 != 1) {
                        if (i15 != 2) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i11 = this.f36611c;
                        i14 = this.b;
                        i13 = this.f36610a;
                        try {
                            kotlin.l.b(obj);
                            h1Var17 = h1Var17;
                            h1Var7 = h1Var7;
                            h1Var = h1Var13;
                            h1Var5 = h1Var18;
                            h1Var3 = h1Var14;
                            h1Var4 = h1Var15;
                            z2 = z3;
                            h1Var3.setValue(Boolean.FALSE);
                            if (((Boolean) h1Var.getValue()).booleanValue() && ((Boolean) h1Var12.getValue()).booleanValue() == z2) {
                                str3 = (String) h1Var17.getValue();
                                if (bVar != null) {
                                    str4 = bVar.f36676a;
                                } else {
                                    str4 = null;
                                }
                                if (Intrinsics.e(str3, str4)) {
                                    if (i13 != 0) {
                                        num3 = new Integer(i14);
                                    } else {
                                        num3 = null;
                                    }
                                    h1Var19.setValue(num3);
                                    h1Var4.setValue(Integer.valueOf(i13 != 0 ? i11 : 0));
                                    if (i13 != 0) {
                                        final androidx.compose.ui.focus.r rVar = this.H;
                                        final f2 f2Var = this.p;
                                        final h1 h1Var20 = h1Var17;
                                        final h1 h1Var21 = h1Var7;
                                        jVar2 = new Function0() { // from class: in.swiggy.android.compose.search.result.filters.i
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                if (((Boolean) h1Var12.getValue()).booleanValue() && ((String) h1Var20.getValue()) == null) {
                                                    androidx.compose.ui.focus.r.a(rVar);
                                                    f2 f2Var2 = f2Var;
                                                    if (f2Var2 != null) {
                                                        ((j1) f2Var2).b();
                                                    }
                                                    ((Function0) h1Var21.getValue()).invoke();
                                                    ((Function1) h1Var9.getValue()).invoke("");
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                    } else {
                                        h1Var6 = h1Var17;
                                        if (bVar != null) {
                                            jVar2 = new j(bVar, h1Var6, h1Var16, h1Var10);
                                        } else {
                                            jVar2 = null;
                                        }
                                        h1Var5.setValue(jVar2);
                                    }
                                    h1Var5.setValue(jVar2);
                                }
                            }
                            return Unit.f87273a;
                        } catch (Throwable th) {
                            th = th;
                            iB = i14;
                            h1Var17 = h1Var17;
                            h1Var7 = h1Var7;
                            h1Var = h1Var13;
                            h1Var14 = h1Var14;
                            h1Var2 = h1Var15;
                            z = z3;
                            i10 = i13;
                            h1Var16 = h1Var16;
                            h1Var14.setValue(Boolean.FALSE);
                            if (((Boolean) h1Var.getValue()).booleanValue() && ((Boolean) h1Var12.getValue()).booleanValue() == z) {
                                str = (String) h1Var17.getValue();
                                if (bVar != null) {
                                    str2 = bVar.f36676a;
                                } else {
                                    str2 = null;
                                }
                                if (Intrinsics.e(str, str2)) {
                                    if (i10 != 0) {
                                        num2 = new Integer(iB);
                                    } else {
                                        num2 = null;
                                    }
                                    h1Var19.setValue(num2);
                                    h1Var2.setValue(Integer.valueOf(i10 != 0 ? i11 : 0));
                                    if (i10 != 0) {
                                        final androidx.compose.ui.focus.r rVar2 = this.H;
                                        final f2 f2Var2 = this.p;
                                        final h1 h1Var22 = h1Var17;
                                        final h1 h1Var23 = h1Var7;
                                        jVar = new Function0() { // from class: in.swiggy.android.compose.search.result.filters.i
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                if (((Boolean) h1Var12.getValue()).booleanValue() && ((String) h1Var22.getValue()) == null) {
                                                    androidx.compose.ui.focus.r.a(rVar2);
                                                    f2 f2Var3 = f2Var2;
                                                    if (f2Var3 != null) {
                                                        ((j1) f2Var3).b();
                                                    }
                                                    ((Function0) h1Var23.getValue()).invoke();
                                                    ((Function1) h1Var9.getValue()).invoke("");
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                    } else if (bVar != null) {
                                        jVar = new j(bVar, h1Var17, h1Var16, h1Var10);
                                    } else {
                                        jVar = null;
                                    }
                                    h1Var18.setValue(jVar);
                                }
                            }
                            throw th;
                        }
                    }
                    i2 = this.f36610a;
                    kotlin.l.b(obj);
                    objK = obj;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(i7, new Ref$IntRef(), i12, i4, iIntValue2, i9, h1Var8, this.r, this.z, null);
                    this.f36610a = i2;
                    this.b = iB;
                    this.f36611c = i9;
                    this.f36612d = 2;
                    if (d0Var.c(MutatePriority.Default, anonymousClass1, this) != coroutineSingletons) {
                        i13 = i2;
                        i14 = iB;
                        i11 = i9;
                        h1Var3.setValue(Boolean.FALSE);
                        if (((Boolean) h1Var.getValue()).booleanValue()) {
                            str3 = (String) h1Var17.getValue();
                            if (bVar != null) {
                                str4 = bVar.f36676a;
                            } else {
                                str4 = null;
                            }
                            if (Intrinsics.e(str3, str4)) {
                                if (i13 != 0) {
                                    num3 = new Integer(i14);
                                } else {
                                    num3 = null;
                                }
                                h1Var19.setValue(num3);
                                h1Var4.setValue(Integer.valueOf(i13 != 0 ? i11 : 0));
                                if (i13 != 0) {
                                    final androidx.compose.ui.focus.r rVar3 = this.H;
                                    final f2 f2Var3 = this.p;
                                    final h1 h1Var24 = h1Var17;
                                    final h1 h1Var25 = h1Var7;
                                    jVar2 = new Function0() { // from class: in.swiggy.android.compose.search.result.filters.i
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            if (((Boolean) h1Var12.getValue()).booleanValue() && ((String) h1Var24.getValue()) == null) {
                                                androidx.compose.ui.focus.r.a(rVar3);
                                                f2 f2Var4 = f2Var3;
                                                if (f2Var4 != null) {
                                                    ((j1) f2Var4).b();
                                                }
                                                ((Function0) h1Var25.getValue()).invoke();
                                                ((Function1) h1Var9.getValue()).invoke("");
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                } else {
                                    h1Var6 = h1Var17;
                                    if (bVar != null) {
                                        jVar2 = new j(bVar, h1Var6, h1Var16, h1Var10);
                                    } else {
                                        jVar2 = null;
                                    }
                                    h1Var5.setValue(jVar2);
                                }
                                h1Var5.setValue(jVar2);
                            }
                        }
                        return Unit.f87273a;
                    }
                    return coroutineSingletons;
                } catch (Throwable th2) {
                    th = th2;
                    h1Var14 = h1Var3;
                    h1Var2 = h1Var4;
                    z = z2;
                    h1Var18 = h1Var5;
                    i10 = i2;
                    i11 = i9;
                    h1Var14.setValue(Boolean.FALSE);
                    if (((Boolean) h1Var.getValue()).booleanValue()) {
                        str = (String) h1Var17.getValue();
                        if (bVar != null) {
                            str2 = bVar.f36676a;
                        } else {
                            str2 = null;
                        }
                        if (Intrinsics.e(str, str2)) {
                            if (i10 != 0) {
                                num2 = new Integer(iB);
                            } else {
                                num2 = null;
                            }
                            h1Var19.setValue(num2);
                            h1Var2.setValue(Integer.valueOf(i10 != 0 ? i11 : 0));
                            if (i10 != 0) {
                                final androidx.compose.ui.focus.r rVar4 = this.H;
                                final f2 f2Var4 = this.p;
                                final h1 h1Var26 = h1Var17;
                                final h1 h1Var27 = h1Var7;
                                jVar = new Function0() { // from class: in.swiggy.android.compose.search.result.filters.i
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        if (((Boolean) h1Var12.getValue()).booleanValue() && ((String) h1Var26.getValue()) == null) {
                                            androidx.compose.ui.focus.r.a(rVar4);
                                            f2 f2Var5 = f2Var4;
                                            if (f2Var5 != null) {
                                                ((j1) f2Var5).b();
                                            }
                                            ((Function0) h1Var27.getValue()).invoke();
                                            ((Function1) h1Var9.getValue()).invoke("");
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                            } else if (bVar != null) {
                                jVar = new j(bVar, h1Var17, h1Var16, h1Var10);
                            } else {
                                jVar = null;
                            }
                            h1Var18.setValue(jVar);
                        }
                    }
                    throw th;
                }
                h1Var3 = h1Var14;
                h1Var4 = h1Var2;
                z2 = z3;
                h1Var5 = h1Var18;
                i12 = iIntValue;
                h1Var = h1Var;
                d0Var = d0Var2;
            } catch (Throwable th3) {
                th = th3;
                z = z3;
                h1Var18 = h1Var18;
                i10 = i2;
                i11 = i9;
                h1Var14.setValue(Boolean.FALSE);
                if (((Boolean) h1Var.getValue()).booleanValue()) {
                    str = (String) h1Var17.getValue();
                    if (bVar != null) {
                        str2 = bVar.f36676a;
                    } else {
                        str2 = null;
                    }
                    if (Intrinsics.e(str, str2)) {
                        if (i10 != 0) {
                            num2 = new Integer(iB);
                        } else {
                            num2 = null;
                        }
                        h1Var19.setValue(num2);
                        h1Var2.setValue(Integer.valueOf(i10 != 0 ? i11 : 0));
                        if (i10 != 0) {
                            final androidx.compose.ui.focus.r rVar5 = this.H;
                            final f2 f2Var5 = this.p;
                            final h1 h1Var28 = h1Var17;
                            final h1 h1Var29 = h1Var7;
                            jVar = new Function0() { // from class: in.swiggy.android.compose.search.result.filters.i
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    if (((Boolean) h1Var12.getValue()).booleanValue() && ((String) h1Var28.getValue()) == null) {
                                        androidx.compose.ui.focus.r.a(rVar5);
                                        f2 f2Var6 = f2Var5;
                                        if (f2Var6 != null) {
                                            ((j1) f2Var6).b();
                                        }
                                        ((Function0) h1Var29.getValue()).invoke();
                                        ((Function1) h1Var9.getValue()).invoke("");
                                    }
                                    return Unit.f87273a;
                                }
                            };
                        } else if (bVar != null) {
                            jVar = new j(bVar, h1Var17, h1Var16, h1Var10);
                        } else {
                            jVar = null;
                        }
                        h1Var18.setValue(jVar);
                    }
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            z = z3;
        }
        androidx.compose.foundation.lazy.v vVar = (androidx.compose.foundation.lazy.v) objK;
        h1Var = h1Var13;
        int iE = (int) (d0Var2.i().e() >> 32);
        Integer num4 = (Integer) h1Var19.getValue();
        int i17 = this.f36617i;
        if (num4 != null) {
            iIntValue = num4.intValue();
            i3 = iE;
        } else {
            i3 = iE;
            Integer num5 = new Integer(((Number) this.v.getValue()).intValue());
            if (num5.intValue() <= 0) {
                num5 = null;
            }
            iIntValue = num5 != null ? num5.intValue() : i17;
        }
        if (i2 != 0) {
            d0Var2 = d0Var2;
            h1Var18 = h1Var18;
            iB = i16;
        } else {
            iB = bVar != null ? m.b(this.w, this.x, this.y, bVar.f36677c.f36667c) + this.f36618j + this.f36619k : i17;
        }
        i4 = iB - iIntValue;
        int i18 = vVar.o;
        int i19 = this.f36620l;
        int i20 = i18 + i19;
        int i21 = this.f36621m;
        if (i2 != 0) {
            i5 = i20 + i4;
            i6 = i19 + i21;
        } else {
            i5 = i20 + i4 + iIntValue;
            i6 = i3 - this.n;
        }
        i7 = i5 - i6;
        iIntValue2 = ((Number) h1Var15.getValue()).intValue();
        if (i2 != 0) {
            i8 = ((i3 - i21) - i16) - this.o;
            if (i8 < 0) {
                i8 = 0;
            }
        } else {
            i8 = iIntValue2;
        }
        h1Var14.setValue(Boolean.valueOf(i2 != 0));
        h1Var19.setValue(new Integer(iIntValue));
        if (i2 == 0) {
            f2 f2Var6 = this.p;
            if (f2Var6 != null) {
                ((j1) f2Var6).a();
            }
            ((androidx.compose.ui.focus.m) this.q).c(false);
            this.B.setValue(Boolean.FALSE);
            this.C.setValue(Boolean.TRUE);
            ((Function1) h1Var9.getValue()).invoke("");
        }
        i9 = i8;
        h1Var2 = h1Var15;
    }
}
