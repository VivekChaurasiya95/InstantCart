package androidx.constraintlayout.core.state;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.constraintlayout.core.widgets.e f9093a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f9097f;

    public e(e eVar) {
        this.f9093a = null;
        this.b = 0;
        this.f9094c = 0;
        this.f9095d = 0;
        this.f9096e = 0;
        this.f9097f = new HashMap();
        this.f9093a = eVar.f9093a;
        this.b = eVar.b;
        this.f9094c = eVar.f9094c;
        this.f9095d = eVar.f9095d;
        this.f9096e = eVar.f9096e;
        c(eVar);
    }

    public static void a(float f2, String str, StringBuilder sb) {
        if (Float.isNaN(f2)) {
            return;
        }
        sb.append(str);
        sb.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
        sb.append(f2);
        sb.append(",\n");
    }

    public static void b(StringBuilder sb, int i2, String str) {
        androidx.compose.ui.unit.a.y(sb, str, ComposeSessionReplayConstants.Formats.COLON_SPACE, i2, ",\n");
    }

    public final void c(e eVar) {
        if (eVar == null) {
            return;
        }
        HashMap map = this.f9097f;
        map.clear();
        for (androidx.constraintlayout.core.motion.a aVar : eVar.f9097f.values()) {
            map.put(aVar.c(), aVar.b());
        }
    }

    public e(androidx.constraintlayout.core.widgets.e eVar) {
        this.f9093a = null;
        this.b = 0;
        this.f9094c = 0;
        this.f9095d = 0;
        this.f9096e = 0;
        this.f9097f = new HashMap();
        this.f9093a = eVar;
    }
}
