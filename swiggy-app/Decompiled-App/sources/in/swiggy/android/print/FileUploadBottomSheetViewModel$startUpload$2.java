package in.swiggy.android.print;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.print.FileUploadBottomSheetViewModel$startUpload$2", f = "FileUploadBottomSheetViewModel.kt", l = {552, 559}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FileUploadBottomSheetViewModel$startUpload$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62265a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f62266c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileUploadBottomSheetViewModel$startUpload$2(o oVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f62266c = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        FileUploadBottomSheetViewModel$startUpload$2 fileUploadBottomSheetViewModel$startUpload$2 = new FileUploadBottomSheetViewModel$startUpload$2(this.f62266c, dVar);
        fileUploadBottomSheetViewModel$startUpload$2.b = obj;
        return fileUploadBottomSheetViewModel$startUpload$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FileUploadBottomSheetViewModel$startUpload$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d4, code lost:
    
        if (r0.c4(r11) == r3) goto L46;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        o oVar = this.f62266c;
        LinkedHashMap linkedHashMap = oVar.B;
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f62265a;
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
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (((DocumentUploadStatus) entry.getValue()).b == DocumentUploadStatus.Status.UPLOADING) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList(linkedHashMap2.size());
            Iterator it = linkedHashMap2.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(kotlinx.coroutines.n.e(d0Var, oVar.K, null, new FileUploadBottomSheetViewModel$startUpload$2$2$1(oVar, (Map.Entry) it.next(), null), 2));
            }
            oVar.L = arrayList;
            this.b = null;
            this.f62265a = 1;
            obj = kotlinx.coroutines.f.b(arrayList, this);
            if (obj == coroutineSingletons) {
            }
            return coroutineSingletons;
            Collection collectionValues = linkedHashMap.values();
            int i3 = 0;
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator it2 = collectionValues.iterator();
                while (it2.hasNext()) {
                    if (((DocumentUploadStatus) it2.next()).b == DocumentUploadStatus.Status.UPLOADED && (i3 = i3 + 1) < 0) {
                        a0.o();
                        throw null;
                    }
                }
            }
            if (i3 > 0) {
                this.b = null;
                this.f62265a = 2;
            }
        } catch (Exception e2) {
            in.swiggy.android.feature.print.b bVarU3 = oVar.U3();
            Pair pair = new Pair("screen_name", oVar.Q);
            Pair pair2 = new Pair("exception_source", "startUpload");
            String message = e2.getMessage();
            if (message == null) {
                message = e2.getClass().getSimpleName();
            }
            bVarU3.b("print_upload_failure", p0.g(pair, pair2, new Pair("error_message", message), new Pair("total_documents", new Integer(oVar.D))));
            oVar.f62342j.L3();
        }
        return Unit.f87273a;
    }
}
