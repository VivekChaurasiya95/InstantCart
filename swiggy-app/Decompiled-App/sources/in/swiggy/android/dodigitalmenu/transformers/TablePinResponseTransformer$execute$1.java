package in.swiggy.android.dodigitalmenu.transformers;

import com.swiggy.presentation.dinersone.v1.Info;
import com.swiggy.presentation.dinersone.v1.ResponseWithCta;
import com.swiggy.presentation.dinersone.v1.TablePin;
import in.swiggy.android.dodigitalmenu.model.response.TablePinData$PinStatus;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.transformers.TablePinResponseTransformer$execute$1", f = "TablePinResponseTransformer.kt", l = {54}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/dodigitalmenu/model/response/e;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class TablePinResponseTransformer$execute$1 extends SuspendLambda implements Function2<h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46068a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ResponseWithCta f46069c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TablePinResponseTransformer$execute$1(ResponseWithCta responseWithCta, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f46069c = responseWithCta;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TablePinResponseTransformer$execute$1 tablePinResponseTransformer$execute$1 = new TablePinResponseTransformer$execute$1(this.f46069c, dVar);
        tablePinResponseTransformer$execute$1.b = obj;
        return tablePinResponseTransformer$execute$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TablePinResponseTransformer$execute$1) create((h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.dodigitalmenu.model.response.d dVar;
        TablePinData$PinStatus tablePinData$PinStatusValueOf;
        h hVar = (h) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46068a;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.tejas.f.a aVar = in.swiggy.android.tejas.f.Companion;
            ResponseWithCta responseWithCta = this.f46069c;
            Info info = responseWithCta.getInfo();
            if ((info != null ? info.getTable_pin() : null) != null) {
                TablePin table_pin = info.getTable_pin();
                table_pin.getClass();
                in.swiggy.android.dodigitalmenu.model.response.c cVar = TablePinData$PinStatus.Companion;
                String status = table_pin.getStatus();
                cVar.getClass();
                status.getClass();
                try {
                    String upperCase = status.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    tablePinData$PinStatusValueOf = TablePinData$PinStatus.valueOf(upperCase);
                } catch (Exception unused) {
                    tablePinData$PinStatusValueOf = TablePinData$PinStatus.UNKNOWN;
                }
                dVar = new in.swiggy.android.dodigitalmenu.model.response.d(tablePinData$PinStatusValueOf, table_pin.getPin(), table_pin.getTable_no(), table_pin.getHost_name(), table_pin.getRestaurant_flow(), table_pin.getMessage(), table_pin.getParent_order_id());
            } else {
                dVar = null;
            }
            in.swiggy.android.tejas.h hVarB = in.swiggy.android.tejas.f.a.b(aVar, new in.swiggy.android.dodigitalmenu.model.response.e(dVar, responseWithCta.getStatus_code(), responseWithCta.getStatus_message(), responseWithCta.getStatus_title(), responseWithCta.getCta_text()), null, 6);
            this.b = null;
            this.f46068a = 1;
            if (hVar.emit(hVarB, this) == coroutineSingletons) {
                return coroutineSingletons;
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
