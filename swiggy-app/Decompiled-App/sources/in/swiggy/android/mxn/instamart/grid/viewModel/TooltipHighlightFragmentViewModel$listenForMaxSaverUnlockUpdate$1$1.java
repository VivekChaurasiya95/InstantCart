package in.swiggy.android.mxn.instamart.grid.viewModel;

import android.graphics.RectF;
import androidx.databinding.ObservableField;
import defpackage.e;
import in.swiggy.android.imCart.y;
import in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig;
import in.swiggy.dls.im.componentkit.items.tooltip.MaxsaverrTooltipConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.instamart.grid.viewModel.TooltipHighlightFragmentViewModel$listenForMaxSaverUnlockUpdate$1$1", f = "TooltipHighlightFragmentViewModel.kt", l = {310}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TooltipHighlightFragmentViewModel$listenForMaxSaverUnlockUpdate$1$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f59813a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ToolTipConfig f59814c;

    /* JADX INFO: renamed from: in.swiggy.android.mxn.instamart.grid.viewModel.TooltipHighlightFragmentViewModel$listenForMaxSaverUnlockUpdate$1$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.instamart.grid.viewModel.TooltipHighlightFragmentViewModel$listenForMaxSaverUnlockUpdate$1$1$1", f = "TooltipHighlightFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f59815a;
        public final /* synthetic */ c b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ToolTipConfig f59816c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(c cVar, ToolTipConfig toolTipConfig, d dVar) {
            super(2, dVar);
            this.b = cVar;
            this.f59816c = toolTipConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f59816c, dVar);
            anonymousClass1.f59815a = ((Boolean) obj).booleanValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass1) create(bool, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.f59815a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            ObservableField observableField = this.b.f59828m;
            MaxsaverrTooltipConfig maxsaverrTooltipConfig = (MaxsaverrTooltipConfig) this.f59816c;
            float f2 = maxsaverrTooltipConfig.f84074a;
            float f3 = maxsaverrTooltipConfig.b;
            String str = maxsaverrTooltipConfig.f84075c;
            boolean z2 = maxsaverrTooltipConfig.f84076d;
            RectF rectF = maxsaverrTooltipConfig.f84077e;
            String str2 = maxsaverrTooltipConfig.f84078f;
            Float f4 = maxsaverrTooltipConfig.f84080h;
            Integer num = maxsaverrTooltipConfig.f84081i;
            Boolean bool = maxsaverrTooltipConfig.f84082j;
            Integer num2 = maxsaverrTooltipConfig.f84083k;
            Float f5 = maxsaverrTooltipConfig.f84084l;
            Boolean bool2 = maxsaverrTooltipConfig.f84085m;
            str.getClass();
            rectF.getClass();
            str2.getClass();
            observableField.f(new MaxsaverrTooltipConfig(f2, f3, str, z2, rectF, str2, z, f4, num, bool, num2, f5, bool2));
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TooltipHighlightFragmentViewModel$listenForMaxSaverUnlockUpdate$1$1(c cVar, ToolTipConfig toolTipConfig, d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f59814c = toolTipConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new TooltipHighlightFragmentViewModel$listenForMaxSaverUnlockUpdate$1$1(this.b, this.f59814c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TooltipHighlightFragmentViewModel$listenForMaxSaverUnlockUpdate$1$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f59813a;
        if (i2 == 0) {
            l.b(obj);
            c cVar = this.b;
            dagger.a aVar = cVar.f59824i;
            if (aVar == null) {
                Intrinsics.l("instamartNativeCart");
                throw null;
            }
            q0 q0VarH = ((y) aVar.get()).h();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(cVar, this.f59814c, null);
            q0VarH.getClass();
            this.f59813a = 1;
            if (i.h(q0VarH, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        e.f("SharedFlow never completes, this call should never return.");
        return null;
    }
}
