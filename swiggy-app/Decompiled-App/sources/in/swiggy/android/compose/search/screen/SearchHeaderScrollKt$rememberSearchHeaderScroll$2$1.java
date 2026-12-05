package in.swiggy.android.compose.search.screen;

import androidx.compose.animation.core.w1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.screen.SearchHeaderScrollKt$rememberSearchHeaderScroll$2$1", f = "SearchHeaderScroll.kt", l = {216, 217, 225, 228, 231}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchHeaderScrollKt$rememberSearchHeaderScroll$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f37223a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f37227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f f37228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d f37229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h1 f37230i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ h1 f37231j;

    /* JADX INFO: renamed from: in.swiggy.android.compose.search.screen.SearchHeaderScrollKt$rememberSearchHeaderScroll$2$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.screen.SearchHeaderScrollKt$rememberSearchHeaderScroll$2$1$1", f = "SearchHeaderScroll.kt", l = {222}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37232a;
        public final /* synthetic */ f b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f37233c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(f fVar, boolean z, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = fVar;
            this.f37233c = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f37233c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f37232a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                androidx.compose.animation.core.b bVar = this.b.f37320d;
                Float f2 = new Float(this.f37233c ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f);
                w1 w1VarI = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, new androidx.compose.animation.core.x(21), 2);
                this.f37232a = 1;
                if (androidx.compose.animation.core.b.c(bVar, f2, w1VarI, null, null, this, 12) == coroutineSingletons) {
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
    public SearchHeaderScrollKt$rememberSearchHeaderScroll$2$1(f fVar, d dVar, h1 h1Var, h1 h1Var2, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f37228g = fVar;
        this.f37229h = dVar;
        this.f37230i = h1Var;
        this.f37231j = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchHeaderScrollKt$rememberSearchHeaderScroll$2$1 searchHeaderScrollKt$rememberSearchHeaderScroll$2$1 = new SearchHeaderScrollKt$rememberSearchHeaderScroll$2$1(this.f37228g, this.f37229h, this.f37230i, this.f37231j, dVar);
        searchHeaderScrollKt$rememberSearchHeaderScroll$2$1.f37227f = obj;
        return searchHeaderScrollKt$rememberSearchHeaderScroll$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchHeaderScrollKt$rememberSearchHeaderScroll$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:45:0x010f  */
    /* JADX WARN: Code duplicated, block: B:61:0x015d  */
    /* JADX WARN: Code duplicated, block: B:65:0x018b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0191  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ac  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        int i2;
        boolean z;
        int i3;
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        int i6;
        boolean z4;
        boolean z5;
        float f2;
        Float f3;
        androidx.compose.animation.core.b bVar;
        Float f4;
        w1 w1VarI;
        int i7;
        boolean z6;
        boolean z7;
        int i8;
        Float f5;
        boolean z8;
        f fVar = this.f37228g;
        h1 h1Var = fVar.f37322f;
        androidx.compose.animation.core.b bVar2 = fVar.f37320d;
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.f37227f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.f37226e;
        float f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (i9 == 0) {
            kotlin.l.b(obj);
            Boolean bool = (Boolean) ((w2) fVar.f37318a).getValue();
            zBooleanValue = bool.booleanValue();
            Boolean bool2 = (Boolean) ((w2) fVar.b).getValue();
            zBooleanValue2 = bool2.booleanValue();
            h1 h1Var2 = this.f37230i;
            boolean zBooleanValue3 = ((Boolean) h1Var2.getValue()).booleanValue();
            h1 h1Var3 = this.f37231j;
            int i10 = (!zBooleanValue3 || zBooleanValue2 || !((Boolean) h1Var3.getValue()).booleanValue() || zBooleanValue) ? 0 : 1;
            i2 = ((Boolean) h1Var2.getValue()).booleanValue() != zBooleanValue2 ? 1 : 0;
            h1Var3.setValue(bool);
            h1Var2.setValue(bool2);
            ((w2) h1Var).setValue(Boolean.valueOf(zBooleanValue && !zBooleanValue2));
            if (this.f37229h.f37296a) {
                androidx.compose.animation.core.b bVar3 = fVar.f37319c;
                Float f7 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                this.f37227f = null;
                this.f37223a = zBooleanValue;
                this.b = zBooleanValue2;
                this.f37224c = i10;
                this.f37225d = i2;
                this.f37226e = 1;
                if (bVar3.f(f7, this) != coroutineSingletons) {
                    i6 = i10;
                    z4 = zBooleanValue;
                    z5 = zBooleanValue2;
                    if (z5) {
                        f2 = 0.0f;
                    } else {
                        f2 = 1.0f;
                    }
                    f3 = new Float(f2);
                    this.f37227f = null;
                    this.f37223a = z4;
                    this.b = z5;
                    this.f37224c = i6;
                    this.f37225d = i2;
                    this.f37226e = 2;
                    if (bVar2.f(f3, this) != coroutineSingletons) {
                        fVar.d(!z5);
                    }
                }
            } else {
                if (i2 != 0 && i10 == 0) {
                    fVar.d(!zBooleanValue2);
                    kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass1(fVar, zBooleanValue2, null), 3);
                }
                if (zBooleanValue2 || !zBooleanValue) {
                    z = zBooleanValue;
                    i3 = i10;
                    bVar = fVar.f37319c;
                    if (!z) {
                        f6 = -1.0f;
                    }
                    f4 = new Float(f6);
                    w1VarI = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, new androidx.compose.animation.core.x(21), 2);
                    this.f37227f = null;
                    this.f37223a = z;
                    this.b = zBooleanValue2;
                    this.f37224c = i3;
                    this.f37225d = i2;
                    this.f37226e = 4;
                    if (androidx.compose.animation.core.b.c(bVar, f4, w1VarI, null, null, this, 12) != coroutineSingletons) {
                        i7 = i3;
                        z6 = z;
                        z7 = zBooleanValue2;
                        i8 = i2;
                        if (i7 != 0) {
                            f5 = new Float(1.0f);
                            this.f37227f = null;
                            this.f37223a = z6;
                            this.b = z7;
                            this.f37224c = i7;
                            this.f37225d = i8;
                            this.f37226e = 5;
                            if (bVar2.f(f5, this) != coroutineSingletons) {
                                z8 = true;
                                fVar.d(z8);
                                ((w2) h1Var).setValue(Boolean.TRUE);
                            }
                        }
                    }
                } else {
                    Float f8 = new Float(1.0f);
                    this.f37227f = null;
                    this.f37223a = zBooleanValue;
                    this.b = zBooleanValue2;
                    this.f37224c = i10;
                    this.f37225d = i2;
                    this.f37226e = 3;
                    if (bVar2.f(f8, this) != coroutineSingletons) {
                        i4 = i10;
                        z2 = zBooleanValue2;
                        i5 = i2;
                        z3 = true;
                        fVar.d(z3);
                        i2 = i5;
                        zBooleanValue2 = z2;
                        z = zBooleanValue;
                        i3 = i4;
                        bVar = fVar.f37319c;
                        if (!z) {
                            f6 = -1.0f;
                        }
                        f4 = new Float(f6);
                        w1VarI = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, new androidx.compose.animation.core.x(21), 2);
                        this.f37227f = null;
                        this.f37223a = z;
                        this.b = zBooleanValue2;
                        this.f37224c = i3;
                        this.f37225d = i2;
                        this.f37226e = 4;
                        if (androidx.compose.animation.core.b.c(bVar, f4, w1VarI, null, null, this, 12) != coroutineSingletons) {
                            i7 = i3;
                            z6 = z;
                            z7 = zBooleanValue2;
                            i8 = i2;
                            if (i7 != 0) {
                                f5 = new Float(1.0f);
                                this.f37227f = null;
                                this.f37223a = z6;
                                this.b = z7;
                                this.f37224c = i7;
                                this.f37225d = i8;
                                this.f37226e = 5;
                                if (bVar2.f(f5, this) != coroutineSingletons) {
                                    z8 = true;
                                    fVar.d(z8);
                                    ((w2) h1Var).setValue(Boolean.TRUE);
                                }
                            }
                        }
                    }
                }
            }
            return coroutineSingletons;
        }
        if (i9 == 1) {
            int i11 = this.f37225d;
            i6 = this.f37224c;
            boolean z9 = this.b;
            z4 = this.f37223a;
            kotlin.l.b(obj);
            i2 = i11;
            z5 = z9;
            if (z5) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            f3 = new Float(f2);
            this.f37227f = null;
            this.f37223a = z4;
            this.b = z5;
            this.f37224c = i6;
            this.f37225d = i2;
            this.f37226e = 2;
            if (bVar2.f(f3, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i9 != 2) {
            if (i9 == 3) {
                i5 = this.f37225d;
                i4 = this.f37224c;
                z2 = this.b;
                zBooleanValue = this.f37223a;
                kotlin.l.b(obj);
                z3 = true;
                fVar.d(z3);
                i2 = i5;
                zBooleanValue2 = z2;
                z = zBooleanValue;
                i3 = i4;
                bVar = fVar.f37319c;
                if (!z) {
                    f6 = -1.0f;
                }
                f4 = new Float(f6);
                w1VarI = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, new androidx.compose.animation.core.x(21), 2);
                this.f37227f = null;
                this.f37223a = z;
                this.b = zBooleanValue2;
                this.f37224c = i3;
                this.f37225d = i2;
                this.f37226e = 4;
                if (androidx.compose.animation.core.b.c(bVar, f4, w1VarI, null, null, this, 12) != coroutineSingletons) {
                    i7 = i3;
                    z6 = z;
                    z7 = zBooleanValue2;
                    i8 = i2;
                    if (i7 != 0) {
                        f5 = new Float(1.0f);
                        this.f37227f = null;
                        this.f37223a = z6;
                        this.b = z7;
                        this.f37224c = i7;
                        this.f37225d = i8;
                        this.f37226e = 5;
                        if (bVar2.f(f5, this) != coroutineSingletons) {
                            z8 = true;
                        }
                    }
                }
                return coroutineSingletons;
            }
            if (i9 == 4) {
                i8 = this.f37225d;
                i7 = this.f37224c;
                z7 = this.b;
                z6 = this.f37223a;
                kotlin.l.b(obj);
                if (i7 != 0) {
                    f5 = new Float(1.0f);
                    this.f37227f = null;
                    this.f37223a = z6;
                    this.b = z7;
                    this.f37224c = i7;
                    this.f37225d = i8;
                    this.f37226e = 5;
                    if (bVar2.f(f5, this) != coroutineSingletons) {
                        z8 = true;
                    }
                    return coroutineSingletons;
                }
            } else {
                if (i9 != 5) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
                z8 = true;
            }
            fVar.d(z8);
            ((w2) h1Var).setValue(Boolean.TRUE);
        } else {
            z5 = this.b;
            kotlin.l.b(obj);
        }
        fVar.d(!z5);
        return Unit.f87273a;
    }
}
