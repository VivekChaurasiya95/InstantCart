package com.google.common.base;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
class Suppliers$SupplierOfInstance<T> implements q, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f22904a;

    public Suppliers$SupplierOfInstance(Object obj) {
        this.f22904a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Suppliers$SupplierOfInstance) {
            return n.b(this.f22904a, ((Suppliers$SupplierOfInstance) obj).f22904a);
        }
        return false;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f22904a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f22904a});
    }

    public final String toString() {
        return androidx.activity.a.o(new StringBuilder("Suppliers.ofInstance("), this.f22904a, ")");
    }
}
