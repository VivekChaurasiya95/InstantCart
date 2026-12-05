package in.swiggy.android.ondevicellm.core;

import com.google.mlkit.genai.prompt.Candidate;
import com.google.mlkit.genai.prompt.GenerateContentRequest;
import com.google.mlkit.genai.prompt.GenerateContentRequestKt;
import com.google.mlkit.genai.prompt.GenerateContentResponse;
import com.google.mlkit.genai.prompt.GenerativeModel;
import com.google.mlkit.genai.prompt.TextPart;
import defpackage.e;
import in.swiggy.android.mxn.grid.nativemxn.i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.k;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.sync.d;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f61105a = LazyKt.lazy(new i(20));
    public final kotlinx.coroutines.sync.c b = d.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.sync.c f61106c = d.a();

    /* JADX WARN: Code duplicated, block: B:51:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fa A[Catch: all -> 0x014c, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x014c, blocks: (B:15:0x0035, B:65:0x0135, B:69:0x0141, B:62:0x011d, B:68:0x013e, B:70:0x0148, B:71:0x014b, B:55:0x00fa, B:30:0x007b, B:33:0x0088, B:40:0x00ad, B:45:0x00bb, B:36:0x0094), top: B:79:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ff A[Catch: all -> 0x004d, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x004d, blocks: (B:20:0x0048, B:53:0x00f2, B:57:0x00ff, B:49:0x00d5), top: B:79:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0119  */
    /* JADX WARN: Code duplicated, block: B:62:0x011d A[Catch: all -> 0x014c, TRY_ENTER, TryCatch #0 {all -> 0x014c, blocks: (B:15:0x0035, B:65:0x0135, B:69:0x0141, B:62:0x011d, B:68:0x013e, B:70:0x0148, B:71:0x014b, B:55:0x00fa, B:30:0x007b, B:33:0x0088, B:40:0x00ad, B:45:0x00bb, B:36:0x0094), top: B:79:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x013e A[Catch: all -> 0x014c, TryCatch #0 {all -> 0x014c, blocks: (B:15:0x0035, B:65:0x0135, B:69:0x0141, B:62:0x011d, B:68:0x013e, B:70:0x0148, B:71:0x014b, B:55:0x00fa, B:30:0x007b, B:33:0x0088, B:40:0x00ad, B:45:0x00bb, B:36:0x0094), top: B:79:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x015b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0132, code lost:
    
        if (r1 == r3) goto L64;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable a(long j2, ContinuationImpl continuationImpl) {
        OnDeviceLlmClient$ensureReady$1 onDeviceLlmClient$ensureReady$1;
        Serializable failure;
        Boolean bool;
        long j3;
        int i2;
        c cVar;
        int i3;
        kotlinx.coroutines.sync.a aVar;
        int i4;
        Object objCheckStatus;
        c cVar2;
        long j4;
        int i5;
        int i6;
        long j5;
        c cVar3;
        c cVar4 = this;
        if (continuationImpl instanceof OnDeviceLlmClient$ensureReady$1) {
            onDeviceLlmClient$ensureReady$1 = (OnDeviceLlmClient$ensureReady$1) continuationImpl;
            int i7 = onDeviceLlmClient$ensureReady$1.f61085i;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                onDeviceLlmClient$ensureReady$1.f61085i = i7 - Integer.MIN_VALUE;
            } else {
                onDeviceLlmClient$ensureReady$1 = new OnDeviceLlmClient$ensureReady$1(cVar4, continuationImpl);
            }
        } else {
            onDeviceLlmClient$ensureReady$1 = new OnDeviceLlmClient$ensureReady$1(cVar4, continuationImpl);
        }
        Object objCheckStatus2 = onDeviceLlmClient$ensureReady$1.f61083g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r4 = onDeviceLlmClient$ensureReady$1.f61085i;
        boolean z = false;
        try {
            try {
                if (r4 == 0) {
                    l.b(objCheckStatus2);
                    k kVar = Result.b;
                    GenerativeModel generativeModelC = cVar4.c();
                    onDeviceLlmClient$ensureReady$1.b = cVar4;
                    j3 = j2;
                    onDeviceLlmClient$ensureReady$1.f61078a = j3;
                    onDeviceLlmClient$ensureReady$1.f61080d = 0;
                    onDeviceLlmClient$ensureReady$1.f61085i = 1;
                    objCheckStatus2 = generativeModelC.checkStatus(onDeviceLlmClient$ensureReady$1);
                    if (objCheckStatus2 != coroutineSingletons) {
                        i2 = 0;
                    }
                    return coroutineSingletons;
                }
                if (r4 == 1) {
                    int i8 = onDeviceLlmClient$ensureReady$1.f61080d;
                    j3 = onDeviceLlmClient$ensureReady$1.f61078a;
                    c cVar5 = onDeviceLlmClient$ensureReady$1.b;
                    l.b(objCheckStatus2);
                    i2 = i8;
                    cVar4 = cVar5;
                } else {
                    if (r4 == 2) {
                        int i9 = onDeviceLlmClient$ensureReady$1.f61081e;
                        int i10 = onDeviceLlmClient$ensureReady$1.f61080d;
                        j3 = onDeviceLlmClient$ensureReady$1.f61078a;
                        kotlinx.coroutines.sync.a aVar2 = onDeviceLlmClient$ensureReady$1.f61079c;
                        cVar = onDeviceLlmClient$ensureReady$1.b;
                        l.b(objCheckStatus2);
                        i4 = i9;
                        i3 = i10;
                        aVar = aVar2;
                        GenerativeModel generativeModelC2 = cVar.c();
                        onDeviceLlmClient$ensureReady$1.b = cVar;
                        onDeviceLlmClient$ensureReady$1.f61079c = aVar;
                        onDeviceLlmClient$ensureReady$1.f61078a = j3;
                        onDeviceLlmClient$ensureReady$1.f61080d = i3;
                        onDeviceLlmClient$ensureReady$1.f61081e = i4;
                        onDeviceLlmClient$ensureReady$1.f61082f = 0;
                        onDeviceLlmClient$ensureReady$1.f61085i = 3;
                        objCheckStatus = generativeModelC2.checkStatus(onDeviceLlmClient$ensureReady$1);
                        if (objCheckStatus == coroutineSingletons) {
                            cVar2 = cVar;
                            j4 = j3;
                            i5 = i4;
                            i6 = 0;
                            if (((Number) objCheckStatus).intValue() != 3) {
                                aVar.e(null);
                            } else {
                                OnDeviceLlmClient$ensureReady$2$1$finished$1 onDeviceLlmClient$ensureReady$2$1$finished$1 = new OnDeviceLlmClient$ensureReady$2$1$finished$1(cVar2, null);
                                onDeviceLlmClient$ensureReady$1.b = cVar2;
                                onDeviceLlmClient$ensureReady$1.f61079c = aVar;
                                onDeviceLlmClient$ensureReady$1.f61078a = j4;
                                onDeviceLlmClient$ensureReady$1.f61080d = i3;
                                onDeviceLlmClient$ensureReady$1.f61081e = i5;
                                onDeviceLlmClient$ensureReady$1.f61082f = i6;
                                onDeviceLlmClient$ensureReady$1.f61085i = 4;
                                objCheckStatus2 = f0.h(j4, onDeviceLlmClient$ensureReady$2$1$finished$1, onDeviceLlmClient$ensureReady$1);
                                if (objCheckStatus2 != coroutineSingletons) {
                                    j5 = j4;
                                    cVar3 = cVar2;
                                    if (objCheckStatus2 != null) {
                                        aVar.e(null);
                                        GenerativeModel generativeModelC3 = cVar3.c();
                                        onDeviceLlmClient$ensureReady$1.b = null;
                                        onDeviceLlmClient$ensureReady$1.f61079c = null;
                                        onDeviceLlmClient$ensureReady$1.f61078a = j5;
                                        onDeviceLlmClient$ensureReady$1.f61080d = i3;
                                        onDeviceLlmClient$ensureReady$1.f61085i = 5;
                                        objCheckStatus2 = generativeModelC3.checkStatus(onDeviceLlmClient$ensureReady$1);
                                    } else {
                                        aVar.e(null);
                                    }
                                    failure = Boolean.valueOf(z);
                                    k kVar2 = Result.b;
                                    bool = Boolean.FALSE;
                                    if (failure instanceof Result.Failure) {
                                        failure = bool;
                                    }
                                    return failure;
                                }
                            }
                            z = true;
                            failure = Boolean.valueOf(z);
                            k kVar3 = Result.b;
                            bool = Boolean.FALSE;
                            if (failure instanceof Result.Failure) {
                                failure = bool;
                            }
                            return failure;
                        }
                        return coroutineSingletons;
                    }
                    if (r4 == 3) {
                        int i11 = onDeviceLlmClient$ensureReady$1.f61082f;
                        int i12 = onDeviceLlmClient$ensureReady$1.f61081e;
                        int i13 = onDeviceLlmClient$ensureReady$1.f61080d;
                        long j6 = onDeviceLlmClient$ensureReady$1.f61078a;
                        kotlinx.coroutines.sync.a aVar3 = onDeviceLlmClient$ensureReady$1.f61079c;
                        cVar2 = onDeviceLlmClient$ensureReady$1.b;
                        try {
                            l.b(objCheckStatus2);
                            i6 = i11;
                            i3 = i13;
                            objCheckStatus = objCheckStatus2;
                            i5 = i12;
                            aVar = aVar3;
                            j4 = j6;
                            if (((Number) objCheckStatus).intValue() != 3) {
                                OnDeviceLlmClient$ensureReady$2$1$finished$1 onDeviceLlmClient$ensureReady$2$1$finished$2 = new OnDeviceLlmClient$ensureReady$2$1$finished$1(cVar2, null);
                                onDeviceLlmClient$ensureReady$1.b = cVar2;
                                onDeviceLlmClient$ensureReady$1.f61079c = aVar;
                                onDeviceLlmClient$ensureReady$1.f61078a = j4;
                                onDeviceLlmClient$ensureReady$1.f61080d = i3;
                                onDeviceLlmClient$ensureReady$1.f61081e = i5;
                                onDeviceLlmClient$ensureReady$1.f61082f = i6;
                                onDeviceLlmClient$ensureReady$1.f61085i = 4;
                                objCheckStatus2 = f0.h(j4, onDeviceLlmClient$ensureReady$2$1$finished$2, onDeviceLlmClient$ensureReady$1);
                                if (objCheckStatus2 != coroutineSingletons) {
                                    j5 = j4;
                                    cVar3 = cVar2;
                                    if (objCheckStatus2 != null) {
                                        aVar.e(null);
                                        GenerativeModel generativeModelC4 = cVar3.c();
                                        onDeviceLlmClient$ensureReady$1.b = null;
                                        onDeviceLlmClient$ensureReady$1.f61079c = null;
                                        onDeviceLlmClient$ensureReady$1.f61078a = j5;
                                        onDeviceLlmClient$ensureReady$1.f61080d = i3;
                                        onDeviceLlmClient$ensureReady$1.f61085i = 5;
                                        objCheckStatus2 = generativeModelC4.checkStatus(onDeviceLlmClient$ensureReady$1);
                                    } else {
                                        aVar.e(null);
                                    }
                                    failure = Boolean.valueOf(z);
                                    k kVar4 = Result.b;
                                    bool = Boolean.FALSE;
                                    if (failure instanceof Result.Failure) {
                                        failure = bool;
                                    }
                                    return failure;
                                }
                                return coroutineSingletons;
                            }
                            aVar.e(null);
                            z = true;
                            failure = Boolean.valueOf(z);
                            k kVar5 = Result.b;
                            bool = Boolean.FALSE;
                            if (failure instanceof Result.Failure) {
                                failure = bool;
                            }
                            return failure;
                        } catch (Throwable th) {
                            th = th;
                            r4 = aVar3;
                            r4.e(null);
                            throw th;
                        }
                    }
                    if (r4 == 4) {
                        i3 = onDeviceLlmClient$ensureReady$1.f61080d;
                        j5 = onDeviceLlmClient$ensureReady$1.f61078a;
                        aVar = onDeviceLlmClient$ensureReady$1.f61079c;
                        cVar3 = onDeviceLlmClient$ensureReady$1.b;
                        l.b(objCheckStatus2);
                        if (objCheckStatus2 != null) {
                            aVar.e(null);
                            GenerativeModel generativeModelC5 = cVar3.c();
                            onDeviceLlmClient$ensureReady$1.b = null;
                            onDeviceLlmClient$ensureReady$1.f61079c = null;
                            onDeviceLlmClient$ensureReady$1.f61078a = j5;
                            onDeviceLlmClient$ensureReady$1.f61080d = i3;
                            onDeviceLlmClient$ensureReady$1.f61085i = 5;
                            objCheckStatus2 = generativeModelC5.checkStatus(onDeviceLlmClient$ensureReady$1);
                        } else {
                            aVar.e(null);
                        }
                        failure = Boolean.valueOf(z);
                        k kVar6 = Result.b;
                        bool = Boolean.FALSE;
                        if (failure instanceof Result.Failure) {
                            failure = bool;
                        }
                        return failure;
                    }
                    if (r4 != 5) {
                        e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(objCheckStatus2);
                }
                if (((Number) objCheckStatus2).intValue() == 3) {
                    z = true;
                }
                failure = Boolean.valueOf(z);
                k kVar7 = Result.b;
                bool = Boolean.FALSE;
                if (failure instanceof Result.Failure) {
                    failure = bool;
                }
                return failure;
                int iIntValue = ((Number) objCheckStatus2).intValue();
                if (iIntValue == 1 || iIntValue == 2) {
                    kotlinx.coroutines.sync.c cVar6 = cVar4.f61106c;
                    onDeviceLlmClient$ensureReady$1.b = cVar4;
                    onDeviceLlmClient$ensureReady$1.f61079c = cVar6;
                    onDeviceLlmClient$ensureReady$1.f61078a = j3;
                    onDeviceLlmClient$ensureReady$1.f61080d = i2;
                    onDeviceLlmClient$ensureReady$1.f61081e = 0;
                    onDeviceLlmClient$ensureReady$1.f61085i = 2;
                    if (cVar6.a(onDeviceLlmClient$ensureReady$1) != coroutineSingletons) {
                        cVar = cVar4;
                        i3 = i2;
                        aVar = cVar6;
                        i4 = 0;
                        GenerativeModel generativeModelC6 = cVar.c();
                        onDeviceLlmClient$ensureReady$1.b = cVar;
                        onDeviceLlmClient$ensureReady$1.f61079c = aVar;
                        onDeviceLlmClient$ensureReady$1.f61078a = j3;
                        onDeviceLlmClient$ensureReady$1.f61080d = i3;
                        onDeviceLlmClient$ensureReady$1.f61081e = i4;
                        onDeviceLlmClient$ensureReady$1.f61082f = 0;
                        onDeviceLlmClient$ensureReady$1.f61085i = 3;
                        objCheckStatus = generativeModelC6.checkStatus(onDeviceLlmClient$ensureReady$1);
                        if (objCheckStatus == coroutineSingletons) {
                            cVar2 = cVar;
                            j4 = j3;
                            i5 = i4;
                            i6 = 0;
                            if (((Number) objCheckStatus).intValue() != 3) {
                                aVar.e(null);
                            } else {
                                OnDeviceLlmClient$ensureReady$2$1$finished$1 onDeviceLlmClient$ensureReady$2$1$finished$3 = new OnDeviceLlmClient$ensureReady$2$1$finished$1(cVar2, null);
                                onDeviceLlmClient$ensureReady$1.b = cVar2;
                                onDeviceLlmClient$ensureReady$1.f61079c = aVar;
                                onDeviceLlmClient$ensureReady$1.f61078a = j4;
                                onDeviceLlmClient$ensureReady$1.f61080d = i3;
                                onDeviceLlmClient$ensureReady$1.f61081e = i5;
                                onDeviceLlmClient$ensureReady$1.f61082f = i6;
                                onDeviceLlmClient$ensureReady$1.f61085i = 4;
                                objCheckStatus2 = f0.h(j4, onDeviceLlmClient$ensureReady$2$1$finished$3, onDeviceLlmClient$ensureReady$1);
                                if (objCheckStatus2 != coroutineSingletons) {
                                    j5 = j4;
                                    cVar3 = cVar2;
                                    if (objCheckStatus2 != null) {
                                        aVar.e(null);
                                        GenerativeModel generativeModelC7 = cVar3.c();
                                        onDeviceLlmClient$ensureReady$1.b = null;
                                        onDeviceLlmClient$ensureReady$1.f61079c = null;
                                        onDeviceLlmClient$ensureReady$1.f61078a = j5;
                                        onDeviceLlmClient$ensureReady$1.f61080d = i3;
                                        onDeviceLlmClient$ensureReady$1.f61085i = 5;
                                        objCheckStatus2 = generativeModelC7.checkStatus(onDeviceLlmClient$ensureReady$1);
                                    } else {
                                        aVar.e(null);
                                    }
                                }
                            }
                            z = true;
                        }
                    }
                    return coroutineSingletons;
                }
                if (iIntValue == 3) {
                    z = true;
                }
                failure = Boolean.valueOf(z);
                k kVar8 = Result.b;
            } catch (Throwable th2) {
                k kVar9 = Result.b;
                failure = new Result.Failure(th2);
            }
            bool = Boolean.FALSE;
            if (failure instanceof Result.Failure) {
                failure = bool;
            }
            return failure;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0096 A[Catch: all -> 0x002d, TryCatch #0 {all -> 0x002d, blocks: (B:13:0x0029, B:27:0x007f, B:28:0x0090, B:30:0x0096, B:32:0x00a2, B:37:0x00ac, B:38:0x00b0), top: B:45:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, ContinuationImpl continuationImpl) throws Throwable {
        OnDeviceLlmClient$generate$1 onDeviceLlmClient$generate$1;
        kotlinx.coroutines.sync.a aVar;
        int i2;
        Throwable th;
        kotlinx.coroutines.sync.a aVar2;
        ArrayList arrayList;
        Iterator<T> it;
        String zza;
        if (continuationImpl instanceof OnDeviceLlmClient$generate$1) {
            onDeviceLlmClient$generate$1 = (OnDeviceLlmClient$generate$1) continuationImpl;
            int i3 = onDeviceLlmClient$generate$1.f61091f;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                onDeviceLlmClient$generate$1.f61091f = i3 - Integer.MIN_VALUE;
            } else {
                onDeviceLlmClient$generate$1 = new OnDeviceLlmClient$generate$1(this, continuationImpl);
            }
        } else {
            onDeviceLlmClient$generate$1 = new OnDeviceLlmClient$generate$1(this, continuationImpl);
        }
        Object obj = onDeviceLlmClient$generate$1.f61089d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = onDeviceLlmClient$generate$1.f61091f;
        try {
            if (i4 == 0) {
                l.b(obj);
                onDeviceLlmClient$generate$1.f61087a = str;
                aVar = this.b;
                onDeviceLlmClient$generate$1.b = aVar;
                i2 = 0;
                onDeviceLlmClient$generate$1.f61088c = 0;
                onDeviceLlmClient$generate$1.f61091f = 1;
                if (aVar.a(onDeviceLlmClient$generate$1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                aVar2 = onDeviceLlmClient$generate$1.b;
                try {
                    l.b(obj);
                    List<Candidate> candidates = ((GenerateContentResponse) obj).getCandidates();
                    arrayList = new ArrayList();
                    it = candidates.iterator();
                    while (it.hasNext()) {
                        zza = ((Candidate) it.next()).getZza();
                        if (zza != null || StringsKt.T(zza)) {
                            zza = null;
                        }
                        if (zza != null) {
                            arrayList.add(zza);
                        }
                    }
                    String strB0 = CollectionsKt.b0(arrayList, " ", null, null, null, 62);
                    aVar2.e(null);
                    return strB0;
                } catch (Throwable th2) {
                    th = th2;
                    aVar2.e(null);
                    throw th;
                }
            }
            int i5 = onDeviceLlmClient$generate$1.f61088c;
            kotlinx.coroutines.sync.a aVar3 = onDeviceLlmClient$generate$1.b;
            String str2 = onDeviceLlmClient$generate$1.f61087a;
            l.b(obj);
            aVar = aVar3;
            i2 = i5;
            str = str2;
            GenerativeModel generativeModelC = c();
            GenerateContentRequest generateContentRequest = GenerateContentRequestKt.generateContentRequest(new TextPart(str), new in.swiggy.android.mxn.feature.reels.analytics.a(22));
            onDeviceLlmClient$generate$1.f61087a = null;
            onDeviceLlmClient$generate$1.b = aVar;
            onDeviceLlmClient$generate$1.f61088c = i2;
            onDeviceLlmClient$generate$1.f61091f = 2;
            Object objGenerateContent = generativeModelC.generateContent(generateContentRequest, onDeviceLlmClient$generate$1);
            if (objGenerateContent != coroutineSingletons) {
                kotlinx.coroutines.sync.a aVar4 = aVar;
                obj = objGenerateContent;
                aVar2 = aVar4;
                List<Candidate> candidates2 = ((GenerateContentResponse) obj).getCandidates();
                arrayList = new ArrayList();
                it = candidates2.iterator();
                while (it.hasNext()) {
                    zza = ((Candidate) it.next()).getZza();
                    if (zza != null) {
                        zza = null;
                    } else {
                        zza = null;
                    }
                    if (zza != null) {
                        arrayList.add(zza);
                    }
                }
                String strB1 = CollectionsKt.b0(arrayList, " ", null, null, null, 62);
                aVar2.e(null);
                return strB1;
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            th = th3;
            aVar2 = aVar;
            aVar2.e(null);
            throw th;
        }
    }

    public final GenerativeModel c() {
        return (GenerativeModel) this.f61105a.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable d(ContinuationImpl continuationImpl) {
        OnDeviceLlmClient$isAvailable$1 onDeviceLlmClient$isAvailable$1;
        Serializable failure;
        if (continuationImpl instanceof OnDeviceLlmClient$isAvailable$1) {
            onDeviceLlmClient$isAvailable$1 = (OnDeviceLlmClient$isAvailable$1) continuationImpl;
            int i2 = onDeviceLlmClient$isAvailable$1.f61093c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                onDeviceLlmClient$isAvailable$1.f61093c = i2 - Integer.MIN_VALUE;
            } else {
                onDeviceLlmClient$isAvailable$1 = new OnDeviceLlmClient$isAvailable$1(this, continuationImpl);
            }
        } else {
            onDeviceLlmClient$isAvailable$1 = new OnDeviceLlmClient$isAvailable$1(this, continuationImpl);
        }
        Object objCheckStatus = onDeviceLlmClient$isAvailable$1.f61092a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = onDeviceLlmClient$isAvailable$1.f61093c;
        boolean z = true;
        try {
            if (i3 == 0) {
                l.b(objCheckStatus);
                k kVar = Result.b;
                onDeviceLlmClient$isAvailable$1.f61093c = 1;
                objCheckStatus = c().checkStatus(onDeviceLlmClient$isAvailable$1);
                if (objCheckStatus == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objCheckStatus);
            }
            if (((Number) objCheckStatus).intValue() != 3) {
                z = false;
            }
            failure = Boolean.valueOf(z);
            k kVar2 = Result.b;
        } catch (Throwable th) {
            k kVar3 = Result.b;
            failure = new Result.Failure(th);
        }
        Boolean bool = Boolean.FALSE;
        if (failure instanceof Result.Failure) {
            failure = bool;
        }
        return failure;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(ContinuationImpl continuationImpl) throws Throwable {
        OnDeviceLlmClient$warmUp$1 onDeviceLlmClient$warmUp$1;
        kotlinx.coroutines.sync.a aVar;
        int i2;
        Throwable th;
        kotlinx.coroutines.sync.a aVar2;
        if (continuationImpl instanceof OnDeviceLlmClient$warmUp$1) {
            onDeviceLlmClient$warmUp$1 = (OnDeviceLlmClient$warmUp$1) continuationImpl;
            int i3 = onDeviceLlmClient$warmUp$1.f61097e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                onDeviceLlmClient$warmUp$1.f61097e = i3 - Integer.MIN_VALUE;
            } else {
                onDeviceLlmClient$warmUp$1 = new OnDeviceLlmClient$warmUp$1(this, continuationImpl);
            }
        } else {
            onDeviceLlmClient$warmUp$1 = new OnDeviceLlmClient$warmUp$1(this, continuationImpl);
        }
        Object obj = onDeviceLlmClient$warmUp$1.f61095c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = onDeviceLlmClient$warmUp$1.f61097e;
        try {
            if (i4 == 0) {
                l.b(obj);
                aVar = this.b;
                onDeviceLlmClient$warmUp$1.f61094a = aVar;
                i2 = 0;
                onDeviceLlmClient$warmUp$1.b = 0;
                onDeviceLlmClient$warmUp$1.f61097e = 1;
                if (aVar.a(onDeviceLlmClient$warmUp$1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                aVar2 = onDeviceLlmClient$warmUp$1.f61094a;
                try {
                    l.b(obj);
                    aVar2.e(null);
                    return Unit.f87273a;
                } catch (Throwable th2) {
                    th = th2;
                    aVar2.e(null);
                    throw th;
                }
            }
            i2 = onDeviceLlmClient$warmUp$1.b;
            kotlinx.coroutines.sync.a aVar3 = onDeviceLlmClient$warmUp$1.f61094a;
            l.b(obj);
            aVar = aVar3;
            GenerativeModel generativeModelC = c();
            onDeviceLlmClient$warmUp$1.f61094a = aVar;
            onDeviceLlmClient$warmUp$1.b = i2;
            onDeviceLlmClient$warmUp$1.f61097e = 2;
            if (generativeModelC.warmup(onDeviceLlmClient$warmUp$1) != coroutineSingletons) {
                aVar2 = aVar;
                aVar2.e(null);
                return Unit.f87273a;
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            kotlinx.coroutines.sync.a aVar4 = aVar;
            th = th3;
            aVar2 = aVar4;
            aVar2.e(null);
            throw th;
        }
    }
}
