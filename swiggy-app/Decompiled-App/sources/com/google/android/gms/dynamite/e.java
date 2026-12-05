package com.google.android.gms.dynamite;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import androidx.compose.ui.platform.k0;
import com.airbnb.lottie.parser.l;
import com.google.android.gms.common.internal.c0;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final com.google.android.material.shape.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.moengage.firebase.a f20924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.moengage.pushbase.a f20925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.material.shape.e f20926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.moengage.firebase.a f20927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Boolean f20928g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f20929h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f20930i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f20931j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Boolean f20932k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ThreadLocal f20933l = new ThreadLocal();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final k0 f20934m = new k0(3);
    public static final com.moengage.pushbase.a n = new com.moengage.pushbase.a(22);
    public static i o;
    public static j p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f20935a;

    static {
        int i2 = 23;
        b = new com.google.android.material.shape.e(i2);
        f20924c = new com.moengage.firebase.a(i2);
        f20925d = new com.moengage.pushbase.a(i2);
        int i3 = 24;
        f20926e = new com.google.android.material.shape.e(i3);
        f20927f = new com.moengage.firebase.a(i3);
    }

    public e(Context context) {
        this.f20935a = context;
    }

    public static int a(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (com.facebook.appevents.j.t(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String strValueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 50 + String.valueOf(str).length() + 1);
            sb2.append("Module descriptor id '");
            sb2.append(strValueOf);
            sb2.append("' didn't match expected id '");
            sb2.append(str);
            sb2.append("'");
            LogInstrumentation.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            LogInstrumentation.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e2) {
            LogInstrumentation.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e2.getMessage())));
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0244 A[Catch: all -> 0x022d, DynamiteModule$LoadingException -> 0x0230, RemoteException -> 0x0233, TryCatch #11 {RemoteException -> 0x0233, DynamiteModule$LoadingException -> 0x0230, all -> 0x022d, blocks: (B:90:0x021e, B:103:0x0265, B:105:0x026b, B:106:0x0274, B:107:0x027b, B:97:0x0236, B:98:0x023f, B:101:0x0244, B:102:0x0255, B:108:0x027c, B:109:0x0285, B:110:0x0286, B:111:0x028f, B:119:0x02a0), top: B:167:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:102:0x0255 A[Catch: all -> 0x022d, DynamiteModule$LoadingException -> 0x0230, RemoteException -> 0x0233, TryCatch #11 {RemoteException -> 0x0233, DynamiteModule$LoadingException -> 0x0230, all -> 0x022d, blocks: (B:90:0x021e, B:103:0x0265, B:105:0x026b, B:106:0x0274, B:107:0x027b, B:97:0x0236, B:98:0x023f, B:101:0x0244, B:102:0x0255, B:108:0x027c, B:109:0x0285, B:110:0x0286, B:111:0x028f, B:119:0x02a0), top: B:167:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:105:0x026b A[Catch: all -> 0x022d, DynamiteModule$LoadingException -> 0x0230, RemoteException -> 0x0233, TryCatch #11 {RemoteException -> 0x0233, DynamiteModule$LoadingException -> 0x0230, all -> 0x022d, blocks: (B:90:0x021e, B:103:0x0265, B:105:0x026b, B:106:0x0274, B:107:0x027b, B:97:0x0236, B:98:0x023f, B:101:0x0244, B:102:0x0255, B:108:0x027c, B:109:0x0285, B:110:0x0286, B:111:0x028f, B:119:0x02a0), top: B:167:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0274 A[Catch: all -> 0x022d, DynamiteModule$LoadingException -> 0x0230, RemoteException -> 0x0233, TryCatch #11 {RemoteException -> 0x0233, DynamiteModule$LoadingException -> 0x0230, all -> 0x022d, blocks: (B:90:0x021e, B:103:0x0265, B:105:0x026b, B:106:0x0274, B:107:0x027b, B:97:0x0236, B:98:0x023f, B:101:0x0244, B:102:0x0255, B:108:0x027c, B:109:0x0285, B:110:0x0286, B:111:0x028f, B:119:0x02a0), top: B:167:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:108:0x027c A[Catch: all -> 0x022d, DynamiteModule$LoadingException -> 0x0230, RemoteException -> 0x0233, TryCatch #11 {RemoteException -> 0x0233, DynamiteModule$LoadingException -> 0x0230, all -> 0x022d, blocks: (B:90:0x021e, B:103:0x0265, B:105:0x026b, B:106:0x0274, B:107:0x027b, B:97:0x0236, B:98:0x023f, B:101:0x0244, B:102:0x0255, B:108:0x027c, B:109:0x0285, B:110:0x0286, B:111:0x028f, B:119:0x02a0), top: B:167:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0286 A[Catch: all -> 0x022d, DynamiteModule$LoadingException -> 0x0230, RemoteException -> 0x0233, TryCatch #11 {RemoteException -> 0x0233, DynamiteModule$LoadingException -> 0x0230, all -> 0x022d, blocks: (B:90:0x021e, B:103:0x0265, B:105:0x026b, B:106:0x0274, B:107:0x027b, B:97:0x0236, B:98:0x023f, B:101:0x0244, B:102:0x0255, B:108:0x027c, B:109:0x0285, B:110:0x0286, B:111:0x028f, B:119:0x02a0), top: B:167:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0294  */
    /* JADX WARN: Code duplicated, block: B:136:0x0309  */
    /* JADX WARN: Code duplicated, block: B:137:0x030f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0318  */
    /* JADX WARN: Code duplicated, block: B:145:0x0329 A[Catch: all -> 0x00c0, TryCatch #0 {all -> 0x00c0, blocks: (B:5:0x0042, B:9:0x00b9, B:16:0x00c5, B:19:0x00cb, B:32:0x00f9, B:120:0x02a1, B:121:0x02ab, B:129:0x02ba, B:131:0x02e2, B:133:0x02f1, B:143:0x0321, B:144:0x0328, B:124:0x02ae, B:125:0x02af, B:126:0x02b6, B:145:0x0329, B:146:0x0349, B:147:0x034a, B:148:0x039b), top: B:160:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x00fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x0143 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x00cb A[Catch: all -> 0x00c0, TRY_LEAVE, TryCatch #0 {all -> 0x00c0, blocks: (B:5:0x0042, B:9:0x00b9, B:16:0x00c5, B:19:0x00cb, B:32:0x00f9, B:120:0x02a1, B:121:0x02ab, B:129:0x02ba, B:131:0x02e2, B:133:0x02f1, B:143:0x0321, B:144:0x0328, B:124:0x02ae, B:125:0x02af, B:126:0x02b6, B:145:0x0329, B:146:0x0349, B:147:0x034a, B:148:0x039b), top: B:160:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:23:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:29:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:37:0x0104 A[Catch: all -> 0x0290, TryCatch #4 {all -> 0x0290, blocks: (B:35:0x00fe, B:37:0x0104, B:38:0x0106), top: B:163:0x00fe }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0109 A[Catch: all -> 0x0183, DynamiteModule$LoadingException -> 0x0188, RemoteException -> 0x018d, TRY_ENTER, TryCatch #10 {RemoteException -> 0x018d, DynamiteModule$LoadingException -> 0x0188, all -> 0x0183, blocks: (B:34:0x00fd, B:40:0x0109, B:42:0x010f, B:43:0x0142, B:47:0x0148, B:49:0x0150, B:51:0x0154, B:52:0x0162, B:59:0x016d, B:67:0x01a7, B:69:0x01af, B:70:0x01b6, B:71:0x01bd, B:66:0x0192, B:74:0x01c0, B:75:0x01c1, B:76:0x01c8, B:77:0x01c9, B:78:0x01d0, B:81:0x01d3, B:82:0x01d4, B:84:0x020b, B:86:0x0212, B:88:0x021a), top: B:167:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:42:0x010f A[Catch: all -> 0x0183, DynamiteModule$LoadingException -> 0x0188, RemoteException -> 0x018d, TryCatch #10 {RemoteException -> 0x018d, DynamiteModule$LoadingException -> 0x0188, all -> 0x0183, blocks: (B:34:0x00fd, B:40:0x0109, B:42:0x010f, B:43:0x0142, B:47:0x0148, B:49:0x0150, B:51:0x0154, B:52:0x0162, B:59:0x016d, B:67:0x01a7, B:69:0x01af, B:70:0x01b6, B:71:0x01bd, B:66:0x0192, B:74:0x01c0, B:75:0x01c1, B:76:0x01c8, B:77:0x01c9, B:78:0x01d0, B:81:0x01d3, B:82:0x01d4, B:84:0x020b, B:86:0x0212, B:88:0x021a), top: B:167:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0148 A[Catch: all -> 0x0183, DynamiteModule$LoadingException -> 0x0188, RemoteException -> 0x018d, TRY_ENTER, TryCatch #10 {RemoteException -> 0x018d, DynamiteModule$LoadingException -> 0x0188, all -> 0x0183, blocks: (B:34:0x00fd, B:40:0x0109, B:42:0x010f, B:43:0x0142, B:47:0x0148, B:49:0x0150, B:51:0x0154, B:52:0x0162, B:59:0x016d, B:67:0x01a7, B:69:0x01af, B:70:0x01b6, B:71:0x01bd, B:66:0x0192, B:74:0x01c0, B:75:0x01c1, B:76:0x01c8, B:77:0x01c9, B:78:0x01d0, B:81:0x01d3, B:82:0x01d4, B:84:0x020b, B:86:0x0212, B:88:0x021a), top: B:167:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01c9 A[Catch: all -> 0x0183, DynamiteModule$LoadingException -> 0x0188, RemoteException -> 0x018d, TryCatch #10 {RemoteException -> 0x018d, DynamiteModule$LoadingException -> 0x0188, all -> 0x0183, blocks: (B:34:0x00fd, B:40:0x0109, B:42:0x010f, B:43:0x0142, B:47:0x0148, B:49:0x0150, B:51:0x0154, B:52:0x0162, B:59:0x016d, B:67:0x01a7, B:69:0x01af, B:70:0x01b6, B:71:0x01bd, B:66:0x0192, B:74:0x01c0, B:75:0x01c1, B:76:0x01c8, B:77:0x01c9, B:78:0x01d0, B:81:0x01d3, B:82:0x01d4, B:84:0x020b, B:86:0x0212, B:88:0x021a), top: B:167:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01d4 A[Catch: all -> 0x0183, DynamiteModule$LoadingException -> 0x0188, RemoteException -> 0x018d, TryCatch #10 {RemoteException -> 0x018d, DynamiteModule$LoadingException -> 0x0188, all -> 0x0183, blocks: (B:34:0x00fd, B:40:0x0109, B:42:0x010f, B:43:0x0142, B:47:0x0148, B:49:0x0150, B:51:0x0154, B:52:0x0162, B:59:0x016d, B:67:0x01a7, B:69:0x01af, B:70:0x01b6, B:71:0x01bd, B:66:0x0192, B:74:0x01c0, B:75:0x01c1, B:76:0x01c8, B:77:0x01c9, B:78:0x01d0, B:81:0x01d3, B:82:0x01d4, B:84:0x020b, B:86:0x0212, B:88:0x021a), top: B:167:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:84:0x020b A[Catch: all -> 0x0183, DynamiteModule$LoadingException -> 0x0188, RemoteException -> 0x018d, TryCatch #10 {RemoteException -> 0x018d, DynamiteModule$LoadingException -> 0x0188, all -> 0x0183, blocks: (B:34:0x00fd, B:40:0x0109, B:42:0x010f, B:43:0x0142, B:47:0x0148, B:49:0x0150, B:51:0x0154, B:52:0x0162, B:59:0x016d, B:67:0x01a7, B:69:0x01af, B:70:0x01b6, B:71:0x01bd, B:66:0x0192, B:74:0x01c0, B:75:0x01c1, B:76:0x01c8, B:77:0x01c9, B:78:0x01d0, B:81:0x01d3, B:82:0x01d4, B:84:0x020b, B:86:0x0212, B:88:0x021a), top: B:167:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0212 A[Catch: all -> 0x0183, DynamiteModule$LoadingException -> 0x0188, RemoteException -> 0x018d, TryCatch #10 {RemoteException -> 0x018d, DynamiteModule$LoadingException -> 0x0188, all -> 0x0183, blocks: (B:34:0x00fd, B:40:0x0109, B:42:0x010f, B:43:0x0142, B:47:0x0148, B:49:0x0150, B:51:0x0154, B:52:0x0162, B:59:0x016d, B:67:0x01a7, B:69:0x01af, B:70:0x01b6, B:71:0x01bd, B:66:0x0192, B:74:0x01c0, B:75:0x01c1, B:76:0x01c8, B:77:0x01c9, B:78:0x01d0, B:81:0x01d3, B:82:0x01d4, B:84:0x020b, B:86:0x0212, B:88:0x021a), top: B:167:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:88:0x021a A[Catch: all -> 0x0183, DynamiteModule$LoadingException -> 0x0188, RemoteException -> 0x018d, TRY_LEAVE, TryCatch #10 {RemoteException -> 0x018d, DynamiteModule$LoadingException -> 0x0188, all -> 0x0183, blocks: (B:34:0x00fd, B:40:0x0109, B:42:0x010f, B:43:0x0142, B:47:0x0148, B:49:0x0150, B:51:0x0154, B:52:0x0162, B:59:0x016d, B:67:0x01a7, B:69:0x01af, B:70:0x01b6, B:71:0x01bd, B:66:0x0192, B:74:0x01c0, B:75:0x01c1, B:76:0x01c8, B:77:0x01c9, B:78:0x01d0, B:81:0x01d3, B:82:0x01d4, B:84:0x020b, B:86:0x0212, B:88:0x021a), top: B:167:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0236 A[Catch: all -> 0x022d, DynamiteModule$LoadingException -> 0x0230, RemoteException -> 0x0233, TryCatch #11 {RemoteException -> 0x0233, DynamiteModule$LoadingException -> 0x0230, all -> 0x022d, blocks: (B:90:0x021e, B:103:0x0265, B:105:0x026b, B:106:0x0274, B:107:0x027b, B:97:0x0236, B:98:0x023f, B:101:0x0244, B:102:0x0255, B:108:0x027c, B:109:0x0285, B:110:0x0286, B:111:0x028f, B:119:0x02a0), top: B:167:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0240  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r30v0, types: [com.google.android.gms.dynamite.d] */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v7, types: [android.content.Context] */
    public static e c(Context context, d dVar, String str) throws DynamiteModule$LoadingException {
        ?? r7;
        int i2;
        e eVar;
        Cursor cursor;
        int i3;
        ?? r8;
        Boolean bool;
        i iVarH;
        int iZzi;
        com.google.android.gms.dynamic.a aVarD;
        Object objK;
        h hVar;
        j jVar;
        h hVar2;
        boolean z;
        com.google.android.gms.dynamic.a aVarD2;
        Cursor cursor2;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new DynamiteModule$LoadingException("null application Context");
        }
        ThreadLocal threadLocal = f20933l;
        h hVar3 = (h) threadLocal.get();
        h hVar4 = new h();
        threadLocal.set(hVar4);
        k0 k0Var = f20934m;
        Long l2 = (Long) k0Var.get();
        long jLongValue = l2.longValue();
        try {
            k0Var.set(Long.valueOf(SystemClock.uptimeMillis()));
            com.bumptech.glide.load.engine.cache.h hVarI = dVar.i(context, str, n);
            int i4 = hVarI.f15194a;
            int i5 = hVarI.b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 26 + String.valueOf(i4).length() + 19 + String.valueOf(str).length() + 1 + String.valueOf(i5).length());
            sb.append("Considering local module ");
            sb.append(str);
            sb.append(":");
            sb.append(i4);
            sb.append(" and remote module ");
            sb.append(str);
            sb.append(":");
            sb.append(i5);
            LogInstrumentation.i("DynamiteModule", sb.toString());
            int i6 = hVarI.f15195c;
            if (i6 != 0) {
                if (i6 != -1) {
                    if (i6 == 1 || hVarI.b != 0) {
                        if (i6 == -1) {
                            LogInstrumentation.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
                            e eVar2 = new e(applicationContext);
                            if (jLongValue == 0) {
                                k0Var.remove();
                            } else {
                                k0Var.set(l2);
                            }
                            cursor2 = hVar4.f20945a;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(hVar3);
                            return eVar2;
                        }
                        if (i6 == 1) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i6).length() + 36);
                            sb2.append("VersionPolicy returned invalid code:");
                            sb2.append(i6);
                            throw new DynamiteModule$LoadingException(sb2.toString());
                        }
                        int i7 = 2;
                        try {
                            try {
                                i3 = hVarI.b;
                                try {
                                    try {
                                        try {
                                            synchronized (e.class) {
                                                try {
                                                    if (e(context)) {
                                                        throw new DynamiteModule$LoadingException("Remote loading disabled");
                                                    }
                                                    bool = f20928g;
                                                    if (bool != null) {
                                                        throw new DynamiteModule$LoadingException("Failed to determine which loading route to use.");
                                                    }
                                                    if (bool.booleanValue()) {
                                                        StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i3).length());
                                                        sb3.append("Selected remote version of ");
                                                        sb3.append(str);
                                                        sb3.append(", version >= ");
                                                        sb3.append(i3);
                                                        LogInstrumentation.i("DynamiteModule", sb3.toString());
                                                        synchronized (e.class) {
                                                            jVar = p;
                                                        }
                                                        if (jVar != null) {
                                                            throw new DynamiteModule$LoadingException("DynamiteLoaderV2 was not cached.");
                                                        }
                                                        hVar2 = (h) threadLocal.get();
                                                        if (hVar2 != null || hVar2.f20945a == null) {
                                                            throw new DynamiteModule$LoadingException("No result cursor");
                                                        }
                                                        Context applicationContext2 = context.getApplicationContext();
                                                        Cursor cursor3 = hVar2.f20945a;
                                                        new com.google.android.gms.dynamic.b(null);
                                                        synchronized (e.class) {
                                                            z = f20931j >= 2;
                                                        }
                                                        if (z) {
                                                            LogInstrumentation.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                            aVarD2 = jVar.k(new com.google.android.gms.dynamic.b(applicationContext2), str, i3, new com.google.android.gms.dynamic.b(cursor3));
                                                        } else {
                                                            LogInstrumentation.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                            aVarD2 = jVar.d(new com.google.android.gms.dynamic.b(applicationContext2), str, i3, new com.google.android.gms.dynamic.b(cursor3));
                                                        }
                                                        Context context2 = (Context) com.google.android.gms.dynamic.b.k(aVarD2);
                                                        if (context2 == null) {
                                                            throw new DynamiteModule$LoadingException("Failed to get module context");
                                                        }
                                                        eVar = new e(context2);
                                                    } else {
                                                        StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i3).length());
                                                        sb4.append("Selected remote version of ");
                                                        sb4.append(str);
                                                        sb4.append(", version >= ");
                                                        sb4.append(i3);
                                                        LogInstrumentation.i("DynamiteModule", sb4.toString());
                                                        iVarH = h(context);
                                                        if (iVarH != null) {
                                                            throw new DynamiteModule$LoadingException("Failed to create IDynamiteLoader.");
                                                        }
                                                        iZzi = iVarH.zzi();
                                                        if (iZzi >= 3) {
                                                            hVar = (h) threadLocal.get();
                                                            if (hVar != null) {
                                                                throw new DynamiteModule$LoadingException("No cached result cursor holder");
                                                            }
                                                            aVarD = iVarH.v(new com.google.android.gms.dynamic.b(context), str, i3, new com.google.android.gms.dynamic.b(hVar.f20945a));
                                                        } else if (iZzi == 2) {
                                                            LogInstrumentation.w("DynamiteModule", "IDynamite loader version = 2");
                                                            aVarD = iVarH.q(new com.google.android.gms.dynamic.b(context), str, i3);
                                                        } else {
                                                            LogInstrumentation.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                            aVarD = iVarH.d(new com.google.android.gms.dynamic.b(context), str, i3);
                                                        }
                                                        objK = com.google.android.gms.dynamic.b.k(aVarD);
                                                        if (objK != null) {
                                                            throw new DynamiteModule$LoadingException("Failed to load remote module.");
                                                        }
                                                        eVar = new e((Context) objK);
                                                    }
                                                    if (jLongValue == 0) {
                                                        f20934m.remove();
                                                    } else {
                                                        f20934m.set(l2);
                                                    }
                                                    cursor = hVar4.f20945a;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    f20933l.set(hVar3);
                                                    return eVar;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    } catch (RemoteException e2) {
                                        e = e2;
                                        throw new DynamiteModule$LoadingException("Failed to load remote module.", e);
                                    } catch (DynamiteModule$LoadingException e3) {
                                        throw e3;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r8 = k0Var;
                                        in.swiggy.android.menupage.fragment.g.e(r8, th);
                                        throw new DynamiteModule$LoadingException("Failed to load remote module.", th);
                                    }
                                } catch (RemoteException e4) {
                                    e = e4;
                                    throw new DynamiteModule$LoadingException("Failed to load remote module.", e);
                                } catch (DynamiteModule$LoadingException e5) {
                                    throw e5;
                                } catch (Throwable th4) {
                                    th = th4;
                                    r8 = context;
                                    in.swiggy.android.menupage.fragment.g.e(r8, th);
                                    throw new DynamiteModule$LoadingException("Failed to load remote module.", th);
                                }
                            } catch (DynamiteModule$LoadingException e6) {
                                e = e6;
                                r7 = context;
                                String message = e.getMessage();
                                StringBuilder sb5 = new StringBuilder(String.valueOf(message).length() + 30);
                                sb5.append("Failed to load remote module: ");
                                sb5.append(message);
                                LogInstrumentation.w("DynamiteModule", sb5.toString());
                                i2 = hVarI.f15194a;
                                if (i2 != 0 || dVar.i(r7, str, new l(i2, i7)).f15195c != -1) {
                                    throw new DynamiteModule$LoadingException("Remote load failed. No local fallback found.", e);
                                }
                                LogInstrumentation.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
                                eVar = new e(applicationContext);
                            }
                        } catch (DynamiteModule$LoadingException e7) {
                            e = e7;
                            r7 = k0Var;
                            String message2 = e.getMessage();
                            StringBuilder sb6 = new StringBuilder(String.valueOf(message2).length() + 30);
                            sb6.append("Failed to load remote module: ");
                            sb6.append(message2);
                            LogInstrumentation.w("DynamiteModule", sb6.toString());
                            i2 = hVarI.f15194a;
                            if (i2 != 0) {
                            }
                            throw new DynamiteModule$LoadingException("Remote load failed. No local fallback found.", e);
                        }
                    }
                } else if (hVarI.f15194a != 0) {
                    i6 = -1;
                    if (i6 == 1) {
                    }
                    if (i6 == -1) {
                        LogInstrumentation.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
                        e eVar3 = new e(applicationContext);
                        if (jLongValue == 0) {
                            k0Var.remove();
                        } else {
                            k0Var.set(l2);
                        }
                        cursor2 = hVar4.f20945a;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        threadLocal.set(hVar3);
                        return eVar3;
                    }
                    if (i6 == 1) {
                        StringBuilder sb7 = new StringBuilder(String.valueOf(i6).length() + 36);
                        sb7.append("VersionPolicy returned invalid code:");
                        sb7.append(i6);
                        throw new DynamiteModule$LoadingException(sb7.toString());
                    }
                    int i8 = 2;
                    i3 = hVarI.b;
                    synchronized (e.class) {
                        if (e(context)) {
                            throw new DynamiteModule$LoadingException("Remote loading disabled");
                        }
                        bool = f20928g;
                        if (bool != null) {
                            throw new DynamiteModule$LoadingException("Failed to determine which loading route to use.");
                        }
                        if (bool.booleanValue()) {
                            StringBuilder sb8 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i3).length());
                            sb8.append("Selected remote version of ");
                            sb8.append(str);
                            sb8.append(", version >= ");
                            sb8.append(i3);
                            LogInstrumentation.i("DynamiteModule", sb8.toString());
                            synchronized (e.class) {
                                jVar = p;
                                if (jVar != null) {
                                    throw new DynamiteModule$LoadingException("DynamiteLoaderV2 was not cached.");
                                }
                                hVar2 = (h) threadLocal.get();
                                if (hVar2 != null) {
                                }
                                throw new DynamiteModule$LoadingException("No result cursor");
                            }
                        }
                        StringBuilder sb9 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i3).length());
                        sb9.append("Selected remote version of ");
                        sb9.append(str);
                        sb9.append(", version >= ");
                        sb9.append(i3);
                        LogInstrumentation.i("DynamiteModule", sb9.toString());
                        iVarH = h(context);
                        if (iVarH != null) {
                            throw new DynamiteModule$LoadingException("Failed to create IDynamiteLoader.");
                        }
                        iZzi = iVarH.zzi();
                        if (iZzi >= 3) {
                            hVar = (h) threadLocal.get();
                            if (hVar != null) {
                                throw new DynamiteModule$LoadingException("No cached result cursor holder");
                            }
                            aVarD = iVarH.v(new com.google.android.gms.dynamic.b(context), str, i3, new com.google.android.gms.dynamic.b(hVar.f20945a));
                        } else if (iZzi == 2) {
                            LogInstrumentation.w("DynamiteModule", "IDynamite loader version = 2");
                            aVarD = iVarH.q(new com.google.android.gms.dynamic.b(context), str, i3);
                        } else {
                            LogInstrumentation.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                            aVarD = iVarH.d(new com.google.android.gms.dynamic.b(context), str, i3);
                        }
                        objK = com.google.android.gms.dynamic.b.k(aVarD);
                        if (objK != null) {
                            throw new DynamiteModule$LoadingException("Failed to load remote module.");
                        }
                        eVar = new e((Context) objK);
                        if (jLongValue == 0) {
                            f20934m.remove();
                        } else {
                            f20934m.set(l2);
                        }
                        cursor = hVar4.f20945a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        f20933l.set(hVar3);
                        return eVar;
                    }
                }
            }
            int i9 = hVarI.f15194a;
            int i10 = hVarI.b;
            StringBuilder sb10 = new StringBuilder(String.valueOf(str).length() + 46 + String.valueOf(i9).length() + 23 + String.valueOf(i10).length() + 1);
            sb10.append("No acceptable module ");
            sb10.append(str);
            sb10.append(" found. Local version is ");
            sb10.append(i9);
            sb10.append(" and remote version is ");
            sb10.append(i10);
            sb10.append(CLConstants.DOT_SALT_DELIMETER);
            throw new DynamiteModule$LoadingException(sb10.toString());
        } catch (Throwable th5) {
            if (jLongValue == 0) {
                f20934m.remove();
            } else {
                f20934m.set(l2);
            }
            Cursor cursor4 = hVar4.f20945a;
            if (cursor4 != null) {
                cursor4.close();
            }
            f20933l.set(hVar3);
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0186  */
    /* JADX WARN: Code duplicated, block: B:112:0x019e A[Catch: all -> 0x00f5, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x00f5, blocks: (B:4:0x0006, B:64:0x00ea, B:66:0x00f0, B:74:0x011e, B:104:0x0189, B:112:0x019e, B:130:0x01fd, B:131:0x0200, B:125:0x01f4, B:72:0x00fb, B:133:0x0202, B:5:0x0007, B:8:0x000e, B:9:0x002b, B:62:0x00e7, B:22:0x004f, B:45:0x00a6, B:48:0x00a9, B:55:0x00c1, B:63:0x00e9, B:61:0x00c7), top: B:145:0x0006, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b5 A[Catch: all -> 0x003c, TryCatch #12 {all -> 0x003c, blocks: (B:10:0x002c, B:12:0x0038, B:52:0x00be, B:17:0x0041, B:19:0x0048, B:21:0x004e, B:26:0x0055, B:28:0x0059, B:31:0x0062, B:33:0x006a, B:36:0x0071, B:43:0x009d, B:44:0x00a5, B:39:0x0078, B:41:0x007e, B:42:0x008f, B:47:0x00a8, B:50:0x00ab, B:51:0x00b5, B:18:0x0044), top: B:149:0x002c, inners: #7 }] */
    public static int d(Context context, String str, boolean z) {
        Throwable th;
        RemoteException remoteException;
        Cursor cursor;
        try {
            synchronized (e.class) {
                Boolean bool = f20928g;
                boolean z2 = true;
                Cursor cursor2 = null;
                int iK = 0;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        g(classLoader);
                                    } catch (DynamiteModule$LoadingException unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!e(context)) {
                                        return 0;
                                    }
                                    if (f20930i) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iF = f(context, str, z, true);
                                                String str2 = f20929h;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderL0 = f.L0();
                                                    if (classLoaderL0 == null) {
                                                        if (Build.VERSION.SDK_INT >= 29) {
                                                            b.a();
                                                            String str3 = f20929h;
                                                            c0.i(str3);
                                                            classLoaderL0 = a.a(str3, ClassLoader.getSystemClassLoader());
                                                        } else {
                                                            String str4 = f20929h;
                                                            c0.i(str4);
                                                            classLoaderL0 = new g(str4, ClassLoader.getSystemClassLoader());
                                                        }
                                                    }
                                                    g(classLoaderL0);
                                                    declaredField.set(null, classLoaderL0);
                                                    f20928g = bool2;
                                                    return iF;
                                                }
                                                return iF;
                                            } catch (DynamiteModule$LoadingException unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                f20928g = bool;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                        String string = e2.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(string);
                        LogInstrumentation.w("DynamiteModule", sb.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return f(context, str, z, false);
                    } catch (DynamiteModule$LoadingException e3) {
                        String message = e3.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 42);
                        sb2.append("Failed to retrieve remote module version: ");
                        sb2.append(message);
                        LogInstrumentation.w("DynamiteModule", sb2.toString());
                        return 0;
                    }
                }
                i iVarH = h(context);
                if (iVarH != null) {
                    try {
                        try {
                            int iZzi = iVarH.zzi();
                            if (iZzi >= 3) {
                                ThreadLocal threadLocal = f20933l;
                                h hVar = (h) threadLocal.get();
                                if (hVar == null || (cursor = hVar.f20945a) == null) {
                                    Cursor cursor3 = (Cursor) com.google.android.gms.dynamic.b.k(iVarH.u(new com.google.android.gms.dynamic.b(context), str, z, ((Long) f20934m.get()).longValue()));
                                    if (cursor3 != null) {
                                        try {
                                            if (cursor3.moveToFirst()) {
                                                int i2 = cursor3.getInt(0);
                                                if (i2 > 0) {
                                                    h hVar2 = (h) threadLocal.get();
                                                    if (hVar2 == null || hVar2.f20945a != null) {
                                                        z2 = false;
                                                    } else {
                                                        hVar2.f20945a = cursor3;
                                                    }
                                                    cursor2 = z2 ? null : cursor3;
                                                }
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                iK = i2;
                                            } else {
                                                LogInstrumentation.w("DynamiteModule", "Failed to retrieve remote module version.");
                                                if (cursor3 != null) {
                                                    cursor3.close();
                                                }
                                            }
                                        } catch (RemoteException e4) {
                                            remoteException = e4;
                                            cursor2 = cursor3;
                                            String message2 = remoteException.getMessage();
                                            StringBuilder sb3 = new StringBuilder(String.valueOf(message2).length() + 42);
                                            sb3.append("Failed to retrieve remote module version: ");
                                            sb3.append(message2);
                                            LogInstrumentation.w("DynamiteModule", sb3.toString());
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            cursor2 = cursor3;
                                            if (cursor2 == null) {
                                                throw th;
                                            }
                                            cursor2.close();
                                            throw th;
                                        }
                                    } else {
                                        LogInstrumentation.w("DynamiteModule", "Failed to retrieve remote module version.");
                                        if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                    }
                                } else {
                                    iK = cursor.getInt(0);
                                }
                            } else if (iZzi == 2) {
                                LogInstrumentation.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                iK = iVarH.r(new com.google.android.gms.dynamic.b(context), str, z);
                            } else {
                                LogInstrumentation.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                iK = iVarH.k(new com.google.android.gms.dynamic.b(context), str, z);
                            }
                        } catch (RemoteException e5) {
                            remoteException = e5;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                return iK;
            }
        } catch (Throwable th5) {
            in.swiggy.android.menupage.fragment.g.e(context, th5);
            throw th5;
        }
    }

    public static boolean e(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f20932k)) {
            return true;
        }
        boolean z = false;
        if (f20932k == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", Build.VERSION.SDK_INT >= 29 ? 268435456 : 0);
            if (com.google.android.gms.common.d.b.c(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z = true;
            }
            f20932k = Boolean.valueOf(z);
            if (z && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                LogInstrumentation.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f20930i = true;
            }
        }
        if (!z) {
            LogInstrumentation.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:85:0x013b A[PHI: r3
  0x013b: PHI (r3v4 boolean) = (r3v3 boolean), (r3v6 boolean) binds: [B:58:0x00f2, B:83:0x0138] A[DONT_GENERATE, DONT_INLINE]] */
    public static int f(Context context, String str, boolean z, boolean z2) throws Throwable {
        Exception exc;
        Throwable th;
        MatrixCursor matrixCursor;
        boolean z3;
        MatrixCursor matrixCursor2 = null;
        try {
            try {
                boolean z4 = true;
                Uri uriBuild = new Uri.Builder().scheme(FirebaseAnalytics.Param.CONTENT).authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartUptime", String.valueOf(((Long) f20934m.get()).longValue())).build();
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
                boolean z5 = false;
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    matrixCursor = null;
                } else {
                    try {
                        Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, null, null, null, null);
                        if (cursorQuery == null) {
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                            matrixCursor = null;
                        } else {
                            try {
                                int count = cursorQuery.getCount();
                                int columnCount = cursorQuery.getColumnCount();
                                matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), count);
                                for (int i2 = 0; i2 < count; i2++) {
                                    if (!cursorQuery.moveToPosition(i2)) {
                                        throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                    }
                                    Object[] objArr = new Object[columnCount];
                                    for (int i3 = 0; i3 < columnCount; i3++) {
                                        int type = cursorQuery.getType(i3);
                                        if (type == 0) {
                                            objArr[i3] = null;
                                        } else if (type == 1) {
                                            objArr[i3] = Long.valueOf(cursorQuery.getLong(i3));
                                        } else if (type == 2) {
                                            objArr[i3] = Double.valueOf(cursorQuery.getDouble(i3));
                                        } else if (type == 3) {
                                            objArr[i3] = cursorQuery.getString(i3);
                                        } else {
                                            if (type != 4) {
                                                throw new RemoteException("Unknown column type");
                                            }
                                            objArr[i3] = cursorQuery.getBlob(i3);
                                        }
                                    }
                                    matrixCursor.addRow(objArr);
                                }
                                cursorQuery.close();
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } catch (Throwable th2) {
                                try {
                                    cursorQuery.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        }
                    } catch (RemoteException unused) {
                    } catch (Throwable th4) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th4;
                    }
                }
                if (matrixCursor != null) {
                    try {
                        if (matrixCursor.moveToFirst()) {
                            int i4 = matrixCursor.getInt(0);
                            if (i4 > 0) {
                                synchronized (e.class) {
                                    try {
                                        f20929h = matrixCursor.getString(2);
                                        int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            f20931j = matrixCursor.getInt(columnIndex);
                                        }
                                        int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            z3 = matrixCursor.getInt(columnIndex2) != 0;
                                            f20930i = z3;
                                        } else {
                                            z3 = false;
                                        }
                                    } catch (Throwable th5) {
                                        throw th5;
                                    }
                                }
                                h hVar = (h) f20933l.get();
                                if (hVar == null || hVar.f20945a != null) {
                                    z4 = false;
                                } else {
                                    hVar.f20945a = matrixCursor;
                                }
                                z5 = z3;
                                matrixCursor2 = z4 ? null : matrixCursor;
                            }
                            if (z2 && z5) {
                                throw new DynamiteModule$LoadingException("forcing fallback to container DynamiteLoader impl");
                            }
                            if (matrixCursor2 != null) {
                                matrixCursor2.close();
                            }
                            return i4;
                        }
                    } catch (Exception e2) {
                        exc = e2;
                        if (exc instanceof DynamiteModule$LoadingException) {
                            throw exc;
                        }
                        String message = exc.getMessage();
                        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 25);
                        sb.append("V2 version check failed: ");
                        sb.append(message);
                        throw new DynamiteModule$LoadingException(sb.toString(), exc);
                    } catch (Throwable th6) {
                        th = th6;
                        matrixCursor2 = matrixCursor;
                        if (matrixCursor2 == null) {
                            throw th;
                        }
                        matrixCursor2.close();
                        throw th;
                    }
                }
                LogInstrumentation.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new DynamiteModule$LoadingException("Failed to connect to dynamite module ContentResolver.");
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Exception e3) {
            exc = e3;
        }
    }

    public static void g(ClassLoader classLoader) throws DynamiteModule$LoadingException {
        try {
            j jVar = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                jVar = iInterfaceQueryLocalInterface instanceof j ? (j) iInterfaceQueryLocalInterface : new j(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
            }
            p = jVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw new DynamiteModule$LoadingException("Failed to instantiate dynamite loader", e2);
        }
    }

    public static i h(Context context) {
        i iVar;
        synchronized (e.class) {
            i iVar2 = o;
            if (iVar2 != null) {
                return iVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    iVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    iVar = iInterfaceQueryLocalInterface instanceof i ? (i) iInterfaceQueryLocalInterface : new i(iBinder);
                }
                if (iVar != null) {
                    o = iVar;
                    return iVar;
                }
            } catch (Exception e2) {
                String message = e2.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 45);
                sb.append("Failed to load IDynamiteLoader from GmsCore: ");
                sb.append(message);
                LogInstrumentation.e("DynamiteModule", sb.toString());
            }
            return null;
        }
    }

    public final IBinder b(String str) throws DynamiteModule$LoadingException {
        try {
            return (IBinder) this.f20935a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            throw new DynamiteModule$LoadingException("Failed to instantiate module class: ".concat(String.valueOf(str)), e2);
        }
    }
}
