package in.swiggy.android.mxn.feature.dynamicwidget;

import com.swiggy.android.dw.schema.model.v2.SystemTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.feature.dynamicwidget.DynamicWidgetViewModel$loadJSON$2", f = "DynamicWidgetViewModel.kt", l = {285, 292}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DynamicWidgetViewModel$loadJSON$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58765a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f58766c;

    /* JADX INFO: renamed from: in.swiggy.android.mxn.feature.dynamicwidget.DynamicWidgetViewModel$loadJSON$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.feature.dynamicwidget.DynamicWidgetViewModel$loadJSON$2$1", f = "DynamicWidgetViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i f58767a;
        public final /* synthetic */ com.swiggy.android.dw.state.a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(i iVar, com.swiggy.android.dw.state.a aVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f58767a = iVar;
            this.b = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f58767a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            i iVar = this.f58767a;
            com.swiggy.android.dw.state.a aVar = iVar.E;
            if (aVar != null) {
                aVar.a();
            }
            SystemTheme systemTheme = iVar.z;
            com.swiggy.android.dw.state.a aVar2 = this.b;
            aVar2.b.k(systemTheme);
            aVar2.b(new DynamicWidgetViewModel$loadJSON$2$1$1$1(1, iVar, i.class, "onWidgetChanged", "onWidgetChanged(Lcom/swiggy/android/dw/schema/model/v2/DynamicWidgetDataModel;)V", 0));
            iVar.E = aVar2;
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicWidgetViewModel$loadJSON$2(i iVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
        this.f58766c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DynamicWidgetViewModel$loadJSON$2(this.b, this.f58766c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DynamicWidgetViewModel$loadJSON$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
    
        if (kotlinx.coroutines.n.D(r1, r4, r8) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f58765a;
        String str = this.f58766c;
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
                iVar.Y3();
                return Unit.f87273a;
            }
            l.b(obj);
            com.swiggy.android.dw.schema.model.v2.l lVarB = ((com.swiggy.android.dw.parser.a) iVar.F.getF87262a()).b(str);
            z zVar = in.swiggy.android.commons.utils.f.b().getDefault();
            DynamicWidgetViewModel$loadJSON$2$controller$1 dynamicWidgetViewModel$loadJSON$2$controller$1 = new DynamicWidgetViewModel$loadJSON$2$controller$1(lVarB, iVar, null);
            this.f58765a = 1;
            obj = n.D(zVar, dynamicWidgetViewModel$loadJSON$2$controller$1, this);
            if (obj == coroutineSingletons) {
            }
            return coroutineSingletons;
            z zVarW2 = in.swiggy.android.commons.utils.f.b().w2();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(iVar, (com.swiggy.android.dw.state.a) obj, null);
            this.f58765a = 2;
        } catch (Exception e2) {
            iVar.X3("EXCEPTION_PARSING", str, e2);
        }
    }
}
