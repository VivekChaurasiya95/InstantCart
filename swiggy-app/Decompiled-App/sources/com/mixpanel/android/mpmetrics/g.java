package com.mixpanel.android.mpmetrics;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.mixpanel.android.util.RemoteService$HttpMethod;
import com.mixpanel.android.util.RemoteService$ServiceUnavailableException;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.util.HashMap;
import java.util.Iterator;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f23499a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f23500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f23502e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, Looper looper) {
        super(looper);
        this.f23502e = hVar;
        this.f23499a = null;
        Context context = hVar.f23508g.f23511c;
        synchronized (y.f23589h) {
            try {
                if (y.f23588g == null) {
                    y.f23588g = new y(context.getApplicationContext());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        hVar.f23507f = y.f23588g;
        this.b = hVar.f23508g.f23512d.b;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00fd  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final int a(a aVar) throws JSONException {
        Boolean boolValueOf;
        String str;
        BluetoothAdapter defaultAdapter;
        boolean z;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = aVar.b;
        String str2 = aVar.f23498a;
        h hVar = this.f23502e;
        i iVar = hVar.f23508g;
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("mp_lib", "android");
        jSONObject3.put("$lib_version", "8.5.2");
        jSONObject3.put("$os", LoggingConstants.THREE_DS_ANDROID);
        String str3 = Build.VERSION.RELEASE;
        if (str3 == null) {
            str3 = "UNKNOWN";
        }
        jSONObject3.put("$os_version", str3);
        String str4 = Build.MANUFACTURER;
        if (str4 == null) {
            str4 = "UNKNOWN";
        }
        jSONObject3.put("$manufacturer", str4);
        String str5 = Build.BRAND;
        if (str5 == null) {
            str5 = "UNKNOWN";
        }
        jSONObject3.put("$brand", str5);
        String str6 = Build.MODEL;
        jSONObject3.put("$model", str6 != null ? str6 : "UNKNOWN");
        DisplayMetrics displayMetrics = hVar.f23507f.f23592d;
        jSONObject3.put("$screen_dpi", displayMetrics.densityDpi);
        jSONObject3.put("$screen_height", displayMetrics.heightPixels);
        jSONObject3.put("$screen_width", displayMetrics.widthPixels);
        String str7 = hVar.f23507f.f23593e;
        if (str7 != null) {
            jSONObject3.put("$app_version", str7);
            jSONObject3.put("$app_version_string", str7);
        }
        Integer num = hVar.f23507f.f23594f;
        if (num != null) {
            String strValueOf = String.valueOf(num);
            jSONObject3.put("$app_release", strValueOf);
            jSONObject3.put("$app_build_number", strValueOf);
        }
        Boolean bool = hVar.f23507f.b;
        bool.getClass();
        jSONObject3.put("$has_nfc", bool.booleanValue());
        Boolean bool2 = hVar.f23507f.f23591c;
        bool2.getClass();
        jSONObject3.put("$has_telephone", bool2.booleanValue());
        TelephonyManager telephonyManager = (TelephonyManager) hVar.f23507f.f23590a.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER);
        Boolean boolValueOf2 = null;
        String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
        if (networkOperatorName != null && !networkOperatorName.trim().isEmpty()) {
            jSONObject3.put("$carrier", networkOperatorName);
        }
        Context context = hVar.f23507f.f23590a;
        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                z = activeNetworkInfo.getType() == 1 && activeNetworkInfo.isConnected();
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            jSONObject3.put("$wifi", boolValueOf.booleanValue());
        }
        Context context2 = hVar.f23507f.f23590a;
        try {
            if (context2.getPackageManager().checkPermission("android.permission.BLUETOOTH", context2.getPackageName()) == 0 && (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) != null) {
                boolValueOf2 = Boolean.valueOf(defaultAdapter.isEnabled());
            }
        } catch (Exception unused) {
        }
        if (boolValueOf2 != null) {
            jSONObject3.put("$bluetooth_enabled", boolValueOf2);
        }
        Context context3 = hVar.f23507f.f23590a;
        if (context3.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le")) {
            str = "ble";
        } else {
            str = context3.getPackageManager().hasSystemFeature("android.hardware.bluetooth") ? "classic" : "none";
        }
        jSONObject3.put("$bluetooth_version", str);
        jSONObject3.put(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, str2);
        if (jSONObject2 != null) {
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject3.put(next, jSONObject2.get(next));
            }
        }
        jSONObject.put(LoggingConstants.THREE_DS_EVENT, aVar.f23494c);
        jSONObject.put("properties", jSONObject3);
        jSONObject.put("$mp_metadata", aVar.f23495d);
        i.a(iVar, "Queuing event for sending later");
        i.a(iVar, "    " + jSONObject);
        return this.f23499a.b(jSONObject, str2, MPDbAdapter$Table.EVENTS);
    }

    public final void b(r rVar, String str) throws Throwable {
        boolean z;
        androidx.navigation.i iVarC = this.f23502e.f23508g.c();
        i iVar = this.f23502e.f23508g;
        Context context = iVar.f23511c;
        synchronized (iVar.f23512d) {
        }
        if (iVarC.b) {
            z = false;
        } else {
            z = true;
            try {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo == null) {
                    coil3.svg.internal.a.Z("MixpanelAPI.Message", "A default network has not been set so we cannot be certain whether we are offline");
                } else {
                    boolean zIsConnectedOrConnecting = activeNetworkInfo.isConnectedOrConnecting();
                    StringBuilder sb = new StringBuilder("ConnectivityManager says we ");
                    sb.append(zIsConnectedOrConnecting ? "are" : "are not");
                    sb.append(" online");
                    coil3.svg.internal.a.Z("MixpanelAPI.Message", sb.toString());
                    z = zIsConnectedOrConnecting;
                }
            } catch (SecurityException unused) {
                coil3.svg.internal.a.Z("MixpanelAPI.Message", "Don't have permission to check connectivity, will assume we are online");
            }
        }
        if (!z) {
            i.a(this.f23502e.f23508g, "Not flushing data to Mixpanel because the device is not connected to the internet.");
            return;
        }
        c(rVar, str, MPDbAdapter$Table.EVENTS, this.f23502e.f23508g.f23512d.f23538i);
        c(rVar, str, MPDbAdapter$Table.PEOPLE, this.f23502e.f23508g.f23512d.f23539j);
        c(rVar, str, MPDbAdapter$Table.GROUPS, this.f23502e.f23508g.f23512d.f23540k);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0136 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(r rVar, String str, MPDbAdapter$Table mPDbAdapter$Table, String str2) throws Throwable {
        String str3;
        String str4;
        int i2;
        q qVar;
        SSLSocketFactory sSLSocketFactory;
        h hVar = this.f23502e;
        androidx.navigation.i iVarC = hVar.f23508g.c();
        String[] strArrE = rVar.e(mPDbAdapter$Table, str);
        int i3 = 0;
        int i4 = 2;
        Integer numValueOf = strArrE != null ? Integer.valueOf(strArrE[2]) : 0;
        while (strArrE != null && numValueOf.intValue() > 0) {
            String str5 = strArrE[i3];
            String str6 = strArrE[1];
            HashMap mapP = androidx.compose.ui.unit.a.p("data", com.mixpanel.android.util.a.a(str6));
            if (o.v) {
                mapP.put("verbose", "1");
            }
            try {
                o oVar = hVar.f23508g.f23512d;
                synchronized (oVar) {
                    try {
                        sSLSocketFactory = oVar.u;
                    } catch (Throwable th) {
                        th = th;
                        while (true) {
                            throw th;
                        }
                    }
                }
                hVar.f23508g.f23512d.getClass();
                iVarC.getClass();
                int i5 = i3;
                str3 = str5;
                str4 = str2;
                try {
                    try {
                        in.swiggy.android.web.intentChooser.b bVarD = iVarC.d(RemoteService$HttpMethod.POST, str4, mapP, null, null, sSLSocketFactory);
                        byte[] bArr = (byte[]) bVarD.b;
                        String str7 = (String) bVarD.f68557c;
                        if (bArr == null) {
                            try {
                                i.a(hVar.f23508g, "Response was null, unexpected failure posting to " + str7 + CLConstants.DOT_SALT_DELIMETER);
                                i2 = i5;
                                i4 = 2;
                            } catch (OutOfMemoryError e2) {
                                e = e2;
                                i2 = i5;
                                i4 = 2;
                                coil3.svg.internal.a.x("MixpanelAPI.Messages", "Out of memory when posting to " + str4 + CLConstants.DOT_SALT_DELIMETER, e);
                            } catch (MalformedURLException e3) {
                                e = e3;
                                i2 = i5;
                                i4 = 2;
                                coil3.svg.internal.a.x("MixpanelAPI.Messages", "Cannot interpret " + str4 + " as a URL.", e);
                            }
                        } else {
                            try {
                                String str8 = new String(bArr, "UTF-8");
                                if (this.f23501d > 0) {
                                    this.f23501d = i5;
                                    i4 = 2;
                                    try {
                                        removeMessages(2, str);
                                    } catch (RemoteService$ServiceUnavailableException e4) {
                                        e = e4;
                                        i.b(hVar.f23508g, "Cannot post message to " + str4 + CLConstants.DOT_SALT_DELIMETER, e);
                                        this.f23500c = (long) (e.f23834a * 1000);
                                        i2 = 0;
                                    } catch (IOException e5) {
                                        e = e5;
                                        i.b(hVar.f23508g, "Cannot post message to " + str4 + CLConstants.DOT_SALT_DELIMETER, e);
                                        i2 = 0;
                                    } catch (OutOfMemoryError e6) {
                                        e = e6;
                                        i2 = 1;
                                        coil3.svg.internal.a.x("MixpanelAPI.Messages", "Out of memory when posting to " + str4 + CLConstants.DOT_SALT_DELIMETER, e);
                                    } catch (MalformedURLException e7) {
                                        e = e7;
                                        i2 = 1;
                                        coil3.svg.internal.a.x("MixpanelAPI.Messages", "Cannot interpret " + str4 + " as a URL.", e);
                                    }
                                } else {
                                    i4 = 2;
                                }
                                i.a(hVar.f23508g, "Successfully posted to " + str7 + ": \n" + str6);
                                i iVar = hVar.f23508g;
                                StringBuilder sb = new StringBuilder();
                                sb.append("Response was ");
                                sb.append(str8);
                                i.a(iVar, sb.toString());
                                i2 = 1;
                            } catch (UnsupportedEncodingException e8) {
                                throw new RuntimeException("UTF not supported on this platform?", e8);
                            }
                        }
                    } catch (RemoteService$ServiceUnavailableException e9) {
                        e = e9;
                        i4 = 2;
                    } catch (IOException e10) {
                        e = e10;
                        i4 = 2;
                    }
                } catch (OutOfMemoryError e11) {
                    e = e11;
                    i4 = 2;
                } catch (MalformedURLException e12) {
                    e = e12;
                    i4 = 2;
                }
            } catch (RemoteService$ServiceUnavailableException e13) {
                e = e13;
                str3 = str5;
                str4 = str2;
            } catch (IOException e14) {
                e = e14;
                str3 = str5;
                str4 = str2;
            } catch (OutOfMemoryError e15) {
                e = e15;
                str3 = str5;
                str4 = str2;
            } catch (MalformedURLException e16) {
                e = e16;
                str3 = str5;
                str4 = str2;
            }
            if (i2 == 0) {
                removeMessages(i4, str);
                long jMax = Math.max(((long) Math.pow(2.0d, this.f23501d)) * 60000, this.f23500c);
                this.f23500c = jMax;
                this.f23500c = Math.min(jMax, 600000L);
                Message messageObtain = Message.obtain();
                messageObtain.what = 2;
                messageObtain.obj = str;
                sendMessageDelayed(messageObtain, this.f23500c);
                this.f23501d++;
                i.a(hVar.f23508g, "Retrying this batch of events in " + this.f23500c + " ms");
                return;
            }
            i.a(hVar.f23508g, "Not retrying this batch of events, deleting them from DB.");
            q qVar2 = rVar.f23554a;
            int i6 = i4;
            String name = mPDbAdapter$Table.getName();
            androidx.navigation.i iVar2 = iVarC;
            try {
                SQLiteDatabase writableDatabase = qVar2.getWritableDatabase();
                qVar = qVar2;
                try {
                    try {
                        String str9 = "_id <= " + str3 + " AND token = '" + str + "'";
                        if (writableDatabase == null) {
                            writableDatabase.delete(name, str9, null);
                        } else {
                            SQLiteInstrumentation.delete(writableDatabase, name, str9, null);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        qVar.close();
                        throw th;
                    }
                } catch (SQLiteException e17) {
                    e = e17;
                    coil3.svg.internal.a.x("MixpanelAPI.Database", "Could not clean sent Mixpanel records from " + name + ". Re-initializing database.", e);
                    qVar.a();
                } catch (Exception e18) {
                    e = e18;
                    coil3.svg.internal.a.x("MixpanelAPI.Database", "Unknown exception. Could not clean sent Mixpanel records from " + name + ".Re-initializing database.", e);
                    qVar.a();
                }
            } catch (SQLiteException e19) {
                e = e19;
                qVar = qVar2;
            } catch (Exception e20) {
                e = e20;
                qVar = qVar2;
            } catch (Throwable th3) {
                th = th3;
                qVar = qVar2;
            }
            qVar.close();
            strArrE = rVar.e(mPDbAdapter$Table, str);
            if (strArrE != null) {
                numValueOf = Integer.valueOf(strArrE[i6]);
            }
            i4 = i6;
            iVarC = iVar2;
            i3 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x02b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.os.Handler
    public final void handleMessage(Message message) throws Throwable {
        int iF;
        String str;
        i iVar;
        r rVar;
        if (this.f23499a == null) {
            i iVar2 = this.f23502e.f23508g;
            Context context = iVar2.f23511c;
            o oVar = iVar2.f23512d;
            HashMap map = r.b;
            synchronized (map) {
                try {
                    Context applicationContext = context.getApplicationContext();
                    oVar.getClass();
                    if (map.containsKey(null)) {
                        rVar = (r) map.get(null);
                    } else {
                        rVar = new r(applicationContext, oVar);
                        map.put(null, rVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f23499a = rVar;
            rVar.d(System.currentTimeMillis() - this.f23502e.f23508g.f23512d.f23533d, MPDbAdapter$Table.EVENTS);
            this.f23499a.d(System.currentTimeMillis() - this.f23502e.f23508g.f23512d.f23533d, MPDbAdapter$Table.PEOPLE);
        }
        try {
            int i2 = message.what;
            try {
                if (i2 != 0) {
                    if (i2 == 3) {
                        if (message.obj != null) {
                            throw new ClassCastException();
                        }
                        i.a(this.f23502e.f23508g, "Queuing group record for sending later");
                        throw null;
                    }
                    int iA = -3;
                    if (i2 == 1) {
                        a aVar = (a) message.obj;
                        try {
                            str = aVar.f23498a;
                            try {
                                iF = a(aVar);
                            } catch (JSONException e2) {
                                e = e2;
                                coil3.svg.internal.a.x("MixpanelAPI.Messages", "Exception tracking event " + aVar.f23494c, e);
                                iF = -3;
                            }
                        } catch (JSONException e3) {
                            e = e3;
                            str = null;
                        }
                    } else if (i2 == 4) {
                        f fVar = (f) message.obj;
                        String str2 = fVar.b;
                        str = fVar.f23498a;
                        iF = this.f23499a.f(str, str2);
                    } else {
                        if (i2 == 7) {
                            str = ((c) message.obj).f23498a;
                            this.f23499a.c(MPDbAdapter$Table.ANONYMOUS_PEOPLE, str);
                        } else {
                            if (i2 == 8) {
                                if (message.obj != null) {
                                    throw new ClassCastException();
                                }
                                throw null;
                            }
                            if (i2 == 2) {
                                i.a(this.f23502e.f23508g, "Flushing queue due to scheduled or forced flush");
                                h.a(this.f23502e);
                                str = (String) message.obj;
                                b(this.f23499a, str);
                            } else if (i2 == 6) {
                                str = ((c) message.obj).f23498a;
                                this.f23499a.c(MPDbAdapter$Table.EVENTS, str);
                                this.f23499a.c(MPDbAdapter$Table.PEOPLE, str);
                                this.f23499a.c(MPDbAdapter$Table.GROUPS, str);
                                this.f23499a.c(MPDbAdapter$Table.ANONYMOUS_PEOPLE, str);
                            } else {
                                if (i2 == 5) {
                                    coil3.svg.internal.a.a0("MixpanelAPI.Messages", "Worker received a hard kill. Dumping all events and force-killing. Thread id " + Thread.currentThread().getId());
                                    synchronized (this.f23502e.f23503a) {
                                        this.f23499a.f23554a.a();
                                        this.f23502e.b = null;
                                        Looper.myLooper().quit();
                                    }
                                } else if (i2 == 9) {
                                    in.swiggy.android.nux.fragments.b.c0((File) message.obj);
                                } else if (i2 == 10) {
                                    b bVar = (b) message.obj;
                                    a aVar2 = bVar.b;
                                    String str3 = bVar.f23498a;
                                    x xVar = bVar.f23496c;
                                    if (xVar.b(str3, !this.f23499a.f23554a.b)) {
                                        try {
                                            iA = a(aVar2);
                                            com.google.firebase.crashlytics.internal.concurrency.b bVar2 = bVar.f23497d;
                                            String str4 = aVar2.f23494c;
                                            JSONObject jSONObject = aVar2.b;
                                            l lVar = (l) bVar2.b;
                                            try {
                                                lVar.f23517e.post(new androidx.camera.camera2.internal.compat.g(26, lVar, str4, jSONObject));
                                            } catch (JSONException e4) {
                                                e = e4;
                                                coil3.svg.internal.a.x("MixpanelAPI.Messages", "Exception tracking event " + aVar2.f23494c, e);
                                            }
                                        } catch (JSONException e5) {
                                            e = e5;
                                        }
                                        xVar.i(str3);
                                    }
                                    iF = iA;
                                    str = str3;
                                } else {
                                    coil3.svg.internal.a.w("MixpanelAPI.Messages", "Unexpected message received by Mixpanel worker: " + message);
                                    iF = -3;
                                    str = null;
                                }
                                iF = -3;
                                str = null;
                            }
                        }
                        iF = -3;
                    }
                    iVar = this.f23502e.f23508g;
                    if ((iF < iVar.f23512d.f23531a || iF == -2) && this.f23501d <= 0 && str != null) {
                        i.a(iVar, "Flushing queue due to bulk upload limit (" + iF + ") for project " + str);
                        h.a(this.f23502e);
                        b(this.f23499a, str);
                        return;
                    }
                    if (iF > 0 || hasMessages(2, str)) {
                    }
                    i.a(this.f23502e.f23508g, "Queue depth " + iF + " - Adding flush in " + this.b);
                    if (this.b >= 0) {
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 2;
                        messageObtain.obj = str;
                        messageObtain.arg1 = 1;
                        sendMessageDelayed(messageObtain, this.b);
                        return;
                    }
                    return;
                }
                e eVar = (e) message.obj;
                MPDbAdapter$Table mPDbAdapter$Table = !eVar.b.has("$distinct_id") ? MPDbAdapter$Table.ANONYMOUS_PEOPLE : MPDbAdapter$Table.PEOPLE;
                i.a(this.f23502e.f23508g, "Queuing people record for sending later");
                i.a(this.f23502e.f23508g, "    " + eVar.toString());
                str = eVar.f23498a;
                iF = this.f23499a.b(eVar.b, str, mPDbAdapter$Table);
                if (!eVar.b.has("$distinct_id")) {
                    iF = 0;
                }
                iVar = this.f23502e.f23508g;
                if (iF < iVar.f23512d.f23531a) {
                    i.a(iVar, "Flushing queue due to bulk upload limit (" + iF + ") for project " + str);
                    h.a(this.f23502e);
                    b(this.f23499a, str);
                    return;
                }
                i.a(iVar, "Flushing queue due to bulk upload limit (" + iF + ") for project " + str);
                h.a(this.f23502e);
                b(this.f23499a, str);
                return;
                if (iF > 0) {
                }
            } catch (RuntimeException e6) {
                e = e6;
                coil3.svg.internal.a.x("MixpanelAPI.Messages", "Worker threw an unhandled exception", e);
                synchronized (this.f23502e.f23503a) {
                    this.f23502e.b = null;
                    try {
                        Looper.myLooper().quit();
                        coil3.svg.internal.a.x("MixpanelAPI.Messages", "Mixpanel will not process any more analytics messages", e);
                    } catch (Exception e7) {
                        coil3.svg.internal.a.x("MixpanelAPI.Messages", "Could not halt looper", e7);
                    }
                }
            }
        } catch (RuntimeException e8) {
            e = e8;
            coil3.svg.internal.a.x("MixpanelAPI.Messages", "Worker threw an unhandled exception", e);
            synchronized (this.f23502e.f23503a) {
                this.f23502e.b = null;
                Looper.myLooper().quit();
                coil3.svg.internal.a.x("MixpanelAPI.Messages", "Mixpanel will not process any more analytics messages", e);
            }
        }
    }
}
