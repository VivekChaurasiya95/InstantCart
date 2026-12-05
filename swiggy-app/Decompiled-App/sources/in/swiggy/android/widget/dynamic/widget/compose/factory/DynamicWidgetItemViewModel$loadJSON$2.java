package in.swiggy.android.widget.dynamic.widget.compose.factory;

import com.swiggy.android.dw.schema.model.v2.SystemTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.dynamic.widget.compose.factory.DynamicWidgetItemViewModel$loadJSON$2", f = "DynamicWidgetItemViewModel.kt", l = {297, 304}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DynamicWidgetItemViewModel$loadJSON$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f71177a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f71178c;

    /* JADX INFO: renamed from: in.swiggy.android.widget.dynamic.widget.compose.factory.DynamicWidgetItemViewModel$loadJSON$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.dynamic.widget.compose.factory.DynamicWidgetItemViewModel$loadJSON$2$1", f = "DynamicWidgetItemViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i f71179a;
        public final /* synthetic */ com.swiggy.android.dw.state.a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(i iVar, com.swiggy.android.dw.state.a aVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f71179a = iVar;
            this.b = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f71179a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            i iVar = this.f71179a;
            com.swiggy.android.dw.state.a aVar = iVar.r;
            if (aVar != null) {
                aVar.a();
            }
            SystemTheme systemTheme = iVar.o;
            com.swiggy.android.dw.state.a aVar2 = this.b;
            aVar2.b.k(systemTheme);
            aVar2.b(new DynamicWidgetItemViewModel$loadJSON$2$1$1$1(1, iVar, i.class, "onWidgetChanged", "onWidgetChanged(Lcom/swiggy/android/dw/schema/model/v2/DynamicWidgetDataModel;)V", 0));
            iVar.r = aVar2;
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicWidgetItemViewModel$loadJSON$2(i iVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
        this.f71178c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DynamicWidgetItemViewModel$loadJSON$2(this.b, this.f71178c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DynamicWidgetItemViewModel$loadJSON$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (kotlinx.coroutines.n.D(r1, r4, r8) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f71177a;
        String str = this.f71178c;
        i iVar = this.b;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    l.b(obj);
                } else {
                    if (i2 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                iVar.f();
                return Unit.f87273a;
            }
            l.b(obj);
            com.swiggy.android.dw.schema.model.v2.l lVarB = ((com.swiggy.android.dw.parser.a) iVar.s.getF87262a()).b(str);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            DynamicWidgetItemViewModel$loadJSON$2$controller$1 dynamicWidgetItemViewModel$loadJSON$2$controller$1 = new DynamicWidgetItemViewModel$loadJSON$2$controller$1(lVarB, iVar, null);
            this.f71177a = 1;
            obj = n.D(eVar, dynamicWidgetItemViewModel$loadJSON$2$controller$1, this);
            if (obj == coroutineSingletons) {
            }
            return coroutineSingletons;
            kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
            kotlinx.coroutines.android.d dVar = m.f88127a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(iVar, (com.swiggy.android.dw.state.a) obj, null);
            this.f71177a = 2;
        } catch (Exception e2) {
            iVar.d("EXCEPTION_PARSING", str, e2);
        }
    }
}
