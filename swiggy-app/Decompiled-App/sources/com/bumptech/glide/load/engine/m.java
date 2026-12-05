package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.Registry$MissingComponentException;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f15269a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.load.resource.transcode.a f15270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.core.util.c f15271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f15272e;

    public m(Class cls, Class cls2, Class cls3, List list, com.bumptech.glide.load.resource.transcode.a aVar, androidx.core.util.c cVar) {
        this.f15269a = cls;
        this.b = list;
        this.f15270c = aVar;
        this.f15271d = cVar;
        this.f15272e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c9  */
    public final c0 a(int i2, int i3, com.bumptech.glide.load.g gVar, com.bumptech.glide.load.data.f fVar, h0 h0Var) {
        c0 c0VarA;
        com.bumptech.glide.load.j jVar;
        EncodeStrategy encodeStrategyO;
        com.bumptech.glide.load.i iVarA;
        c0 c0Var;
        boolean z;
        boolean z2;
        Object fVar2;
        androidx.core.util.c cVar = this.f15271d;
        Object objAcquire = cVar.acquire();
        com.bumptech.glide.e.h(objAcquire, "Argument must not be null");
        List list = (List) objAcquire;
        try {
            c0 c0VarB = b(fVar, i2, i3, gVar, list);
            cVar.a(list);
            l lVar = (l) h0Var.b;
            DataSource dataSource = (DataSource) h0Var.f15234a;
            i iVar = lVar.f15257a;
            Class<?> cls = c0VarB.get().getClass();
            if (dataSource != DataSource.RESOURCE_DISK_CACHE) {
                com.bumptech.glide.load.j jVarE = iVar.e(cls);
                jVar = jVarE;
                c0VarA = jVarE.a(lVar.f15263h, c0VarB, lVar.f15267l, lVar.f15268m);
            } else {
                c0VarA = c0VarB;
                jVar = null;
            }
            if (!c0VarB.equals(c0VarA)) {
                c0VarB.c();
            }
            if (iVar.f15236c.a().f15097d.a(c0VarA.d()) != null) {
                iVarA = iVar.f15236c.a().f15097d.a(c0VarA.d());
                if (iVarA == null) {
                    final Class clsD = c0VarA.d();
                    throw new Registry$MissingComponentException(clsD) { // from class: com.bumptech.glide.Registry$NoResultEncoderAvailableException
                        {
                            super(androidx.camera.camera2.internal.l.l(clsD, "Failed to find result encoder for resource class: ", ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary."));
                        }
                    };
                }
                encodeStrategyO = iVarA.o(lVar.o);
            } else {
                encodeStrategyO = EncodeStrategy.NONE;
                iVarA = null;
            }
            com.bumptech.glide.load.d dVar = lVar.x;
            ArrayList arrayListB = iVar.b();
            int size = arrayListB.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    c0Var = null;
                    z = false;
                    break;
                }
                c0Var = null;
                if (((com.bumptech.glide.load.model.u) arrayListB.get(i4)).f15379a.equals(dVar)) {
                    z = true;
                    break;
                }
                i4++;
            }
            switch (lVar.n.f15277a) {
                case 0:
                    if (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    break;
                case 1:
                case 2:
                    z2 = false;
                    break;
                default:
                    if (((!z && dataSource == DataSource.DATA_DISK_CACHE) || dataSource == DataSource.LOCAL) && encodeStrategyO == EncodeStrategy.TRANSFORMED) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    break;
            }
            if (z2) {
                if (iVarA == null) {
                    final Class<?> cls2 = c0VarA.get().getClass();
                    throw new Registry$MissingComponentException(cls2) { // from class: com.bumptech.glide.Registry$NoResultEncoderAvailableException
                        {
                            super(androidx.camera.camera2.internal.l.l(cls2, "Failed to find result encoder for resource class: ", ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary."));
                        }
                    };
                }
                int i5 = j.f15254c[encodeStrategyO.ordinal()];
                if (i5 == 1) {
                    fVar2 = new f(lVar.x, lVar.f15264i);
                } else {
                    if (i5 != 2) {
                        com.facebook.appevents.h.g(encodeStrategyO, "Unknown strategy: ");
                        return c0Var;
                    }
                    fVar2 = new e0(iVar.f15236c.f15075a, lVar.x, lVar.f15264i, lVar.f15267l, lVar.f15268m, jVar, cls, lVar.o);
                }
                b0 b0Var = (b0) b0.f15148e.acquire();
                b0Var.f15151d = false;
                b0Var.f15150c = 1;
                b0Var.b = c0VarA;
                androidx.work.impl.model.z zVar = lVar.f15261f;
                zVar.b = fVar2;
                zVar.f12685c = iVarA;
                zVar.f12686d = b0Var;
                c0VarA = b0Var;
            }
            return this.f15270c.h(c0VarA, gVar);
        } catch (Throwable th) {
            cVar.a(list);
            throw th;
        }
    }

    public final c0 b(com.bumptech.glide.load.data.f fVar, int i2, int i3, com.bumptech.glide.load.g gVar, List list) throws GlideException {
        List list2 = this.b;
        int size = list2.size();
        c0 c0VarB = null;
        for (int i4 = 0; i4 < size; i4++) {
            com.bumptech.glide.load.h hVar = (com.bumptech.glide.load.h) list2.get(i4);
            try {
                if (hVar.a(fVar.e(), gVar)) {
                    c0VarB = hVar.b(fVar.e(), i2, i3, gVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e2) {
                if (Log.isLoggable("DecodePath", 2)) {
                    LogInstrumentation.v("DecodePath", "Failed to decode data for " + hVar, e2);
                }
                list.add(e2);
            }
            if (c0VarB != null) {
                break;
            }
        }
        if (c0VarB != null) {
            return c0VarB;
        }
        throw new GlideException(this.f15272e, new ArrayList(list));
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.f15269a + ", decoders=" + this.b + ", transcoder=" + this.f15270c + '}';
    }
}
