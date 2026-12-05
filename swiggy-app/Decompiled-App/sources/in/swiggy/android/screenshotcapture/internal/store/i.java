package in.swiggy.android.screenshotcapture.internal.store;

import androidx.compose.foundation.g2;
import com.newrelic.agent.android.payload.PayloadController;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.screen.host.k7;
import in.swiggy.android.mvvm.home.viewmodel.t;
import in.swiggy.android.screenshotcapture.kit.FailureReason;
import in.swiggy.android.screenshotcapture.kit.ImageFormat;
import in.swiggy.android.screenshotcapture.kit.ScreenshotState;
import in.swiggy.android.screenshotcapture.kit.k;
import in.swiggy.android.screenshotcapture.kit.q;
import in.swiggy.android.screenshotcapture.kit.u;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.screenshotcapture.internal.store.db.c f63220a;
    public final com.moengage.core.internal.utils.f b;

    public i(in.swiggy.android.screenshotcapture.internal.store.db.c cVar, com.moengage.core.internal.utils.f fVar) {
        in.swiggy.android.commons.utils.e eVar = in.swiggy.android.commons.utils.e.f31961a;
        cVar.getClass();
        this.f63220a = cVar;
        this.b = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) throws Throwable {
        ScreenshotQueueRepository$clear$1 screenshotQueueRepository$clear$1;
        List list;
        kotlinx.coroutines.scheduling.d dVar;
        ScreenshotQueueRepository$clear$3 screenshotQueueRepository$clear$3;
        List list2;
        if (continuationImpl instanceof ScreenshotQueueRepository$clear$1) {
            screenshotQueueRepository$clear$1 = (ScreenshotQueueRepository$clear$1) continuationImpl;
            int i2 = screenshotQueueRepository$clear$1.f63135d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                screenshotQueueRepository$clear$1.f63135d = i2 - Integer.MIN_VALUE;
            } else {
                screenshotQueueRepository$clear$1 = new ScreenshotQueueRepository$clear$1(this, continuationImpl);
            }
        } else {
            screenshotQueueRepository$clear$1 = new ScreenshotQueueRepository$clear$1(this, continuationImpl);
        }
        Object objF = screenshotQueueRepository$clear$1.b;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = screenshotQueueRepository$clear$1.f63135d;
        if (i3 == 0) {
            l.b(objF);
            screenshotQueueRepository$clear$1.f63135d = 1;
            objF = androidx.room.util.a.f(this.f63220a.f63195a, screenshotQueueRepository$clear$1, new t(13), true, false);
            if (objF != obj) {
            }
            return obj;
        }
        if (i3 == 1) {
            l.b(objF);
        } else {
            if (i3 == 2) {
                List list3 = screenshotQueueRepository$clear$1.f63133a;
                l.b(objF);
                list = list3;
                dVar = in.swiggy.android.commons.utils.e.f31962c;
                screenshotQueueRepository$clear$3 = new ScreenshotQueueRepository$clear$3(this, null);
                screenshotQueueRepository$clear$1.f63133a = list;
                screenshotQueueRepository$clear$1.f63135d = 3;
                if (n.D(dVar, screenshotQueueRepository$clear$3, screenshotQueueRepository$clear$1) != obj) {
                    list2 = list;
                }
                return obj;
            }
            if (i3 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list2 = screenshotQueueRepository$clear$1.f63133a;
            l.b(objF);
        }
        return new Integer(list2.size());
        list = (List) objF;
        List list4 = list;
        ArrayList arrayList = new ArrayList(b0.q(list4, 10));
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            arrayList.add(((in.swiggy.android.screenshotcapture.internal.store.db.d) it.next()).f());
        }
        screenshotQueueRepository$clear$1.f63133a = list;
        screenshotQueueRepository$clear$1.f63135d = 2;
        if (b(arrayList, screenshotQueueRepository$clear$1) != obj) {
            dVar = in.swiggy.android.commons.utils.e.f31962c;
            screenshotQueueRepository$clear$3 = new ScreenshotQueueRepository$clear$3(this, null);
            screenshotQueueRepository$clear$1.f63133a = list;
            screenshotQueueRepository$clear$1.f63135d = 3;
            if (n.D(dVar, screenshotQueueRepository$clear$3, screenshotQueueRepository$clear$1) != obj) {
                list2 = list;
                return new Integer(list2.size());
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008f  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00ba -> B:29:0x00bc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(java.util.List r17, kotlin.coroutines.jvm.internal.ContinuationImpl r18) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.screenshotcapture.internal.store.i.b(java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r1v10, types: [in.swiggy.android.screenshotcapture.internal.store.db.d, java.util.Iterator] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00c6 -> B:34:0x00cb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00fa -> B:42:0x00ff). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(long r23, kotlin.coroutines.jvm.internal.ContinuationImpl r25) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.screenshotcapture.internal.store.i.c(long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0145  */
    /* JADX WARN: Code duplicated, block: B:50:0x0155 A[Catch: Exception -> 0x0176, CancellationException -> 0x01b7, TryCatch #4 {CancellationException -> 0x01b7, blocks: (B:19:0x004c, B:24:0x005b, B:48:0x0149, B:50:0x0155, B:56:0x0179, B:44:0x0123), top: B:81:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0174  */
    /* JADX WARN: Code duplicated, block: B:56:0x0179 A[Catch: Exception -> 0x0176, CancellationException -> 0x01b7, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x01b7, blocks: (B:19:0x004c, B:24:0x005b, B:48:0x0149, B:50:0x0155, B:56:0x0179, B:44:0x0123), top: B:81:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object d(q qVar, byte[] bArr, ImageFormat imageFormat, long j2, ContinuationImpl continuationImpl) throws Throwable {
        ScreenshotQueueRepository$enqueue$1 screenshotQueueRepository$enqueue$1;
        byte[] bArr2;
        long j3;
        q qVar2;
        ImageFormat imageFormat2;
        q qVar3;
        long j4;
        File file;
        long jCurrentTimeMillis;
        in.swiggy.android.screenshotcapture.internal.store.db.d dVar;
        File file2;
        long j5;
        Object objF;
        in.swiggy.android.screenshotcapture.internal.store.db.d dVar2;
        File file3;
        kotlinx.coroutines.scheduling.d dVar3;
        ScreenshotQueueRepository$enqueue$2 screenshotQueueRepository$enqueue$2;
        kotlinx.coroutines.scheduling.d dVar4;
        ScreenshotQueueRepository$enqueue$3 screenshotQueueRepository$enqueue$3;
        Exception exc;
        if (continuationImpl instanceof ScreenshotQueueRepository$enqueue$1) {
            screenshotQueueRepository$enqueue$1 = (ScreenshotQueueRepository$enqueue$1) continuationImpl;
            int i2 = screenshotQueueRepository$enqueue$1.f63164k;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                screenshotQueueRepository$enqueue$1.f63164k = i2 - Integer.MIN_VALUE;
            } else {
                screenshotQueueRepository$enqueue$1 = new ScreenshotQueueRepository$enqueue$1(this, continuationImpl);
            }
        } else {
            screenshotQueueRepository$enqueue$1 = new ScreenshotQueueRepository$enqueue$1(this, continuationImpl);
        }
        Object objF2 = screenshotQueueRepository$enqueue$1.f63162i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = screenshotQueueRepository$enqueue$1.f63164k;
        a aVar = a.f63186a;
        in.swiggy.android.screenshotcapture.internal.store.db.c cVar = this.f63220a;
        try {
            try {
                if (i3 == 0) {
                    l.b(objF2);
                    String strA = qVar.a();
                    screenshotQueueRepository$enqueue$1.f63155a = qVar;
                    bArr2 = bArr;
                    screenshotQueueRepository$enqueue$1.b = bArr2;
                    screenshotQueueRepository$enqueue$1.f63156c = imageFormat;
                    j3 = j2;
                    screenshotQueueRepository$enqueue$1.f63160g = j3;
                    screenshotQueueRepository$enqueue$1.f63164k = 1;
                    objF2 = androidx.room.util.a.f(cVar.f63195a, screenshotQueueRepository$enqueue$1, new in.swiggy.android.header_widget.c(strA, 7), true, false);
                    if (objF2 != coroutineSingletons) {
                        qVar2 = qVar;
                        imageFormat2 = imageFormat;
                    }
                    return coroutineSingletons;
                }
                if (i3 == 1) {
                    j3 = screenshotQueueRepository$enqueue$1.f63160g;
                    imageFormat2 = screenshotQueueRepository$enqueue$1.f63156c;
                    bArr2 = screenshotQueueRepository$enqueue$1.b;
                    qVar2 = screenshotQueueRepository$enqueue$1.f63155a;
                    l.b(objF2);
                } else {
                    if (i3 == 2) {
                        j3 = screenshotQueueRepository$enqueue$1.f63160g;
                        imageFormat2 = screenshotQueueRepository$enqueue$1.f63156c;
                        qVar3 = screenshotQueueRepository$enqueue$1.f63155a;
                        l.b(objF2);
                        j4 = j3;
                        file = (File) objF2;
                        jCurrentTimeMillis = System.currentTimeMillis();
                        String strA2 = qVar3.a();
                        String absolutePath = file.getAbsolutePath();
                        absolutePath.getClass();
                        String strB = qVar3.b();
                        r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        h hVarN = com.bumptech.glide.f.N(qVar3);
                        r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                        rVar2.getClass();
                        dVar = new in.swiggy.android.screenshotcapture.internal.store.db.d(strA2, absolutePath, file.length(), imageFormat2.getMimeType(), "PENDING", 0, jCurrentTimeMillis, jCurrentTimeMillis, jCurrentTimeMillis + j4, strB, rVar2.d(h.Companion.serializer(), hVarN));
                        try {
                            screenshotQueueRepository$enqueue$1.f63155a = null;
                            screenshotQueueRepository$enqueue$1.b = null;
                            screenshotQueueRepository$enqueue$1.f63156c = null;
                            screenshotQueueRepository$enqueue$1.f63157d = file;
                            screenshotQueueRepository$enqueue$1.f63158e = dVar;
                            screenshotQueueRepository$enqueue$1.f63160g = j4;
                            screenshotQueueRepository$enqueue$1.f63161h = jCurrentTimeMillis;
                            screenshotQueueRepository$enqueue$1.f63164k = 3;
                            objF = androidx.room.util.a.f(cVar.f63195a, screenshotQueueRepository$enqueue$1, new in.swiggy.android.orderdetails.viewmodel.account.c(8, cVar, dVar), false, true);
                            if (objF != coroutineSingletons) {
                                dVar2 = dVar;
                                objF2 = objF;
                                file3 = file;
                                j5 = jCurrentTimeMillis;
                                if (((Number) objF2).longValue() != -1) {
                                    return new c(dVar2.f(), dVar2.e());
                                }
                                dVar3 = in.swiggy.android.commons.utils.e.f31962c;
                                screenshotQueueRepository$enqueue$2 = new ScreenshotQueueRepository$enqueue$2(this, file3, null);
                                screenshotQueueRepository$enqueue$1.f63155a = null;
                                screenshotQueueRepository$enqueue$1.b = null;
                                screenshotQueueRepository$enqueue$1.f63156c = null;
                                screenshotQueueRepository$enqueue$1.f63157d = file3;
                                screenshotQueueRepository$enqueue$1.f63158e = null;
                                screenshotQueueRepository$enqueue$1.f63160g = j4;
                                screenshotQueueRepository$enqueue$1.f63161h = j5;
                                screenshotQueueRepository$enqueue$1.f63164k = 4;
                                if (n.D(dVar3, screenshotQueueRepository$enqueue$2, screenshotQueueRepository$enqueue$1) == coroutineSingletons) {
                                }
                                return aVar;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            file2 = file;
                            j5 = jCurrentTimeMillis;
                            dVar4 = in.swiggy.android.commons.utils.e.f31962c;
                            screenshotQueueRepository$enqueue$3 = new ScreenshotQueueRepository$enqueue$3(this, file2, null);
                            screenshotQueueRepository$enqueue$1.f63155a = null;
                            screenshotQueueRepository$enqueue$1.b = null;
                            screenshotQueueRepository$enqueue$1.f63156c = null;
                            screenshotQueueRepository$enqueue$1.f63157d = null;
                            screenshotQueueRepository$enqueue$1.f63158e = null;
                            screenshotQueueRepository$enqueue$1.f63159f = e;
                            screenshotQueueRepository$enqueue$1.f63160g = j4;
                            screenshotQueueRepository$enqueue$1.f63161h = j5;
                            screenshotQueueRepository$enqueue$1.f63164k = 5;
                            if (n.D(dVar4, screenshotQueueRepository$enqueue$3, screenshotQueueRepository$enqueue$1) != coroutineSingletons) {
                                exc = e;
                                return new b(FailureReason.QUEUE_WRITE_FAILED, exc);
                            }
                        }
                        return coroutineSingletons;
                    }
                    if (i3 != 3) {
                        if (i3 != 4) {
                            if (i3 != 5) {
                                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            exc = screenshotQueueRepository$enqueue$1.f63159f;
                            l.b(objF2);
                            return new b(FailureReason.QUEUE_WRITE_FAILED, exc);
                        }
                        j5 = screenshotQueueRepository$enqueue$1.f63161h;
                        j4 = screenshotQueueRepository$enqueue$1.f63160g;
                        file2 = screenshotQueueRepository$enqueue$1.f63157d;
                        try {
                            l.b(objF2);
                            return aVar;
                        } catch (Exception e3) {
                            e = e3;
                            dVar4 = in.swiggy.android.commons.utils.e.f31962c;
                            screenshotQueueRepository$enqueue$3 = new ScreenshotQueueRepository$enqueue$3(this, file2, null);
                            screenshotQueueRepository$enqueue$1.f63155a = null;
                            screenshotQueueRepository$enqueue$1.b = null;
                            screenshotQueueRepository$enqueue$1.f63156c = null;
                            screenshotQueueRepository$enqueue$1.f63157d = null;
                            screenshotQueueRepository$enqueue$1.f63158e = null;
                            screenshotQueueRepository$enqueue$1.f63159f = e;
                            screenshotQueueRepository$enqueue$1.f63160g = j4;
                            screenshotQueueRepository$enqueue$1.f63161h = j5;
                            screenshotQueueRepository$enqueue$1.f63164k = 5;
                            if (n.D(dVar4, screenshotQueueRepository$enqueue$3, screenshotQueueRepository$enqueue$1) != coroutineSingletons) {
                                exc = e;
                                return new b(FailureReason.QUEUE_WRITE_FAILED, exc);
                            }
                            return coroutineSingletons;
                        }
                    }
                    j5 = screenshotQueueRepository$enqueue$1.f63161h;
                    long j6 = screenshotQueueRepository$enqueue$1.f63160g;
                    dVar2 = screenshotQueueRepository$enqueue$1.f63158e;
                    file3 = screenshotQueueRepository$enqueue$1.f63157d;
                    try {
                        l.b(objF2);
                        j4 = j6;
                        try {
                            if (((Number) objF2).longValue() != -1) {
                                return new c(dVar2.f(), dVar2.e());
                            }
                            dVar3 = in.swiggy.android.commons.utils.e.f31962c;
                            screenshotQueueRepository$enqueue$2 = new ScreenshotQueueRepository$enqueue$2(this, file3, null);
                            screenshotQueueRepository$enqueue$1.f63155a = null;
                            screenshotQueueRepository$enqueue$1.b = null;
                            screenshotQueueRepository$enqueue$1.f63156c = null;
                            screenshotQueueRepository$enqueue$1.f63157d = file3;
                            screenshotQueueRepository$enqueue$1.f63158e = null;
                            screenshotQueueRepository$enqueue$1.f63160g = j4;
                            screenshotQueueRepository$enqueue$1.f63161h = j5;
                            screenshotQueueRepository$enqueue$1.f63164k = 4;
                            if (n.D(dVar3, screenshotQueueRepository$enqueue$2, screenshotQueueRepository$enqueue$1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            return aVar;
                        } catch (Exception e4) {
                            e = e4;
                            file2 = file3;
                            dVar4 = in.swiggy.android.commons.utils.e.f31962c;
                            screenshotQueueRepository$enqueue$3 = new ScreenshotQueueRepository$enqueue$3(this, file2, null);
                            screenshotQueueRepository$enqueue$1.f63155a = null;
                            screenshotQueueRepository$enqueue$1.b = null;
                            screenshotQueueRepository$enqueue$1.f63156c = null;
                            screenshotQueueRepository$enqueue$1.f63157d = null;
                            screenshotQueueRepository$enqueue$1.f63158e = null;
                            screenshotQueueRepository$enqueue$1.f63159f = e;
                            screenshotQueueRepository$enqueue$1.f63160g = j4;
                            screenshotQueueRepository$enqueue$1.f63161h = j5;
                            screenshotQueueRepository$enqueue$1.f63164k = 5;
                            if (n.D(dVar4, screenshotQueueRepository$enqueue$3, screenshotQueueRepository$enqueue$1) != coroutineSingletons) {
                                exc = e;
                                return new b(FailureReason.QUEUE_WRITE_FAILED, exc);
                            }
                        }
                    } catch (Exception e5) {
                        e = e5;
                        j4 = j6;
                        file2 = file3;
                        dVar4 = in.swiggy.android.commons.utils.e.f31962c;
                        screenshotQueueRepository$enqueue$3 = new ScreenshotQueueRepository$enqueue$3(this, file2, null);
                        screenshotQueueRepository$enqueue$1.f63155a = null;
                        screenshotQueueRepository$enqueue$1.b = null;
                        screenshotQueueRepository$enqueue$1.f63156c = null;
                        screenshotQueueRepository$enqueue$1.f63157d = null;
                        screenshotQueueRepository$enqueue$1.f63158e = null;
                        screenshotQueueRepository$enqueue$1.f63159f = e;
                        screenshotQueueRepository$enqueue$1.f63160g = j4;
                        screenshotQueueRepository$enqueue$1.f63161h = j5;
                        screenshotQueueRepository$enqueue$1.f63164k = 5;
                        if (n.D(dVar4, screenshotQueueRepository$enqueue$3, screenshotQueueRepository$enqueue$1) != coroutineSingletons) {
                            exc = e;
                            return new b(FailureReason.QUEUE_WRITE_FAILED, exc);
                        }
                        return coroutineSingletons;
                    }
                }
                if (objF2 == null) {
                    kotlinx.coroutines.scheduling.d dVar5 = in.swiggy.android.commons.utils.e.f31962c;
                    q qVar4 = qVar2;
                    ScreenshotQueueRepository$enqueue$file$1 screenshotQueueRepository$enqueue$file$1 = new ScreenshotQueueRepository$enqueue$file$1(this, qVar4, bArr2, imageFormat2, null);
                    qVar3 = qVar4;
                    screenshotQueueRepository$enqueue$1.f63155a = qVar3;
                    screenshotQueueRepository$enqueue$1.b = null;
                    screenshotQueueRepository$enqueue$1.f63156c = imageFormat2;
                    screenshotQueueRepository$enqueue$1.f63160g = j3;
                    screenshotQueueRepository$enqueue$1.f63164k = 2;
                    objF2 = n.D(dVar5, screenshotQueueRepository$enqueue$file$1, screenshotQueueRepository$enqueue$1);
                    if (objF2 != coroutineSingletons) {
                        j4 = j3;
                        file = (File) objF2;
                        jCurrentTimeMillis = System.currentTimeMillis();
                        String strA3 = qVar3.a();
                        String absolutePath2 = file.getAbsolutePath();
                        absolutePath2.getClass();
                        String strB2 = qVar3.b();
                        r rVar3 = in.swiggy.android.commons.utils.t.f32023a;
                        h hVarN2 = com.bumptech.glide.f.N(qVar3);
                        r rVar4 = in.swiggy.android.commons.utils.t.f32023a;
                        rVar4.getClass();
                        dVar = new in.swiggy.android.screenshotcapture.internal.store.db.d(strA3, absolutePath2, file.length(), imageFormat2.getMimeType(), "PENDING", 0, jCurrentTimeMillis, jCurrentTimeMillis, jCurrentTimeMillis + j4, strB2, rVar4.d(h.Companion.serializer(), hVarN2));
                        screenshotQueueRepository$enqueue$1.f63155a = null;
                        screenshotQueueRepository$enqueue$1.b = null;
                        screenshotQueueRepository$enqueue$1.f63156c = null;
                        screenshotQueueRepository$enqueue$1.f63157d = file;
                        screenshotQueueRepository$enqueue$1.f63158e = dVar;
                        screenshotQueueRepository$enqueue$1.f63160g = j4;
                        screenshotQueueRepository$enqueue$1.f63161h = jCurrentTimeMillis;
                        screenshotQueueRepository$enqueue$1.f63164k = 3;
                        objF = androidx.room.util.a.f(cVar.f63195a, screenshotQueueRepository$enqueue$1, new in.swiggy.android.orderdetails.viewmodel.account.c(8, cVar, dVar), false, true);
                        if (objF != coroutineSingletons) {
                            dVar2 = dVar;
                            objF2 = objF;
                            file3 = file;
                            j5 = jCurrentTimeMillis;
                            if (((Number) objF2).longValue() != -1) {
                                return new c(dVar2.f(), dVar2.e());
                            }
                            dVar3 = in.swiggy.android.commons.utils.e.f31962c;
                            screenshotQueueRepository$enqueue$2 = new ScreenshotQueueRepository$enqueue$2(this, file3, null);
                            screenshotQueueRepository$enqueue$1.f63155a = null;
                            screenshotQueueRepository$enqueue$1.b = null;
                            screenshotQueueRepository$enqueue$1.f63156c = null;
                            screenshotQueueRepository$enqueue$1.f63157d = file3;
                            screenshotQueueRepository$enqueue$1.f63158e = null;
                            screenshotQueueRepository$enqueue$1.f63160g = j4;
                            screenshotQueueRepository$enqueue$1.f63161h = j5;
                            screenshotQueueRepository$enqueue$1.f63164k = 4;
                            if (n.D(dVar3, screenshotQueueRepository$enqueue$2, screenshotQueueRepository$enqueue$1) == coroutineSingletons) {
                            }
                        }
                    }
                    return coroutineSingletons;
                }
                return aVar;
            } catch (CancellationException e6) {
                throw e6;
            }
        } catch (IOException e7) {
            return new b(FailureReason.STORAGE_WRITE_FAILED, e7);
        } catch (CancellationException e8) {
            throw e8;
        } catch (Exception e9) {
            return new b(FailureReason.UNKNOWN, e9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0130 A[PHI: r1 r2 r4 r5
  0x0130: PHI (r1v18 java.lang.Object) = (r1v17 java.lang.Object), (r1v1 java.lang.Object) binds: [B:41:0x012d, B:18:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x0130: PHI (r2v3 long) = (r2v2 long), (r2v6 long) binds: [B:41:0x012d, B:18:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x0130: PHI (r4v3 int) = (r4v2 int), (r4v5 int) binds: [B:41:0x012d, B:18:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x0130: PHI (r5v3 boolean) = (r5v2 boolean), (r5v5 boolean) binds: [B:41:0x012d, B:18:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x0149  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public final Object e(final int i2, final List list, ContinuationImpl continuationImpl, boolean z) {
        ScreenshotQueueRepository$markBatchFailed$1 screenshotQueueRepository$markBatchFailed$1;
        List list2;
        long j2;
        boolean z2;
        int i3;
        List list3;
        List list4;
        List list5;
        if (continuationImpl instanceof ScreenshotQueueRepository$markBatchFailed$1) {
            screenshotQueueRepository$markBatchFailed$1 = (ScreenshotQueueRepository$markBatchFailed$1) continuationImpl;
            int i4 = screenshotQueueRepository$markBatchFailed$1.f63176h;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                screenshotQueueRepository$markBatchFailed$1.f63176h = i4 - Integer.MIN_VALUE;
            } else {
                screenshotQueueRepository$markBatchFailed$1 = new ScreenshotQueueRepository$markBatchFailed$1(this, continuationImpl);
            }
        } else {
            screenshotQueueRepository$markBatchFailed$1 = new ScreenshotQueueRepository$markBatchFailed$1(this, continuationImpl);
        }
        ScreenshotQueueRepository$markBatchFailed$1 screenshotQueueRepository$markBatchFailed$2 = screenshotQueueRepository$markBatchFailed$1;
        Object objF = screenshotQueueRepository$markBatchFailed$2.f63174f;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = screenshotQueueRepository$markBatchFailed$2.f63176h;
        in.swiggy.android.screenshotcapture.internal.store.db.c cVar = this.f63220a;
        if (i5 != 0) {
            if (i5 == 1) {
                list3 = screenshotQueueRepository$markBatchFailed$2.f63170a;
                l.b(objF);
                return new Integer(list3.size());
            }
            if (i5 == 2) {
                j2 = screenshotQueueRepository$markBatchFailed$2.f63173e;
                i3 = screenshotQueueRepository$markBatchFailed$2.f63172d;
                z2 = screenshotQueueRepository$markBatchFailed$2.f63171c;
                list2 = screenshotQueueRepository$markBatchFailed$2.f63170a;
                l.b(objF);
                screenshotQueueRepository$markBatchFailed$2.f63170a = null;
                screenshotQueueRepository$markBatchFailed$2.f63171c = z2;
                screenshotQueueRepository$markBatchFailed$2.f63172d = i3;
                screenshotQueueRepository$markBatchFailed$2.f63173e = j2;
                screenshotQueueRepository$markBatchFailed$2.f63176h = 3;
                cVar.getClass();
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT id FROM screenshot_queue WHERE id IN (");
                int size = list2.size();
                coil3.svg.internal.a.f(size, sb);
                sb.append(") AND state = ");
                sb.append("?");
                objF = androidx.room.util.a.f(cVar.f63195a, screenshotQueueRepository$markBatchFailed$2, new g2(sb.toString(), list2, size, 13), true, false);
                if (objF != obj) {
                    list4 = (List) objF;
                    screenshotQueueRepository$markBatchFailed$2.f63170a = null;
                    screenshotQueueRepository$markBatchFailed$2.b = list4;
                    screenshotQueueRepository$markBatchFailed$2.f63171c = z2;
                    screenshotQueueRepository$markBatchFailed$2.f63172d = i3;
                    screenshotQueueRepository$markBatchFailed$2.f63173e = j2;
                    screenshotQueueRepository$markBatchFailed$2.f63176h = 4;
                    if (b(list4, screenshotQueueRepository$markBatchFailed$2) != obj) {
                        list5 = list4;
                    }
                }
                return obj;
            }
            if (i5 == 3) {
                j2 = screenshotQueueRepository$markBatchFailed$2.f63173e;
                i3 = screenshotQueueRepository$markBatchFailed$2.f63172d;
                z2 = screenshotQueueRepository$markBatchFailed$2.f63171c;
                List list6 = screenshotQueueRepository$markBatchFailed$2.f63170a;
                l.b(objF);
                list4 = (List) objF;
                screenshotQueueRepository$markBatchFailed$2.f63170a = null;
                screenshotQueueRepository$markBatchFailed$2.b = list4;
                screenshotQueueRepository$markBatchFailed$2.f63171c = z2;
                screenshotQueueRepository$markBatchFailed$2.f63172d = i3;
                screenshotQueueRepository$markBatchFailed$2.f63173e = j2;
                screenshotQueueRepository$markBatchFailed$2.f63176h = 4;
                if (b(list4, screenshotQueueRepository$markBatchFailed$2) != obj) {
                    list5 = list4;
                }
                return obj;
            }
            if (i5 != 4) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list5 = screenshotQueueRepository$markBatchFailed$2.b;
            List list7 = screenshotQueueRepository$markBatchFailed$2.f63170a;
            l.b(objF);
            return new Integer(list5.size());
        }
        l.b(objF);
        if (list.isEmpty()) {
            return new Integer(0);
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (z) {
            screenshotQueueRepository$markBatchFailed$2.f63170a = list;
            screenshotQueueRepository$markBatchFailed$2.f63171c = z;
            screenshotQueueRepository$markBatchFailed$2.f63172d = i2;
            screenshotQueueRepository$markBatchFailed$2.f63173e = jCurrentTimeMillis;
            screenshotQueueRepository$markBatchFailed$2.f63176h = 2;
            cVar.getClass();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("UPDATE screenshot_queue SET state = CASE WHEN attemptCount + 1 >= ? THEN ? ELSE ? END, attemptCount = attemptCount + 1, updatedAtMs = ? WHERE id IN (");
            coil3.svg.internal.a.f(list.size(), sb2);
            sb2.append(")");
            final String string = sb2.toString();
            Object objF2 = androidx.room.util.a.f(cVar.f63195a, screenshotQueueRepository$markBatchFailed$2, new Function1() { // from class: in.swiggy.android.screenshotcapture.internal.store.db.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) throws Exception {
                    int i6 = i2;
                    long j3 = jCurrentTimeMillis;
                    List list8 = list;
                    androidx.sqlite.a aVar = (androidx.sqlite.a) obj2;
                    aVar.getClass();
                    androidx.sqlite.c cVarU1 = aVar.u1(string);
                    try {
                        cVarU1.b(1, i6);
                        cVarU1.y(2, "FAILED");
                        cVarU1.y(3, "PENDING");
                        cVarU1.b(4, j3);
                        Iterator it = list8.iterator();
                        int i7 = 5;
                        while (it.hasNext()) {
                            cVarU1.y(i7, (String) it.next());
                            i7++;
                        }
                        cVarU1.s1();
                        return Unit.f87273a;
                    } finally {
                        cVarU1.close();
                    }
                }
            }, false, true);
            if (objF2 != obj) {
                objF2 = Unit.f87273a;
            }
            if (objF2 != obj) {
                list2 = list;
                j2 = jCurrentTimeMillis;
                z2 = z;
                i3 = i2;
                screenshotQueueRepository$markBatchFailed$2.f63170a = null;
                screenshotQueueRepository$markBatchFailed$2.f63171c = z2;
                screenshotQueueRepository$markBatchFailed$2.f63172d = i3;
                screenshotQueueRepository$markBatchFailed$2.f63173e = j2;
                screenshotQueueRepository$markBatchFailed$2.f63176h = 3;
                cVar.getClass();
                StringBuilder sb3 = new StringBuilder();
                sb3.append("SELECT id FROM screenshot_queue WHERE id IN (");
                int size2 = list2.size();
                coil3.svg.internal.a.f(size2, sb3);
                sb3.append(") AND state = ");
                sb3.append("?");
                objF = androidx.room.util.a.f(cVar.f63195a, screenshotQueueRepository$markBatchFailed$2, new g2(sb3.toString(), list2, size2, 13), true, false);
                if (objF != obj) {
                    list4 = (List) objF;
                    screenshotQueueRepository$markBatchFailed$2.f63170a = null;
                    screenshotQueueRepository$markBatchFailed$2.b = list4;
                    screenshotQueueRepository$markBatchFailed$2.f63171c = z2;
                    screenshotQueueRepository$markBatchFailed$2.f63172d = i3;
                    screenshotQueueRepository$markBatchFailed$2.f63173e = j2;
                    screenshotQueueRepository$markBatchFailed$2.f63176h = 4;
                    if (b(list4, screenshotQueueRepository$markBatchFailed$2) != obj) {
                        list5 = list4;
                        return new Integer(list5.size());
                    }
                }
            }
        } else {
            screenshotQueueRepository$markBatchFailed$2.f63170a = list;
            screenshotQueueRepository$markBatchFailed$2.f63171c = z;
            screenshotQueueRepository$markBatchFailed$2.f63172d = i2;
            screenshotQueueRepository$markBatchFailed$2.f63173e = jCurrentTimeMillis;
            screenshotQueueRepository$markBatchFailed$2.f63176h = 1;
            if (b(list, screenshotQueueRepository$markBatchFailed$2) != obj) {
                list3 = list;
                return new Integer(list3.size());
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Serializable f(int i2, ContinuationImpl continuationImpl) {
        ScreenshotQueueRepository$pendingBatch$1 screenshotQueueRepository$pendingBatch$1;
        Object objB;
        if (continuationImpl instanceof ScreenshotQueueRepository$pendingBatch$1) {
            screenshotQueueRepository$pendingBatch$1 = (ScreenshotQueueRepository$pendingBatch$1) continuationImpl;
            int i3 = screenshotQueueRepository$pendingBatch$1.f63178c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                screenshotQueueRepository$pendingBatch$1.f63178c = i3 - Integer.MIN_VALUE;
            } else {
                screenshotQueueRepository$pendingBatch$1 = new ScreenshotQueueRepository$pendingBatch$1(this, continuationImpl);
            }
        } else {
            screenshotQueueRepository$pendingBatch$1 = new ScreenshotQueueRepository$pendingBatch$1(this, continuationImpl);
        }
        Object objF = screenshotQueueRepository$pendingBatch$1.f63177a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = screenshotQueueRepository$pendingBatch$1.f63178c;
        if (i4 == 0) {
            l.b(objF);
            screenshotQueueRepository$pendingBatch$1.f63178c = 1;
            objF = androidx.room.util.a.f(this.f63220a.f63195a, screenshotQueueRepository$pendingBatch$1, new in.swiggy.android.cappingsdk.data.dao.b(i2, 7), true, false);
            if (objF == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objF);
        }
        Iterable<in.swiggy.android.screenshotcapture.internal.store.db.d> iterable = (Iterable) objF;
        ArrayList arrayList = new ArrayList(b0.q(iterable, 10));
        for (in.swiggy.android.screenshotcapture.internal.store.db.d dVar : iterable) {
            String strF = dVar.f();
            String strD = dVar.d();
            long jE = dVar.e();
            String strH = dVar.h();
            u uVar = ScreenshotState.Companion;
            String strJ = dVar.j();
            uVar.getClass();
            ScreenshotState screenshotStateA = u.a(strJ);
            int iA = dVar.a();
            long jB = dVar.b();
            r rVar = in.swiggy.android.commons.utils.t.f32023a;
            String strG = dVar.g();
            if (strG == null || StringsKt.T(strG)) {
                objB = null;
            } else {
                try {
                    r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                    rVar2.getClass();
                    objB = rVar2.b(strG, h.Companion.serializer());
                } catch (Throwable th) {
                    w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
                    objB = null;
                }
            }
            h hVar = (h) objB;
            arrayList.add(new k(strF, strD, jE, strH, screenshotStateA, iA, jB, hVar != null ? com.bumptech.glide.f.M(hVar) : com.bumptech.glide.f.M(new h(dVar.f()))));
        }
        return arrayList;
    }

    public final Object g(ContinuationImpl continuationImpl) {
        return androidx.room.util.a.f(this.f63220a.f63195a, continuationImpl, new in.swiggy.android.referral.c(6), true, false);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a8 A[LOOP:0: B:30:0x00a2->B:32:0x00a8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object h(long j2, ContinuationImpl continuationImpl) throws Throwable {
        ScreenshotQueueRepository$purgeExpired$1 screenshotQueueRepository$purgeExpired$1;
        long j3;
        List list;
        Iterator it;
        long jE;
        if (continuationImpl instanceof ScreenshotQueueRepository$purgeExpired$1) {
            screenshotQueueRepository$purgeExpired$1 = (ScreenshotQueueRepository$purgeExpired$1) continuationImpl;
            int i2 = screenshotQueueRepository$purgeExpired$1.f63182e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                screenshotQueueRepository$purgeExpired$1.f63182e = i2 - Integer.MIN_VALUE;
            } else {
                screenshotQueueRepository$purgeExpired$1 = new ScreenshotQueueRepository$purgeExpired$1(this, continuationImpl);
            }
        } else {
            screenshotQueueRepository$purgeExpired$1 = new ScreenshotQueueRepository$purgeExpired$1(this, continuationImpl);
        }
        ScreenshotQueueRepository$purgeExpired$1 screenshotQueueRepository$purgeExpired$2 = screenshotQueueRepository$purgeExpired$1;
        Object objF = screenshotQueueRepository$purgeExpired$2.f63180c;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = screenshotQueueRepository$purgeExpired$2.f63182e;
        if (i3 == 0) {
            l.b(objF);
            long j4 = j2 - PayloadController.PAYLOAD_REQUEUE_PERIOD_MS;
            screenshotQueueRepository$purgeExpired$2.f63179a = j2;
            screenshotQueueRepository$purgeExpired$2.f63182e = 1;
            objF = androidx.room.util.a.f(this.f63220a.f63195a, screenshotQueueRepository$purgeExpired$2, new k7(1, j2, j4), true, false);
            if (objF != obj) {
                j3 = j2;
            }
            return obj;
        }
        if (i3 == 1) {
            j3 = screenshotQueueRepository$purgeExpired$2.f63179a;
            l.b(objF);
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = screenshotQueueRepository$purgeExpired$2.b;
            l.b(objF);
        }
        int size = list.size();
        it = list.iterator();
        jE = 0;
        while (it.hasNext()) {
            jE += ((in.swiggy.android.screenshotcapture.internal.store.db.d) it.next()).e();
        }
        return new e(size, jE);
        List list2 = (List) objF;
        List list3 = list2;
        ArrayList arrayList = new ArrayList(b0.q(list3, 10));
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            arrayList.add(((in.swiggy.android.screenshotcapture.internal.store.db.d) it2.next()).f());
        }
        screenshotQueueRepository$purgeExpired$2.b = list2;
        screenshotQueueRepository$purgeExpired$2.f63179a = j3;
        screenshotQueueRepository$purgeExpired$2.f63182e = 2;
        if (b(arrayList, screenshotQueueRepository$purgeExpired$2) != obj) {
            list = list2;
            int size2 = list.size();
            it = list.iterator();
            jE = 0;
            while (it.hasNext()) {
                jE += ((in.swiggy.android.screenshotcapture.internal.store.db.d) it.next()).e();
            }
            return new e(size2, jE);
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(ContinuationImpl continuationImpl) throws Throwable {
        ScreenshotQueueRepository$purgeOrphanFiles$1 screenshotQueueRepository$purgeOrphanFiles$1;
        if (continuationImpl instanceof ScreenshotQueueRepository$purgeOrphanFiles$1) {
            screenshotQueueRepository$purgeOrphanFiles$1 = (ScreenshotQueueRepository$purgeOrphanFiles$1) continuationImpl;
            int i2 = screenshotQueueRepository$purgeOrphanFiles$1.f63184c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                screenshotQueueRepository$purgeOrphanFiles$1.f63184c = i2 - Integer.MIN_VALUE;
            } else {
                screenshotQueueRepository$purgeOrphanFiles$1 = new ScreenshotQueueRepository$purgeOrphanFiles$1(this, continuationImpl);
            }
        } else {
            screenshotQueueRepository$purgeOrphanFiles$1 = new ScreenshotQueueRepository$purgeOrphanFiles$1(this, continuationImpl);
        }
        Object objF = screenshotQueueRepository$purgeOrphanFiles$1.f63183a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = screenshotQueueRepository$purgeOrphanFiles$1.f63184c;
        if (i3 == 0) {
            l.b(objF);
            screenshotQueueRepository$purgeOrphanFiles$1.f63184c = 1;
            objF = androidx.room.util.a.f(this.f63220a.f63195a, screenshotQueueRepository$purgeOrphanFiles$1, new t(13), true, false);
            if (objF != coroutineSingletons) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                l.b(objF);
                return objF;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(objF);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = ((Iterable) objF).iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((in.swiggy.android.screenshotcapture.internal.store.db.d) it.next()).d());
        }
        kotlinx.coroutines.scheduling.d dVar = in.swiggy.android.commons.utils.e.f31962c;
        ScreenshotQueueRepository$purgeOrphanFiles$2 screenshotQueueRepository$purgeOrphanFiles$2 = new ScreenshotQueueRepository$purgeOrphanFiles$2(this, linkedHashSet, null);
        screenshotQueueRepository$purgeOrphanFiles$1.f63184c = 2;
        Object objD = n.D(dVar, screenshotQueueRepository$purgeOrphanFiles$2, screenshotQueueRepository$purgeOrphanFiles$1);
        return objD == coroutineSingletons ? coroutineSingletons : objD;
    }
}
