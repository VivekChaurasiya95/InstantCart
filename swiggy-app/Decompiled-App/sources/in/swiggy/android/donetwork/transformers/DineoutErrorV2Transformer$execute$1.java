package in.swiggy.android.donetwork.transformers;

import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.gandalf.widgets.v2.BlackZone;
import com.swiggy.gandalf.widgets.v2.Communication;
import com.swiggy.gandalf.widgets.v2.FailureResponse;
import com.swiggy.gandalf.widgets.v2.Response;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import com.swiggy.gandalf.widgets.v2.SwiggyNotPresent;
import defpackage.e;
import in.swiggy.android.tejas.commons.error.j;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.flow.h;
import okio.ByteString;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.donetwork.transformers.DineoutErrorV2Transformer$execute$1", f = "DineoutErrorV2Transformer.kt", l = {GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/error/s;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class DineoutErrorV2Transformer$execute$1 extends SuspendLambda implements Function2<h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47211a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f47212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Response f47213d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutErrorV2Transformer$execute$1(b bVar, Response response, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f47212c = bVar;
        this.f47213d = response;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DineoutErrorV2Transformer$execute$1 dineoutErrorV2Transformer$execute$1 = new DineoutErrorV2Transformer$execute$1(this.f47212c, this.f47213d, dVar);
        dineoutErrorV2Transformer$execute$1.b = obj;
        return dineoutErrorV2Transformer$execute$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutErrorV2Transformer$execute$1) create((h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:29:0x0102  */
    /* JADX WARN: Code duplicated, block: B:31:0x010d  */
    /* JADX WARN: Code duplicated, block: B:32:0x011c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0122  */
    /* JADX WARN: Code duplicated, block: B:35:0x0135  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        s qVar;
        h hVar = (h) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47211a;
        ByteString byteString = null;
        if (i2 == 0) {
            l.b(obj);
            f.a aVar = f.Companion;
            Response response = this.f47213d;
            SuccessResponse success = response.getSuccess();
            if (success == null) {
                success = new SuccessResponse(null, null, null, null, false, null, 0, 0, null, false, null, 0L, false, null, null, 32767, null);
            }
            Communication communication = success.getCommunication();
            if (communication == null) {
                communication = new Communication(null, null, null, 7, null);
            }
            BlackZone black_zone = communication.getBlack_zone();
            if (black_zone == null) {
                black_zone = new BlackZone(null, null, null, 7, null);
            }
            SwiggyNotPresent swiggy_not_present = communication.getSwiggy_not_present();
            int i3 = 3;
            if (swiggy_not_present == null) {
                swiggy_not_present = new SwiggyNotPresent(null == true ? 1 : 0, byteString, i3, null == true ? 1 : 0);
            }
            if (success.equals(new SuccessResponse(null, null, null, null, false, null, 0, 0, null, false, null, 0L, false, null, null, 32767, null))) {
                if (Intrinsics.e(response.getFailure(), new FailureResponse(0, null, null, null, 15, null))) {
                    qVar = new q("default_failure", 200, response.getTid(), response.getSid(), null, 16);
                } else {
                    FailureResponse failure = response.getFailure();
                    int error_code = failure != null ? failure.getError_code() : 0;
                    FailureResponse failure2 = response.getFailure();
                    String error_message = failure2 != null ? failure2.getError_message() : null;
                    if (error_message == null) {
                        error_message = "";
                    }
                    qVar = new in.swiggy.android.tejas.commons.error.c(error_code, error_message, response.getTid(), response.getSid());
                }
            } else {
                if (communication.equals(new Communication(null, null, null, 7, null))) {
                    if (!communication.equals(new Communication(null, null, null, 7, null))) {
                        if (!swiggy_not_present.equals(new SwiggyNotPresent(null == true ? 1 : 0, null == true ? 1 : 0, i3, null == true ? 1 : 0))) {
                            qVar = new j(response.getTid(), response.getSid());
                        } else if (success.getCommunication() != null) {
                            qVar = new q("success_communication_unknown", 200, response.getTid(), response.getSid(), null, 16);
                        } else {
                            qVar = new q("success_communication_empty", 200, response.getTid(), response.getSid(), null, 16);
                        }
                    } else if (success.getCommunication() != null) {
                        qVar = new q("success_communication_unknown", 200, response.getTid(), response.getSid(), null, 16);
                    } else {
                        qVar = new q("success_communication_empty", 200, response.getTid(), response.getSid(), null, 16);
                    }
                } else {
                    if (black_zone.equals(new BlackZone(null, null, null, 7, null))) {
                        if (!communication.equals(new Communication(null, null, null, 7, null))) {
                            if (!swiggy_not_present.equals(new SwiggyNotPresent(null == true ? 1 : 0, null == true ? 1 : 0, i3, null == true ? 1 : 0))) {
                                qVar = new j(response.getTid(), response.getSid());
                            } else if (success.getCommunication() != null) {
                                qVar = new q("success_communication_unknown", 200, response.getTid(), response.getSid(), null, 16);
                            } else {
                                qVar = new q("success_communication_empty", 200, response.getTid(), response.getSid(), null, 16);
                            }
                        } else if (success.getCommunication() != null) {
                            qVar = new q("success_communication_unknown", 200, response.getTid(), response.getSid(), null, 16);
                        } else {
                            qVar = new q("success_communication_empty", 200, response.getTid(), response.getSid(), null, 16);
                        }
                    } else {
                        qVar = new in.swiggy.android.tejas.commons.error.b(black_zone.getTitle(), black_zone.getMessage(), response.getTid(), response.getSid());
                    }
                }
            }
            g gVarA = f.a.a(aVar, qVar, null, null, 30);
            this.b = null;
            this.f47211a = 1;
            if (hVar.emit(gVarA, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
