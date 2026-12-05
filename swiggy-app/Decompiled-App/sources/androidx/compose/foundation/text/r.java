package androidx.compose.foundation.text;

import android.os.Trace;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.lifecycle.MutableLiveData;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5021a = 0;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f5025f;

    public /* synthetic */ r(androidx.compose.ui.text.b1 b1Var, LayoutDirection layoutDirection, String str, androidx.compose.ui.unit.d dVar, androidx.compose.ui.text.font.h hVar) {
        this.f5022c = b1Var;
        this.f5023d = layoutDirection;
        this.b = str;
        this.f5024e = dVar;
        this.f5025f = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        androidx.compose.runtime.snapshots.b bVarC;
        int i2 = this.f5021a;
        Object obj = this.f5025f;
        Object obj2 = this.f5024e;
        Object obj3 = this.f5023d;
        Object obj4 = this.f5022c;
        switch (i2) {
            case 0:
                androidx.compose.ui.text.b1 b1Var = (androidx.compose.ui.text.b1) obj4;
                LayoutDirection layoutDirection = (LayoutDirection) obj3;
                String str = this.b;
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) obj2;
                androidx.compose.ui.text.font.h hVar = (androidx.compose.ui.text.font.h) obj;
                Trace.beginSection("BackgroundTextMeasurement");
                try {
                    androidx.compose.runtime.snapshots.f fVarJ = androidx.compose.runtime.snapshots.m.j();
                    androidx.compose.runtime.snapshots.b bVar = fVarJ instanceof androidx.compose.runtime.snapshots.b ? (androidx.compose.runtime.snapshots.b) fVarJ : null;
                    if (bVar == null || (bVarC = bVar.C(null, null)) == null) {
                        throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                    }
                    try {
                        androidx.compose.runtime.snapshots.f fVarJ2 = bVarC.j();
                        try {
                            androidx.compose.ui.text.b1 b1VarS = com.facebook.appevents.c.S(b1Var, layoutDirection);
                            EmptyList emptyList = EmptyList.f87280a;
                            androidx.compose.ui.text.platform.d dVar2 = new androidx.compose.ui.text.platform.d(str, b1VarS, emptyList, emptyList, hVar, dVar);
                            dVar2.b();
                            dVar2.c();
                            androidx.compose.runtime.snapshots.f.q(fVarJ2);
                            bVarC.w().f();
                            bVarC.c();
                            Trace.endSection();
                            return;
                        } catch (Throwable th) {
                            androidx.compose.runtime.snapshots.f.q(fVarJ2);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            bVarC.c();
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    Trace.endSection();
                    throw th4;
                }
            default:
                String str2 = this.b;
                Function0 function0 = (Function0) obj3;
                MutableLiveData mutableLiveData = (MutableLiveData) obj2;
                androidx.concurrent.futures.j jVar = (androidx.concurrent.futures.j) obj;
                ((androidx.work.s) obj4).getClass();
                boolean zB0 = com.bumptech.glide.d.b0();
                if (zB0) {
                    try {
                        Trace.beginSection(com.bumptech.glide.d.E0(str2));
                    } catch (Throwable th5) {
                        if (!zB0) {
                            throw th5;
                        }
                        Trace.endSection();
                        throw th5;
                    }
                }
                try {
                    function0.invoke();
                    androidx.work.x xVar = androidx.work.y.b;
                    mutableLiveData.postValue(xVar);
                    jVar.b(xVar);
                    break;
                } catch (Throwable th6) {
                    mutableLiveData.postValue(new androidx.work.v(th6));
                    jVar.d(th6);
                    break;
                }
                if (zB0) {
                    Trace.endSection();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ r(androidx.work.s sVar, String str, Function0 function0, MutableLiveData mutableLiveData, androidx.concurrent.futures.j jVar) {
        this.f5022c = sVar;
        this.b = str;
        this.f5023d = function0;
        this.f5024e = mutableLiveData;
        this.f5025f = jVar;
    }
}
