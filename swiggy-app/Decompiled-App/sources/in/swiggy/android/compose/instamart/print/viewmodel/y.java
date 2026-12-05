package in.swiggy.android.compose.instamart.print.viewmodel;

import androidx.lifecycle.ViewModelKt;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.print.DocumentUploadStatus;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.print.data.BatchValidateDocument;
import in.swiggy.android.tejas.print.data.DocumentMetaInfo;
import in.swiggy.android.tejas.print.data.FileInfo;
import in.swiggy.android.tejas.print.data.ValidateDocumentResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes5.dex */
public final class y extends in.swiggy.android.mvvm.aarch.a {
    public ArrayList A;
    public int B;
    public int C;
    public boolean D;
    public boolean E;
    public Pair F;
    public List G;
    public final Lazy H;
    public final Lazy I;
    public final androidx.compose.runtime.livedata.a J;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.print.a f33717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IFeatureFlags f33718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.imCart.y f33719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f33720g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f33721h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f33722i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f33723j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f33724k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f33725l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f33726m;
    public String n;
    public final String o;
    public final MapBuilder p;
    public final in.swiggy.android.print.x q;
    public final q0 r;
    public final kotlinx.coroutines.flow.e0 s;
    public final j0 t;
    public final kotlinx.coroutines.flow.d0 u;
    public final LinkedHashMap v;
    public final LinkedHashMap w;
    public final kotlinx.coroutines.sync.c x;
    public u1 y;
    public u1 z;

