package in.swiggy.android.docamerapaybill.viewmodels;

import android.net.Uri;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.docamerapaybill.viewmodels.PayBillDineoutViewModel$onQRCodeScanned$1", f = "PayBillDineoutViewModel.kt", l = {952}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class PayBillDineoutViewModel$onQRCodeScanned$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45415a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f45416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f45417d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayBillDineoutViewModel$onQRCodeScanned$1(e eVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f45416c = eVar;
        this.f45417d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        PayBillDineoutViewModel$onQRCodeScanned$1 payBillDineoutViewModel$onQRCodeScanned$1 = new PayBillDineoutViewModel$onQRCodeScanned$1(this.f45416c, this.f45417d, dVar);
        payBillDineoutViewModel$onQRCodeScanned$1.b = obj;
        return payBillDineoutViewModel$onQRCodeScanned$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PayBillDineoutViewModel$onQRCodeScanned$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        e eVar = this.f45416c;
        ObservableBoolean observableBoolean = eVar.c1;
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f45415a;
        String strJ0 = this.f45417d;
        try {
            if (i2 == 0) {
                l.b(obj);
                observableBoolean.f(true);
                eVar.Q.f(false);
                kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
                PayBillDineoutViewModel$onQRCodeScanned$1$expandedLink$1 payBillDineoutViewModel$onQRCodeScanned$1$expandedLink$1 = new PayBillDineoutViewModel$onQRCodeScanned$1$expandedLink$1(eVar, strJ0, null);
                this.b = d0Var;
                this.f45415a = 1;
                obj = n.D(dVar, payBillDineoutViewModel$onQRCodeScanned$1$expandedLink$1, this);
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
            String str = (String) obj;
            if (str != null) {
                strJ0 = str;
            }
            if (!x.x(strJ0, "swiggydiners://", false)) {
                if (!StringsKt.K(strJ0, "af_dp=", false)) {
                    Unit unit = Unit.f87273a;
                    observableBoolean.f(false);
                    return unit;
                }
                strJ0 = StringsKt.j0(strJ0, "af_dp=", strJ0);
            }
            Uri uri = Uri.parse(strJ0);
            if (!Intrinsics.e(uri.getScheme(), "swiggydiners")) {
                eVar.h4();
                eVar.d4().a("scan_qr_resolution_error", e.Y3(eVar, null, strJ0, "invalid_deeplink", 1));
                Unit unit2 = Unit.f87273a;
                observableBoolean.f(false);
                return unit2;
            }
            if (Intrinsics.e(uri.getHost(), "pay")) {
                String lastPathSegment = uri.getLastPathSegment();
                if (lastPathSegment != null) {
                    if (StringsKt.T(lastPathSegment)) {
                        lastPathSegment = null;
                    }
                    if (lastPathSegment != null) {
                        if (strJ0.equals(eVar.O)) {
                            Unit unit3 = Unit.f87273a;
                            observableBoolean.f(false);
                            return unit3;
                        }
                        eVar.O = strJ0;
                        e.S3(eVar);
                        eVar.j4(strJ0, true);
                        Unit unit4 = Unit.f87273a;
                        observableBoolean.f(false);
                        return unit4;
                    }
                }
                eVar.h4();
                Unit unit5 = Unit.f87273a;
                observableBoolean.f(false);
                return unit5;
            }
            if (!Intrinsics.e(uri.getHost(), "cart")) {
                eVar.h4();
                eVar.d4().a("scan_qr_resolution_error", e.Y3(eVar, null, strJ0, "invalid_deeplink", 1));
                Unit unit6 = Unit.f87273a;
                observableBoolean.f(false);
                return unit6;
            }
            if (in.swiggy.android.feature.fingerprint.e.V(uri)) {
                eVar.h4();
                eVar.d4().a("scan_qr_resolution_error", e.Y3(eVar, null, strJ0, "invalid_deeplink", 1));
                Unit unit7 = Unit.f87273a;
                observableBoolean.f(false);
                return unit7;
            }
            String lastPathSegment2 = uri.getLastPathSegment();
            if (lastPathSegment2 != null) {
                String str2 = !StringsKt.T(lastPathSegment2) ? lastPathSegment2 : null;
                if (str2 != null) {
                    String queryParameter = uri.getQueryParameter("lockedTotalBillAmount");
                    if (queryParameter != null && queryParameter.length() != 0) {
                        eVar.e1 = queryParameter;
                        String queryParameter2 = uri.getQueryParameter("state");
                        if (queryParameter2 == null) {
                            queryParameter2 = "BILL_PAYMENT_CART";
                        }
                        String str3 = queryParameter2;
                        String queryParameter3 = uri.getQueryParameter("cartType");
                        if (queryParameter3 == null) {
                            queryParameter3 = VoucherItemKt.DINEOUT;
                        }
                        String strR3 = e.R3(eVar, str2, queryParameter, str3, queryParameter3, strJ0);
                        if (strR3.equals(eVar.O)) {
                            Unit unit8 = Unit.f87273a;
                            observableBoolean.f(false);
                            return unit8;
                        }
                        eVar.O = strR3;
                        e.S3(eVar);
                        eVar.j4(strR3, false);
                        Unit unit9 = Unit.f87273a;
                        observableBoolean.f(false);
                        return unit9;
                    }
                    e.U3(eVar);
                    Unit unit10 = Unit.f87273a;
                    observableBoolean.f(false);
                    return unit10;
                }
            }
            eVar.h4();
            Unit unit11 = Unit.f87273a;
            observableBoolean.f(false);
            return unit11;
        } catch (Exception e2) {
            eVar.h4();
            eVar.d4().a("scan_qr_resolution_error", e.Y3(eVar, null, null, e2.toString(), 3));
            return Unit.f87273a;
        } finally {
            observableBoolean.f(false);
        }
    }
}
