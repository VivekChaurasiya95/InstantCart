package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.AttributionSource;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final int CONNECT_STATE_CONNECTED = 4;
    public static final int CONNECT_STATE_DISCONNECTED = 1;
    public static final int CONNECT_STATE_DISCONNECTING = 5;

    @NonNull
    public static final String DEFAULT_ACCOUNT = "<<default account>>";

    @NonNull
    public static final String KEY_PENDING_INTENT = "pendingIntent";
    private volatile String zzA;
    private volatile com.google.android.gms.common.wrappers.a zzB;
    n0 zza;
    final Handler zzb;

    @NonNull
    protected d zzc;
    private int zzf;
    private long zzg;
    private long zzh;
    private int zzi;
    private long zzj;
    private final Context zzl;
    private final Looper zzm;
    private final j zzn;
    private final com.google.android.gms.common.d zzo;
    private o zzr;
    private IInterface zzs;
    private g0 zzu;
    private final b zzw;
    private final c zzx;
    private final int zzy;
    private final String zzz;
    private static final Feature[] zze = new Feature[0];

    @NonNull
    public static final String[] GOOGLE_PLUS_REQUIRED_FEATURES = {"service_esmobile", "service_googleme"};
    private volatile String zzk = null;
    private final Object zzp = new Object();
    private final Object zzq = new Object();
    private final ArrayList zzt = new ArrayList();
    private int zzv = 1;
    private ConnectionResult zzC = null;
    private boolean zzD = false;
    private volatile zzj zzE = null;

    @NonNull
    protected AtomicInteger zzd = new AtomicInteger(0);

    public f(Context context, Looper looper, m0 m0Var, com.google.android.gms.common.d dVar, int i2, b bVar, c cVar, String str) {
        c0.j(context, "Context must not be null");
        this.zzl = context;
        c0.j(looper, "Looper must not be null");
        this.zzm = looper;
        c0.j(m0Var, "Supervisor must not be null");
        this.zzn = m0Var;
        c0.j(dVar, "API availability must not be null");
        this.zzo = dVar;
        this.zzb = new e0(this, looper);
        this.zzy = i2;
        this.zzw = bVar;
        this.zzx = cVar;
        this.zzz = str;
    }

    public final void a(int i2, IInterface iInterface) {
        n0 n0Var;
        c0.a((i2 == 4) == (iInterface != null));
        synchronized (this.zzp) {
            try {
                this.zzv = i2;
                this.zzs = iInterface;
                Bundle bundle = null;
                if (i2 == 1) {
                    g0 g0Var = this.zzu;
                    if (g0Var != null) {
                        j jVar = this.zzn;
                        String str = this.zza.f20785a;
                        c0.i(str);
                        String str2 = this.zza.b;
                        zza();
                        jVar.c(str, str2, g0Var, this.zza.f20786c);
                        this.zzu = null;
                    }
                } else if (i2 == 2 || i2 == 3) {
                    g0 g0Var2 = this.zzu;
                    if (g0Var2 != null && (n0Var = this.zza) != null) {
                        String str3 = n0Var.f20785a;
                        String str4 = n0Var.b;
                        StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 70 + String.valueOf(str4).length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append(str3);
                        sb.append(" on ");
                        sb.append(str4);
                        LogInstrumentation.e("GmsClient", sb.toString());
                        j jVar2 = this.zzn;
                        String str5 = this.zza.f20785a;
                        c0.i(str5);
                        String str6 = this.zza.b;
                        zza();
                        jVar2.c(str5, str6, g0Var2, this.zza.f20786c);
                        this.zzd.incrementAndGet();
                    }
                    g0 g0Var3 = new g0(this, this.zzd.get());
                    this.zzu = g0Var3;
                    n0 n0Var2 = (this.zzv != 3 || getLocalStartServiceAction() == null) ? new n0(getStartServicePackage(), getStartServiceAction(), getUseDynamicLookup()) : new n0(getContext().getPackageName(), getLocalStartServiceAction(), false);
                    this.zza = n0Var2;
                    if (n0Var2.f20786c && getMinApkVersion() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.zza.f20785a)));
                    }
                    j jVar3 = this.zzn;
                    String str7 = this.zza.f20785a;
                    c0.i(str7);
                    ConnectionResult connectionResultB = jVar3.b(new j0(str7, this.zza.b, this.zza.f20786c), g0Var3, zza(), getBindServiceExecutor());
                    if (!(connectionResultB.b == 0)) {
                        n0 n0Var3 = this.zza;
                        String str8 = n0Var3.f20785a;
                        String str9 = n0Var3.b;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str8).length() + 34 + String.valueOf(str9).length());
                        sb2.append("unable to connect to service: ");
                        sb2.append(str8);
                        sb2.append(" on ");
                        sb2.append(str9);
                        LogInstrumentation.w("GmsClient", sb2.toString());
                        int i3 = connectionResultB.b;
                        if (i3 == -1) {
                            i3 = 16;
                        }
                        if (connectionResultB.f20567c != null) {
                            bundle = new Bundle();
                            bundle.putParcelable(KEY_PENDING_INTENT, connectionResultB.f20567c);
                        }
                        zzb(i3, bundle, this.zzd.get());
                    }
                } else if (i2 == 4) {
                    c0.i(iInterface);
                    onConnectedLocked(iInterface);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void checkAvailabilityAndConnect() {
        int iC = this.zzo.c(this.zzl, getMinApkVersion());
        if (iC == 0) {
            connect(new com.google.android.exoplayer2.text.pgs.c(this));
        } else {
            a(1, null);
            triggerNotAvailable(new com.google.android.exoplayer2.text.pgs.c(this), iC, null);
        }
    }

    public final void checkConnected() {
        if (isConnected()) {
            return;
        }
        defpackage.e.f("Not connected. Call connect() and wait for onConnected() to be called.");
    }

    public void connect(@NonNull d dVar) {
        c0.j(dVar, "Connection progress callbacks cannot be null.");
        this.zzc = dVar;
        a(2, null);
    }

    public abstract IInterface createServiceInterface(IBinder iBinder);

    public void disconnect() {
        this.zzd.incrementAndGet();
        ArrayList arrayList = this.zzt;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    x xVar = (x) arrayList.get(i2);
                    synchronized (xVar) {
                        xVar.f20798a = null;
                    }
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.zzq) {
            this.zzr = null;
        }
        a(1, null);
    }

    public void dump(@NonNull String str, @NonNull FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @NonNull String[] strArr) {
        int i2;
        IInterface iInterface;
        o oVar;
        synchronized (this.zzp) {
            i2 = this.zzv;
            iInterface = this.zzs;
        }
        synchronized (this.zzq) {
            oVar = this.zzr;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        if (i2 == 1) {
            printWriter.print("DISCONNECTED");
        } else if (i2 == 2) {
            printWriter.print("REMOTE_CONNECTING");
        } else if (i2 == 3) {
            printWriter.print("LOCAL_CONNECTING");
        } else if (i2 == 4) {
            printWriter.print("CONNECTED");
        } else if (i2 != 5) {
            printWriter.print("UNKNOWN");
        } else {
            printWriter.print("DISCONNECTING");
        }
        printWriter.append(" mService=");
        if (iInterface == null) {
            printWriter.append("null");
        } else {
            printWriter.append((CharSequence) getServiceDescriptor()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(iInterface.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (oVar == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(oVar.asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.zzh > 0) {
            PrintWriter printWriterAppend = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j2 = this.zzh;
            String str2 = simpleDateFormat.format(new Date(j2));
            StringBuilder sb = new StringBuilder(String.valueOf(j2).length() + 1 + String.valueOf(str2).length());
            sb.append(j2);
            sb.append(" ");
            sb.append(str2);
            printWriterAppend.println(sb.toString());
        }
        if (this.zzg > r9) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            int i3 = this.zzf;
            if (i3 == 1) {
                printWriter.append("CAUSE_SERVICE_DISCONNECTED");
            } else if (i3 == 2) {
                printWriter.append("CAUSE_NETWORK_LOST");
            } else if (i3 != 3) {
                printWriter.append((CharSequence) String.valueOf(i3));
            } else {
                printWriter.append("CAUSE_DEAD_OBJECT_EXCEPTION");
            }
            PrintWriter printWriterAppend2 = printWriter.append(" lastSuspendedTime=");
            long j3 = this.zzg;
            String str3 = simpleDateFormat.format(new Date(j3));
            StringBuilder sb2 = new StringBuilder(String.valueOf(j3).length() + 1 + String.valueOf(str3).length());
            sb2.append(j3);
            sb2.append(" ");
            sb2.append(str3);
            printWriterAppend2.println(sb2.toString());
        }
        if (this.zzj > 0) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.x(this.zzi));
            PrintWriter printWriterAppend3 = printWriter.append(" lastFailedTime=");
            long j4 = this.zzj;
            String str4 = simpleDateFormat.format(new Date(j4));
            StringBuilder sb3 = new StringBuilder(String.valueOf(j4).length() + 1 + String.valueOf(str4).length());
            sb3.append(j4);
            sb3.append(" ");
            sb3.append(str4);
            printWriterAppend3.println(sb3.toString());
        }
    }

    public boolean enableLocalFallback() {
        return false;
    }

    public Account getAccount() {
        return null;
    }

    @NonNull
    public Feature[] getApiFeatures() {
        return zze;
    }

    public com.google.android.gms.common.wrappers.a getAttributionSourceWrapper() {
        return this.zzB;
    }

    public final Feature[] getAvailableFeatures() {
        zzj zzjVar = this.zzE;
        if (zzjVar == null) {
            return null;
        }
        return zzjVar.b;
    }

    public Executor getBindServiceExecutor() {
        return null;
    }

    public Bundle getConnectionHint() {
        return null;
    }

    @NonNull
    public final Context getContext() {
        return this.zzl;
    }

    @NonNull
    public String getEndpointPackageName() {
        n0 n0Var;
        if (isConnected() && (n0Var = this.zza) != null) {
            return n0Var.b;
        }
        kotlinx.io.a.s("Failed to connect when checking package");
        return null;
    }

    public int getGCoreServiceId() {
        return this.zzy;
    }

    @NonNull
    public Bundle getGetServiceRequestExtraArgs() {
        return new Bundle();
    }

    public String getLastDisconnectMessage() {
        return this.zzk;
    }

    public String getLocalStartServiceAction() {
        return null;
    }

    @NonNull
    public final Looper getLooper() {
        return this.zzm;
    }

    public abstract int getMinApkVersion();

    public void getRemoteService(l lVar, @NonNull Set<Scope> set) {
        AttributionSource attributionSource;
        Bundle getServiceRequestExtraArgs = getGetServiceRequestExtraArgs();
        String attributionTag = (Build.VERSION.SDK_INT < 31 || this.zzB == null || (attributionSource = this.zzB.f20904a) == null || attributionSource.getAttributionTag() == null) ? this.zzA : attributionSource.getAttributionTag();
        String str = attributionTag;
        int i2 = this.zzy;
        int i3 = com.google.android.gms.common.d.f20695a;
        Scope[] scopeArr = GetServiceRequest.o;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.p;
        GetServiceRequest getServiceRequest = new GetServiceRequest(6, i2, i3, null, null, scopeArr, bundle, null, featureArr, featureArr, true, 0, false, str);
        getServiceRequest.f20727d = this.zzl.getPackageName();
        getServiceRequest.f20730g = getServiceRequestExtraArgs;
        if (set != null) {
            getServiceRequest.f20729f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (requiresSignIn()) {
            Account account = getAccount();
            if (account == null) {
                account = new Account(DEFAULT_ACCOUNT, "com.google");
            }
            getServiceRequest.f20731h = account;
            if (lVar != null) {
                getServiceRequest.f20728e = lVar.asBinder();
            }
        } else if (requiresAccount()) {
            getServiceRequest.f20731h = getAccount();
        }
        getServiceRequest.f20732i = zze;
        getServiceRequest.f20733j = getApiFeatures();
        if (usesClientTelemetry()) {
            getServiceRequest.f20736m = true;
        }
        try {
            synchronized (this.zzq) {
                try {
                    o oVar = this.zzr;
                    if (oVar != null) {
                        ((y) oVar).d(new f0(this, this.zzd.get()), getServiceRequest);
                    } else {
                        LogInstrumentation.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (DeadObjectException e2) {
            LogInstrumentation.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            triggerConnectionSuspended(3);
        } catch (RemoteException e3) {
            e = e3;
            LogInstrumentation.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            onPostInitHandler(8, null, null, this.zzd.get());
        } catch (SecurityException e4) {
            throw e4;
        } catch (RuntimeException e5) {
            e = e5;
            LogInstrumentation.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            onPostInitHandler(8, null, null, this.zzd.get());
        }
    }

    public Set getScopes() {
        return Collections.EMPTY_SET;
    }

    @NonNull
    public final IInterface getService() throws DeadObjectException {
        IInterface iInterface;
        synchronized (this.zzp) {
            try {
                if (this.zzv == 5) {
                    throw new DeadObjectException();
                }
                checkConnected();
                IInterface iInterface2 = this.zzs;
                c0.j(iInterface2, "Client is connected but service is null");
                iInterface = iInterface2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public IBinder getServiceBrokerBinder() {
        synchronized (this.zzq) {
            try {
                o oVar = this.zzr;
                if (oVar == null) {
                    return null;
                }
                return oVar.asBinder();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract String getServiceDescriptor();

    @NonNull
    public Intent getSignInIntent() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    public abstract String getStartServiceAction();

    @NonNull
    public String getStartServicePackage() {
        return "com.google.android.gms";
    }

    public ConnectionTelemetryConfiguration getTelemetryConfiguration() {
        zzj zzjVar = this.zzE;
        if (zzjVar == null) {
            return null;
        }
        return zzjVar.f20818d;
    }

    public boolean getUseDynamicLookup() {
        return getMinApkVersion() >= 211700000;
    }

    public boolean hasConnectionInfo() {
        return this.zzE != null;
    }

    public boolean isConnected() {
        boolean z;
        synchronized (this.zzp) {
            z = this.zzv == 4;
        }
        return z;
    }

    public boolean isConnecting() {
        boolean z;
        synchronized (this.zzp) {
            int i2 = this.zzv;
            z = true;
            if (i2 != 2 && i2 != 3) {
                z = false;
            }
        }
        return z;
    }

    public void onConnectedLocked(@NonNull IInterface iInterface) {
        this.zzh = System.currentTimeMillis();
    }

    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        this.zzi = connectionResult.b;
        this.zzj = System.currentTimeMillis();
    }

    public void onConnectionSuspended(int i2) {
        this.zzf = i2;
        this.zzg = System.currentTimeMillis();
    }

    public void onPostInitHandler(int i2, IBinder iBinder, Bundle bundle, int i3) {
        h0 h0Var = new h0(this, i2, iBinder, bundle);
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(1, i3, -1, h0Var));
    }

    public void onUserSignOut(@NonNull e eVar) {
        ((f.b) eVar).G();
    }

    public boolean providesSignIn() {
        return false;
    }

    public boolean requiresAccount() {
        return false;
    }

    public boolean requiresGooglePlayServices() {
        return true;
    }

    public boolean requiresSignIn() {
        return false;
    }

    public void setAttributionSourceWrapper(@NonNull com.google.android.gms.common.wrappers.a aVar) {
        this.zzB = aVar;
    }

    public void setAttributionTag(@NonNull String str) {
        this.zzA = str;
    }

    public void triggerConnectionSuspended(int i2) {
        int i3 = this.zzd.get();
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(6, i3, i2));
    }

    public void triggerNotAvailable(@NonNull d dVar, int i2, PendingIntent pendingIntent) {
        c0.j(dVar, "Connection progress callbacks cannot be null.");
        this.zzc = dVar;
        int i3 = this.zzd.get();
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(3, i3, i2, pendingIntent));
    }

    public boolean usesClientTelemetry() {
        return false;
    }

    @NonNull
    public final String zza() {
        String str = this.zzz;
        return str == null ? this.zzl.getClass().getName() : str;
    }

    public final void zzb(int i2, Bundle bundle, int i3) {
        i0 i0Var = new i0(this, i2, bundle);
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(7, i3, -1, i0Var));
    }

    public final void zzc(zzj zzjVar) {
        this.zzE = zzjVar;
        if (usesClientTelemetry()) {
            ConnectionTelemetryConfiguration connectionTelemetryConfiguration = zzjVar.f20818d;
            q qVarA = q.a();
            RootTelemetryConfiguration rootTelemetryConfigurationB1 = connectionTelemetryConfiguration == null ? null : connectionTelemetryConfiguration.B1();
            synchronized (qVarA) {
                try {
                    if (rootTelemetryConfigurationB1 == null) {
                        qVarA.f20790a = q.f20789c;
                        return;
                    }
                    RootTelemetryConfiguration rootTelemetryConfiguration = (RootTelemetryConfiguration) qVarA.f20790a;
                    if (rootTelemetryConfiguration == null || rootTelemetryConfiguration.f20745a < rootTelemetryConfigurationB1.f20745a) {
                        qVarA.f20790a = rootTelemetryConfigurationB1;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final /* synthetic */ void zzd(int i2, IInterface iInterface) {
        a(i2, null);
    }

    public final /* synthetic */ boolean zze(int i2, int i3, IInterface iInterface) {
        synchronized (this.zzp) {
            try {
                if (this.zzv != i2) {
                    return false;
                }
                a(i3, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ void zzf(int i2) {
        int i3;
        int i4;
        synchronized (this.zzp) {
            i3 = this.zzv;
        }
        if (i3 == 3) {
            this.zzD = true;
            i4 = 5;
        } else {
            i4 = 4;
        }
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(i4, this.zzd.get(), 16));
    }

    public final /* synthetic */ boolean zzg() {
        if (this.zzD || TextUtils.isEmpty(getServiceDescriptor()) || TextUtils.isEmpty(getLocalStartServiceAction())) {
            return false;
        }
        try {
            Class.forName(getServiceDescriptor());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public final /* synthetic */ Object zzh() {
        return this.zzq;
    }

    public final /* synthetic */ void zzi(o oVar) {
        this.zzr = oVar;
    }

    public final /* synthetic */ ArrayList zzj() {
        return this.zzt;
    }

    public final /* synthetic */ b zzk() {
        return this.zzw;
    }

    public final /* synthetic */ c zzl() {
        return this.zzx;
    }

    public final /* synthetic */ ConnectionResult zzm() {
        return this.zzC;
    }

    public final /* synthetic */ void zzn(ConnectionResult connectionResult) {
        this.zzC = connectionResult;
    }

    public final /* synthetic */ boolean zzo() {
        return this.zzD;
    }

    public void disconnect(@NonNull String str) {
        this.zzk = str;
        disconnect();
    }
}
