package androidx.datastore.core.okio;

import androidx.appcompat.app.w;
import androidx.datastore.core.b0;
import defpackage.e;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import okio.h0;
import okio.i0;
import okio.k;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends a implements b0 {
    /* JADX WARN: Code duplicated, block: B:77:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:81:0x00b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // androidx.datastore.core.b0
    public final Object d(Object obj, ContinuationImpl continuationImpl) throws Throwable {
        OkioWriteScope$writeData$1 okioWriteScope$writeData$1;
        k kVarOpenReadWrite;
        k kVar;
        i0 i0Var;
        k kVar2;
        Unit unit;
        Throwable th;
        Unit unit2;
        if (continuationImpl instanceof OkioWriteScope$writeData$1) {
            okioWriteScope$writeData$1 = (OkioWriteScope$writeData$1) continuationImpl;
            int i2 = okioWriteScope$writeData$1.f10344f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                okioWriteScope$writeData$1.f10344f = i2 - Integer.MIN_VALUE;
            } else {
                okioWriteScope$writeData$1 = new OkioWriteScope$writeData$1(this, continuationImpl);
            }
        } else {
            okioWriteScope$writeData$1 = new OkioWriteScope$writeData$1(this, continuationImpl);
        }
        Object obj2 = okioWriteScope$writeData$1.f10342d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = okioWriteScope$writeData$1.f10344f;
        Throwable th2 = null;
        if (i3 == 0) {
            l.b(obj2);
            if (((AtomicBoolean) this.f10347d.b).get()) {
                e.f("This scope has already been closed.");
                return null;
            }
            kVarOpenReadWrite = this.f10345a.openReadWrite(this.b);
            try {
                i0 i0Var2 = new i0(k.a(kVarOpenReadWrite));
                try {
                    w wVar = this.f10346c;
                    okioWriteScope$writeData$1.f10340a = kVarOpenReadWrite;
                    okioWriteScope$writeData$1.b = kVarOpenReadWrite;
                    okioWriteScope$writeData$1.f10341c = i0Var2;
                    okioWriteScope$writeData$1.f10344f = 1;
                    try {
                        Object objB = ((in.swiggy.android.dataencryption.userdetails.e) wVar.f330a).b(obj, new h0(i0Var2), okioWriteScope$writeData$1);
                        if (objB != coroutineSingletons) {
                            objB = Unit.f87273a;
                        }
                        if (objB == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        kVar2 = kVarOpenReadWrite;
                        kVar = kVar2;
                        i0Var = i0Var2;
                    } catch (Throwable th3) {
                        th = th3;
                        kVar = kVarOpenReadWrite;
                        i0Var = i0Var2;
                        if (i0Var != null) {
                            i0Var.close();
                        }
                        th = th;
                        unit2 = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                if (kVarOpenReadWrite != null) {
                    kVarOpenReadWrite.close();
                }
                th2 = th;
                unit = null;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i0Var = okioWriteScope$writeData$1.f10341c;
            kVar2 = okioWriteScope$writeData$1.b;
            kVar = okioWriteScope$writeData$1.f10340a;
            try {
                l.b(obj2);
            } catch (Throwable th6) {
                th = th6;
                if (i0Var != null) {
                    try {
                        i0Var.close();
                    } catch (Throwable th7) {
                        try {
                            kotlin.e.a(th, th7);
                        } catch (Throwable th8) {
                            th = th8;
                            kVarOpenReadWrite = kVar;
                            if (kVarOpenReadWrite != null) {
                                try {
                                    kVarOpenReadWrite.close();
                                } catch (Throwable th9) {
                                    kotlin.e.a(th, th9);
                                }
                            }
                            th2 = th;
                            unit = null;
                        }
                    }
                }
                th = th;
                unit2 = null;
            }
        }
        kVar2.flush();
        unit2 = Unit.f87273a;
        if (i0Var != null) {
            try {
                i0Var.close();
            } catch (Throwable th10) {
                th = th10;
            }
        }
        th = null;
        k kVar3 = kVar;
        if (th != null) {
            throw th;
        }
        unit2.getClass();
        unit = Unit.f87273a;
        if (kVar3 != null) {
            try {
                kVar3.close();
            } catch (Throwable th11) {
                th2 = th11;
            }
        }
        if (th2 != null) {
            throw th2;
        }
        unit.getClass();
        return Unit.f87273a;
    }
}
