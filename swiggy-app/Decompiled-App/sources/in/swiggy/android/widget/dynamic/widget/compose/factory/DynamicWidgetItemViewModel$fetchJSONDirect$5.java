package in.swiggy.android.widget.dynamic.widget.compose.factory;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import okhttp3.ResponseBody;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.dynamic.widget.compose.factory.DynamicWidgetItemViewModel$fetchJSONDirect$5", f = "DynamicWidgetItemViewModel.kt", l = {251}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\r\u0010\u0002\u001a\t\u0018\u00010\u0003¢\u0006\u0002\b\u0004H\n"}, d2 = {"<anonymous>", "", "it", "Lokhttp3/ResponseBody;", "Lkotlin/jvm/internal/EnhancedNullability;"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DynamicWidgetItemViewModel$fetchJSONDirect$5 extends SuspendLambda implements Function2<ResponseBody, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f71157a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f71158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f71159d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicWidgetItemViewModel$fetchJSONDirect$5(i iVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f71158c = iVar;
        this.f71159d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DynamicWidgetItemViewModel$fetchJSONDirect$5 dynamicWidgetItemViewModel$fetchJSONDirect$5 = new DynamicWidgetItemViewModel$fetchJSONDirect$5(this.f71158c, this.f71159d, dVar);
        dynamicWidgetItemViewModel$fetchJSONDirect$5.b = obj;
        return dynamicWidgetItemViewModel$fetchJSONDirect$5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DynamicWidgetItemViewModel$fetchJSONDirect$5) create((ResponseBody) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD;
        ResponseBody responseBody = (ResponseBody) this.b;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f71157a;
        if (i2 == 0) {
            l.b(obj);
            String strString = responseBody != null ? responseBody.string() : null;
            this.b = null;
            this.f71157a = 1;
            i iVar = this.f71158c;
            if (strString == null) {
                iVar.d("EXCEPTION_RESPONSE", this.f71159d, null);
                objD = Unit.f87273a;
            } else {
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                objD = n.D(kotlinx.coroutines.scheduling.d.f88225a, new DynamicWidgetItemViewModel$loadJSON$2(iVar, strString, null), this);
                if (objD != obj2) {
                    objD = Unit.f87273a;
                }
                if (objD != obj2) {
                    objD = Unit.f87273a;
                }
            }
            if (objD == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
