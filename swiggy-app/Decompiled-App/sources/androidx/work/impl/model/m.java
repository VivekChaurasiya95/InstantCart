package androidx.work.impl.model;

import android.R;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import androidx.collection.z0;
import androidx.compose.material.f1;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.k2;
import androidx.recyclerview.widget.w1;
import com.bumptech.glide.load.engine.c0;
import com.caverock.androidsvg.q1;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.ranges.IntRange;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public class m implements OnCompleteListener, com.bumptech.glide.load.resource.transcode.a, kotlin.properties.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f12634a;
    public Object b;

    public m(LinkedHashMap linkedHashMap) {
        this.f12634a = new LinkedHashMap();
        new HashMap();
        Set<Map.Entry> setEntrySet = linkedHashMap.entrySet();
        int iA = o0.a(b0.q(setEntrySet, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Map.Entry entry : setEntrySet) {
            String str = (String) entry.getKey();
            IntRange intRange = (IntRange) entry.getValue();
            linkedHashMap2.put(new in.swiggy.android.mediabucketizer.datastructure.b(intRange.f87487a, intRange.b), str);
        }
        TreeMap treeMap = new TreeMap(new androidx.recyclerview.widget.y(1));
        treeMap.putAll(linkedHashMap2);
        for (Map.Entry entry2 : treeMap.entrySet()) {
            Object value = entry2.getValue();
            value.getClass();
            ((LinkedHashMap) this.f12634a).put(new in.swiggy.android.mediabucketizer.datastructure.b(((in.swiggy.android.mediabucketizer.datastructure.b) entry2.getKey()).f55627a, ((in.swiggy.android.mediabucketizer.datastructure.b) entry2.getKey()).b), (String) value);
        }
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) this.f12634a;
        ArrayList arrayList = new ArrayList(linkedHashMap3.size());
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            in.swiggy.android.mediabucketizer.datastructure.b bVar = (in.swiggy.android.mediabucketizer.datastructure.b) entry3.getKey();
            arrayList.add(new in.swiggy.android.mediabucketizer.datastructure.a((String) entry3.getValue(), new IntRange(bVar.f55627a, bVar.b, 1)));
        }
        this.b = arrayList;
    }

    public void a(w1 w1Var, f1 f1Var) {
        z0 z0Var = (z0) this.f12634a;
        k2 k2VarA = (k2) z0Var.get(w1Var);
        if (k2VarA == null) {
            k2VarA = k2.a();
            z0Var.put(w1Var, k2VarA);
        }
        k2VarA.f11500c = f1Var;
        k2VarA.f11499a |= 8;
    }

    public boolean b(Runnable runnable) {
        Lazy lazy = (Lazy) this.f12634a;
        try {
            if (!((ExecutorService) lazy.getF87262a()).isShutdown()) {
                ((ExecutorService) lazy.getF87262a()).execute(runnable);
                return true;
            }
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.data.userattributes.f(this, 22), 7);
            return false;
        } catch (Throwable th) {
            Lazy lazy3 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.data.userattributes.f(this, 23), 4);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    public CctBackendFactory c(String str) {
        Bundle bundle;
        Map map;
        Object obj;
        if (((Map) this.b) == null) {
            Context context = (Context) this.f12634a;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    LogInstrumentation.w("BackendRegistry", "Context has no PackageManager.");
                } else {
                    ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                    if (serviceInfo == null) {
                        LogInstrumentation.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                    } else {
                        bundle = serviceInfo.metaData;
                    }
                    if (bundle == null) {
                        LogInstrumentation.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        map = Collections.EMPTY_MAP;
                    } else {
                        HashMap map2 = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            obj = bundle.get(str2);
                            if (!(obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String strTrim = str3.trim();
                                    if (!strTrim.isEmpty()) {
                                        map2.put(strTrim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        map = map2;
                    }
                    this.b = map;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                LogInstrumentation.w("BackendRegistry", "Application info not found.");
            }
            bundle = null;
            if (bundle == null) {
                LogInstrumentation.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                map = Collections.EMPTY_MAP;
            } else {
                HashMap map3 = new HashMap();
                while (r6.hasNext()) {
                    obj = bundle.get(str2);
                    if (!(obj instanceof String)) {
                    }
                }
                map = map3;
            }
            this.b = map;
        }
        String str4 = (String) ((Map) this.b).get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e2) {
            LogInstrumentation.w("BackendRegistry", "Class " + str4 + " is not found.", e2);
            return null;
        } catch (IllegalAccessException e3) {
            LogInstrumentation.w("BackendRegistry", "Could not instantiate " + str4 + CLConstants.DOT_SALT_DELIMETER, e3);
            return null;
        } catch (InstantiationException e4) {
            LogInstrumentation.w("BackendRegistry", "Could not instantiate " + str4 + CLConstants.DOT_SALT_DELIMETER, e4);
            return null;
        } catch (NoSuchMethodException e5) {
            LogInstrumentation.w("BackendRegistry", "Could not instantiate ".concat(str4), e5);
            return null;
        } catch (InvocationTargetException e6) {
            LogInstrumentation.w("BackendRegistry", "Could not instantiate ".concat(str4), e6);
            return null;
        }
    }

    public com.bumptech.glide.o d(Context context, com.bumptech.glide.c cVar, Lifecycle lifecycle, FragmentManager fragmentManager, boolean z) {
        com.bumptech.glide.util.n.a();
        com.bumptech.glide.util.n.a();
        HashMap map = (HashMap) this.f12634a;
        com.bumptech.glide.o oVar = (com.bumptech.glide.o) map.get(lifecycle);
        if (oVar != null) {
            return oVar;
        }
        com.bumptech.glide.manager.h hVar = new com.bumptech.glide.manager.h(lifecycle);
        com.bumptech.glide.o oVarF = ((com.google.android.material.shape.e) this.b).f(cVar, hVar, new com.moengage.pushbase.a(15, this, fragmentManager), context);
        map.put(lifecycle, oVarF);
        hVar.s(new com.bumptech.glide.manager.j(this, lifecycle));
        if (z) {
            oVarF.onStart();
        }
        return oVarF;
    }

    public String e(String str) {
        String str2 = (String) this.b;
        Resources resources = (Resources) this.f12634a;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public void f() {
        int i2;
        TypedValue typedValue = new TypedValue();
        BaseMvvmActivity baseMvvmActivity = (BaseMvvmActivity) this.f12634a;
        Resources.Theme theme = baseMvvmActivity.getTheme();
        theme.resolveAttribute(androidx.core.splashscreen.a.windowSplashScreenBackground, typedValue, true);
        if (theme.resolveAttribute(androidx.core.splashscreen.a.windowSplashScreenAnimatedIcon, typedValue, true)) {
            theme.getDrawable(typedValue.resourceId);
        }
        theme.resolveAttribute(androidx.core.splashscreen.a.splashScreenIconSize, typedValue, true);
        if (!theme.resolveAttribute(androidx.core.splashscreen.a.postSplashScreenTheme, typedValue, true) || (i2 = typedValue.resourceId) == 0) {
            return;
        }
        baseMvvmActivity.setTheme(i2);
    }

    public void g(String str) {
        ArrayList arrayList = (ArrayList) this.f12634a;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f12634a = arrayList;
        } else {
            arrayList.clear();
        }
        i(str, arrayList);
    }

    @Override // kotlin.properties.d
    public Object getValue(Object obj, kotlin.reflect.k kVar) {
        kVar.getClass();
        in.swiggy.android.differentialapps.b bVar = (in.swiggy.android.differentialapps.b) this.b;
        String str = (String) this.f12634a;
        ((in.swiggy.android.differentialapps.c) bVar).getClass();
        return str.concat("/privacy-policy");
    }

    @Override // com.bumptech.glide.load.resource.transcode.a
    public c0 h(c0 c0Var, com.bumptech.glide.load.g gVar) {
        c0Var.getClass();
        gVar.getClass();
        Object obj = c0Var.get();
        obj.getClass();
        q1 q1Var = (q1) obj;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) Math.ceil(q1Var.d()), (int) Math.ceil(q1Var.c()), Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        q1Var.f(new Canvas(bitmapCreateBitmap), null);
        Resources resources = (Resources) this.f12634a;
        com.bumptech.glide.load.resource.bitmap.d dVarE = com.bumptech.glide.load.resource.bitmap.d.e(bitmapCreateBitmap, (com.bumptech.glide.load.engine.bitmap_recycle.b) this.b);
        if (dVarE == null) {
            return null;
        }
        return new com.bumptech.glide.load.resource.bitmap.d(resources, dVarE);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 9221. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public void i(java.lang.String r23, java.util.ArrayList r24) {
        /*
            Method dump skipped, instruction units count: 922
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.model.m.i(java.lang.String, java.util.ArrayList):void");
    }

    public f1 j(w1 w1Var, int i2) {
        k2 k2Var;
        f1 f1Var;
        z0 z0Var = (z0) this.f12634a;
        int iD = z0Var.d(w1Var);
        if (iD >= 0 && (k2Var = (k2) z0Var.k(iD)) != null) {
            int i3 = k2Var.f11499a;
            if ((i3 & i2) != 0) {
                int i4 = i3 & (~i2);
                k2Var.f11499a = i4;
                if (i2 == 4) {
                    f1Var = k2Var.b;
                } else if (i2 == 8) {
                    f1Var = k2Var.f11500c;
                } else {
                    com.google.gson.internal.c.t("Must provide flag PRE or POST");
                }
                if ((i4 & 12) == 0) {
                    z0Var.i(iD);
                    k2Var.f11499a = 0;
                    k2Var.b = null;
                    k2Var.f11500c = null;
                    k2.f11498d.a(k2Var);
                }
                return f1Var;
            }
        }
        return null;
    }

    public void k(w1 w1Var) {
        k2 k2Var = (k2) ((z0) this.f12634a).get(w1Var);
        if (k2Var == null) {
            return;
        }
        k2Var.f11499a &= -2;
    }

    public void l(w1 w1Var) {
        androidx.collection.u uVar = (androidx.collection.u) this.b;
        for (int iH = uVar.h() - 1; iH >= 0; iH--) {
            if (w1Var == uVar.i(iH)) {
                Object[] objArr = uVar.f2199c;
                Object obj = objArr[iH];
                Object obj2 = androidx.collection.v.f2202a;
                if (obj == obj2) {
                    break;
                }
                objArr[iH] = obj2;
                uVar.f2198a = true;
                break;
            }
        }
        k2 k2Var = (k2) ((z0) this.f12634a).remove(w1Var);
        if (k2Var != null) {
            k2Var.f11499a = 0;
            k2Var.b = null;
            k2Var.f11500c = null;
            k2.f11498d.a(k2Var);
        }
    }

    public void m(androidx.core.splashscreen.f fVar) {
        this.b = fVar;
        View viewFindViewById = ((BaseMvvmActivity) this.f12634a).findViewById(R.id.content);
        viewFindViewById.getViewTreeObserver().addOnPreDrawListener(new androidx.core.splashscreen.b(0, this, viewFindViewById));
    }

    public void n(androidx.work.impl.k kVar, z zVar) {
        kVar.getClass();
        ((androidx.work.impl.utils.taskexecutor.a) this.b).a(new androidx.work.impl.d(1, this, kVar, zVar));
    }

    public void o(androidx.work.impl.k kVar, int i2) {
        kVar.getClass();
        ((androidx.work.impl.utils.taskexecutor.a) this.b).a(new androidx.work.impl.utils.o((androidx.work.impl.e) this.f12634a, kVar, false, i2));
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        com.google.android.play.integrity.internal.e eVar = (com.google.android.play.integrity.internal.e) this.f12634a;
        com.google.android.gms.tasks.i iVar = (com.google.android.gms.tasks.i) this.b;
        synchronized (eVar.f22876f) {
            eVar.f22875e.remove(iVar);
        }
    }

    public boolean p(Runnable runnable) {
        Lazy lazy = (Lazy) this.b;
        try {
            if (!((ExecutorService) lazy.getF87262a()).isShutdown()) {
                ((ExecutorService) lazy.getF87262a()).submit(runnable);
                return true;
            }
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.data.userattributes.f(this, 20), 7);
            return false;
        } catch (Throwable th) {
            Lazy lazy3 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.data.userattributes.f(this, 21), 4);
            return false;
        }
    }

    public m(androidx.work.impl.e eVar, androidx.work.impl.utils.taskexecutor.a aVar) {
        eVar.getClass();
        aVar.getClass();
        this.f12634a = eVar;
        this.b = aVar;
    }

    public m(int i2) {
        switch (i2) {
            case 2:
                this.f12634a = new androidx.compose.runtime.collection.c(new Reference[16]);
                this.b = new ReferenceQueue();
                break;
            case 3:
            default:
                this.b = new float[64];
                break;
            case 4:
                this.f12634a = new z0(0);
                this.b = new androidx.collection.u((Object) null);
                break;
        }
    }

    public m(Context context, int i2) {
        switch (i2) {
            case 9:
                com.google.android.gms.common.internal.c0.i(context);
                Resources resources = context.getResources();
                this.f12634a = resources;
                this.b = resources.getResourcePackageName(com.google.android.gms.common.g.common_google_play_services_unknown_issue);
                break;
            case 15:
                context.getClass();
                Object systemService = context.getApplicationContext().getSystemService("activity");
                this.f12634a = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                this.b = LazyKt.lazy(new in.swiggy.android.feature.bottombar.c(this, 22));
                break;
            default:
                this.b = null;
                this.f12634a = context;
                break;
        }
    }

    public m(BaseMvvmActivity baseMvvmActivity) {
        this.f12634a = baseMvvmActivity;
        this.b = new androidx.compose.ui.graphics.a(28);
    }
}
