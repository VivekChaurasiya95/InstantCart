package androidx.datastore.core.handlers;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.c;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f10301a;

    public a(Function1 function1) {
        function1.getClass();
        this.f10301a = function1;
    }

    @Override // androidx.datastore.core.c
    public final Object p(CorruptionException corruptionException) {
        return this.f10301a.invoke(corruptionException);
    }
}
