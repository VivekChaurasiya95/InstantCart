package in.swiggy.android.mvvm.viewmodels.settings;

import android.content.Intent;
import androidx.work.impl.model.p;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.nux.activities.ForgotPasswordOTPActivityV2;
import in.swiggy.android.nux.constants.AccountDeletionStatusCode;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.settings.SettingsActivityViewModel$onDeleteAccountDialogClicked$1$1$1", f = "SettingsActivityViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SettingsActivityViewModel$onDeleteAccountDialogClicked$1$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f58217a;
    public final /* synthetic */ d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsActivityViewModel$onDeleteAccountDialogClicked$1$1$1(f fVar, d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f58217a = fVar;
        this.b = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SettingsActivityViewModel$onDeleteAccountDialogClicked$1$1$1(this.f58217a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SettingsActivityViewModel$onDeleteAccountDialogClicked$1$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x009d  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:27:0x00af  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String statusMessage;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        f fVar = this.f58217a;
        boolean z = fVar instanceof h;
        String str2 = null;
        d dVar = this.b;
        if (z) {
            in.swiggy.android.tejas.commons.api.models.b bVar = (in.swiggy.android.tejas.commons.api.models.b) ((h) fVar).c();
            bVar.getClass();
            Integer statusCode = bVar.getStatusCode();
            if (statusCode == null) {
                dVar.x4(dVar.f4().getString(m.something_went_wrong), true, false);
                dVar.w4(dVar.f4().getString(m.something_went_wrong), GTMEventsType.ACCOUNT_DELETION_ERROR_MESSAGE_POPUP);
            } else if (statusCode.intValue() == 28) {
                dVar.x4(null, false, false);
                int i2 = ForgotPasswordOTPActivityV2.D;
                in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) dVar.D.f12629a;
                mVar.getClass();
                Intent intent = new Intent(mVar.getActivity(), (Class<?>) ForgotPasswordOTPActivityV2.class);
                intent.putExtra("userPhoneNumber", "");
                intent.putExtra("comingFrom", "account_deletion");
                mVar.startActivity(intent);
            } else {
                Integer statusCode2 = bVar.getStatusCode();
                if (statusCode2 != null) {
                    int iIntValue = statusCode2.intValue();
                    AccountDeletionStatusCode.Companion.getClass();
                    str = (String) AccountDeletionStatusCode.codeToMessageMap.get(Integer.valueOf(iIntValue));
                } else {
                    str = null;
                }
                if (str == null) {
                    statusMessage = bVar.getStatusMessage();
                    if (statusMessage != null && !StringsKt.T(statusMessage)) {
                        str2 = statusMessage;
                    }
                    if (str2 == null) {
                        str = "Something went wrong, Please try again";
                    } else {
                        str = str2;
                    }
                } else {
                    if (StringsKt.T(str)) {
                        str = null;
                    }
                    if (str == null) {
                        statusMessage = bVar.getStatusMessage();
                        if (statusMessage != null) {
                            str2 = statusMessage;
                        }
                        if (str2 == null) {
                            str = "Something went wrong, Please try again";
                        } else {
                            str = str2;
                        }
                    }
                }
                dVar.w4(str, GTMEventsType.ACCOUNT_DELETION_ERROR_MESSAGE_POPUP);
                dVar.x4(str, true, false);
            }
        } else {
            if (!(fVar instanceof g)) {
                p.j();
                return null;
            }
            dVar.x4(((g) fVar).b(), true, false);
        }
        return Unit.f87273a;
    }
}
