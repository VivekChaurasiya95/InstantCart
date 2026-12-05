package androidx.appcompat.app;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Rect;
import android.os.Build;
import android.os.IInterface;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.k3;
import androidx.appcompat.widget.l3;
import androidx.compose.animation.w1;
import androidx.compose.runtime.f1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.m2;
import androidx.compose.runtime.s1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.node.SortedSet;
import androidx.core.view.k2;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.j2;
import androidx.viewpager2.widget.ViewPager2;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.multiprocess.parcelable.ParcelableWorkContinuationImpl;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.genai.common.GenAiException;
import com.moengage.core.internal.data.reports.ReportSyncTriggerPoint;
import com.moengage.core.internal.data.reports.work.DataSyncWorker;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.newrelic.agent.android.util.Streams;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$LongRef;

/* JADX INFO: loaded from: classes.dex */
public final class v implements androidx.core.view.x, j2, androidx.core.view.accessibility.p, androidx.work.multiprocess.l, com.bumptech.glide.util.pool.a, com.bumptech.glide.load.a, com.bumptech.glide.load.e, com.google.android.gms.tasks.f, com.google.android.gms.tasks.e, com.google.android.gms.tasks.d, com.google.android.gms.tasks.c, com.google.android.play.core.appupdate.internal.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f326a;
    public Object b;

    public v(int i2) {
        this.f326a = i2;
        switch (i2) {
            case 8:
                this.b = new AtomicInteger(0);
                break;
            case 13:
                this.b = com.facebook.appevents.internal.e.k(Looper.getMainLooper());
                break;
            case 16:
                this.b = new HashMap();
                break;
            case 18:
                this.b = new com.bumptech.glide.load.model.s(500L);
                break;
            case 20:
                this.b = ByteBuffer.allocate(8);
                break;
            case 21:
                SharedPreferences sharedPreferences = com.facebook.k.a().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
                sharedPreferences.getClass();
                this.b = sharedPreferences;
                break;
            case 23:
                this.b = new CountDownLatch(1);
                break;
            case 28:
                this.b = new Object();
                break;
            default:
                this.b = new SortedSet(androidx.compose.ui.node.k.f7831a);
                break;
        }
    }

    public static /* synthetic */ void C(v vVar, float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 0.0f;
        }
        vVar.B(f2, f3);
    }

    public void A(Context context, com.moengage.core.internal.model.reports.c cVar) {
        context.getClass();
        int i2 = 1;
        try {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.data.reports.l(i2, this, cVar), 7);
            androidx.work.y yVar = new androidx.work.y();
            LinkedHashMap linkedHashMap = (LinkedHashMap) yVar.f12910a;
            String str = cVar.b;
            Map map = cVar.f24459d;
            linkedHashMap.put("sync_type", str);
            linkedHashMap.put("trigger_point", cVar.f24458c.name());
            if (!map.isEmpty()) {
                yVar.c(map);
            }
            androidx.work.t tVar = (androidx.work.t) new androidx.work.t(DataSyncWorker.class).a(str);
            NetworkType networkType = NetworkType.NOT_REQUIRED;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            NetworkType networkType2 = NetworkType.CONNECTED;
            networkType2.getClass();
            tVar.f12388c.f12662j = new androidx.work.e(new androidx.work.impl.utils.k(null), networkType2, false, false, false, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
            androidx.work.t tVar2 = (androidx.work.t) tVar.f(cVar.f24457a, TimeUnit.SECONDS);
            tVar2.f12388c.f12657e = yVar.a();
            androidx.work.u uVar = (androidx.work.u) tVar2.b();
            androidx.work.impl.q qVarE = androidx.work.impl.q.e(context);
            qVarE.getClass();
            qVarE.c(str, ExistingWorkPolicy.REPLACE, uVar);
        } catch (Throwable th) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.data.reports.b(this, 22), 4);
        }
    }

    public void B(float f2, float f3) {
        ((androidx.work.impl.model.z) this.b).k().g(f2, f3);
    }

    @Override // androidx.work.multiprocess.l
    public void a(IInterface iInterface, androidx.work.multiprocess.m mVar) {
        androidx.work.impl.n nVar = (androidx.work.impl.n) this.b;
        ParcelableWorkContinuationImpl parcelableWorkContinuationImpl = new ParcelableWorkContinuationImpl();
        parcelableWorkContinuationImpl.f12880a = new androidx.work.multiprocess.parcelable.a(nVar);
        ((androidx.work.multiprocess.e) iInterface).A(com.facebook.appevents.cloudbridge.c.L(parcelableWorkContinuationImpl), mVar);
    }

    @Override // com.bumptech.glide.util.pool.a
    public Object b() {
        androidx.compose.runtime.snapshots.x xVar = (androidx.compose.runtime.snapshots.x) this.b;
        return new com.bumptech.glide.load.engine.l((com.bumptech.glide.load.engine.p) xVar.b, (androidx.work.impl.model.z) xVar.f6789c);
    }

    @Override // androidx.recyclerview.widget.j2
    public int c(View view) {
        return d1.P(view) - ((ViewGroup.MarginLayoutParams) ((e1) view.getLayoutParams())).topMargin;
    }

    @Override // com.bumptech.glide.load.e
    public void d(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Long l2 = (Long) obj;
        messageDigest.update(bArr);
        synchronized (((ByteBuffer) this.b)) {
            ((ByteBuffer) this.b).position(0);
            messageDigest.update(((ByteBuffer) this.b).putLong(l2.longValue()).array());
        }
    }

    @Override // androidx.recyclerview.widget.j2
    public int e() {
        return ((d1) this.b).getPaddingTop();
    }

    public void f(androidx.compose.ui.node.f0 f0Var) {
        if (!f0Var.H()) {
            androidx.compose.ui.internal.a.c("DepthSortedSet.add called on an unattached node");
        }
        ((SortedSet) this.b).add(f0Var);
    }

    public void g(float f2, float f3, float f4, float f5, int i2) {
        ((androidx.work.impl.model.z) this.b).k().f(f2, f3, f4, f5, i2);
    }

    @Override // androidx.core.view.x
    public k2 h(View view, k2 k2Var) {
        boolean z;
        boolean z2;
        int iD = k2Var.d();
        n0 n0Var = (n0) this.b;
        Context context = n0Var.f286k;
        int iD2 = k2Var.d();
        ActionBarContextView actionBarContextView = n0Var.v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) n0Var.v.getLayoutParams();
            boolean z3 = true;
            if (n0Var.v.isShown()) {
                if (n0Var.A0 == null) {
                    n0Var.A0 = new Rect();
                    n0Var.C0 = new Rect();
                }
                Rect rect = n0Var.A0;
                Rect rect2 = n0Var.C0;
                rect.set(k2Var.b(), k2Var.d(), k2Var.c(), k2Var.a());
                ViewGroup viewGroup = n0Var.A;
                if (Build.VERSION.SDK_INT >= 29) {
                    boolean z4 = l3.f739a;
                    k3.a(viewGroup, rect, rect2);
                } else {
                    if (!l3.f739a) {
                        l3.f739a = true;
                        try {
                            Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                            l3.b = declaredMethod;
                            if (!declaredMethod.isAccessible()) {
                                l3.b.setAccessible(true);
                            }
                        } catch (NoSuchMethodException unused) {
                            Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
                        }
                    }
                    Method method = l3.b;
                    if (method != null) {
                        try {
                            method.invoke(viewGroup, rect, rect2);
                        } catch (Exception e2) {
                            Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e2);
                        }
                    }
                }
                int i2 = rect.top;
                int i3 = rect.left;
                int i4 = rect.right;
                ViewGroup viewGroup2 = n0Var.A;
                WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                k2 k2VarA = androidx.core.view.p0.a(viewGroup2);
                int iB = k2VarA == null ? 0 : k2VarA.b();
                int iC = k2VarA == null ? 0 : k2VarA.c();
                if (marginLayoutParams.topMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.leftMargin = i3;
                    marginLayoutParams.rightMargin = i4;
                    z2 = true;
                }
                if (i2 <= 0 || n0Var.C != null) {
                    View view2 = n0Var.C;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i5 = marginLayoutParams2.height;
                        int i6 = marginLayoutParams.topMargin;
                        if (i5 != i6 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = i6;
                            marginLayoutParams2.leftMargin = iB;
                            marginLayoutParams2.rightMargin = iC;
                            n0Var.C.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    n0Var.C = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iB;
                    layoutParams.rightMargin = iC;
                    n0Var.A.addView(n0Var.C, -1, layoutParams);
                }
                View view4 = n0Var.C;
                z3 = view4 != null;
                if (z3 && view4.getVisibility() != 0) {
                    View view5 = n0Var.C;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & 8192) != 0 ? context.getColor(androidx.appcompat.c.abc_decor_view_status_guard_light) : context.getColor(androidx.appcompat.c.abc_decor_view_status_guard));
                }
                if (!n0Var.H && z3) {
                    iD2 = 0;
                }
                z = z3;
                z3 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z3) {
                n0Var.v.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = n0Var.C;
        if (view6 != null) {
            view6.setVisibility(z ? 0 : 8);
        }
        return androidx.core.view.x0.j(view, iD != iD2 ? k2Var.f(k2Var.b(), iD2, k2Var.c(), k2Var.a()) : k2Var);
    }

    public int i(String str) {
        try {
            SQLiteDatabase writableDatabase = ((com.moengage.core.internal.storage.database.f) this.b).getWritableDatabase();
            return writableDatabase == null ? writableDatabase.delete(str, null, null) : SQLiteInstrumentation.delete(writableDatabase, str, null, null);
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.database.a(this, 2), 4);
            return -1;
        }
    }

    @Override // androidx.recyclerview.widget.j2
    public int j() {
        d1 d1Var = (d1) this.b;
        return d1Var.o - d1Var.getPaddingBottom();
    }

    @Override // androidx.recyclerview.widget.j2
    public View k(int i2) {
        return ((d1) this.b).G(i2);
    }

    @Override // androidx.recyclerview.widget.j2
    public int l(View view) {
        return d1.K(view) + ((ViewGroup.MarginLayoutParams) ((e1) view.getLayoutParams())).bottomMargin;
    }

    public y2 m() {
        androidx.emoji2.text.i iVarA = androidx.emoji2.text.i.a();
        if (iVarA.c() == 1) {
            return new androidx.compose.ui.text.platform.l(true);
        }
        h1 h1VarP = androidx.compose.runtime.t.p(Boolean.FALSE);
        iVarA.h(new androidx.compose.ui.text.platform.h(h1VarP, this));
        return h1VarP;
    }

    @Override // com.bumptech.glide.load.a
    public boolean n(Object obj, File file, com.bumptech.glide.load.g gVar) throws Throwable {
        InputStream inputStream = (InputStream) obj;
        com.bumptech.glide.load.engine.bitmap_recycle.h hVar = (com.bumptech.glide.load.engine.bitmap_recycle.h) this.b;
        byte[] bArr = (byte[]) hVar.c(Streams.DEFAULT_BUFFER_SIZE, byte[].class);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                while (true) {
                    try {
                        int i2 = inputStream.read(bArr);
                        if (i2 == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i2);
                    } catch (IOException e2) {
                        e = e2;
                        fileOutputStream = fileOutputStream2;
                        if (Log.isLoggable("StreamEncoder", 3)) {
                            LogInstrumentation.d("StreamEncoder", "Failed to encode data onto the OutputStream", e);
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        hVar.g(bArr);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        hVar.g(bArr);
                        throw th;
                    }
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
                hVar.g(bArr);
                return true;
            } catch (IOException e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.google.android.gms.tasks.d
    public void onCanceled() {
        ((CountDownLatch) this.b).countDown();
    }

    @Override // com.google.android.gms.tasks.e
    public void onFailure(Exception exc) {
        ((CountDownLatch) this.b).countDown();
    }

    @Override // com.google.android.gms.tasks.f
    public void onSuccess(Object obj) {
        ((CountDownLatch) this.b).countDown();
    }

    @Override // androidx.core.view.accessibility.p
    public boolean p(View view) {
        androidx.work.impl.model.o oVar = (androidx.work.impl.model.o) this.b;
        int currentItem = ((ViewPager2) view).getCurrentItem() + 1;
        ViewPager2 viewPager2 = (ViewPager2) oVar.f12639e;
        if (viewPager2.r) {
            viewPager2.j(currentItem, true);
        }
        return true;
    }

    public void q(float f2, float f3, float f4, float f5) {
        androidx.work.impl.model.z zVar = (androidx.work.impl.model.z) this.b;
        androidx.compose.ui.graphics.y yVarK = zVar.k();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (zVar.y() >> 32)) - (f4 + f2);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (zVar.y() & 4294967295L)) - (f5 + f3))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        if (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            androidx.compose.ui.graphics.l0.a("Width and height must be greater than or equal to zero");
        }
        zVar.T(jFloatToRawIntBits);
        yVarK.g(f2, f3);
    }

    public void r(Context context) {
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        int i2 = 0;
        com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.data.reports.h(this, 17), 7);
        Map map = com.moengage.core.internal.q.b;
        map.getClass();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) ((Map.Entry) it.next()).getValue();
            tVar.c().c(new com.moengage.core.internal.executor.e("TAG_APP_CLOSE_SYNC", true, new com.moengage.core.internal.data.reports.s(context, tVar, i2)));
        }
    }

    public void s(Context context) {
        context.getClass();
        synchronized (this.b) {
            try {
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(0, null, null, new com.google.accompanist.drawablepainter.a(this, 9), 7);
                Map map = com.moengage.core.internal.q.b;
                map.getClass();
                Iterator it = map.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        y(context, "SYNC_TYPE_APP_BACKGROUND_SYNC");
                        break;
                    } else if (((com.moengage.core.internal.model.t) it.next()).b().f24495c.f24442m) {
                        r(context);
                        break;
                    }
                }
                z(context, "SYNC_TYPE_PERIODIC_BACKGROUND_SYNC");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void t(androidx.work.impl.model.j jVar) {
        androidx.emoji.text.a aVar = (androidx.emoji.text.a) this.b;
        aVar.f10524c = jVar;
        aVar.b = new androidx.work.impl.model.z(aVar.f10524c, new com.google.android.material.shape.e(5));
        androidx.emoji.text.d dVar = aVar.f10523a;
        androidx.collection.h hVar = dVar.b;
        ArrayList arrayList = new ArrayList();
        ReentrantReadWriteLock reentrantReadWriteLock = dVar.f10529a;
        reentrantReadWriteLock.writeLock().lock();
        try {
            dVar.f10530c = 1;
            arrayList.addAll(hVar);
            hVar.clear();
            reentrantReadWriteLock.writeLock().unlock();
            dVar.f10531d.post(new androidx.emoji.text.c(arrayList, dVar.f10530c, null));
        } catch (Throwable th) {
            reentrantReadWriteLock.writeLock().unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.tasks.c
    public /* bridge */ /* synthetic */ Object then(Task task) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((List) this.b);
        return com.bumptech.glide.d.J(arrayList);
    }

    public String toString() {
        switch (this.f326a) {
            case 5:
                return ((SortedSet) this.b).toString();
            default:
                return super.toString();
        }
    }

    public boolean u(androidx.compose.ui.node.f0 f0Var) {
        if (!f0Var.H()) {
            androidx.compose.ui.internal.a.c("DepthSortedSet.remove called on an unattached node");
        }
        return ((SortedSet) this.b).remove(f0Var);
    }

    public void v(long j2, float f2) {
        androidx.compose.ui.graphics.y yVarK = ((androidx.work.impl.model.z) this.b).k();
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        yVarK.g(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
        yVarK.i(f2);
        yVarK.g(-Float.intBitsToFloat(i2), -Float.intBitsToFloat(i3));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[LOOP:0: B:22:0x004c->B:32:0x0081, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x0084 A[EDGE_INSN: B:51:0x0084->B:33:0x0084 BREAK  A[LOOP:0: B:22:0x004c->B:32:0x0081], SYNTHETIC] */
    public Object w(kotlinx.coroutines.channels.e eVar, Function0 function0) {
        androidx.compose.runtime.k2 k2Var;
        kotlinx.coroutines.channels.p pVar;
        if (((m2) this.b) == null) {
            s1.b("Called runAndWatch on a manager that has been disposed of");
        }
        m2 m2Var = (m2) this.b;
        if ((m2Var instanceof androidx.compose.runtime.k2) && (pVar = (k2Var = (androidx.compose.runtime.k2) m2Var).f6602f) != null && !pVar.equals(eVar)) {
            f1 f1Var = new f1();
            kotlinx.coroutines.channels.p pVar2 = k2Var.f6602f;
            if (pVar2 == null) {
                s1.b("promote must only be called when a manager is managing subscriptions for one channel and needs to start managing them for a second");
            }
            androidx.collection.q0 q0Var = k2Var.f6600d;
            if (q0Var != null) {
                Object[] objArr = q0Var.b;
                long[] jArr = q0Var.f2188a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j2 = jArr[i2];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i2 != length) {
                                break;
                                break;
                            }
                            i2++;
                        } else {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((255 & j2) < 128) {
                                    f1Var.f(objArr[(i2 << 3) + i4], pVar2);
                                }
                                j2 >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            }
                            if (i2 != length) {
                                break;
                            }
                            i2++;
                        }
                    }
                }
            } else {
                Object obj = k2Var.b;
                obj.getClass();
                f1Var.f(obj, pVar2);
            }
            f1Var.b();
            k2Var.c();
            this.b = f1Var;
        }
        m2 m2Var2 = (m2) this.b;
        m2Var2.getClass();
        androidx.compose.runtime.snapshots.f fVarU = androidx.compose.runtime.snapshots.m.j().u(m2Var2.d(eVar));
        m2Var2.a(eVar);
        try {
            androidx.compose.runtime.snapshots.f fVarJ = fVarU.j();
            try {
                Object objInvoke = function0.invoke();
                androidx.compose.runtime.snapshots.f.q(fVarJ);
                fVarU.c();
                m2Var2.b();
                return objInvoke;
            } catch (Throwable th) {
                androidx.compose.runtime.snapshots.f.q(fVarJ);
                throw th;
            }
        } catch (Throwable th2) {
            fVarU.c();
            throw th2;
        }
    }

    public void x(float f2, float f3, long j2) {
        androidx.compose.ui.graphics.y yVarK = ((androidx.work.impl.model.z) this.b).k();
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        yVarK.g(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
        yVarK.c(f2, f3);
        yVarK.g(-Float.intBitsToFloat(i2), -Float.intBitsToFloat(i3));
    }

    public void y(Context context, String str) {
        context.getClass();
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.core.internal.model.reports.c cVar = null;
        com.moengage.firebase.a.q(0, null, null, new androidx.navigation.internal.i(str, 7, this), 7);
        String str2 = "SYNC_TYPE_APP_BACKGROUND_SYNC";
        if (str.equals("SYNC_TYPE_APP_BACKGROUND_SYNC")) {
            Map map = com.moengage.core.internal.q.b;
            map.getClass();
            Iterator it = map.values().iterator();
            long jMax = 3;
            while (it.hasNext()) {
                jMax = Math.max(jMax, ((com.moengage.core.internal.model.t) it.next()).b().f24495c.n);
            }
            cVar = new com.moengage.core.internal.model.reports.c(jMax, str2, ReportSyncTriggerPoint.APP_BACKGROUND);
        } else {
            String str3 = "SYNC_TYPE_APP_BACKGROUND_FALLBACK_SYNC";
            if (str.equals("SYNC_TYPE_APP_BACKGROUND_FALLBACK_SYNC")) {
                cVar = new com.moengage.core.internal.model.reports.c(1200L, str3, ReportSyncTriggerPoint.APP_BACKGROUND_FALLBACK);
            }
        }
        if (cVar != null) {
            A(context, cVar);
        }
    }

    public void z(Context context, String str) {
        context.getClass();
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new com.moengage.campaigns.core.internal.utils.a(str, 8, this), 7);
        Map map = com.moengage.core.internal.q.b;
        map.getClass();
        Iterator it = map.values().iterator();
        boolean z = true;
        while (it.hasNext()) {
            z = z && ((com.moengage.core.internal.model.t) it.next()).b.a().f23935c;
            if (!z) {
                z = false;
                break;
            }
        }
        if (z) {
            Map map2 = com.moengage.core.internal.q.b;
            map2.getClass();
            Ref$LongRef ref$LongRef = new Ref$LongRef();
            for (com.moengage.core.internal.model.t tVar : map2.values()) {
                ref$LongRef.f87428a = Math.max(ref$LongRef.f87428a, str.equals("SYNC_TYPE_BACKGROUND_MODE_PERIODIC_SYNC") ? tVar.b().f24495c.f24440k : tVar.b().f24495c.f24431a);
            }
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new com.google.accompanist.drawablepainter.a(ref$LongRef, 6), 7);
            long j2 = ref$LongRef.f87428a;
            com.moengage.firebase.a.q(0, null, null, new com.moengage.campaigns.core.internal.utils.a(str, 9, this), 7);
            A(context, new com.moengage.core.internal.model.reports.c(j2, str, ReportSyncTriggerPoint.APP_BACKGROUND_PERIODIC_FLUSH));
        }
    }

    @Override // com.google.android.play.core.appupdate.internal.c
    public Object zza() {
        return ((androidx.compose.ui.text.font.a) this.b).f8412a;
    }

    public /* synthetic */ v(Object obj, int i2) {
        this.f326a = i2;
        this.b = obj;
    }

    public v(List list) {
        this.f326a = 24;
        this.b = list;
    }

    public /* synthetic */ v(androidx.compose.ui.text.font.a aVar) {
        this.f326a = 26;
        v vVar = new v(aVar, 25);
        this.b = com.google.android.play.core.appupdate.internal.b.a(new w(com.google.android.play.core.appupdate.internal.b.a(new com.facebook.applinks.c(14, com.google.android.play.core.appupdate.internal.b.a(new androidx.work.impl.model.c(vVar, com.google.android.play.core.appupdate.internal.b.a(new com.google.android.play.core.appupdate.d(vVar, 1)))), com.google.android.play.core.appupdate.internal.b.a(new com.google.android.play.core.appupdate.d(vVar, 0)), vVar))));
    }

    public v(Context context, int i2) {
        this.f326a = i2;
        switch (i2) {
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                com.bumptech.glide.manager.n nVar = new com.bumptech.glide.manager.n(context);
                this.b = com.google.android.play.integrity.internal.h.b(new com.google.android.play.core.integrity.d(com.google.android.play.integrity.internal.h.b(new androidx.work.impl.model.e(nVar, com.google.android.play.integrity.internal.h.b(com.google.android.play.core.integrity.e.f22679a), new com.moengage.pushbase.a(25, nVar, com.google.android.play.core.integrity.a0.b)))));
                break;
            default:
                this.b = new com.facebook.appevents.g(context, (String) null);
                break;
        }
    }

    public v(androidx.compose.ui.unit.d dVar) {
        this.f326a = 1;
        this.b = new androidx.compose.animation.j0(w1.f2847a, dVar);
    }

    public /* synthetic */ v(int i2, boolean z) {
        this.f326a = i2;
    }

    public v(View view) {
        this.f326a = 7;
        if (Build.VERSION.SDK_INT >= 30) {
            androidx.core.view.e0 e0Var = new androidx.core.view.e0(view);
            e0Var.b = view;
            this.b = e0Var;
            return;
        }
        this.b = new w(view);
    }

    public v(WindowInsetsController windowInsetsController) {
        this.f326a = 7;
        androidx.core.view.e0 e0Var = new androidx.core.view.e0(null);
        e0Var.f9901c = windowInsetsController;
        this.b = e0Var;
    }
}
