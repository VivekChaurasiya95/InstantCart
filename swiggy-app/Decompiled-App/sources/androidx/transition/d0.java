package androidx.transition;

import android.view.View;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 {
    public final View b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f12085a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f12086c = new ArrayList();

    public d0(View view) {
        this.b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.b == d0Var.b && this.f12085a.equals(d0Var.f12085a);
    }

    public final int hashCode() {
        return this.f12085a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbZ = androidx.camera.camera2.internal.l.z("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        sbZ.append(this.b);
        sbZ.append("\n");
        String strConcat = sbZ.toString().concat("    values:");
        HashMap map = this.f12085a;
        for (String str : map.keySet()) {
            strConcat = strConcat + "    " + str + ComposeSessionReplayConstants.Formats.COLON_SPACE + map.get(str) + "\n";
        }
        return strConcat;
    }
}
