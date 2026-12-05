package com.moengage.core.internal.storage;

import android.content.Context;
import com.moengage.core.internal.model.t;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.random.Random;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f {
    public static String a(Context context, t tVar) {
        context.getClass();
        tVar.getClass();
        com.moengage.core.internal.storage.preference.c cVarC = h.c(context, tVar);
        String string = cVarC.getString("data_encryption", null);
        if (string != null && !StringsKt.T(string)) {
            return string;
        }
        ArrayList arrayList = new ArrayList(32);
        for (int i2 = 0; i2 < 32; i2++) {
            Random.f87473a.getClass();
            arrayList.add(Integer.valueOf(Random.b.d(48, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU)));
        }
        StringBuffer stringBuffer = new StringBuffer(32);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            stringBuffer.appendCodePoint(((Number) it.next()).intValue());
        }
        String string2 = stringBuffer.toString();
        string2.getClass();
        cVarC.putString("data_encryption", string2);
        return string2;
    }
}
