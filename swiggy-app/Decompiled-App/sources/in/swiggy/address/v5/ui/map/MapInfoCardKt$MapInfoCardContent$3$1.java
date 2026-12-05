package in.swiggy.address.v5.ui.map;

import androidx.compose.foundation.lazy.u;
import androidx.compose.foundation.lazy.v;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.v5.ui.map.MapInfoCardKt$MapInfoCardContent$3$1", f = "MapInfoCard.kt", l = {362}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MapInfoCardKt$MapInfoCardContent$3$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29123a;
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f29124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f29125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f29126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f29127f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h1 f29128g;

    /* JADX INFO: renamed from: in.swiggy.address.v5.ui.map.MapInfoCardKt$MapInfoCardContent$3$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.v5.ui.map.MapInfoCardKt$MapInfoCardContent$3$1$2", f = "MapInfoCard.kt", l = {379}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/address/v5/ui/map/q;", "scroll", "", "<anonymous>", "(Lin/swiggy/address/v5/ui/map/q;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<q, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f29129a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Ref$BooleanRef f29130c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ h1 f29131d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.foundation.lazy.d0 f29132e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ h1 f29133f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ h1 f29134g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ h1 f29135h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Ref$BooleanRef ref$BooleanRef, h1 h1Var, androidx.compose.foundation.lazy.d0 d0Var, h1 h1Var2, h1 h1Var3, h1 h1Var4, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f29130c = ref$BooleanRef;
            this.f29131d = h1Var;
            this.f29132e = d0Var;
            this.f29133f = h1Var2;
            this.f29134g = h1Var3;
            this.f29135h = h1Var4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.f29130c, this.f29131d, this.f29132e, this.f29133f, this.f29134g, this.f29135h, dVar);
            anonymousClass2.b = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((q) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:52:0x00cc  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object next;
            Integer num;
            in.swiggy.address.v5.actionHandler.a aVar;
            in.swiggy.address.ui.map.data.c cVar;
            q qVar = (q) this.b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f29129a;
            String str = null;
            if (i2 == 0) {
                kotlin.l.b(obj);
                boolean z = qVar.b;
                Ref$BooleanRef ref$BooleanRef = this.f29130c;
                if (z) {
                    ref$BooleanRef.f87424a = true;
                    return Unit.f87273a;
                }
                h1 h1Var = this.f29131d;
                Integer num2 = (Integer) h1Var.getValue();
                int i3 = qVar.f29197a;
                if (num2 != null && num2.intValue() == i3) {
                    h1Var.setValue(null);
                    ref$BooleanRef.f87424a = false;
                    return Unit.f87273a;
                }
                if (!ref$BooleanRef.f87424a) {
                    return Unit.f87273a;
                }
                ref$BooleanRef.f87424a = false;
                if (qVar.f29198c) {
                    return Unit.f87273a;
                }
                this.b = null;
                this.f29129a = 1;
                if (kotlinx.coroutines.n.l(150L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            androidx.compose.foundation.lazy.d0 d0Var = this.f29132e;
            u uVarI = d0Var.i();
            List list = (List) this.f29133f.getValue();
            Iterator it = uVarI.f4270k.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((v) next).f4273a != d0Var.f3759e.a());
            v vVar = (v) next;
            if (vVar != null) {
                int i4 = vVar.p;
                int iMin = Math.min(vVar.o + i4, uVarI.f4272m) - Math.max(vVar.o, uVarI.f4271l);
                if (iMin < 0) {
                    iMin = 0;
                }
                float f2 = i4 > 0 ? iMin / i4 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                int i5 = vVar.f4273a;
                if (f2 < 0.3f) {
                    i5++;
                }
                num = new Integer(i5);
                if (num.intValue() >= list.size()) {
                    num = null;
                }
            } else {
                num = null;
            }
            if (num != null && (cVar = (in.swiggy.address.ui.map.data.c) CollectionsKt.W(num.intValue(), list)) != null) {
                str = cVar.f28924a;
            }
            if (str != null && !str.equals(this.f29134g.getValue()) && (aVar = (in.swiggy.address.v5.actionHandler.a) this.f29135h.getValue()) != null) {
                aVar.f28941a.b4(str, false);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapInfoCardKt$MapInfoCardContent$3$1(androidx.compose.foundation.lazy.d0 d0Var, h1 h1Var, h1 h1Var2, h1 h1Var3, h1 h1Var4, h1 h1Var5, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = d0Var;
        this.f29124c = h1Var;
        this.f29125d = h1Var2;
        this.f29126e = h1Var3;
        this.f29127f = h1Var4;
        this.f29128g = h1Var5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MapInfoCardKt$MapInfoCardContent$3$1(this.b, this.f29124c, this.f29125d, this.f29126e, this.f29127f, this.f29128g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MapInfoCardKt$MapInfoCardContent$3$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29123a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            f0 f0VarY = t.y(new h(this.b, this.f29124c, 0));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(ref$BooleanRef, this.f29125d, this.b, this.f29126e, this.f29127f, this.f29128g, null);
            this.f29123a = 1;
            if (kotlinx.coroutines.flow.i.h(f0VarY, anonymousClass2, this) == coroutineSingletons) {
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
