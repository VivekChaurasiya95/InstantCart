package androidx.work.impl.model;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.os.PersistableBundle;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.r0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.t0;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import androidx.work.impl.WorkDatabase_Impl;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig$Flag;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.Adler32;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes.dex */
public final class z implements com.bumptech.glide.load.resource.bitmap.u, androidx.core.util.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12684a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f12685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f12686d;

    public z(byte b, int i2) {
        this.f12684a = i2;
        switch (i2) {
            case 4:
                this.f12686d = new com.moengage.firebase.a(3);
                break;
            case 9:
                List list = Collections.EMPTY_LIST;
                this.b = list;
                this.f12685c = list;
                break;
            case 18:
                this.b = kotlinx.coroutines.channels.l.a(Integer.MAX_VALUE, 6, null);
                this.f12685c = new LinkedHashSet();
                break;
            default:
                this.b = new AtomicReference(androidx.compose.runtime.internal.m.f6589a);
                this.f12685c = new Object();
                break;
        }
    }

    public static boolean I() {
        String str = Build.FINGERPRINT;
        if (str.startsWith("generic") || str.startsWith("unknown")) {
            return true;
        }
        String str2 = Build.MODEL;
        if (str2.contains("google_sdk") || str2.contains("Emulator") || str2.contains("Android SDK built for x86") || Build.MANUFACTURER.contains("Genymotion")) {
            return true;
        }
        return (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) || "google_sdk".equals(Build.PRODUCT);
    }

    public static z J(Context context, AttributeSet attributeSet, int[] iArr, int i2) {
        return new z(context, context.obtainStyledAttributes(attributeSet, iArr, i2, 0));
    }

    public static HashMap r() throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
        HashMap map = new HashMap();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                return map;
            }
            String[] strArrSplit = line.split(":");
            if (strArrSplit.length > 1) {
                map.put(strArrSplit[0].trim().replace(" ", "_"), strArrSplit[1].trim());
            }
        }
    }

    public static String s() {
        String upperCase = Build.MANUFACTURER.toUpperCase();
        String upperCase2 = Build.MODEL.toUpperCase();
        return upperCase2.startsWith(upperCase) ? upperCase2.replace(upperCase, "").trim() : upperCase2;
    }

    public ArrayList A(String str) {
        androidx.room.x xVarA = androidx.room.x.a(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        xVarA.n0(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
        workDatabase_Impl.b();
        Cursor cursorG = androidx.room.util.a.g(workDatabase_Impl, xVarA, false);
        try {
            ArrayList arrayList = new ArrayList(cursorG.getCount());
            while (cursorG.moveToNext()) {
                arrayList.add(cursorG.getString(0));
            }
            cursorG.close();
            xVarA.k();
            return arrayList;
        } catch (Throwable th) {
            cursorG.close();
            xVarA.k();
            throw th;
        }
    }

    public View B(int i2) {
        return ((t0) this.b).f11563a.getChildAt(i2);
    }

    public int C() {
        return ((t0) this.b).f11563a.getChildCount();
    }

    public boolean D(CharSequence charSequence, int i2, int i3, androidx.emoji.text.e eVar) {
        if (eVar.f10536c == 0) {
            androidx.emoji.text.f fVar = (androidx.emoji.text.f) this.f12686d;
            fVar.getClass();
            ThreadLocal threadLocal = androidx.emoji.text.f.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i2 < i3) {
                sb.append(charSequence.charAt(i2));
                i2++;
            }
            eVar.f10536c = androidx.core.graphics.d.a(fVar.f10537a, sb.toString()) ? 2 : 1;
        }
        return eVar.f10536c == 2;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.u
    public ImageHeaderParser$ImageType E() {
        List list = (List) this.f12686d;
        com.bumptech.glide.load.resource.bitmap.v vVar = (com.bumptech.glide.load.resource.bitmap.v) ((com.bumptech.glide.load.data.i) this.b).b;
        vVar.reset();
        return kotlin.jvm.internal.m.C(list, vVar, (com.bumptech.glide.load.engine.bitmap_recycle.h) this.f12685c);
    }

    public boolean F() {
        Pair pair = (Pair) this.f12686d;
        return pair != null && ((Integer) pair.first).intValue() > 0 && ((Integer) ((Pair) this.f12686d).second).intValue() == Resources.getSystem().getDisplayMetrics().densityDpi;
    }

    public void G(View view) {
        ((ArrayList) this.f12686d).add(view);
        t0 t0Var = (t0) this.b;
        w1 w1VarS = RecyclerView.S(view);
        if (w1VarS != null) {
            w1VarS.F(t0Var.f11563a);
        }
    }

    public void H(String str, Set set) {
        str.getClass();
        set.getClass();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            y yVar = new y((String) it.next(), str);
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
            workDatabase_Impl.b();
            workDatabase_Impl.c();
            try {
                ((b) this.f12685c).s(yVar);
                workDatabase_Impl.v();
                workDatabase_Impl.r();
            } catch (Throwable th) {
                workDatabase_Impl.r();
                throw th;
            }
        }
    }

    public void K() {
        ((TypedArray) this.f12685c).recycle();
    }

    public void L(com.google.android.datatransport.runtime.j jVar, int i2, boolean z) {
        com.google.android.datatransport.runtime.scheduling.jobscheduling.a aVar = (com.google.android.datatransport.runtime.scheduling.jobscheduling.a) this.f12686d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(jVar.f16750a.getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(com.google.android.datatransport.runtime.util.a.a(jVar.f16751c)).array());
        byte[] bArr = jVar.b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z) {
            for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
                int i3 = jobInfo.getExtras().getInt("attemptNumber");
                if (jobInfo.getId() == value) {
                    if (i3 < i2) {
                        break;
                    }
                    com.facebook.appevents.internal.e.m(jVar, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                    return;
                }
            }
        }
        SQLiteDatabase sQLiteDatabaseA = ((com.google.android.datatransport.runtime.scheduling.persistence.j) this.f12685c).a();
        String str = jVar.f16750a;
        Priority priority = jVar.f16751c;
        String[] strArr = {str, String.valueOf(com.google.android.datatransport.runtime.util.a.a(priority))};
        Cursor cursorRawQuery = sQLiteDatabaseA == null ? sQLiteDatabaseA.rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseA, "SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", strArr);
        try {
            Long lValueOf = cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L;
            cursorRawQuery.close();
            long jLongValue = lValueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(aVar.a(priority, jLongValue, i2));
            Set set = ((com.google.android.datatransport.runtime.scheduling.jobscheduling.b) aVar.b.get(priority)).f16787c;
            if (set.contains(SchedulerConfig$Flag.NETWORK_UNMETERED)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(SchedulerConfig$Flag.DEVICE_CHARGING)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(SchedulerConfig$Flag.DEVICE_IDLE)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i2);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt(HexAttribute.HEX_ATTR_THREAD_PRI, com.google.android.datatransport.runtime.util.a.a(priority));
            byte[] bArr2 = jVar.b;
            if (bArr2 != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr2, 0));
            }
            builder.setExtras(persistableBundle);
            Object[] objArr = {jVar, Integer.valueOf(value), Long.valueOf(aVar.a(priority, jLongValue, i2)), lValueOf, Integer.valueOf(i2)};
            String strC = com.facebook.appevents.internal.e.C("JobInfoScheduler");
            if (Log.isLoggable(strC, 3)) {
                LogInstrumentation.d(strC, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    public void M(Object obj) {
        long jC = androidx.compose.runtime.internal.g.c();
        if (jC == androidx.compose.runtime.internal.o.f6592a) {
            this.f12686d = obj;
            return;
        }
        synchronized (this.f12685c) {
            androidx.compose.runtime.internal.n nVar = (androidx.compose.runtime.internal.n) ((AtomicReference) this.b).get();
            int iA = nVar.a(jC);
            if (iA < 0) {
                ((AtomicReference) this.b).set(nVar.b(jC, obj));
            } else {
                nVar.f6591c[iA] = obj;
            }
        }
    }

    public void N(String str) {
        if (str != null) {
            this.b = str;
        } else {
            com.google.gson.internal.c.s("Null backendName");
        }
    }

    public void O(androidx.compose.ui.graphics.y yVar) {
        ((androidx.compose.ui.graphics.drawscope.b) this.f12686d).f7083a.f7081c = yVar;
    }

    public void P(androidx.compose.ui.unit.d dVar) {
        ((androidx.compose.ui.graphics.drawscope.b) this.f12686d).f7083a.f7080a = dVar;
    }

    public void Q(int i2, String[] strArr, int[] iArr, int[] iArr2) {
        ((String[][]) this.b)[i2] = strArr;
        ((int[][]) this.f12685c)[i2] = iArr;
        ((int[][]) this.f12686d)[i2] = iArr2;
    }

    public void R(LayoutDirection layoutDirection) {
        ((androidx.compose.ui.graphics.drawscope.b) this.f12686d).f7083a.b = layoutDirection;
    }

    public void S(Priority priority) {
        if (priority != null) {
            this.f12686d = priority;
        } else {
            com.google.gson.internal.c.s("Null priority");
        }
    }

    public void T(long j2) {
        ((androidx.compose.ui.graphics.drawscope.b) this.f12686d).f7083a.f7082d = j2;
    }

    public void U(Integer num) {
        this.f12686d = new Pair(num, Integer.valueOf(Resources.getSystem().getDisplayMetrics().densityDpi));
    }

    public void V(View view) {
        if (((ArrayList) this.f12686d).remove(view)) {
            t0 t0Var = (t0) this.b;
            w1 w1VarS = RecyclerView.S(view);
            if (w1VarS != null) {
                w1VarS.G(t0Var.f11563a);
            }
        }
    }

    @Override // androidx.core.util.c
    public boolean a(Object obj) {
        if (obj instanceof com.bumptech.glide.util.pool.b) {
            ((com.bumptech.glide.util.pool.b) obj).b().f15621a = true;
        }
        ((com.bumptech.glide.util.pool.c) this.f12685c).h(obj);
        return ((androidx.core.util.d) this.f12686d).a(obj);
    }

    @Override // androidx.core.util.c
    public Object acquire() {
        Object objAcquire = ((androidx.core.util.d) this.f12686d).acquire();
        if (objAcquire == null) {
            objAcquire = ((com.bumptech.glide.util.pool.a) this.b).b();
            if (Log.isLoggable("FactoryPools", 2)) {
                LogInstrumentation.v("FactoryPools", "Created new " + objAcquire.getClass());
            }
        }
        if (objAcquire instanceof com.bumptech.glide.util.pool.b) {
            ((com.bumptech.glide.util.pool.b) objAcquire).b().f15621a = false;
        }
        return objAcquire;
    }

    public long b(com.moengage.campaigns.core.internal.repository.entity.ulink.a aVar) {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f12686d;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.google.accompanist.drawablepainter.a(3, this, aVar), 7);
            return ((com.moengage.core.internal.model.database.a) this.f12685c).b.a("ULINK_DATA_POINTS", com.google.android.gms.measurement.internal.x.u(aVar));
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new androidx.navigationevent.compose.c(this, 27), 4);
            return -1L;
        }
    }

    public void c(View view, int i2, boolean z) {
        RecyclerView recyclerView = ((t0) this.b).f11563a;
        int childCount = i2 < 0 ? recyclerView.getChildCount() : x(i2);
        ((androidx.recyclerview.widget.f) this.f12685c).e(childCount, z);
        if (z) {
            G(view);
        }
        recyclerView.addView(view, childCount);
        w1 w1VarS = RecyclerView.S(view);
        v0 v0Var = recyclerView.f11358m;
        if (v0Var != null && w1VarS != null) {
            v0Var.s(w1VarS);
        }
        ArrayList arrayList = recyclerView.C;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((f1) recyclerView.C.get(size)).b(view);
            }
        }
    }

    public void d(View view, int i2, ViewGroup.LayoutParams layoutParams, boolean z) {
        RecyclerView recyclerView = ((t0) this.b).f11563a;
        int childCount = i2 < 0 ? recyclerView.getChildCount() : x(i2);
        ((androidx.recyclerview.widget.f) this.f12685c).e(childCount, z);
        if (z) {
            G(view);
        }
        w1 w1VarS = RecyclerView.S(view);
        if (w1VarS != null) {
            if (!w1VarS.B() && !w1VarS.N()) {
                StringBuilder sb = new StringBuilder("Called attach on a child which is not detached: ");
                sb.append(w1VarS);
                com.google.gson.internal.c.o(sb, recyclerView.F());
                return;
            }
            w1VarS.l();
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public com.google.android.datatransport.runtime.j e() {
        String strConcat = ((String) this.b) == null ? " backendName" : "";
        if (((Priority) this.f12686d) == null) {
            strConcat = strConcat.concat(" priority");
        }
        if (strConcat.isEmpty()) {
            return new com.google.android.datatransport.runtime.j((String) this.b, (byte[]) this.f12685c, (Priority) this.f12686d);
        }
        defpackage.e.f("Missing required properties:".concat(strConcat));
        return null;
    }

    public void f(int i2) {
        w1 w1VarS;
        int iX = x(i2);
        ((androidx.recyclerview.widget.f) this.f12685c).f(iX);
        RecyclerView recyclerView = ((t0) this.b).f11563a;
        View childAt = recyclerView.getChildAt(iX);
        if (childAt != null && (w1VarS = RecyclerView.S(childAt)) != null) {
            if (w1VarS.B() && !w1VarS.N()) {
                StringBuilder sb = new StringBuilder("called detach on an already detached child ");
                sb.append(w1VarS);
                com.google.gson.internal.c.o(sb, recyclerView.F());
                return;
            }
            w1VarS.h(256);
        }
        recyclerView.detachViewFromParent(iX);
    }

    public com.moengage.core.internal.rest.g g() {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f12685c;
        com.moengage.core.internal.rest.h hVar = (com.moengage.core.internal.rest.h) this.b;
        try {
            e eVar = new e(hVar, (com.moengage.core.internal.rest.g) null);
            List list = hVar.f24534h;
            list.getClass();
            tVar.getClass();
            return (com.moengage.core.internal.rest.g) (list.size() <= 0 ? new com.google.android.play.core.integrity.d(new com.moengage.core.internal.rest.l(-100, "", p0.c(), null)) : ((com.moengage.core.internal.rest.interceptor.e) list.get(0)).a(new com.google.android.gms.cloudmessaging.l(1, list, eVar, tVar))).f22678a;
        } catch (Throwable th) {
            if (hVar.f24533g) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.data.reports.l(this, 11), 4);
            }
            return new com.moengage.core.internal.rest.l(-100, "", p0.c(), null);
        }
    }

    @Override // com.bumptech.glide.load.resource.bitmap.u
    public Bitmap h(BitmapFactory.Options options) {
        com.bumptech.glide.load.resource.bitmap.v vVar = (com.bumptech.glide.load.resource.bitmap.v) ((com.bumptech.glide.load.data.i) this.b).b;
        vVar.reset();
        return BitmapFactoryInstrumentation.decodeStream(vVar, null, options);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.u
    public void i() {
        com.bumptech.glide.load.resource.bitmap.v vVar = (com.bumptech.glide.load.resource.bitmap.v) ((com.bumptech.glide.load.data.i) this.b).b;
        synchronized (vVar) {
            vVar.f15442c = vVar.f15441a.length;
        }
    }

    public Object j() {
        long jC = androidx.compose.runtime.internal.g.c();
        if (jC == androidx.compose.runtime.internal.o.f6592a) {
            return this.f12686d;
        }
        androidx.compose.runtime.internal.n nVar = (androidx.compose.runtime.internal.n) ((AtomicReference) this.b).get();
        int iA = nVar.a(jC);
        if (iA >= 0) {
            return nVar.f6591c[iA];
        }
        return null;
    }

    public androidx.compose.ui.graphics.y k() {
        return ((androidx.compose.ui.graphics.drawscope.b) this.f12686d).f7083a.f7081c;
    }

    public View l(int i2) {
        return ((t0) this.b).f11563a.getChildAt(x(i2));
    }

    @Override // com.bumptech.glide.load.resource.bitmap.u
    public int m() {
        List list = (List) this.f12686d;
        com.bumptech.glide.load.resource.bitmap.v vVar = (com.bumptech.glide.load.resource.bitmap.v) ((com.bumptech.glide.load.data.i) this.b).b;
        vVar.reset();
        return kotlin.jvm.internal.m.A(list, vVar, (com.bumptech.glide.load.engine.bitmap_recycle.h) this.f12685c);
    }

    public int n() {
        return ((t0) this.b).f11563a.getChildCount() - ((ArrayList) this.f12686d).size();
    }

    public ColorStateList o(int i2) {
        int resourceId;
        ColorStateList colorStateListB;
        TypedArray typedArray = (TypedArray) this.f12685c;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (colorStateListB = androidx.compose.ui.graphics.b.b((Context) this.b, resourceId)) == null) ? typedArray.getColorStateList(i2) : colorStateListB;
    }

    public androidx.compose.ui.text.intl.b p() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((com.moengage.firebase.a) this.f12686d)) {
            try {
                androidx.compose.ui.text.intl.b bVar = (androidx.compose.ui.text.intl.b) this.f12685c;
                if (bVar != null && localeList == ((LocaleList) this.b)) {
                    return bVar;
                }
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i2 = 0; i2 < size; i2++) {
                    arrayList.add(new androidx.compose.ui.text.intl.a(localeList.get(i2)));
                }
                androidx.compose.ui.text.intl.b bVar2 = new androidx.compose.ui.text.intl.b(arrayList);
                this.b = localeList;
                this.f12685c = bVar2;
                return bVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public androidx.compose.ui.unit.d q() {
        return ((androidx.compose.ui.graphics.drawscope.b) this.f12686d).f7083a.f7080a;
    }

    public Drawable t(int i2) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f12685c;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0) ? typedArray.getDrawable(i2) : com.bumptech.glide.e.q((Context) this.b, resourceId);
    }

    public String toString() {
        switch (this.f12684a) {
            case 8:
                return ((androidx.recyclerview.widget.f) this.f12685c).toString() + ", hidden list:" + ((ArrayList) this.f12686d).size();
            default:
                return super.toString();
        }
    }

    public Drawable u(int i2) {
        int resourceId;
        Drawable drawableE;
        if (!((TypedArray) this.f12685c).hasValue(i2) || (resourceId = ((TypedArray) this.f12685c).getResourceId(i2, 0)) == 0) {
            return null;
        }
        androidx.appcompat.widget.w wVarA = androidx.appcompat.widget.w.a();
        Context context = (Context) this.b;
        synchronized (wVarA) {
            drawableE = wVarA.f840a.e(context, resourceId, true);
        }
        return drawableE;
    }

    public Typeface v(int i2, int i3, r0 r0Var) {
        int resourceId = ((TypedArray) this.f12685c).getResourceId(i2, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.f12686d) == null) {
            this.f12686d = new TypedValue();
        }
        Context context = (Context) this.b;
        TypedValue typedValue = (TypedValue) this.f12686d;
        ThreadLocal threadLocal = androidx.core.content.res.m.f9736a;
        if (context.isRestricted()) {
            return null;
        }
        return androidx.core.content.res.m.b(context, resourceId, typedValue, i3, r0Var, true, false);
    }

    public LayoutDirection w() {
        return ((androidx.compose.ui.graphics.drawscope.b) this.f12686d).f7083a.b;
    }

    public int x(int i2) {
        androidx.recyclerview.widget.f fVar = (androidx.recyclerview.widget.f) this.f12685c;
        if (i2 < 0) {
            return -1;
        }
        int childCount = ((t0) this.b).f11563a.getChildCount();
        int i3 = i2;
        while (i3 < childCount) {
            int iB = i2 - (i3 - fVar.b(i3));
            if (iB == 0) {
                while (fVar.d(i3)) {
                    i3++;
                }
                return i3;
            }
            i3 += iB;
        }
        return -1;
    }

    public long y() {
        return ((androidx.compose.ui.graphics.drawscope.b) this.f12686d).f7083a.f7082d;
    }

    public Integer z() {
        return F() ? (Integer) ((Pair) this.f12686d).first : Integer.valueOf(((Context) this.b).getResources().getDimensionPixelSize(in.swiggy.android.commons.b.default_status_bar_height));
    }

    public z(com.moengage.core.internal.rest.h hVar, com.moengage.core.internal.model.t tVar) {
        this.f12684a = 16;
        tVar.getClass();
        this.b = hVar;
        this.f12685c = tVar;
        this.f12686d = "Core_RestClient " + hVar.f24531e.getEncodedPath() + SafeJsonPrimitive.NULL_CHAR + hVar.f24528a;
    }

    public z(WorkDatabase_Impl workDatabase_Impl) {
        this.f12684a = 0;
        this.b = workDatabase_Impl;
        this.f12685c = new b(workDatabase_Impl, 6);
        this.f12686d = new i(workDatabase_Impl, 20);
    }

    public /* synthetic */ z(char c2, int i2) {
        this.f12684a = i2;
    }

    public z(Context context) {
        this.f12684a = 17;
        this.b = context;
        this.f12685c = context.getResources().getDisplayMetrics();
    }

    public z(Context context, com.moengage.core.internal.model.database.a aVar, com.moengage.core.internal.model.t tVar) {
        this.f12684a = 15;
        context.getClass();
        tVar.getClass();
        this.b = context;
        this.f12685c = aVar;
        this.f12686d = tVar;
    }

    public z(t0 t0Var) {
        this.f12684a = 8;
        this.b = t0Var;
        this.f12685c = new androidx.recyclerview.widget.f();
        this.f12686d = new ArrayList();
    }

    public z(Context context, com.google.android.datatransport.runtime.scheduling.persistence.j jVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.a aVar) {
        this.f12684a = 14;
        this.b = context;
        this.f12685c = jVar;
        this.f12686d = aVar;
    }

    public z(androidx.compose.ui.graphics.drawscope.b bVar) {
        this.f12684a = 3;
        this.f12686d = bVar;
        this.b = new androidx.appcompat.app.v(this, 4);
    }

    public z(Context context, TypedArray typedArray) {
        this.f12684a = 1;
        this.b = context;
        this.f12685c = typedArray;
    }

    public z(j jVar, com.google.android.material.shape.e eVar) {
        this.f12684a = 7;
        this.f12686d = new androidx.emoji.text.f();
        this.b = eVar;
        this.f12685c = jVar;
    }

    public z(androidx.core.util.d dVar, com.bumptech.glide.util.pool.a aVar, com.bumptech.glide.util.pool.c cVar) {
        this.f12684a = 12;
        this.f12686d = dVar;
        this.b = aVar;
        this.f12685c = cVar;
    }

    public z(com.bumptech.glide.util.k kVar, ArrayList arrayList, com.bumptech.glide.load.engine.bitmap_recycle.h hVar) {
        this.f12684a = 11;
        com.bumptech.glide.e.h(hVar, "Argument must not be null");
        this.f12685c = hVar;
        com.bumptech.glide.e.h(arrayList, "Argument must not be null");
        this.f12686d = arrayList;
        this.b = new com.bumptech.glide.load.data.i(kVar, hVar);
    }

    public z(int i2) {
        this.f12684a = 6;
        this.b = new String[i2][];
        this.f12685c = new int[i2][];
        this.f12686d = new int[i2][];
    }
}
