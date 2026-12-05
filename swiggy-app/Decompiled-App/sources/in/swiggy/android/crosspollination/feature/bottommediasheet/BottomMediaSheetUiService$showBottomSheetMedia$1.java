package in.swiggy.android.crosspollination.feature.bottommediasheet;

import android.view.View;
import android.view.ViewStub;
import com.appsflyer.attribution.RequestError;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.crosspollination.feature.bottommediasheet.BottomMediaSheetUiService$showBottomSheetMedia$1", f = "BottomMediaSheetUiService.kt", l = {RequestError.NO_DEV_KEY}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BottomMediaSheetUiService$showBottomSheetMedia$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39122a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.cappingsdk.a f39123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a f39124d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomMediaSheetUiService$showBottomSheetMedia$1(g gVar, in.swiggy.android.cappingsdk.a aVar, in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a aVar2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = gVar;
        this.f39123c = aVar;
        this.f39124d = aVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BottomMediaSheetUiService$showBottomSheetMedia$1(this.b, this.f39123c, this.f39124d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BottomMediaSheetUiService$showBottomSheetMedia$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        g gVar = this.b;
        in.swiggy.android.cappingsdk.b bVar = gVar.f39145d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f39122a;
        in.swiggy.android.cappingsdk.a aVar = this.f39123c;
        if (i2 == 0) {
            l.b(obj);
            this.f39122a = 1;
            obj = bVar.a(aVar, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            bVar.c(CappingMode.VIEW, aVar);
            c cVar = gVar.b;
            if (cVar != null) {
                cVar.n3(cVar.O(this.f39124d));
            }
            androidx.compose.runtime.internal.b bVar2 = gVar.f39143a;
            ViewStub viewStub = (ViewStub) bVar2.f6552a;
            int i3 = 0;
            if (viewStub != null) {
                viewStub.setVisibility(0);
                g.a(gVar);
            } else {
                View view = (View) bVar2.f6553c;
                if (view != null) {
                    g.a(gVar);
                    view.setOnApplyWindowInsetsListener(new f(gVar, i3));
                }
            }
            gVar.f39147f = true;
        }
        return Unit.f87273a;
    }
}