    public y(in.swiggy.android.tejas.print.a aVar, IFeatureFlags iFeatureFlags, in.swiggy.android.imCart.y yVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.instamart.repository.k kVar, in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.repositories.interfaces.a aVar3, in.swiggy.android.mvvm.services.k kVar2, String str, String str2, boolean z, in.swiggy.android.commons.utils.a aVar4) {
        aVar.getClass();
        iFeatureFlags.getClass();
        yVar.getClass();
        aVar2.getClass();
        kVar.getClass();
        bVar.getClass();
        aVar3.getClass();
        kVar2.getClass();
        str.getClass();
        str2.getClass();
        aVar4.getClass();
        this.f33717d = aVar;
        this.f33718e = iFeatureFlags;
        this.f33719f = yVar;
        this.f33720g = aVar2;
        this.f33721h = kVar;
        this.f33722i = bVar;
        this.f33723j = aVar3;
        this.f33724k = kVar2;
        this.f33725l = str2;
        this.f33726m = z;
        this.n = str;
        this.o = "compose-print-upload";
        MapBuilder mapBuilder = new MapBuilder();
        str2 = StringsKt.T(str2) ? null : str2;
        if (str2 != null) {
            mapBuilder.put("storeID", str2);
        }
        if (z) {
            mapBuilder.put("is_from_share", Boolean.TRUE);
        }
        this.p = mapBuilder.b();
        this.q = new in.swiggy.android.print.x();
        q0 q0VarA = kotlinx.coroutines.flow.i.a(o.f33706a);
        this.r = q0VarA;
        this.s = kotlinx.coroutines.flow.i.d(q0VarA);
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 1, null, 5);
        this.t = j0VarB;
        this.u = kotlinx.coroutines.flow.i.c(j0VarB);
        this.v = new LinkedHashMap();
        this.w = new LinkedHashMap();
        this.x = kotlinx.coroutines.sync.d.a();
        this.G = EmptyList.f87280a;
        this.H = LazyKt.lazy(new in.swiggy.android.compose.instamart.print.composable.m(this, 2));
        this.I = LazyKt.lazy(new in.swiggy.android.compose.instamart.print.composable.m(this, 3));
        this.J = new androidx.compose.runtime.livedata.a(this, 2);
    }

    public static final void R3(y yVar) {
        LinkedHashMap linkedHashMap = yVar.w;
        u1 u1Var = yVar.z;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        yVar.q.J3();
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            linkedHashMap.put(Integer.valueOf(((Number) it.next()).intValue()), 0);
        }
        yVar.D = false;
        yVar.z = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(yVar), null, null, new InstamartPrintViewModel$startUpload$2(yVar, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:58:0x011f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0127  */
    /* JADX WARN: Code duplicated, block: B:66:0x0143  */
    /* JADX WARN: Code duplicated, block: B:68:0x0147  */
    /* JADX WARN: Code duplicated, block: B:70:0x0156  */
    /* JADX WARN: Code duplicated, block: B:74:0x016f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0195  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x013c, code lost:
    
        if (k4(r0, r1, r2, null, null, null, r6, 28) == r8) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01c3, code lost:
    
        if (k4(r0, r1, r2, null, "system error", null, r6, 20) == r8) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object S3(y yVar, int i2, ContinuationImpl continuationImpl) {
        InstamartPrintViewModel$uploadAsync$1 instamartPrintViewModel$uploadAsync$1;
        FileInfo fileInfo;
        String docId;
        FileInfo fileInfo2;
        in.swiggy.android.tejas.print.data.a0 a0Var;
        FileInfo fileInfo3;
        in.swiggy.android.tejas.f fVar;
        DocumentUploadStatus.Status status;
        String strY3;
        FileInfo fileInfo4;
        in.swiggy.android.tejas.f fVar2;
        final y yVar2 = yVar;
        final int i3 = i2;
        in.swiggy.android.repositories.interfaces.a aVar = yVar2.f33723j;
        if (continuationImpl instanceof InstamartPrintViewModel$uploadAsync$1) {
            instamartPrintViewModel$uploadAsync$1 = (InstamartPrintViewModel$uploadAsync$1) continuationImpl;
            int i4 = instamartPrintViewModel$uploadAsync$1.f33645g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                instamartPrintViewModel$uploadAsync$1.f33645g = i4 - Integer.MIN_VALUE;
            } else {
                instamartPrintViewModel$uploadAsync$1 = new InstamartPrintViewModel$uploadAsync$1(yVar2, continuationImpl);
            }
        } else {
            instamartPrintViewModel$uploadAsync$1 = new InstamartPrintViewModel$uploadAsync$1(yVar2, continuationImpl);
        }
        InstamartPrintViewModel$uploadAsync$1 instamartPrintViewModel$uploadAsync$2 = instamartPrintViewModel$uploadAsync$1;
        Object objA = instamartPrintViewModel$uploadAsync$2.f33643e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = instamartPrintViewModel$uploadAsync$2.f33645g;
        if (i5 == 0) {
            kotlin.l.b(objA);
            DocumentUploadStatus documentUploadStatus = (DocumentUploadStatus) yVar2.v.get(new Integer(i3));
            if (documentUploadStatus == null || (fileInfo = documentUploadStatus.f62249a) == null) {
                return Unit.f87273a;
            }
            String preSignedUrl = fileInfo.getPreSignedUrl();
            if (preSignedUrl == null || preSignedUrl.length() == 0 || (docId = fileInfo.getDocId()) == null || docId.length() == 0) {
                DocumentUploadStatus.Status status2 = DocumentUploadStatus.Status.ERROR;
                instamartPrintViewModel$uploadAsync$2.b = null;
                instamartPrintViewModel$uploadAsync$2.f33640a = i3;
                instamartPrintViewModel$uploadAsync$2.f33645g = 1;
            } else {
                in.swiggy.android.repositories.saveablecontexts.f fVar3 = (in.swiggy.android.repositories.saveablecontexts.f) aVar;
                String strT = fVar3.t();
                if (strT == null) {
                    strT = "0";
                } else {
                    if (strT.length() <= 0) {
                        strT = null;
                    }
                    if (strT == null) {
                        strT = "0";
                    }
                }
                String str = strT;
                String string = fileInfo.getUri().toString();
                string.getClass();
                String fileName = fileInfo.getFileName();
                String contentType = fileInfo.getContentType();
                String preSignedUrl2 = fileInfo.getPreSignedUrl();
                if (preSignedUrl2 == null) {
                    preSignedUrl2 = "";
                }
                String str2 = preSignedUrl2;
                Function1 function1 = new Function1() { // from class: in.swiggy.android.compose.instamart.print.viewmodel.w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int iIntValue = ((Integer) obj).intValue();
                        y yVar3 = this.f33715a;
                        yVar3.getClass();
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(yVar3), null, null, new InstamartPrintViewModel$onFileUploadProgress$1(yVar3, i3, iIntValue, null), 3);
                        return Unit.f87273a;
                    }
                };
                String strK = fVar3.K();
                strK.getClass();
                in.swiggy.android.tejas.print.data.a0 a0Var2 = new in.swiggy.android.tejas.print.data.a0(string, fileName, contentType, str2, null, function1, str, strK, fileInfo.getHeaders());
                DocumentUploadStatus.Status status3 = DocumentUploadStatus.Status.UPLOADING;
                instamartPrintViewModel$uploadAsync$2.b = fileInfo;
                instamartPrintViewModel$uploadAsync$2.f33641c = a0Var2;
                instamartPrintViewModel$uploadAsync$2.f33640a = i3;
                instamartPrintViewModel$uploadAsync$2.f33645g = 2;
                if (k4(yVar2, i3, status3, null, null, null, instamartPrintViewModel$uploadAsync$2, 28) != coroutineSingletons) {
                    fileInfo2 = fileInfo;
                    a0Var = a0Var2;
                    in.swiggy.android.tejas.print.a aVar2 = yVar2.f33717d;
                    ViewModelKt.getViewModelScope(yVar2);
                    instamartPrintViewModel$uploadAsync$2.b = fileInfo2;
                    instamartPrintViewModel$uploadAsync$2.f33641c = null;
                    instamartPrintViewModel$uploadAsync$2.f33640a = i3;
                    instamartPrintViewModel$uploadAsync$2.f33645g = 3;
                    objA = ((in.swiggy.android.instamart.print.b) aVar2).a(a0Var, instamartPrintViewModel$uploadAsync$2);
                    if (objA != coroutineSingletons) {
                        fileInfo3 = fileInfo2;
                        fVar = (in.swiggy.android.tejas.f) objA;
                        if (fVar instanceof in.swiggy.android.tejas.h) {
                            DocumentUploadStatus.Status status4 = DocumentUploadStatus.Status.UPLOADED;
                            instamartPrintViewModel$uploadAsync$2.b = null;
                            instamartPrintViewModel$uploadAsync$2.f33641c = null;
                            instamartPrintViewModel$uploadAsync$2.f33642d = null;
                            instamartPrintViewModel$uploadAsync$2.f33640a = i3;
                            instamartPrintViewModel$uploadAsync$2.f33645g = 4;
                        } else {
                            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            status = DocumentUploadStatus.Status.ERROR;
                            in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
                            strY3 = Y3(gVar.a());
                            if (strY3 == null) {
                                strY3 = "Please try uploading again";
                            }
                            instamartPrintViewModel$uploadAsync$2.b = fileInfo3;
                            instamartPrintViewModel$uploadAsync$2.f33641c = null;
                            instamartPrintViewModel$uploadAsync$2.f33642d = gVar;
                            instamartPrintViewModel$uploadAsync$2.f33640a = i3;
                            instamartPrintViewModel$uploadAsync$2.f33645g = 5;
                            yVar2 = yVar;
                            if (k4(yVar2, i3, status, strY3, "system error", null, instamartPrintViewModel$uploadAsync$2, 16) != coroutineSingletons) {
                                fileInfo4 = fileInfo3;
                                fVar2 = fVar;
                                Pair pair = new Pair("file_index", new Integer(i3));
                                Pair pair2 = new Pair("file_name", fileInfo4.getFileName());
                                String strY4 = Y3(((in.swiggy.android.tejas.g) fVar2).a());
                                yVar2.c4("print_upload_failure", p0.g(pair, pair2, new Pair("error_message", strY4 != null ? strY4 : "Please try uploading again")));
                                return Unit.f87273a;
                            }
                        }
                    }
                }
            }
            return coroutineSingletons;
        }
        if (i5 == 1) {
            kotlin.l.b(objA);
            return Unit.f87273a;
        }
        if (i5 == 2) {
            i3 = instamartPrintViewModel$uploadAsync$2.f33640a;
            a0Var = instamartPrintViewModel$uploadAsync$2.f33641c;
            fileInfo2 = instamartPrintViewModel$uploadAsync$2.b;
            kotlin.l.b(objA);
            in.swiggy.android.tejas.print.a aVar3 = yVar2.f33717d;
            ViewModelKt.getViewModelScope(yVar2);
            instamartPrintViewModel$uploadAsync$2.b = fileInfo2;
            instamartPrintViewModel$uploadAsync$2.f33641c = null;
            instamartPrintViewModel$uploadAsync$2.f33640a = i3;
            instamartPrintViewModel$uploadAsync$2.f33645g = 3;
            objA = ((in.swiggy.android.instamart.print.b) aVar3).a(a0Var, instamartPrintViewModel$uploadAsync$2);
            if (objA != coroutineSingletons) {
                fileInfo3 = fileInfo2;
                fVar = (in.swiggy.android.tejas.f) objA;
                if (fVar instanceof in.swiggy.android.tejas.h) {
                    DocumentUploadStatus.Status status5 = DocumentUploadStatus.Status.UPLOADED;
                    instamartPrintViewModel$uploadAsync$2.b = null;
                    instamartPrintViewModel$uploadAsync$2.f33641c = null;
                    instamartPrintViewModel$uploadAsync$2.f33642d = null;
                    instamartPrintViewModel$uploadAsync$2.f33640a = i3;
                    instamartPrintViewModel$uploadAsync$2.f33645g = 4;
                } else {
                    if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    status = DocumentUploadStatus.Status.ERROR;
                    in.swiggy.android.tejas.g gVar2 = (in.swiggy.android.tejas.g) fVar;
                    strY3 = Y3(gVar2.a());
                    if (strY3 == null) {
                        strY3 = "Please try uploading again";
                    }
                    instamartPrintViewModel$uploadAsync$2.b = fileInfo3;
                    instamartPrintViewModel$uploadAsync$2.f33641c = null;
                    instamartPrintViewModel$uploadAsync$2.f33642d = gVar2;
                    instamartPrintViewModel$uploadAsync$2.f33640a = i3;
                    instamartPrintViewModel$uploadAsync$2.f33645g = 5;
                    yVar2 = yVar;
                    if (k4(yVar2, i3, status, strY3, "system error", null, instamartPrintViewModel$uploadAsync$2, 16) != coroutineSingletons) {
                        fileInfo4 = fileInfo3;
                        fVar2 = fVar;
                        Pair pair3 = new Pair("file_index", new Integer(i3));
                        Pair pair4 = new Pair("file_name", fileInfo4.getFileName());
                        String strY5 = Y3(((in.swiggy.android.tejas.g) fVar2).a());
                        yVar2.c4("print_upload_failure", p0.g(pair3, pair4, new Pair("error_message", strY5 != null ? strY5 : "Please try uploading again")));
                        return Unit.f87273a;
                    }
                }
            }
            return coroutineSingletons;
        }
        if (i5 != 3) {
            if (i5 == 4) {
                kotlin.l.b(objA);
                return Unit.f87273a;
            }
            if (i5 != 5) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = instamartPrintViewModel$uploadAsync$2.f33640a;
            fVar2 = instamartPrintViewModel$uploadAsync$2.f33642d;
            fileInfo4 = instamartPrintViewModel$uploadAsync$2.b;
            kotlin.l.b(objA);
            Pair pair5 = new Pair("file_index", new Integer(i3));
            Pair pair6 = new Pair("file_name", fileInfo4.getFileName());
            String strY6 = Y3(((in.swiggy.android.tejas.g) fVar2).a());
            yVar2.c4("print_upload_failure", p0.g(pair5, pair6, new Pair("error_message", strY6 != null ? strY6 : "Please try uploading again")));
            return Unit.f87273a;
        }
        i3 = instamartPrintViewModel$uploadAsync$2.f33640a;
        FileInfo fileInfo5 = instamartPrintViewModel$uploadAsync$2.b;
        kotlin.l.b(objA);
        fileInfo3 = fileInfo5;
        fVar = (in.swiggy.android.tejas.f) objA;
        if (fVar instanceof in.swiggy.android.tejas.h) {
            DocumentUploadStatus.Status status6 = DocumentUploadStatus.Status.UPLOADED;
            instamartPrintViewModel$uploadAsync$2.b = null;
            instamartPrintViewModel$uploadAsync$2.f33641c = null;
            instamartPrintViewModel$uploadAsync$2.f33642d = null;
            instamartPrintViewModel$uploadAsync$2.f33640a = i3;
            instamartPrintViewModel$uploadAsync$2.f33645g = 4;
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            status = DocumentUploadStatus.Status.ERROR;
            in.swiggy.android.tejas.g gVar3 = (in.swiggy.android.tejas.g) fVar;
            strY3 = Y3(gVar3.a());
            if (strY3 == null) {
                strY3 = "Please try uploading again";
            }
            instamartPrintViewModel$uploadAsync$2.b = fileInfo3;
            instamartPrintViewModel$uploadAsync$2.f33641c = null;
            instamartPrintViewModel$uploadAsync$2.f33642d = gVar3;
            instamartPrintViewModel$uploadAsync$2.f33640a = i3;
            instamartPrintViewModel$uploadAsync$2.f33645g = 5;
            yVar2 = yVar;
            if (k4(yVar2, i3, status, strY3, "system error", null, instamartPrintViewModel$uploadAsync$2, 16) != coroutineSingletons) {
                fileInfo4 = fileInfo3;
                fVar2 = fVar;
                Pair pair7 = new Pair("file_index", new Integer(i3));
                Pair pair8 = new Pair("file_name", fileInfo4.getFileName());
                String strY7 = Y3(((in.swiggy.android.tejas.g) fVar2).a());
                yVar2.c4("print_upload_failure", p0.g(pair7, pair8, new Pair("error_message", strY7 != null ? strY7 : "Please try uploading again")));
                return Unit.f87273a;
            }
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0146  */
    /* JADX WARN: Code duplicated, block: B:57:0x0179  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0179 -> B:58:0x017c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object T3(in.swiggy.android.compose.instamart.print.viewmodel.y r18, kotlin.coroutines.jvm.internal.ContinuationImpl r19) {
        /*
            Method dump skipped, instruction units count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.compose.instamart.print.viewmodel.y.T3(in.swiggy.android.compose.instamart.print.viewmodel.y, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static String Y3(in.swiggy.android.tejas.commons.error.s sVar) {
        if (sVar instanceof in.swiggy.android.tejas.commons.error.n) {
            return ((in.swiggy.android.tejas.commons.error.n) sVar).a();
        }
        if (!(sVar instanceof in.swiggy.android.tejas.commons.error.r)) {
            if (sVar instanceof in.swiggy.android.tejas.commons.error.q) {
                return ((in.swiggy.android.tejas.commons.error.q) sVar).a();
            }
            if (sVar instanceof in.swiggy.android.tejas.commons.error.c) {
                return ((in.swiggy.android.tejas.commons.error.c) sVar).b();
            }
            if (sVar instanceof in.swiggy.android.tejas.commons.error.g) {
                return ((in.swiggy.android.tejas.commons.error.g) sVar).b();
            }
            return null;
        }
        in.swiggy.android.tejas.commons.error.r rVar = (in.swiggy.android.tejas.commons.error.r) sVar;
        String strB = rVar.b();
        if (strB != null) {
            return strB;
        }
        Throwable thA = rVar.a();
        if (thA != null) {
            return thA.getMessage();
        }
        return null;
    }

    public static /* synthetic */ Object k4(y yVar, int i2, DocumentUploadStatus.Status status, String str, String str2, BatchValidateDocument batchValidateDocument, ContinuationImpl continuationImpl, int i3) {
        if ((i3 & 4) != 0) {
            str = null;
        }
        if ((i3 & 8) != 0) {
            str2 = null;
        }
        if ((i3 & 16) != 0) {
            batchValidateDocument = null;
        }
        return yVar.j4(i2, status, str, str2, batchValidateDocument, continuationImpl);
    }

    public final void U3() {
        u1 u1Var = this.y;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        u1 u1Var2 = this.z;
        if (u1Var2 != null) {
            in.swiggy.android.commons.utils.p.c(u1Var2);
        }
        ArrayList arrayList = this.A;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                in.swiggy.android.commons.utils.p.c((i0) it.next());
            }
        }
    }

    public final int V3() {
        Collection collectionValues = this.v.values();
        int i2 = 0;
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return 0;
        }
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            DocumentUploadStatus.Status status = ((DocumentUploadStatus) it.next()).b;
            if (status == DocumentUploadStatus.Status.UPLOADED || status == DocumentUploadStatus.Status.ERROR || status == DocumentUploadStatus.Status.SUCCESS || status == DocumentUploadStatus.Status.VALIDATING) {
                i2++;
                if (i2 < 0) {
                    kotlin.collections.a0.o();
                    throw null;
                }
            }
        }
        return i2;
    }

    public final void W3(List list, List list2) {
        DocumentMetaInfo documentMetaInfo;
        List list3 = list2;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(((BatchValidateDocument) it.next()).g());
        }
        if (!Intrinsics.e(this.n, "store-menu-print-customize-instamart")) {
            arrayList = CollectionsKt.j0(arrayList, in.swiggy.android.print.q.c(this.f33719f));
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        List list4 = list;
        boolean z = false;
        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                if (((DocumentUploadStatus) it2.next()).b == DocumentUploadStatus.Status.ERROR) {
                    z = true;
                    break;
                }
            }
        }
        String docId = null;
        ArrayList arrayList3 = z ? new ArrayList(list) : null;
        String strD = this.f33721h.d();
        ValidateDocumentResponse validateDocumentResponse = (ValidateDocumentResponse) CollectionsKt.firstOrNull(arrayList2);
        if (validateDocumentResponse != null && (documentMetaInfo = validateDocumentResponse.getDocumentMetaInfo()) != null) {
            docId = documentMetaInfo.getDocId();
        }
        this.t.a(new h(strD, docId, arrayList2, arrayList3));
    }

    public final Map X3(String str, String str2) {
        return p0.g(new Pair("errorType", str), new Pair(EntityTileTextContainer.TITLE, str2), new Pair("doc_type", in.swiggy.android.print.q.d(this.G)));
    }

    public final void Z3() {
        if (this.E) {
            return;
        }
        List listE0 = CollectionsKt.E0(this.v.values());
        List list = listE0;
        boolean z = list instanceof Collection;
        if (!z || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                DocumentUploadStatus.Status status = ((DocumentUploadStatus) it.next()).b;
                if (status != DocumentUploadStatus.Status.SUCCESS && status != DocumentUploadStatus.Status.ERROR) {
                    return;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((DocumentUploadStatus) obj).b == DocumentUploadStatus.Status.SUCCESS) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            BatchValidateDocument batchValidateDocument = ((DocumentUploadStatus) it2.next()).f62252e;
            if (batchValidateDocument != null) {
                arrayList2.add(batchValidateDocument);
            }
        }
        this.E = true;
        boolean zIsEmpty = arrayList2.isEmpty();
        q0 q0Var = this.r;
        if (zIsEmpty) {
            i4(listE0);
            l lVar = new l(listE0);
            q0Var.getClass();
            q0Var.l(null, lVar);
            return;
        }
        if (!z || !list.isEmpty()) {
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                if (((DocumentUploadStatus) it3.next()).b != DocumentUploadStatus.Status.SUCCESS) {
                    W3(listE0, arrayList2);
                    return;
                }
            }
        }
        g4(EventType.IMPRESSION, "impression-upload-success", p0.g(new Pair("total_no_of_docs", String.valueOf(this.C)), new Pair("upload_result", in.swiggy.android.print.q.a(listE0))));
        this.F = new Pair(listE0, arrayList2);
        t tVar = new t(this.C);
        q0Var.getClass();
        q0Var.l(null, tVar);
    }

    public final in.swiggy.android.feature.a a4() {
        return (in.swiggy.android.feature.a) this.H.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object b4(in.swiggy.android.tejas.g gVar, Map map, ContinuationImpl continuationImpl) {
        InstamartPrintViewModel$handleValidationFailure$1 instamartPrintViewModel$handleValidationFailure$1;
        Iterator it;
        int i2;
        String str;
        if (continuationImpl instanceof InstamartPrintViewModel$handleValidationFailure$1) {
            instamartPrintViewModel$handleValidationFailure$1 = (InstamartPrintViewModel$handleValidationFailure$1) continuationImpl;
            int i3 = instamartPrintViewModel$handleValidationFailure$1.f33615f;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                instamartPrintViewModel$handleValidationFailure$1.f33615f = i3 - Integer.MIN_VALUE;
            } else {
                instamartPrintViewModel$handleValidationFailure$1 = new InstamartPrintViewModel$handleValidationFailure$1(this, continuationImpl);
            }
        } else {
            instamartPrintViewModel$handleValidationFailure$1 = new InstamartPrintViewModel$handleValidationFailure$1(this, continuationImpl);
        }
        Object obj = instamartPrintViewModel$handleValidationFailure$1.f33613d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = instamartPrintViewModel$handleValidationFailure$1.f33615f;
        if (i4 == 0) {
            kotlin.l.b(obj);
            String strY3 = Y3(gVar.a());
            if (strY3 == null) {
                strY3 = "Validation failed, please try again";
            }
            this.q.L3();
            in.swiggy.android.tejas.commons.error.s sVarA = gVar.a();
            in.swiggy.android.tejas.commons.error.n nVar = sVarA instanceof in.swiggy.android.tejas.commons.error.n ? (in.swiggy.android.tejas.commons.error.n) sVarA : null;
            if (nVar != null) {
                c4("print_validation_timeout", p0.g(new Pair("polling_duration_ms", a4().getPollingDurationMs()), new Pair("error_message", strY3), new Pair("error_type", String.valueOf(nVar.b()))));
                this.E = true;
                String strC = nVar.c();
                if (strC == null) {
                    strC = "Something went wrong";
                }
                String strA = nVar.a();
                if (strA != null) {
                    strY3 = strA;
                }
                String strB = nVar.b();
                if (strB == null) {
                    strB = "compliance";
                }
                u uVar = new u(strC, strY3, strB);
                q0 q0Var = this.r;
                q0Var.getClass();
                q0Var.l(null, uVar);
                return Unit.f87273a;
            }
            it = map.values().iterator();
            i2 = 0;
            str = strY3;
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i5 = instamartPrintViewModel$handleValidationFailure$1.f33612c;
            Iterator it2 = instamartPrintViewModel$handleValidationFailure$1.b;
            String str2 = instamartPrintViewModel$handleValidationFailure$1.f33611a;
            kotlin.l.b(obj);
            i2 = i5;
            it = it2;
            str = str2;
        }
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            DocumentUploadStatus.Status status = DocumentUploadStatus.Status.ERROR;
            instamartPrintViewModel$handleValidationFailure$1.f33611a = str;
            instamartPrintViewModel$handleValidationFailure$1.b = it;
            instamartPrintViewModel$handleValidationFailure$1.f33612c = i2;
            instamartPrintViewModel$handleValidationFailure$1.f33615f = 1;
            if (k4(this, iIntValue, status, str, "compliance", null, instamartPrintViewModel$handleValidationFailure$1, 16) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        c4("print_validation_timeout", p0.g(new Pair("polling_duration_ms", a4().getPollingDurationMs()), new Pair("error_message", str)));
        Z3();
        return Unit.f87273a;
    }

    public final void c4(String str, Map map) {
        this.f33722i.h(str, p0.k(map, o0.b(new Pair("total_documents", Integer.valueOf(this.C)))));
    }

    public final void d4() {
        int i2;
        List listE0 = CollectionsKt.E0(this.v.values());
        EventType eventType = EventType.CLICK;
        Pair pair = new Pair("action", "cancel_doc");
        List list = listE0;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            i2 = 0;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) CollectionsKt.d0(StringsKt__StringsKt.split$default(((DocumentUploadStatus) it.next()).f62249a.getContentType(), new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null));
            if (str != null) {
                arrayList.add(str);
            }
        }
        Pair pair2 = new Pair("doc_type", in.swiggy.android.print.q.d(arrayList));
        Pair pair3 = new Pair("total_no_of_docs", String.valueOf(this.C));
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((DocumentUploadStatus) it2.next()).b == DocumentUploadStatus.Status.UPLOADED && (i2 = i2 + 1) < 0) {
                    kotlin.collections.a0.o();
                    throw null;
                }
            }
        }
        g4(eventType, "click-cta", p0.g(pair, pair2, pair3, new Pair("no_of_docs_processed", String.valueOf(i2))));
        U3();
        q0 q0Var = this.r;
        q0Var.getClass();
        q0Var.l(null, m.f33705a);
    }

    public final void e4(List list) {
        int i2;
        int i3;
        Object obj;
        list.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String str = (String) CollectionsKt.d0(StringsKt__StringsKt.split$default(((FileInfo) ((Pair) it.next()).f87263a).getContentType(), new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null));
            if (str != null) {
                arrayList.add(str);
            }
        }
        this.G = arrayList;
        Integer intOrNull = StringsKt.toIntOrNull(a4().getFileLimit());
        int iIntValue = intOrNull != null ? intOrNull.intValue() : 30;
        Integer intOrNull2 = StringsKt.toIntOrNull(a4().getIndividualFileSizeMB());
        int iIntValue2 = intOrNull2 != null ? intOrNull2.intValue() : 25;
        Integer intOrNull3 = StringsKt.toIntOrNull(a4().getFileSizeLimitMB());
        int iIntValue3 = intOrNull3 != null ? intOrNull3.intValue() : 100;
        long j2 = ((long) iIntValue2) * Constants.Network.MAX_PAYLOAD_SIZE;
        long j3 = ((long) iIntValue3) * Constants.Network.MAX_PAYLOAD_SIZE;
        int size = list.size();
        q0 q0Var = this.r;
        Object obj2 = null;
        if (size > iIntValue) {
            q qVar = new q(iIntValue);
            q0Var.getClass();
            q0Var.l(null, qVar);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list2.iterator();
        long j4 = 0;
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            FileInfo fileInfo = (FileInfo) pair.f87263a;
            long jLongValue = ((Number) pair.b).longValue();
            if (jLongValue > j2) {
                i3 = iIntValue2;
                arrayList2.add(new DocumentUploadStatus(fileInfo, DocumentUploadStatus.Status.ERROR, this.f33724k.d(in.swiggy.android.print.v.file_size_exceeds_limit, fileInfo.getFileName(), Integer.valueOf(i3)), 16));
                obj = null;
            } else {
                i3 = iIntValue2;
                j4 += jLongValue;
                obj = null;
                arrayList2.add(new DocumentUploadStatus(fileInfo, DocumentUploadStatus.Status.UPLOADING, null, 28));
            }
            obj2 = obj;
            it2 = it2;
            iIntValue2 = i3;
        }
        Object obj3 = obj2;
        if (j4 > j3) {
            r rVar = new r(iIntValue3);
            q0Var.getClass();
            q0Var.l(obj3, rVar);
            return;
        }
        LinkedHashMap linkedHashMap = this.v;
        linkedHashMap.clear();
        LinkedHashMap linkedHashMap2 = this.w;
        linkedHashMap2.clear();
        this.E = false;
        this.D = false;
        if (arrayList2.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it3 = arrayList2.iterator();
            int i4 = 0;
            while (it3.hasNext()) {
                if (((DocumentUploadStatus) it3.next()).b == DocumentUploadStatus.Status.UPLOADING && (i4 = i4 + 1) < 0) {
                    kotlin.collections.a0.o();
                    throw null;
                }
            }
            i2 = i4;
        }
        this.B = i2;
        this.C = arrayList2.size();
        int i5 = 0;
        for (Object obj4 : arrayList2) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            linkedHashMap2.put(Integer.valueOf(i5), 0);
            linkedHashMap.put(Integer.valueOf(i5), (DocumentUploadStatus) obj4);
            i5 = i6;
        }
        if (this.B != 0 || arrayList2.isEmpty()) {
            u1 u1Var = this.y;
            if (u1Var != null) {
                in.swiggy.android.commons.utils.p.c(u1Var);
            }
            this.y = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new InstamartPrintViewModel$fetchPreSigned$1(this, null), 3);
            return;
        }
        this.E = true;
        i4(arrayList2);
        l lVar = new l(arrayList2);
        q0Var.getClass();
        q0Var.l(null, lVar);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0067  */
    /* JADX WARN: Code duplicated, block: B:22:0x007a A[LOOP:0: B:18:0x0061->B:22:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x00be  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:41:0x0103  */
    /* JADX WARN: Code duplicated, block: B:45:0x011c  */
    /* JADX WARN: Code duplicated, block: B:48:0x013a A[EDGE_INSN: B:48:0x013a->B:32:0x00e7 BREAK  A[LOOP:0: B:18:0x0061->B:22:0x007a]] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x013a -> B:32:0x00e7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:35:0x00ee
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object f4(in.swiggy.android.tejas.print.data.e r23, java.util.Map r24, kotlin.coroutines.jvm.internal.ContinuationImpl r25) {
        /*
            Method dump skipped, instruction units count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.compose.instamart.print.viewmodel.y.f4(in.swiggy.android.tejas.print.data.e, java.util.Map, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void g4(EventType eventType, String str, Map map) {
        String str2 = this.n;
        HashMap mapE = p0.e(new Pair("bl", "IM"), new Pair("storeID", this.f33721h.d()));
        mapE.putAll(map);
        in.swiggy.android.analytics.interfaces.a aVar = this.f33720g;
        in.swiggy.android.analytics.gtm.c cVarV = aVar.v(9999, str2, str, "-", mapE);
        int i2 = x.b[eventType.ordinal()];
        if (i2 == 1) {
            aVar.a(cVarV);
        } else if (i2 == 2) {
            aVar.d(cVarV);
        } else {
            androidx.work.impl.model.p.j();
        }
    }

    public final void h4(String str) {
        g4(EventType.IMPRESSION, "impression-upload-progress", p0.g(new Pair("stage", str), new Pair("total_no_of_docs", String.valueOf(this.C)), new Pair("entry_point", this.f33726m ? "share_option" : "default")));
    }

    public final void i4(List list) {
        int i2;
        EventType eventType = EventType.IMPRESSION;
        Pair pair = new Pair("total_no_of_docs", String.valueOf(list.size()));
        List list2 = list;
        boolean z = list2 instanceof Collection;
        int i3 = 0;
        if (z && list2.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it = list2.iterator();
            i2 = 0;
            while (it.hasNext()) {
                if (((DocumentUploadStatus) it.next()).b == DocumentUploadStatus.Status.SUCCESS && (i2 = i2 + 1) < 0) {
                    kotlin.collections.a0.o();
                    throw null;
                }
            }
        }
        Pair pair2 = new Pair("successful_docs_uploaded", String.valueOf(i2));
        if (!z || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (((DocumentUploadStatus) it2.next()).b == DocumentUploadStatus.Status.ERROR && (i3 = i3 + 1) < 0) {
                    kotlin.collections.a0.o();
                    throw null;
                }
            }
        }
        g4(eventType, "impression-upload-summary", p0.g(pair, pair2, new Pair("failed_docs_upload", String.valueOf(i3)), new Pair("upload_result", in.swiggy.android.print.q.a(list))));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        this.f33721h.f54095e = this.f33725l;
        this.q.b.observeForever(this.J);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object j4(int i2, DocumentUploadStatus.Status status, String str, String str2, BatchValidateDocument batchValidateDocument, ContinuationImpl continuationImpl) {
        InstamartPrintViewModel$updateDocumentStatus$1 instamartPrintViewModel$updateDocumentStatus$1;
        String str3;
        int i3;
        DocumentUploadStatus.Status status2;
        String str4;
        BatchValidateDocument batchValidateDocument2;
        kotlinx.coroutines.sync.c cVar;
        LinkedHashMap linkedHashMap = this.v;
        if (continuationImpl instanceof InstamartPrintViewModel$updateDocumentStatus$1) {
            instamartPrintViewModel$updateDocumentStatus$1 = (InstamartPrintViewModel$updateDocumentStatus$1) continuationImpl;
            int i4 = instamartPrintViewModel$updateDocumentStatus$1.f33639i;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                instamartPrintViewModel$updateDocumentStatus$1.f33639i = i4 - Integer.MIN_VALUE;
            } else {
                instamartPrintViewModel$updateDocumentStatus$1 = new InstamartPrintViewModel$updateDocumentStatus$1(this, continuationImpl);
            }
        } else {
            instamartPrintViewModel$updateDocumentStatus$1 = new InstamartPrintViewModel$updateDocumentStatus$1(this, continuationImpl);
        }
        Object obj = instamartPrintViewModel$updateDocumentStatus$1.f33637g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = instamartPrintViewModel$updateDocumentStatus$1.f33639i;
        if (i5 == 0) {
            kotlin.l.b(obj);
            instamartPrintViewModel$updateDocumentStatus$1.b = status;
            instamartPrintViewModel$updateDocumentStatus$1.f33633c = str;
            str3 = str2;
            instamartPrintViewModel$updateDocumentStatus$1.f33634d = str3;
            instamartPrintViewModel$updateDocumentStatus$1.f33635e = batchValidateDocument;
            kotlinx.coroutines.sync.c cVar2 = this.x;
            instamartPrintViewModel$updateDocumentStatus$1.f33636f = cVar2;
            i3 = i2;
            instamartPrintViewModel$updateDocumentStatus$1.f33632a = i3;
            instamartPrintViewModel$updateDocumentStatus$1.f33639i = 1;
            if (cVar2.a(instamartPrintViewModel$updateDocumentStatus$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            status2 = status;
            str4 = str;
            batchValidateDocument2 = batchValidateDocument;
            cVar = cVar2;
        } else {
            if (i5 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i6 = instamartPrintViewModel$updateDocumentStatus$1.f33632a;
            cVar = instamartPrintViewModel$updateDocumentStatus$1.f33636f;
            BatchValidateDocument batchValidateDocument3 = instamartPrintViewModel$updateDocumentStatus$1.f33635e;
            str3 = instamartPrintViewModel$updateDocumentStatus$1.f33634d;
            String str5 = instamartPrintViewModel$updateDocumentStatus$1.f33633c;
            DocumentUploadStatus.Status status3 = instamartPrintViewModel$updateDocumentStatus$1.b;
            kotlin.l.b(obj);
            status2 = status3;
            i3 = i6;
            batchValidateDocument2 = batchValidateDocument3;
            str4 = str5;
        }
        String str6 = str3;
        try {
            DocumentUploadStatus documentUploadStatus = (DocumentUploadStatus) linkedHashMap.get(new Integer(i3));
            if (documentUploadStatus == null) {
                Unit unit = Unit.f87273a;
                cVar.e(null);
                return unit;
            }
            linkedHashMap.put(new Integer(i3), DocumentUploadStatus.a(documentUploadStatus, null, status2, str4, str6, batchValidateDocument2, 1));
            cVar.e(null);
            q0 q0Var = this.r;
            v vVar = (v) q0Var.getValue();
            if (vVar instanceof p) {
                p pVar = (p) vVar;
                int iV3 = V3();
                q0Var.l(null, new p(pVar.f33707a, pVar.f33708c, iV3, pVar.b));
            }
            return Unit.f87273a;
        } catch (Throwable th) {
            cVar.e(null);
            throw th;
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.q.b.removeObserver(this.J);
        U3();
        super.onCleared();
    }
}
