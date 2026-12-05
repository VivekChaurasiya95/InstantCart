package androidx.compose.ui.graphics.layer;

import android.app.Dialog;
import android.app.job.JobInfo;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.icu.text.DecimalFormatSymbols;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.ResourceBusyException;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.text.PrecomputedText;
import android.util.Base64;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.v;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import com.bureau.devicefingerprint.datacollectors.DrmSignalReport;
import com.bureau.devicefingerprint.datacollectors.MediaDrmInfo;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.w;
import in.swiggy.android.dls.theme.ThemeType;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m {
    public static void a(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        imageDecoder.getClass();
        imageInfo.getClass();
        source.getClass();
        imageDecoder.setAllocator(1);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0232  */
    /* JADX WARN: Code duplicated, block: B:106:0x0248  */
    /* JADX WARN: Code duplicated, block: B:114:0x0272  */
    /* JADX WARN: Code duplicated, block: B:117:0x0288  */
    /* JADX WARN: Code duplicated, block: B:125:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:128:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:132:0x02db A[Catch: all -> 0x02e0, TryCatch #0 {all -> 0x02e0, blocks: (B:130:0x02d5, B:132:0x02db, B:136:0x02e3), top: B:168:0x02d5 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:141:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:144:0x0303  */
    /* JADX WARN: Code duplicated, block: B:148:0x031d A[Catch: all -> 0x0322, TryCatch #2 {all -> 0x0322, blocks: (B:146:0x0317, B:148:0x031d, B:152:0x0325), top: B:172:0x0317 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0324  */
    /* JADX WARN: Code duplicated, block: B:157:0x0338  */
    /* JADX WARN: Code duplicated, block: B:160:0x0345  */
    /* JADX WARN: Code duplicated, block: B:161:0x0348  */
    /* JADX WARN: Code duplicated, block: B:164:0x035f  */
    /* JADX WARN: Code duplicated, block: B:165:0x0363  */
    /* JADX WARN: Code duplicated, block: B:56:0x0143  */
    /* JADX WARN: Code duplicated, block: B:58:0x0147  */
    /* JADX WARN: Code duplicated, block: B:60:0x0151  */
    /* JADX WARN: Code duplicated, block: B:62:0x0155  */
    /* JADX WARN: Code duplicated, block: B:63:0x015c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0164  */
    /* JADX WARN: Code duplicated, block: B:66:0x0167  */
    /* JADX WARN: Code duplicated, block: B:70:0x0174 A[Catch: all -> 0x01a7, TryCatch #8 {all -> 0x01a7, blocks: (B:68:0x016e, B:70:0x0174, B:71:0x0192, B:73:0x0198, B:76:0x01a9), top: B:184:0x016e }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0198 A[Catch: all -> 0x01a7, LOOP:0: B:71:0x0192->B:73:0x0198, LOOP_END, TryCatch #8 {all -> 0x01a7, blocks: (B:68:0x016e, B:70:0x0174, B:71:0x0192, B:73:0x0198, B:76:0x01a9), top: B:184:0x016e }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01a9 A[Catch: all -> 0x01a7, TRY_LEAVE, TryCatch #8 {all -> 0x01a7, blocks: (B:68:0x016e, B:70:0x0174, B:71:0x0192, B:73:0x0198, B:76:0x01a9), top: B:184:0x016e }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:95:0x0208  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r5v4, types: [kotlin.Result$Failure] */
    /* JADX WARN: Type inference failed for: r5v40, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    public static DrmSignalReport b(MediaDrm mediaDrm) {
        Ref$IntRef ref$IntRef;
        Integer num;
        long j2;
        long j3;
        Object failure;
        long j4;
        Throwable thA;
        ?? failure2;
        Throwable thA2;
        EmptyList emptyList;
        boolean z;
        ?? r5;
        Object failure3;
        Throwable thA3;
        String string;
        Object failure4;
        Throwable thA4;
        String string2;
        Object failure5;
        Throwable thA5;
        String string3;
        Object failure6;
        Throwable thA6;
        String string4;
        Object failure7;
        Throwable thA7;
        Object failure8;
        Throwable thA8;
        Object obj;
        int maxHdcpLevel;
        int connectedHdcpLevel;
        Iterator it;
        boolean z2;
        String message;
        String str;
        Object failure9;
        long j5;
        Object failure10;
        int securityLevel;
        ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        ref$IntRef2.f87427a = -1;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.f87429a = p0.c();
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef5 = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef6 = new Ref$ObjectRef();
        Ref$IntRef ref$IntRef3 = new Ref$IntRef();
        Ref$IntRef ref$IntRef4 = new Ref$IntRef();
        mediaDrm.setOnEventListener(new MediaDrm.OnEventListener() { // from class: q0
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm2, byte[] bArr, int i2, int i3, byte[] bArr2) {
                Deobfuscator$devicefingerprint$Release.getString(-31771723683203L);
                Deobfuscator$devicefingerprint$Release.getString(-31849033094531L);
                mediaDrm2.getClass();
                arrayList2.add(String.valueOf(i2));
            }
        });
        long jCurrentTimeMillis = -1;
        try {
            kotlin.k kVar = Result.b;
            byte[] bArrOpenSession = mediaDrm.openSession();
            Deobfuscator$devicefingerprint$Release.getString(-31307867215235L);
            bArrOpenSession.getClass();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            try {
                num = -1;
                if (Build.VERSION.SDK_INT >= 28) {
                    try {
                        securityLevel = mediaDrm.getSecurityLevel(bArrOpenSession);
                    } catch (Throwable th) {
                        th = th;
                        try {
                            kotlin.k kVar2 = Result.b;
                            failure9 = new Result.Failure(th);
                        } catch (Throwable th2) {
                            th = th2;
                            ref$IntRef = ref$IntRef4;
                            j2 = -1;
                            kotlin.k kVar3 = Result.b;
                            j3 = j2;
                            failure = new Result.Failure(th);
                            j4 = jCurrentTimeMillis;
                            thA = Result.a(failure);
                            if (thA != null) {
                                if (thA instanceof NotProvisionedException) {
                                    message = thA.getMessage();
                                    str = "Provisioning required: ";
                                } else if (thA instanceof ResourceBusyException) {
                                    message = thA.getMessage();
                                    str = "Resource busy: ";
                                } else {
                                    z2 = thA instanceof MediaDrmException;
                                    message = thA.getMessage();
                                    if (z2) {
                                        str = "MediaDrm exception: ";
                                    } else {
                                        str = "Other error: ";
                                    }
                                }
                                com.google.android.gms.internal.ads.a.v(str, message, arrayList);
                            }
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            if (Build.VERSION.SDK_INT >= 28) {
                                List<byte[]> secureStopIds = mediaDrm.getSecureStopIds();
                                Deobfuscator$devicefingerprint$Release.getString(-31514025645443L);
                                secureStopIds.getClass();
                                failure2 = new ArrayList(b0.q(secureStopIds, 10));
                                it = secureStopIds.iterator();
                                while (it.hasNext()) {
                                    failure2.add(Base64.encodeToString((byte[]) it.next(), 2));
                                }
                            } else {
                                failure2 = EmptyList.f87280a;
                            }
                            thA2 = Result.a(failure2);
                            if (thA2 != null) {
                                com.google.android.gms.internal.ads.a.v("Failed to get secure stop IDs: ", thA2.getMessage(), arrayList);
                            }
                            emptyList = EmptyList.f87280a;
                            z = failure2 instanceof Result.Failure;
                            r5 = failure2;
                            if (z) {
                                r5 = emptyList;
                            }
                            ref$ObjectRef2.f87429a = r5;
                            long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                            long jCurrentTimeMillis5 = System.currentTimeMillis();
                            failure3 = mediaDrm.getPropertyString(Deobfuscator$devicefingerprint$Release.getString(-31591335056771L));
                            thA3 = Result.a(failure3);
                            if (thA3 != null) {
                                com.google.android.gms.internal.ads.a.v("Failed to get plugin version: ", thA3.getMessage(), arrayList);
                            }
                            string = Deobfuscator$devicefingerprint$Release.getString(-31625694795139L);
                            if (failure3 instanceof Result.Failure) {
                                failure3 = string;
                            }
                            ref$ObjectRef3.f87429a = failure3;
                            long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis5;
                            long jCurrentTimeMillis7 = System.currentTimeMillis();
                            failure4 = mediaDrm.getPropertyString(Deobfuscator$devicefingerprint$Release.getString(-31629989762435L));
                            thA4 = Result.a(failure4);
                            if (thA4 != null) {
                                com.google.android.gms.internal.ads.a.v("Failed to get plugin vendor: ", thA4.getMessage(), arrayList);
                            }
                            string2 = Deobfuscator$devicefingerprint$Release.getString(-31660054533507L);
                            if (failure4 instanceof Result.Failure) {
                                failure4 = string2;
                            }
                            ref$ObjectRef4.f87429a = failure4;
                            long jCurrentTimeMillis8 = System.currentTimeMillis() - jCurrentTimeMillis7;
                            long jCurrentTimeMillis9 = System.currentTimeMillis();
                            failure5 = mediaDrm.getPropertyString(Deobfuscator$devicefingerprint$Release.getString(-31664349500803L));
                            thA5 = Result.a(failure5);
                            if (thA5 != null) {
                                com.google.android.gms.internal.ads.a.v("Failed to get plugin description: ", thA5.getMessage(), arrayList);
                            }
                            string3 = Deobfuscator$devicefingerprint$Release.getString(-31715889108355L);
                            if (failure5 instanceof Result.Failure) {
                                failure5 = string3;
                            }
                            ref$ObjectRef5.f87429a = failure5;
                            long jCurrentTimeMillis10 = System.currentTimeMillis() - jCurrentTimeMillis9;
                            long jCurrentTimeMillis11 = System.currentTimeMillis();
                            failure6 = mediaDrm.getPropertyString(Deobfuscator$devicefingerprint$Release.getString(-31720184075651L));
                            thA6 = Result.a(failure6);
                            if (thA6 != null) {
                                com.google.android.gms.internal.ads.a.v("Failed to get supported algorithms: ", thA6.getMessage(), arrayList);
                            }
                            string4 = Deobfuscator$devicefingerprint$Release.getString(-31767428715907L);
                            if (failure6 instanceof Result.Failure) {
                                failure6 = string4;
                            }
                            ref$ObjectRef6.f87429a = failure6;
                            long jCurrentTimeMillis12 = System.currentTimeMillis() - jCurrentTimeMillis11;
                            long jCurrentTimeMillis13 = System.currentTimeMillis();
                            if (Build.VERSION.SDK_INT >= 28) {
                                connectedHdcpLevel = mediaDrm.getConnectedHdcpLevel();
                            } else {
                                connectedHdcpLevel = -1;
                            }
                            failure7 = Integer.valueOf(connectedHdcpLevel);
                            thA7 = Result.a(failure7);
                            if (thA7 != null) {
                                com.google.android.gms.internal.ads.a.v("Failed to get connected HDCP level: ", thA7.getMessage(), arrayList);
                            }
                            if (failure7 instanceof Result.Failure) {
                                failure7 = num;
                            }
                            ref$IntRef3.f87427a = ((Number) failure7).intValue();
                            long jCurrentTimeMillis14 = System.currentTimeMillis() - jCurrentTimeMillis13;
                            long jCurrentTimeMillis15 = System.currentTimeMillis();
                            if (Build.VERSION.SDK_INT >= 28) {
                                maxHdcpLevel = mediaDrm.getMaxHdcpLevel();
                            } else {
                                maxHdcpLevel = -1;
                            }
                            failure8 = Integer.valueOf(maxHdcpLevel);
                            thA8 = Result.a(failure8);
                            if (thA8 != null) {
                                com.google.android.gms.internal.ads.a.v("Failed to get max HDCP level: ", thA8.getMessage(), arrayList);
                            }
                            if (failure8 instanceof Result.Failure) {
                                obj = num;
                            } else {
                                obj = failure8;
                            }
                            Ref$IntRef ref$IntRef5 = ref$IntRef;
                            ref$IntRef5.f87427a = ((Number) obj).intValue();
                            long jCurrentTimeMillis16 = System.currentTimeMillis() - jCurrentTimeMillis15;
                            if (Build.VERSION.SDK_INT >= 28) {
                                mediaDrm.release();
                            } else {
                                mediaDrm.release();
                            }
                            return new DrmSignalReport((String) ref$ObjectRef3.f87429a, jCurrentTimeMillis6, (String) ref$ObjectRef4.f87429a, jCurrentTimeMillis8, (String) ref$ObjectRef5.f87429a, jCurrentTimeMillis10, (String) ref$ObjectRef6.f87429a, jCurrentTimeMillis12, ref$IntRef3.f87427a, jCurrentTimeMillis14, ref$IntRef5.f87427a, jCurrentTimeMillis16, ref$IntRef2.f87427a, j4, (Map) ref$ObjectRef.f87429a, j3, (List) ref$ObjectRef2.f87429a, jCurrentTimeMillis4, CollectionsKt.E0(arrayList2), CollectionsKt.E0(arrayList));
                        }
                    }
                } else {
                    securityLevel = -1;
                }
                failure9 = Integer.valueOf(securityLevel);
            } catch (Throwable th3) {
                th = th3;
                num = -1;
            }
            Throwable thA9 = Result.a(failure9);
            if (thA9 != null) {
                ref$IntRef = ref$IntRef4;
                try {
                    arrayList.add("Failed to get session security level: " + thA9.getMessage());
                } catch (Throwable th4) {
                    th = th4;
                    j2 = -1;
                    kotlin.k kVar4 = Result.b;
                    j3 = j2;
                    failure = new Result.Failure(th);
                    j4 = jCurrentTimeMillis;
                    thA = Result.a(failure);
                    if (thA != null) {
                        if (thA instanceof NotProvisionedException) {
                            message = thA.getMessage();
                            str = "Provisioning required: ";
                        } else if (thA instanceof ResourceBusyException) {
                            message = thA.getMessage();
                            str = "Resource busy: ";
                        } else {
                            z2 = thA instanceof MediaDrmException;
                            message = thA.getMessage();
                            if (z2) {
                                str = "MediaDrm exception: ";
                            } else {
                                str = "Other error: ";
                            }
                        }
                        com.google.android.gms.internal.ads.a.v(str, message, arrayList);
                    }
                    long jCurrentTimeMillis17 = System.currentTimeMillis();
                    if (Build.VERSION.SDK_INT >= 28) {
                        List<byte[]> secureStopIds2 = mediaDrm.getSecureStopIds();
                        Deobfuscator$devicefingerprint$Release.getString(-31514025645443L);
                        secureStopIds2.getClass();
                        failure2 = new ArrayList(b0.q(secureStopIds2, 10));
                        it = secureStopIds2.iterator();
                        while (it.hasNext()) {
                            failure2.add(Base64.encodeToString((byte[]) it.next(), 2));
                        }
                    } else {
                        failure2 = EmptyList.f87280a;
                    }
                    thA2 = Result.a(failure2);
                    if (thA2 != null) {
                        com.google.android.gms.internal.ads.a.v("Failed to get secure stop IDs: ", thA2.getMessage(), arrayList);
                    }
                    emptyList = EmptyList.f87280a;
                    z = failure2 instanceof Result.Failure;
                    r5 = failure2;
                    if (z) {
                        r5 = emptyList;
                    }
                    ref$ObjectRef2.f87429a = r5;
                    long jCurrentTimeMillis18 = System.currentTimeMillis() - jCurrentTimeMillis17;
                    long jCurrentTimeMillis19 = System.currentTimeMillis();
                    failure3 = mediaDrm.getPropertyString(Deobfuscator$devicefingerprint$Release.getString(-31591335056771L));
                    thA3 = Result.a(failure3);
                    if (thA3 != null) {
                        com.google.android.gms.internal.ads.a.v("Failed to get plugin version: ", thA3.getMessage(), arrayList);
                    }
                    string = Deobfuscator$devicefingerprint$Release.getString(-31625694795139L);
                    if (failure3 instanceof Result.Failure) {
                        failure3 = string;
                    }
                    ref$ObjectRef3.f87429a = failure3;
                    long jCurrentTimeMillis20 = System.currentTimeMillis() - jCurrentTimeMillis19;
                    long jCurrentTimeMillis21 = System.currentTimeMillis();
                    failure4 = mediaDrm.getPropertyString(Deobfuscator$devicefingerprint$Release.getString(-31629989762435L));
                    thA4 = Result.a(failure4);
                    if (thA4 != null) {
                        com.google.android.gms.internal.ads.a.v("Failed to get plugin vendor: ", thA4.getMessage(), arrayList);
                    }
                    string2 = Deobfuscator$devicefingerprint$Release.getString(-31660054533507L);
                    if (failure4 instanceof Result.Failure) {
                        failure4 = string2;
                    }
                    ref$ObjectRef4.f87429a = failure4;
                    long jCurrentTimeMillis22 = System.currentTimeMillis() - jCurrentTimeMillis21;
                    long jCurrentTimeMillis23 = System.currentTimeMillis();
                    failure5 = mediaDrm.getPropertyString(Deobfuscator$devicefingerprint$Release.getString(-31664349500803L));
                    thA5 = Result.a(failure5);
                    if (thA5 != null) {
                        com.google.android.gms.internal.ads.a.v("Failed to get plugin description: ", thA5.getMessage(), arrayList);
                    }
                    string3 = Deobfuscator$devicefingerprint$Release.getString(-31715889108355L);
                    if (failure5 instanceof Result.Failure) {
                        failure5 = string3;
                    }
                    ref$ObjectRef5.f87429a = failure5;
                    long jCurrentTimeMillis110 = System.currentTimeMillis() - jCurrentTimeMillis23;
                    long jCurrentTimeMillis111 = System.currentTimeMillis();
                    failure6 = mediaDrm.getPropertyString(Deobfuscator$devicefingerprint$Release.getString(-31720184075651L));
                    thA6 = Result.a(failure6);
                    if (thA6 != null) {
                        com.google.android.gms.internal.ads.a.v("Failed to get supported algorithms: ", thA6.getMessage(), arrayList);
                    }
                    string4 = Deobfuscator$devicefingerprint$Release.getString(-31767428715907L);
                    if (failure6 instanceof Result.Failure) {
                        failure6 = string4;
                    }
                    ref$ObjectRef6.f87429a = failure6;
                    long jCurrentTimeMillis112 = System.currentTimeMillis() - jCurrentTimeMillis111;
                    long jCurrentTimeMillis113 = System.currentTimeMillis();
                    if (Build.VERSION.SDK_INT >= 28) {
                        connectedHdcpLevel = mediaDrm.getConnectedHdcpLevel();
                    } else {
                        connectedHdcpLevel = -1;
                    }
                    failure7 = Integer.valueOf(connectedHdcpLevel);
                    thA7 = Result.a(failure7);
                    if (thA7 != null) {
                        com.google.android.gms.internal.ads.a.v("Failed to get connected HDCP level: ", thA7.getMessage(), arrayList);
                    }
                    if (failure7 instanceof Result.Failure) {
                        failure7 = num;
                    }
                    ref$IntRef3.f87427a = ((Number) failure7).intValue();
                    long jCurrentTimeMillis114 = System.currentTimeMillis() - jCurrentTimeMillis113;
                    long jCurrentTimeMillis115 = System.currentTimeMillis();
                    if (Build.VERSION.SDK_INT >= 28) {
                        maxHdcpLevel = mediaDrm.getMaxHdcpLevel();
                    } else {
                        maxHdcpLevel = -1;
                    }
                    failure8 = Integer.valueOf(maxHdcpLevel);
                    thA8 = Result.a(failure8);
                    if (thA8 != null) {
                        com.google.android.gms.internal.ads.a.v("Failed to get max HDCP level: ", thA8.getMessage(), arrayList);
                    }
                    if (failure8 instanceof Result.Failure) {
                        obj = num;
                    } else {
                        obj = failure8;
                    }
                    Ref$IntRef ref$IntRef6 = ref$IntRef;
                    ref$IntRef6.f87427a = ((Number) obj).intValue();
                    long jCurrentTimeMillis116 = System.currentTimeMillis() - jCurrentTimeMillis115;
                    if (Build.VERSION.SDK_INT >= 28) {
                        mediaDrm.release();
                    } else {
                        mediaDrm.release();
                    }
                    return new DrmSignalReport((String) ref$ObjectRef3.f87429a, jCurrentTimeMillis20, (String) ref$ObjectRef4.f87429a, jCurrentTimeMillis22, (String) ref$ObjectRef5.f87429a, jCurrentTimeMillis110, (String) ref$ObjectRef6.f87429a, jCurrentTimeMillis112, ref$IntRef3.f87427a, jCurrentTimeMillis114, ref$IntRef6.f87427a, jCurrentTimeMillis116, ref$IntRef2.f87427a, j4, (Map) ref$ObjectRef.f87429a, j3, (List) ref$ObjectRef2.f87429a, jCurrentTimeMillis18, CollectionsKt.E0(arrayList2), CollectionsKt.E0(arrayList));
                }
            } else {
                ref$IntRef = ref$IntRef4;
            }
            if (failure9 instanceof Result.Failure) {
                failure9 = num;
            }
            ref$IntRef2.f87427a = ((Number) failure9).intValue();
            long jCurrentTimeMillis24 = System.currentTimeMillis() - jCurrentTimeMillis2;
            try {
                long jCurrentTimeMillis25 = System.currentTimeMillis();
                try {
                    HashMap<String, String> mapQueryKeyStatus = mediaDrm.queryKeyStatus(bArrOpenSession);
                    Deobfuscator$devicefingerprint$Release.getString(-31385176626563L);
                    mapQueryKeyStatus.getClass();
                    failure10 = p0.o(mapQueryKeyStatus);
                } catch (Throwable th5) {
                    kotlin.k kVar5 = Result.b;
                    failure10 = new Result.Failure(th5);
                }
                Throwable thA10 = Result.a(failure10);
                if (thA10 != null) {
                    j5 = jCurrentTimeMillis24;
                    try {
                        arrayList.add("Failed to query key status: " + thA10.getMessage());
                    } catch (Throwable th6) {
                        th = th6;
                        j2 = jCurrentTimeMillis;
                        jCurrentTimeMillis = j5;
                        kotlin.k kVar6 = Result.b;
                        j3 = j2;
                        failure = new Result.Failure(th);
                        j4 = jCurrentTimeMillis;
                    }
                } else {
                    j5 = jCurrentTimeMillis24;
                }
                Map mapC = p0.c();
                if (failure10 instanceof Result.Failure) {
                    failure10 = mapC;
                }
                ref$ObjectRef.f87429a = failure10;
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis25;
                mediaDrm.closeSession(bArrOpenSession);
                failure = Unit.f87273a;
                j3 = jCurrentTimeMillis;
                j4 = j5;
            } catch (Throwable th7) {
                th = th7;
                j5 = jCurrentTimeMillis24;
            }
        } catch (Throwable th8) {
            th = th8;
            ref$IntRef = ref$IntRef4;
            num = -1;
        }
        thA = Result.a(failure);
        if (thA != null) {
            if (thA instanceof NotProvisionedException) {
                message = thA.getMessage();
                str = "Provisioning required: ";
            } else if (thA instanceof ResourceBusyException) {
                message = thA.getMessage();
                str = "Resource busy: ";
            } else {
                z2 = thA instanceof MediaDrmException;
                message = thA.getMessage();
                if (z2) {
                    str = "MediaDrm exception: ";
                } else {
                    str = "Other error: ";
                }
            }
            com.google.android.gms.internal.ads.a.v(str, message, arrayList);
        }
        long jCurrentTimeMillis117 = System.currentTimeMillis();
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                List<byte[]> secureStopIds3 = mediaDrm.getSecureStopIds();
                Deobfuscator$devicefingerprint$Release.getString(-31514025645443L);
                secureStopIds3.getClass();
                failure2 = new ArrayList(b0.q(secureStopIds3, 10));
                it = secureStopIds3.iterator();
                while (it.hasNext()) {
                    failure2.add(Base64.encodeToString((byte[]) it.next(), 2));
                }
            } else {
                failure2 = EmptyList.f87280a;
            }
        } catch (Throwable th9) {
            kotlin.k kVar7 = Result.b;
            failure2 = new Result.Failure(th9);
        }
        thA2 = Result.a(failure2);
        if (thA2 != null) {
            com.google.android.gms.internal.ads.a.v("Failed to get secure stop IDs: ", thA2.getMessage(), arrayList);
        }
        emptyList = EmptyList.f87280a;
        z = failure2 instanceof Result.Failure;
        r5 = failure2;
        if (z) {
            r5 = emptyList;
        }
        ref$ObjectRef2.f87429a = r5;
        long jCurrentTimeMillis118 = System.currentTimeMillis() - jCurrentTimeMillis117;
        long jCurrentTimeMillis119 = System.currentTimeMillis();
        try {
            failure3 = mediaDrm.getPropertyString(Deobfuscator$devicefingerprint$Release.getString(-31591335056771L));
        } catch (Throwable th10) {
            kotlin.k kVar8 = Result.b;
            failure3 = new Result.Failure(th10);
        }
        thA3 = Result.a(failure3);
        if (thA3 != null) {
            com.google.android.gms.internal.ads.a.v("Failed to get plugin version: ", thA3.getMessage(), arrayList);
        }
        string = Deobfuscator$devicefingerprint$Release.getString(-31625694795139L);
        if (failure3 instanceof Result.Failure) {
            failure3 = string;
        }
        ref$ObjectRef3.f87429a = failure3;
        long jCurrentTimeMillis26 = System.currentTimeMillis() - jCurrentTimeMillis119;
        long jCurrentTimeMillis27 = System.currentTimeMillis();
        try {
            failure4 = mediaDrm.getPropertyString(Deobfuscator$devicefingerprint$Release.getString(-31629989762435L));
        } catch (Throwable th11) {
            kotlin.k kVar9 = Result.b;
            failure4 = new Result.Failure(th11);
        }
        thA4 = Result.a(failure4);
        if (thA4 != null) {
            com.google.android.gms.internal.ads.a.v("Failed to get plugin vendor: ", thA4.getMessage(), arrayList);
        }
        string2 = Deobfuscator$devicefingerprint$Release.getString(-31660054533507L);
        if (failure4 instanceof Result.Failure) {
            failure4 = string2;
        }
        ref$ObjectRef4.f87429a = failure4;
        long jCurrentTimeMillis28 = System.currentTimeMillis() - jCurrentTimeMillis27;
        long jCurrentTimeMillis29 = System.currentTimeMillis();
        try {
            failure5 = mediaDrm.getPropertyString(Deobfuscator$devicefingerprint$Release.getString(-31664349500803L));
        } catch (Throwable th12) {
            kotlin.k kVar10 = Result.b;
            failure5 = new Result.Failure(th12);
        }
        thA5 = Result.a(failure5);
        if (thA5 != null) {
            com.google.android.gms.internal.ads.a.v("Failed to get plugin description: ", thA5.getMessage(), arrayList);
        }
        string3 = Deobfuscator$devicefingerprint$Release.getString(-31715889108355L);
        if (failure5 instanceof Result.Failure) {
            failure5 = string3;
        }
        ref$ObjectRef5.f87429a = failure5;
        long jCurrentTimeMillis1110 = System.currentTimeMillis() - jCurrentTimeMillis29;
        long jCurrentTimeMillis1111 = System.currentTimeMillis();
        try {
            failure6 = mediaDrm.getPropertyString(Deobfuscator$devicefingerprint$Release.getString(-31720184075651L));
        } catch (Throwable th13) {
            kotlin.k kVar11 = Result.b;
            failure6 = new Result.Failure(th13);
        }
        thA6 = Result.a(failure6);
        if (thA6 != null) {
            com.google.android.gms.internal.ads.a.v("Failed to get supported algorithms: ", thA6.getMessage(), arrayList);
        }
        string4 = Deobfuscator$devicefingerprint$Release.getString(-31767428715907L);
        if (failure6 instanceof Result.Failure) {
            failure6 = string4;
        }
        ref$ObjectRef6.f87429a = failure6;
        long jCurrentTimeMillis1112 = System.currentTimeMillis() - jCurrentTimeMillis1111;
        long jCurrentTimeMillis1113 = System.currentTimeMillis();
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                connectedHdcpLevel = mediaDrm.getConnectedHdcpLevel();
            } else {
                connectedHdcpLevel = -1;
            }
            failure7 = Integer.valueOf(connectedHdcpLevel);
        } catch (Throwable th14) {
            kotlin.k kVar12 = Result.b;
            failure7 = new Result.Failure(th14);
        }
        thA7 = Result.a(failure7);
        if (thA7 != null) {
            com.google.android.gms.internal.ads.a.v("Failed to get connected HDCP level: ", thA7.getMessage(), arrayList);
        }
        if (failure7 instanceof Result.Failure) {
            failure7 = num;
        }
        ref$IntRef3.f87427a = ((Number) failure7).intValue();
        long jCurrentTimeMillis1114 = System.currentTimeMillis() - jCurrentTimeMillis1113;
        long jCurrentTimeMillis1115 = System.currentTimeMillis();
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                maxHdcpLevel = mediaDrm.getMaxHdcpLevel();
            } else {
                maxHdcpLevel = -1;
            }
            failure8 = Integer.valueOf(maxHdcpLevel);
        } catch (Throwable th15) {
            kotlin.k kVar13 = Result.b;
            failure8 = new Result.Failure(th15);
        }
        thA8 = Result.a(failure8);
        if (thA8 != null) {
            com.google.android.gms.internal.ads.a.v("Failed to get max HDCP level: ", thA8.getMessage(), arrayList);
        }
        if (failure8 instanceof Result.Failure) {
            obj = num;
        } else {
            obj = failure8;
        }
        Ref$IntRef ref$IntRef7 = ref$IntRef;
        ref$IntRef7.f87427a = ((Number) obj).intValue();
        long jCurrentTimeMillis1116 = System.currentTimeMillis() - jCurrentTimeMillis1115;
        if (Build.VERSION.SDK_INT >= 28) {
            mediaDrm.release();
        } else {
            mediaDrm.release();
        }
        return new DrmSignalReport((String) ref$ObjectRef3.f87429a, jCurrentTimeMillis26, (String) ref$ObjectRef4.f87429a, jCurrentTimeMillis28, (String) ref$ObjectRef5.f87429a, jCurrentTimeMillis1110, (String) ref$ObjectRef6.f87429a, jCurrentTimeMillis1112, ref$IntRef3.f87427a, jCurrentTimeMillis1114, ref$IntRef7.f87427a, jCurrentTimeMillis1116, ref$IntRef2.f87427a, j4, (Map) ref$ObjectRef.f87429a, j3, (List) ref$ObjectRef2.f87429a, jCurrentTimeMillis118, CollectionsKt.E0(arrayList2), CollectionsKt.E0(arrayList));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0086  */
    public static final MediaDrmInfo c() {
        Object failure;
        Object failure2;
        MediaDrm mediaDrm = new MediaDrm(new UUID(-1301668207276963122L, -6645017420763422227L));
        try {
            try {
                kotlin.k kVar = Result.b;
                byte[] propertyByteArray = mediaDrm.getPropertyByteArray(Deobfuscator$devicefingerprint$Release.getString(-30874075518339L));
                Deobfuscator$devicefingerprint$Release.getString(-30938500027779L);
                propertyByteArray.getClass();
                MessageDigest messageDigest = MessageDigest.getInstance(Deobfuscator$devicefingerprint$Release.getString(-31157543359875L));
                messageDigest.update(propertyByteArray);
                byte[] bArrDigest = messageDigest.digest();
                Deobfuscator$devicefingerprint$Release.getString(-31191903098243L);
                bArrDigest.getClass();
                failure = com.bureau.base.g.d(bArrDigest);
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            Object string = Deobfuscator$devicefingerprint$Release.getString(-31243442705795L);
            if (failure instanceof Result.Failure) {
                failure = string;
            }
            String str = (String) failure;
            Object obj = null;
            try {
                String propertyString = mediaDrm.getPropertyString(Deobfuscator$devicefingerprint$Release.getString(-31247737673091L));
                if (propertyString != null) {
                    boolean zT = StringsKt.T(propertyString);
                    failure2 = propertyString;
                    if (zT) {
                        failure2 = null;
                    }
                } else {
                    failure2 = null;
                }
            } catch (Throwable th2) {
                kotlin.k kVar3 = Result.b;
                failure2 = new Result.Failure(th2);
            }
            if (!(failure2 instanceof Result.Failure)) {
                obj = failure2;
            }
            MediaDrmInfo mediaDrmInfo = new MediaDrmInfo(str, (String) obj);
            try {
                if (Build.VERSION.SDK_INT >= 28) {
                    mediaDrm.release();
                } else {
                    mediaDrm.release();
                }
            } catch (Throwable th3) {
                kotlin.k kVar4 = Result.b;
                new Result.Failure(th3);
            }
            return mediaDrmInfo;
        } catch (Throwable th4) {
            try {
                kotlin.k kVar5 = Result.b;
                if (Build.VERSION.SDK_INT >= 28) {
                    mediaDrm.release();
                } else {
                    mediaDrm.release();
                }
            } catch (Throwable th5) {
                kotlin.k kVar6 = Result.b;
                new Result.Failure(th5);
            }
            throw th4;
        }
    }

    public static Pair d() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            MediaDrm mediaDrm = new MediaDrm(new UUID(-1301668207276963122L, -6645017420763422227L));
            DrmSignalReport drmSignalReportB = b(mediaDrm);
            if (Build.VERSION.SDK_INT >= 28) {
                mediaDrm.release();
            } else {
                mediaDrm.release();
            }
            return new Pair(drmSignalReportB, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return null;
        }
    }

    public static final DisplayCutout e(Display display) throws Exception {
        try {
            Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
            constructor.setAccessible(true);
            Object objNewInstance = constructor.newInstance(null);
            Method declaredMethod = display.getClass().getDeclaredMethod("getDisplayInfo", objNewInstance.getClass());
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(display, objNewInstance);
            Field declaredField = objNewInstance.getClass().getDeclaredField("displayCutout");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(objNewInstance);
            if (obj instanceof DisplayCutout) {
                return (DisplayCutout) obj;
            }
            return null;
        } catch (Exception e2) {
            if (!(e2 instanceof ClassNotFoundException) && !(e2 instanceof NoSuchMethodException) && !(e2 instanceof NoSuchFieldException) && !(e2 instanceof IllegalAccessException) && !(e2 instanceof InvocationTargetException) && !(e2 instanceof InstantiationException)) {
                throw e2;
            }
            androidx.window.layout.util.b.f12323a.getClass();
            Log.w(androidx.window.layout.util.a.b, e2);
            return null;
        }
    }

    public static String[] f(DecimalFormatSymbols decimalFormatSymbols) {
        return decimalFormatSymbols.getDigitStrings();
    }

    public static PrecomputedText.Params g(AppCompatTextView appCompatTextView) {
        return appCompatTextView.getTextMetricsParams();
    }

    public static final void h(Dialog dialog, ThemeType themeType) {
        com.facebook.appevents.cloudbridge.c m2Var;
        themeType.getClass();
        Window window = dialog.getWindow();
        if (window != null) {
            com.facebook.appevents.c.b0(window, false);
            if (Build.VERSION.SDK_INT >= 28) {
                window.setNavigationBarDividerColor(0);
            }
            v vVar = new v(window.getDecorView());
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 35) {
                m2Var = new o2(window, vVar);
            } else if (i2 >= 30) {
                m2Var = new n2(window, vVar);
            } else {
                m2Var = i2 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
            }
            if (themeType == ThemeType.DARK) {
                m2Var.Z(false);
                m2Var.Y(false);
                window.setStatusBarColor(0);
                window.setNavigationBarColor(-16777216);
                return;
            }
            m2Var.Z(true);
            m2Var.Y(true);
            window.setStatusBarColor(-1);
            window.setNavigationBarColor(-1);
        }
    }

    public static void i(View view) {
        view.resetPivot();
    }

    public static void j(TextView textView, int i2) {
        textView.setFirstBaselineToTopHeight(i2);
    }

    public static void k(View view, int i2) {
        view.setOutlineAmbientShadowColor(i2);
    }

    public static void l(View view, int i2) {
        view.setOutlineSpotShadowColor(i2);
    }

    public static final void m(JobInfo.Builder builder, NetworkRequest networkRequest) {
        builder.getClass();
        builder.setRequiredNetwork(networkRequest);
    }

    public static File n(Context context, Uri uri) throws IOException {
        long jAvailable;
        Bitmap bitmapDecodeBitmap;
        context.getClass();
        uri.getClass();
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream != null) {
            try {
                jAvailable = inputStreamOpenInputStream.available();
                inputStreamOpenInputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.facebook.appevents.c.j(inputStreamOpenInputStream, th);
                    throw th2;
                }
            }
        } else {
            jAvailable = -1;
        }
        LogInstrumentation.d("ImageUtils", "transcodeToJpeg: uri=" + uri + " scheme=" + uri.getScheme() + " inputSize=" + (jAvailable / FileUtils.ONE_KB) + "KB");
        if (Build.VERSION.SDK_INT >= 28) {
            ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(context.getContentResolver(), uri);
            sourceCreateSource.getClass();
            bitmapDecodeBitmap = ImageDecoder.decodeBitmap(sourceCreateSource, new in.swiggy.address.formV2.utils.b(0));
        } else {
            InputStream inputStreamOpenInputStream2 = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream2 == null) {
                com.facebook.appevents.h.j(uri, "Cannot open input stream for uri=");
                return null;
            }
            try {
                Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(inputStreamOpenInputStream2);
                inputStreamOpenInputStream2.close();
                bitmapDecodeBitmap = bitmapDecodeStream;
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    com.facebook.appevents.c.j(inputStreamOpenInputStream2, th3);
                    throw th4;
                }
            }
        }
        if (bitmapDecodeBitmap == null) {
            com.facebook.appevents.h.j(uri, "Failed to decode bitmap for uri=");
            return null;
        }
        File file = new File(context.getCacheDir(), w.h(System.currentTimeMillis(), "addr_img_", ".jpg"));
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            bitmapDecodeBitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
            fileOutputStream.close();
            bitmapDecodeBitmap.recycle();
            LogInstrumentation.d("ImageUtils", "transcodeToJpeg: outputSize=" + (file.length() / FileUtils.ONE_KB) + "KB → " + file.getAbsolutePath());
            return file;
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                com.facebook.appevents.c.j(fileOutputStream, th5);
                throw th6;
            }
        }
    }
}
