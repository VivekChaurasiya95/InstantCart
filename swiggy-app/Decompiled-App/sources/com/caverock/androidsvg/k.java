package com.caverock.androidsvg;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f15789a = null;
    public int b = 0;

    public final void a() {
        this.b += 1000;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.f15789a.iterator();
        while (it.hasNext()) {
            sb.append((l) it.next());
            sb.append(SafeJsonPrimitive.NULL_CHAR);
        }
        sb.append('[');
        return defpackage.w.o(sb, this.b, ']');
    }
}
