package in.swiggy.android.dodigitalmenu.transformers;

import com.swiggy.gandalf.widgets.v2.BlackZone;
import com.swiggy.gandalf.widgets.v2.Communication;
import com.swiggy.gandalf.widgets.v2.FailureResponse;
import com.swiggy.gandalf.widgets.v2.Response;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import com.swiggy.gandalf.widgets.v2.SwiggyNotPresent;
import in.swiggy.android.tejas.commons.error.j;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.h;
import okio.ByteString;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.transformers.DineoutDigitalMenuTransformer$execute$1", f = "DineoutDigitalMenuTransformer.kt", l = {28}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/error/s;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class DineoutDigitalMenuTransformer$execute$1 extends SuspendLambda implements Function2<h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46063a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f46064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Response f46065d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutDigitalMenuTransformer$execute$1(e eVar, Response response, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f46064c = eVar;
        this.f46065d = response;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DineoutDigitalMenuTransformer$execute$1 dineoutDigitalMenuTransformer$execute$1 = new DineoutDigitalMenuTransformer$execute$1(this.f46064c, this.f46065d, dVar);
        dineoutDigitalMenuTransformer$execute$1.b = obj;
        return dineoutDigitalMenuTransformer$execute$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutDigitalMenuTransformer$execute$1) create((h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:29:0x0109  */
    /* JADX WARN: Code duplicated, block: B:31:0x0114  */
    /* JADX WARN: Code duplicated, block: B:34:0x0129  */
    /* JADX WARN: Code duplicated, block: B:35:0x012e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0131  */
    /* JADX WARN: Code duplicated, block: B:39:0x0146  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        q qVar;
        s cVar;
        SuccessResponse success;
        Communication communication;
        h hVar = (h) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46063a;
        ByteString byteString = null;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.tejas.f.a aVar = in.swiggy.android.tejas.f.Companion;
            Response response = this.f46065d;
            SuccessResponse success2 = response.getSuccess();
            if (success2 == null) {
                success2 = new SuccessResponse(null, null, null, null, false, null, 0, 0, null, false, null, 0L, false, null, null, 32767, null);
            }
            if (success2.equals(new SuccessResponse(null, null, null, null, false, null, 0, 0, null, false, null, 0L, false, null, null, 32767, null))) {
                FailureResponse failure = response.getFailure();
                if (failure == null) {
                    failure = new FailureResponse(0, null, null, null, 15, null);
                }
                if (failure.equals(new FailureResponse(0, null, null, null, 15, null))) {
                    qVar = new q("default_failure", 200, response.getTid(), response.getSid(), null, 16);
                    cVar = qVar;
                } else {
                    FailureResponse failure2 = response.getFailure();
                    int error_code = failure2 != null ? failure2.getError_code() : 0;
                    FailureResponse failure3 = response.getFailure();
                    String error_message = failure3 != null ? failure3.getError_message() : null;
                    if (error_message == null) {
                        error_message = "";
                    }
                    cVar = new in.swiggy.android.tejas.commons.error.c(error_code, error_message, response.getTid(), response.getSid());
                }
            } else {
                Communication communication2 = success2.getCommunication();
                if (communication2 == null) {
                    communication2 = new Communication(null, null, null, 7, null);
                }
                BlackZone black_zone = communication2.getBlack_zone();
                if (black_zone == null) {
                    black_zone = new BlackZone(null, null, null, 7, null);
                }
                SwiggyNotPresent swiggy_not_present = communication2.getSwiggy_not_present();
                int i3 = 3;
                if (swiggy_not_present == null) {
                    swiggy_not_present = new SwiggyNotPresent(null == true ? 1 : 0, byteString, i3, null == true ? 1 : 0);
                }
                if (communication2.equals(new Communication(null, null, null, 7, null))) {
                    if (!communication2.equals(new Communication(null, null, null, 7, null))) {
                        if (!swiggy_not_present.equals(new SwiggyNotPresent(null == true ? 1 : 0, null == true ? 1 : 0, i3, null == true ? 1 : 0))) {
                            cVar = new j(response.getTid(), response.getSid());
                        }
                    }
                    success = response.getSuccess();
                    if (success != null) {
                        communication = success.getCommunication();
                    } else {
                        communication = null;
                    }
                    if (communication != null) {
                        qVar = new q("success_communication_unknown", 200, response.getTid(), response.getSid(), null, 16);
                    } else {
                        qVar = new q("success_communication_empty", 200, response.getTid(), response.getSid(), null, 16);
                    }
                    cVar = qVar;
                } else {
                    if (black_zone.equals(new BlackZone(null, null, null, 7, null))) {
                        if (!communication2.equals(new Communication(null, null, null, 7, null))) {
                            if (!swiggy_not_present.equals(new SwiggyNotPresent(null == true ? 1 : 0, null == true ? 1 : 0, i3, null == true ? 1 : 0))) {
                                cVar = new j(response.getTid(), response.getSid());
                            }
                        }
                        success = response.getSuccess();
                        if (success != null) {
                            communication = success.getCommunication();
                        } else {
                            communication = null;
                        }
                        if (communication != null) {
                            qVar = new q("success_communication_unknown", 200, response.getTid(), response.getSid(), null, 16);
                        } else {
                            qVar = new q("success_communication_empty", 200, response.getTid(), response.getSid(), null, 16);
                        }
                        cVar = qVar;
                    } else {
                        BlackZone black_zone2 = communication2.getBlack_zone();
                        black_zone2.getClass();
                        String title = black_zone2.getTitle();
                        BlackZone black_zone3 = communication2.getBlack_zone();
                        black_zone3.getClass();
                        cVar = new in.swiggy.android.tejas.commons.error.b(title, black_zone3.getMessage(), response.getTid(), response.getSid());
                    }
                }
            }
            g gVarA = in.swiggy.android.tejas.f.a.a(aVar, cVar, null, null, 30);
            this.b = null;
            this.f46063a = 1;
            if (hVar.emit(gVarA, this) == coroutineSingletons) {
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
