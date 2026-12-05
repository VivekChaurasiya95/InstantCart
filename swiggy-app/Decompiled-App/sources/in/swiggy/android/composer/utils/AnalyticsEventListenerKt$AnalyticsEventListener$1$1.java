package in.swiggy.android.composer.utils;

import android.util.SparseIntArray;
import androidx.compose.foundation.lazy.u;
import androidx.compose.foundation.lazy.v;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import defpackage.e;
import in.swiggy.android.commonsui.bindingadapters.AnalyticsBindingAdapters$ScrollDirection;
import in.swiggy.android.commonsui.bindingadapters.w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.i;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.utils.AnalyticsEventListenerKt$AnalyticsEventListener$1$1", f = "AnalyticsEventListener.kt", l = {143, 154}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AnalyticsEventListenerKt$AnalyticsEventListener$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ref$IntRef f39004a;
    public Ref$IntRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ref$ObjectRef f39005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SparseIntArray f39006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Ref$ObjectRef f39007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Ref$BooleanRef f39008f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f39009g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f39010h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h1 f39011i;

    /* JADX INFO: renamed from: in.swiggy.android.composer.utils.AnalyticsEventListenerKt$AnalyticsEventListener$1$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.utils.AnalyticsEventListenerKt$AnalyticsEventListener$1$1$2", f = "AnalyticsEventListener.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f39012a;
        public final /* synthetic */ androidx.compose.foundation.lazy.d0 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Ref$IntRef f39013c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Ref$ObjectRef f39014d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ SparseIntArray f39015e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Ref$IntRef f39016f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ Ref$BooleanRef f39017g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ Ref$ObjectRef f39018h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ h1 f39019i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(androidx.compose.foundation.lazy.d0 d0Var, Ref$IntRef ref$IntRef, Ref$ObjectRef ref$ObjectRef, SparseIntArray sparseIntArray, Ref$IntRef ref$IntRef2, Ref$BooleanRef ref$BooleanRef, Ref$ObjectRef ref$ObjectRef2, h1 h1Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = d0Var;
            this.f39013c = ref$IntRef;
            this.f39014d = ref$ObjectRef;
            this.f39015e = sparseIntArray;
            this.f39016f = ref$IntRef2;
            this.f39017g = ref$BooleanRef;
            this.f39018h = ref$ObjectRef2;
            this.f39019i = h1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.b, this.f39013c, this.f39014d, this.f39015e, this.f39016f, this.f39017g, this.f39018h, this.f39019i, dVar);
            anonymousClass2.f39012a = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass2) create(bool, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.f39012a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            if (!z) {
                Ref$IntRef ref$IntRef = this.f39016f;
                Ref$BooleanRef ref$BooleanRef = this.f39017g;
                androidx.compose.foundation.lazy.d0 d0Var = this.b;
                Ref$IntRef ref$IntRef2 = this.f39013c;
                Ref$ObjectRef ref$ObjectRef = this.f39014d;
                SparseIntArray sparseIntArray = this.f39015e;
                Ref$ObjectRef ref$ObjectRef2 = this.f39018h;
                AnalyticsEventListenerKt$AnalyticsEventListener$1$1.g(d0Var, ref$IntRef2, ref$ObjectRef, sparseIntArray, ref$IntRef, ref$BooleanRef, ref$ObjectRef2);
                if (!AnalyticsEventListenerKt$AnalyticsEventListener$1$1.i(ref$ObjectRef2).isEmpty()) {
                    int i2 = d0Var.i().f4272m + d0Var.i().f4271l;
                    ArrayList arrayListG0 = CollectionsKt.G0(d0Var.i().f4270k);
                    v vVar = (v) CollectionsKt.c0(arrayListG0);
                    if (vVar.o + vVar.p > i2) {
                        arrayListG0.remove(arrayListG0.size() - 1);
                    }
                    v vVar2 = (v) CollectionsKt.firstOrNull(arrayListG0);
                    if (vVar2 != null && vVar2.o < d0Var.i().f4271l) {
                        arrayListG0.remove(0);
                    }
                    v vVar3 = (v) CollectionsKt.firstOrNull(arrayListG0);
                    int i3 = vVar3 != null ? vVar3.f4273a : -1;
                    v vVar4 = (v) CollectionsKt.d0(arrayListG0);
                    int i4 = vVar4 != null ? vVar4.f4273a : -1;
                    Set<Map.Entry> setEntrySet = AnalyticsEventListenerKt$AnalyticsEventListener$1$1.i(ref$ObjectRef2).entrySet();
                    setEntrySet.getClass();
                    for (Map.Entry entry : setEntrySet) {
                        Object key = entry.getKey();
                        key.getClass();
                        int iIntValue = ((Number) key).intValue();
                        Object value = entry.getValue();
                        value.getClass();
                        w wVar = (w) value;
                        boolean zA = d0Var.f3764j.a();
                        h1 h1Var = this.f39019i;
                        if (!zA && iIntValue >= i3 && iIntValue <= i4 && sparseIntArray.indexOfKey(iIntValue) < 0) {
                            sparseIntArray.put(iIntValue, iIntValue);
                            ((Function1) h1Var.getValue()).invoke(Integer.valueOf(iIntValue));
                        } else if (wVar.a() >= 500 && sparseIntArray.indexOfKey(iIntValue) < 0) {
                            sparseIntArray.put(iIntValue, iIntValue);
                            ((Function1) h1Var.getValue()).invoke(Integer.valueOf(iIntValue));
                        }
                    }
                    AnalyticsEventListenerKt$AnalyticsEventListener$1$1.i(ref$ObjectRef2).clear();
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.composer.utils.AnalyticsEventListenerKt$AnalyticsEventListener$1$1$4, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.utils.AnalyticsEventListenerKt$AnalyticsEventListener$1$1$4", f = "AnalyticsEventListener.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/foundation/lazy/u;", "it", "", "<anonymous>", "(Landroidx/compose/foundation/lazy/u;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass4 extends SuspendLambda implements Function2<u, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.foundation.lazy.d0 f39020a;
        public final /* synthetic */ Ref$IntRef b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Ref$ObjectRef f39021c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ SparseIntArray f39022d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Ref$IntRef f39023e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Ref$BooleanRef f39024f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ Ref$ObjectRef f39025g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(androidx.compose.foundation.lazy.d0 d0Var, Ref$IntRef ref$IntRef, Ref$ObjectRef ref$ObjectRef, SparseIntArray sparseIntArray, Ref$IntRef ref$IntRef2, Ref$BooleanRef ref$BooleanRef, Ref$ObjectRef ref$ObjectRef2, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f39020a = d0Var;
            this.b = ref$IntRef;
            this.f39021c = ref$ObjectRef;
            this.f39022d = sparseIntArray;
            this.f39023e = ref$IntRef2;
            this.f39024f = ref$BooleanRef;
            this.f39025g = ref$ObjectRef2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass4(this.f39020a, this.b, this.f39021c, this.f39022d, this.f39023e, this.f39024f, this.f39025g, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((u) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            AnalyticsEventListenerKt$AnalyticsEventListener$1$1.g(this.f39020a, this.b, this.f39021c, this.f39022d, this.f39023e, this.f39024f, this.f39025g);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnalyticsEventListenerKt$AnalyticsEventListener$1$1(androidx.compose.foundation.lazy.d0 d0Var, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f39010h = d0Var;
        this.f39011i = h1Var;
    }

    public static final void g(androidx.compose.foundation.lazy.d0 d0Var, Ref$IntRef ref$IntRef, Ref$ObjectRef ref$ObjectRef, SparseIntArray sparseIntArray, Ref$IntRef ref$IntRef2, Ref$BooleanRef ref$BooleanRef, Ref$ObjectRef ref$ObjectRef2) {
        v vVar;
        u uVarI = d0Var.i();
        v vVar2 = (v) CollectionsKt.firstOrNull(uVarI.f4270k);
        if (vVar2 == null || (vVar = (v) CollectionsKt.d0(uVarI.f4270k)) == null) {
            return;
        }
        int i2 = vVar2.f4273a;
        int i3 = vVar.f4273a;
        int i4 = ref$IntRef.f87427a;
        int i5 = 0;
        if (i4 < i3 && ref$ObjectRef.f87429a == AnalyticsBindingAdapters$ScrollDirection.L2R) {
            while (i5 < sparseIntArray.size()) {
                if (sparseIntArray.keyAt(i5) >= i3) {
                    sparseIntArray.removeAt(i5);
                    i5--;
                }
                i5++;
            }
            i(ref$ObjectRef2).clear();
            ref$ObjectRef.f87429a = AnalyticsBindingAdapters$ScrollDirection.R2L;
        } else if (i4 > i2 && ref$ObjectRef.f87429a == AnalyticsBindingAdapters$ScrollDirection.L2R) {
            while (i5 < sparseIntArray.size()) {
                if (sparseIntArray.keyAt(i5) <= i2) {
                    sparseIntArray.removeAt(i5);
                    i5--;
                }
                i5++;
            }
            i(ref$ObjectRef2).clear();
            ref$ObjectRef.f87429a = AnalyticsBindingAdapters$ScrollDirection.L2R;
        } else if (ref$ObjectRef.f87429a == null) {
            ref$ObjectRef.f87429a = ref$IntRef2.f87427a <= i2 ? AnalyticsBindingAdapters$ScrollDirection.R2L : AnalyticsBindingAdapters$ScrollDirection.L2R;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (ref$BooleanRef.f87424a && i2 >= 0) {
            int i6 = ref$IntRef2.f87427a;
            if (i6 > i2) {
                i6 = i2;
            }
            int i7 = ref$IntRef.f87427a;
            if (i7 < i3) {
                i7 = i3;
            }
            if (i6 <= i7) {
                while (true) {
                    if (i6 >= 0) {
                        if (i(ref$ObjectRef2).get(Integer.valueOf(i6)) == null) {
                            w wVar = new w();
                            wVar.f32217a = jCurrentTimeMillis;
                            i(ref$ObjectRef2).put(Integer.valueOf(i6), wVar);
                        } else {
                            w wVar2 = (w) i(ref$ObjectRef2).get(Integer.valueOf(i6));
                            if (wVar2 != null) {
                                wVar2.b = jCurrentTimeMillis;
                            }
                        }
                    }
                    if (i6 == i7) {
                        break;
                    } else {
                        i6++;
                    }
                }
            }
        }
        ref$IntRef2.f87427a = i2;
        ref$IntRef.f87427a = i3;
    }

    public static final HashMap i(Ref$ObjectRef ref$ObjectRef) {
        if (ref$ObjectRef.f87429a == null) {
            ref$ObjectRef.f87429a = new HashMap();
        }
        Object obj = ref$ObjectRef.f87429a;
        obj.getClass();
        return (HashMap) obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AnalyticsEventListenerKt$AnalyticsEventListener$1$1(this.f39010h, this.f39011i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AnalyticsEventListenerKt$AnalyticsEventListener$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00a5, code lost:
    
        if (kotlinx.coroutines.flow.i.h(r2, r3, r16) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Ref$IntRef ref$IntRef;
        Ref$IntRef ref$IntRef2;
        Ref$ObjectRef ref$ObjectRef;
        SparseIntArray sparseIntArray;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$BooleanRef ref$BooleanRef;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f39009g;
        androidx.compose.foundation.lazy.d0 d0Var = this.f39010h;
        if (i2 != 0) {
            if (i2 == 1) {
                Ref$BooleanRef ref$BooleanRef2 = this.f39008f;
                Ref$ObjectRef ref$ObjectRef3 = this.f39007e;
                SparseIntArray sparseIntArray2 = this.f39006d;
                ref$ObjectRef = this.f39005c;
                Ref$IntRef ref$IntRef3 = this.b;
                Ref$IntRef ref$IntRef4 = this.f39004a;
                l.b(obj);
                sparseIntArray = sparseIntArray2;
                ref$IntRef = ref$IntRef4;
                ref$IntRef2 = ref$IntRef3;
                ref$BooleanRef = ref$BooleanRef2;
                ref$ObjectRef2 = ref$ObjectRef3;
            } else {
                if (i2 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        ref$IntRef = new Ref$IntRef();
        ref$IntRef.f87427a = -1;
        ref$IntRef2 = new Ref$IntRef();
        ref$IntRef2.f87427a = -1;
        ref$ObjectRef = new Ref$ObjectRef();
        sparseIntArray = new SparseIntArray();
        ref$ObjectRef2 = new Ref$ObjectRef();
        ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.f87424a = true;
        f0 f0VarY = t.y(new androidx.compose.foundation.lazy.e(d0Var, 15));
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(d0Var, ref$IntRef, ref$ObjectRef, sparseIntArray, ref$IntRef2, ref$BooleanRef, ref$ObjectRef2, this.f39011i, null);
        this.f39004a = ref$IntRef;
        this.b = ref$IntRef2;
        this.f39005c = ref$ObjectRef;
        this.f39006d = sparseIntArray;
        this.f39007e = ref$ObjectRef2;
        this.f39008f = ref$BooleanRef;
        this.f39009g = 1;
        if (i.h(f0VarY, anonymousClass2, this) != coroutineSingletons) {
        }
        return coroutineSingletons;
        f0 f0VarY2 = t.y(new androidx.compose.foundation.lazy.e(d0Var, 16));
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(d0Var, ref$IntRef, ref$ObjectRef, sparseIntArray, ref$IntRef2, ref$BooleanRef, ref$ObjectRef2, null);
        this.f39004a = null;
        this.b = null;
        this.f39005c = null;
        this.f39006d = null;
        this.f39007e = null;
        this.f39008f = null;
        this.f39009g = 2;
    }
}
