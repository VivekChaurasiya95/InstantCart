package in.swiggy.android.compose.instamart.print.viewmodel;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.print.DocumentUploadStatus;
import in.swiggy.android.tejas.print.data.FileInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.print.viewmodel.InstamartPrintViewModel$fetchPreSigned$1", f = "InstamartPrintViewModel.kt", l = {280}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartPrintViewModel$fetchPreSigned$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedHashMap f33609a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f33610c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartPrintViewModel$fetchPreSigned$1(y yVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f33610c = yVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartPrintViewModel$fetchPreSigned$1(this.f33610c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartPrintViewModel$fetchPreSigned$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LinkedHashMap linkedHashMap;
        Object objK;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        y yVar = this.f33610c;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                LinkedHashMap linkedHashMap2 = yVar.v;
                linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap2.entrySet()) {
                    if (((DocumentUploadStatus) entry.getValue()).b == DocumentUploadStatus.Status.UPLOADING) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return Unit.f87273a;
                }
                q0 q0Var = yVar.r;
                p pVar = new p(0, yVar.C, yVar.V3(), false);
                q0Var.getClass();
                q0Var.l(null, pVar);
                yVar.g4(EventType.IMPRESSION, "impression-upload-documents", p0.c());
                yVar.h4("uploading");
                Collection<DocumentUploadStatus> collectionValues = linkedHashMap.values();
                ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(collectionValues, 10));
                for (DocumentUploadStatus documentUploadStatus : collectionValues) {
                    arrayList.add(new in.swiggy.android.tejas.print.data.p(documentUploadStatus.f62249a.getFileId(), documentUploadStatus.f62249a.getFileName()));
                }
                in.swiggy.android.tejas.print.data.j jVar = new in.swiggy.android.tejas.print.data.j(arrayList);
                in.swiggy.android.tejas.print.a aVar = yVar.f33717d;
                ViewModelKt.getViewModelScope(yVar);
                this.f33609a = linkedHashMap;
                this.b = 1;
                objK = kotlinx.coroutines.flow.i.k(kotlinx.coroutines.flow.i.n(((in.swiggy.android.instamart.print.b) aVar).f54049a.b(jVar), in.swiggy.android.commons.utils.f.b().R0()), this);
                if (objK == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                LinkedHashMap linkedHashMap3 = this.f33609a;
                kotlin.l.b(obj);
                linkedHashMap = linkedHashMap3;
                objK = obj;
            }
            in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objK;
            if (fVar instanceof in.swiggy.android.tejas.h) {
                List listB = ((in.swiggy.android.tejas.print.data.m) ((in.swiggy.android.tejas.h) fVar).c()).b();
                int iA = o0.a(kotlin.collections.b0.q(listB, 10));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(iA);
                for (Object obj2 : listB) {
                    linkedHashMap4.put(((in.swiggy.android.tejas.print.data.s) obj2).d(), obj2);
                }
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    int iIntValue = ((Number) entry2.getKey()).intValue();
                    DocumentUploadStatus documentUploadStatus2 = (DocumentUploadStatus) entry2.getValue();
                    in.swiggy.android.tejas.print.data.s sVar = (in.swiggy.android.tejas.print.data.s) linkedHashMap4.get(documentUploadStatus2.f62249a.getFileId());
                    if (sVar != null) {
                        yVar.v.put(new Integer(iIntValue), DocumentUploadStatus.a(documentUploadStatus2, FileInfo.a(documentUploadStatus2.f62249a, sVar.d(), sVar.e(), sVar.b(), sVar.c()), null, null, null, null, 30));
                    }
                }
                y.R3(yVar);
            } else {
                if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                    throw new NoWhenBranchMatchedException();
                }
                in.swiggy.android.tejas.commons.error.s sVarA = ((in.swiggy.android.tejas.g) fVar).a();
                yVar.getClass();
                String strY3 = y.Y3(sVarA);
                if (strY3 == null) {
                    strY3 = "Sorry! File upload failed";
                }
                yVar.c4("print_presigned_url_failure", o0.b(new Pair("error_message", strY3)));
                q0 q0Var2 = yVar.r;
                n nVar = new n();
                q0Var2.getClass();
                q0Var2.l(null, nVar);
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            String message = e3.getMessage();
            if (message == null) {
                message = e3.getClass().getSimpleName();
            }
            yVar.c4("print_presigned_url_failure", o0.b(new Pair("error_message", message)));
            q0 q0Var3 = yVar.r;
            n nVar2 = new n();
            q0Var3.getClass();
            q0Var3.l(null, nVar2);
        }
        return Unit.f87273a;
    }
}
