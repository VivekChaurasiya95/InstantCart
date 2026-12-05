package io.ktor.util.pipeline;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f86289a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f86290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.camera.camera2.internal.compat.workaround.b f86291d;

    @NotNull
    private volatile /* synthetic */ Object interceptors$delegate;

    public c(androidx.camera.camera2.internal.compat.workaround.b... bVarArr) {
        new io.ktor.util.e();
        this.f86289a = a0.l(Arrays.copyOf(bVarArr, bVarArr.length));
        this.interceptors$delegate = null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    /* JADX WARN: Code duplicated, block: B:32:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x007f A[LOOP:2: B:33:0x007d->B:34:0x007f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x008b A[LOOP:1: B:26:0x005b->B:36:0x008b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x008e A[EDGE_INSN: B:48:0x008e->B:37:0x008e BREAK  A[LOOP:1: B:26:0x005b->B:36:0x008b], SYNTHETIC] */
    public final Object a(Object obj, Object obj2, ContinuationImpl continuationImpl) {
        ArrayList arrayList;
        int i2;
        int i3;
        Object obj3;
        b bVar;
        List list;
        int size;
        int i4;
        int i5;
        CoroutineContext context = continuationImpl.getContext();
        if (((List) this.interceptors$delegate) == null) {
            int i6 = this.b;
            if (i6 == 0) {
                this.interceptors$delegate = EmptyList.f87280a;
                this.f86290c = false;
                this.f86291d = null;
            } else {
                ArrayList arrayList2 = this.f86289a;
                if (i6 != 1 || (i5 = a0.i(arrayList2)) < 0) {
                    arrayList = new ArrayList();
                    i2 = a0.i(arrayList2);
                    if (i2 >= 0) {
                        i3 = 0;
                        while (true) {
                            obj3 = arrayList2.get(i3);
                            if (obj3 instanceof b) {
                                bVar = (b) obj3;
                            } else {
                                bVar = null;
                            }
                            if (bVar != null) {
                                list = bVar.f86287c;
                                arrayList.ensureCapacity(list.size() + arrayList.size());
                                size = list.size();
                                for (i4 = 0; i4 < size; i4++) {
                                    arrayList.add(list.get(i4));
                                }
                            }
                            if (i3 != i2) {
                                break;
                            }
                            i3++;
                        }
                    }
                    this.interceptors$delegate = arrayList;
                    this.f86290c = false;
                    this.f86291d = null;
                } else {
                    int i7 = 0;
                    while (true) {
                        Object obj4 = arrayList2.get(i7);
                        b bVar2 = obj4 instanceof b ? (b) obj4 : null;
                        if (bVar2 != null && !bVar2.f86287c.isEmpty()) {
                            List list2 = bVar2.f86287c;
                            bVar2.f86288d = true;
                            this.interceptors$delegate = list2;
                            this.f86290c = false;
                            this.f86291d = bVar2.f86286a;
                        } else if (i7 != i5) {
                            i7++;
                        } else {
                            arrayList = new ArrayList();
                            i2 = a0.i(arrayList2);
                            if (i2 >= 0) {
                                i3 = 0;
                                while (true) {
                                    obj3 = arrayList2.get(i3);
                                    if (obj3 instanceof b) {
                                        bVar = (b) obj3;
                                    } else {
                                        bVar = null;
                                    }
                                    if (bVar != null) {
                                        list = bVar.f86287c;
                                        arrayList.ensureCapacity(list.size() + arrayList.size());
                                        size = list.size();
                                        while (i4 < size) {
                                            arrayList.add(list.get(i4));
                                        }
                                    }
                                    if (i3 != i2) {
                                        break;
                                        break;
                                    }
                                    i3++;
                                }
                            }
                            this.interceptors$delegate = arrayList;
                            this.f86290c = false;
                            this.f86291d = null;
                        }
                    }
                }
            }
        }
        this.f86290c = true;
        List list3 = (List) this.interceptors$delegate;
        list3.getClass();
        boolean zD = d();
        obj.getClass();
        obj2.getClass();
        context.getClass();
        return ((e.f86293a || zD) ? new a(obj, list3, obj2, context) : new k(obj2, obj, list3)).a(obj2, continuationImpl);
    }

    public final b b(androidx.camera.camera2.internal.compat.workaround.b bVar) {
        ArrayList arrayList = this.f86289a;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == bVar) {
                b bVar2 = new b(bVar, h.f86295c);
                arrayList.set(i2, bVar2);
                return bVar2;
            }
            if (obj instanceof b) {
                b bVar3 = (b) obj;
                if (bVar3.f86286a == bVar) {
                    return bVar3;
                }
            }
        }
        return null;
    }

    public final int c(androidx.camera.camera2.internal.compat.workaround.b bVar) {
        ArrayList arrayList = this.f86289a;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == bVar || ((obj instanceof b) && ((b) obj).f86286a == bVar)) {
                return i2;
            }
        }
        return -1;
    }

    public abstract boolean d();

    public final boolean e(androidx.camera.camera2.internal.compat.workaround.b bVar) {
        ArrayList arrayList = this.f86289a;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == bVar) {
                return true;
            }
            if ((obj instanceof b) && ((b) obj).f86286a == bVar) {
                return true;
            }
        }
        return false;
    }

    public final void f(androidx.camera.camera2.internal.compat.workaround.b bVar, kotlin.jvm.functions.c cVar) {
        bVar.getClass();
        b bVarB = b(bVar);
        if (bVarB == null) {
            throw new InvalidPhaseException("Phase " + bVar + " was not registered for this pipeline");
        }
        List list = (List) this.interceptors$delegate;
        if (!this.f86289a.isEmpty() && list != null && !this.f86290c && u.J(list)) {
            if (Intrinsics.e(this.f86291d, bVar)) {
                list.add(cVar);
            } else if (bVar == CollectionsKt.c0(this.f86289a) || c(bVar) == a0.i(this.f86289a)) {
                b bVarB2 = b(bVar);
                bVarB2.getClass();
                if (bVarB2.f86288d) {
                    bVarB2.f86287c = CollectionsKt.G0(bVarB2.f86287c);
                    bVarB2.f86288d = false;
                }
                bVarB2.f86287c.add(cVar);
                list.add(cVar);
            }
            this.b++;
            return;
        }
        if (bVarB.f86288d) {
            bVarB.f86287c = CollectionsKt.G0(bVarB.f86287c);
            bVarB.f86288d = false;
        }
        bVarB.f86287c.add(cVar);
        this.b++;
        this.interceptors$delegate = null;
        this.f86290c = false;
        this.f86291d = null;
    }
}
