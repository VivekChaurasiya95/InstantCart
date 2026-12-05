package androidx.camera.camera2.interop;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Point;
import android.os.IInterface;
import android.os.Parcel;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Surface;
import androidx.appcompat.app.q;
import androidx.camera.core.b0;
import androidx.camera.core.impl.c0;
import androidx.camera.core.impl.h1;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.r0;
import androidx.camera.core.processing.p;
import androidx.camera.core.processing.util.GLUtils$InputFormat;
import androidx.camera.core.q1;
import androidx.camera.core.r1;
import androidx.camera.view.t;
import androidx.compose.foundation.text.c1;
import androidx.compose.foundation.text.p2;
import androidx.compose.runtime.j2;
import androidx.compose.runtime.w2;
import androidx.compose.ui.text.x0;
import androidx.concurrent.futures.k;
import androidx.concurrent.futures.o;
import androidx.core.os.e;
import androidx.work.RxWorker;
import androidx.work.a0;
import androidx.work.multiprocess.RemoteListenableDelegatingWorker;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import androidx.work.multiprocess.l;
import androidx.work.multiprocess.m;
import androidx.work.multiprocess.parcelable.ParcelableRemoteWorkRequest;
import androidx.work.multiprocess.parcelable.ParcelableWorkRequest;
import com.facebook.appevents.internal.j;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason;
import com.google.android.datatransport.runtime.scheduling.persistence.h;
import com.google.android.exoplayer2.analytics.v;
import com.google.android.exoplayer2.e2;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.j1;
import com.google.android.exoplayer2.k1;
import com.google.android.exoplayer2.m1;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.o1;
import com.google.android.exoplayer2.source.l1;
import com.google.android.exoplayer2.trackselection.w;
import com.google.android.exoplayer2.util.g;
import com.google.android.exoplayer2.util.i;
import com.google.android.exoplayer2.util.x;
import com.google.android.exoplayer2.video.u;
import com.google.android.exoplayer2.z0;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.common.collect.ImmutableList;
import com.google.firebase.messaging.EnhancedIntentService;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.phonepe.intent.sdk.api.PhonePe;
import com.phonepe.intent.sdk.api.ShowPhonePeCallback;
import io.reactivex.s;
import io.reactivex.schedulers.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import jmjou.jmjou;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements q0, k, q1, androidx.camera.core.impl.utils.futures.a, j2, e, l, j, h, com.google.android.exoplayer2.util.h, i, com.google.android.exoplayer2.trackselection.k, OnCompleteListener, ShowPhonePeCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1289a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1290c;

    public /* synthetic */ d(int i2, Object obj, Object obj2) {
        this.f1289a = i2;
        this.b = obj;
        this.f1290c = obj2;
    }

    @Override // androidx.work.multiprocess.l
    public void a(IInterface iInterface, m mVar) {
        int i2 = this.f1289a;
        Object obj = this.f1290c;
        Object obj2 = this.b;
        switch (i2) {
            case 11:
                byte[] bArrL = com.facebook.appevents.cloudbridge.c.L(new ParcelableRemoteWorkRequest((String) obj2, ((RemoteListenableDelegatingWorker) obj).f12845f));
                bArrL.getClass();
                androidx.work.multiprocess.a aVar = (androidx.work.multiprocess.a) ((androidx.work.multiprocess.c) iInterface);
                aVar.getClass();
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(androidx.work.multiprocess.c.V0);
                    parcelObtain.writeByteArray(bArrL);
                    parcelObtain.writeStrongInterface(mVar);
                    aVar.f12860a.transact(1, parcelObtain, null, 1);
                    return;
                } finally {
                    parcelObtain.recycle();
                }
            default:
                String str = RemoteWorkManagerClient.f12849j;
                ((androidx.work.multiprocess.e) iInterface).y((String) obj, com.facebook.appevents.cloudbridge.c.L(new ParcelableWorkRequest((a0) obj2)), mVar);
                return;
        }
    }

    @Override // androidx.camera.core.impl.utils.futures.a
    public com.google.common.util.concurrent.j apply(Object obj) {
        h1 h1Var = (h1) this.b;
        ArrayList arrayList = (ArrayList) this.f1290c;
        b0 b0Var = (b0) h1Var.f1472d;
        Object objE = 100;
        try {
            objE = ((c0) arrayList.get(0)).b.e(c0.f1428j);
        } catch (IllegalArgumentException unused) {
        }
        Integer num = (Integer) objE;
        Objects.requireNonNull(num);
        int iIntValue = num.intValue();
        Object objE2 = 0;
        try {
            objE2 = ((c0) arrayList.get(0)).b.e(c0.f1427i);
        } catch (IllegalArgumentException unused2) {
        }
        Integer num2 = (Integer) objE2;
        Objects.requireNonNull(num2);
        int iIntValue2 = num2.intValue();
        org.jose4j.jwa.e eVar = ((androidx.camera.core.streamsharing.d) b0Var.b).s;
        if (eVar == null) {
            return new androidx.camera.core.impl.utils.futures.m(new Exception("Failed to take picture: pipeline is not ready."), 1);
        }
        androidx.camera.core.processing.d dVar = (androidx.camera.core.processing.d) eVar.b;
        androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
        jVar.f8881c = new o();
        androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar);
        jVar.b = mVar;
        jVar.f8880a = androidx.camera.camera2.internal.l.class;
        try {
            dVar.d(new q(18, dVar, new androidx.camera.core.processing.a(iIntValue, iIntValue2, jVar)), new androidx.camera.core.impl.utils.futures.i(jVar, 1));
            jVar.f8880a = "DefaultSurfaceProcessor#snapshot";
        } catch (Exception e2) {
            mVar.a(e2);
        }
        return androidx.camera.core.impl.utils.futures.k.d(mVar);
    }

    @Override // androidx.concurrent.futures.k
    public Object attachCompleter(androidx.concurrent.futures.j jVar) {
        int i2 = this.f1289a;
        Object obj = this.f1290c;
        Object obj2 = this.b;
        switch (i2) {
            case 2:
                ((AtomicReference) obj).set(jVar);
                return "SurfaceRequest-surface-recreation(" + ((r1) obj2).hashCode() + ")";
            case 6:
                t tVar = (t) obj2;
                Surface surface = (Surface) obj;
                in.swiggy.android.instamart_widgets.di.b.s("TextureViewImpl", "Surface set on Preview.");
                tVar.f2031h.a(surface, in.swiggy.android.dodineoutwidgets.di.a.m(), new p(jVar, 2));
                return "provideSurface[request=" + tVar.f2031h + " surface=" + surface + "]";
            default:
                RxWorker rxWorker = (RxWorker) obj2;
                Executor backgroundExecutor = rxWorker.getBackgroundExecutor();
                s sVar = f.f86926a;
                new io.reactivex.internal.operators.single.d(((io.reactivex.t) obj).e(new io.reactivex.internal.schedulers.h(backgroundExecutor)), new io.reactivex.internal.schedulers.h(((androidx.work.impl.utils.taskexecutor.c) rxWorker.getTaskExecutor()).f12776a), 0).c(new com.airbnb.lottie.network.d(jVar, 15));
                return "converted single to future";
        }
    }

    @Override // com.facebook.appevents.internal.j
    public void b(File file) {
        com.facebook.appevents.ml.d dVar = (com.facebook.appevents.ml.d) this.b;
        com.facebook.appevents.ml.b bVar = (com.facebook.appevents.ml.b) this.f1290c;
        file.getClass();
        dVar.f16195g = bVar;
        dVar.f16194f = file;
        Runnable runnable = dVar.f16196h;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // androidx.camera.core.q1
    public void c(androidx.camera.core.k kVar) {
        androidx.camera.core.processing.d dVar = (androidx.camera.core.processing.d) this.b;
        r1 r1Var = (r1) this.f1290c;
        GLUtils$InputFormat gLUtils$InputFormat = GLUtils$InputFormat.DEFAULT;
        if (r1Var.f1861c.a() && kVar.f1703d) {
            gLUtils$InputFormat = GLUtils$InputFormat.YUV;
        }
        androidx.camera.core.processing.f fVar = dVar.f1768a;
        androidx.camera.core.processing.util.h.d(fVar.f1779a, true);
        androidx.camera.core.processing.util.h.c(fVar.f1780c);
        if (fVar.f1789l != gLUtils$InputFormat) {
            fVar.f1789l = gLUtils$InputFormat;
            fVar.k(fVar.f1790m);
        }
    }

    @Override // androidx.camera.core.impl.q0
    public void d(r0 r0Var) {
        int i2 = this.f1289a;
        Object obj = this.f1290c;
        Object obj2 = this.b;
        switch (i2) {
            case 1:
                ((q0) obj).d((defpackage.b) obj2);
                break;
            default:
                ((q0) obj).d((in.swiggy.android.widget.compact.item.v2.compose.factory.j) obj2);
                break;
        }
    }

    @Override // androidx.compose.runtime.j2
    public boolean e() {
        androidx.compose.foundation.lazy.layout.q1 q1Var = (androidx.compose.foundation.lazy.layout.q1) this.b;
        androidx.compose.foundation.lazy.layout.b bVar = (androidx.compose.foundation.lazy.layout.b) this.f1290c;
        if (!q1Var.q) {
            q1Var.h();
            long jA = androidx.compose.foundation.lazy.layout.b.a(q1Var.o, bVar.f3941a);
            bVar.f3941a = jA;
            q1Var.q = !q1Var.g(q1Var.n, jA + bVar.b);
        }
        return q1Var.q;
    }

    @Override // com.google.android.exoplayer2.util.i
    public void f(Object obj, g gVar) {
        v vVar = (v) this.b;
        o1 o1Var = (o1) this.f1290c;
        com.google.android.exoplayer2.analytics.c cVar = (com.google.android.exoplayer2.analytics.c) obj;
        SparseArray sparseArray = vVar.f16921e;
        com.google.android.exoplayer2.analytics.b bVar = new com.google.android.exoplayer2.analytics.b();
        SparseBooleanArray sparseBooleanArray = gVar.f19712a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i2 = 0; i2 < sparseBooleanArray.size(); i2++) {
            int iA = gVar.a(i2);
            com.google.android.exoplayer2.analytics.a aVar = (com.google.android.exoplayer2.analytics.a) sparseArray.get(iA);
            aVar.getClass();
            sparseArray2.append(iA, aVar);
        }
        cVar.onEvents(o1Var, bVar);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0079  */
    @Override // com.google.android.exoplayer2.trackselection.k
    public ImmutableList g(int i2, l1 l1Var, int[] iArr) {
        int i3;
        int i4;
        int i5;
        int i6;
        l1 l1Var2 = l1Var;
        int i7 = this.f1289a;
        Object obj = this.f1290c;
        com.google.android.exoplayer2.trackselection.g gVar = (com.google.android.exoplayer2.trackselection.g) this.b;
        switch (i7) {
            case 26:
                int i8 = ((int[]) obj)[i2];
                int i9 = gVar.f19309i;
                int i10 = gVar.f19310j;
                boolean z = gVar.f19311k;
                if (i9 == Integer.MAX_VALUE || i10 == Integer.MAX_VALUE) {
                    i3 = Integer.MAX_VALUE;
                } else {
                    i3 = Integer.MAX_VALUE;
                    for (int i11 = 0; i11 < l1Var2.f18629a; i11++) {
                        o0 o0Var = l1Var2.f18630c[i11];
                        int i12 = o0Var.q;
                        int i13 = o0Var.r;
                        if (i12 > 0 && i13 > 0) {
                            if (!z) {
                                i5 = i9;
                                i6 = i10;
                            } else if ((i12 > i13) != (i9 > i10)) {
                                i6 = i9;
                                i5 = i10;
                            } else {
                                i5 = i9;
                                i6 = i10;
                            }
                            int i14 = i12 * i6;
                            int i15 = i13 * i5;
                            Point point = i14 >= i15 ? new Point(i5, x.f(i15, i12)) : new Point(x.f(i14, i13), i6);
                            int i16 = o0Var.q;
                            int i17 = i16 * i13;
                            if (i16 >= ((int) (point.x * 0.98f)) && i13 >= ((int) (point.y * 0.98f)) && i17 < i3) {
                                i3 = i17;
                            }
                        }
                    }
                }
                int i18 = ImmutableList.b;
                Object[] objArrCopyOf = new Object[4];
                int i19 = 0;
                int i20 = 0;
                while (i19 < l1Var2.f18629a) {
                    o0 o0Var2 = l1Var2.f18630c[i19];
                    int i21 = o0Var2.q;
                    int i22 = (i21 == -1 || (i4 = o0Var2.r) == -1) ? -1 : i21 * i4;
                    boolean z2 = i3 == Integer.MAX_VALUE || (i22 != -1 && i22 <= i3);
                    com.google.android.exoplayer2.trackselection.g gVar2 = gVar;
                    com.google.android.exoplayer2.trackselection.m mVar = new com.google.android.exoplayer2.trackselection.m(i2, l1Var2, i19, gVar2, iArr[i19], i8, z2);
                    int i23 = i20 + 1;
                    if (objArrCopyOf.length < i23) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, in.swiggy.android.network.interceptors.v.l(objArrCopyOf.length, i23));
                    }
                    objArrCopyOf[i20] = mVar;
                    i19++;
                    l1Var2 = l1Var;
                    i20 = i23;
                    gVar = gVar2;
                }
                return ImmutableList.i(i20, objArrCopyOf);
            default:
                String str = (String) obj;
                int i24 = ImmutableList.b;
                Object[] objArrCopyOf2 = new Object[4];
                int i25 = 0;
                int i26 = 0;
                while (i25 < l1Var2.f18629a) {
                    com.google.android.exoplayer2.trackselection.g gVar3 = gVar;
                    com.google.android.exoplayer2.trackselection.j jVar = new com.google.android.exoplayer2.trackselection.j(i2, l1Var2, i25, gVar3, iArr[i25], str);
                    int i27 = i26 + 1;
                    if (objArrCopyOf2.length < i27) {
                        objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, in.swiggy.android.network.interceptors.v.l(objArrCopyOf2.length, i27));
                    }
                    objArrCopyOf2[i26] = jVar;
                    i25++;
                    i26 = i27;
                    gVar = gVar3;
                }
                return ImmutableList.i(i26, objArrCopyOf2);
        }
    }

    public in.swiggy.android.mxn.grid.helpers.i h(c1 c1Var) {
        p2 p2Var = (p2) this.b;
        androidx.compose.ui.text.f fVar = (androidx.compose.ui.text.f) this.f1290c;
        x0 x0Var = (x0) ((w2) p2Var.f5016a).getValue();
        int i2 = 0;
        if (x0Var == null) {
            return new in.swiggy.android.mxn.grid.helpers.i(i2, i2, new androidx.activity.compose.b(12));
        }
        androidx.compose.ui.text.f fVarC = p2.c(fVar, x0Var);
        if (fVarC == null) {
            return new in.swiggy.android.mxn.grid.helpers.i(i2, i2, new androidx.activity.compose.b(13));
        }
        androidx.compose.ui.unit.l lVarY0 = com.facebook.internal.x.y0(x0Var.i(fVarC.b, fVarC.f8401c).g());
        return new in.swiggy.android.mxn.grid.helpers.i(lVarY0.f8735c - lVarY0.f8734a, lVarY0.a(), new androidx.activity.e(lVarY0, 10));
    }

    @Override // com.google.android.exoplayer2.util.h
    public void invoke(Object obj) {
        int i2 = this.f1289a;
        Object obj2 = this.f1290c;
        Object obj3 = this.b;
        switch (i2) {
            case 15:
                ((m1) obj).onTracksChanged(((i1) obj3).f17854h, (com.google.android.exoplayer2.trackselection.s) obj2);
                break;
            case 16:
                ((com.google.android.exoplayer2.analytics.c) obj).onMediaMetadataChanged((com.google.android.exoplayer2.analytics.a) obj3, (z0) obj2);
                break;
            case 17:
                ((com.google.android.exoplayer2.analytics.c) obj).onPlaybackParametersChanged((com.google.android.exoplayer2.analytics.a) obj3, (j1) obj2);
                break;
            case 18:
            default:
                ((com.google.android.exoplayer2.analytics.c) obj).onTrackSelectionParametersChanged((com.google.android.exoplayer2.analytics.a) obj3, (w) obj2);
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((com.google.android.exoplayer2.analytics.c) obj).onTracksInfoChanged((com.google.android.exoplayer2.analytics.a) obj3, (e2) obj2);
                break;
            case 20:
                ((com.google.android.exoplayer2.analytics.c) obj).onAvailableCommandsChanged((com.google.android.exoplayer2.analytics.a) obj3, (k1) obj2);
                break;
            case 21:
                ((com.google.android.exoplayer2.analytics.c) obj).onCues((com.google.android.exoplayer2.analytics.a) obj3, (List) obj2);
                break;
            case 22:
                ((com.google.android.exoplayer2.analytics.c) obj).onDeviceInfoChanged((com.google.android.exoplayer2.analytics.a) obj3, (com.google.android.exoplayer2.l) obj2);
                break;
            case 23:
                ((com.google.android.exoplayer2.analytics.c) obj).onMetadata((com.google.android.exoplayer2.analytics.a) obj3, (Metadata) obj2);
                break;
            case 24:
                com.google.android.exoplayer2.analytics.a aVar = (com.google.android.exoplayer2.analytics.a) obj3;
                u uVar = (u) obj2;
                com.google.android.exoplayer2.analytics.c cVar = (com.google.android.exoplayer2.analytics.c) obj;
                cVar.onVideoSizeChanged(aVar, uVar);
                cVar.onVideoSizeChanged(aVar, uVar.f19906a, uVar.b, uVar.f19907c, uVar.f19908d);
                break;
        }
    }

    @Override // androidx.core.os.e
    public void onCancel() {
        androidx.transition.v vVar = (androidx.transition.v) this.b;
        androidx.fragment.app.c cVar = (androidx.fragment.app.c) this.f1290c;
        vVar.cancel();
        cVar.run();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        ((EnhancedIntentService) this.b).lambda$onStartCommand$1((Intent) this.f1290c, task);
    }

    @Override // com.phonepe.intent.sdk.api.ShowPhonePeCallback
    public void onResponse(boolean z) {
        PhonePe.irjuc((jmjou) this.b, (ShowPhonePeCallback) this.f1290c, z);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.h
    /* JADX INFO: renamed from: apply, reason: collision with other method in class */
    public Object mo1apply(Object obj) {
        com.google.android.datatransport.runtime.scheduling.persistence.j jVar = (com.google.android.datatransport.runtime.scheduling.persistence.j) this.b;
        String str = (String) this.f1290c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        jVar.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        Cursor cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabase, "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
        while (cursorRawQuery.moveToNext()) {
            try {
                jVar.q(cursorRawQuery.getInt(0), LogEventDropped$Reason.MAX_RETRIES_REACHED, cursorRawQuery.getString(1));
            } catch (Throwable th) {
                cursorRawQuery.close();
                throw th;
            }
        }
        cursorRawQuery.close();
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }
}
