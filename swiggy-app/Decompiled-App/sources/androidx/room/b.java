package androidx.room;

import android.content.Context;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final androidx.room.coroutines.g b(WorkDatabase_Impl workDatabase_Impl, boolean z, String[] strArr, Callable callable) {
        androidx.compose.foundation.w wVar = new androidx.compose.foundation.w(callable, 13);
        i iVarJ = workDatabase_Impl.j();
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        g0 g0Var = iVarJ.b;
        Pair pairG = g0Var.g(strArr2);
        String[] strArr3 = (String[]) pairG.f87263a;
        int[] iArr = (int[]) pairG.b;
        strArr3.getClass();
        iArr.getClass();
        return new androidx.room.coroutines.g(kotlinx.coroutines.flow.i.e(new kotlinx.coroutines.flow.f0(new TriggerBasedInvalidationTracker$createFlow$1(g0Var, iArr, strArr3, null)), -1, BufferOverflow.SUSPEND), workDatabase_Impl, z, wVar);
    }

    public static final t d(Context context, Class cls, String str) {
        context.getClass();
        if (StringsKt.T(str)) {
            com.google.gson.internal.c.t("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
            return null;
        }
        if (!str.equals(":memory:")) {
            return new t(context, cls, str);
        }
        com.google.gson.internal.c.t("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        return null;
    }

    public abstract void a(androidx.sqlite.c cVar, Object obj);

    public abstract String c();

    public void e(androidx.sqlite.a aVar, Object obj) {
        aVar.getClass();
        androidx.sqlite.c cVarU1 = aVar.u1(c());
        try {
            a(cVarU1, obj);
            cVarU1.s1();
            com.google.android.gms.dynamite.f.S(cVarU1, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                com.google.android.gms.dynamite.f.S(cVarU1, th);
                throw th2;
            }
        }
    }

    public void f(androidx.sqlite.a aVar, ArrayList arrayList) {
        aVar.getClass();
        androidx.sqlite.c cVarU1 = aVar.u1(c());
        try {
            for (Object obj : arrayList) {
                if (obj != null) {
                    a(cVarU1, obj);
                    cVarU1.s1();
                    cVarU1.reset();
                }
            }
            com.google.android.gms.dynamite.f.S(cVarU1, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                com.google.android.gms.dynamite.f.S(cVarU1, th);
                throw th2;
            }
        }
    }

    public void g(androidx.sqlite.a aVar, Object[] objArr) {
        aVar.getClass();
        if (objArr == null) {
            return;
        }
        androidx.sqlite.c cVarU1 = aVar.u1(c());
        int i2 = 0;
        while (i2 < objArr.length) {
            try {
                int i3 = i2 + 1;
                try {
                    Object obj = objArr[i2];
                    if (obj != null) {
                        a(cVarU1, obj);
                        cVarU1.s1();
                        cVarU1.reset();
                    }
                    i2 = i3;
                } catch (ArrayIndexOutOfBoundsException e2) {
                    throw new NoSuchElementException(e2.getMessage());
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.google.android.gms.dynamite.f.S(cVarU1, th);
                    throw th2;
                }
            }
        }
        com.google.android.gms.dynamite.f.S(cVarU1, null);
    }

    public long h(androidx.sqlite.a aVar, Object obj) {
        aVar.getClass();
        androidx.sqlite.c cVarU1 = aVar.u1(c());
        try {
            a(cVarU1, obj);
            cVarU1.s1();
            com.google.android.gms.dynamite.f.S(cVarU1, null);
            if (androidx.room.util.a.c(aVar) == 0) {
                return -1L;
            }
            androidx.sqlite.c cVarU2 = aVar.u1("SELECT last_insert_rowid()");
            try {
                cVarU2.s1();
                long j2 = cVarU2.getLong(0);
                com.google.android.gms.dynamite.f.S(cVarU2, null);
                return j2;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.google.android.gms.dynamite.f.S(cVarU2, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                com.google.android.gms.dynamite.f.S(cVarU1, th3);
                throw th4;
            }
        }
    }
}
