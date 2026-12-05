package com.airbnb.lottie.model;

import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f14418c = new e("COMPOSITION");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f14419a;
    public f b;

    public e(e eVar) {
        this.f14419a = new ArrayList(eVar.f14419a);
        this.b = eVar.b;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x007e A[RETURN] */
    public final boolean a(int i2, String str) {
        List list = this.f14419a;
        if (i2 < list.size()) {
            boolean z = i2 == list.size() - 1;
            String str2 = (String) list.get(i2);
            if (!str2.equals("**")) {
                boolean z2 = str2.equals(str) || str2.equals(ComposeSessionReplayConstants.Masking.MASK_CHARACTER);
                if ((z || (i2 == list.size() - 2 && ((String) l.h(1, list)).equals("**"))) && z2) {
                    return true;
                }
            } else {
                if (z || !((String) list.get(i2 + 1)).equals(str)) {
                    if (!z) {
                        int i3 = i2 + 1;
                        if (i3 >= list.size() - 1) {
                            return ((String) list.get(i3)).equals(str);
                        }
                    }
                    return true;
                }
                if (i2 == list.size() - 2 || (i2 == list.size() - 3 && ((String) l.h(1, list)).equals("**"))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int b(int i2, String str) {
        if ("__container".equals(str)) {
            return 0;
        }
        List list = this.f14419a;
        if (((String) list.get(i2)).equals("**")) {
            return (i2 != list.size() - 1 && ((String) list.get(i2 + 1)).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public final boolean c(int i2, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List list = this.f14419a;
        if (i2 >= list.size()) {
            return false;
        }
        return ((String) list.get(i2)).equals(str) || ((String) list.get(i2)).equals("**") || ((String) list.get(i2)).equals(ComposeSessionReplayConstants.Masking.MASK_CHARACTER);
    }

    public final boolean d(int i2, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List list = this.f14419a;
        return i2 < list.size() - 1 || ((String) list.get(i2)).equals("**");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (!this.f14419a.equals(eVar.f14419a)) {
                return false;
            }
            f fVar = this.b;
            f fVar2 = eVar.b;
            if (fVar != null) {
                return fVar.equals(fVar2);
            }
            if (fVar2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f14419a.hashCode() * 31;
        f fVar = this.b;
        return iHashCode + (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KeyPath{keys=");
        sb.append(this.f14419a);
        sb.append(",resolved=");
        return l.x(sb, this.b != null, '}');
    }

    public e(String... strArr) {
        this.f14419a = Arrays.asList(strArr);
    }
}
