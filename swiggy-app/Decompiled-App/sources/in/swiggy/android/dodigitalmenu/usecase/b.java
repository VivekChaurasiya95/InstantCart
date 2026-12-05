package in.swiggy.android.dodigitalmenu.usecase;

import androidx.work.impl.model.p;
import in.swiggy.android.dodigitalmenu.model.response.TablePinData$PinStatus;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46242a;
    public final /* synthetic */ kotlinx.coroutines.flow.h b;

    public /* synthetic */ b(kotlinx.coroutines.flow.h hVar, int i2) {
        this.f46242a = i2;
        this.b = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:138:0x0261  */
    /* JADX WARN: Code duplicated, block: B:184:0x0309  */
    /* JADX WARN: Code duplicated, block: B:202:0x037b  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:68:0x0135  */
    /* JADX WARN: Code duplicated, block: B:77:0x014f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0021  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        ClaimLegalDrinkingAgeSessionUseCase$invoke$$inlined$map$1$2$1 claimLegalDrinkingAgeSessionUseCase$invoke$$inlined$map$1$2$1;
        Result.Failure failure;
        Object obj2;
        Result result;
        FetchTablePinUseCase$invoke$$inlined$map$1$2$1 fetchTablePinUseCase$invoke$$inlined$map$1$2$1;
        Object failure2;
        String str;
        String str2;
        FireDigitalMenuQrScanUseCase$invoke$$inlined$map$1$2$1 fireDigitalMenuQrScanUseCase$invoke$$inlined$map$1$2$1;
        Object failure3;
        SubmitQuickActionUseCase$invoke$$inlined$map$1$2$1 submitQuickActionUseCase$invoke$$inlined$map$1$2$1;
        Object failure4;
        UpdateLegalDrinkingAgeConsentUseCase$invoke$$inlined$map$1$2$1 updateLegalDrinkingAgeConsentUseCase$invoke$$inlined$map$1$2$1;
        Result.Failure failure5;
        Object obj3;
        Result result2;
        VerifyPinUseCase$invoke$$inlined$map$1$2$1 verifyPinUseCase$invoke$$inlined$map$1$2$1;
        Object failure6;
        String str3;
        int i2 = this.f46242a;
        String str4 = "";
        kotlinx.coroutines.flow.h hVar = this.b;
        switch (i2) {
            case 0:
                if (dVar instanceof ClaimLegalDrinkingAgeSessionUseCase$invoke$$inlined$map$1$2$1) {
                    claimLegalDrinkingAgeSessionUseCase$invoke$$inlined$map$1$2$1 = (ClaimLegalDrinkingAgeSessionUseCase$invoke$$inlined$map$1$2$1) dVar;
                    int i3 = claimLegalDrinkingAgeSessionUseCase$invoke$$inlined$map$1$2$1.b;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        claimLegalDrinkingAgeSessionUseCase$invoke$$inlined$map$1$2$1.b = i3 - Integer.MIN_VALUE;
                    } else {
                        claimLegalDrinkingAgeSessionUseCase$invoke$$inlined$map$1$2$1 = new ClaimLegalDrinkingAgeSessionUseCase$invoke$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    claimLegalDrinkingAgeSessionUseCase$invoke$$inlined$map$1$2$1 = new ClaimLegalDrinkingAgeSessionUseCase$invoke$$inlined$map$1$2$1(this, dVar);
                }
                Object obj4 = claimLegalDrinkingAgeSessionUseCase$invoke$$inlined$map$1$2$1.f46210a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i4 = claimLegalDrinkingAgeSessionUseCase$invoke$$inlined$map$1$2$1.b;
                if (i4 == 0) {
                    kotlin.l.b(obj4);
                    in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
                    if (fVar instanceof in.swiggy.android.tejas.h) {
                        in.swiggy.android.dodigitalmenu.model.response.h hVar2 = (in.swiggy.android.dodigitalmenu.model.response.h) ((in.swiggy.android.tejas.h) fVar).c();
                        hVar2.getClass();
                        obj2 = (in.swiggy.android.dodigitalmenu.model.response.i) hVar2.f46032a.get("LEGAL_DRINKING_AGE_CONSENT");
                        if (obj2 != null) {
                            kotlin.k kVar = Result.b;
                        } else {
                            kotlin.k kVar2 = Result.b;
                            failure = new Result.Failure(new Exception("LEGAL_DRINKING_AGE_CONSENT missing in session configs"));
                        }
                        result = new Result(obj2);
                        claimLegalDrinkingAgeSessionUseCase$invoke$$inlined$map$1$2$1.b = 1;
                        if (hVar.emit(result, claimLegalDrinkingAgeSessionUseCase$invoke$$inlined$map$1$2$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                            p.j();
                            return null;
                        }
                        kotlin.k kVar3 = Result.b;
                        failure = new Result.Failure(new Exception(((in.swiggy.android.tejas.g) fVar).a().toString()));
                    }
                    obj2 = failure;
                    result = new Result(obj2);
                    claimLegalDrinkingAgeSessionUseCase$invoke$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(result, claimLegalDrinkingAgeSessionUseCase$invoke$$inlined$map$1$2$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i4 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj4);
                }
                return Unit.f87273a;
            case 1:
                if (dVar instanceof FetchTablePinUseCase$invoke$$inlined$map$1$2$1) {
                    fetchTablePinUseCase$invoke$$inlined$map$1$2$1 = (FetchTablePinUseCase$invoke$$inlined$map$1$2$1) dVar;
                    int i5 = fetchTablePinUseCase$invoke$$inlined$map$1$2$1.b;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        fetchTablePinUseCase$invoke$$inlined$map$1$2$1.b = i5 - Integer.MIN_VALUE;
                    } else {
                        fetchTablePinUseCase$invoke$$inlined$map$1$2$1 = new FetchTablePinUseCase$invoke$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    fetchTablePinUseCase$invoke$$inlined$map$1$2$1 = new FetchTablePinUseCase$invoke$$inlined$map$1$2$1(this, dVar);
                }
                Object obj5 = fetchTablePinUseCase$invoke$$inlined$map$1$2$1.f46227a;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i6 = fetchTablePinUseCase$invoke$$inlined$map$1$2$1.b;
                if (i6 == 0) {
                    kotlin.l.b(obj5);
                    in.swiggy.android.tejas.f fVar2 = (in.swiggy.android.tejas.f) obj;
                    if (fVar2 instanceof in.swiggy.android.tejas.h) {
                        in.swiggy.android.dodigitalmenu.model.response.e eVar = (in.swiggy.android.dodigitalmenu.model.response.e) ((in.swiggy.android.tejas.h) fVar2).c();
                        in.swiggy.android.dodigitalmenu.model.response.d dVar2 = eVar.f46027a;
                        kotlin.k kVar4 = Result.b;
                        boolean z = eVar.b == 0 && dVar2 != null;
                        if (dVar2 == null || (str2 = dVar2.f46025f) == null) {
                            String str5 = eVar.f46029d;
                            String str6 = eVar.f46028c;
                            if (str6.length() > 0) {
                                str4 = str6;
                            } else if (str5.length() > 0) {
                                str4 = str5;
                            }
                            str = str4;
                        } else {
                            str = str2;
                        }
                        failure2 = new i(z, dVar2, str, eVar.b, dVar2 != null && dVar2.f46021a == TablePinData$PinStatus.PIN_GENERATED_BY_OTHER_USER);
                    } else {
                        if (!(fVar2 instanceof in.swiggy.android.tejas.g)) {
                            p.j();
                            return null;
                        }
                        kotlin.k kVar5 = Result.b;
                        failure2 = new Result.Failure(new Exception(((in.swiggy.android.tejas.g) fVar2).a().toString()));
                    }
                    Result result3 = new Result(failure2);
                    fetchTablePinUseCase$invoke$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(result3, fetchTablePinUseCase$invoke$$inlined$map$1$2$1) == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                } else {
                    if (i6 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj5);
                }
                return Unit.f87273a;
            case 2:
                if (dVar instanceof FireDigitalMenuQrScanUseCase$invoke$$inlined$map$1$2$1) {
                    fireDigitalMenuQrScanUseCase$invoke$$inlined$map$1$2$1 = (FireDigitalMenuQrScanUseCase$invoke$$inlined$map$1$2$1) dVar;
                    int i7 = fireDigitalMenuQrScanUseCase$invoke$$inlined$map$1$2$1.b;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        fireDigitalMenuQrScanUseCase$invoke$$inlined$map$1$2$1.b = i7 - Integer.MIN_VALUE;
                    } else {
                        fireDigitalMenuQrScanUseCase$invoke$$inlined$map$1$2$1 = new FireDigitalMenuQrScanUseCase$invoke$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    fireDigitalMenuQrScanUseCase$invoke$$inlined$map$1$2$1 = new FireDigitalMenuQrScanUseCase$invoke$$inlined$map$1$2$1(this, dVar);
                }
                Object obj6 = fireDigitalMenuQrScanUseCase$invoke$$inlined$map$1$2$1.f46230a;
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i8 = fireDigitalMenuQrScanUseCase$invoke$$inlined$map$1$2$1.b;
                if (i8 == 0) {
                    kotlin.l.b(obj6);
                    in.swiggy.android.tejas.f fVar3 = (in.swiggy.android.tejas.f) obj;
                    if (fVar3 instanceof in.swiggy.android.tejas.h) {
                        kotlin.k kVar6 = Result.b;
                        failure3 = Unit.f87273a;
                    } else {
                        if (!(fVar3 instanceof in.swiggy.android.tejas.g)) {
                            p.j();
                            return null;
                        }
                        kotlin.k kVar7 = Result.b;
                        in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar3;
                        failure3 = new Result.Failure(new FireDigitalMenuQrScanUseCase$QrScanException(gVar.c(), gVar.a().toString()));
                    }
                    Result result4 = new Result(failure3);
                    fireDigitalMenuQrScanUseCase$invoke$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(result4, fireDigitalMenuQrScanUseCase$invoke$$inlined$map$1$2$1) == coroutineSingletons3) {
                        return coroutineSingletons3;
                    }
                } else {
                    if (i8 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj6);
                }
                return Unit.f87273a;
            case 3:
                if (dVar instanceof SubmitQuickActionUseCase$invoke$$inlined$map$1$2$1) {
                    submitQuickActionUseCase$invoke$$inlined$map$1$2$1 = (SubmitQuickActionUseCase$invoke$$inlined$map$1$2$1) dVar;
                    int i9 = submitQuickActionUseCase$invoke$$inlined$map$1$2$1.b;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        submitQuickActionUseCase$invoke$$inlined$map$1$2$1.b = i9 - Integer.MIN_VALUE;
                    } else {
                        submitQuickActionUseCase$invoke$$inlined$map$1$2$1 = new SubmitQuickActionUseCase$invoke$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    submitQuickActionUseCase$invoke$$inlined$map$1$2$1 = new SubmitQuickActionUseCase$invoke$$inlined$map$1$2$1(this, dVar);
                }
                Object obj7 = submitQuickActionUseCase$invoke$$inlined$map$1$2$1.f46234a;
                CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = submitQuickActionUseCase$invoke$$inlined$map$1$2$1.b;
                if (i10 == 0) {
                    kotlin.l.b(obj7);
                    in.swiggy.android.tejas.f fVar4 = (in.swiggy.android.tejas.f) obj;
                    if (fVar4 instanceof in.swiggy.android.tejas.h) {
                        in.swiggy.android.dodigitalmenu.model.response.b bVar = (in.swiggy.android.dodigitalmenu.model.response.b) ((in.swiggy.android.tejas.h) fVar4).c();
                        kotlin.k kVar8 = Result.b;
                        boolean z2 = bVar.b == 0;
                        in.swiggy.android.dodigitalmenu.model.response.a aVar = bVar.f46017a;
                        String string = bVar.f46018c;
                        if (string == null || string.length() == 0) {
                            String str7 = aVar != null ? aVar.b : null;
                            string = (str7 == null || str7.length() == 0) ? ResponseBody.EMPTY.toString() : aVar.b;
                        }
                        failure4 = new k(z2, string, bVar.b);
                    } else {
                        if (!(fVar4 instanceof in.swiggy.android.tejas.g)) {
                            p.j();
                            return null;
                        }
                        in.swiggy.android.tejas.g gVar2 = (in.swiggy.android.tejas.g) fVar4;
                        gVar2.a().toString().getClass();
                        kotlin.k kVar9 = Result.b;
                        failure4 = new Result.Failure(new Exception(gVar2.a().toString()));
                    }
                    Result result5 = new Result(failure4);
                    submitQuickActionUseCase$invoke$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(result5, submitQuickActionUseCase$invoke$$inlined$map$1$2$1) == coroutineSingletons4) {
                        return coroutineSingletons4;
                    }
                } else {
                    if (i10 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj7);
                }
                return Unit.f87273a;
            case 4:
                if (dVar instanceof UpdateLegalDrinkingAgeConsentUseCase$invoke$$inlined$map$1$2$1) {
                    updateLegalDrinkingAgeConsentUseCase$invoke$$inlined$map$1$2$1 = (UpdateLegalDrinkingAgeConsentUseCase$invoke$$inlined$map$1$2$1) dVar;
                    int i11 = updateLegalDrinkingAgeConsentUseCase$invoke$$inlined$map$1$2$1.b;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        updateLegalDrinkingAgeConsentUseCase$invoke$$inlined$map$1$2$1.b = i11 - Integer.MIN_VALUE;
                    } else {
                        updateLegalDrinkingAgeConsentUseCase$invoke$$inlined$map$1$2$1 = new UpdateLegalDrinkingAgeConsentUseCase$invoke$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    updateLegalDrinkingAgeConsentUseCase$invoke$$inlined$map$1$2$1 = new UpdateLegalDrinkingAgeConsentUseCase$invoke$$inlined$map$1$2$1(this, dVar);
                }
                Object obj8 = updateLegalDrinkingAgeConsentUseCase$invoke$$inlined$map$1$2$1.f46236a;
                CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i12 = updateLegalDrinkingAgeConsentUseCase$invoke$$inlined$map$1$2$1.b;
                if (i12 == 0) {
                    kotlin.l.b(obj8);
                    in.swiggy.android.tejas.f fVar5 = (in.swiggy.android.tejas.f) obj;
                    if (fVar5 instanceof in.swiggy.android.tejas.h) {
                        in.swiggy.android.tejas.h hVar3 = (in.swiggy.android.tejas.h) fVar5;
                        if (((in.swiggy.android.dodigitalmenu.model.response.g) hVar3.c()).f46031a == 0) {
                            kotlin.k kVar10 = Result.b;
                            obj3 = Unit.f87273a;
                        } else {
                            kotlin.k kVar11 = Result.b;
                            failure5 = new Result.Failure(new Exception(((in.swiggy.android.dodigitalmenu.model.response.g) hVar3.c()).b));
                        }
                        result2 = new Result(obj3);
                        updateLegalDrinkingAgeConsentUseCase$invoke$$inlined$map$1$2$1.b = 1;
                        if (hVar.emit(result2, updateLegalDrinkingAgeConsentUseCase$invoke$$inlined$map$1$2$1) == coroutineSingletons5) {
                            return coroutineSingletons5;
                        }
                    } else {
                        if (!(fVar5 instanceof in.swiggy.android.tejas.g)) {
                            p.j();
                            return null;
                        }
                        kotlin.k kVar12 = Result.b;
                        failure5 = new Result.Failure(new Exception(((in.swiggy.android.tejas.g) fVar5).a().toString()));
                    }
                    obj3 = failure5;
                    result2 = new Result(obj3);
                    updateLegalDrinkingAgeConsentUseCase$invoke$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(result2, updateLegalDrinkingAgeConsentUseCase$invoke$$inlined$map$1$2$1) == coroutineSingletons5) {
                        return coroutineSingletons5;
                    }
                } else {
                    if (i12 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj8);
                }
                return Unit.f87273a;
            default:
                if (dVar instanceof VerifyPinUseCase$invoke$$inlined$map$1$2$1) {
                    verifyPinUseCase$invoke$$inlined$map$1$2$1 = (VerifyPinUseCase$invoke$$inlined$map$1$2$1) dVar;
                    int i13 = verifyPinUseCase$invoke$$inlined$map$1$2$1.b;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        verifyPinUseCase$invoke$$inlined$map$1$2$1.b = i13 - Integer.MIN_VALUE;
                    } else {
                        verifyPinUseCase$invoke$$inlined$map$1$2$1 = new VerifyPinUseCase$invoke$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    verifyPinUseCase$invoke$$inlined$map$1$2$1 = new VerifyPinUseCase$invoke$$inlined$map$1$2$1(this, dVar);
                }
                Object obj9 = verifyPinUseCase$invoke$$inlined$map$1$2$1.f46240a;
                CoroutineSingletons coroutineSingletons6 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i14 = verifyPinUseCase$invoke$$inlined$map$1$2$1.b;
                if (i14 == 0) {
                    kotlin.l.b(obj9);
                    in.swiggy.android.tejas.f fVar6 = (in.swiggy.android.tejas.f) obj;
                    if (fVar6 instanceof in.swiggy.android.tejas.h) {
                        in.swiggy.android.dodigitalmenu.model.response.k kVar13 = (in.swiggy.android.dodigitalmenu.model.response.k) ((in.swiggy.android.tejas.h) fVar6).c();
                        in.swiggy.android.dodigitalmenu.model.response.j jVar = kVar13.f46037c;
                        kotlin.k kVar14 = Result.b;
                        boolean z3 = kVar13.f46036a == 0 && jVar != null && Intrinsics.e(jVar.f46035a, "SUCCESS");
                        String string2 = kVar13.b;
                        if (string2.length() <= 0) {
                            string2 = ResponseBody.EMPTY.toString();
                        }
                        failure6 = new m(z3, jVar, string2, kVar13.f46036a, (jVar == null || (str3 = jVar.b) == null) ? "" : str3);
                    } else {
                        if (!(fVar6 instanceof in.swiggy.android.tejas.g)) {
                            p.j();
                            return null;
                        }
                        kotlin.k kVar15 = Result.b;
                        failure6 = new Result.Failure(new Exception(((in.swiggy.android.tejas.g) fVar6).a().toString()));
                    }
                    Result result6 = new Result(failure6);
                    verifyPinUseCase$invoke$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(result6, verifyPinUseCase$invoke$$inlined$map$1$2$1) == coroutineSingletons6) {
                        return coroutineSingletons6;
                    }
                } else {
                    if (i14 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj9);
                }
                return Unit.f87273a;
        }
    }
}
