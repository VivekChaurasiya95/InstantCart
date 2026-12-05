package in.swiggy.android.print;

import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.print.data.BatchValidateDocument;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f62318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.feature.print.b f62319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f62320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f62321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData f62322h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f62323i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f62324j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f62325k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f62326l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MutableLiveData f62327m;
    public final MutableLiveData n;
    public final ObservableField o;
    public int p;
    public int q;
    public int r;
    public final q0 s;
    public final q0 t;
    public final q0 u;
    public List v;

    public e(in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.a aVar) {
        kVar.getClass();
        aVar.getClass();
        this.f62318d = kVar;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f62321g = mutableLiveData;
        this.f62322h = mutableLiveData;
        this.f62323i = new ObservableField();
        this.f62324j = new ObservableField();
        Boolean bool = Boolean.FALSE;
        this.f62325k = new ObservableField(bool);
        this.f62326l = new ObservableField();
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.f62327m = mutableLiveData2;
        this.n = mutableLiveData2;
        this.o = new ObservableField(bool);
        String string = kVar.getString(v.continue_to_print);
        String string2 = kVar.getString(v.continue_to_print);
        DocumentUploadStatusBottomSheetViewModel$_continueButtonStateModel$1 documentUploadStatusBottomSheetViewModel$_continueButtonStateModel$1 = new DocumentUploadStatusBottomSheetViewModel$_continueButtonStateModel$1(0, this, e.class, "onContinueToPrint", "onContinueToPrint()V", 0);
        in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
        in.swiggy.android.dls.cardcontainer.f fVar = in.swiggy.android.dls.cardcontainer.f.n;
        BusinessLine businessLine = BusinessLine.Instamart;
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) aVar;
        AppType appTypeA = dVar.a();
        in.swiggy.android.dls.compose.superbutton.k kVar2 = in.swiggy.android.dls.compose.superbutton.k.b;
        in.swiggy.android.dls.compose.superbutton.a aVar2 = in.swiggy.android.dls.compose.superbutton.a.f44472c;
        this.s = kotlinx.coroutines.flow.i.a(new in.swiggy.android.dlsutils.state.a(string, string2, documentUploadStatusBottomSheetViewModel$_continueButtonStateModel$1, oVar, kVar2, aVar2, null, null, fVar, businessLine, null, appTypeA, null, 108416));
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new in.swiggy.android.dlsutils.state.a(kVar.j(u.reupload_unsuccessful_documents, 1), kVar.j(u.reupload_unsuccessful_documents, 1), new DocumentUploadStatusBottomSheetViewModel$_reuploadButtonStateModel$1(0, this, e.class, "onReuploadDocuments", "onReuploadDocuments()V", 0), new in.swiggy.android.dls.compose.superbutton.o(null), kVar2, aVar2, null, null, fVar, businessLine, null, dVar.a(), null, 108416));
        this.t = q0VarA;
        this.u = q0VarA;
        this.v = EmptyList.f87280a;
    }

    public final ArrayList R3() {
        List list = this.v;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((DocumentUploadStatus) obj).b == DocumentUploadStatus.Status.SUCCESS) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            BatchValidateDocument batchValidateDocument = ((DocumentUploadStatus) it.next()).f62252e;
            if (batchValidateDocument != null) {
                arrayList2.add(batchValidateDocument);
            }
        }
        return arrayList2;
    }

    public final void S3() {
        List list = this.v;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((DocumentUploadStatus) obj).b == DocumentUploadStatus.Status.ERROR) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            this.f62321g.setValue(new in.swiggy.android.commons.utils.l(Boolean.TRUE));
        }
        in.swiggy.android.feature.print.b bVar = this.f62319e;
        if (bVar == null) {
            Intrinsics.l("fileUploadActionsImpl");
            throw null;
        }
        EventType eventType = EventType.CLICK;
        String str = this.f62320f;
        if (str == null) {
            Intrinsics.l("screenName");
            throw null;
        }
        in.swiggy.android.feature.print.b.d(bVar, eventType, str, "click-reupload", p0.g(new Pair("total_no_of_docs", String.valueOf(this.r)), new Pair("successful_docs_uploaded", String.valueOf(this.p)), new Pair("failed_docs_upload", String.valueOf(this.q)), new Pair("upload_result", q.a(this.v))), 8);
    }

    public final void T3(String str) {
        in.swiggy.android.feature.print.b bVar = this.f62319e;
        if (bVar == null) {
            Intrinsics.l("fileUploadActionsImpl");
            throw null;
        }
        EventType eventType = EventType.CLICK;
        String str2 = this.f62320f;
        if (str2 == null) {
            Intrinsics.l("screenName");
            throw null;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        Pair pair = new Pair("action", lowerCase);
        List list = this.v;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str3 = (String) CollectionsKt.d0(StringsKt__StringsKt.split$default(((DocumentUploadStatus) it.next()).f62249a.getContentType(), new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null));
            if (str3 != null) {
                arrayList.add(str3);
            }
        }
        in.swiggy.android.feature.print.b.d(bVar, eventType, str2, "click-cta", p0.g(pair, new Pair("doc_type", q.d(arrayList)), new Pair("total_no_of_docs", String.valueOf(this.v.size())), new Pair("no_of_docs_processed", String.valueOf(R3().size()))), 8);
    }

    public final void U3() {
        boolean z;
        boolean z2;
        if (this.v.isEmpty()) {
            return;
        }
        int i2 = u.document_capitalized;
        int i3 = this.r;
        in.swiggy.android.mvvm.services.k kVar = this.f62318d;
        this.f62323i.f(kVar.d(v.document_status_title_format, Integer.valueOf(this.p), Integer.valueOf(this.r), kVar.j(i2, i3)));
        List listS0 = CollectionsKt.s0(new in.swiggy.android.feature.address.a(11), this.v);
        ArrayList arrayList = new ArrayList(b0.q(listS0, 10));
        boolean z3 = false;
        int i4 = 0;
        for (Object obj : listS0) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                a0.p();
                throw null;
            }
            arrayList.add(new b((DocumentUploadStatus) obj, !(i4 == this.v.size() - 1)));
            i4 = i5;
        }
        this.f62324j.f(CollectionsKt.E0(arrayList));
        List list = this.v;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((DocumentUploadStatus) it.next()).b == DocumentUploadStatus.Status.ERROR) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        List list2 = this.v;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((DocumentUploadStatus) it2.next()).b != DocumentUploadStatus.Status.ERROR) {
                        z2 = false;
                        break;
                    }
                } else {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = true;
            break;
        }
        this.f62325k.f(Boolean.valueOf(z && !z2));
        List list3 = this.v;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator it3 = list3.iterator();
            do {
                if (!it3.hasNext()) {
                    z3 = true;
                    break;
                }
            } while (((DocumentUploadStatus) it3.next()).b == DocumentUploadStatus.Status.ERROR);
        } else {
            z3 = true;
            break;
        }
        this.o.f(Boolean.valueOf(z3));
        int i6 = this.q;
        if (i6 > 0) {
            String strJ = kVar.j(u.reupload_unsuccessful_documents, i6);
            q0 q0Var = this.t;
            in.swiggy.android.dlsutils.state.a aVarA = in.swiggy.android.dlsutils.state.a.a((in.swiggy.android.dlsutils.state.a) q0Var.getValue(), strJ, strJ, null, null, null, 131068);
            q0Var.getClass();
            q0Var.l(null, aVarA);
            this.f62326l.f(strJ);
        }
        in.swiggy.android.feature.print.b bVar = this.f62319e;
        if (bVar == null) {
            Intrinsics.l("fileUploadActionsImpl");
            throw null;
        }
        EventType eventType = EventType.IMPRESSION;
        String str = this.f62320f;
        if (str == null) {
            Intrinsics.l("screenName");
            throw null;
        }
        in.swiggy.android.feature.print.b.d(bVar, eventType, str, "impression-upload-summary", p0.g(new Pair("total_no_of_docs", String.valueOf(this.r)), new Pair("successful_docs_uploaded", String.valueOf(this.p)), new Pair("failed_docs_upload", String.valueOf(this.q)), new Pair("upload_result", q.a(this.v))), 8);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        U3();
    }
}
