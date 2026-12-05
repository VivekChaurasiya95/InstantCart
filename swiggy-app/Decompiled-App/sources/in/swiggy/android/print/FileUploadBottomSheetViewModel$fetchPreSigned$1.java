package in.swiggy.android.print;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.tejas.print.data.FileInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.print.FileUploadBottomSheetViewModel$fetchPreSigned$1", f = "FileUploadBottomSheetViewModel.kt", l = {674}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FileUploadBottomSheetViewModel$fetchPreSigned$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedHashMap f62253a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f62254c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileUploadBottomSheetViewModel$fetchPreSigned$1(o oVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f62254c = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FileUploadBottomSheetViewModel$fetchPreSigned$1(this.f62254c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FileUploadBottomSheetViewModel$fetchPreSigned$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x01d1  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LinkedHashMap linkedHashMap;
        Object objK;
        String strB;
        o oVar = this.f62254c;
        MutableLiveData mutableLiveData = oVar.f62344l;
        LinkedHashMap linkedHashMap2 = oVar.B;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        k kVar = k.f62333a;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                oVar.b4();
                oVar.x.f(oVar.f62338f.getString(v.we_dont_print_offensive));
                linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap2.entrySet()) {
                    if (((DocumentUploadStatus) entry.getValue()).b == DocumentUploadStatus.Status.UPLOADING) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return Unit.f87273a;
                }
                Collection<DocumentUploadStatus> collectionValues = linkedHashMap.values();
                ArrayList arrayList = new ArrayList(b0.q(collectionValues, 10));
                for (DocumentUploadStatus documentUploadStatus : collectionValues) {
                    arrayList.add(new in.swiggy.android.tejas.print.data.p(documentUploadStatus.f62249a.getFileId(), documentUploadStatus.f62249a.getFileName()));
                }
                in.swiggy.android.tejas.print.a aVar = oVar.f62336d;
                ViewModelKt.getViewModelScope(oVar);
                in.swiggy.android.tejas.print.data.j jVar = new in.swiggy.android.tejas.print.data.j(arrayList);
                this.f62253a = linkedHashMap;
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
                LinkedHashMap linkedHashMap3 = this.f62253a;
                kotlin.l.b(obj);
                linkedHashMap = linkedHashMap3;
                objK = obj;
            }
            in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objK;
            if (fVar instanceof in.swiggy.android.tejas.h) {
                List listB = ((in.swiggy.android.tejas.print.data.m) ((in.swiggy.android.tejas.h) fVar).c()).b();
                int iA = o0.a(b0.q(listB, 10));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(iA);
                for (Object obj2 : listB) {
                    linkedHashMap4.put(((in.swiggy.android.tejas.print.data.s) obj2).d(), obj2);
                }
                for (Iterator it = linkedHashMap.entrySet().iterator(); it.hasNext(); it = it) {
                    Map.Entry entry2 = (Map.Entry) it.next();
                    int iIntValue = ((Number) entry2.getKey()).intValue();
                    DocumentUploadStatus documentUploadStatus2 = (DocumentUploadStatus) entry2.getValue();
                    in.swiggy.android.tejas.print.data.s sVar = (in.swiggy.android.tejas.print.data.s) linkedHashMap4.get(documentUploadStatus2.f62249a.getFileId());
                    if (sVar != null) {
                        linkedHashMap2.put(new Integer(iIntValue), DocumentUploadStatus.a(documentUploadStatus2, FileInfo.a(documentUploadStatus2.f62249a, sVar.d(), sVar.e(), sVar.b(), sVar.c()), null, null, null, null, 30));
                    }
                }
                oVar.r.postValue(CollectionsKt.E0(linkedHashMap2.values()));
                o.R3(oVar);
            } else {
                if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                    throw new NoWhenBranchMatchedException();
                }
                in.swiggy.android.tejas.commons.error.s sVarA = ((in.swiggy.android.tejas.g) fVar).a();
                if (sVarA instanceof in.swiggy.android.tejas.commons.error.n) {
                    strB = ((in.swiggy.android.tejas.commons.error.n) sVarA).a();
                } else if (sVarA instanceof in.swiggy.android.tejas.commons.error.r) {
                    String strB2 = ((in.swiggy.android.tejas.commons.error.r) sVarA).b();
                    if (strB2 == null) {
                        Throwable thA = ((in.swiggy.android.tejas.commons.error.r) sVarA).a();
                        if (thA != null) {
                            strB = thA.getMessage();
                        } else {
                            strB = null;
                        }
                    } else {
                        strB = strB2;
                    }
                } else if (sVarA instanceof in.swiggy.android.tejas.commons.error.q) {
                    strB = ((in.swiggy.android.tejas.commons.error.q) sVarA).a();
                } else if (sVarA instanceof in.swiggy.android.tejas.commons.error.c) {
                    strB = ((in.swiggy.android.tejas.commons.error.c) sVarA).b();
                } else if (sVarA instanceof in.swiggy.android.tejas.commons.error.g) {
                    strB = ((in.swiggy.android.tejas.commons.error.g) sVarA).b();
                } else {
                    strB = null;
                }
                in.swiggy.android.feature.print.b bVarU3 = oVar.U3();
                Pair pair = new Pair("screen_name", oVar.Q);
                in.swiggy.android.tejas.commons.error.s sVarA2 = ((in.swiggy.android.tejas.g) fVar).a();
                bVarU3.b("print_presigned_url_failure", p0.g(pair, new Pair("error_type", sVarA2 != null ? sVarA2.getClass().getSimpleName() : "unknown"), new Pair("error_message", strB != null ? kotlin.text.b0.I(200, strB) : "unknown"), new Pair("total_documents", new Integer(oVar.D))));
                mutableLiveData.setValue(kVar);
            }
        } catch (Exception e2) {
            in.swiggy.android.feature.print.b bVarU4 = oVar.U3();
            Pair pair2 = new Pair("screen_name", oVar.Q);
            Pair pair3 = new Pair("exception_source", "fetchPreSigned");
            String message = e2.getMessage();
            if (message == null) {
                message = e2.getClass().getSimpleName();
            }
            bVarU4.b("print_presigned_url_failure", p0.g(pair2, pair3, new Pair("error_message", message), new Pair("total_documents", new Integer(oVar.D))));
            mutableLiveData.setValue(kVar);
        }
        return Unit.f87273a;
    }
}
