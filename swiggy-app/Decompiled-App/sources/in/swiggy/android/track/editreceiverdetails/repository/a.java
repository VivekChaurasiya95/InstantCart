package in.swiggy.android.track.editreceiverdetails.repository;

import defpackage.e;
import in.swiggy.android.tejas.commons.error.o;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.r;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import in.swiggy.android.track.editreceiverdetails.repository.api.b;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.k;
import kotlin.l;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f66319a;
    public final in.swiggy.android.track.editreceiverdetails.repository.api.a b;

    public a(b bVar, in.swiggy.android.track.editreceiverdetails.repository.api.a aVar) {
        this.f66319a = bVar;
        this.b = aVar;
    }

    public static g b() {
        return f.a.a(f.Companion, new in.swiggy.android.tejas.commons.error.g(7, null, null, null), null, null, 30);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, ContinuationImpl continuationImpl) throws Throwable {
        EditReceiverDetailsRepository$checkReceiverDetailsUpdateEligibility$1 editReceiverDetailsRepository$checkReceiverDetailsUpdateEligibility$1;
        Object failure;
        if (continuationImpl instanceof EditReceiverDetailsRepository$checkReceiverDetailsUpdateEligibility$1) {
            editReceiverDetailsRepository$checkReceiverDetailsUpdateEligibility$1 = (EditReceiverDetailsRepository$checkReceiverDetailsUpdateEligibility$1) continuationImpl;
            int i2 = editReceiverDetailsRepository$checkReceiverDetailsUpdateEligibility$1.f66316c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                editReceiverDetailsRepository$checkReceiverDetailsUpdateEligibility$1.f66316c = i2 - Integer.MIN_VALUE;
            } else {
                editReceiverDetailsRepository$checkReceiverDetailsUpdateEligibility$1 = new EditReceiverDetailsRepository$checkReceiverDetailsUpdateEligibility$1(this, continuationImpl);
            }
        } else {
            editReceiverDetailsRepository$checkReceiverDetailsUpdateEligibility$1 = new EditReceiverDetailsRepository$checkReceiverDetailsUpdateEligibility$1(this, continuationImpl);
        }
        Object objA = editReceiverDetailsRepository$checkReceiverDetailsUpdateEligibility$1.f66315a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = editReceiverDetailsRepository$checkReceiverDetailsUpdateEligibility$1.f66316c;
        try {
            if (i3 == 0) {
                l.b(objA);
                k kVar = Result.b;
                in.swiggy.android.track.editreceiverdetails.repository.api.a aVar = this.b;
                editReceiverDetailsRepository$checkReceiverDetailsUpdateEligibility$1.f66316c = 1;
                objA = aVar.a(str, editReceiverDetailsRepository$checkReceiverDetailsUpdateEligibility$1);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objA);
            }
            failure = (Response) objA;
            k kVar2 = Result.b;
        } catch (Throwable th) {
            k kVar3 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null && (thA instanceof CancellationException)) {
            throw thA;
        }
        boolean z = failure instanceof Result.Failure;
        if (z) {
            Throwable thA2 = Result.a(failure);
            return thA2 != null ? f.a.a(f.Companion, new r(2, null, thA2), null, null, 30) : b();
        }
        Response response = (Response) (z ? null : failure);
        if (response == null) {
            return b();
        }
        in.swiggy.android.tejas.r.INSTANCE.getClass();
        return in.swiggy.android.tejas.r.g(response);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(in.swiggy.android.tejas.deliveryInstructions.e eVar, ContinuationImpl continuationImpl) throws Throwable {
        EditReceiverDetailsRepository$updateReceiverDetails$1 editReceiverDetailsRepository$updateReceiverDetails$1;
        Object failure;
        if (continuationImpl instanceof EditReceiverDetailsRepository$updateReceiverDetails$1) {
            editReceiverDetailsRepository$updateReceiverDetails$1 = (EditReceiverDetailsRepository$updateReceiverDetails$1) continuationImpl;
            int i2 = editReceiverDetailsRepository$updateReceiverDetails$1.f66318c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                editReceiverDetailsRepository$updateReceiverDetails$1.f66318c = i2 - Integer.MIN_VALUE;
            } else {
                editReceiverDetailsRepository$updateReceiverDetails$1 = new EditReceiverDetailsRepository$updateReceiverDetails$1(this, continuationImpl);
            }
        } else {
            editReceiverDetailsRepository$updateReceiverDetails$1 = new EditReceiverDetailsRepository$updateReceiverDetails$1(this, continuationImpl);
        }
        Object objA = editReceiverDetailsRepository$updateReceiverDetails$1.f66317a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = editReceiverDetailsRepository$updateReceiverDetails$1.f66318c;
        try {
            if (i3 == 0) {
                l.b(objA);
                k kVar = Result.b;
                b bVar = this.f66319a;
                editReceiverDetailsRepository$updateReceiverDetails$1.f66318c = 1;
                objA = bVar.a(eVar, editReceiverDetailsRepository$updateReceiverDetails$1);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objA);
            }
            failure = (Response) objA;
            k kVar2 = Result.b;
        } catch (Throwable th) {
            k kVar3 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null && (thA instanceof CancellationException)) {
            throw thA;
        }
        boolean z = failure instanceof Result.Failure;
        if (z) {
            Throwable thA2 = Result.a(failure);
            return thA2 != null ? f.a.a(f.Companion, new r(2, null, thA2), null, null, 30) : b();
        }
        if (z) {
            failure = null;
        }
        Response response = (Response) failure;
        if (response == null) {
            return b();
        }
        in.swiggy.android.tejas.deliveryInstructions.f fVar = (in.swiggy.android.tejas.deliveryInstructions.f) response.body();
        if (response.code() == 503 || response.code() == 403) {
            return new g(new in.swiggy.android.tejas.commons.error.g(7, null, null, null), Integer.valueOf(response.code()), null, 22);
        }
        if (response.code() == 429) {
            return new g(new o(), Integer.valueOf(response.code()), null, 22);
        }
        if (fVar == null || !response.isSuccessful()) {
            return new g(new q(fVar == null ? in.swiggy.android.tejas.r.MESSAGE_NULL_RESPONSE_BODY : in.swiggy.android.tejas.r.MESSAGE_UNSUCCESSFUL_RESPONSE, Integer.valueOf(response.code()), null, null, null, 28), null, null, 30);
        }
        return fVar.getCode() != 0 ? new g(new q(fVar.getMessage(), null, null, null, null, 30), null, null, 30) : new h(6, (Integer) null, fVar);
    }
}
