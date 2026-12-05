package com.google.android.play.integrity.internal;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class as extends ao implements Set {
    public transient ar b;

    public static as f() {
        return au.f22867f;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof as) && obj.hashCode() != 0) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return size() == set.size() && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }
}
