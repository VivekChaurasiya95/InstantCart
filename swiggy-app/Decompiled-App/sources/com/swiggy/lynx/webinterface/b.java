package com.swiggy.lynx.webinterface;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    public static /* synthetic */ void a(c cVar, String str, Map map, int i2) {
        if ((i2 & 2) != 0) {
            map = new HashMap();
        }
        cVar.u0(str, map, false, true, false, null);
    }

    public static /* synthetic */ void b(c cVar, boolean z, String str, Function0 function0, in.swiggy.android.swiggylynx.plugin.payment.upiplugin.isupiavailable.a aVar, int i2) {
        if ((i2 & 2) != 0) {
            str = "";
        }
        String str2 = str;
        if ((i2 & 8) != 0) {
            function0 = ILynxViewUpdateHandler$showActionBar$1.b;
        }
        Function0 function1 = function0;
        Function0 function2 = aVar;
        if ((i2 & 16) != 0) {
            function2 = ILynxViewUpdateHandler$showActionBar$2.b;
        }
        cVar.V(z, str2, null, function1, function2);
    }
}
