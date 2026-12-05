package in.swiggy.android.mxn.feature.dynamicwidget;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.n;
import okhttp3.ResponseBody;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.feature.dynamicwidget.DynamicWidgetViewModel$fetchJSONDirect$5", f = "DynamicWidgetViewModel.kt", l = {239}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\r\u0010\u0002\u001a\t\u0018\u00010\u0003¢\u0006\u0002\b\u0004H\n"}, d2 = {"<anonymous>", "", "it", "Lokhttp3/ResponseBody;", "Lkotlin/jvm/internal/EnhancedNullability;"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DynamicWidgetViewModel$fetchJSONDirect$5 extends SuspendLambda implements Function2<ResponseBody, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58744a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f58745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f58746d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicWidgetViewModel$fetchJSONDirect$5(i iVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f58745c = iVar;
        this.f58746d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DynamicWidgetViewModel$fetchJSONDirect$5 dynamicWidgetViewModel$fetchJSONDirect$5 = new DynamicWidgetViewModel$fetchJSONDirect$5(this.f58745c, this.f58746d, dVar);
        dynamicWidgetViewModel$fetchJSONDirect$5.b = obj;
        return dynamicWidgetViewModel$fetchJSONDirect$5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DynamicWidgetViewModel$fetchJSONDirect$5) create((ResponseBody) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD;
        ResponseBody responseBody = (ResponseBody) this.b;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f58744a;
        if (i2 == 0) {
            l.b(obj);
            String strString = responseBody != null ? responseBody.string() : null;
            this.b = null;
            this.f58744a = 1;
            i iVar = this.f58745c;
            if (strString == null) {
                iVar.X3("EXCEPTION_RESPONSE", this.f58746d, null);
                objD = Unit.f87273a;
            } else {
                objD = n.D(in.swiggy.android.commons.utils.f.b().R0(), new DynamicWidgetViewModel$loadJSON$2(iVar, strString, null), this);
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
