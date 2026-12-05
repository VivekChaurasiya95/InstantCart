package com.moengage.core.internal.logger;

import android.util.Log;
import androidx.compose.foundation.text.v0;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f24174a = s.a(new v0(23));

    public static final String a(String str, List list) {
        list.getClass();
        str.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.moengage.core.internal.model.logging.d dVar = (com.moengage.core.internal.model.logging.d) it.next();
            StringBuilder sbZ = androidx.camera.camera2.internal.l.z(str, "{ ");
            sbZ.append(dVar.a());
            sbZ.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
            sbZ.append(dVar.b());
            sbZ.append("} ");
            str = sbZ.toString();
        }
        return str;
    }

    public static final String b(KSerializer kSerializer, Object obj) {
        kSerializer.getClass();
        try {
            return f24174a.d(kSerializer, obj);
        } catch (SerializationException e2) {
            Lazy lazy = g.f24176c;
            com.moengage.firebase.a.q(1, e2, null, new com.moengage.core.internal.lifecycle.j(8), 4);
            return String.valueOf(obj);
        }
    }

    public static final void c(int i2, String str, String str2, Throwable th) {
        String strSubstring;
        str.getClass();
        str2.getClass();
        if (StringsKt.T(str)) {
            strSubstring = str2;
        } else {
            strSubstring = str + SafeJsonPrimitive.NULL_CHAR + str2;
        }
        if (StringsKt.T(str2)) {
            return;
        }
        if (i2 == 1) {
            if (th != null) {
                LogInstrumentation.e("MoEngage", strSubstring, th);
                return;
            } else {
                LogInstrumentation.e("MoEngage", strSubstring);
                return;
            }
        }
        if (i2 == 2) {
            LogInstrumentation.w("MoEngage", strSubstring);
            return;
        }
        if (i2 == 3) {
            LogInstrumentation.i("MoEngage", strSubstring);
            return;
        }
        if (i2 == 4) {
            while (strSubstring.length() > 4000) {
                Log.println(3, "MoEngage", strSubstring.substring(0, 4000));
                strSubstring = strSubstring.substring(4000);
            }
            Log.println(3, "MoEngage", strSubstring);
            return;
        }
        if (i2 != 5) {
            return;
        }
        while (strSubstring.length() > 4000) {
            Log.println(2, "MoEngage", strSubstring.substring(0, 4000));
            strSubstring = strSubstring.substring(4000);
        }
        Log.println(2, "MoEngage", strSubstring);
    }
}
