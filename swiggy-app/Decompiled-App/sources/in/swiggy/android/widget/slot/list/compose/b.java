package in.swiggy.android.widget.slot.list.compose;

import androidx.compose.foundation.layout.r;
import androidx.compose.material.q1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.q;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.compose.screen.host.r3;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.d0;
import in.swiggy.android.widget.compose.kit.f0;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.compose.kit.v;
import in.swiggy.android.widget.compose.kit.y;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x008a  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x009f  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    public static final void a(h0 h0Var, in.swiggy.android.widget.compose.factory.a aVar, q qVar, k0 k0Var, m mVar, int i2, int i3) {
        int i4;
        k0 k0Var2;
        boolean z;
        k0 k0Var3;
        y1 y1VarW;
        Object objU;
        k0 k0Var4;
        k0 k0Var5;
        h0Var.getClass();
        aVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1794424227);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(h0Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.i(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var.g(qVar) ? 256 : 128;
        }
        int i5 = i3 & 8;
        if (i5 == 0) {
            if ((i2 & 3072) == 0) {
                k0Var2 = k0Var;
                i4 |= i0Var.g(k0Var2) ? Barcode.FORMAT_PDF417 : 1024;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                if (i5 != 0) {
                    k0Var2 = null;
                }
                objU = i0Var.U();
                if (objU == l.f6605a) {
                    objU = new k0(null, null, 31);
                    i0Var.t0(objU);
                }
                k0Var4 = (k0) objU;
                if (k0Var2 == null) {
                    k0Var5 = k0Var4;
                } else {
                    k0Var5 = k0Var2;
                }
                b(h0Var, aVar, k0Var5, qVar, null, i0Var, (i4 & 126) | ((i4 << 3) & 7168), 16);
            } else {
                i0Var.c0();
            }
            k0Var3 = k0Var2;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new q1(h0Var, aVar, qVar, k0Var3, i2, i3, 10);
            }
        }
        i4 |= 3072;
        k0Var2 = k0Var;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i4 & 1, z)) {
            if (i5 != 0) {
                k0Var2 = null;
            }
            objU = i0Var.U();
            if (objU == l.f6605a) {
                objU = new k0(null, null, 31);
                i0Var.t0(objU);
            }
            k0Var4 = (k0) objU;
            if (k0Var2 == null) {
                k0Var5 = k0Var4;
            } else {
                k0Var5 = k0Var2;
            }
            b(h0Var, aVar, k0Var5, qVar, null, i0Var, (i4 & 126) | ((i4 << 3) & 7168), 16);
        } else {
            i0Var.c0();
        }
        k0Var3 = k0Var2;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q1(h0Var, aVar, qVar, k0Var3, i2, i3, 10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:46:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x0094  */
    /* JADX WARN: Code duplicated, block: B:54:0x009d  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00be  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:79:0x012d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0131  */
    /* JADX WARN: Code duplicated, block: B:82:0x0171  */
    /* JADX WARN: Code duplicated, block: B:85:0x017c  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    public static final void b(h0 h0Var, in.swiggy.android.widget.compose.factory.a aVar, k0 k0Var, q qVar, v vVar, m mVar, int i2, int i3) {
        int i4;
        k0 k0Var2;
        q qVar2;
        boolean z;
        v vVar2;
        q qVar3;
        y1 y1VarW;
        int i5;
        boolean z2;
        Object objU;
        Function0 function0;
        int i6;
        boolean zI;
        v vVar3 = vVar;
        h0Var.getClass();
        aVar.getClass();
        k0Var.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(460893225);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(h0Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.i(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            k0Var2 = k0Var;
            i4 |= i0Var.g(k0Var2) ? 256 : 128;
        } else {
            k0Var2 = k0Var;
        }
        int i7 = i3 & 8;
        if (i7 == 0) {
            if ((i2 & 3072) == 0) {
                qVar2 = qVar;
                i4 |= i0Var.g(qVar2) ? Barcode.FORMAT_PDF417 : 1024;
            }
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) != 0) {
                    i6 = 8192;
                } else {
                    if ((32768 & i2) == 0) {
                        zI = i0Var.g(vVar3);
                    } else {
                        zI = i0Var.i(vVar3);
                    }
                    if (zI) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                }
                i4 |= i6;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                i0Var.e0();
                if ((i2 & 1) != 0 || i0Var.F()) {
                    if (i7 != 0) {
                        qVar2 = n.b;
                    }
                    if ((i3 & 16) != 0) {
                        vVar3 = new v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7);
                        i4 &= -57345;
                    }
                } else {
                    i0Var.c0();
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                    }
                }
                i5 = i4;
                v vVar4 = vVar3;
                q qVar4 = qVar2;
                i0Var.t();
                y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(h0Var.f69889a, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
                if ((i5 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objU = i0Var.U();
                if (z2 || objU == l.f6605a) {
                    objU = new y(new f0(h0Var, 1), null, null, 14);
                    i0Var.t0(objU);
                }
                y yVar = (y) objU;
                q qVarThen = qVar4.then(d0.a(h0Var, vVar4, h0Var, 4));
                z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode = Long.hashCode(i0Var.T);
                k kVarM = i0Var.m();
                q qVarD = j.d(i0Var, qVarThen);
                g.N0.getClass();
                function0 = f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), f.f7800j);
                androidx.compose.runtime.j.q(i0Var, f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, f.f7794d);
                aVar.b((c2) y2VarCollectAsStateWithLifecycle.getValue()).a((c2) y2VarCollectAsStateWithLifecycle.getValue(), k0Var2, yVar, i0Var, (i5 >> 3) & 112);
                i0Var.s(true);
                qVar3 = qVar4;
                vVar2 = vVar4;
            } else {
                i0Var.c0();
                vVar2 = vVar3;
                qVar3 = qVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new r3(h0Var, aVar, k0Var, qVar3, vVar2, i2, i3, 6);
            }
        }
        i4 |= 3072;
        qVar2 = qVar;
        if ((i2 & 24576) == 0) {
            if ((i3 & 16) != 0) {
                i6 = 8192;
            } else {
                if ((32768 & i2) == 0) {
                    zI = i0Var.g(vVar3);
                } else {
                    zI = i0Var.i(vVar3);
                }
                if (zI) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
            }
            i4 |= i6;
        }
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i4 & 1, z)) {
            i0Var.e0();
            if ((i2 & 1) != 0) {
                if (i7 != 0) {
                    qVar2 = n.b;
                }
                if ((i3 & 16) != 0) {
                    vVar3 = new v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7);
                    i4 &= -57345;
                }
            } else {
                if (i7 != 0) {
                    qVar2 = n.b;
                }
                if ((i3 & 16) != 0) {
                    vVar3 = new v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7);
                    i4 &= -57345;
                }
            }
            i5 = i4;
            v vVar5 = vVar3;
            q qVar5 = qVar2;
            i0Var.t();
            y2 y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(h0Var.f69889a, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            if ((i5 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objU = i0Var.U();
            if (z2) {
                objU = new y(new f0(h0Var, 1), null, null, 14);
                i0Var.t0(objU);
            } else {
                objU = new y(new f0(h0Var, 1), null, null, 14);
                i0Var.t0(objU);
            }
            y yVar2 = (y) objU;
            q qVarThen2 = qVar5.then(d0.a(h0Var, vVar5, h0Var, 4));
            z0 z0VarD2 = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            k kVarM2 = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarThen2);
            g.N0.getClass();
            function0 = f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM2, f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), f.f7800j);
            androidx.compose.runtime.j.q(i0Var, f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, f.f7794d);
            aVar.b((c2) y2VarCollectAsStateWithLifecycle2.getValue()).a((c2) y2VarCollectAsStateWithLifecycle2.getValue(), k0Var2, yVar2, i0Var, (i5 >> 3) & 112);
            i0Var.s(true);
            qVar3 = qVar5;
            vVar2 = vVar5;
        } else {
            i0Var.c0();
            vVar2 = vVar3;
            qVar3 = qVar2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r3(h0Var, aVar, k0Var, qVar3, vVar2, i2, i3, 6);
        }
    }
}
