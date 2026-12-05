package androidx.constraintlayout.core.motion;

import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9003a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f9005d;

    public static String a(int i2) {
        String str = "00000000" + Integer.toHexString(i2);
        return ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(str.substring(str.length() - 8));
    }

    public final a b() {
        a aVar = new a();
        aVar.f9004c = Integer.MIN_VALUE;
        aVar.f9005d = Float.NaN;
        aVar.f9003a = this.f9003a;
        aVar.b = this.b;
        aVar.f9004c = this.f9004c;
        aVar.f9005d = this.f9005d;
        return aVar;
    }

    public final String c() {
        return this.f9003a;
    }

    public final String toString() {
        String strT = l.t(new StringBuilder(), this.f9003a, ':');
        switch (this.b) {
            case 900:
                StringBuilder sbY = l.y(strT);
                sbY.append(this.f9004c);
                return sbY.toString();
            case 901:
                StringBuilder sbY2 = l.y(strT);
                sbY2.append(this.f9005d);
                return sbY2.toString();
            case 902:
                return strT.concat(a(this.f9004c));
            case 903:
                return strT.concat("null");
            default:
                return strT.concat("????");
        }
    }
}
