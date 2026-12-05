package in.swiggy.android.tejas.print.usecase;

import androidx.work.impl.model.p;
import in.swiggy.android.tejas.commons.error.n;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.print.data.BatchValidateDocument;
import in.swiggy.android.tejas.print.data.DocumentMetaInfo;
import in.swiggy.android.tejas.print.data.ValidationStatus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements h {
    final /* synthetic */ h $$this$flow;
    final /* synthetic */ Ref$BooleanRef $hasPending;

    public d(Ref$BooleanRef ref$BooleanRef, h hVar) {
        this.$hasPending = ref$BooleanRef;
        this.$$this$flow = hVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        String docId;
        f fVar = (f) obj;
        if (!(fVar instanceof in.swiggy.android.tejas.h)) {
            if (fVar instanceof g) {
                Object objEmit = this.$$this$flow.emit(new g(new n(null), null, null, 30), dVar);
                return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : Unit.f87273a;
            }
            p.j();
            return null;
        }
        in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar;
        List<BatchValidateDocument> listB = ((in.swiggy.android.tejas.print.data.e) hVar.c()).b();
        ArrayList arrayList = new ArrayList(b0.q(listB, 10));
        for (BatchValidateDocument batchValidateDocument : listB) {
            DocumentMetaInfo documentMetaInfo = batchValidateDocument.getDocumentMetaInfo();
            if (documentMetaInfo != null && ((docId = documentMetaInfo.getDocId()) == null || docId.length() == 0)) {
                documentMetaInfo.m(batchValidateDocument.getDocId());
            }
            arrayList.add(batchValidateDocument);
        }
        ((in.swiggy.android.tejas.print.data.e) hVar.c()).getClass();
        in.swiggy.android.tejas.print.data.e eVar = new in.swiggy.android.tejas.print.data.e(arrayList);
        Ref$BooleanRef ref$BooleanRef = this.$hasPending;
        List listB2 = eVar.b();
        boolean z = false;
        if (!(listB2 instanceof Collection) || !listB2.isEmpty()) {
            Iterator it = listB2.iterator();
            while (it.hasNext()) {
                if (((BatchValidateDocument) it.next()).getValidationStatus() == ValidationStatus.VALIDATION_STATUS_PENDING) {
                    z = true;
                    break;
                }
            }
        }
        ref$BooleanRef.f87424a = z;
        if (this.$hasPending.f87424a) {
            return Unit.f87273a;
        }
        Object objEmit2 = this.$$this$flow.emit(new in.swiggy.android.tejas.h(6, (Integer) null, eVar), dVar);
        return objEmit2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit2 : Unit.f87273a;
    }
}
