package androidx.compose.foundation.text.input.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.SparseIntArray;
import android.view.View;
import android.view.WindowInsetsAnimation;
import android.view.inputmethod.InputMethodManager;
import androidx.collection.w;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.node.f0;
import androidx.core.view.q1;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.google.android.gms.cloudmessaging.zzd;
import com.google.android.gms.common.internal.c0;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class n implements kotlin.properties.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4809a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4810c;

    public n(int i2) {
        this.f4809a = i2;
        switch (i2) {
            case 3:
                this.b = new com.moengage.firebase.a(3);
                this.f4810c = new w(16);
                break;
            case 6:
                this.b = new com.bumptech.glide.load.engine.bitmap_recycle.d(null);
                this.f4810c = new HashMap();
                break;
            case 7:
                this.b = new AtomicReference();
                this.f4810c = new androidx.collection.g(0);
                break;
            case 9:
                com.google.android.gms.common.c cVar = com.google.android.gms.common.c.f20694d;
                this.b = new SparseIntArray();
                this.f4810c = cVar;
                break;
        }
    }

    public Object a(com.bumptech.glide.load.engine.bitmap_recycle.j jVar) {
        HashMap map = (HashMap) this.f4810c;
        com.bumptech.glide.load.engine.bitmap_recycle.d dVar = (com.bumptech.glide.load.engine.bitmap_recycle.d) map.get(jVar);
        if (dVar == null) {
            dVar = new com.bumptech.glide.load.engine.bitmap_recycle.d(jVar);
            map.put(jVar, dVar);
        } else {
            jVar.a();
        }
        com.bumptech.glide.load.engine.bitmap_recycle.d dVar2 = dVar.f15154d;
        dVar2.f15153c = dVar.f15153c;
        dVar.f15153c.f15154d = dVar2;
        com.bumptech.glide.load.engine.bitmap_recycle.d dVar3 = (com.bumptech.glide.load.engine.bitmap_recycle.d) this.b;
        dVar.f15154d = dVar3;
        com.bumptech.glide.load.engine.bitmap_recycle.d dVar4 = dVar3.f15153c;
        dVar.f15153c = dVar4;
        dVar4.f15154d = dVar;
        dVar.f15154d.f15153c = dVar;
        ArrayList arrayList = dVar.b;
        int size = arrayList != null ? arrayList.size() : 0;
        if (size > 0) {
            return dVar.b.remove(size - 1);
        }
        return null;
    }

    public InputMethodManager b() {
        return (InputMethodManager) ((Lazy) this.f4810c).getF87262a();
    }

    public z0 c() {
        return (z0) ((w2) ((h1) this.f4810c)).getValue();
    }

    public void d(com.bumptech.glide.load.engine.bitmap_recycle.j jVar, Object obj) {
        HashMap map = (HashMap) this.f4810c;
        com.bumptech.glide.load.engine.bitmap_recycle.d dVar = (com.bumptech.glide.load.engine.bitmap_recycle.d) map.get(jVar);
        if (dVar == null) {
            dVar = new com.bumptech.glide.load.engine.bitmap_recycle.d(jVar);
            dVar.f15154d = dVar;
            com.bumptech.glide.load.engine.bitmap_recycle.d dVar2 = (com.bumptech.glide.load.engine.bitmap_recycle.d) this.b;
            dVar.f15154d = dVar2.f15154d;
            dVar.f15153c = dVar2;
            dVar2.f15154d = dVar;
            dVar.f15154d.f15153c = dVar;
            map.put(jVar, dVar);
        } else {
            jVar.a();
        }
        if (dVar.b == null) {
            dVar.b = new ArrayList();
        }
        dVar.b.add(obj);
    }

    public Object e() {
        com.bumptech.glide.load.engine.bitmap_recycle.d dVar = (com.bumptech.glide.load.engine.bitmap_recycle.d) this.b;
        com.bumptech.glide.load.engine.bitmap_recycle.d dVar2 = dVar.f15154d;
        while (true) {
            boolean zEquals = dVar2.equals(dVar);
            Object obj = dVar2.f15152a;
            if (zEquals) {
                return null;
            }
            ArrayList arrayList = dVar2.b;
            int size = arrayList != null ? arrayList.size() : 0;
            Object objRemove = size > 0 ? dVar2.b.remove(size - 1) : null;
            if (objRemove != null) {
                return objRemove;
            }
            com.bumptech.glide.load.engine.bitmap_recycle.d dVar3 = dVar2.f15154d;
            dVar3.f15153c = dVar2.f15153c;
            dVar2.f15153c.f15154d = dVar3;
            ((HashMap) this.f4810c).remove(obj);
            ((com.bumptech.glide.load.engine.bitmap_recycle.j) obj).a();
            dVar2 = dVar2.f15154d;
        }
    }

    public int f(Context context, com.google.android.gms.common.api.g gVar) {
        int i2;
        c0.i(context);
        c0.i(gVar);
        int iC = 0;
        if (!gVar.requiresGooglePlayServices()) {
            return 0;
        }
        int minApkVersion = gVar.getMinApkVersion();
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(minApkVersion, -1);
        }
        if (i2 != -1) {
            return i2;
        }
        SparseIntArray sparseIntArray2 = (SparseIntArray) this.b;
        synchronized (sparseIntArray2) {
            int i3 = 0;
            while (true) {
                try {
                    if (i3 >= sparseIntArray2.size()) {
                        iC = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray2.keyAt(i3);
                    if (iKeyAt > minApkVersion && sparseIntArray2.get(iKeyAt) == 0) {
                        break;
                    }
                    i3++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (iC == -1) {
                iC = ((com.google.android.gms.common.c) this.f4810c).c(context, minApkVersion);
            }
            sparseIntArray2.put(minApkVersion, iC);
        }
        return iC;
    }

    @Override // kotlin.properties.d
    public Object getValue(Object obj, kotlin.reflect.k kVar) {
        kVar.getClass();
        in.swiggy.android.differentialapps.b bVar = (in.swiggy.android.differentialapps.b) this.f4810c;
        String str = (String) this.b;
        ((in.swiggy.android.differentialapps.c) bVar).getClass();
        return str.concat("/support");
    }

    public String toString() {
        switch (this.f4809a) {
            case 4:
                return "Bounds{lower=" + ((androidx.core.graphics.c) this.b) + " upper=" + ((androidx.core.graphics.c) this.f4810c) + "}";
            case 6:
                StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
                com.bumptech.glide.load.engine.bitmap_recycle.d dVar = (com.bumptech.glide.load.engine.bitmap_recycle.d) this.b;
                com.bumptech.glide.load.engine.bitmap_recycle.d dVar2 = dVar.f15153c;
                boolean z = false;
                while (!dVar2.equals(dVar)) {
                    sb.append('{');
                    sb.append(dVar2.f15152a);
                    sb.append(':');
                    ArrayList arrayList = dVar2.b;
                    sb.append(arrayList != null ? arrayList.size() : 0);
                    sb.append("}, ");
                    dVar2 = dVar2.f15153c;
                    z = true;
                }
                if (z) {
                    sb.delete(sb.length() - 2, sb.length());
                }
                sb.append(" )");
                return sb.toString();
            case 10:
                StringBuilder sb2 = new StringBuilder("DeviceAttribute(name='");
                sb2.append((String) this.b);
                sb2.append("', value='");
                return androidx.camera.camera2.internal.l.v(sb2, (String) this.f4810c, "')");
            default:
                return super.toString();
        }
    }

    public n(IBinder iBinder) throws RemoteException {
        this.f4809a = 8;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.f4810c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.f4810c = new zzd(iBinder);
            this.b = null;
        } else {
            LogInstrumentation.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            com.facebook.appevents.h.c();
            throw null;
        }
    }

    public n(String str, in.swiggy.android.differentialapps.b bVar) {
        this.f4809a = 12;
        bVar.getClass();
        this.b = str;
        this.f4810c = bVar;
    }

    public n(dagger.a aVar, in.swiggy.android.mvvm.home.viewmodel.w wVar, LifecycleCoroutineScope lifecycleCoroutineScope) {
        this.f4809a = 13;
        wVar.getClass();
        lifecycleCoroutineScope.getClass();
        this.b = aVar;
        this.f4810c = lifecycleCoroutineScope;
    }

    public n(String str, String str2) {
        this.f4809a = 10;
        str.getClass();
        str2.getClass();
        this.b = str;
        this.f4810c = str2;
    }

    public n(Context context, com.moengage.core.internal.model.t tVar) {
        this.f4809a = 11;
        tVar.getClass();
        this.b = context;
        this.f4810c = tVar;
    }

    public n(f0 f0Var, z0 z0Var) {
        this.f4809a = 2;
        this.b = f0Var;
        this.f4810c = androidx.compose.runtime.t.p(z0Var);
    }

    public n(androidx.room.u uVar) {
        this.f4809a = 5;
        this.b = uVar;
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        setNewSetFromMap.getClass();
        this.f4810c = setNewSetFromMap;
    }

    public n(View view) {
        this.f4809a = 0;
        this.b = view;
        this.f4810c = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new androidx.compose.foundation.relocation.b(this, 5));
    }

    public n(androidx.core.graphics.c cVar, androidx.core.graphics.c cVar2) {
        this.f4809a = 4;
        this.b = cVar;
        this.f4810c = cVar2;
    }

    public n(WindowInsetsAnimation.Bounds bounds) {
        this.f4809a = 4;
        this.b = q1.g(bounds);
        this.f4810c = q1.f(bounds);
    }
}
