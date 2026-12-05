package com.google.maps.android.compose;

import android.os.Parcel;
import android.os.RemoteException;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.maps.model.CameraPosition;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final androidx.work.impl.model.e f23397h = new androidx.work.impl.model.e(1, CameraPositionState$Companion$Saver$1.b, CameraPositionState$Companion$Saver$2.b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h1 f23398a;
    public final h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h1 f23399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f23400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.gms.maps.g f23401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f23402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g1 f23403g;

    public c(CameraPosition cameraPosition) {
        cameraPosition.getClass();
        this.f23398a = androidx.compose.runtime.t.p(Boolean.FALSE);
        this.b = androidx.compose.runtime.t.p(CameraMoveStartedReason.NO_MOVEMENT_YET);
        this.f23399c = androidx.compose.runtime.t.p(cameraPosition);
        this.f23400d = new Object();
    }

    public static final void a(c cVar, com.google.android.gms.maps.g gVar, com.google.android.exoplayer2.text.pgs.c cVar2, int i2, kotlinx.coroutines.m mVar) {
        cVar.getClass();
        com.google.android.exoplayer2.text.pgs.c cVar3 = new com.google.android.exoplayer2.text.pgs.c(mVar, 11);
        if (i2 == Integer.MAX_VALUE) {
            gVar.getClass();
            try {
                c0.j(cVar2, "CameraUpdate must not be null.");
                com.google.android.gms.maps.internal.d dVar = gVar.f21190a;
                com.google.android.gms.dynamic.a aVar = (com.google.android.gms.dynamic.a) cVar2.b;
                com.google.android.gms.maps.k kVar = new com.google.android.gms.maps.k(cVar3);
                Parcel parcelZza = dVar.zza();
                zzc.zzg(parcelZza, aVar);
                zzc.zzg(parcelZza, kVar);
                dVar.zzc(6, parcelZza);
            } catch (RemoteException e2) {
                com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                return;
            }
        } else {
            gVar.e(cVar2, i2, cVar3);
        }
        com.google.android.gms.dynamic.d dVar2 = new com.google.android.gms.dynamic.d(gVar, 7);
        b bVar = cVar.f23402f;
        if (bVar != null) {
            bVar.f();
        }
        cVar.f23402f = dVar2;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0090 A[Catch: all -> 0x009a, TryCatch #3 {, blocks: (B:37:0x008c, B:39:0x0090, B:41:0x0096), top: B:71:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0096 A[Catch: all -> 0x009a, TRY_LEAVE, TryCatch #3 {, blocks: (B:37:0x008c, B:39:0x0090, B:41:0x0096), top: B:71:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ae A[Catch: all -> 0x00b8, TryCatch #1 {, blocks: (B:56:0x00aa, B:58:0x00ae, B:60:0x00b4), top: B:68:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b4 A[Catch: all -> 0x00b8, TRY_LEAVE, TryCatch #1 {, blocks: (B:56:0x00aa, B:58:0x00ae, B:60:0x00b4), top: B:68:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:68:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(com.google.android.exoplayer2.text.pgs.c cVar, int i2, ContinuationImpl continuationImpl) throws Throwable {
        CameraPositionState$animate$1 cameraPositionState$animate$1;
        g1 g1Var;
        com.google.android.gms.maps.g gVar;
        com.google.android.gms.maps.g gVar2;
        if (continuationImpl instanceof CameraPositionState$animate$1) {
            cameraPositionState$animate$1 = (CameraPositionState$animate$1) continuationImpl;
            int i3 = cameraPositionState$animate$1.f23278e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cameraPositionState$animate$1.f23278e = i3 - Integer.MIN_VALUE;
            } else {
                cameraPositionState$animate$1 = new CameraPositionState$animate$1(this, continuationImpl);
            }
        } else {
            cameraPositionState$animate$1 = new CameraPositionState$animate$1(this, continuationImpl);
        }
        Object obj = cameraPositionState$animate$1.f23276c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = cameraPositionState$animate$1.f23278e;
        if (i4 != 0) {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            g1 g1Var2 = cameraPositionState$animate$1.b;
            c cVar2 = cameraPositionState$animate$1.f23275a;
            try {
                kotlin.l.b(obj);
                g1Var = g1Var2;
                this = cVar2;
                synchronized (this.f23400d) {
                    if (g1Var != null) {
                        if (this.f23403g == g1Var) {
                            this.f23403g = null;
                            gVar2 = this.f23401e;
                            if (gVar2 != null) {
                                gVar2.r();
                            }
                        }
                    }
                }
                return Unit.f87273a;
            } catch (Throwable th) {
                th = th;
                g1Var = g1Var2;
                this = cVar2;
                synchronized (this.f23400d) {
                    if (g1Var != null) {
                        if (this.f23403g == g1Var) {
                            this.f23403g = null;
                            gVar = this.f23401e;
                            if (gVar != null) {
                                gVar.r();
                            }
                        }
                    }
                    throw th;
                }
            }
        }
        kotlin.l.b(obj);
        g1Var = (g1) cameraPositionState$animate$1.getContext().get(a0.b);
        try {
            cameraPositionState$animate$1.f23275a = this;
            cameraPositionState$animate$1.b = g1Var;
            cameraPositionState$animate$1.f23278e = 1;
            kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(cameraPositionState$animate$1));
            mVar.t();
            synchronized (this.f23400d) {
                try {
                    this.f23403g = g1Var;
                    com.google.android.gms.maps.g gVar3 = this.f23401e;
                    if (gVar3 == null) {
                        final com.google.android.exoplayer2.util.r rVar = new com.google.android.exoplayer2.util.r(i2, mVar, this, cVar);
                        b bVar = this.f23402f;
                        if (bVar != null) {
                            bVar.f();
                        }
                        this.f23402f = rVar;
                        mVar.v(new Function1<Throwable, Unit>() { // from class: com.google.maps.android.compose.CameraPositionState$animate$2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                c cVar3 = this.b;
                                Object obj3 = cVar3.f23400d;
                                com.google.android.exoplayer2.util.r rVar2 = rVar;
                                synchronized (obj3) {
                                    if (cVar3.f23402f == rVar2) {
                                        cVar3.f23402f = null;
                                    }
                                }
                                return Unit.f87273a;
                            }
                        });
                    } else {
                        a(this, gVar3, cVar, i2, mVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (mVar.s() == coroutineSingletons) {
                return coroutineSingletons;
            }
            synchronized (this.f23400d) {
                if (g1Var != null) {
                    if (this.f23403g == g1Var) {
                        this.f23403g = null;
                        gVar2 = this.f23401e;
                        if (gVar2 != null) {
                            gVar2.r();
                        }
                    }
                }
                return Unit.f87273a;
            }
        } catch (Throwable th3) {
            th = th3;
            synchronized (this.f23400d) {
                if (g1Var != null) {
                    if (this.f23403g == g1Var) {
                        this.f23403g = null;
                        gVar = this.f23401e;
                        if (gVar != null) {
                            gVar.r();
                        }
                    }
                }
            }
            throw th;
        }
    }

    public final void c(com.google.android.gms.maps.g gVar) {
        synchronized (this.f23400d) {
            try {
                com.google.android.gms.maps.g gVar2 = this.f23401e;
                if (gVar2 == null && gVar == null) {
                    return;
                }
                if (gVar2 != null && gVar != null) {
                    throw new IllegalStateException("CameraPositionState may only be associated with one GoogleMap at a time");
                }
                this.f23401e = gVar;
                if (gVar == null) {
                    ((w2) this.f23398a).setValue(Boolean.FALSE);
                } else {
                    gVar.i(in.swiggy.android.utils.toolargetool.d.v((CameraPosition) ((w2) this.f23399c).getValue()));
                }
                b bVar = this.f23402f;
                if (bVar != null) {
                    this.f23402f = null;
                    bVar.n(gVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
