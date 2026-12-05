package io.reactivex.disposables;

import androidx.compose.runtime.composer.gapbuffer.changelist.m0;
import io.reactivex.exceptions.CompositeException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements b, io.reactivex.internal.disposables.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m0 f86432a;
    public volatile boolean b;

    public static void f(m0 m0Var) {
        if (m0Var == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : (Object[]) m0Var.f6353d) {
            if (obj instanceof b) {
                try {
                    ((b) obj).dispose();
                } catch (Throwable th) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw io.reactivex.internal.util.b.d((Throwable) arrayList.get(0));
        }
    }

    @Override // io.reactivex.internal.disposables.a
    public final boolean a(b bVar) {
        if (!c(bVar)) {
            return false;
        }
        bVar.dispose();
        return true;
    }

    @Override // io.reactivex.internal.disposables.a
    public final boolean b(b bVar) {
        io.reactivex.internal.functions.d.b(bVar, "disposable is null");
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        m0 m0Var = this.f86432a;
                        if (m0Var == null) {
                            m0Var = new m0(16);
                            this.f86432a = m0Var;
                        }
                        m0Var.a(bVar);
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        bVar.dispose();
        return false;
    }

    @Override // io.reactivex.internal.disposables.a
    public final boolean c(b bVar) {
        Object obj;
        io.reactivex.internal.functions.d.b(bVar, "disposables is null");
        if (this.b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return false;
                }
                m0 m0Var = this.f86432a;
                if (m0Var != null) {
                    Object[] objArr = (Object[]) m0Var.f6353d;
                    int i2 = m0Var.f6351a;
                    int iHashCode = bVar.hashCode() * (-1640531527);
                    int i3 = (iHashCode ^ (iHashCode >>> 16)) & i2;
                    Object obj2 = objArr[i3];
                    if (obj2 != null) {
                        if (obj2.equals(bVar)) {
                            m0Var.f(objArr, i3, i2);
                        } else {
                            do {
                                i3 = (i3 + 1) & i2;
                                obj = objArr[i3];
                                if (obj == null) {
                                }
                            } while (!obj.equals(bVar));
                            m0Var.f(objArr, i3, i2);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(b... bVarArr) {
        int i2 = 0;
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        m0 m0Var = this.f86432a;
                        if (m0Var == null) {
                            m0Var = new m0(bVarArr.length + 1);
                            this.f86432a = m0Var;
                        }
                        int length = bVarArr.length;
                        while (i2 < length) {
                            b bVar = bVarArr[i2];
                            io.reactivex.internal.functions.d.b(bVar, "A Disposable in the disposables array is null");
                            m0Var.a(bVar);
                            i2++;
                        }
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        int length2 = bVarArr.length;
        while (i2 < length2) {
            bVarArr[i2].dispose();
            i2++;
        }
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        if (this.b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return;
                }
                this.b = true;
                m0 m0Var = this.f86432a;
                this.f86432a = null;
                f(m0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        if (this.b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return;
                }
                m0 m0Var = this.f86432a;
                this.f86432a = null;
                f(m0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.b;
    }
}
