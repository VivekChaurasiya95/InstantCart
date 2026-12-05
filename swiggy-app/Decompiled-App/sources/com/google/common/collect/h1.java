package com.google.common.collect;

import java.lang.reflect.Field;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f23046a;

    public h1(Field field) {
        this.f23046a = field;
        field.setAccessible(true);
    }

    public b1 a() {
        Map mapA = ((s1) this.f23046a).a();
        MultimapBuilder$ArrayListSupplier multimapBuilder$ArrayListSupplier = new MultimapBuilder$ArrayListSupplier();
        Multimaps$CustomListMultimap multimaps$CustomListMultimap = new Multimaps$CustomListMultimap();
        com.google.android.gms.dynamite.f.K(mapA.isEmpty());
        multimaps$CustomListMultimap.f22927d = mapA;
        multimaps$CustomListMultimap.f22976f = multimapBuilder$ArrayListSupplier;
        return multimaps$CustomListMultimap;
    }

    public h1(s1 s1Var) {
        this.f23046a = s1Var;
    }
}
