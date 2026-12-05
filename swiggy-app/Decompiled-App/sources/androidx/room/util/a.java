package androidx.room.util;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.MatrixCursor;
import androidx.concurrent.futures.q;
import androidx.room.a0;
import androidx.room.coroutines.o;
import androidx.room.l;
import androidx.room.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    /* JADX WARN: Code duplicated, block: B:17:0x0022  */
    /* JADX WARN: Code duplicated, block: B:19:0x002e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    /* JADX WARN: Code duplicated, block: B:21:0x003a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0065  */
    /* JADX WARN: Code duplicated, block: B:45:0x0090 A[EDGE_INSN: B:45:0x0090->B:41:0x0090 BREAK  A[LOOP:0: B:11:0x0014->B:49:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0071 A[SYNTHETIC] */
    public static final List a(l lVar, int i2, int i3) {
        LinkedHashMap linkedHashMap;
        TreeMap treeMap;
        Pair pair;
        Iterator it;
        boolean z;
        int iIntValue;
        TreeMap treeMap2;
        lVar.getClass();
        if (i2 == i3) {
            return EmptyList.f87280a;
        }
        boolean z2 = i3 > i2;
        ArrayList arrayList = new ArrayList();
        do {
            if (!z2) {
                if (i2 <= i3) {
                    return arrayList;
                }
                linkedHashMap = (LinkedHashMap) lVar.f11826a;
                if (z2) {
                    treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i2));
                    if (treeMap2 == null) {
                        pair = null;
                    } else {
                        pair = new Pair(treeMap2, treeMap2.descendingKeySet());
                    }
                } else {
                    treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i2));
                    if (treeMap == null) {
                        pair = null;
                    } else {
                        pair = new Pair(treeMap, treeMap.keySet());
                    }
                }
                if (pair == null) {
                    Map map = (Map) pair.f87263a;
                    it = ((Iterable) pair.b).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z = false;
                            break;
                            break;
                        }
                        iIntValue = ((Number) it.next()).intValue();
                        if (!z2) {
                            if (i2 + 1 <= iIntValue) {
                                continue;
                            }
                        } else if (i3 <= iIntValue) {
                            continue;
                        }
                    }
                } else {
                    break;
                    break;
                }
            } else {
                if (i2 >= i3) {
                    return arrayList;
                }
                linkedHashMap = (LinkedHashMap) lVar.f11826a;
                if (z2) {
                    treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i2));
                    if (treeMap2 == null) {
                        pair = null;
                    } else {
                        pair = new Pair(treeMap2, treeMap2.descendingKeySet());
                    }
                } else {
                    treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i2));
                    if (treeMap == null) {
                        pair = null;
                    } else {
                        pair = new Pair(treeMap, treeMap.keySet());
                    }
                }
                if (pair == null) {
                    Map map2 = (Map) pair.f87263a;
                    it = ((Iterable) pair.b).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z = false;
                            break;
                        }
                        iIntValue = ((Number) it.next()).intValue();
                        if (!z2) {
                            if (i3 <= iIntValue && iIntValue < i2) {
                                Object obj = map2.get(Integer.valueOf(iIntValue));
                                obj.getClass();
                                arrayList.add(obj);
                                z = true;
                                i2 = iIntValue;
                                break;
                                break;
                            }
                        } else if (i2 + 1 <= iIntValue && iIntValue <= i3) {
                            Object obj2 = map2.get(Integer.valueOf(iIntValue));
                            obj2.getClass();
                            arrayList.add(obj2);
                            z = true;
                            i2 = iIntValue;
                            break;
                        }
                    }
                } else {
                    break;
                }
            }
        } while (z);
        return null;
    }

    public static final CoroutineContext b(u uVar, boolean z, ContinuationImpl continuationImpl) {
        if (!uVar.p()) {
            return ((q) uVar.i()).b;
        }
        if (continuationImpl.getContext().get(a0.f11676a) != null) {
            defpackage.e.c();
            return null;
        }
        if (z) {
            CoroutineContext coroutineContext = uVar.b;
            if (coroutineContext != null) {
                return coroutineContext;
            }
            Intrinsics.l("transactionContext");
            throw null;
        }
        q qVar = uVar.f11857a;
        if (qVar != null) {
            return qVar.b;
        }
        Intrinsics.l("coroutineScope");
        throw null;
    }

    public static final int c(androidx.sqlite.a aVar) {
        aVar.getClass();
        androidx.sqlite.c cVarU1 = aVar.u1("SELECT changes()");
        try {
            cVarU1.s1();
            int i2 = (int) cVarU1.getLong(0);
            com.google.android.gms.dynamite.f.S(cVarU1, null);
            return i2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                com.google.android.gms.dynamite.f.S(cVarU1, th);
                throw th2;
            }
        }
    }

    public static final boolean d(androidx.room.c cVar, int i2, int i3) {
        cVar.getClass();
        if (i2 > i3 && cVar.f11690l) {
            return false;
        }
        Set set = cVar.f11691m;
        return cVar.f11689k && (set == null || !set.contains(Integer.valueOf(i2)));
    }

    public static final Object e(u uVar, boolean z, boolean z2, Function1 function1) {
        uVar.getClass();
        uVar.a();
        uVar.b();
        return o.a(new DBUtil__DBUtil_androidKt$performBlocking$1(uVar, null, function1, z2, z));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object f(u uVar, kotlin.coroutines.d dVar, Function1 function1, boolean z, boolean z2) throws Throwable {
        DBUtil__DBUtil_androidKt$performSuspending$1 dBUtil__DBUtil_androidKt$performSuspending$1;
        u uVar2;
        Function1 function2;
        boolean z3;
        boolean z4;
        if (dVar instanceof DBUtil__DBUtil_androidKt$performSuspending$1) {
            dBUtil__DBUtil_androidKt$performSuspending$1 = (DBUtil__DBUtil_androidKt$performSuspending$1) dVar;
            int i2 = dBUtil__DBUtil_androidKt$performSuspending$1.f11886f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dBUtil__DBUtil_androidKt$performSuspending$1.f11886f = i2 - Integer.MIN_VALUE;
            } else {
                dBUtil__DBUtil_androidKt$performSuspending$1 = new DBUtil__DBUtil_androidKt$performSuspending$1(dVar);
            }
        } else {
            dBUtil__DBUtil_androidKt$performSuspending$1 = new DBUtil__DBUtil_androidKt$performSuspending$1(dVar);
        }
        DBUtil__DBUtil_androidKt$performSuspending$1 dBUtil__DBUtil_androidKt$performSuspending$2 = dBUtil__DBUtil_androidKt$performSuspending$1;
        Object obj = dBUtil__DBUtil_androidKt$performSuspending$2.f11885e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dBUtil__DBUtil_androidKt$performSuspending$2.f11886f;
        if (i3 == 0) {
            kotlin.l.b(obj);
            if (uVar.p() && uVar.t() && uVar.q()) {
                DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1 dBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1 = new DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1(uVar, null, function1, z2, z);
                dBUtil__DBUtil_androidKt$performSuspending$2.f11886f = 1;
                Object objW = uVar.w(z, dBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1, dBUtil__DBUtil_androidKt$performSuspending$2);
                if (objW != coroutineSingletons) {
                    return objW;
                }
            } else {
                dBUtil__DBUtil_androidKt$performSuspending$2.f11882a = uVar;
                dBUtil__DBUtil_androidKt$performSuspending$2.b = function1;
                dBUtil__DBUtil_androidKt$performSuspending$2.f11883c = z;
                dBUtil__DBUtil_androidKt$performSuspending$2.f11884d = z2;
                dBUtil__DBUtil_androidKt$performSuspending$2.f11886f = 2;
                CoroutineContext coroutineContextB = b(uVar, z2, dBUtil__DBUtil_androidKt$performSuspending$2);
                if (coroutineContextB != coroutineSingletons) {
                    uVar2 = uVar;
                    function2 = function1;
                    z3 = z2;
                    obj = coroutineContextB;
                    z4 = z;
                }
            }
        }
        if (i3 == 1) {
            kotlin.l.b(obj);
            return obj;
        }
        if (i3 != 2) {
            if (i3 == 3) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        boolean z5 = dBUtil__DBUtil_androidKt$performSuspending$2.f11884d;
        boolean z6 = dBUtil__DBUtil_androidKt$performSuspending$2.f11883c;
        Function1 function3 = dBUtil__DBUtil_androidKt$performSuspending$2.b;
        u uVar3 = dBUtil__DBUtil_androidKt$performSuspending$2.f11882a;
        kotlin.l.b(obj);
        z3 = z5;
        z4 = z6;
        function2 = function3;
        uVar2 = uVar3;
        DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1 dBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1 = new DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1(uVar2, null, function2, z4, z3);
        dBUtil__DBUtil_androidKt$performSuspending$2.f11882a = null;
        dBUtil__DBUtil_androidKt$performSuspending$2.b = null;
        dBUtil__DBUtil_androidKt$performSuspending$2.f11886f = 3;
        Object objD = n.D((CoroutineContext) obj, dBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1, dBUtil__DBUtil_androidKt$performSuspending$2);
        return objD == coroutineSingletons ? coroutineSingletons : objD;
    }

    public static final Cursor g(u uVar, androidx.sqlite.db.f fVar, boolean z) {
        uVar.getClass();
        uVar.a();
        uVar.b();
        Cursor cursorU = uVar.k().I0().u(fVar);
        if (z && (cursorU instanceof AbstractWindowedCursor)) {
            AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursorU;
            int count = abstractWindowedCursor.getCount();
            if ((abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count) {
                try {
                    MatrixCursor matrixCursor = new MatrixCursor(cursorU.getColumnNames(), cursorU.getCount());
                    while (cursorU.moveToNext()) {
                        Object[] objArr = new Object[cursorU.getColumnCount()];
                        int columnCount = cursorU.getColumnCount();
                        for (int i2 = 0; i2 < columnCount; i2++) {
                            int type = cursorU.getType(i2);
                            if (type == 0) {
                                objArr[i2] = null;
                            } else if (type == 1) {
                                objArr[i2] = Long.valueOf(cursorU.getLong(i2));
                            } else if (type == 2) {
                                objArr[i2] = Double.valueOf(cursorU.getDouble(i2));
                            } else if (type == 3) {
                                objArr[i2] = cursorU.getString(i2);
                            } else {
                                if (type != 4) {
                                    throw new IllegalStateException();
                                }
                                objArr[i2] = cursorU.getBlob(i2);
                            }
                        }
                        matrixCursor.addRow(objArr);
                    }
                    cursorU.close();
                    return matrixCursor;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        com.facebook.appevents.c.j(cursorU, th);
                        throw th2;
                    }
                }
            }
        }
        return cursorU;
    }
}
