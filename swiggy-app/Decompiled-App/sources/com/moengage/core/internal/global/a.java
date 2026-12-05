package com.moengage.core.internal.global;

import android.content.Context;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p;
import com.moengage.core.internal.utils.d;
import com.moengage.core.model.f;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static p f24112a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static f f24114d;
    public static final LinkedHashMap b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f24113c = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.moengage.firebase.a f24115e = new com.moengage.firebase.a(28);

    public static p a(Context context) {
        p pVarC;
        context.getClass();
        p pVar = f24112a;
        if (pVar != null) {
            return pVar;
        }
        synchronized (a.class) {
            pVarC = d.c(context);
            f24112a = pVarC;
        }
        return pVarC;
    }

    public static f b(Context context) {
        context.getClass();
        f fVar = f24114d;
        if (fVar != null) {
            return fVar;
        }
        f fVarJ = d.j(context);
        f24114d = fVarJ;
        return fVarJ;
    }
}
