package androidx.core.app;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class z0 implements Handler.Callback, ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9701a;
    public final Handler b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f9702c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashSet f9703d = new HashSet();

    public z0(Context context) {
        this.f9701a = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(y0 y0Var) {
        boolean z;
        ArrayDeque arrayDeque = y0Var.f9687d;
        ComponentName componentName = y0Var.f9685a;
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Processing component " + componentName + ", " + arrayDeque.size() + " queued tasks");
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (y0Var.b) {
            z = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.f9701a;
            boolean zBindService = context.bindService(component, this, 33);
            y0Var.b = zBindService;
            if (zBindService) {
                y0Var.f9688e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                context.unbindService(this);
            }
            z = y0Var.b;
        }
        if (!z || y0Var.f9686c == null) {
            c(y0Var);
            return;
        }
        while (true) {
            w0 w0Var = (w0) arrayDeque.peek();
            if (w0Var == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Sending task " + w0Var);
                }
                w0Var.a(y0Var.f9686c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Remote service has died: " + componentName);
                }
            } catch (RemoteException e2) {
                Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e2);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        c(y0Var);
    }

    public final void b(w0 w0Var) {
        this.b.obtainMessage(0, w0Var).sendToTarget();
    }

    public final void c(y0 y0Var) {
        ComponentName componentName = y0Var.f9685a;
        ArrayDeque arrayDeque = y0Var.f9687d;
        Handler handler = this.b;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i2 = y0Var.f9688e;
        int i3 = i2 + 1;
        y0Var.f9688e = i3;
        if (i3 <= 6) {
            int i4 = (1 << i2) * 1000;
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Scheduling retry for " + i4 + " ms");
            }
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i4);
            return;
        }
        Log.w("NotifManCompat", "Giving up on delivering " + arrayDeque.size() + " tasks to " + componentName + " after " + y0Var.f9688e + " retries");
        arrayDeque.clear();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i2 = message.what;
        android.support.v4.app.c cVar = null;
        if (i2 == 0) {
            w0 w0Var = (w0) message.obj;
            String string = Settings.Secure.getString(this.f9701a.getContentResolver(), "enabled_notification_listeners");
            synchronized (a1.f9588c) {
                if (string != null) {
                    try {
                        if (!string.equals(a1.f9589d)) {
                            String[] strArrSplit = string.split(":", -1);
                            HashSet hashSet2 = new HashSet(strArrSplit.length);
                            for (String str : strArrSplit) {
                                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                                if (componentNameUnflattenFromString != null) {
                                    hashSet2.add(componentNameUnflattenFromString.getPackageName());
                                }
                            }
                            a1.f9590e = hashSet2;
                            a1.f9589d = string;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                hashSet = a1.f9590e;
            }
            if (!hashSet.equals(this.f9703d)) {
                this.f9703d = hashSet;
                List<ResolveInfo> listQueryIntentServices = this.f9701a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet<ComponentName> hashSet3 = new HashSet();
                for (ResolveInfo resolveInfo : listQueryIntentServices) {
                    if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet3.add(componentName);
                        }
                    }
                }
                for (ComponentName componentName2 : hashSet3) {
                    if (!this.f9702c.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                        }
                        this.f9702c.put(componentName2, new y0(componentName2));
                    }
                }
                Iterator it = this.f9702c.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!hashSet3.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                        }
                        y0 y0Var = (y0) entry.getValue();
                        if (y0Var.b) {
                            this.f9701a.unbindService(this);
                            y0Var.b = false;
                        }
                        y0Var.f9686c = null;
                        it.remove();
                    }
                }
            }
            for (y0 y0Var2 : this.f9702c.values()) {
                y0Var2.f9687d.add(w0Var);
                a(y0Var2);
            }
        } else if (i2 == 1) {
            x0 x0Var = (x0) message.obj;
            ComponentName componentName3 = x0Var.f9684a;
            IBinder iBinder = x0Var.b;
            y0 y0Var3 = (y0) this.f9702c.get(componentName3);
            if (y0Var3 != null) {
                int i3 = android.support.v4.app.b.f78a;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(android.support.v4.app.c.a0);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof android.support.v4.app.c)) {
                        android.support.v4.app.a aVar = new android.support.v4.app.a();
                        aVar.f77a = iBinder;
                        cVar = aVar;
                    } else {
                        cVar = (android.support.v4.app.c) iInterfaceQueryLocalInterface;
                    }
                }
                y0Var3.f9686c = cVar;
                y0Var3.f9688e = 0;
                a(y0Var3);
                return true;
            }
        } else if (i2 == 2) {
            y0 y0Var4 = (y0) this.f9702c.get((ComponentName) message.obj);
            if (y0Var4 != null) {
                if (y0Var4.b) {
                    this.f9701a.unbindService(this);
                    y0Var4.b = false;
                }
                y0Var4.f9686c = null;
                return true;
            }
        } else {
            if (i2 != 3) {
                return false;
            }
            y0 y0Var5 = (y0) this.f9702c.get((ComponentName) message.obj);
            if (y0Var5 != null) {
                a(y0Var5);
                return true;
            }
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Connected to service " + componentName);
        }
        this.b.obtainMessage(1, new x0(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Disconnected from service " + componentName);
        }
        this.b.obtainMessage(2, componentName).sendToTarget();
    }
}
