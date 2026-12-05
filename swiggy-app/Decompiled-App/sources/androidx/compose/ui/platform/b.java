package androidx.compose.ui.platform;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8001a;
    public final Serializable b;

    /* JADX WARN: Type inference failed for: r0v1, types: [int[], java.io.Serializable] */
    public b() {
        this.b = new int[2];
    }

    public abstract int[] a(int i2);

    public int[] b(int i2, int i3) {
        if (i2 < 0 || i3 < 0 || i2 == i3) {
            return null;
        }
        int[] iArr = (int[]) this.b;
        iArr[0] = i2;
        iArr[1] = i3;
        return iArr;
    }

    public String c() {
        String str = this.f8001a;
        if (str != null) {
            return str;
        }
        Intrinsics.l(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        throw null;
    }

    public void d(String str) {
        this.f8001a = str;
    }

    public abstract int[] e(int i2);

    public b(String str, String str2) {
        this.f8001a = str;
        this.b = str2;
    }
}
