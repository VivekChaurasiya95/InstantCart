package com.moengage.firebase.internal.repository;

import android.content.Context;
import androidx.compose.foundation.text.input.internal.n;
import androidx.compose.ui.node.c1;
import com.moengage.core.internal.h;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.repository.c;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f24624a;

    public a(n nVar) {
        this.f24624a = nVar;
    }

    public final void a(String str) {
        str.getClass();
        n nVar = this.f24624a;
        Context context = (Context) nVar.b;
        t tVar = (t) nVar.f4810c;
        tVar.getClass();
        c cVarF = h.f(context, tVar);
        str.getClass();
        c1 c1Var = cVarF.b;
        synchronized (c1Var.f7784h) {
            ((com.moengage.core.internal.model.database.a) c1Var.f7781e).f24296a.putString("registration_id", str);
        }
    }
}
