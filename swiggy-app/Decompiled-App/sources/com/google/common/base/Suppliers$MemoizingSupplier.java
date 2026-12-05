package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
class Suppliers$MemoizingSupplier<T> implements q, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f22902a;
    public volatile transient boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient Object f22903c;

    public Suppliers$MemoizingSupplier(q qVar) {
        this.f22902a = qVar;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        Object obj = this.f22902a.get();
                        this.f22903c = obj;
                        this.b = true;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f22903c;
    }

    public final String toString() {
        return androidx.activity.a.o(new StringBuilder("Suppliers.memoize("), this.b ? androidx.activity.a.o(new StringBuilder("<supplier that returned "), this.f22903c, ">") : this.f22902a, ")");
    }
}
