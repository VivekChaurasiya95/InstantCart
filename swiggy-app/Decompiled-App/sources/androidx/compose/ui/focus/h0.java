package androidx.compose.ui.focus;

import androidx.compose.ui.node.c1;
import androidx.compose.ui.node.y1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h0 {
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        if (r11 >= r2) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        if (r10 <= r7) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        if (r9 >= r6) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        if (r8 <= r5) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
    
        if (r21 != 3) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
    
        if (r21 != 4) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0050, code lost:
    
        if (r21 != 3) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
    
        r1 = r11 - r19.f6994c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
    
        if (r21 != 4) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0059, code lost:
    
        r1 = r19.f6993a - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005d, code lost:
    
        if (r21 != 5) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005f, code lost:
    
        r1 = r9 - r19.f6995d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r21 != 6) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
    
        r1 = r19.b - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006d, code lost:
    
        if (r1 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006f, code lost:
    
        r1 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0071, code lost:
    
        if (r21 != 3) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0073, code lost:
    
        r11 = r11 - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0075, code lost:
    
        if (r21 != 4) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0077, code lost:
    
        r11 = r2 - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007a, code lost:
    
        if (r21 != 5) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007c, code lost:
    
        r11 = r9 - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007f, code lost:
    
        if (r21 != 6) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0081, code lost:
    
        r11 = r6 - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0087, code lost:
    
        if (r11 >= 1.0f) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0089, code lost:
    
        r11 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008c, code lost:
    
        if (r1 >= r11) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x008e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x008f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0090, code lost:
    
        defpackage.e.f("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0093, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0094, code lost:
    
        defpackage.e.f("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0097, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0098, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean a(androidx.compose.ui.geometry.c cVar, androidx.compose.ui.geometry.c cVar2, androidx.compose.ui.geometry.c cVar3, int i2) {
        boolean zB = b(i2, cVar3, cVar);
        float f2 = cVar3.b;
        float f3 = cVar3.f6995d;
        float f4 = cVar3.f6993a;
        float f5 = cVar3.f6994c;
        float f6 = cVar.f6995d;
        float f7 = cVar.b;
        float f8 = cVar.f6994c;
        float f9 = cVar.f6993a;
        if (!zB && b(i2, cVar2, cVar)) {
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        if (i2 != 6) {
                            defpackage.e.f("This function should only be used for 2-D focus search");
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean b(int i2, androidx.compose.ui.geometry.c cVar, androidx.compose.ui.geometry.c cVar2) {
        if (i2 == 3 || i2 == 4) {
            return cVar.f6995d > cVar2.b && cVar.b < cVar2.f6995d;
        }
        if (i2 == 5 || i2 == 6) {
            return cVar.f6994c > cVar2.f6993a && cVar.f6993a < cVar2.f6994c;
        }
        defpackage.e.f("This function should only be used for 2-D focus search");
        return false;
    }

    public static final void c(z zVar, androidx.compose.runtime.collection.c cVar) {
        if (!zVar.f7911a.n) {
            androidx.compose.ui.internal.a.c("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.c cVar2 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
        androidx.compose.ui.p pVar = zVar.f7911a;
        androidx.compose.ui.p pVar2 = pVar.f7915f;
        if (pVar2 == null) {
            androidx.compose.ui.node.k.a(cVar2, pVar);
        } else {
            cVar2.b(pVar2);
        }
        while (true) {
            int i2 = cVar2.f6311c;
            if (i2 == 0) {
                return;
            }
            androidx.compose.ui.p pVarC = (androidx.compose.ui.p) cVar2.k(i2 - 1);
            if ((pVarC.f7913d & 1024) == 0) {
                androidx.compose.ui.node.k.a(cVar2, pVarC);
            } else {
                while (pVarC != null) {
                    if ((pVarC.f7912c & 1024) != 0) {
                        androidx.compose.runtime.collection.c cVar3 = null;
                        while (pVarC != null) {
                            if (pVarC instanceof z) {
                                z zVar2 = (z) pVarC;
                                if (zVar2.n && !androidx.compose.ui.node.k.j(zVar2).R) {
                                    if (zVar2.c1().f6971a) {
                                        cVar.b(zVar2);
                                    } else {
                                        c(zVar2, cVar);
                                    }
                                }
                            } else if ((pVarC.f7912c & 1024) != 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                                int i3 = 0;
                                for (androidx.compose.ui.p pVar3 = ((androidx.compose.ui.node.j) pVarC).p; pVar3 != null; pVar3 = pVar3.f7915f) {
                                    if ((pVar3.f7912c & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            pVarC = pVar3;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                            }
                                            if (pVarC != null) {
                                                cVar3.b(pVarC);
                                                pVarC = null;
                                            }
                                            cVar3.b(pVar3);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            pVarC = androidx.compose.ui.node.k.c(cVar3);
                        }
                        break;
                    }
                    pVarC = pVarC.f7915f;
                }
            }
        }
    }

    public static final z d(androidx.compose.runtime.collection.c cVar, androidx.compose.ui.geometry.c cVar2, int i2) {
        androidx.compose.ui.geometry.c cVarH;
        z zVar = null;
        if (i2 == 3) {
            cVarH = cVar2.h((cVar2.f6994c - cVar2.f6993a) + 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        } else if (i2 == 4) {
            cVarH = cVar2.h(-((cVar2.f6994c - cVar2.f6993a) + 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        } else if (i2 == 5) {
            cVarH = cVar2.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (cVar2.f6995d - cVar2.b) + 1.0f);
        } else {
            if (i2 != 6) {
                defpackage.e.f("This function should only be used for 2-D focus search");
                return null;
            }
            cVarH = cVar2.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -((cVar2.f6995d - cVar2.b) + 1.0f));
        }
        Object[] objArr = cVar.f6310a;
        int i3 = cVar.f6311c;
        for (int i4 = 0; i4 < i3; i4++) {
            z zVar2 = (z) objArr[i4];
            if (t.e(zVar2)) {
                androidx.compose.ui.geometry.c cVarB = t.b(zVar2);
                if (h(cVarB, cVarH, cVar2, i2)) {
                    zVar = zVar2;
                    cVarH = cVarB;
                }
            }
        }
        return zVar;
    }

    public static final boolean e(z zVar, int i2, Function1 function1) {
        androidx.compose.ui.geometry.c cVar;
        androidx.compose.runtime.collection.c cVar2 = new androidx.compose.runtime.collection.c(new z[16]);
        c(zVar, cVar2);
        int i3 = cVar2.f6311c;
        if (i3 <= 1) {
            z zVar2 = (z) (i3 == 0 ? null : cVar2.f6310a[0]);
            if (zVar2 != null) {
                return ((Boolean) function1.invoke(zVar2)).booleanValue();
            }
        } else {
            if (i2 == 7) {
                i2 = 4;
            }
            if (i2 == 4 || i2 == 6) {
                androidx.compose.ui.geometry.c cVarB = t.b(zVar);
                float f2 = cVarB.f6993a;
                float f3 = cVarB.b;
                cVar = new androidx.compose.ui.geometry.c(f2, f3, f2, f3);
            } else {
                if (i2 != 3 && i2 != 5) {
                    defpackage.e.f("This function should only be used for 2-D focus search");
                    return false;
                }
                androidx.compose.ui.geometry.c cVarB2 = t.b(zVar);
                float f4 = cVarB2.f6994c;
                float f5 = cVarB2.f6995d;
                cVar = new androidx.compose.ui.geometry.c(f4, f5, f4, f5);
            }
            z zVarD = d(cVar2, cVar, i2);
            if (zVarD != null) {
                return ((Boolean) function1.invoke(zVarD)).booleanValue();
            }
        }
        return false;
    }

    public static final boolean f(final int i2, final z zVar, final androidx.compose.ui.geometry.c cVar, final Function1 function1) {
        if (l(i2, zVar, cVar, function1)) {
            return true;
        }
        final z zVarI = ((m) androidx.compose.ui.node.k.k(zVar).getFocusOwner()).i();
        Boolean bool = (Boolean) k(zVar, i2, new Function1<androidx.compose.ui.layout.j, Boolean>() { // from class: androidx.compose.ui.focus.TwoDimensionalFocusSearchKt$generateAndSearchChildren$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.ui.layout.j jVar = (androidx.compose.ui.layout.j) obj;
                z zVar2 = zVar;
                if (zVarI != ((m) androidx.compose.ui.node.k.k(zVar2).getFocusOwner()).i()) {
                    return Boolean.TRUE;
                }
                boolean zL = h0.l(i2, zVar2, cVar, function1);
                Boolean boolValueOf = Boolean.valueOf(zL);
                if (zL || !jVar.a()) {
                    return boolValueOf;
                }
                return null;
            }
        });
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean g(int i2) {
        return i2 == 1 || i2 == 2;
    }

    public static final boolean h(androidx.compose.ui.geometry.c cVar, androidx.compose.ui.geometry.c cVar2, androidx.compose.ui.geometry.c cVar3, int i2) {
        if (!i(i2, cVar, cVar3)) {
            return false;
        }
        if (i(i2, cVar2, cVar3) && !a(cVar3, cVar, cVar2, i2)) {
            return !a(cVar3, cVar2, cVar, i2) && j(i2, cVar3, cVar) < j(i2, cVar3, cVar2);
        }
        return true;
    }

    public static final boolean i(int i2, androidx.compose.ui.geometry.c cVar, androidx.compose.ui.geometry.c cVar2) {
        if (i2 == 3) {
            float f2 = cVar2.f6994c;
            float f3 = cVar2.f6993a;
            float f4 = cVar.f6994c;
            return (f2 > f4 || f3 >= f4) && f3 > cVar.f6993a;
        }
        if (i2 == 4) {
            float f5 = cVar2.f6993a;
            float f6 = cVar2.f6994c;
            float f7 = cVar.f6993a;
            return (f5 < f7 || f6 <= f7) && f6 < cVar.f6994c;
        }
        if (i2 == 5) {
            float f8 = cVar2.f6995d;
            float f9 = cVar2.b;
            float f10 = cVar.f6995d;
            return (f8 > f10 || f9 >= f10) && f9 > cVar.b;
        }
        if (i2 != 6) {
            defpackage.e.f("This function should only be used for 2-D focus search");
            return false;
        }
        float f11 = cVar2.b;
        float f12 = cVar2.f6995d;
        float f13 = cVar.b;
        return (f11 < f13 || f12 <= f13) && f12 < cVar.f6995d;
    }

    public static final long j(int i2, androidx.compose.ui.geometry.c cVar, androidx.compose.ui.geometry.c cVar2) {
        float f2;
        float f3;
        float fA;
        float f4;
        float f5;
        if (i2 == 3) {
            f2 = cVar.f6993a;
            f3 = cVar2.f6994c;
        } else if (i2 == 4) {
            f2 = cVar2.f6993a;
            f3 = cVar.f6994c;
        } else if (i2 == 5) {
            f2 = cVar.b;
            f3 = cVar2.f6995d;
        } else {
            if (i2 != 6) {
                defpackage.e.f("This function should only be used for 2-D focus search");
                return 0L;
            }
            f2 = cVar2.b;
            f3 = cVar.f6995d;
        }
        float f6 = f2 - f3;
        if (f6 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f6 = 0.0f;
        }
        long j2 = (long) f6;
        if (i2 == 3 || i2 == 4) {
            float f7 = cVar.b;
            fA = androidx.camera.camera2.internal.l.a(cVar.f6995d, f7, 2.0f, f7);
            f4 = cVar2.b;
            f5 = cVar2.f6995d;
        } else {
            if (i2 != 5 && i2 != 6) {
                defpackage.e.f("This function should only be used for 2-D focus search");
                return 0L;
            }
            float f8 = cVar.f6993a;
            fA = androidx.camera.camera2.internal.l.a(cVar.f6994c, f8, 2.0f, f8);
            f4 = cVar2.f6993a;
            f5 = cVar2.f6994c;
        }
        long j3 = (long) (fA - (((f5 - f4) / 2.0f) + f4));
        return (j3 * j3) + (13 * j2 * j2);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00a5 A[PHI: r0
  0x00a5: PHI (r0v11 int) = (r0v5 int), (r0v6 int), (r0v7 int), (r0v8 int) binds: [B:54:0x00a3, B:57:0x00a8, B:60:0x00ac, B:63:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    public static final Object k(z zVar, int i2, Function1 function1) {
        int i3;
        int i4;
        Object objInvoke;
        androidx.compose.ui.p pVarC;
        androidx.compose.foundation.lazy.layout.w wVarE1;
        c1 c1Var;
        if (!zVar.f7911a.n) {
            androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.p pVar = zVar.f7911a.f7914e;
        androidx.compose.ui.node.f0 f0VarJ = androidx.compose.ui.node.k.j(zVar);
        loop0: while (true) {
            i3 = 0;
            i4 = 1;
            objInvoke = null;
            if (f0VarJ == null) {
                pVarC = null;
                break;
            }
            if ((((androidx.compose.ui.p) f0VarJ.G.f7783g).f7913d & 1024) != 0) {
                while (pVar != null) {
                    if ((pVar.f7912c & 1024) != 0) {
                        pVarC = pVar;
                        androidx.compose.runtime.collection.c cVar = null;
                        while (pVarC != null) {
                            if (pVarC instanceof z) {
                                break loop0;
                            }
                            if ((pVarC.f7912c & 1024) != 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                                int i5 = 0;
                                for (androidx.compose.ui.p pVar2 = ((androidx.compose.ui.node.j) pVarC).p; pVar2 != null; pVar2 = pVar2.f7915f) {
                                    if ((pVar2.f7912c & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            pVarC = pVar2;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                            }
                                            if (pVarC != null) {
                                                cVar.b(pVarC);
                                                pVarC = null;
                                            }
                                            cVar.b(pVar2);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            pVarC = androidx.compose.ui.node.k.c(cVar);
                        }
                    }
                    pVar = pVar.f7914e;
                }
            }
            f0VarJ = f0VarJ.v();
            pVar = (f0VarJ == null || (c1Var = f0VarJ.G) == null) ? null : (y1) c1Var.f7782f;
        }
        z zVar2 = (z) pVarC;
        if ((zVar2 == null || !Intrinsics.e(zVar2.e1(), zVar.e1())) && (wVarE1 = zVar.e1()) != null) {
            int i6 = 5;
            if (i2 == 5) {
                i4 = i6;
            } else {
                i6 = 6;
                if (i2 == 6) {
                    i4 = i6;
                } else {
                    i6 = 3;
                    if (i2 == 3) {
                        i4 = i6;
                    } else {
                        i6 = 4;
                        if (i2 == 4) {
                            i4 = i6;
                        } else if (i2 == 1) {
                            i4 = 2;
                        } else if (i2 != 2) {
                            defpackage.e.f("Unsupported direction for beyond bounds layout");
                        }
                    }
                }
            }
            if (wVarE1.o.b() <= 0 || !wVarE1.o.a() || !wVarE1.n) {
                return function1.invoke(androidx.compose.foundation.lazy.layout.w.r);
            }
            boolean zB1 = wVarE1.b1(i4);
            androidx.compose.foundation.lazy.layout.x xVar = wVarE1.o;
            int iE = zB1 ? xVar.e() : xVar.d();
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            f.b bVar = wVarE1.p;
            bVar.getClass();
            androidx.compose.foundation.lazy.layout.p pVar3 = new androidx.compose.foundation.lazy.layout.p(iE, iE);
            ((androidx.compose.runtime.collection.c) bVar.f27420a).b(pVar3);
            ref$ObjectRef.f87429a = pVar3;
            int iC = wVarE1.o.c() * 2;
            int iB = wVarE1.o.b();
            if (iC > iB) {
                iC = iB;
            }
            while (objInvoke == null && wVarE1.a1((androidx.compose.foundation.lazy.layout.p) ref$ObjectRef.f87429a, i4) && i3 < iC) {
                androidx.compose.foundation.lazy.layout.p pVar4 = (androidx.compose.foundation.lazy.layout.p) ref$ObjectRef.f87429a;
                int i7 = pVar4.f4039a;
                int i8 = pVar4.b;
                if (wVarE1.b1(i4)) {
                    i8++;
                } else {
                    i7--;
                }
                f.b bVar2 = wVarE1.p;
                bVar2.getClass();
                androidx.compose.foundation.lazy.layout.p pVar5 = new androidx.compose.foundation.lazy.layout.p(i7, i8);
                ((androidx.compose.runtime.collection.c) bVar2.f27420a).b(pVar5);
                ((androidx.compose.runtime.collection.c) wVarE1.p.f27420a).j((androidx.compose.foundation.lazy.layout.p) ref$ObjectRef.f87429a);
                ref$ObjectRef.f87429a = pVar5;
                i3++;
                androidx.compose.ui.node.k.j(wVarE1).k();
                objInvoke = function1.invoke(new androidx.compose.foundation.lazy.layout.v(wVarE1, ref$ObjectRef, i4));
            }
            ((androidx.compose.runtime.collection.c) wVarE1.p.f27420a).j((androidx.compose.foundation.lazy.layout.p) ref$ObjectRef.f87429a);
            androidx.compose.ui.node.k.j(wVarE1).k();
            return objInvoke;
        }
        return null;
    }

    public static final boolean l(int i2, z zVar, androidx.compose.ui.geometry.c cVar, Function1 function1) {
        z zVarD;
        androidx.compose.runtime.collection.c cVar2 = new androidx.compose.runtime.collection.c(new z[16]);
        if (!zVar.f7911a.n) {
            androidx.compose.ui.internal.a.c("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.c cVar3 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
        androidx.compose.ui.p pVar = zVar.f7911a;
        androidx.compose.ui.p pVar2 = pVar.f7915f;
        if (pVar2 == null) {
            androidx.compose.ui.node.k.a(cVar3, pVar);
        } else {
            cVar3.b(pVar2);
        }
        while (true) {
            int i3 = cVar3.f6311c;
            if (i3 == 0) {
                break;
            }
            androidx.compose.ui.p pVarC = (androidx.compose.ui.p) cVar3.k(i3 - 1);
            if ((pVarC.f7913d & 1024) == 0) {
                androidx.compose.ui.node.k.a(cVar3, pVarC);
            } else {
                while (pVarC != null) {
                    if ((pVarC.f7912c & 1024) != 0) {
                        androidx.compose.runtime.collection.c cVar4 = null;
                        while (pVarC != null) {
                            if (pVarC instanceof z) {
                                z zVar2 = (z) pVarC;
                                if (zVar2.n) {
                                    cVar2.b(zVar2);
                                }
                            } else if ((pVarC.f7912c & 1024) != 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                                int i4 = 0;
                                for (androidx.compose.ui.p pVar3 = ((androidx.compose.ui.node.j) pVarC).p; pVar3 != null; pVar3 = pVar3.f7915f) {
                                    if ((pVar3.f7912c & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            pVarC = pVar3;
                                        } else {
                                            if (cVar4 == null) {
                                                cVar4 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                            }
                                            if (pVarC != null) {
                                                cVar4.b(pVarC);
                                                pVarC = null;
                                            }
                                            cVar4.b(pVar3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            pVarC = androidx.compose.ui.node.k.c(cVar4);
                        }
                        break;
                    }
                    pVarC = pVarC.f7915f;
                }
            }
        }
        while (cVar2.f6311c != 0 && (zVarD = d(cVar2, cVar, i2)) != null) {
            if (zVarD.c1().f6971a) {
                return ((Boolean) ((FocusOwnerImpl$focusSearch$1) function1).invoke(zVarD)).booleanValue();
            }
            if (f(i2, zVarD, cVar, function1)) {
                return true;
            }
            cVar2.j(zVarD);
        }
        return false;
    }

    public static final Boolean m(int i2, z zVar, androidx.compose.ui.geometry.c cVar, Function1 function1) {
        FocusStateImpl focusStateImplF1 = zVar.f1();
        int[] iArr = g0.f6957a;
        int i3 = iArr[focusStateImplF1.ordinal()];
        if (i3 != 1) {
            if (i3 == 2 || i3 == 3) {
                return Boolean.valueOf(e(zVar, i2, function1));
            }
            if (i3 != 4) {
                androidx.work.impl.model.p.j();
                return null;
            }
            if (zVar.c1().f6971a) {
                return (Boolean) ((FocusOwnerImpl$focusSearch$1) function1).invoke(zVar);
            }
            return cVar == null ? Boolean.valueOf(e(zVar, i2, function1)) : Boolean.valueOf(l(i2, zVar, cVar, function1));
        }
        z zVarD = t.d(zVar);
        if (zVarD == null) {
            defpackage.e.f("ActiveParent must have a focusedChild");
            return null;
        }
        int i4 = iArr[zVarD.f1().ordinal()];
        if (i4 != 1) {
            if (i4 == 2 || i4 == 3) {
                if (cVar == null) {
                    cVar = t.b(zVarD);
                }
                return Boolean.valueOf(f(i2, zVar, cVar, function1));
            }
            if (i4 != 4) {
                androidx.work.impl.model.p.j();
                return null;
            }
            defpackage.e.f("ActiveParent must have a focusedChild");
            return null;
        }
        Boolean boolM = m(i2, zVarD, cVar, function1);
        if (!Intrinsics.e(boolM, Boolean.FALSE)) {
            return boolM;
        }
        if (cVar == null) {
            if (zVarD.f1() != FocusStateImpl.ActiveParent) {
                defpackage.e.f("Searching for active node in inactive hierarchy");
                return null;
            }
            z zVarA = t.a(zVarD);
            if (zVarA == null) {
                defpackage.e.f("ActiveParent must have a focusedChild");
                return null;
            }
            cVar = t.b(zVarA);
        }
        return Boolean.valueOf(f(i2, zVar, cVar, function1));
    }
}
