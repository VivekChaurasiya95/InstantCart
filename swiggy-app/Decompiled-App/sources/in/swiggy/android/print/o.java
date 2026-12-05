package in.swiggy.android.print;

import android.os.Bundle;
import android.os.Looper;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import in.swiggy.android.imCart.y;
import in.swiggy.android.tejas.print.data.BatchValidateDocument;
import in.swiggy.android.tejas.print.data.FileInfo;
import in.swiggy.android.tejas.print.data.a0;
import in.swiggy.android.tejas.print.data.g0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.b0;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends in.swiggy.android.mvvm.aarch.a {
    public u1 A;
    public final LinkedHashMap B;
    public int C;
    public int D;
    public final LinkedHashMap E;
    public final kotlinx.coroutines.sync.c F;
    public boolean G;
    public boolean H;
    public final in.swiggy.android.feature.a I;
    public boolean J;
    public final z K;
    public ArrayList L;
    public final MutableLiveData M;
    public final int N;
    public final int O;
    public final Lazy P;
    public String Q;
    public final ObservableField R;
    public final i S;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.print.a f62336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f62337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f62338f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f62339g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y f62340h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.feature.print.b f62341i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final x f62342j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData f62343k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f62344l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MutableLiveData f62345m;
    public final MutableLiveData n;
    public final MutableLiveData o;
    public final MutableLiveData p;
    public final MutableLiveData q;
    public final MutableLiveData r;
    public final MutableLiveData s;
    public final MutableLiveData t;
    public final MutableLiveData u;
    public final MutableLiveData v;
    public final ObservableField w;
    public final ObservableField x;
    public final ObservableField y;
    public final ObservableField z;

    public o(in.swiggy.android.tejas.print.a aVar, in.swiggy.android.repositories.interfaces.a aVar2, in.swiggy.android.mvvm.services.k kVar, IFeatureFlags iFeatureFlags, y yVar, in.swiggy.android.commons.utils.a aVar3) {
        aVar.getClass();
        aVar2.getClass();
        kVar.getClass();
        iFeatureFlags.getClass();
        yVar.getClass();
        aVar3.getClass();
        this.f62336d = aVar;
        this.f62337e = aVar2;
        this.f62338f = kVar;
        this.f62339g = iFeatureFlags;
        this.f62340h = yVar;
        x xVar = new x();
        this.f62342j = xVar;
        this.f62343k = xVar.b;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f62344l = mutableLiveData;
        this.f62345m = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.n = mutableLiveData2;
        this.o = mutableLiveData2;
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this.p = mutableLiveData3;
        this.q = mutableLiveData3;
        this.r = new MutableLiveData();
        MutableLiveData mutableLiveData4 = new MutableLiveData();
        this.s = mutableLiveData4;
        this.t = mutableLiveData4;
        MutableLiveData mutableLiveData5 = new MutableLiveData();
        this.u = mutableLiveData5;
        this.v = mutableLiveData5;
        this.w = new ObservableField();
        this.x = new ObservableField();
        this.y = new ObservableField();
        this.z = new ObservableField();
        this.B = new LinkedHashMap();
        this.E = new LinkedHashMap();
        this.F = kotlinx.coroutines.sync.d.a();
        in.swiggy.android.feature.a aVarR = in.swiggy.android.accounts.utils.b.r(iFeatureFlags);
        this.I = aVarR;
        z zVarR0 = in.swiggy.android.commons.utils.f.b().R0();
        Integer intOrNull = StringsKt.toIntOrNull(aVarR.getParallelismCount());
        this.K = z.limitedParallelism$default(zVarR0, intOrNull != null ? intOrNull.intValue() : Integer.parseInt(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT), null, 2, null);
        this.M = new MutableLiveData();
        this.N = 1;
        this.O = -1;
        this.P = LazyKt.lazy(new i(this, 0));
        this.Q = "";
        this.R = new ObservableField();
        this.S = new i(this, 1);
    }

    public static final void R3(o oVar) {
        LinkedHashMap linkedHashMap = oVar.E;
        u1 u1Var = oVar.A;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        oVar.f62344l.setValue(l.f62334a);
        oVar.f62342j.J3();
        oVar.H = false;
        linkedHashMap.clear();
        Iterator it = oVar.B.keySet().iterator();
        while (it.hasNext()) {
            linkedHashMap.put(Integer.valueOf(((Number) it.next()).intValue()), 0);
        }
        oVar.Y3();
        in.swiggy.android.feature.print.b.d(oVar.U3(), EventType.IMPRESSION, oVar.Q, "impression-upload-progress", p0.g(new Pair("stage", "uploading"), new Pair("total_no_of_docs", String.valueOf(oVar.D)), new Pair("entry_point", oVar.J ? "share_option" : "default")), 8);
        oVar.A = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(oVar), null, null, new FileUploadBottomSheetViewModel$startUpload$2(oVar, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:105:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:108:0x0220  */
    /* JADX WARN: Code duplicated, block: B:110:0x0230  */
    /* JADX WARN: Code duplicated, block: B:113:0x0247  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:58:0x011f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0127  */
    /* JADX WARN: Code duplicated, block: B:66:0x0143  */
    /* JADX WARN: Code duplicated, block: B:68:0x0147  */
    /* JADX WARN: Code duplicated, block: B:70:0x0152  */
    /* JADX WARN: Code duplicated, block: B:72:0x015a  */
    /* JADX WARN: Code duplicated, block: B:73:0x015d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0160  */
    /* JADX WARN: Code duplicated, block: B:76:0x0165  */
    /* JADX WARN: Code duplicated, block: B:77:0x0167  */
    /* JADX WARN: Code duplicated, block: B:79:0x016f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0191  */
    /* JADX WARN: Code duplicated, block: B:86:0x019d  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:92:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:96:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c6  */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0262, code lost:
    
        if (a4(r0, r1, r2, r3, "system error", null, r6, 16) == r9) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x013c, code lost:
    
        if (a4(r0, r1, r2, null, null, null, r6, 28) == r9) goto L117;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object S3(o oVar, int i2, ContinuationImpl continuationImpl) {
        FileUploadBottomSheetViewModel$uploadAsync$1 fileUploadBottomSheetViewModel$uploadAsync$1;
        FileInfo fileInfo;
        String docId;
        FileInfo fileInfo2;
        a0 a0Var;
        FileInfo fileInfo3;
        in.swiggy.android.tejas.f fVar;
        in.swiggy.android.tejas.g gVar;
        String string;
        String str;
        DocumentUploadStatus.Status status;
        FileInfo fileInfo4;
        in.swiggy.android.tejas.f fVar2;
        in.swiggy.android.tejas.commons.error.s sVarA;
        in.swiggy.android.tejas.commons.error.n nVar;
        in.swiggy.android.tejas.g gVar2;
        in.swiggy.android.tejas.commons.error.s sVarA2;
        in.swiggy.android.tejas.commons.error.n nVar2;
        String fileName;
        LinkedHashMap linkedHashMapI;
        Integer numC;
        in.swiggy.android.tejas.commons.error.s sVarA3;
        in.swiggy.android.tejas.commons.error.r rVar;
        final o oVar2 = oVar;
        final int i3 = i2;
        in.swiggy.android.repositories.interfaces.a aVar = oVar2.f62337e;
        in.swiggy.android.mvvm.services.k kVar = oVar2.f62338f;
        if (continuationImpl instanceof FileUploadBottomSheetViewModel$uploadAsync$1) {
            fileUploadBottomSheetViewModel$uploadAsync$1 = (FileUploadBottomSheetViewModel$uploadAsync$1) continuationImpl;
            int i4 = fileUploadBottomSheetViewModel$uploadAsync$1.f62282g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                fileUploadBottomSheetViewModel$uploadAsync$1.f62282g = i4 - Integer.MIN_VALUE;
            } else {
                fileUploadBottomSheetViewModel$uploadAsync$1 = new FileUploadBottomSheetViewModel$uploadAsync$1(oVar2, continuationImpl);
            }
        } else {
            fileUploadBottomSheetViewModel$uploadAsync$1 = new FileUploadBottomSheetViewModel$uploadAsync$1(oVar2, continuationImpl);
        }
        FileUploadBottomSheetViewModel$uploadAsync$1 fileUploadBottomSheetViewModel$uploadAsync$2 = fileUploadBottomSheetViewModel$uploadAsync$1;
        Object objA = fileUploadBottomSheetViewModel$uploadAsync$2.f62280e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = fileUploadBottomSheetViewModel$uploadAsync$2.f62282g;
        String strA = null;
        if (i5 == 0) {
            kotlin.l.b(objA);
            DocumentUploadStatus documentUploadStatus = (DocumentUploadStatus) oVar2.B.get(new Integer(i3));
            if (documentUploadStatus == null || (fileInfo = documentUploadStatus.f62249a) == null) {
                return Unit.f87273a;
            }
            String preSignedUrl = fileInfo.getPreSignedUrl();
            if (preSignedUrl == null || preSignedUrl.length() == 0 || (docId = fileInfo.getDocId()) == null || docId.length() == 0) {
                DocumentUploadStatus.Status status2 = DocumentUploadStatus.Status.ERROR;
                String string2 = kVar.getString(v.upload_failed_try_again);
                fileUploadBottomSheetViewModel$uploadAsync$2.b = null;
                fileUploadBottomSheetViewModel$uploadAsync$2.f62277a = i3;
                fileUploadBottomSheetViewModel$uploadAsync$2.f62282g = 1;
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
                String str2 = strT;
                String string3 = fileInfo.getUri().toString();
                string3.getClass();
                String fileName2 = fileInfo.getFileName();
                String contentType = fileInfo.getContentType();
                String preSignedUrl2 = fileInfo.getPreSignedUrl();
                if (preSignedUrl2 == null) {
                    preSignedUrl2 = "";
                }
                String str3 = preSignedUrl2;
                Function1 function1 = new Function1() { // from class: in.swiggy.android.print.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int iIntValue = ((Integer) obj).intValue();
                        o oVar3 = this.f62330a;
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(oVar3), null, null, new FileUploadBottomSheetViewModel$uploadAsync$uploadRequest$1$1(oVar3, i3, (int) (((double) ((70 / oVar3.C) * iIntValue)) / 100.0d), null), 3);
                        return Unit.f87273a;
                    }
                };
                String strK = fVar3.K();
                strK.getClass();
                a0 a0Var2 = new a0(string3, fileName2, contentType, str3, null, function1, str2, strK, fileInfo.getHeaders());
                DocumentUploadStatus.Status status3 = DocumentUploadStatus.Status.UPLOADING;
                fileUploadBottomSheetViewModel$uploadAsync$2.b = fileInfo;
                fileUploadBottomSheetViewModel$uploadAsync$2.f62278c = a0Var2;
                fileUploadBottomSheetViewModel$uploadAsync$2.f62277a = i3;
                fileUploadBottomSheetViewModel$uploadAsync$2.f62282g = 2;
                if (a4(oVar2, i3, status3, null, null, null, fileUploadBottomSheetViewModel$uploadAsync$2, 28) != coroutineSingletons) {
                    fileInfo2 = fileInfo;
                    a0Var = a0Var2;
                    in.swiggy.android.tejas.print.a aVar2 = oVar2.f62336d;
                    ViewModelKt.getViewModelScope(oVar2);
                    fileUploadBottomSheetViewModel$uploadAsync$2.b = fileInfo2;
                    fileUploadBottomSheetViewModel$uploadAsync$2.f62278c = null;
                    fileUploadBottomSheetViewModel$uploadAsync$2.f62277a = i3;
                    fileUploadBottomSheetViewModel$uploadAsync$2.f62282g = 3;
                    objA = ((in.swiggy.android.instamart.print.b) aVar2).a(a0Var, fileUploadBottomSheetViewModel$uploadAsync$2);
                    if (objA != coroutineSingletons) {
                        fileInfo3 = fileInfo2;
                        fVar = (in.swiggy.android.tejas.f) objA;
                        if (fVar instanceof in.swiggy.android.tejas.h) {
                            DocumentUploadStatus.Status status4 = DocumentUploadStatus.Status.UPLOADED;
                            fileUploadBottomSheetViewModel$uploadAsync$2.b = null;
                            fileUploadBottomSheetViewModel$uploadAsync$2.f62278c = null;
                            fileUploadBottomSheetViewModel$uploadAsync$2.f62279d = null;
                            fileUploadBottomSheetViewModel$uploadAsync$2.f62277a = i3;
                            fileUploadBottomSheetViewModel$uploadAsync$2.f62282g = 4;
                        } else {
                            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            gVar = (in.swiggy.android.tejas.g) fVar;
                            if (gVar.a() instanceof in.swiggy.android.tejas.commons.error.n) {
                                sVarA = gVar.a();
                                if (sVarA instanceof in.swiggy.android.tejas.commons.error.n) {
                                    nVar = (in.swiggy.android.tejas.commons.error.n) sVarA;
                                } else {
                                    nVar = null;
                                }
                                if (nVar != null) {
                                    string = nVar.a();
                                } else {
                                    string = null;
                                }
                            } else {
                                string = kVar.getString(v.upload_failed_try_again);
                            }
                            if (string == null) {
                                string = kVar.getString(v.upload_failed_try_again);
                            }
                            str = string;
                            status = DocumentUploadStatus.Status.ERROR;
                            fileUploadBottomSheetViewModel$uploadAsync$2.b = fileInfo3;
                            fileUploadBottomSheetViewModel$uploadAsync$2.f62278c = null;
                            fileUploadBottomSheetViewModel$uploadAsync$2.f62279d = gVar;
                            fileUploadBottomSheetViewModel$uploadAsync$2.f62277a = i3;
                            fileUploadBottomSheetViewModel$uploadAsync$2.f62282g = 5;
                            oVar2 = oVar;
                            if (a4(oVar2, i3, status, str, "system error", null, fileUploadBottomSheetViewModel$uploadAsync$2, 16) != coroutineSingletons) {
                                fileInfo4 = fileInfo3;
                                fVar2 = fVar;
                                gVar2 = (in.swiggy.android.tejas.g) fVar2;
                                if (gVar2.a() instanceof in.swiggy.android.tejas.commons.error.r) {
                                    sVarA3 = gVar2.a();
                                    if (sVarA3 instanceof in.swiggy.android.tejas.commons.error.r) {
                                        rVar = (in.swiggy.android.tejas.commons.error.r) sVarA3;
                                    } else {
                                        rVar = null;
                                    }
                                    if (rVar != null) {
                                        strA = rVar.b();
                                    }
                                } else if (gVar2.a() instanceof in.swiggy.android.tejas.commons.error.n) {
                                    sVarA2 = gVar2.a();
                                    if (sVarA2 instanceof in.swiggy.android.tejas.commons.error.n) {
                                        nVar2 = (in.swiggy.android.tejas.commons.error.n) sVarA2;
                                    } else {
                                        nVar2 = null;
                                    }
                                    if (nVar2 != null) {
                                        strA = nVar2.a();
                                    }
                                }
                                Pair pair = new Pair("screen_name", oVar2.Q);
                                Pair pair2 = new Pair("file_index", new Integer(i3));
                                fileName = fileInfo4.getFileName();
                                if (fileName == null) {
                                    fileName = "unknown";
                                }
                                Pair pair3 = new Pair("file_name", fileName);
                                in.swiggy.android.tejas.commons.error.s sVarA4 = gVar2.a();
                                linkedHashMapI = p0.i(pair, pair2, pair3, new Pair("error_type", sVarA4 != null ? sVarA4.getClass().getSimpleName() : "unknown"), new Pair("total_documents", new Integer(oVar2.D)));
                                numC = gVar2.c();
                                if (numC != null) {
                                    linkedHashMapI.put("http_status_code", new Integer(numC.intValue()));
                                }
                                if (strA != null) {
                                    linkedHashMapI.put("error_message", b0.I(200, strA));
                                }
                                oVar2.U3().b("print_upload_failure", linkedHashMapI);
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
            i3 = fileUploadBottomSheetViewModel$uploadAsync$2.f62277a;
            a0Var = fileUploadBottomSheetViewModel$uploadAsync$2.f62278c;
            fileInfo2 = fileUploadBottomSheetViewModel$uploadAsync$2.b;
            kotlin.l.b(objA);
            in.swiggy.android.tejas.print.a aVar3 = oVar2.f62336d;
            ViewModelKt.getViewModelScope(oVar2);
            fileUploadBottomSheetViewModel$uploadAsync$2.b = fileInfo2;
            fileUploadBottomSheetViewModel$uploadAsync$2.f62278c = null;
            fileUploadBottomSheetViewModel$uploadAsync$2.f62277a = i3;
            fileUploadBottomSheetViewModel$uploadAsync$2.f62282g = 3;
            objA = ((in.swiggy.android.instamart.print.b) aVar3).a(a0Var, fileUploadBottomSheetViewModel$uploadAsync$2);
            if (objA != coroutineSingletons) {
                fileInfo3 = fileInfo2;
                fVar = (in.swiggy.android.tejas.f) objA;
                if (fVar instanceof in.swiggy.android.tejas.h) {
                    DocumentUploadStatus.Status status5 = DocumentUploadStatus.Status.UPLOADED;
                    fileUploadBottomSheetViewModel$uploadAsync$2.b = null;
                    fileUploadBottomSheetViewModel$uploadAsync$2.f62278c = null;
                    fileUploadBottomSheetViewModel$uploadAsync$2.f62279d = null;
                    fileUploadBottomSheetViewModel$uploadAsync$2.f62277a = i3;
                    fileUploadBottomSheetViewModel$uploadAsync$2.f62282g = 4;
                } else {
                    if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    gVar = (in.swiggy.android.tejas.g) fVar;
                    if (gVar.a() instanceof in.swiggy.android.tejas.commons.error.n) {
                        sVarA = gVar.a();
                        if (sVarA instanceof in.swiggy.android.tejas.commons.error.n) {
                            nVar = (in.swiggy.android.tejas.commons.error.n) sVarA;
                        } else {
                            nVar = null;
                        }
                        if (nVar != null) {
                            string = nVar.a();
                        } else {
                            string = null;
                        }
                    } else {
                        string = kVar.getString(v.upload_failed_try_again);
                    }
                    if (string == null) {
                        string = kVar.getString(v.upload_failed_try_again);
                    }
                    str = string;
                    status = DocumentUploadStatus.Status.ERROR;
                    fileUploadBottomSheetViewModel$uploadAsync$2.b = fileInfo3;
                    fileUploadBottomSheetViewModel$uploadAsync$2.f62278c = null;
                    fileUploadBottomSheetViewModel$uploadAsync$2.f62279d = gVar;
                    fileUploadBottomSheetViewModel$uploadAsync$2.f62277a = i3;
                    fileUploadBottomSheetViewModel$uploadAsync$2.f62282g = 5;
                    oVar2 = oVar;
                    if (a4(oVar2, i3, status, str, "system error", null, fileUploadBottomSheetViewModel$uploadAsync$2, 16) != coroutineSingletons) {
                        fileInfo4 = fileInfo3;
                        fVar2 = fVar;
                        gVar2 = (in.swiggy.android.tejas.g) fVar2;
                        if (gVar2.a() instanceof in.swiggy.android.tejas.commons.error.r) {
                            sVarA3 = gVar2.a();
                            if (sVarA3 instanceof in.swiggy.android.tejas.commons.error.r) {
                                rVar = (in.swiggy.android.tejas.commons.error.r) sVarA3;
                            } else {
                                rVar = null;
                            }
                            if (rVar != null) {
                                strA = rVar.b();
                            }
                        } else if (gVar2.a() instanceof in.swiggy.android.tejas.commons.error.n) {
                            sVarA2 = gVar2.a();
                            if (sVarA2 instanceof in.swiggy.android.tejas.commons.error.n) {
                                nVar2 = (in.swiggy.android.tejas.commons.error.n) sVarA2;
                            } else {
                                nVar2 = null;
                            }
                            if (nVar2 != null) {
                                strA = nVar2.a();
                            }
                        }
                        Pair pair4 = new Pair("screen_name", oVar2.Q);
                        Pair pair5 = new Pair("file_index", new Integer(i3));
                        fileName = fileInfo4.getFileName();
                        if (fileName == null) {
                            fileName = "unknown";
                        }
                        Pair pair6 = new Pair("file_name", fileName);
                        in.swiggy.android.tejas.commons.error.s sVarA5 = gVar2.a();
                        linkedHashMapI = p0.i(pair4, pair5, pair6, new Pair("error_type", sVarA5 != null ? sVarA5.getClass().getSimpleName() : "unknown"), new Pair("total_documents", new Integer(oVar2.D)));
                        numC = gVar2.c();
                        if (numC != null) {
                            linkedHashMapI.put("http_status_code", new Integer(numC.intValue()));
                        }
                        if (strA != null) {
                            linkedHashMapI.put("error_message", b0.I(200, strA));
                        }
                        oVar2.U3().b("print_upload_failure", linkedHashMapI);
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
            i3 = fileUploadBottomSheetViewModel$uploadAsync$2.f62277a;
            fVar2 = fileUploadBottomSheetViewModel$uploadAsync$2.f62279d;
            fileInfo4 = fileUploadBottomSheetViewModel$uploadAsync$2.b;
            kotlin.l.b(objA);
            gVar2 = (in.swiggy.android.tejas.g) fVar2;
            if (gVar2.a() instanceof in.swiggy.android.tejas.commons.error.r) {
                sVarA3 = gVar2.a();
                if (sVarA3 instanceof in.swiggy.android.tejas.commons.error.r) {
                    rVar = (in.swiggy.android.tejas.commons.error.r) sVarA3;
                } else {
                    rVar = null;
                }
                if (rVar != null) {
                    strA = rVar.b();
                }
            } else if (gVar2.a() instanceof in.swiggy.android.tejas.commons.error.n) {
                sVarA2 = gVar2.a();
                if (sVarA2 instanceof in.swiggy.android.tejas.commons.error.n) {
                    nVar2 = (in.swiggy.android.tejas.commons.error.n) sVarA2;
                } else {
                    nVar2 = null;
                }
                if (nVar2 != null) {
                    strA = nVar2.a();
                }
            }
            Pair pair7 = new Pair("screen_name", oVar2.Q);
            Pair pair8 = new Pair("file_index", new Integer(i3));
            fileName = fileInfo4.getFileName();
            if (fileName == null) {
                fileName = "unknown";
            }
            Pair pair9 = new Pair("file_name", fileName);
            in.swiggy.android.tejas.commons.error.s sVarA6 = gVar2.a();
            linkedHashMapI = p0.i(pair7, pair8, pair9, new Pair("error_type", sVarA6 != null ? sVarA6.getClass().getSimpleName() : "unknown"), new Pair("total_documents", new Integer(oVar2.D)));
            numC = gVar2.c();
            if (numC != null) {
                linkedHashMapI.put("http_status_code", new Integer(numC.intValue()));
            }
            if (strA != null) {
                linkedHashMapI.put("error_message", b0.I(200, strA));
            }
            oVar2.U3().b("print_upload_failure", linkedHashMapI);
            return Unit.f87273a;
        }
        i3 = fileUploadBottomSheetViewModel$uploadAsync$2.f62277a;
        FileInfo fileInfo5 = fileUploadBottomSheetViewModel$uploadAsync$2.b;
        kotlin.l.b(objA);
        fileInfo3 = fileInfo5;
        fVar = (in.swiggy.android.tejas.f) objA;
        if (fVar instanceof in.swiggy.android.tejas.h) {
            DocumentUploadStatus.Status status6 = DocumentUploadStatus.Status.UPLOADED;
            fileUploadBottomSheetViewModel$uploadAsync$2.b = null;
            fileUploadBottomSheetViewModel$uploadAsync$2.f62278c = null;
            fileUploadBottomSheetViewModel$uploadAsync$2.f62279d = null;
            fileUploadBottomSheetViewModel$uploadAsync$2.f62277a = i3;
            fileUploadBottomSheetViewModel$uploadAsync$2.f62282g = 4;
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            gVar = (in.swiggy.android.tejas.g) fVar;
            if (gVar.a() instanceof in.swiggy.android.tejas.commons.error.n) {
                sVarA = gVar.a();
                if (sVarA instanceof in.swiggy.android.tejas.commons.error.n) {
                    nVar = (in.swiggy.android.tejas.commons.error.n) sVarA;
                } else {
                    nVar = null;
                }
                if (nVar != null) {
                    string = nVar.a();
                } else {
                    string = null;
                }
            } else {
                string = kVar.getString(v.upload_failed_try_again);
            }
            if (string == null) {
                string = kVar.getString(v.upload_failed_try_again);
            }
            str = string;
            status = DocumentUploadStatus.Status.ERROR;
            fileUploadBottomSheetViewModel$uploadAsync$2.b = fileInfo3;
            fileUploadBottomSheetViewModel$uploadAsync$2.f62278c = null;
            fileUploadBottomSheetViewModel$uploadAsync$2.f62279d = gVar;
            fileUploadBottomSheetViewModel$uploadAsync$2.f62277a = i3;
            fileUploadBottomSheetViewModel$uploadAsync$2.f62282g = 5;
            oVar2 = oVar;
            if (a4(oVar2, i3, status, str, "system error", null, fileUploadBottomSheetViewModel$uploadAsync$2, 16) != coroutineSingletons) {
                fileInfo4 = fileInfo3;
                fVar2 = fVar;
                gVar2 = (in.swiggy.android.tejas.g) fVar2;
                if (gVar2.a() instanceof in.swiggy.android.tejas.commons.error.r) {
                    sVarA3 = gVar2.a();
                    if (sVarA3 instanceof in.swiggy.android.tejas.commons.error.r) {
                        rVar = (in.swiggy.android.tejas.commons.error.r) sVarA3;
                    } else {
                        rVar = null;
                    }
                    if (rVar != null) {
                        strA = rVar.b();
                    }
                } else if (gVar2.a() instanceof in.swiggy.android.tejas.commons.error.n) {
                    sVarA2 = gVar2.a();
                    if (sVarA2 instanceof in.swiggy.android.tejas.commons.error.n) {
                        nVar2 = (in.swiggy.android.tejas.commons.error.n) sVarA2;
                    } else {
                        nVar2 = null;
                    }
                    if (nVar2 != null) {
                        strA = nVar2.a();
                    }
                }
                Pair pair10 = new Pair("screen_name", oVar2.Q);
                Pair pair11 = new Pair("file_index", new Integer(i3));
                fileName = fileInfo4.getFileName();
                if (fileName == null) {
                    fileName = "unknown";
                }
                Pair pair12 = new Pair("file_name", fileName);
                in.swiggy.android.tejas.commons.error.s sVarA7 = gVar2.a();
                linkedHashMapI = p0.i(pair10, pair11, pair12, new Pair("error_type", sVarA7 != null ? sVarA7.getClass().getSimpleName() : "unknown"), new Pair("total_documents", new Integer(oVar2.D)));
                numC = gVar2.c();
                if (numC != null) {
                    linkedHashMapI.put("http_status_code", new Integer(numC.intValue()));
                }
                if (strA != null) {
                    linkedHashMapI.put("error_message", b0.I(200, strA));
                }
                oVar2.U3().b("print_upload_failure", linkedHashMapI);
                return Unit.f87273a;
            }
        }
        return coroutineSingletons;
    }

    public static /* synthetic */ Object a4(o oVar, int i2, DocumentUploadStatus.Status status, String str, String str2, BatchValidateDocument batchValidateDocument, ContinuationImpl continuationImpl, int i3) {
        if ((i3 & 4) != 0) {
            str = null;
        }
        if ((i3 & 8) != 0) {
            str2 = null;
        }
        if ((i3 & 16) != 0) {
            batchValidateDocument = null;
        }
        return oVar.Z3(i2, status, str, str2, batchValidateDocument, continuationImpl);
    }

    public final void T3() {
        u1 u1Var = this.A;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        ArrayList arrayList = this.L;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                in.swiggy.android.commons.utils.p.c((i0) it.next());
                arrayList2.add(Unit.f87273a);
            }
        }
    }

    public final in.swiggy.android.feature.print.b U3() {
        in.swiggy.android.feature.print.b bVar = this.f62341i;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("fileUploadActionsImpl");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x0088 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0086 -> B:25:0x0089). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object V3(java.util.Map r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof in.swiggy.android.print.FileUploadBottomSheetViewModel$handleValidationFailure$1
            if (r0 == 0) goto L13
            r0 = r14
            in.swiggy.android.print.FileUploadBottomSheetViewModel$handleValidationFailure$1 r0 = (in.swiggy.android.print.FileUploadBottomSheetViewModel$handleValidationFailure$1) r0
            int r1 = r0.f62259f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f62259f = r1
            goto L18
        L13:
            in.swiggy.android.print.FileUploadBottomSheetViewModel$handleValidationFailure$1 r0 = new in.swiggy.android.print.FileUploadBottomSheetViewModel$handleValidationFailure$1
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.f62257d
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f62259f
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L30
            int r13 = r0.f62256c
            java.util.Iterator r2 = r0.b
            java.lang.String r4 = r0.f62255a
            kotlin.l.b(r14)
            r10 = r0
            r7 = r4
            r4 = r12
            goto L89
        L30:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r12)
            r12 = 0
            return r12
        L37:
            kotlin.l.b(r14)
            androidx.lifecycle.MutableLiveData r14 = r12.n
            java.lang.Object r14 = r14.getValue()
            in.swiggy.android.tejas.commons.error.n r14 = (in.swiggy.android.tejas.commons.error.n) r14
            if (r14 == 0) goto L4a
            java.lang.String r14 = r14.a()
            if (r14 != 0) goto L52
        L4a:
            in.swiggy.android.mvvm.services.k r14 = r12.f62338f
            int r2 = in.swiggy.android.print.v.validation_failed_try_again
            java.lang.String r14 = r14.getString(r2)
        L52:
            java.util.Collection r13 = r13.values()
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r13 = r13.iterator()
            r2 = 0
            r7 = r2
            r2 = r13
            r13 = r7
            r7 = r14
            r10 = r0
        L62:
            boolean r14 = r2.hasNext()
            if (r14 == 0) goto L8b
            java.lang.Object r14 = r2.next()
            java.lang.Number r14 = (java.lang.Number) r14
            int r5 = r14.intValue()
            in.swiggy.android.print.DocumentUploadStatus$Status r6 = in.swiggy.android.print.DocumentUploadStatus.Status.ERROR
            r10.f62255a = r7
            r10.b = r2
            r10.f62256c = r13
            r10.f62259f = r3
            java.lang.String r8 = "compliance"
            r9 = 0
            r11 = 16
            r4 = r12
            java.lang.Object r12 = a4(r4, r5, r6, r7, r8, r9, r10, r11)
            if (r12 != r1) goto L89
            return r1
        L89:
            r12 = r4
            goto L62
        L8b:
            kotlin.Unit r12 = kotlin.Unit.f87273a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.print.o.V3(java.util.Map, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    /* JADX WARN: Code duplicated, block: B:19:0x0067  */
    /* JADX WARN: Code duplicated, block: B:21:0x0084  */
    /* JADX WARN: Code duplicated, block: B:23:0x0089  */
    /* JADX WARN: Code duplicated, block: B:25:0x008c  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:52:0x011d  */
    /* JADX WARN: Code duplicated, block: B:53:0x011f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00e9 -> B:49:0x00ed). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x0067
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object W3(in.swiggy.android.tejas.print.data.e r23, java.util.Map r24, kotlin.coroutines.jvm.internal.ContinuationImpl r25) {
        /*
            Method dump skipped, instruction units count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.print.o.W3(in.swiggy.android.tejas.print.data.e, java.util.Map, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void X3(String str) {
        str.getClass();
        in.swiggy.android.feature.print.b bVarU3 = U3();
        EventType eventType = EventType.CLICK;
        String str2 = this.Q;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        Pair pair = new Pair("action", lowerCase);
        LinkedHashMap linkedHashMap = this.B;
        Collection collectionValues = linkedHashMap.values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            String str3 = (String) CollectionsKt.d0(StringsKt__StringsKt.split$default(((DocumentUploadStatus) it.next()).f62249a.getContentType(), new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null));
            if (str3 != null) {
                arrayList.add(str3);
            }
        }
        Pair pair2 = new Pair("doc_type", q.d(arrayList));
        Pair pair3 = new Pair("total_no_of_docs", String.valueOf(this.D));
        Collection collectionValues2 = linkedHashMap.values();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionValues2) {
            if (((DocumentUploadStatus) obj).b == DocumentUploadStatus.Status.UPLOADED) {
                arrayList2.add(obj);
            }
        }
        in.swiggy.android.feature.print.b.d(bVarU3, eventType, str2, "click-cta", p0.g(pair, pair2, pair3, new Pair("no_of_docs_processed", String.valueOf(arrayList2.size()))), 8);
    }

    public final void Y3() {
        int i2 = u.document;
        int i3 = this.D;
        in.swiggy.android.mvvm.services.k kVar = this.f62338f;
        String strJ = kVar.j(i2, i3);
        boolean z = this.H;
        ObservableField observableField = this.y;
        if (z && !Intrinsics.e(this.v.getValue(), Boolean.TRUE)) {
            observableField.f(kVar.d(v.document_upload_total_format, Integer.valueOf(this.D), strJ));
            return;
        }
        Collection collectionValues = this.B.values();
        int i4 = 0;
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                DocumentUploadStatus.Status status = ((DocumentUploadStatus) it.next()).b;
                if (status == DocumentUploadStatus.Status.UPLOADED || status == DocumentUploadStatus.Status.ERROR || status == DocumentUploadStatus.Status.SUCCESS || status == DocumentUploadStatus.Status.VALIDATING) {
                    i4++;
                    if (i4 < 0) {
                        kotlin.collections.a0.o();
                        throw null;
                    }
                }
            }
        }
        observableField.f(kVar.d(v.document_upload_counter_format, Integer.valueOf(i4), Integer.valueOf(this.D)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object Z3(int i2, DocumentUploadStatus.Status status, String str, String str2, BatchValidateDocument batchValidateDocument, ContinuationImpl continuationImpl) {
        FileUploadBottomSheetViewModel$updateDocumentStatus$1 fileUploadBottomSheetViewModel$updateDocumentStatus$1;
        String str3;
        int i3;
        DocumentUploadStatus.Status status2;
        String str4;
        BatchValidateDocument batchValidateDocument2;
        kotlinx.coroutines.sync.c cVar;
        LinkedHashMap linkedHashMap = this.B;
        if (continuationImpl instanceof FileUploadBottomSheetViewModel$updateDocumentStatus$1) {
            fileUploadBottomSheetViewModel$updateDocumentStatus$1 = (FileUploadBottomSheetViewModel$updateDocumentStatus$1) continuationImpl;
            int i4 = fileUploadBottomSheetViewModel$updateDocumentStatus$1.f62276i;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                fileUploadBottomSheetViewModel$updateDocumentStatus$1.f62276i = i4 - Integer.MIN_VALUE;
            } else {
                fileUploadBottomSheetViewModel$updateDocumentStatus$1 = new FileUploadBottomSheetViewModel$updateDocumentStatus$1(this, continuationImpl);
            }
        } else {
            fileUploadBottomSheetViewModel$updateDocumentStatus$1 = new FileUploadBottomSheetViewModel$updateDocumentStatus$1(this, continuationImpl);
        }
        Object obj = fileUploadBottomSheetViewModel$updateDocumentStatus$1.f62274g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = fileUploadBottomSheetViewModel$updateDocumentStatus$1.f62276i;
        if (i5 == 0) {
            kotlin.l.b(obj);
            fileUploadBottomSheetViewModel$updateDocumentStatus$1.b = status;
            fileUploadBottomSheetViewModel$updateDocumentStatus$1.f62270c = str;
            str3 = str2;
            fileUploadBottomSheetViewModel$updateDocumentStatus$1.f62271d = str3;
            fileUploadBottomSheetViewModel$updateDocumentStatus$1.f62272e = batchValidateDocument;
            kotlinx.coroutines.sync.c cVar2 = this.F;
            fileUploadBottomSheetViewModel$updateDocumentStatus$1.f62273f = cVar2;
            i3 = i2;
            fileUploadBottomSheetViewModel$updateDocumentStatus$1.f62269a = i3;
            fileUploadBottomSheetViewModel$updateDocumentStatus$1.f62276i = 1;
            if (cVar2.a(fileUploadBottomSheetViewModel$updateDocumentStatus$1) == coroutineSingletons) {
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
            int i6 = fileUploadBottomSheetViewModel$updateDocumentStatus$1.f62269a;
            cVar = fileUploadBottomSheetViewModel$updateDocumentStatus$1.f62273f;
            BatchValidateDocument batchValidateDocument3 = fileUploadBottomSheetViewModel$updateDocumentStatus$1.f62272e;
            str3 = fileUploadBottomSheetViewModel$updateDocumentStatus$1.f62271d;
            String str5 = fileUploadBottomSheetViewModel$updateDocumentStatus$1.f62270c;
            DocumentUploadStatus.Status status3 = fileUploadBottomSheetViewModel$updateDocumentStatus$1.b;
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
                return Unit.f87273a;
            }
            linkedHashMap.put(new Integer(i3), DocumentUploadStatus.a(documentUploadStatus, null, status2, str4, str6, batchValidateDocument2, 1));
            this.r.postValue(CollectionsKt.E0(linkedHashMap.values()));
            if (!this.H && (status2 == DocumentUploadStatus.Status.UPLOADED || status2 == DocumentUploadStatus.Status.ERROR)) {
                Y3();
            }
            return Unit.f87273a;
        } finally {
            cVar.e(null);
        }
    }

    public final void b4() {
        boolean z = this.H;
        int i2 = this.D;
        in.swiggy.android.mvvm.services.k kVar = this.f62338f;
        ObservableField observableField = this.w;
        if (z) {
            observableField.f(kVar.j(u.validating_your_doc, i2));
        } else {
            observableField.f(kVar.j(u.uploading_document, i2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x011c  */
    /* JADX WARN: Code duplicated, block: B:50:0x014e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x014e -> B:51:0x0151). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c4(kotlin.coroutines.jvm.internal.ContinuationImpl r19) {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.print.o.c4(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d4(List list, ContinuationImpl continuationImpl) {
        FileUploadBottomSheetViewModel$validateDocumentSync$1 fileUploadBottomSheetViewModel$validateDocumentSync$1;
        if (continuationImpl instanceof FileUploadBottomSheetViewModel$validateDocumentSync$1) {
            fileUploadBottomSheetViewModel$validateDocumentSync$1 = (FileUploadBottomSheetViewModel$validateDocumentSync$1) continuationImpl;
            int i2 = fileUploadBottomSheetViewModel$validateDocumentSync$1.f62297c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fileUploadBottomSheetViewModel$validateDocumentSync$1.f62297c = i2 - Integer.MIN_VALUE;
            } else {
                fileUploadBottomSheetViewModel$validateDocumentSync$1 = new FileUploadBottomSheetViewModel$validateDocumentSync$1(this, continuationImpl);
            }
        } else {
            fileUploadBottomSheetViewModel$validateDocumentSync$1 = new FileUploadBottomSheetViewModel$validateDocumentSync$1(this, continuationImpl);
        }
        Object objK = fileUploadBottomSheetViewModel$validateDocumentSync$1.f62296a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = fileUploadBottomSheetViewModel$validateDocumentSync$1.f62297c;
        in.swiggy.android.feature.a aVar = this.I;
        x xVar = this.f62342j;
        if (i3 == 0) {
            kotlin.l.b(objK);
            in.swiggy.android.feature.print.b.d(U3(), EventType.IMPRESSION, this.Q, "impression-upload-progress", p0.g(new Pair("stage", "validating"), new Pair("total_no_of_docs", String.valueOf(this.D)), new Pair("entry_point", this.J ? "share_option" : "default")), 8);
            xVar.M3(90);
            ViewModelKt.getViewModelScope(this);
            g0 g0Var = new g0(list, aVar.getPollingDurationMs().toString());
            fileUploadBottomSheetViewModel$validateDocumentSync$1.f62297c = 1;
            objK = kotlinx.coroutines.flow.i.k(kotlinx.coroutines.flow.i.n(((in.swiggy.android.instamart.print.b) this.f62336d).f54050c.b(g0Var), in.swiggy.android.commons.utils.f.b().R0()), fileUploadBottomSheetViewModel$validateDocumentSync$1);
            if (objK == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objK);
        }
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objK;
        if (fVar instanceof in.swiggy.android.tejas.g) {
            in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
            if (gVar.a() instanceof in.swiggy.android.tejas.commons.error.n) {
                xVar.L3();
                in.swiggy.android.tejas.commons.error.s sVarA = gVar.a();
                sVarA.getClass();
                in.swiggy.android.tejas.commons.error.n nVar = (in.swiggy.android.tejas.commons.error.n) sVarA;
                this.n.setValue(nVar);
                U3().b("print_validation_timeout", p0.i(new Pair("screen_name", this.Q), new Pair("error_type", String.valueOf(nVar.b())), new Pair("total_documents", new Integer(this.D)), new Pair("polling_duration_ms", aVar.getPollingDurationMs())));
                return null;
            }
        }
        if (fVar instanceof in.swiggy.android.tejas.h) {
            return (in.swiggy.android.tejas.print.data.e) ((in.swiggy.android.tejas.h) fVar).c();
        }
        return null;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String string;
        this.b.postValue(new in.swiggy.android.commons.utils.l(Boolean.TRUE));
        Bundle bundle = this.f57508a;
        if (bundle == null || (string = bundle.getString("screenName")) == null) {
            string = "";
        }
        this.Q = string;
        Bundle bundle2 = this.f57508a;
        final int i2 = 0;
        this.J = bundle2 != null ? bundle2.getBoolean("from_share") : false;
        this.f62342j.J3();
        b4();
        int i3 = v.we_dont_print_offensive;
        in.swiggy.android.mvvm.services.k kVar = this.f62338f;
        this.x.f(kVar.getString(i3));
        in.swiggy.android.feature.a aVar = this.I;
        String strJ = aVar.getUploadHalfCardLottieUrl();
        boolean zE = Intrinsics.e(Looper.myLooper(), Looper.getMainLooper());
        MutableLiveData mutableLiveData = this.M;
        if (zE) {
            if (mutableLiveData != null) {
                mutableLiveData.setValue(strJ);
            }
        } else if (mutableLiveData != null) {
            mutableLiveData.postValue(strJ);
        }
        this.z.f(aVar.getSuccessLottieUrl());
        this.R.f(kVar.getString(v.cancel_doc));
        this.H = false;
        final int i4 = 1;
        this.f62343k.observeForever(new in.swiggy.android.mvvm.lifecycle.c(7, new Function1(this) { // from class: in.swiggy.android.print.g
            public final /* synthetic */ o b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z;
                int i5 = i4;
                o oVar = this.b;
                switch (i5) {
                    case 0:
                        List list = (List) obj;
                        if (!list.isEmpty()) {
                            List list2 = list;
                            boolean z2 = list2 instanceof Collection;
                            boolean z3 = false;
                            if (z2 && list2.isEmpty()) {
                                z = true;
                            } else {
                                Iterator it = list2.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        DocumentUploadStatus.Status status = ((DocumentUploadStatus) it.next()).b;
                                        if (status != DocumentUploadStatus.Status.SUCCESS && status != DocumentUploadStatus.Status.ERROR) {
                                            z = false;
                                        }
                                    } else {
                                        z = true;
                                    }
                                }
                            }
                            if (z2 && list2.isEmpty()) {
                                z3 = true;
                            } else {
                                Iterator it2 = list2.iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        z3 = true;
                                    }
                                } while (((DocumentUploadStatus) it2.next()).b == DocumentUploadStatus.Status.SUCCESS);
                            }
                            LinkedHashMap linkedHashMap = oVar.B;
                            x xVar = oVar.f62342j;
                            Collection collectionValues = linkedHashMap.values();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : collectionValues) {
                                if (((DocumentUploadStatus) obj2).b == DocumentUploadStatus.Status.SUCCESS) {
                                    arrayList.add(obj2);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it3 = arrayList.iterator();
                            while (it3.hasNext()) {
                                BatchValidateDocument batchValidateDocument = ((DocumentUploadStatus) it3.next()).f62252e;
                                if (batchValidateDocument != null) {
                                    arrayList2.add(batchValidateDocument);
                                }
                            }
                            if (z) {
                                xVar.M3(100);
                                xVar.K3();
                            }
                            if (z3 && !oVar.G) {
                                oVar.G = true;
                                oVar.Y3();
                                in.swiggy.android.feature.print.b.d(oVar.U3(), EventType.IMPRESSION, oVar.Q, "impression-upload-success", p0.g(new Pair("total_no_of_docs", String.valueOf(oVar.D)), new Pair("upload_result", q.a(list))), 8);
                                oVar.u.setValue(Boolean.TRUE);
                            } else if (arrayList2.isEmpty() && z && !oVar.G) {
                                oVar.G = true;
                                oVar.s.setValue(list);
                            } else if (z) {
                                oVar.G = true;
                                oVar.p.setValue(list);
                            }
                        }
                        break;
                    default:
                        in.swiggy.android.mvvm.services.k kVar2 = oVar.f62338f;
                        ObservableField observableField = oVar.x;
                        Integer num = (Integer) obj;
                        num.getClass();
                        int iIntValue = num.intValue();
                        if (50 <= iIntValue && iIntValue < 90) {
                            observableField.f(kVar2.getString(v.file_auto_delete));
                        } else if (num.intValue() >= 90) {
                            oVar.H = true;
                            oVar.b4();
                            observableField.f(kVar2.getString(v.ensuring_its_all_set_to_print));
                            oVar.Y3();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        this.r.observeForever(new in.swiggy.android.mvvm.lifecycle.c(7, new Function1(this) { // from class: in.swiggy.android.print.g
            public final /* synthetic */ o b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z;
                int i5 = i2;
                o oVar = this.b;
                switch (i5) {
                    case 0:
                        List list = (List) obj;
                        if (!list.isEmpty()) {
                            List list2 = list;
                            boolean z2 = list2 instanceof Collection;
                            boolean z3 = false;
                            if (z2 && list2.isEmpty()) {
                                z = true;
                            } else {
                                Iterator it = list2.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        DocumentUploadStatus.Status status = ((DocumentUploadStatus) it.next()).b;
                                        if (status != DocumentUploadStatus.Status.SUCCESS && status != DocumentUploadStatus.Status.ERROR) {
                                            z = false;
                                        }
                                    } else {
                                        z = true;
                                    }
                                }
                            }
                            if (z2 && list2.isEmpty()) {
                                z3 = true;
                            } else {
                                Iterator it2 = list2.iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        z3 = true;
                                    }
                                } while (((DocumentUploadStatus) it2.next()).b == DocumentUploadStatus.Status.SUCCESS);
                            }
                            LinkedHashMap linkedHashMap = oVar.B;
                            x xVar = oVar.f62342j;
                            Collection collectionValues = linkedHashMap.values();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : collectionValues) {
                                if (((DocumentUploadStatus) obj2).b == DocumentUploadStatus.Status.SUCCESS) {
                                    arrayList.add(obj2);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it3 = arrayList.iterator();
                            while (it3.hasNext()) {
                                BatchValidateDocument batchValidateDocument = ((DocumentUploadStatus) it3.next()).f62252e;
                                if (batchValidateDocument != null) {
                                    arrayList2.add(batchValidateDocument);
                                }
                            }
                            if (z) {
                                xVar.M3(100);
                                xVar.K3();
                            }
                            if (z3 && !oVar.G) {
                                oVar.G = true;
                                oVar.Y3();
                                in.swiggy.android.feature.print.b.d(oVar.U3(), EventType.IMPRESSION, oVar.Q, "impression-upload-success", p0.g(new Pair("total_no_of_docs", String.valueOf(oVar.D)), new Pair("upload_result", q.a(list))), 8);
                                oVar.u.setValue(Boolean.TRUE);
                            } else if (arrayList2.isEmpty() && z && !oVar.G) {
                                oVar.G = true;
                                oVar.s.setValue(list);
                            } else if (z) {
                                oVar.G = true;
                                oVar.p.setValue(list);
                            }
                        }
                        break;
                    default:
                        in.swiggy.android.mvvm.services.k kVar2 = oVar.f62338f;
                        ObservableField observableField = oVar.x;
                        Integer num = (Integer) obj;
                        num.getClass();
                        int iIntValue = num.intValue();
                        if (50 <= iIntValue && iIntValue < 90) {
                            observableField.f(kVar2.getString(v.file_auto_delete));
                        } else if (num.intValue() >= 90) {
                            oVar.H = true;
                            oVar.b4();
                            observableField.f(kVar2.getString(v.ensuring_its_all_set_to_print));
                            oVar.Y3();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
    }
}
