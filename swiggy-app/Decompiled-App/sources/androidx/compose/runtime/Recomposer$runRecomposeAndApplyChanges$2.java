package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2", f = "Recomposer.kt", l = {615, 626}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/d0;", "Landroidx/compose/runtime/x0;", "parentFrameClock", "", "<anonymous>", "(Lkotlinx/coroutines/d0;Landroidx/compose/runtime/x0;)V"}, k = 3, mv = {2, 1, 0})
final class Recomposer$runRecomposeAndApplyChanges$2 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f6237a;
    public List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f6238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.collection.q0 f6239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.collection.q0 f6240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.collection.q0 f6241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Set f6242g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.collection.q0 f6243h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6244i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ x0 f6245j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ d2 f6246k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Recomposer$runRecomposeAndApplyChanges$2(d2 d2Var, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f6246k = d2Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0078 A[Catch: all -> 0x002c, LOOP:1: B:12:0x0042->B:22:0x0078, LOOP_END, TryCatch #0 {all -> 0x002c, blocks: (B:4:0x000d, B:6:0x001d, B:9:0x002f, B:12:0x0042, B:14:0x0053, B:16:0x005d, B:18:0x0063, B:19:0x0070, B:24:0x0083, B:27:0x0090, B:29:0x009b, B:31:0x00a5, B:33:0x00ab, B:34:0x00b5, B:37:0x00bd, B:38:0x00c0, B:41:0x00d0, B:43:0x00db, B:45:0x00e5, B:47:0x00eb, B:48:0x00f8, B:51:0x0100, B:52:0x0103, B:22:0x0078), top: B:57:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00bd A[Catch: all -> 0x002c, LOOP:3: B:27:0x0090->B:37:0x00bd, LOOP_END, TryCatch #0 {all -> 0x002c, blocks: (B:4:0x000d, B:6:0x001d, B:9:0x002f, B:12:0x0042, B:14:0x0053, B:16:0x005d, B:18:0x0063, B:19:0x0070, B:24:0x0083, B:27:0x0090, B:29:0x009b, B:31:0x00a5, B:33:0x00ab, B:34:0x00b5, B:37:0x00bd, B:38:0x00c0, B:41:0x00d0, B:43:0x00db, B:45:0x00e5, B:47:0x00eb, B:48:0x00f8, B:51:0x0100, B:52:0x0103, B:22:0x0078), top: B:57:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0100 A[Catch: all -> 0x002c, LOOP:5: B:41:0x00d0->B:51:0x0100, LOOP_END, TryCatch #0 {all -> 0x002c, blocks: (B:4:0x000d, B:6:0x001d, B:9:0x002f, B:12:0x0042, B:14:0x0053, B:16:0x005d, B:18:0x0063, B:19:0x0070, B:24:0x0083, B:27:0x0090, B:29:0x009b, B:31:0x00a5, B:33:0x00ab, B:34:0x00b5, B:37:0x00bd, B:38:0x00c0, B:41:0x00d0, B:43:0x00db, B:45:0x00e5, B:47:0x00eb, B:48:0x00f8, B:51:0x0100, B:52:0x0103, B:22:0x0078), top: B:57:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0083 A[EDGE_INSN: B:61:0x0083->B:24:0x0083 BREAK  A[LOOP:1: B:12:0x0042->B:22:0x0078], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c0 A[EDGE_INSN: B:66:0x00c0->B:38:0x00c0 BREAK  A[LOOP:3: B:27:0x0090->B:37:0x00bd], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0103 A[EDGE_INSN: B:71:0x0103->B:52:0x0103 BREAK  A[LOOP:5: B:41:0x00d0->B:51:0x0100], SYNTHETIC] */
    public static final void g(d2 d2Var, List list, List list2, List list3, androidx.collection.q0 q0Var, androidx.collection.q0 q0Var2, androidx.collection.q0 q0Var3, androidx.collection.q0 q0Var4) {
        char c2;
        long j2;
        long j3;
        synchronized (d2Var.f6430c) {
            try {
                list.clear();
                list2.clear();
                int size = list3.size();
                for (int i2 = 0; i2 < size; i2++) {
                    s sVar = (s) list3.get(i2);
                    sVar.e();
                    d2Var.Q(sVar);
                }
                list3.clear();
                Object[] objArr = q0Var.b;
                long[] jArr = q0Var.f2188a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    j2 = 255;
                    while (true) {
                        long j4 = jArr[i3];
                        c2 = 7;
                        j3 = -9187201950435737472L;
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((j4 & 255) < 128) {
                                    s sVar2 = (s) objArr[(i3 << 3) + i5];
                                    sVar2.e();
                                    d2Var.Q(sVar2);
                                }
                                j4 >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            } else if (i3 != length) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                } else {
                    c2 = 7;
                    j2 = 255;
                    j3 = -9187201950435737472L;
                }
                q0Var.b();
                Object[] objArr2 = q0Var2.b;
                long[] jArr2 = q0Var2.f2188a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i6 = 0;
                    while (true) {
                        long j5 = jArr2[i6];
                        if ((((~j5) << c2) & j5 & j3) == j3) {
                            if (i6 != length2) {
                                break;
                                break;
                            }
                            i6++;
                        } else {
                            int i7 = 8 - ((~(i6 - length2)) >>> 31);
                            for (int i8 = 0; i8 < i7; i8++) {
                                if ((j5 & j2) < 128) {
                                    ((s) objArr2[(i6 << 3) + i8]).k();
                                }
                                j5 >>= 8;
                            }
                            if (i7 != 8) {
                                break;
                            } else if (i6 != length2) {
                                break;
                            } else {
                                i6++;
                            }
                        }
                    }
                }
                q0Var2.b();
                q0Var3.b();
                Object[] objArr3 = q0Var4.b;
                long[] jArr3 = q0Var4.f2188a;
                int length3 = jArr3.length - 2;
                if (length3 >= 0) {
                    int i9 = 0;
                    while (true) {
                        long j6 = jArr3[i9];
                        if ((((~j6) << c2) & j6 & j3) == j3) {
                            if (i9 != length3) {
                                break;
                                break;
                            }
                            i9++;
                        } else {
                            int i10 = 8 - ((~(i9 - length3)) >>> 31);
                            for (int i11 = 0; i11 < i10; i11++) {
                                if ((j6 & j2) < 128) {
                                    s sVar3 = (s) objArr3[(i9 << 3) + i11];
                                    sVar3.e();
                                    d2Var.Q(sVar3);
                                }
                                j6 >>= 8;
                            }
                            if (i10 != 8) {
                                break;
                            } else if (i9 != length3) {
                                break;
                            } else {
                                i9++;
                            }
                        }
                    }
                }
                q0Var4.b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void i(List list, d2 d2Var) {
        list.clear();
        synchronized (d2Var.f6430c) {
            try {
                ArrayList arrayList = d2Var.f6438k;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    list.add((b1) arrayList.get(i2));
                }
                d2Var.f6438k.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Recomposer$runRecomposeAndApplyChanges$2 recomposer$runRecomposeAndApplyChanges$2 = new Recomposer$runRecomposeAndApplyChanges$2(this.f6246k, (kotlin.coroutines.d) obj3);
        recomposer$runRecomposeAndApplyChanges$2.f6245j = (x0) obj2;
        return recomposer$runRecomposeAndApplyChanges$2.invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x00a4 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:17:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:21:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:22:0x00e4 A[Catch: all -> 0x00fd, TRY_LEAVE, TryCatch #3 {, blocks: (B:19:0x00dc, B:22:0x00e4), top: B:87:0x00dc }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:30:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:34:0x0100  */
    /* JADX WARN: Code duplicated, block: B:37:0x0105  */
    /* JADX WARN: Code duplicated, block: B:40:0x0116  */
    /* JADX WARN: Code duplicated, block: B:43:0x0144  */
    /* JADX WARN: Code duplicated, block: B:80:0x0244  */
    /* JADX WARN: Code duplicated, block: B:87:0x00dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0144 -> B:44:0x014c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0244 -> B:12:0x009f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 591
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
