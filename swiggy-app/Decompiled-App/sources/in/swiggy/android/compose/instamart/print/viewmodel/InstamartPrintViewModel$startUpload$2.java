package in.swiggy.android.compose.instamart.print.viewmodel;

import in.swiggy.android.print.DocumentUploadStatus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.print.viewmodel.InstamartPrintViewModel$startUpload$2", f = "InstamartPrintViewModel.kt", l = {324, 328}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartPrintViewModel$startUpload$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33628a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f33629c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartPrintViewModel$startUpload$2(y yVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f33629c = yVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        InstamartPrintViewModel$startUpload$2 instamartPrintViewModel$startUpload$2 = new InstamartPrintViewModel$startUpload$2(this.f33629c, dVar);
        instamartPrintViewModel$startUpload$2.b = obj;
        return instamartPrintViewModel$startUpload$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartPrintViewModel$startUpload$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00dd, code lost:
    
        if (in.swiggy.android.compose.instamart.print.viewmodel.y.T3(r6, r10) == r1) goto L46;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33628a;
        y yVar = this.f33629c;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    kotlin.l.b(obj);
                } else {
                    if (i2 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                }
                return Unit.f87273a;
            }
            kotlin.l.b(obj);
            LinkedHashMap linkedHashMap = yVar.v;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (((DocumentUploadStatus) entry.getValue()).b == DocumentUploadStatus.Status.UPLOADING) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList(linkedHashMap2.size());
            Iterator it = linkedHashMap2.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(kotlinx.coroutines.n.e(d0Var, (kotlinx.coroutines.z) yVar.I.getF87262a(), null, new InstamartPrintViewModel$startUpload$2$2$1(yVar, (Map.Entry) it.next(), null), 2));
            }
            yVar.A = arrayList;
            this.b = null;
            this.f33628a = 1;
            obj = kotlinx.coroutines.f.b(arrayList, this);
            if (obj == coroutineSingletons) {
            }
            return coroutineSingletons;
            Collection collectionValues = yVar.v.values();
            int i3 = 0;
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator it2 = collectionValues.iterator();
                while (it2.hasNext()) {
                    if (((DocumentUploadStatus) it2.next()).b == DocumentUploadStatus.Status.UPLOADED && (i3 = i3 + 1) < 0) {
                        kotlin.collections.a0.o();
                        throw null;
                    }
                }
            }
            if (i3 > 0) {
                this.b = null;
                this.f33628a = 2;
            } else {
                yVar.Z3();
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            String message = e3.getMessage();
            if (message == null) {
                message = e3.getClass().getSimpleName();
            }
            yVar.c4("print_upload_failure", o0.b(new Pair("error_message", message)));
            yVar.q.L3();
            q0 q0Var = yVar.r;
            n nVar = new n();
            q0Var.getClass();
            q0Var.l(null, nVar);
        }
        return Unit.f87273a;
    }
}
