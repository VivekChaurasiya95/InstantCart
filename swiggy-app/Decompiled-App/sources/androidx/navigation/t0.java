package androidx.navigation;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class t0 {
    public static final LinkedHashMap b = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f11091a = new LinkedHashMap();

    public final void a(s0 s0Var) {
        String strW = com.facebook.appevents.j.w(s0Var.getClass());
        if (strW.length() <= 0) {
            com.google.gson.internal.c.t("navigator name cannot be an empty string");
            return;
        }
        LinkedHashMap linkedHashMap = this.f11091a;
        s0 s0Var2 = (s0) linkedHashMap.get(strW);
        if (Intrinsics.e(s0Var2, s0Var)) {
            return;
        }
        if (s0Var2 != null && s0Var2.b) {
            com.google.gson.internal.c.m("Navigator ", s0Var, " is replacing an already attached ", s0Var2);
        } else if (s0Var.b) {
            androidx.work.impl.model.p.h(s0Var, "Navigator ", " is already attached to another NavController");
        }
    }

    public final s0 b(String str) {
        str.getClass();
        if (str.length() <= 0) {
            com.google.gson.internal.c.t("navigator name cannot be an empty string");
            return null;
        }
        s0 s0Var = (s0) this.f11091a.get(str);
        if (s0Var != null) {
            return s0Var;
        }
        defpackage.e.f(defpackage.w.D("Could not find Navigator with name \"", str, "\". You must call NavController.addNavigator() for each navigation type."));
        return null;
    }
}
